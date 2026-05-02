# pressure-front — STATUS

**Reference**: Synoptic meteorology — pressure systems, frontal symbols,
fractal cloud structure, isobars, chiaroscuro storm-light.

**Status**: `built` — gallery-grade.

## What this is

A longread that arrives like weather. The page advances as a single
frontal passage: high pressure (the prelude), front (the transition with
warm-front semicircles and cold-front triangles drawn in CSS), low
pressure (the storm), narrative body (the eye of the page, paper-coloured),
coda (dissipation). An isobar curve runs the page's spine as a fixed SVG
overlay.

The narrative content is a fragment of weather diary — a real-feeling
account of three days of stillness preceding a south-westerly squall on
2 May 2026. It has a moral that refuses to deliver itself; this is on
purpose.

## Design moves used

- Inline `<svg><defs>` filter library: `cloud-low` (3-octave fractal noise
  + displacement scale 30 — slow rolling cumulus), `cloud-high` (4 octaves,
  scale 48 — wispy cirrus), `cloud-front` (5 octaves, scale 36 — frontal
  turbulence), `lightning` (high-frequency turbulence + colorMatrix to
  magenta + composite). Filters drawn once; referenced by
  `filter: url(#cloud-low)` across the page.
- High-pressure system: linear-gradient sky (gunmetal → ochre → bronze)
  with three radial-gradient cumulus highlights overlaid on a separate
  `::sky` layer that gets `filter: url(#cloud-low)`. Chiaroscuro layer
  adds a 800px warm sun-shaft at upper right plus a charcoal foot shadow.
- Low-pressure system: same architecture, darker gradient, `cloud-high`
  filter, magenta-tinged 1200px sun-shaft and 105deg conic light-ray on
  `mix-blend-mode: screen`.
- Front transition band: warm-front semicircles drawn from
  `radial-gradient(circle at 14px 7px, var(--lightning) 0 6px, transparent 7px)`
  tiled, cold-front triangles from clip-pathed diagonal-gradient halves.
  The symbology is meteorologically literate.
- Isobar spine: `position: fixed` full-viewport SVG with three curved
  paths — high (white .18 opacity), core (gold dashed), low (lightning
  dashed) — running the page's height as the synoptic-chart spine.
- Reading block (`<dl>`): single mid-narrative use, displaying the
  storm-peak instrument reading. Display values huge serif; labels tiny
  mono caps.
- Lightning CTA: hover applies `filter: url(#lightning)`, the SVG
  turbulence flickers magenta over the button. Suppressed under
  `prefers-reduced-motion`.

## Real-world use

A process / journey / longread where the structure has natural drama. Real
clients: narrative non-fiction, climate-and-environment editorial, policy
white-papers that want to feel like weather not lectures, brand
storytelling for outdoor-equipment makers, conservation organisations,
once-quarterly paid newsletters where the issue is the artwork.

## Spec-vs-built gaps

None on the front-page artefact. The `@property --pressure` declaration is
declared but unused in the styling — reserved for future scroll-driven
extensions (animating the isobar core path's stroke-dashoffset against
viewport progress). Marked here for honesty rather than hidden.

## File size

20.9KB single self-contained HTML; SVG filter definitions are inline; no
external assets except Google Fonts (Newsreader + Inter Tight).
