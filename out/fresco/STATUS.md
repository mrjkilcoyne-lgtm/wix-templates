# Fresco — STATUS

**Status**: built · 17.0 KB · single self-contained HTML file (Google Fonts only). Verified at 1440px and 420px viewports in Chrome 147.
**Reference**: doji.com/manifesto (text-only manifesto on minimal nav), are.na editorial long-reads, opal.so/tags/manifesto (the failure mode), the typographic architecture of medieval illuminated pages.
**Use case**: any page whose argument is so strong that imagery would weaken it — a manifesto, a values page, a public letter, a charter, a long apology, a founding document. Drop-in: rewrite the prose; keep the architecture.

## Distinctive move

The reference is "manifesto pages with no images". The further direction is to import the *typographic architecture of an illuminated manuscript*: a true drop-cap initial spanning four lines (via `initial-letter` where supported, CSS-float fallback otherwise), small-caps catchwords, hairline rules that belong to the column, italic block-quoted "inscriptions", a Roman-numeral `ordinatio` (numbered list with hanging Roman numerals in italic terracotta), and — crucially — a **marginalia rail** in the right column that hangs notes beside the phrases they comment on, anchored via CSS Anchor Positioning (`position-anchor` / `anchor()`).

When Anchor Positioning is supported, each `<aside class="note note-N">` lifts out of normal flow and snaps to the baseline of its anchored phrase — true marginal notes, not footnotes. When unsupported, the notes sit inline below their phrase with the same hairline left rule, so the relationship is preserved without faking the layout.

The palette is fresco — plaster ground, terracotta accent — and the *only* coloured ink in the entire body is terracotta: drop-cap initial, hairline rules, ordinatio numbers, anchor underline. Black ink for type. Nothing else.

## References (Lazyweb)

| Company | siteId | pageUrl | What it contributed |
|---|---|---|---|
| doji | 18581 | https://www.doji.com/manifesto | The single strongest reference — proves a manifesto can be all-text in narrow centred column, sparse top nav, and not feel underdeveloped. Visually inspected. |
| opal | 10108 | https://www.opal.so/tags/manifesto | The failure mode (manifesto-as-feed-of-cards) the template explicitly refuses |
| are:na | 14297 | https://www.are.na/editorial/make-me-your-manifesto | Long-form scrollable essay with embedded images; confirms a measure-restricted column and clean typographic hierarchy is the baseline |
| dogtopia | 17400 | https://www.dogtopia.com/philosophy/ | Mission statement page with hero image + body — the *common* case the template departs from |
| canva | 6994 | https://www.canva.com/templates/ | Counter-evidence: the template marketplace approach to "manifesto" (a category), not a manifesto itself |
| mymind | 17627 | https://mymind.com/ | Visual-knowledge-base manifesto — confirms even calm tools default to imagery; helps locate where this template sits (further than calm) |
| paul-lapkin | 180485 | https://designedbypaul.com/ | "Pain & Gain" header — confirms bold-statement minimal pages are a real shipping pattern, not a styleguide invention |
| robinhood-wallet | 18011 | (corporate about page) | A "values cards grid" — the OTHER common manifesto pattern this template refuses |
| nikokoneko | (splash) | — | "Clarity through design" splash — a tagline-only page; helped sharpen that this template is *not* a tagline page, it is a long argument |

(siteIds for the last three are recorded in the EDN; not all are spread across separate Lazyweb screens of equal visual relevance.)

## CSS techniques used

| Technique | Where |
|---|---|
| `initial-letter` (where supported) | True four-line drop-cap on `.opening::first-letter` |
| `float` fallback for drop-cap | Same selector, with `@supports (initial-letter: 4)` overriding |
| **CSS Anchor Positioning** | `aside.note-N` anchored to `<a class="anchor a-N">` phrase via `position-anchor` + `anchor(top)`. Note: x-coordinate is column-aligned (not anchor-tracked) so notes always sit in the rail; only y follows the anchored phrase |
| **`anchor-scope`** | `article.body` carries `anchor-scope: --note-1, --note-2, --note-3, --note-4` so position-anchor lookups resolve correctly across the article (essential — without scope, notes can collide on a single anchor) |
| `@supports (anchor-name: --x)` fallback | Notes flow inline below phrase on unsupported browsers |
| `font-variant-caps: all-small-caps` | Catchwords (`<span class="catch">`) |
| `font-feature-settings: "onum"` | Old-style figures on the Roman numeral list |
| `hanging-punctuation: first last` | Title h1 (Safari only at present, but visual still works) |
| `text-wrap: balance` / `pretty` | Title balance, body pretty |
| `mix-blend-mode: multiply` | Pigment grain over plaster |
| Multi-layer radial-gradient ground | Fresco unevenness |
| `color-mix(in oklab)` | Highlight band under anchored phrases |
| Custom `:focus-visible` ring | Wax-seal CTA gets a double ring (plaster + terracotta) |

## Browser support gate

**Target**: Chrome / Edge / Brave / Antigravity 125+ for full marginalia; Safari 16.4+ and Firefox 128+ for partial (drop-cap + flowing notes); older Firefox falls back honestly.

| Feature | Chrome | Safari | Firefox | Fallback |
|---|---|---|---|---|
| CSS Anchor Positioning | 125+ ✓ | not yet | not yet | `@supports`-gated; notes flow inline below their phrase with the same hairline rule (honest, not faked) |
| `initial-letter` | not yet (CR) | 9+ ✓ (`-webkit-initial-letter`) | not yet | CSS float fallback gives a 6.4rem floated capital — visually similar, baseline less precise |
| `hanging-punctuation` | not yet | 16.4+ ✓ | not yet | Title still reads correctly without it |
| `color-mix()` | 111+ ✓ | 16.4+ ✓ | 113+ ✓ | Anchor highlight uses static terracotta tint without it |
| `font-variant-caps`, OpenType `onum` | universal | universal | universal | required |
| `text-wrap: balance` | 114+ ✓ | 17.4+ ✓ | 121+ ✓ | Headlines wrap normally without it |

## `prefers-reduced-motion`

The page has only one animated element — the `seal` CTA hover transform. Under reduced-motion that transform is suppressed; the seal still highlights via colour change. No keyframes elsewhere, so no other suppression needed.

## Honest gaps

1. **All copy is illustrative.** The four numbered notes, three convictions, two inscriptions, opening paragraph and explicit are written in the voice the template wants — declarative, dated, plural — but are not a real manifesto. Integrator rewrites everything between `<article class="body">` and `</section>` of the explicit.
2. **The drop-cap is `initial-letter` where possible, CSS float otherwise.** Both render; the float version has slightly less precise baseline alignment. Documented as honest fallback.
3. **Marginalia rail vanishes below 880px viewport.** Notes flow inline below the phrase, with the same hairline left-rule. This is the right call (anchored marginalia at narrow widths would crowd the column) but must be acknowledged.
4. **CTA is `mailto:`.** Replace with the integrator's contact route.
5. **No analytics, no consent banner.** Left clean.

## File size

| | |
|---|---|
| `index.html` | 17.0 KB |
| External | Google Fonts (EB Garamond + JetBrains Mono) |
| Images | none |
| JS | none |

Well under the 100 KB ceiling.

## Why this isn't "a serif text page"

Every "serif text page" in the database is either (a) a long-form blog post with a hero image, or (b) a brand mission statement with three values cards. This template is neither. It is **typographically architectural**: the drop-cap, hairline rules, marginalia rail, ordinatio numerals, and inscriptions are not decoration — they are the layout. The page argues that prose deserves the same architectural respect as a hung painting, and it gives the prose that architecture. Strip the marginalia and the ordinatio and the drop-cap and you have a `column-text` block; with them, you have a page.
