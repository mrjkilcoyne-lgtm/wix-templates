# gen — the template generator

Babashka project. Reads `../templates/*.edn`, writes `../out/<slug>/index.html`.

```bash
bb gen-all                              # render everything
bb gen-one --slug manifesto-spread      # render one
bb manifest                             # refresh ../MANIFEST.md
bb preview                              # serve out/ on :8765
bb clean                                # wipe out/
```

## Source layout

- `src/tardai/core.clj` — entry point; orchestrates load → render → write
- `src/tardai/grammar.clj` — EDN loading + minimal validation
- `src/tardai/render.clj` — multimethod `render-section`, dispatch on `:type`
- `src/tardai/tokens.clj` — tiny CSS helpers; *not* a shared design system
- `src/tardai/types.clj` — docstring describing the section-type vocabulary

To add a new section type, add a `defmethod render-section :your-type` in
`render.clj`. Templates pick up the new type immediately by referencing it
in their EDN. No registry. No config flag.

## Why no shared design system?

By design. Eight templates, eight token sets. Sovereign's standing rule:
"Eight palettes of one template = one template." See `../_meta/COORDINATION.md`.
