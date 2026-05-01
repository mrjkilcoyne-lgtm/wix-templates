(ns tardai.types
  "Shape definitions for the template grammar.

   A template is an EDN map of the following shape:

     {:slug      \"manifesto-spread\"
      :category  \"personal-brand\"
      :title     \"Title shown in <title>\"
      :tagline   \"One-line distinctive\"
      :status    :built | :spec | :scaffold | :placeholder
      :tokens    {...}                ; per-template design tokens, NOT shared
      :head      [...]                ; extra <head> entries (Google fonts etc)
      :body      [...]                ; vector of sections, each section a map
                                      ; with :type and type-specific keys
      :scripts   [\"...\"]            ; raw JS snippets, only when structurally needed
     }

   The renderer (tardai.render) dispatches on :type per section. Section types
   currently understood:

     :essay         long-form prose with pull-quotes
     :hero+cta      one big hero, headline, sub, CTA
     :protocol      numbered full-width frames
     :gate          email capture above the fold
     :tabs          three anchor sections (data-room thesis/traction/terms)
     :calendar-grid event cards laid out by date
     :rsvp-form     plain <form>, no modal
     :masonry       portfolio masonry, asymmetric
     :issue-cover   publication issue dominant block
     :archive-tree  collapsible by year
     :marginalia    longread block with side-notes
     :exec-summary  policy-brief executive summary
     :argument      policy-brief argument body
     :recs          recommendations list
     :refs          references / citations block
     :fake-console  faux dashboard above-fold for console-card
     :pricing-strip price + what-it-is summary
     :placeholder   honest placeholder (testimonials/logos blocked here)

   The point of this file is documentation. It is loaded for its docstring; the
   renderer does not require a registry to dispatch — it uses a multimethod.")
