# gen — the v1 template generator (retained, not used for v2)

Babashka project. Reads `../templates/*.edn`, writes `../out/<slug>/index.html`.

## v2 status

**The renderer in `src/tardai/render.clj` does NOT generate the v2
artefacts.** It is retained for v1's section-type vocabulary (`:hero`,
`:essay`, `:dashboard`, `:rsvp-form`, …) and remains the right tool for
*v1-shape* templates whose structures fit a common multimethod renderer.

v2 references — Kandinsky's *Composition VII*, Rothko's Seagram fields,
beetle iridescence, frontal turbulence — do not fit into a single
section-type renderer without flattening them back to v1-flavoured
skeletons (the failure mode v2 was written to repudiate). The v2
artefacts are therefore **hand-crafted HTML** at `../out/<slug>/index.html`,
each a single self-contained file under 25 KB.

For v2 the EDN files at `../templates/*.edn` are **canonical reference
documents**: palette, typography, design moves, anti-patterns, browser
gates. They document the artefact rather than generate it. A future
extension of this generator — capable of multi-stop colour interpolation,
SVG filter trees, conic-gradient composition, scroll-driven animations —
could regenerate v2 variations (palette swaps, copy substitution,
language localisation) from these EDN sources of truth.

## v1 commands (still functional for v1-shape templates)

```bash
bb gen-all                              # render everything
bb gen-one --slug <slug>                # render one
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

To add a new section type for a future v1-shape template, add a
`defmethod render-section :your-type` in `render.clj`.

## v2 → v3 sketch (not implemented)

If a future v3 wants to generate v2-style artefacts from EDN, the
extensions needed in `render.clj` are roughly:

- `(defn radial-stack [stops])` — composes N-layer
  `radial-gradient(...)` strings from EDN data
- `(defn conic-iridescence [shells & {:keys [start-angle]}])` —
  emits a conic-gradient cycling through palette colours
- `(defn turbulence-filter [{:keys [octaves base-frequency scale id]}])` —
  emits an inline SVG `<filter>` block referenceable by URL
- `(defn anchor-V [{:keys [lead-name lines angles]}])` — emits CSS
  Anchor Positioning rules for V-formation typography

Until v3 ships, the discipline is: **EDN documents the artefact; the
artefact is hand-crafted; the EDN is the brief for the next session.**

## Why no shared design system?

By design. v1 had eight token sets across eight EDNs; v2 has seven
references each with its own palette and typography. Sovereign's
standing rule still applies: "Eight palettes of one template = one
template." See `../_meta/COORDINATION.md`.
