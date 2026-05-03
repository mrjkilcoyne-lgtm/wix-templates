# Wix Templates — STATUS (v2 + v3)

## Headline

Eleven landing-page artefacts. **Nine built** to gallery-grade; two honestly
marked `spec` because building them on synthetic content would reproduce
the v1 failure mode (skeletons in shared web-design language).

v2 (Mar 2026): seven references from painting and nature; five built.
v3 (May 2026, this batch): four templates designed against real shipping
app screens via Lazyweb MCP research. **All four shipped.** Pricing pages,
podcast pages, newsletter signups and personal portfolios were queried
and rejected — their categories are monoculture and would have produced
skeletons.

## Inventory

| # | Slug | Reference | Status | Size | Use case |
|---|------|-----------|--------|------|----------|
| I | `composition-vii` | Kandinsky, *Composition VII* (1913) | **built** | 19.4 KB | Manifesto / argument page |
| II | `seagram` | Rothko, *Seagram Murals* (1958–59) | **built** | 12.5 KB | High-conviction landing, single CTA |
| III | `compound-eye` | Insect compound eyes, beetle iridescence | **built** | 22.0 KB | Specimen catalogue / scientific instrument |
| IV | `pressure-front` | Synoptic meteorology | **built** | 20.9 KB | Process / journey / longread |
| V | `lily-pond` | Monet, *Water Lilies* (1914–26) | spec | — | Ambient portfolio / archive |
| VI | `factory-grid` | Warhol, *Marilyn / Soup Cans* (1962) | spec | — | Repetition catalogue |
| VII | `murmuration` | Bird V-formations | **built** | 32.6 KB | Event / movement page (Chrome-native) |
| VIII | `broken-window` | Real 404 pages (mojipop, blinkist) × 404-as-broken-painting | **built (v3)** | 19.4 KB | Error page (404) |
| IX | `fresco` | doji.com/manifesto × illuminated-manuscript architecture | **built (v3)** | 17.0 KB | Manifesto / values / charter |
| X | `exhibition` | artsy "Understated" × museum wall-label conventions | **built (v3)** | 25.1 KB | Catalogue / collection / serious portfolio |
| XI | `folio` | Wired / FT life&arts × printed-journal architecture | **built (v3)** | 21.5 KB | Magazine / journal / literary review |

Built total v2: 107.4 KB across five artefacts. Built total v3: **82.9 KB across four artefacts**. Combined: 190.3 KB across nine artefacts. Each well below the 100 KB ceiling per template. Each self-contained; no external assets beyond Google Fonts.

## Why two are spec, not built

The brief's hard rule #3 says: "Ship fewer if quality demands." Each
spec'd reference has a specific, honest reason:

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

**Update 2026-05-03**: Murmuration now built Chrome-native. The "wait for
Firefox" gate was the wrong frame — Matt's whole stack is Chromium
(Antigravity is a Chromium fork). The page ships with full ambition
(CSS Anchor Positioning, scroll-driven animations, SVG flight paths,
plumage iridescence) and an `@supports not (anchor-name: --x)` block
serves a calmer, honest fallback to non-Chrome browsers — stacked
trailing lines, no faked V, and a small Chrome-recommended note.

The EDN files for the remaining two carry full design vocabulary —
palette, type, filter chains, animation specs, anti-patterns.

## CSS techniques most heavily used

Across the nine built templates (v2 + v3):

| Technique | comp-vii | seagram | compound-eye | pressure-front | murmuration | broken-window | fresco | exhibition | folio |
|-----------|-----------------|---------|--------------|----------------|-------------|---------------|--------|------------|-------|
| `@property` registered custom properties | ✓ | — | ✓ | ✓ | ✓ | ✓ (light x/y, shake) | — | — | — |
| `conic-gradient` | ✓ | — | ✓ | — | ✓ | — | — | ✓ (Kelly diagonal) | — |
| `mix-blend-mode` | ✓ | ✓ | — | ✓ | — | ✓ (caustic, weave) | ✓ (pigment grain) | ✓ (plaster) | ✓ (paper grain) |
| `clip-path: polygon/ellipse` | ✓ | — | ✓ | — | ✓ | ✓ (SVG fracture shards) | — | — | — |
| Multi-layer radial-gradients | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ (cursor-driven wall light) | ✓ (fresco unevenness) | ✓ (overhead spotlights) | ✓ (paper warm corners) |
| Inline SVG `<filter>` | — | — | — | ✓ | — | — | — | — | — |
| SVG `<animateMotion>` along bezier | — | — | — | — | ✓ | — | — | — | — |
| SVG `<clipPath>` for fracture geometry | — | — | — | — | — | ✓ (3 shards per glyph) | — | — | — |
| `backdrop-filter: blur` | — | — | — | ✓ | ✓ | — | — | — | — |
| Custom focus rings | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ (cobalt double) | ✓ (terra wax-seal) | ✓ (ink inset) | ✓ (press-red inset) |
| `prefers-reduced-motion` honoured | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| **CSS Anchor Positioning** | — | — | — | — | ✓ (V-formation) | — | ✓ (marginalia rail) | ✓ (wall-label popovers) | — |
| **Scroll-driven (View Timeline)** | — | — | — | — | ✓ (feather parallax) | — | — | — | ✓ (leaf reveals) |
| **`@container` queries** | — | — | — | — | ✓ | — | — | — | — |
| **`color-mix(in oklab)`** | — | — | — | — | ✓ | ✓ | ✓ | — | — |
| **`text-wrap: balance/pretty`** | — | — | — | — | ✓ | ✓ | ✓ | ✓ | ✓ |
| **Subgrid (`grid-template-rows: subgrid`)** | — | — | — | — | — | — | — | ✓ (sight-line align) | — |
| **`initial-letter`** | — | — | — | — | — | — | ✓ (4-line drop) | — | ✓ (3-line drop) |
| **Variable font axes** | — | — | — | — | — | — | — | — | ✓ (Fraunces opsz/SOFT/WONK) |
| **`anchor-scope`** | — | — | — | — | — | — | ✓ | — | — |
| **`hanging-punctuation`** (Safari only) | — | — | — | — | — | — | ✓ | — | — |

## Browser support gates

The original v2 templates work in Chrome/Edge ≥ 110, Safari ≥ 16.4,
Firefox ≥ 113. **Murmuration, Fresco (marginalia), Exhibition (anchored
popovers) and Folio (scroll-driven leaf reveals)** target Chrome / Edge
/ Brave / Antigravity 115+ for full enrichment. Each has a documented,
honest fallback (notes flow inline, popover positioned absolutely
right-of-plate, leaves statically visible) — no template hides content
as a side-effect of progressive enhancement, and no template fakes the
enriched state. Specific progressive-enhancement points:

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

Murmuration uses CSS Anchor Positioning and scroll-driven animations
(Chrome-only at time of writing); fallbacks documented in
`out/murmuration/STATUS.md`. View Transitions API still unused (gates
the spec'd lily-pond).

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

Honest assessment of v2 + v3: all nine built templates pass the test.
None can be made identical to another by font-and-colour swaps.

- **Composition VII** — geometric force, dynamic painted lines.
- **Seagram** — three viewport-tall colour fields with edge bleed.
- **Compound Eye** — hex tessellation in beetle chitin.
- **Pressure Front** — fractal turbulence layered through synoptic meteorology.
- **Murmuration** — V-formation typography anchored by one lead, bezier flight-paths overlaid.
- **Broken Window** (v3) — three SVG-fractured glyphs, cobalt outside through cracks, cursor-steered wall light, museum wall-label.
- **Fresco** (v3) — illuminated-page architecture: drop-cap initial, hairline rules, ordinatio, marginalia rail with anchored notes.
- **Exhibition** (v3) — museum hang on a horizontal sight-line via subgrid, anchored wall-label popovers, seven structurally-different CSS-painted plates.
- **Folio** (v3) — single-column letterpress journal with running heads, Roman folio numbers, plate-bars, drop-cap, scroll-driven leaf reveals.

Each is unmistakably its reference. None reads as "modern web design with that flavour".

## v3 distinctive moves (the further direction beyond the references)

| Template | Reference convention | Further direction |
|---|---|---|
| `broken-window` | Playful 404 numerals + illustration | Numerals are *physically broken* (SVG clipPath shards), one shard slowly drifts away, cobalt "outside" shows through cracks, cursor steers the rake light |
| `fresco` | Text-only manifesto in a centred column | Imports illuminated-manuscript apparatus: drop-cap, hairline rules, Roman ordinatio, italic inscriptions, marginalia anchored to phrases via CSS Anchor Positioning |
| `exhibition` | Grid of paintings on white with captions | The hang sits on a horizontal sight-line via subgrid; captions ARE museum wall labels (italic artist · italic title with year · sans tabular accession); extended labels open as anchored popovers |
| `folio` | Multi-column magazine masonry | Refuses the masonry. Single centred column flanked by running-head left and Roman folio number right; printed-journal apparatus everywhere; Fraunces variable axes for letterpress over-inked weight |

## Honest gaps

1. **No backend integration in any template.** All CTAs open `mailto:`
   or anchor to `#subscribe`. Real form handling is left to the
   integrator.
2. **All copy is example copy**, written in the voice each artefact
   would want, but not factual. Specimen records in Compound Eye are
   real European beetle species but IDs and dates are illustrative.
   Weather diary in Pressure Front is illustrative. Wall-label medium
   and accession numbers in Exhibition are formatted to museum
   convention but invented. Magazine leaves in Folio are placeholder
   editorial copy.
3. **No analytics, no tracking, no cookies, no consent banners.** Left
   clean on purpose.
4. **Two references not built.** Lily Pond and Factory Grid — reasons
   given in v2 STATUS above. The EDN files document what would be built.
5. **v3 templates contain no real images.** Exhibition's seven artworks
   are CSS-painted plates honest about being placeholders. Broken
   Window's "outside" cobalt is a flat gradient, not a painted sky.
   Integrators replace plate backgrounds with real `background-image:
   url(...)`.
6. **`hanging-punctuation` in Fresco is Safari-only at present.** The
   visual still works on Chrome/Firefox; Safari users get the optical
   subtlety.
7. **Drop-cap in Fresco and Folio uses CSS float fallback on
   Chrome/Firefox** until they ship `initial-letter`. Slightly less
   precise baseline than the spec'd version on Safari.
