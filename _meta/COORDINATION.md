# Coordination

This file is for any future agent or human who picks this repo up.

## Sovereign's standing rules

(From Matt's global instructions; ratified by TARDIS for this repo.)

### 1. Structural variation, not colour-swap

The colour-swap lesson (2026-04-06): building infrastructure (types, configs,
API endpoints) and generating output that *looks different but is structurally
identical* is **not** "8 styles" — it's **one style with 8 colour palettes**.

Genuinely different means: different geometry, different layouts, different
content patterns, different IA, different interaction patterns. Different
fonts and colours alone do not count.

For this library specifically: each template's `defmethod render-section`
calls in `gen/src/tardai/render.clj` must hit a **different mix** of section
types. If two templates render the same set of section types in the same
order, one of them is redundant.

### 2. Honesty over polish

If a template is scaffold, mark it `:status :scaffold` in its EDN, not
`:built`. The manifest will surface it. Better six built + two specced than
eight half-finished things passed off as ready.

### 3. No fake testimonials, no fake user logos, no fake metrics

The renderer has a `placeholder` helper that emits a visibly-flagged stub.
Use it. The `console-card` template uses placeholder data and labels it
honestly ("Sample data — not real customer data").

### 4. Each template owns its design tokens

There is **no shared `tokens.clj` design system** by design. The point is
visual + structural variation. If you find yourself adding a global theme,
stop.

`gen/src/tardai/tokens.clj` exists only for the small helpers `css-vars`,
`reset`, and `mq`. It is intentionally boring.

### 5. Wix-compat constraints

- no `<base>` tag
- inline `<style>` stays under 50KB (current max is ~6KB)
- Google Fonts via `<link rel=stylesheet>` is fine
- `<script>` only when structurally needed (event-grid uses one to grey past dates)
- self-contained: no relative imports, no module bundlers

## How to add a template

1. Decide the structural distinctive in one sentence. If you can't, do not
   add it. (See rule 1.)
2. If your distinctive needs a section type that doesn't exist yet, add a
   `defmethod render-section :your-type` in `render.clj`.
3. Write `templates/<slug>.edn`. Keep it human-readable; Matt will edit it.
4. Run `bb gen-one --slug <slug>` to render.
5. Run `bb manifest` to refresh the catalogue.
6. Update `_meta/STATUS.md` honestly.

## Known gaps

See `_meta/gaps.md`.
