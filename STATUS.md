# Wix Templates — STATUS (v2)

## Headline

Seven landing-page artefacts. Four built to gallery-grade; three honestly
marked `spec` because building them on synthetic content would reproduce
the v1 failure mode (skeletons in shared web-design language).

The brief was to replace v1's eight structurally-distinct-but-web-flavoured
templates with seven (or fewer) deeply-designed pages, each driven by ONE
conceptual reference outside the box. Total memory used: 4 of 7 references
shipped at full conviction.

## Inventory

| # | Slug | Reference | Status | Size | Use case |
|---|------|-----------|--------|------|----------|
| I | `composition-vii` | Kandinsky, *Composition VII* (1913) | **built** | 19.4 KB | Manifesto / argument page |
| II | `seagram` | Rothko, *Seagram Murals* (1958–59) | **built** | 12.5 KB | High-conviction landing, single CTA |
| III | `compound-eye` | Insect compound eyes, beetle iridescence | **built** | 22.0 KB | Specimen catalogue / scientific instrument |
| IV | `pressure-front` | Synoptic meteorology | **built** | 20.9 KB | Process / journey / longread |
| V | `lily-pond` | Monet, *Water Lilies* (1914–26) | spec | — | Ambient portfolio / archive |
| VI | `factory-grid` | Warhol, *Marilyn / Soup Cans* (1962) | spec | — | Repetition catalogue |
| VII | `murmuration` | Bird V-formations | spec | — | Event / movement page |

Built total: **74.8 KB** of HTML across four artefacts. Each well below
the 100 KB ceiling per template. Each self-contained; no external assets
beyond Google Fonts.

## Why three are spec, not built

The brief's hard rule #3 says: "Ship fewer if quality demands. 4 deep
templates beats 7 shallow ones." Each spec'd reference has a specific,
honest reason:

- **Lily Pond / Monet**: leans on the View Transitions API for time-of-day
  cross-fade. Browser support uneven (Firefox not yet shipping). The
  Voronoi-style portfolio layout demands authoring discipline that earns
  its place once a real portfolio of work exists. Building on synthetic
  items would produce blur-and-pastel-skeleton — the exact failure mode the
  brief was written to repudiate.

- **Factory Grid / Warhol**: the discipline IS repetition without disguise.
  Sixteen identical cards in deliberately divergent colourways. Building on
  fake products would be colour-swap-Warhol — also the failure mode being
  repudiated. Build when a real product range commissions it.

- **Murmuration / Birds**: leans on CSS Anchor Positioning for true
  reactive V-formation typography. Firefox does not yet ship anchor
  positioning. Fixed-rotation fallback works but loses half the design's
  argument. Build when Firefox lands anchor positioning, or when a real
  event commissions the page (a JS anchor polyfill is then justified).

The EDN files for all three carry full design vocabulary — palette, type,
filter chains, animation specs, anti-patterns. The next session has the
brief.

## CSS techniques most heavily used

Across the four built templates:

| Technique | composition-vii | seagram | compound-eye | pressure-front |
|-----------|-----------------|---------|--------------|----------------|
| `@property` registered custom properties | ✓ (--hue-orbit, --triangle-tilt) | — | ✓ (--iridescence) | ✓ (--pressure declared) |
| `conic-gradient` | ✓ (sun) | — | ✓ (every hex facet) | — |
| `mix-blend-mode` | ✓ (hard-light triangle, screen blooms) | ✓ (multiply grain) | — | ✓ (screen sun-shafts) |
| `clip-path: polygon` | ✓ (triangles) | — | ✓ (hex cells) | — |
| Multi-layer radial-gradients | ✓ (coda blooms) | ✓ (4-layer fields) | ✓ (hex highlights) | ✓ (sky + sun-shafts) |
| Inline SVG `<filter>` | — | — | — | ✓ (4 turbulence filters + lightning) |
| `feTurbulence` + `feDisplacementMap` | — | — | — | ✓ (cloud structure) |
| `backdrop-filter: blur` | — | — | — | ✓ (meta strip) |
| Animated `linear-gradient` slide | — | — | ✓ (dorsal stripe) | — |
| Custom focus rings | ✓ | ✓ | ✓ | ✓ |
| `prefers-reduced-motion` honoured | ✓ | ✓ | ✓ | ✓ |

## Browser support gates

All four built templates work in Chrome/Edge ≥ 110, Safari ≥ 16.4,
Firefox ≥ 113. Specific progressive-enhancement points:

- **`@property`** (Safari 16.4+, Chrome 85+, Firefox 128+): without it,
  custom properties fall back to their initial value and animations using
  them sit static. Each template that uses it has a static layout that
  still reads correctly — the @property is enrichment.
- **Inline SVG `<filter>`**: ubiquitous since IE10. The fractal-noise
  cloud structures in pressure-front require it; without it, the layered
  radial-gradient skies still produce a credible synoptic surface.
- **`backdrop-filter`**: pressure-front meta strip uses it; without it,
  the strip is opaque (acceptable degradation).
- **`mix-blend-mode`**: ubiquitous since 2017.

Not used in any built template: CSS Anchor Positioning, View Transitions
API (these gate two of the three spec'd templates).

## Pipeline

Babashka generator at `gen/` retained. Old per-template renderers (the
`:type` multimethod for `:hero`, `:essay`, `:dashboard` etc.) were a
honest fit for v1's web-vocabulary structures, but the v2 visual languages
(orbits, colour-fields, hex tessellations, frontal turbulence) do not
fit into a single common renderer without flattening them back into
v1-flavoured skeletons.

For v2 the EDN files are **canonical reference documents** — palette,
typography, design moves, anti-patterns, browser gates — and the HTML is
hand-crafted per-artefact. This is acknowledged in `gen/README.md`.
Future renderer extensions can treat the EDN as a source-of-truth from
which to regenerate variations (palette swaps, copy substitution,
language localisation).

## Sovereign's standing rule

> Structural variation is the test. Eight palettes of one template = one
> template. If two slugs can be made identical by swapping fonts and
> colours, one of them needs to be redesigned.

Honest assessment of v2: the four built templates pass the test. None
can be made identical to another by font-and-colour swaps. Composition VII
is geometric force; Seagram is colour field with one CTA; Compound Eye is
hex tessellation in chitin; Pressure Front is fractal turbulence layered
through synoptic meteorology. Each is unmistakably its reference.

## Honest gaps

1. **No backend integration in any template.** The Seagram CTA opens a
   `mailto:`; the Compound Eye CTA opens a `mailto:`; the Pressure Front
   CTA links to `#subscribe`. Real subscription / form handling is left
   to the integrator.
2. **All copy is example copy**, written in the voice the artefact would
   want, but not factual. Specimen records in Compound Eye are real
   European beetle species but the IDs and dates are illustrative. The
   weather diary in Pressure Front is illustrative but plausible.
3. **No analytics, no tracking, no cookies, no consent banners.** A
   future integrator will need to add whatever they need; the templates
   were left clean on purpose.
4. **Three references not built.** Lily Pond, Factory Grid, Murmuration —
   reasons given above. The EDN files document what would be built.
