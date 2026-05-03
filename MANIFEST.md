# Wix Template Library — Manifest (v2 + v3)

_v2: outside the box — painters and nature as design vocabulary._
_v3: real-reference batch — designed against shipping app screens via the Lazyweb MCP, then taken further than the convention._

| # | Slug | Reference | Status | Use case | EDN |
|---|------|-----------|--------|----------|-----|
| I | `composition-vii` | Kandinsky, *Composition VII* (1913) | `built` | Manifesto / argument page where rhythm matters more than scroll | `composition-vii.edn` |
| II | `seagram` | Rothko, *Seagram Murals* (1958–59) | `built` | High-conviction landing where the offer is felt before it's read | `seagram.edn` |
| III | `compound-eye` | Insect compound eyes, beetle iridescence | `built` | Specimen catalogue / scientific instrument / data dashboard | `compound-eye.edn` |
| IV | `pressure-front` | Synoptic meteorology — fronts, isobars | `built` | Process / journey / longread with natural drama | `pressure-front.edn` |
| V | `lily-pond` | Monet, *Water Lilies* (1914–26) | `spec` | Ambient portfolio / archive | `lily-pond.edn` |
| VI | `factory-grid` | Warhol, *Marilyn / Soup Cans* (1962) | `spec` | Repetition catalogue | `factory-grid.edn` |
| VII | `murmuration` | Bird V-formations, plumage iridescence | `built` | Movement / event / flock-arrival page | `murmuration.edn` |
| VIII | `broken-window` | Real 404 pages (mojipop, blinkist, mint-mobile, robinhood) — the 404 reframed as a hung painting whose glass is broken | `built` (v3) | Error page (404) for sites whose tone allows considered wit | `broken-window.edn` |
| IX | `fresco` | doji.com/manifesto, are.na editorial × the typographic architecture of an illuminated page | `built` (v3) | Manifesto / values / public letter / charter — any page whose argument is so strong imagery would weaken it | `fresco.edn` |
| X | `exhibition` | artsy.net "Understated" × museum wall-label conventions (Tate, MoMA, Whitney) | `built` (v3) | Catalogue / collection / curated range / serious portfolio where every item deserves typographic respect | `exhibition.edn` |
| XI | `folio` | Wired magazine, Boston Globe, Financial Times life&arts × printed-journal architecture (running heads, folios, plate-bars) | `built` (v3) | Magazine / journal / literary review / internal newsletter treated as publication | `folio.edn` |

## Status meanings

- `built` — gallery-grade. Ships at full conviction. Each unmistakably its
  reference applied to a website, not "modern web design".
- `spec` — EDN written with full design vocabulary; HTML deliberately not
  built. See per-template `STATUS.md` for the specific reason (browser
  support gate, or the design discipline requires real content to honour).

## Sovereign's standing rule

> Structural variation is the test. Two slugs that can be made identical
> by swapping fonts and colours are one slug. If the answer to "what's
> this template?" is "modern web design" rather than "the Kandinsky one"
> / "the Rothko one" — it doesn't ship.

v2 honours this rule. See `STATUS.md` for the honest assessment.

## Chrome-targeted templates

`murmuration`, `fresco` (marginalia rail) and `exhibition` (anchored wall-label popovers) and `folio` (scroll-driven leaf reveals) all enrich on Chrome / Edge / Brave / Antigravity 115+ and degrade honestly elsewhere. None hides content as a side-effect of progressive enhancement. Each template's `STATUS.md` documents the exact gate and what the fallback looks like. Matt's stack is Chromium-throughout (Antigravity is a Chromium fork), so this was the right place to spend.

## v1 → v2 → v3

v1 shipped eight slugs (`manifesto-spread`, `landing-protocol`,
`data-room`, `event-grid`, `portfolio-shelf`, `longread-journal`,
`policy-brief`, `console-card`). All were structurally distinct in DOM
terms but lived in shared web-design vocabulary — the "one template in
eight palettes" failure mode. v2 replaced them with seven references
from painting and nature; five built, two honestly spec.

v3 (this batch) is informed by **real shipping app screens** queried via
the Lazyweb MCP — 257K screens across categories. The discipline: pick
archetypes whose *real* shipping designs are RICH (high variation, room
for distinctive moves) rather than POOR (monoculture). Per-template
`STATUS.md` lists every Lazyweb reference (companyName, siteId, pageUrl)
and what specific design move each contributed. Four shipped — they
took the conventions a step further (broken-glass 404, illuminated-page
manifesto, museum-hang catalogue, letterpress-folio magazine). Pricing
pages, podcast pages, newsletter signups and personal portfolios were
queried and rejected: their categories are monoculture and would have
produced skeletons.
