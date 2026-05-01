(ns tardai.render
  "Turns a template EDN map into a single self-contained HTML file
   suitable for pasting into a Wix HTML embed.

   Hard rules (Wix-compat + sovereign):
     - no <base>
     - inline <style> stays under 50KB
     - no top-level <script> that breaks if cross-origin
     - no fake testimonials, no fake logos, no fake metrics; placeholders
       are flagged with class=\"placeholder\" and a visible label.

   The renderer is a multimethod on section :type. Adding a new structural
   pattern means adding a defmethod here AND a corresponding section in some
   template's EDN — never a config flag."
  (:require [clojure.string :as str]
            [tardai.tokens  :as tk]))

;; ─── helpers ────────────────────────────────────────────────────────────

(defn- esc [s]
  (-> (str s)
      (str/replace "&"  "&amp;")
      (str/replace "<"  "&lt;")
      (str/replace ">"  "&gt;")
      (str/replace "\"" "&quot;")))

(defn- attr [m]
  (->> m
       (map (fn [[k v]] (str (name k) "=\"" (esc v) "\"")))
       (str/join " ")))

(defn- tag
  ([name]                 (str "<" name ">"))
  ([name attrs]           (str "<" name (when (seq attrs) (str " " (attr attrs))) ">"))
  ([name attrs & content] (str "<" name (when (seq attrs) (str " " (attr attrs))) ">"
                               (apply str content)
                               "</" name ">")))

(defn- placeholder
  "Visible, honest placeholder block. Used everywhere a fake metric / logo /
   testimonial would otherwise live."
  [label]
  (tag "div" {:class "placeholder"}
       (tag "span" {:class "placeholder__tag"} "PLACEHOLDER")
       (tag "span" {:class "placeholder__lbl"} (esc label))))

;; ─── multimethod ─────────────────────────────────────────────────────────

(defmulti render-section :type)

(defmethod render-section :default [{:keys [type] :as s}]
  (tag "section" {:class "unknown"}
       (tag "p" {} (str "Unknown section type: " (pr-str type)))))

;; --- 1. essay (manifesto-spread) ---------------------------------------

(defmethod render-section :essay [{:keys [headline subheadline body pull-quotes byline]}]
  (let [paras (->> body
                   (map-indexed
                    (fn [i p]
                      (let [pq (some #(when (= (:after %) i) %) pull-quotes)]
                        (str (tag "p" {} (esc p))
                             (when pq
                               (tag "aside" {:class "pq"}
                                    (tag "q" {} (esc (:text pq)))
                                    (tag "cite" {} (esc (:cite pq "")))))))))
                   (str/join "\n"))]
    (tag "article" {:class "essay"}
         (tag "header" {:class "essay__head"}
              (when byline (tag "p" {:class "essay__byline"} (esc byline)))
              (tag "h1" {:class "essay__h"} (esc headline))
              (when subheadline (tag "p" {:class "essay__sub"} (esc subheadline))))
         (tag "div" {:class "essay__body"} paras))))

;; --- 2. hero+cta (landing-protocol) ------------------------------------

(defmethod render-section :hero+cta [{:keys [eyebrow headline sub cta]}]
  (tag "section" {:class "hero"}
       (when eyebrow (tag "p" {:class "hero__eyebrow"} (esc eyebrow)))
       (tag "h1" {:class "hero__h"} (esc headline))
       (when sub (tag "p" {:class "hero__sub"} (esc sub)))
       (tag "a" {:class "hero__cta" :href (:href cta "#")}
            (esc (:label cta "Get started")))))

;; --- 2b. protocol (landing-protocol numbered frames) -------------------

(defmethod render-section :protocol [{:keys [steps]}]
  (tag "section" {:class "proto"}
       (->> steps
            (map-indexed
             (fn [i {:keys [title body]}]
               (tag "div" {:class "proto__frame"}
                    (tag "div" {:class "proto__num"} (format "%02d" (inc i)))
                    (tag "h2"  {:class "proto__h"}  (esc title))
                    (tag "p"   {:class "proto__b"}  (esc body)))))
            (str/join "\n"))))

;; --- 3. gate (data-room) -----------------------------------------------

(defmethod render-section :gate [{:keys [headline body]}]
  (tag "section" {:class "gate"}
       (tag "h1" {} (esc headline))
       (tag "p" {} (esc body))
       (tag "form" {:class "gate__form" :method "post" :action "#unlock"}
            (tag "label" {:for "gate-email"} "Email")
            (tag "input" {:id "gate-email" :type "email" :name "email"
                          :required "required" :placeholder "you@firm.com"})
            (tag "button" {:type "submit"} "Request access"))
       (tag "p" {:class "gate__note"} "We'll send the room link within one business day.")))

;; --- 3b. tabs (data-room thesis/traction/terms — REAL anchor sections) -

(defmethod render-section :tabs [{:keys [tabs]}]
  (str
   (tag "nav" {:class "tabnav"}
        (->> tabs
             (map (fn [{:keys [id label]}]
                    (tag "a" {:href (str "#" id)} (esc label))))
             (str/join "\n")))
   (->> tabs
        (map (fn [{:keys [id label body]}]
               (tag "section" {:id id :class "tab"}
                    (tag "h2" {} (esc label))
                    (->> body
                         (map (fn [b] (tag "p" {} (esc b))))
                         (str/join "\n")))))
        (str/join "\n"))))

;; --- 4. calendar-grid (event) ------------------------------------------

(defmethod render-section :calendar-grid [{:keys [events]}]
  (tag "section" {:class "cal"}
       (tag "div" {:class "cal__grid"}
            (->> events
                 (map (fn [{:keys [date title city ical]}]
                        (tag "article" {:class "cal__card"
                                        :data-date date}
                             (tag "time" {:datetime date} (esc date))
                             (tag "h3" {} (esc title))
                             (tag "p" {} (esc city))
                             (tag "a" {:href (or ical "#")
                                       :class "cal__ical"} ".ics"))))
                 (str/join "\n")))))

(defmethod render-section :rsvp-form [{:keys [headline event-id]}]
  (tag "section" {:class "rsvp"}
       (tag "h2" {} (esc headline))
       (tag "form" {:method "post" :action "#rsvp"}
            (tag "input" {:type "hidden" :name "event" :value (or event-id "")})
            (tag "label" {} "Name"
                 (tag "input" {:name "name" :required "required"}))
            (tag "label" {} "Email"
                 (tag "input" {:name "email" :type "email" :required "required"}))
            (tag "label" {} "Plus-ones"
                 (tag "input" {:name "plus" :type "number" :min "0" :max "3" :value "0"}))
            (tag "button" {:type "submit"} "RSVP"))))

;; --- 5. masonry (portfolio-shelf) --------------------------------------

(defmethod render-section :masonry [{:keys [items]}]
  (tag "section" {:class "shelf"}
       (->> items
            (map-indexed
             (fn [i {:keys [title client year span detail]}]
               (tag "article" {:class (str "shelf__item shelf__item--" (or span "s"))
                               :data-i (str i)}
                    (tag "header" {}
                         (tag "h3" {} (esc title))
                         (tag "p"  {:class "meta"}
                              (esc (str (or client "—") " · " (or year "—")))))
                    (tag "div" {:class "shelf__detail"}
                         (tag "p" {} (esc detail))))))
            (str/join "\n"))))

;; --- 6. issue-cover + archive-tree (longread-journal) ------------------

(defmethod render-section :issue-cover [{:keys [issue date headline lede toc]}]
  (tag "section" {:class "issue"}
       (tag "p" {:class "issue__no"} (str "Issue " issue " · " (esc date)))
       (tag "h1" {:class "issue__h"} (esc headline))
       (tag "p" {:class "issue__lede"} (esc lede))
       (tag "ol" {:class "issue__toc"}
            (->> toc
                 (map (fn [{:keys [title author]}]
                        (tag "li" {} (tag "strong" {} (esc title))
                             " · " (tag "span" {:class "auth"} (esc author)))))
                 (str/join "\n")))))

(defmethod render-section :archive-tree [{:keys [years]}]
  (tag "section" {:class "arch"}
       (tag "h2" {} "Archive")
       (->> years
            (map (fn [{:keys [year items]}]
                   (tag "details" (if (= (:current (meta years)) year)
                                    {:open "open"} {})
                        (tag "summary" {} (esc (str year)))
                        (tag "ul" {}
                             (->> items
                                  (map (fn [it] (tag "li" {} (esc it))))
                                  (str/join "\n"))))))
            (str/join "\n"))))

(defmethod render-section :marginalia [{:keys [body notes]}]
  (let [n-by-i (into {} (map (juxt :ref identity) notes))]
    (tag "article" {:class "lr"}
         (->> body
              (map (fn [b]
                     (let [match  (re-find #"\[\^(\d+)\]" b)
                           ref-id (some-> match second)
                           note   (get n-by-i ref-id)]
                       (tag "p" {}
                            (esc (str/replace b #"\[\^\d+\]" ""))
                            (when note
                              (str (tag "sup" {} (esc ref-id))
                                   (tag "aside" {:class "side"}
                                        (esc (:text note)))))))))
              (str/join "\n")))))

;; --- 7. policy-brief: exec/argument/recs/refs --------------------------

(defmethod render-section :exec-summary [{:keys [bullets]}]
  (tag "section" {:class "ps ps--exec"}
       (tag "h2" {} "Executive summary")
       (tag "ul" {}
            (->> bullets
                 (map (fn [b] (tag "li" {} (esc b))))
                 (str/join "\n")))))

(defmethod render-section :argument [{:keys [parts]}]
  (tag "section" {:class "ps ps--arg"}
       (tag "h2" {} "Argument")
       (->> parts
            (map (fn [{:keys [h body cite]}]
                   (tag "section" {}
                        (tag "h3" {} (esc h))
                        (tag "p" {} (esc body)
                             (when cite (tag "a" {:class "cite" :href (str "#ref-" cite)}
                                             (str "[" cite "]")))))))
            (str/join "\n"))))

(defmethod render-section :recs [{:keys [items]}]
  (tag "section" {:class "ps ps--rec"}
       (tag "h2" {} "Recommendations")
       (tag "ol" {}
            (->> items
                 (map (fn [{:keys [to ask]}]
                        (tag "li" {} (tag "strong" {} (esc to)) ": " (esc ask))))
                 (str/join "\n")))))

(defmethod render-section :refs [{:keys [items]}]
  (tag "section" {:class "ps ps--refs"}
       (tag "h2" {} "References")
       (tag "ol" {}
            (->> items
                 (map (fn [{:keys [id text]}]
                        (tag "li" {:id (str "ref-" id)} (esc text))))
                 (str/join "\n")))))

;; --- 8. fake-console + pricing-strip (console-card) --------------------

(defmethod render-section :fake-console [{:keys [tabs metrics rows]}]
  (tag "section" {:class "cons" :aria-label "Product preview"}
       (tag "div" {:class "cons__chrome"}
            (tag "span" {:class "cons__dot cons__dot--r"} "")
            (tag "span" {:class "cons__dot cons__dot--y"} "")
            (tag "span" {:class "cons__dot cons__dot--g"} "")
            (tag "span" {:class "cons__url"} "app.example.com/dashboard"))
       (tag "nav" {:class "cons__tabs"}
            (->> tabs
                 (map (fn [t] (tag "button" {:class "cons__tab"} (esc t))))
                 (str/join "\n")))
       (tag "div" {:class "cons__metrics"}
            (->> metrics
                 (map (fn [{:keys [k v hint]}]
                        (tag "div" {:class "cons__m"}
                             (tag "span" {:class "cons__k"} (esc k))
                             (tag "span" {:class "cons__v"} (esc (str v)))
                             (when hint (tag "span" {:class "cons__h"} (esc hint))))))
                 (str/join "\n")))
       (tag "table" {:class "cons__t"}
            (tag "thead" {} (tag "tr" {}
                                 (->> (-> rows first keys (->> (map name)))
                                      (map (fn [h] (tag "th" {} (esc h))))
                                      (str/join))))
            (tag "tbody" {}
                 (->> rows
                      (map (fn [r]
                             (tag "tr" {}
                                  (->> (vals r)
                                       (map (fn [c] (tag "td" {} (esc (str c)))))
                                       (str/join)))))
                      (str/join "\n"))))
       (placeholder "Sample data — not real customer data")))

(defmethod render-section :pricing-strip [{:keys [name what price-line cta]}]
  (tag "section" {:class "pr"}
       (tag "div" {:class "pr__l"}
            (tag "h2" {} (esc name))
            (tag "p"  {} (esc what)))
       (tag "div" {:class "pr__r"}
            (tag "p"  {:class "pr__price"} (esc price-line))
            (tag "a"  {:class "pr__cta" :href (:href cta "#")}
                 (esc (:label cta "Start trial"))))))

;; --- generic placeholder section ---------------------------------------

(defmethod render-section :placeholder [{:keys [label]}]
  (placeholder (or label "section pending")))

;; ─── page assembly ───────────────────────────────────────────────────────

(defn- head-block [{:keys [title head tokens slug]}]
  (str
   "<!doctype html>\n<html lang=\"en\">\n<head>\n"
   "<meta charset=\"utf-8\">\n"
   "<meta name=\"viewport\" content=\"width=device-width,initial-scale=1\">\n"
   "<title>" (esc title) "</title>\n"
   (when (:description head)
     (str "<meta name=\"description\" content=\"" (esc (:description head)) "\">\n"))
   (->> (:fonts head)
        (map (fn [href]
               (str "<link rel=\"stylesheet\" href=\"" href "\">\n")))
        (str/join))
   "<style>\n"
   (tk/css-vars tokens)
   tk/reset
   (:css head)
   "\n.placeholder{display:inline-flex;gap:.5em;align-items:center;padding:.25em .5em;
border:1px dashed currentColor;font-size:.75rem;opacity:.7}
.placeholder__tag{font-weight:700;letter-spacing:.08em;font-size:.65rem}\n"
   "</style>\n"
   "</head>\n"
   "<body data-slug=\"" (esc slug) "\">\n"))

(defn- foot-block [{:keys [scripts]}]
  (str
   (when (seq scripts)
     (str "<script>\n" (str/join "\n" scripts) "\n</script>\n"))
   "</body>\n</html>\n"))

(defn render-template
  "tpl → string of HTML."
  [tpl]
  (str (head-block tpl)
       (->> (:body tpl)
            (map render-section)
            (str/join "\n"))
       (foot-block tpl)))
