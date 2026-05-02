# Wix Template Library

> v2: outside the box. Painters and nature as design vocabulary.

Seven landing-page artefacts, each driven by ONE conceptual reference.
Four built to gallery-grade; three spec'd with full design vocabulary
awaiting either browser support or real content.

| # | Slug | Reference | Status |
|---|------|-----------|--------|
| I | `composition-vii` | Kandinsky, *Composition VII* (1913) | built |
| II | `seagram` | Rothko, *Seagram Murals* (1958–59) | built |
| III | `compound-eye` | Insect compound eyes, beetle iridescence | built |
| IV | `pressure-front` | Synoptic meteorology | built |
| V | `lily-pond` | Monet, *Water Lilies* (1914–26) | spec |
| VI | `factory-grid` | Warhol, *Marilyn* (1962) | spec |
| VII | `murmuration` | Bird V-formations | spec |

Each built artefact is a single self-contained HTML file under 25 KB
(comfortably below the 100 KB ceiling), no JS frameworks, no external
assets except Google Fonts.

## Read first

- [`STATUS.md`](STATUS.md) — total memory used, CSS techniques table,
  browser-support gates, honest gaps.
- [`MANIFEST.md`](MANIFEST.md) — catalogue.
- [`out/index.html`](out/index.html) — open in a browser; click each card.
- Per-template `out/<slug>/STATUS.md` — design moves, real-world use,
  spec-vs-built gaps.
- Per-template `templates/<slug>.edn` — palette, type, design moves,
  anti-patterns, browser gates. Treat these as the canonical reference
  documents for v2.

## Quick start (just open them)

```bash
cd out/
python3 -m http.server 8765
# → http://localhost:8765
```

Or open `out/index.html` directly.

## Drop into Wix

Each `out/<slug>/index.html` is a self-contained HTML file. In Wix:
**Add → Embed → HTML iframe → Code mode**, paste the file contents.
No build step on the Wix side, no external runtime, no framework.

## Layout

```
wix-templates/
├── README.md                  # this file
├── MANIFEST.md                # the catalogue
├── STATUS.md                  # the honesty pass
├── templates/                 # one EDN per reference (canonical design doc)
│   ├── composition-vii.edn
│   ├── seagram.edn
│   ├── compound-eye.edn
│   ├── pressure-front.edn
│   ├── lily-pond.edn          (spec)
│   ├── factory-grid.edn       (spec)
│   └── murmuration.edn        (spec)
├── out/                       # the artefacts
│   ├── index.html             # gallery / linkroll
│   ├── composition-vii/index.html + STATUS.md
│   ├── seagram/index.html + STATUS.md
│   ├── compound-eye/index.html + STATUS.md
│   ├── pressure-front/index.html + STATUS.md
│   ├── lily-pond/             (spec marker page + STATUS)
│   ├── factory-grid/          (spec marker page + STATUS)
│   └── murmuration/           (spec marker page + STATUS)
├── gen/                       # Babashka pipeline (retained from v1)
│   └── README.md              # see for v1 → v2 reasoning
└── _meta/                     # COORDINATION rules
```

## v1 → v2

v1 shipped eight slugs (`manifesto-spread`, `landing-protocol`,
`data-room`, `event-grid`, `portfolio-shelf`, `longread-journal`,
`policy-brief`, `console-card`). All were structurally distinct in DOM
terms but lived in shared web-design vocabulary — "one template in eight
palettes" failure mode.

v2 replaces them entirely with seven references drawn from painting and
nature. The Babashka pipeline at `gen/` is retained but no longer
generates v2 artefacts (the v2 visual languages don't fit a common
section-type renderer without flattening them back to web-skeleton). EDN
files in `templates/` are now canonical *design reference documents* —
palette, typography, design moves, anti-patterns. See `gen/README.md`.

## The hard rule

> Structural variation is the test. If the answer to "what's this
> template?" is "modern web design" rather than "the Kandinsky one" /
> "the Rothko one" / "the wing-formation one" — it doesn't ship.

This lives in `_meta/COORDINATION.md`. v2 honours it. See `STATUS.md` for
the honest assessment.
