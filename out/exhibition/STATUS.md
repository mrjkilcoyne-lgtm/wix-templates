# Exhibition — STATUS

**Status**: built · 25.4 KB · single self-contained HTML file (Google Fonts only). Verified at 1440px and 420px viewports in Chrome 147 (mobile breakpoint drops the subgrid sight-line for a clean stack — verified after first-attempt subgrid-collapse bug was fixed).
**Reference**: artsy.net/collection/understated (perfectly aligned grid of paintings on white wall, museum captions); museum wall-label typography conventions (Tate, MoMA, Whitney).
**Use case**: any catalogue page where each item deserves a wall-label rather than an e-commerce card. Galleries, collections, archives, curated product ranges, photography portfolios where each piece carries scholarly weight, exhibition microsites. Drop-in: replace the seven CSS-painted plates with images, rewrite the seven `.label` blocks.

## Distinctive move

The reference is "grid of artworks with captions". Two specific further moves take this template beyond a Pinterest-clone:

1. **The hang sits on a sight-line.** Every row is a 12-col grid where the *picture rail* (a hairline at row 2) runs across all works in that row, and the *labels* below begin at the same horizontal y-coordinate regardless of plate aspect-ratio. This is true museum hanging: the eye travels horizontally across works, not bounces over a brick layout. Implemented with `display: grid; grid-template-rows: subgrid` on each `.work` so the four template rows (plate / rail / label / credit) align across the row.

2. **Each work carries a real museum wall label** that opens as an anchored popover beside the plate. The wall-label is typographically modelled on actual museum wall-text: italic serif for artist (small caps), italic serif for title with year in a sans tabular suffix, sans-serif credit line with the accession number in muted ochre and tabular figures. The popover is anchored via CSS Anchor Positioning (`position-anchor: --w-N` matching `anchor-name: --w-N` on the plate) so it sits at the right edge of the artwork, top-aligned to it. On unsupported browsers, the popover falls back to absolute right-of-plate positioning; on narrow viewports it collapses inline below the work.

The seven artworks are CSS-painted (gradients, conic, nested pseudo-elements) so the page is honest about being a template. They are *deliberately different* from each other — colour-field, hatch-monochrome, nested-square Albers, sea-horizon, indigo monolith, two-tone diagonal, fresco fragment — none can be made to look like another by swapping colours alone. (This is the same Sovereign rule that v2 bound itself to: no colour-swap variations.)

## References (Lazyweb)

| Company | siteId | pageUrl | What it contributed |
|---|---|---|---|
| artsy | 17335 | https://www.artsy.net/collection/understated | The single strongest reference — perfect grid of paintings on white with museum captions. Visually inspected. Confirms that the gallery-grid + serious caption is a *shipped* convention, not aspirational. |
| are:na | 14307 | https://www.are.na/bruno-szenk/channels | Project detail page with grid of image thumbnails — counter-reference for "infinite scroll grid without architecture" |
| bbc | 10527 | https://www.bbc.com/arts | Editorial arts feed with grid-based cards — confirms the editorial register, but with image-led cards rather than works |
| lume | 18648 | https://www.stateofplaygames.com/interactive-art-gallery | Project case-study with sectioned image grid |
| disneyland | 15229 | https://disneyland.disney.go.com/attractions/disneyland/disney-gallery | Visually inspected — counter-evidence (the *theme-park* take on "art gallery" — captions absent, marketing dominant) |
| nicolas-delaroche | 160550 | https://www.nicolasdelaroche.com/ | Panoramic gallery interior — reminded me the *room* itself is a design choice; influenced the wall-light gradient on body |
| josh-sender | 160417 | https://www.joshsender.com/projects/ | Photography portfolio with serious captions |
| gallery-guide-vienna | 158478 | https://galleryguide.at/institutions/mumok/ | Museum-app discovery page — confirms institutional context |
| cnn | 11909 | https://www.cnn.com/style/arts | Arts editorial — the magazine register, NOT what this template is |
| boston-globe | 13547 | https://www.bostonglobe.com/magazine/ | Editorial restraint reference (multi-section magazine layout) |

## CSS techniques used

| Technique | Where |
|---|---|
| `display: grid; grid-template-rows: subgrid` | Each `.work` shares the row's plate / rail / label / credit rows so labels align across the hang |
| **CSS Anchor Positioning** (`anchor-name`, `position-anchor`, `anchor()`) | Wall-label popover anchors to the artwork plate's right edge |
| `@supports (anchor-name: --x)` fallback | Static absolute positioning on unsupported browsers; inline collapse on narrow viewports |
| `aspect-ratio` (`--ar` custom property) | Per-plate aspect: wide, portrait, tall, square — drives the variety of the hang |
| `conic-gradient` | The two-tone diagonal Kelly-derivative artwork |
| Layered `radial-gradient` and pseudo-elements | The Albers, fresco-fragment, ochre-field, indigo-monolith works |
| `repeating-linear-gradient` | The Celmins-derivative hatch monochrome |
| `font-variation-settings` | Inter Tight weights for sans-stack precision |
| `font-feature-settings: "tnum"` | Tabular figures on the accession numbers |
| `mix-blend-mode: multiply` | Plaster grain over the wall |
| Custom `:focus-visible` ring | Black inset on plate; double-ring on popover button |
| `text-wrap: balance` | Curatorial headline and lead docent paragraph |
| `prefers-reduced-motion` honoured | Plate hover-lift suppressed |

## Browser support gate

**Target**: Chrome / Edge / Brave / Antigravity 125+ for full anchored popovers; Safari 16.4+ and Firefox 128+ for fallback popover positioning (still right of plate, just not anchored to it). Subgrid: Safari 16.0+, Firefox 71+, Chrome 117+.

| Feature | Chrome | Safari | Firefox | Fallback |
|---|---|---|---|---|
| CSS Anchor Positioning | 125+ ✓ | not yet | not yet | Static absolute right-of-plate; popover still opens, just doesn't track the plate's exact y |
| Subgrid | 117+ ✓ | 16.0+ ✓ | 71+ ✓ | Without it, labels still align — just less perfectly when row heights differ |
| `aspect-ratio` | 88+ ✓ | 15+ ✓ | 89+ ✓ | required |
| `conic-gradient` | 69+ ✓ | 12.1+ ✓ | 83+ ✓ | required for the Kelly-derivative work |
| `font-variation-settings` | universal | universal | universal | required |
| `font-feature-settings` | universal | universal | universal | required |

## `prefers-reduced-motion`

- The plate hover-lift transform is suppressed; plates stay flush.
- The plate-hover shadow change is suppressed.

The popover open/close is still functional — that is interaction, not motion.

## Honest gaps

1. **No real artworks.** Seven CSS-painted plates that are honest about being placeholders. Integrator replaces `.plate--I` through `.plate--VII` background with `background-image: url(...)` to drop in real images.
2. **Wall-label copy is illustrative** but written in true museum-label register (artist · title (year) · medium · dimensions · accession). Integrator rewrites; the typography handles whatever they put in.
3. **Accession numbers are illustrative** (ACC. 2026·07·001 etc.). A real institution would use their own format.
4. **Audio guide stop counts in docent panel are illustrative.** No real audio.
5. **No analytics, no consent banner.** Left clean.
6. **The popover is one-at-a-time, click-to-open** with Escape and click-outside-to-close. Hover-to-open was rejected because museum visitors aren't always clicking by accident.

## File size

| | |
|---|---|
| `index.html` | 25.4 KB |
| External | Google Fonts (Cormorant Garamond + Inter Tight) |
| Images | none |
| JS | 22 lines, vanilla, popover open/close + Escape handling |

Well under the 100 KB ceiling.

## Why this isn't "a Pinterest grid with captions"

A Pinterest grid bricks works to fill space; this hang sets works on a horizontal sight-line and lets row-alignment carry the rhythm. A Pinterest caption is "title · price"; this caption is artist (italic small-caps) · title with italic year · medium · dimensions · accession in tabular ochre. A Pinterest hover opens a product card; this hover reveals an `i` button that opens a true museum wall-label, anchored to the work's right edge. Strip the subgrid sight-line, the wall-label typography, and the anchored popover, and you have a grid; with them, you have a hang.
