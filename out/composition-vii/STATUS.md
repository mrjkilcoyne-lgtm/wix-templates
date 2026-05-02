# composition-vii — STATUS

**Reference**: Wassily Kandinsky, *Composition VII* (1913), and his Bauhaus
treatise *Point and Line to Plane* (1926).

**Status**: `built` — gallery-grade.

## What this is

A manifesto page where geometry is the argument and type fills in around it.
Three movements (overture / andante / coda) instead of three sections. The
opening orbit — animated conic-gradient sun, hard-light cobalt triangle,
vermilion bar slicing across both — is not decoration. It is the proposition
of the page. The text says so explicitly in the andante. If you read the
words and miss the geometry, you have only heard the libretto.

## Design moves used

- `@property --hue-orbit` and `--triangle-tilt`, animated conic-gradient on
  the sun (38s cycle), tilt-breath on the triangle (12s alternate).
- `mix-blend-mode: hard-light` on the cobalt triangle so it interacts with
  the sun colour underneath instead of sitting on top.
- CSS Grid with named-line areas (`edge-l field-l centre field-r edge-r`)
  for asymmetric Bauhaus weight; absolute positioning for the geometry.
- Per-paragraph "score" marks in the andante margin — circle, triangle,
  square, ring, bar — as visual rhythm aligned to text rhythm.
- Pull-quote breaks the column entirely, set on a horizontal canary band
  edge-to-edge, blockquote in display weight.
- Coda: 12×8 grid stage with three radial-gradient blooms in screen blend
  mode, big shapes (60vmin border-circle, 46vmin clip-path triangle) at the
  edges. Tilted-press CTA hover.

## Real-world use

A manifesto / argument page where rhythm matters more than scroll. Suitable
for: think-tank position papers, founder essays, movement charters,
conference keynote micro-sites.

## Spec-vs-built gaps

None. The orbit, the score, the pull-quote, the coda all ship as designed.
The only conscious limitation is on `prefers-reduced-motion` where the
orbit and tilt-breath halt; the static composition is already the work.

## File size

19.4KB single self-contained HTML, no external assets except Google Fonts
(Bebas Neue + Space Grotesk).
