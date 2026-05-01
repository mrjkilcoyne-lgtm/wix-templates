(ns tardai.tokens
  "Per-template token *helpers*. There is deliberately NO shared design system
   here — the whole point of the library is structural and visual variation.

   This namespace exists only to:
     - reduce CSS string boilerplate in render.clj
     - expose a small, honest helper set: `css-vars`, `reset`, `mq`

   If you find yourself adding a 'global theme' here, stop. The colour-swap
   lesson (Matt's standing rule) says: 8 palettes of one template = 1 template.
   Keep this file boring. Variation lives in each template's own EDN.")

(defn css-vars
  "Render a map of token kw→string as :root CSS custom properties."
  [m]
  (let [pairs (->> m
                   (map (fn [[k v]]
                          (str "  --" (name k) ": " v ";")))
                   (clojure.string/join "\n"))]
    (str ":root {\n" pairs "\n}\n")))

(def reset
  "A minimal, honest reset. NOT a 'design system' — just enough to make
   browsers behave. Anything beyond this belongs in the template's own CSS."
  "*,*::before,*::after{box-sizing:border-box}
html{-webkit-text-size-adjust:100%}
body{margin:0;font-synthesis:none;-webkit-font-smoothing:antialiased}
img,svg{display:block;max-width:100%}
button{font:inherit;color:inherit;background:none;border:0;cursor:pointer}
a{color:inherit}
")

(defn mq
  "Tiny media-query helper."
  [breakpoint css]
  (str "@media (min-width:" breakpoint "){\n" css "\n}\n"))
