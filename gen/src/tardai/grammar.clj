(ns tardai.grammar
  "Reads the EDN that defines each template, validates the minimum shape,
   yields a normalised map for the renderer.

   The grammar is intentionally permissive: the EDN files are human-edited
   by Matt. We only enforce the keys we genuinely need."
  (:require [babashka.fs   :as fs]
            [clojure.edn   :as edn]
            [clojure.string :as str]))

(defn- read-edn [path]
  (-> path slurp edn/read-string))

(defn- validate! [tpl path]
  (let [missing (remove tpl [:slug :category :title :body])]
    (when (seq missing)
      (throw (ex-info (str "Template " path " missing keys: " (vec missing))
                      {:path path :missing missing}))))
  tpl)

(defn load-template [path]
  (-> path read-edn (validate! path)))

(defn list-templates
  "Return a vector of {:path :slug :tpl} for every templates/*.edn"
  [templates-dir]
  (->> (fs/glob templates-dir "*.edn")
       (map (fn [p]
              (let [tpl (load-template (str p))]
                {:path (str p)
                 :slug (:slug tpl)
                 :tpl  tpl})))
       (sort-by :slug)
       vec))

(defn distinctives-table
  "Build the rows for MANIFEST.md from a seq of {:tpl ...}."
  [templates]
  (->> templates
       (map (fn [{:keys [tpl path]}]
              {:slug         (:slug tpl)
               :category     (:category tpl)
               :status       (or (:status tpl) :scaffold)
               :distinctive  (:tagline tpl)
               :edn          (str/replace path #".*[/\\]" "")}))))
