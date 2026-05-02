# seagram — STATUS

**Reference**: Mark Rothko, *Seagram Murals* (1958–59) and the Houston Chapel
(1971). The late colour-field period.

**Status**: `built` — gallery-grade.

## What this is

A high-conviction landing in three viewport-tall colour bands. Almost no
text. The offer is felt before it is read. The whole page is a meditation;
the only interactive element is a single CTA in the third band.

The fictional offer used to demonstrate the template — "a one-afternoon
strategy sitting at £4,800, refundable if nothing moves" — is *example
content*, not a real product. (Real-world honesty rule: the next person who
adapts this template should write their own offer.)

## Design moves used

- Each band is built from FOUR layered radial-gradients: frame ellipse,
  two off-centre bleed gradients, and the core ellipse defining the field.
  Solid background colour sits underneath as fallback.
- Grain via repeating radial-gradient dot pattern at 4-5-7px multiples,
  `mix-blend-mode:multiply`, opacity .85. Reads as canvas tooth.
- Breath: `::after` pseudo-element with `blur(28px) saturate(1.05)` and a
  22s alternate animation translating ±1.4% and scaling 1.02→1.04.
  Almost-imperceptible motion that gives the field life.
- Frame fades top and bottom of each band in `currentColor` at .16 opacity,
  making the wall around the field explicit.
- 6px `#0a0507` thresholds between bands — they read as three paintings,
  not one painting in three colours.
- Single CTA per band. Border `1px currentColor`. Hover inverts to
  `currentColor` background with charcoal text, letter-spacing widens
  `.36em → .42em` (the threshold opening).

## Real-world use

A high-conviction landing where the offer is felt before it is read. Real
clients: solo psychotherapists, expensive single-creator commission
practices, niche consultancies, anyone whose price implies the customer
should feel the room before reading the price.

## Spec-vs-built gaps

None. Three bands ship as designed. Wall colophon at the foot is brief and
deliberate.

## File size

12.5KB single self-contained HTML, no external assets except Google Fonts
(Cormorant Garamond).
