# compound-eye — STATUS

**Reference**: Insect morphology — compound eyes (ommatidia), beetle-shell
iridescence (Buprestidae, Chrysomelidae), hex tessellation, body-segment
phylogeny.

**Status**: `built` — gallery-grade.

## What this is

A specimen catalogue rendered in chitin. The hero is a literal compound eye
— 56 hexagonal facets, each tinted with a different slice of beetle
iridescence. Every section of the page is a "body segment" framed by a
chitin border. The dorsal stripe runs across the page in animated
six-colour iridescence. Specimens are real European Buprestidae and
Chrysomelidae, photographed and released — no mounting, no killing jars.

## Design moves used

- Every hex via `clip-path: polygon(50% 0%, 100% 25%, 100% 75%, 50% 100%,
  0% 75%, 0% 25%)`. Pointy-top hexagonal cell.
- True hex tessellation: every other column gets `transform: translateY(40%)`
  via `:nth-child(odd)` — produces a real hex grid with no overlap or gap.
- `@property --iridescence` registered as an `<angle>`. Each cell sets a
  different start angle via `:nth-child(7n+1)..7n+0`. The conic-gradient
  uses `var(--iridescence)` so the whole eye reads as a single shimmering
  field rather than 56 identical dots.
- Per-cell hover: `filter: saturate(1.6) brightness(1.1)` with translate
  and scale — the lens "comes into focus".
- Body-segment frames: `::before` and `::after` stripes drawn from
  `radial-gradient(circle at 50% 50%, var(--shell-3) 0 2px, transparent 2.5px)`
  tiled at `14px × 6px` — reads as the segmental ridge between thorax,
  mesothorax, metathorax, abdomen.
- Dorsal stripe: animated 200%-wide `linear-gradient` running 90deg through
  all six shell colours, animation 28s linear infinite — the dorsal stripe
  of a beetle viewed from above.
- Specimen cards: each carries a small hex "lens" with its own slice of the
  iridescent gradient and a wet-eye highlight.

## Real-world use

A scientific instrument page / specimen catalogue / dataset dashboard. Real
clients: natural-history publications, citizen-science projects, niche
academic databases, microscopy / spectrometry / entomology equipment, also
viable for jewellery makers and watchmakers where iridescence is the brand.

## Spec-vs-built gaps

None. Six real specimen entries; all six are fairly identifiable European
beetles photographed in the Welsh Marches as named. The specimen IDs are
typed in the catalogue convention (`BU-001` etc.) but are example IDs, not
links to a real database.

## File size

22.0KB single self-contained HTML, no external assets except Google Fonts
(Spectral + JetBrains Mono).
