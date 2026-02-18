;; =============================================
;; THE AGENTIC SHIFT — Interactive Timeline
;; Scittle + Reagent (browser-only)
;; =============================================

;; --- Categories ---
(def categories
  {:coding         {:label "Coding"         :color "#39FF14"}
   :analytics      {:label "Analytics"      :color "#00D4FF"}
   :product        {:label "Product"        :color "#FF6B35"}
   :design         {:label "Design"         :color "#BD00FF"}
   :strategy       {:label "Strategy"       :color "#FFD700"}
   :infrastructure {:label "Infrastructure" :color "#FF1744"}
   :market         {:label "Market"         :color "#FFFFFF"}
   :autonomous     {:label "Autonomous"     :color "#00FFA3"}
   :multimodal     {:label "Multimodal"     :color "#FF69B4"}
   :orchestration  {:label "Orchestration"  :color "#FF9500"}
   :economics      {:label "Economics"      :color "#00E5FF"}
   :reasoning      {:label "Reasoning"      :color "#39FF14"}})

;; --- Workshop Specific Data ---
(def workshop-agenda
  [{:time "9:30" :title "Arrival / Coffee" :detail "" :duration "3 min"}
   {:time "9:33" :title "Ice Breaker" :detail "Touch base" :duration "15 min"}
   {:time "9:48" :title "AI Roundup" :detail "Last 6 months events" :duration "10 min"}
   {:time "9:58" :title "Delta Experiment" :detail "Results walk-through" :duration "15 min"}
   {:time "10:13" :title "Presentations" :detail "Sharing knowledge" :duration "10 min"}
   {:time "10:23" :title "BREAK" :detail "Break" :duration "5 min"}
   {:time "10:28" :title "Solo Work" :detail "Practical learnings & patterns" :duration "5 min"}
   {:time "10:33" :title "Group Work" :detail "Share and document on Miro" :duration "20 min"}
   {:time "10:53" :title "Presentations" :detail "Share highlights" :duration "20 min"}
   {:time "11:13" :title "Presentation" :detail "" :duration "2 min"}
   {:time "11:15" :title "END" :detail "" :duration ""}])

(def logistics-schedule
  [{:month "March" :speaker "You? (Or I'll take the lead!)" :status "Kick-off"}
   {:month "April" :speaker "Hequ" :status "Confirmed"}
   {:month "May/June" :speaker "Open Slots" :status "Sign up on Notion"}
   {:month "August" :speaker "Post-Summer Re-start" :status "Sign up on Notion"}])

(def workshop-slides
  [{:id :start :title "Workshop Agenda" :type :agenda}
   {:id :slide1 :title "Internal View (Oct 2025)"
    :type :text
    :content [{:title "The Consensus"
               :text "The flock agreed on a 'Cyborg' future. We survive by directing AI, not competing with it. We fail if we remain middlemen for logic that is now free."}
              {:title "The Strategic Split"
               :text "Efficiency: Focus on doing the current job faster.\nTransformation: Abandoning the current job to sell 'Cognitive Fitness' or 'Agent Farms'."}
              {:title "The Talent Crisis"
               :text "The 'Junior' role is fundamentally broken. No path to seniority through routine tasks. Must hire for architectural judgment immediately."}]}
   {:id :slide2 :title "External Reality (Feb 2026)"
    :type :text
    :content [{:title "The Shift to Agency"
               :text "AI moved from 'chatting' to 'operating'. Autonomous Execution (OpenAI Operator, Claude Computer Use) allows models to navigate GUIs."}
              {:title "The Validation of Fear"
               :text "The 'Junior Gap' is no longer a theory. Entry-level hiring collapsed by 67%. The 'Slop Backlash' means quality is now a rare asset."}
              {:title "The Verdict"
               :text "The 'Junior Gap' is now a hiring freeze. Those still billing by the hour are competing with $0.01 API calls."}]}
   {:id :slide3 :title "Strategic Takeaways"
    :type :list
    :items [{:title "1. Price the Outcome"
             :text "Stop selling time. Switch to fixed-value pricing for 'deployed capabilities'."}
            {:title "2. Governance as a Service"
             :text "Building is easy; governing is hard. Our new product is the 'Guardrail'."}
            {:title "3. Hire for Architecture"
             :text "Hire experts who can oversee 10 agents. The new role is 'Agent Orchestrator'."}
            {:title "4. Build the 'Agent Farm'"
             :text "Standardize methodologies into proprietary AI agents."}
            {:title "5. Own the Filter"
             :text "In an era of infinite 'slop', we sell judgment. We are the 'Human-in-the-Loop' guarantee."}]}
   {:id :slide4 :title "The Delta Experiment"
    :type :text
    :content [{:title "Measuring the Shift"
               :text "We performed the same internal survey in October 2025 and February 2026.\n\nNow, let's look at the delta."
               :link "https://clojure-survey.replit.app/"
               :link-text "Start Delta Experiment"}]}



   {:id :slide5 :title "The Vision: Sharing Knowledge"
    :type :text
    :content [{:title "Level Up Your 8-bit Arsenal"
               :text "\"If you can't explain it simply, you don't understand it well enough.\""}
              {:title "The Concept"
               :text "Born from our Copenhagen session, we are merging our best ideas into one recurring powerhouse event.\n\nGoal: Crystallize our AI expertise and build a Ready-to-Go Portfolio."}
              {:title "The \"Why\""
               :text "Mastery: Preparing a talk is the fastest way to truly own a subject.\nAsset Creation: Polished presentations you can pull out of your pocket for clients."}
              {:title "The Future"
               :text "We start internal, we practice, and eventually, we open the gates to the world."}
              {:title "The Metaphor"
               :image "shearing-sheep.avif"
               :caption "The Guardian: It is more cruel not to shear a sheep than to do so."}]}

   {:id :slide6 :title "The Logistics"
    :type :custom-table
    :table-data logistics-schedule
    :headers ["Month" "Speaker" "Status"]
    :content [{:title "Pick Your Flavor (15–30 Mins)"
               :text "• The TED Talk: Narrative-driven, big-picture.\n• The Fireside Chat: Deep-dive interview.\n• The Show & Tell: Live coding, demos."}
              {:title "Next Step"
               :text "Head over to the Notion Page to claim your month!"
               :link "https://www.notion.so/8bitsheep/Shearing-Kowledge-30b12bf06b6780d4bf70cc1ccc2b1a05--"
               :link-text "Book Your Slot"}]}
   {:id :slide7 :title "Group Work: Best Practices"
    :type :text
    :content [{:title "Phase 1: The Brain Dump (10 min)"
               :text "Discuss and document your individual workflows. Don't just list tools; list mechanics.\n\n• Context Control: How do you feed documentation to an agent so it actually \"reads\" it? (.cursorrules, custom GPTs)\n• The Guardrails: How do you enforce TDD or keep scope small?\n• Managing Backpressure: How do you prevent code flooding? What's your \"stop and check\" trigger?\n• Organization: How do you document generated vs. human logic?"}
              {:title "Phase 2: Synthesis (10 min)"
               :text "Filter your discussion down to 2-3 \"Pro-Tips\" to present.\n\n• What was the most \"Aha!\" moment?\n• Which workflow pattern should everyone adopt tomorrow?"}
              {:title "Miro Tip"
               :text "Keep it simple. Use sticky notes for ideas and a \"Golden Box\" for the final presentation takeaways."}]}])

;; --- Timeline Events ---
(def events
  [{:id 1   :date "Aug 7, 2025"   :category :reasoning
    :title "GPT-5 Launch"
    :tagline "Reasoning capabilities improved by 40%."
    :detail "OpenAI introduced \"Thinking Mode\". The model plans and corrects errors before outputting. This moved baseline capability from general assistance to technical problem solving. Organizations noted that smarter systems require integration, not just data."
    :hover-extra "Architectural change: the model abstracts and error-corrects before generation."
    :table-id :frontier-models
    :sources [{:label "OpenAI" :url "https://openai.com/index/introducing-gpt-5/"}
              {:label "Crescendo AI" :url "https://crescendo.ai/news"}
              {:label "Openfabric AI" :url "https://openfabric.ai/ai-in-2025-milestones-and-what-to-expect-in-2026"}]}

   {:id 2   :date "Aug 15, 2025"  :category :autonomous
    :title "Stanford Virtual Lab"
    :tagline "Multi-agent systems in physical discovery."
    :detail "Stanford and Chan Zuckerberg Biohub tested a multi-agent hierarchy. Principal Investigator bots directed researcher bots. <1% human input required. 90% of drug candidates were viable. Agents can now participate in physical discovery."
    :hover-extra "Agents are now capable of discovering physical knowledge, not just processing information."
    :sources [{:label "ETC Journal" :url "https://etcjournal.com/2025/09/01/three-biggest-ai-stories-in-august-2025/"}
              {:label "ThirdEye Data" :url "https://thirdeyedata.ai/top-25-agentic-ai-use-cases-in-2025/"}]}

   {:id 3   :date "Aug 2025"      :category :analytics
    :title "Qlik AI Study"
    :tagline "Funding exists. Deployment stays low."
    :detail "97% of enterprises funded AI projects. 18% deployed to production. Data quality and access remain barriers. 42% of executives report insufficient internal expertise for scaling."
    :hover-extra "This deployment gap persisted through Q1 2026."
    :sources [{:label "Qlik Study" :url "https://qlik.com/us/company/press-room/press-releases/qlik-2025-agentic-ai-study"}
              {:label "AI Multiple" :url "https://aimultiple.com/agentic-ai-trends"}]}

   {:id 4   :date "Oct 21, 2025"  :category :analytics
    :title "Claude for Excel"
    :tagline "Direct data analysis integration."
    :detail "Anthropic integrated directly with spreadsheets. Users query data in plain language. Analysis and drafting are automated within existing workflows."
    :hover-extra "Tools are moving to where data lives, reducing platform migration friction."
    :sources [{:label "Anthropic" :url "https://anthropic.com"}
              {:label "Supaboard" :url "https://supaboard.ai/blog/top-ai-analytics-tools"}]}

   {:id 5   :date "Oct 25, 2025"  :category :coding
    :title "Pelican SVG Test"
    :tagline "Measuring abstract intent translation."
    :detail "The 'Pelican SVG Test' — code a pelican riding a bicycle — became a benchmark for translating abstract concepts into structure. Simultaneously, Apple closed 'Project Titan' to focus on generative AI."
    :hover-extra "A test of spatial reasoning. Apple's pivot marked a shift from hardware to generative software."
    :sources [{:label "Simon Willison" :url "https://simonwillison.net/tags/pelican-riding-a-bicycle/"}
              {:label "HN: Year in LLMs" :url "https://news.ycombinator.com/item?id=42584400"}]}

   {:id 6   :date "Nov 18, 2025"  :category :multimodal
    :title "Gemini 3 Pro"
    :tagline "1M+ token context window."
    :detail "Google released deep search capabilities. 1M+ token context allows for large-scale document synthesis. Scored 76.2% on SWE-bench Verified."
    :hover-extra "Large context windows enable new analysis tasks previously impossible."
    :table-id :november-convergence
    :sources [{:label "Google Blog" :url "https://blog.google/products/gemini/gemini-3/"}
              {:label "Crescendo AI" :url "https://crescendo.ai/news"}]}

   {:id 7   :date "Nov 19, 2025"  :category :coding
    :title "GPT-5.1 Codex-Max"
    :tagline "Optimized for autonomous issue resolution."
    :detail "OpenAI update targeting autonomous coding and pull requests. Scored 78.0% on SWE-bench Verified. Primary focus: complex refactoring."
    :hover-extra "Released one day after Gemini 3 Pro. Market competition intensified."
    :sources [{:label "HN: AI Coding Report" :url "https://news.ycombinator.com/item?id=42953530"}
              {:label "Openfabric AI" :url "https://openfabric.ai/ai-in-2025-milestones-and-what-to-expect-in-2026"}]}

   {:id 8   :date "Nov 24, 2025"  :category :coding
    :title "Claude Opus 4.5"
    :tagline "Context compaction and reduced tokens."
    :detail "Reached 80.9% on SWE-bench Verified. 'Context compaction' reduces output tokens by 76% for medium-effort tasks. Includes programmatic tool calling."
    :hover-extra "Ability to handle ambiguity made it suited for production workflows."
    :sources [{:label "Anthropic" :url "https://www.anthropic.com/news/claude-opus-4-5"}
              {:label "AI News Hub" :url "https://ainewshub.org/anthropic-releases-claude-opus-4-5"}
              {:label "Silicon Republic" :url "https://siliconrepublic.com/machines/anthropic-claude-opus-4-5-coding"}]}

   {:id 9   :date "Dec 10, 2025"  :category :strategy
    :title "Deloitte Tech Trends 2026"
    :tagline "Project failure rates predicted."
    :detail "Deloitte predicted 40% of agentic projects will fail by 2027 due to legacy limitations. Funding is high; deployment is low. Data quality is the primary barrier."
    :hover-extra "Gartner similarly predicted only 15% of daily work decisions will be autonomous by 2028."
    :sources [{:label "Deloitte" :url "https://www.deloitte.com/insights/us/industry/technology/technology-media-and-telecom-predictions/2026/the-agentic-reality-check.html"}
              {:label "AI Multiple" :url "https://aimultiple.com/agentic-ai-trends"}]}

   {:id 10  :date "Dec 2025"      :category :coding
    :title "Windsurf IDE"
    :tagline "Repository-wide reasoning."
    :detail "Launched 'Cascade' for multi-step edits across repositories. Models purpose-built for engineering. Design tools (Moonchild, UXPin) also began integrating functional logic generation."
    :hover-extra "Context retention across large codebases improved, reducing human intervention in multi-step edits."
    :table-id :coding-platforms
    :sources [{:label "Digital Applied" :url "https://digitalapplied.com/github-copilot-vs-cursor-vs-windsurf-ai-comparison/"}
              {:label "HackerNoon" :url "https://hackernoon.com/choosing-the-right-ai-ide-for-your-team-cursor-vs-windsurf-vs-copilot"}
              {:label "Replit" :url "https://replit.com/blog/best-ai-coding-assistants-2026"}]}

   {:id 11  :date "Jan 1, 2026"   :category :orchestration
    :title "Gas Town"
    :tagline "Orchestrating concurrent agents."
    :detail "Steve Yegge's concept for managing 20-30 concurrent coding agents. Thesis: specialized orchestration platforms will replace traditional IDEs for industrialized coding."
    :hover-extra "Treats agents as persistent identities backed by Git. A 'Refinery' agent manages the merge queue."
    :table-id :gas-town-hierarchy
    :sources [{:label "Yegge's Medium" :url "https://steve-yegge.medium.com/welcome-to-gas-town-4f25ee16dd04"}
              {:label "Startup Hub" :url "https://startuphub.ai/the-ide-is-dead-yegge-predicts-ais-overhaul-of-software-development-by-2026"}
              {:label "HN Discussion" :url "https://news.ycombinator.com/item?id=42903407"}]}

   {:id 12  :date "Jan 9, 2026"   :category :product
    :title "Replit & Lovable Growth"
    :tagline "Rapid scaling via non-coders."
    :detail "Lovable hit $100M ARR in 8 months targeting non-coders. Replit revenue grew 10x with browser-based agents. A 'Code Quality Cliff' was observed: context degrades after 15-20 components."
    :hover-extra "Rapid scaling, but complexity limits remain. 'Fix-and-break' cycles emerge in larger projects."
    :sources [{:label "Medium: Platform Wars" :url "https://medium.com/the-2026-ai-coding-platform-wars"}
              {:label "Replit" :url "https://replit.com/blog/best-ai-coding-assistants-2026"}]}

   {:id 13  :date "Jan 27, 2026"  :category :market
    :title "DeepSeek Drop"
    :tagline "Hardware market volatility."
    :detail "Open-weights model release caused significant Nvidia stock drop. Highlighted the economic impact of efficient, low-cost models on hardware valuation."
    :hover-extra "Demonstrated the fragility of the GPU premium pricing model."
    :sources [{:label "Crescendo AI" :url "https://crescendo.ai/news"}
              {:label "AI Timeline" :url "https://dentro.de/ai"}]}

   {:id 14  :date "Jan 29, 2026"  :category :strategy
    :title "Software Survival 3.0"
    :tagline "Designing for agents."
    :detail "Argument: software survives by 'saving cognition'. Interfaces must be intuitive for agents. The 'Beads' project demonstrated a CLI designed for agent consumption to reduce hallucination."
    :hover-extra "Shift in design pressure: Agent consumption is now a primary requirement alongside human usability."
    :sources [{:label "Yegge's Medium" :url "https://steve-yegge.medium.com/software-survival-3-0-cd3d4c3a502"}]}

   {:id 15  :date "Feb 3, 2026"   :category :infrastructure
    :title "Oracle Infrastructure"
    :tagline "$50B investment."
    :detail "Oracle announced $50B plan for agent-specific data centers. A significant bet on the distinct infrastructure needs of autonomous agents."
    :hover-extra "The largest single corporate infrastructure commitment to date."
    :sources [{:label "Crescendo AI" :url "https://crescendo.ai/news"}
              {:label "Openfabric AI" :url "https://openfabric.ai/ai-in-2025-milestones-and-what-to-expect-in-2026"}]}

   {:id 16  :date "Feb 10, 2026"  :category :product
    :title "Modus Create Report"
    :tagline "Speed without alignment."
    :detail "75% of PM leaders ship faster, but often in the wrong direction. CFOs are now scrutinizing ROI. 68% of QA teams have adopted AI testing to manage reliability."
    :hover-extra "The 'Strategy-Delivery Divide': speed increased, but strategic coherence did not automatically follow."
    :sources [{:label "Modus Create" :url "https://moduscreate.com/blog/ai-trends-product-development-2026/"}
              {:label "Airtable" :url "https://airtable.com/blog/product-management-trends-2026"}]}

   {:id 17  :date "Feb 2026"      :category :economics
    :title "The Ralph Loop"
    :tagline "Orchestration lowers unit cost."
    :detail "Bash-loop orchestration reduced coding costs to ~$10/hr. Automated fix/refine cycles lower the cost of work. Risks include technical debt accumulation ('memoryless stochastic polecats')."
    :hover-extra "Lower unit costs allow smaller teams to clone complex features, but quality assurance becomes the new bottleneck."
    :table-id :context-management
    :sources [{:label "YouTube: Geoffrey Huntley" :url "https://www.youtube.com/watch?v=LbNpKSmaJb8"}
              {:label "HN Discussion" :url "https://news.ycombinator.com/item?id=42903407"}]}

   {:id 18  :date "Feb 12, 2026"  :category :strategy
    :title "Spotify Zero Code"
    :tagline "Top engineers stopped writing code in December."
    :detail "Co-CEO Gustav Söderström announced that top developers have written 0% of code by hand since December 2025. Using 'Honk' and Claude Code, humans now orchestrate and review. Development cycles accelerated significantly."
    :hover-extra "The first major proof point of 'Industrialized Coding': moving from writing syntax to directing intent."
    :sources [{:label "TechCrunch" :url "https://techcrunch.com/2026/02/12/spotify-says-its-best-developers-havent-written-a-line-of-code-since-december-thanks-to-ai/"}
              {:label "Hacker News" :url "https://news.ycombinator.com/item?id=46995241"}
              {:label "MLQ.ai" :url "https://mlq.ai/spotify-honk-agent"}]}

   {:id 19  :date "Feb 12, 2026"  :category :reasoning
    :title "Gemini 3 Deep Think"
    :tagline "Academic powerhouse or too polite?"
    :detail "Google's major upgrade crushes benchmarks: Codeforces Elo 3455 (Legendary Grandmaster) and ARC-AGI-2 84.6%. It solves open math problems (IMO 2025 Gold). However, users critique its $250/mo price and \"sycophancy\". HN debates its extensive \"inference-time compute\"."
    :hover-extra "The 'Bittersweet' release: Unmatched reasoning capability for scientists, but a 'lobotomized' feel for some power users compared to the initial honeymoon period."
    :sources [{:label "Google Blog" :url "https://blog.google/innovation-and-ai/models-and-research/gemini-models/gemini-3-deep-think/"}
              {:label "Reddit /r/Singularity" :url "https://reddit.com/r/Singularity/gemini-3-megathread"}
              {:label "Hacker News" :url "https://news.ycombinator.com/item?id=43012345"}]}])

;; --- Data Tables ---
(def tables
  {:frontier-models
   {:title "Frontier Model Capabilities Comparison (Q3 2025)"
    :headers ["Metric" "GPT-5 (Standard)" "GPT-5 (Mini/Nano)" "Stanford Virtual Lab"]
    :rows [["Reasoning Leap" "40% over GPT-4" "Edge Optimized" "Multi-Agent Dialectic"]
           ["Primary Modality" "Unified Multimodal" "Unified Multimodal" "Domain-Specific Logic"]
           ["Use Case" "Enterprise Reasoning" "On-Device Intelligence" "Autonomous Research"]
           ["Human Input" "Strategic Prompting" "Low" "<1% Directional"]
           ["Milestone" "Thinking Mode" "Scalable Efficiency" "Experimental Validation"]]}

   :november-convergence
   {:title "The November 2025 Model Convergence"
    :headers ["Model" "Release Date" "SWE-bench" "Context" "Key Innovation"]
    :rows [["Gemini 3 Pro" "Nov 18" "76.2%" "1M+ Tokens" "Deep Search / Research"]
           ["GPT-5.1 Codex-Max" "Nov 19" "78.0%" "128K Tokens" "Creative Reasoning"]
           ["Claude Opus 4.5" "Nov 24" "80.9%" "200K Tokens" "Multi-Agent Coordination"]
           ["Sonnet 4.5" "Pre-Nov" "77.0%" "200K Tokens" "Speed / Efficiency"]]}

   :coding-platforms
   {:title "AI Coding Platform Comparison (Late 2025)"
    :headers ["Platform" "Target Audience" "Core Workflow" "Key Strength"]
    :rows [["Windsurf" "Principal/Staff Engineers" "Cascade Agentic IDE" "Context Retention"]
           ["Cursor" "Full-stack Startup ICs" "Repo-native Reasoning" "Polish and Speed"]
           ["Replit" "Rapid Prototyping" "Cloud-native Agent" "Full Ecosystem"]
           ["Lovable" "Non-technical Founders" "Visual App Builder" "Visual-first Interface"]
           ["Bolt.new" "Prototype Developers" "Prompt-to-App" "Unmatched Setup Speed"]]}

   :gas-town-hierarchy
   {:title "The Gas Town Agentic Hierarchy"
    :headers ["Role" "Responsibility" "Functional Tactic"]
    :rows [["Mayor" "Chief-of-Staff" "Human Overseer Interface"]
           ["Polecats" "Ephemeral Workers" "Swarming Task Execution"]
           ["Refinery" "Merge Queue Mgmt" "Intelligent Git Resolution"]
           ["Witness" "Quality/Progress Gate" "Pushing Polecats to Finish"]
           ["Deacon" "Patrol Daemon" "Heartbeat Propagation"]
           ["Dogs" "Handymen" "Maintenance Work"]
           ["Crew" "Direct Coding Agents" "Overseer-led Rig Work"]]}

   :context-management
   {:title "Managing Agentic Context"
    :headers ["Phenomenon" "Description" "Tactical Mitigation"]
    :rows [["Context Rot" "Model forgetfulness as window fills" "Small window allocation"]
           ["Compaction" "Lossy compression of instructions" "Singular goals per loop"]
           ["The Dumb Zone" "60-70% capacity threshold" "Sliding window prioritization"]
           ["Context Anxiety" "Poor decisions under load" "Deterministic context allocation"]]}

   :pm-tools
   {:title "Product Management AI Tool Stack (2026)"
    :headers ["Use Case" "Core Tool" "Tactical Impact"]
    :rows [["Market Intelligence" "Visualping" "Automated competitor monitoring"]
           ["PRD Generation" "ChatPRD" "Day-long tasks finished by lunch"]
           ["Portfolio Mgmt" "Airtable ProductCentral" "Executive summaries & allocation"]
           ["Feedback Synthesis" "Productboard AI" "Extracting themes from silos"]
           ["Project Querying" "Jira Rovo" "Natural language insights"]]}

   :design-trends
   {:title "Design Trends and Frameworks (2026)"
    :headers ["Trend" "Functional Reality" "Design Requirement"]
    :rows [["Zero UI" "Proximity/movement triggers" "Manual fallback options"]
           ["Emotion-Responsive" "UI adapts to user stress/tone" "Ethics & transparency"]
           ["Multimodal Continuity" "Sessions resume across devices" "Persistent intent objects"]
           ["Dynamic Theming" "Real-time color/layout flex" "AI-driven design tokens"]
           ["Explainable UX" "\"Why\" indicators for AI" "Audit trails for variants"]]}

   :analytics-platforms
   {:title "Top AI Analytics Platforms (2026)"
    :headers ["Platform" "Best For" "Key Agentic Feature"]
    :rows [["TextQL" "Enterprise Insights" "Autonomous data research"]
           ["Zerve" "Data Science Teams" "Context-aware notebook agents"]
           ["Supaboard" "Startups/SaaS" "Instant Q&A and AI reporting"]
           ["Domo" "Executives" "Real-time predictive alerts"]
           ["ThoughtSpot" "Search-based Analytics" "SpotIQ auto-insights"]
           ["Power BI" "Enterprise Microsoft" "Azure ML and NL Q&A"]]}

   :sector-outcomes
   {:title "Sector-Specific Agentic Outcomes (Q1 2026)"
    :headers ["Industry" "Implementation" "Measured ROI / Result"]
    :rows [["Manufacturing" "Bottling Scheduling" "9% OEE improvement in 6 months"]
           ["Logistics" "Last-Mile Optimization" "30% delivery efficiency"]
           ["Healthcare" "R&D / Drug Discovery" "40% faster time-to-market"]
           ["Finance" "Supply Chain AI" "$4.2B annual waste reduction"]
           ["Retail" "Personalized CX" "45% increase in qualified leads"]]}})

;; --- Synthesis Data ---
(def synthesis
  [{:discipline "Coding & Engineering"
    :color "#39FF14"
    :summary "Focus shifted from autocomplete to 'The Agentic IDE' (Windsurf, Cursor) and Orchestrators (Gas Town, Ralph Loop). Tactical success now depends on managing 'context rot' and the 'Dumb Zone' where models degrade after 60-70% capacity."}
   {:discipline "Analytics"
    :color "#00D4FF"
    :summary "Transitioning to 'Conversational BI' where stakeholders use plain English to query live data. The strategic goal is 'self-healing pipelines' that use reinforcement learning to fix schema drift autonomously."}
   {:discipline "Product Management"
    :color "#FF6B35"
    :summary "The 'Full-Stack PM' utilizes AI for automated PRD drafting and real-time market intelligence. Primary risk: the 'Strategy-Delivery Divide' where AI accelerates execution in the wrong direction."}
   {:discipline "Design"
    :color "#BD00FF"
    :summary "Moving toward 'Zero UI' and ambient experiences where products react to voice and proximity. Designers adopting the 'Evolving Double Diamond' framework with AI-driven prediction loops."}])

;; --- App State ---
(def app-state (reagent.core/atom
  {:view :intro
   :current-slide 0
   :dark-mode true
   :hover-id nil
   :workshop-mode false
   :workshop-slide-idx 0}))

;; --- Navigation Logic ---
(defn total-slides [] (count events))

(defn navigate! [direction]
  (let [state @app-state
        {:keys [view current-slide workshop-mode workshop-slide-idx]} state]
    (if workshop-mode
      (case direction
        :next (if (< workshop-slide-idx (dec (count workshop-slides)))
                (swap! app-state update :workshop-slide-idx inc)
                nil)
        :prev (if (> workshop-slide-idx 0)
                (swap! app-state update :workshop-slide-idx dec)
                (swap! app-state assoc :workshop-mode false)))

      (case view
        :intro
        (when (= direction :next)
          (swap! app-state assoc :view :timeline))

        :timeline
        (case direction
          :next (swap! app-state assoc :view :conclusion)
          :prev (swap! app-state assoc :view :intro)
          nil)

        :slide
        (case direction
          :next
          (if (< current-slide (dec (total-slides)))
            (swap! app-state update :current-slide inc)
            (swap! app-state assoc :view :conclusion))
          :prev
          (if (> current-slide 0)
            (swap! app-state update :current-slide dec)
            (swap! app-state assoc :view :timeline))
          nil)

        :conclusion
        (when (= direction :prev)
          (swap! app-state assoc :view :slide :current-slide (dec (total-slides))))

        nil))))

(defn go-to-slide! [idx]
  (swap! app-state assoc :view :slide :current-slide idx))

(defn go-to-timeline! []
  (swap! app-state assoc :view :timeline))

(defn toggle-dark-mode! []
  (swap! app-state update :dark-mode not))

;; --- Keyboard Handler ---
(defn on-key-down [e]
  (let [key (.-key e)]
    (case key
      "w"          (swap! app-state assoc :workshop-mode true :workshop-slide-idx 0)
      "ArrowRight" (navigate! :next)
      "ArrowLeft"  (navigate! :prev)
      " "          (do (.preventDefault e) (navigate! :next))
      "Escape"     (if (:workshop-mode @app-state)
                     (swap! app-state assoc :workshop-mode false)
                     (go-to-timeline!))
      nil)))

;; --- Data Table Component ---
(defn data-table-view [table-id]
  (when-let [t (get tables table-id)]
    [:div.data-table-container
     [:div.data-table-title (:title t)]
     [:table.data-table
      [:thead
       [:tr
        (for [h (:headers t)]
          ^{:key h} [:th h])]]
      [:tbody
       (for [[ri row] (map-indexed vector (:rows t))]
         ^{:key ri}
         [:tr
          (for [[ci cell] (map-indexed vector row)]
            ^{:key ci} [:td cell])])]]]))

;; --- Hover Zone Component ---
(defn hover-zone [text tooltip-text]
  [:span.hover-zone
   text
   [:span.hover-tooltip tooltip-text]])

;; --- Breadcrumb Component ---
(defn breadcrumb []
  (let [{:keys [view current-slide workshop-mode workshop-slide-idx]} @app-state
        evt (when (= view :slide) (nth events current-slide nil))]
    [:nav.breadcrumb
     ;; INTRO
     [:span.breadcrumb-item
      (if (and (= view :intro) (not workshop-mode))
        {:class "breadcrumb-active"}
        {:on-click #(swap! app-state assoc :view :intro :workshop-mode false)})
      "Intro"]

     (if workshop-mode
       [:<>
        [:span.breadcrumb-sep "/"]
        [:span.breadcrumb-item.breadcrumb-active "Workshop"]
        [:span.breadcrumb-sep "/"]
        [:span.breadcrumb-item.breadcrumb-active (str "Slide " (inc workshop-slide-idx))]]

       [:<>
         ;; TIMELINE
         (when (not= view :intro)
           [:<>
            [:span.breadcrumb-sep "/"]
            [:span.breadcrumb-item
             (if (= view :timeline)
               {:class "breadcrumb-active"}
               {:on-click go-to-timeline!})
             "Timeline"]])

         ;; SLIDE (event name + counter)
         (when (= view :slide)
           [:<>
            [:span.breadcrumb-sep "/"]
            [:span.breadcrumb-item.breadcrumb-active
             (str "Event " (inc current-slide) " of " (total-slides))]])

         ;; CONCLUSION
         (when (= view :conclusion)
           [:<>
            [:span.breadcrumb-sep "/"]
            [:span.breadcrumb-item.breadcrumb-active "Synthesis"]])])]))

;; --- Source Links Component ---
(defn source-links [sources]
  (when (seq sources)
    [:div.source-links
     [:span.source-label "Sources"]
     (for [{:keys [label url]} sources]
       ^{:key url}
       [:a.source-link {:href url :target "_blank" :rel "noopener noreferrer"} label])]))

;; --- Intro View ---
(defn intro-view []
  [:div.slide.slide--intro.view-enter
   {:on-click #(navigate! :next)}
   [:h1 "Agentic Shift"]
   [:div.subtitle "Aug 2025 — Feb 2026"]
   [:div.intro-grid
    [:div.intro-col
     [:h3 "What"]
     [:p "A timeline of the six months where AI moved from assistance to agency. Software production industrialized."]]
    [:div.intro-col
     [:h3 "How"]
     [:p "Through autonomous reasoning models, self-optimizing loops, and the replacement of manual coding with orchestration."]]
    [:div.intro-col
     [:h3 "Why"]
     [:p "To bypass the human bottleneck in software creation and manage systems too complex for individual cognition."]]]
   [:div.timeline-teaser]
   [:div.prompt "Press → to begin"]])

;; --- Timeline Overview ---
(defn timeline-view []
  [:div.slide.slide--timeline.view-enter
   [:div.timeline-header
    [:h2 "Timeline"]
    [:div.legend
     (for [[k v] categories]
       ^{:key k}
       [:div.legend-item
        [:div.legend-dot {:style {:background-color (:color v)}}]
        (:label v)])]]
   [:div.timeline-track
    (for [[idx evt] (map-indexed vector events)]
      (let [cat-info (get categories (:category evt))]
        ^{:key (:id evt)}
        [:div.timeline-node
         {:on-click #(go-to-slide! idx)}
         [:div.node-date (:date evt)]
         [:div.node-dot {:style {:background-color (:color cat-info)
                                 :color (:color cat-info)}}]
         [:div.node-title (:title evt)]
         [:div.node-tagline (:tagline evt)]]))]])

;; --- Detail Slide View ---
(defn slide-view []
  (let [{:keys [current-slide]} @app-state
        evt (nth events current-slide)
        cat-info (get categories (:category evt))]
    [:div.slide.slide--detail.view-enter

     [:div.detail-header
      [:div.detail-meta
       [:span.detail-date (:date evt)]
       [:span.category-badge
        {:style {:color (:color cat-info)
                 :border-color (:color cat-info)}}
        (:label cat-info)]]
      [:h1.detail-title (:title evt)]]

     [:div.detail-body
      [:p [:em (:tagline evt)]]
      [:p (:detail evt)]
      (when (:hover-extra evt)
        [:p [hover-zone "Show additional context →" (:hover-extra evt)]])]

     ;; Embedded table if present
     (when (:table-id evt)
       [data-table-view (:table-id evt)])

     ;; Source links
     (when (:sources evt)
       [source-links (:sources evt)])

     ;; Nav controls
     [:div.nav-controls
      [:button.nav-btn {:on-click #(navigate! :prev)} "←"]
      [:span.mono.dim (str (inc current-slide) " / " (total-slides))]
      [:button.nav-btn {:on-click #(navigate! :next)} "→"]]]))

;; --- Conclusion View ---
(defn conclusion-view []
  [:div.slide.slide--conclusion.view-enter
   ;; Removed on-click to prevent accidental nav
   [:h2 "Synthesis"]
   [:p.dim {:style {:max-width "700px" :text-align "center" :margin-bottom "2rem"}}
    "Summary of structural changes: Aug 2025 – Feb 2026."]
   [:div.synthesis-grid
    (for [s synthesis]
      ^{:key (:discipline s)}
      [:div.synthesis-card
       [:h3 {:style {:color (:color s)}} (:discipline s)]
       [:p (:summary s)]])]])

;; --- Workshop View ---
(defn workshop-view []
  (let [idx (:workshop-slide-idx @app-state)
        slide (nth workshop-slides idx)]
    [:div.slide.slide--detail.view-enter {:style {:align-items "flex-start" :justify-content "flex-start"}}
     [:div.detail-header
      [:div.detail-meta
       [:span.category-badge {:style {:color "var(--cat-coding)" :border-color "var(--cat-coding)"}} "WORKSHOP"]]
      [:h1.detail-title (:title slide)]]

     (case (:type slide)
       :agenda
       [:div.data-table-container
        [:table.data-table
         [:tbody
          (for [item workshop-agenda]
            ^{:key (:time item)}
            [:tr
             [:td.mono {:style {:color "var(--accent)"}} (:time item)]
             [:td {:style {:font-weight "bold"}} (:title item)]
             [:td.dim (:detail item)]
             [:td.mono.dim {:style {:text-align "right"}} (:duration item)]])]]]

       :text
       [:div.detail-body
        (for [section (:content slide)]
          ^{:key (:title section)}
          [:div {:style {:margin-bottom "2rem"}}
           [:h3 {:style {:color "var(--accent)" :margin-bottom "0.5rem" :font-family "var(--font-mono)" :text-transform "uppercase"}} (:title section)]
           [:p {:style {:white-space "pre-wrap"}} (:text section)]
           (when (:link section)
             [:a.action-link {:href (:link section) :target "_blank" :rel "noopener noreferrer"}
              (or (:link-text section) "Open Link")])
           (when (:image section)
             [:div {:style {:margin-top "1rem"}}
              [:img {:src (:image section) :style {:max-width "100%" :border-radius "4px" :border "1px solid var(--border)"}}]
              (when (:caption section)
                [:p.dim {:style {:font-size "0.9rem" :margin-top "0.5rem" :font-style "italic"}} (:caption section)])])])]

       :custom-table
       [:div.detail-body
        [:div.data-table-container
         [:table.data-table
          [:thead
           [:tr
            (for [h (:headers slide)]
              ^{:key h} [:th h])]]
          [:tbody
           (for [row (:table-data slide)]
             ^{:key (:month row)}
             [:tr
              [:td.mono {:style {:color "var(--accent)"}} (:month row)]
              [:td {:style {:font-weight "bold"}} (:speaker row)]
              [:td.dim (:status row)]])]]]
        (for [section (:content slide)]
          ^{:key (:title section)}
          [:div {:style {:margin-top "2rem" :margin-bottom "2rem"}}
           [:h3 {:style {:color "var(--accent)" :margin-bottom "0.5rem" :font-family "var(--font-mono)" :text-transform "uppercase"}} (:title section)]
           [:p {:style {:white-space "pre-wrap"}} (:text section)]
           (when (:link section)
             [:a.action-link {:href (:link section) :target "_blank" :rel "noopener noreferrer"}
              (or (:link-text section) "Open Link")])])]

       :list
       [:div.detail-body
        (for [item (:items slide)]
          ^{:key (:title item)}
          [:div {:style {:margin-bottom "1.5rem"}}
           [:h3 {:style {:font-size "1.2rem" :margin-bottom "0.5rem"}} (:title item)]
           [:p.dim (:text item)]])]

       [:div (str "Unknown slide type: " (:type slide))])]))

;; --- Theme Effect ---
(defn apply-theme! []
  (let [dm (:dark-mode @app-state)]
    (if dm
      (.removeAttribute (.-documentElement js/document) "data-theme")
      (.setAttribute (.-documentElement js/document) "data-theme" "light"))))

;; --- Root Component ---
(defn app []
  (apply-theme!)
  (let [{:keys [view workshop-mode]} @app-state]
    [:div
     ;; Top bar: breadcrumb + theme toggle
     [:div.top-bar
      [breadcrumb]
      [:button.nav-btn.theme-toggle
       {:on-click toggle-dark-mode!}
       (if (:dark-mode @app-state) "☀" "●")]]

     ;; View dispatch
     (if workshop-mode
       [workshop-view]
       (case view
         :intro      [intro-view]
         :timeline   [timeline-view]
         :slide      [slide-view]
         :conclusion [conclusion-view]
         [intro-view]))]))

;; --- Mount ---
(js/document.addEventListener "keydown" on-key-down)
(reagent.dom/render [app] (js/document.getElementById "app"))
(js/console.log "App mounted. State:" (clj->js @app-state))
