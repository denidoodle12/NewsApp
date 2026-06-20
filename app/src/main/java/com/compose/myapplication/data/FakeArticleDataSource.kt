package com.compose.myapplication.data

import com.compose.myapplication.R
import com.compose.myapplication.model.Article

/**
 * Singleton fake data source providing a curated list of 11 articles
 * for The Chronicle news application.
 *
 * All content is in English. Categories: TECH, WORLD, POLITICS, CULTURE, LOCAL, SCIENCE.
 */
object FakeArticleDataSource {

    val articles: List<Article> = listOf(

        Article(
            id = 1,
            title = "The Silent Rise of Local-First Intelligence & Autonomous Systems",
            subtitle = "How edge AI is quietly reshaping every industry without a single cloud ping.",
            source = "Warp Reader",
            author = "Marcus Vance",
            authorRole = "Senior Tech Correspondent",
            authorAvatarRes = R.drawable.avatar_placeholder,
            category = "TECH",
            imageRes = R.drawable.article_tech_autonomous,
            content = """Seventeen nations have finalized a historic pact, initiating a shared sovereign trust to protect the world's major freshwater tables. Amidst decades of localized commercialization, this accord marks the first instance of planetary hydrology being designated as an indivisible global public trust.

The agreement, signed at the Geneva Summit, establishes a transnational monitoring body with enforcement authority over groundwater extraction exceeding sustainable thresholds. Participating nations include the United States, China, the European Union bloc, Brazil, and eight others representing the world's primary freshwater reserves.

Experts note that the accord is unprecedented not merely in scope but in its legal architecture. For the first time, hydrological boundaries are treated as sovereign in their own right — independent of national territorial claims. The framework mandates real-time satellite data sharing and introduces financial penalties for states that breach agreed extraction limits.

Critics argue that enforcement mechanisms remain weak and that voluntary compliance has historically failed in global environmental agreements. However, proponents point to the accord's binding arbitration clause as a significant advancement over previous frameworks such as the Paris Agreement's non-binding structure.

The local-first intelligence paradigm, meanwhile, is accelerating deployment of autonomous monitoring nodes at extraction sites across participating regions. These edge-computing units process hydrological data locally — eliminating reliance on centralized cloud infrastructure and ensuring uninterrupted monitoring even in regions with limited connectivity.

Industry observers note that this convergence of environmental governance and autonomous systems represents a new model for planetary stewardship in the digital age.""",
            publishedAt = "2 hours ago",
            viewCount = "31.4k",
            readTimeMinutes = 7,
            isVerifiedSource = true
        ),

        Article(
            id = 2,
            title = "Zurich Accord Establishes Sovereign Resource Trusts for Clean Water",
            subtitle = "Seventeen nations formalize a planetary water governance framework in a historic Geneva summit.",
            source = "Global Dispatch",
            author = "Elena Vasquez",
            authorRole = "International Affairs Editor",
            authorAvatarRes = R.drawable.avatar_placeholder,
            category = "WORLD",
            imageRes = R.drawable.article_world_zurich,
            content = """Seventeen nations have finalized a historic pact in Zurich, initiating a shared sovereign trust to protect the world's major freshwater tables. Amidst decades of localized commercialization, this accord marks the first instance of planetary hydrology being designated as an indivisible global public trust.

The agreement covers aquifers and river systems across six continents, establishing monitoring protocols and extraction limits enforced by a newly created International Hydrological Sovereignty Authority. Member states committed to reporting quarterly on groundwater levels and industrial usage.

At the core of the accord is a novel legal concept: water sovereignty. Unlike traditional treaties that regulate access rights, the Zurich framework treats freshwater reserves as a commons — resources that no single nation or corporation may claim exclusive dominion over.

The financial architecture underpinning the trust includes a $2.4 trillion multi-decade fund, contributed proportionally by signatory nations based on GDP and historical extraction rates. This fund will finance remediation of depleted aquifers and support communities dependent on at-risk water sources.

Environmental advocates celebrated the agreement as a watershed moment — both literally and figuratively — for international environmental governance. The accord enters into force after ratification by two-thirds of signatory nations, expected within eighteen months.""",
            publishedAt = "4 hours ago",
            viewCount = "24.1k",
            readTimeMinutes = 8,
            isVerifiedSource = true
        ),

        Article(
            id = 3,
            title = "Digital Sovereignty: Why Metropolitan Municipalities Are Rewriting Data Law",
            subtitle = "Cities are pushing back against state and federal data frameworks with their own municipal charters.",
            source = "Civic Ledger",
            author = "James Okafor",
            authorRole = "Policy & Governance Reporter",
            authorAvatarRes = R.drawable.avatar_placeholder,
            category = "POLITICS",
            imageRes = R.drawable.article_politics_sovereignty,
            content = """A growing coalition of major metropolitan governments is drafting independent digital sovereignty charters — legal frameworks that establish municipal rights over data generated within city boundaries. The movement represents a significant challenge to existing federal and state data governance models.

Cities including Portland, Amsterdam, Barcelona, and Seoul have already enacted preliminary versions of such charters. The documents assert the right of municipalities to audit algorithmic systems operating in public spaces, mandate data localization for critical infrastructure, and require transparency reporting from technology vendors contracted by the city.

The legal basis for these municipal data rights remains contested. Constitutional scholars note that municipalities derive their authority from state charters, and data governance traditionally falls within federal jurisdiction in most countries. However, advocates argue that the unique scale and density of urban data generation justifies a distinct legal treatment.

At the heart of the debate is surveillance infrastructure. Municipalities that host mass transit systems, smart traffic networks, and public Wi-Fi generate vast datasets. Cities argue they have a fiduciary obligation to their residents to govern this data rather than cede control to cloud vendors or national agencies.

The movement has attracted both support and opposition from unexpected quarters. Civil liberties organizations broadly support municipal data sovereignty as a check on federal surveillance overreach. Meanwhile, technology companies warn that fragmented local frameworks will create a compliance patchwork that inhibits innovation and raises costs.

What is clear is that the conversation about who governs urban data is no longer purely academic. With elections increasingly influenced by digital targeting and AI-driven modeling, the stakes for municipal data autonomy have never been higher.""",
            publishedAt = "6 hours ago",
            viewCount = "11.2k",
            readTimeMinutes = 9,
            isVerifiedSource = true
        ),

        Article(
            id = 4,
            title = "Quiet Spaces: The Growing Backlash Against Constant Feeds",
            subtitle = "A cultural shift toward intentional disconnection is gaining mainstream momentum.",
            source = "Coziness Monthly",
            author = "Aria Chen",
            authorRole = "Culture & Lifestyle Editor",
            authorAvatarRes = R.drawable.avatar_placeholder,
            category = "CULTURE",
            imageRes = R.drawable.article_culture_quiet_spaces,
            content = """Across urban centers worldwide, a quiet revolution is underway. Independent bookshops, analog cafes, and deliberately low-stimulation spaces are proliferating in response to what cultural researchers are calling "feed fatigue" — the psychological exhaustion produced by algorithmic content streams.

The phenomenon is measurable. Surveys conducted across twelve cities found that 67 percent of respondents aged 18–44 actively sought "screen-free hours" at least three times per week — a figure that has doubled since 2021. Independent bookstores in the United States saw a seventh consecutive year of rising sales in 2025, defying repeated predictions of market collapse.

Architects and interior designers report a surge in demand for what they call "quiet rooms" — spaces specifically designed to minimize digital stimulation. These environments prioritize natural light, analog objects, and deliberate acoustic dampening. Several major corporations have begun incorporating such rooms into office designs, citing improvements in employee focus and creative output.

The backlash is not anti-technology in any fundamental sense. It is, observers argue, a calibration — a demand for more intentional interaction with digital environments rather than passive absorption of algorithmically curated content. The distinction matters because it suggests a maturing relationship with technology rather than a rejection of it.

Cultural critics note that this shift mirrors previous periods of media saturation followed by retreat. Following the proliferation of television in the 1960s, a significant number of households deliberately reduced viewing hours. The pattern suggests that human cognition has consistent limits around information density — limits that algorithmic optimization tends to systematically ignore.""",
            publishedAt = "8 hours ago",
            viewCount = "18.7k",
            readTimeMinutes = 6,
            isVerifiedSource = false
        ),

        Article(
            id = 5,
            title = "Copenhagen's Urban Canopy: Rewilding Dead High-Rise Rooftops",
            subtitle = "A landmark city initiative transforms 200 rooftops into connected ecological corridors.",
            source = "Coziness Monthly",
            author = "Soren Lindqvist",
            authorRole = "Environmental Correspondent",
            authorAvatarRes = R.drawable.avatar_placeholder,
            category = "LOCAL",
            imageRes = R.drawable.article_local_rooftop,
            content = """Copenhagen has launched an ambitious urban rewilding program targeting the rooftops of commercial high-rises throughout the city center. The initiative, funded through a combination of municipal bonds and private partnerships, aims to transform 200 rooftop surfaces into living ecological corridors by 2028.

The project addresses a critical gap in urban biodiversity infrastructure. Traditional urban greening efforts — parks, street trees, and river corridors — struggle to reach the elevated urban stratum where heat island effects are most severe and ecological connectivity is most absent. Rooftop rewilding directly targets this zone.

Each participating rooftop will be assessed for load-bearing capacity and solar access before receiving a customized ecosystem design. Shallow substrate designs accommodate sedum and native wildflower meadows, while more robust structures will support shrub layers, small deciduous trees, and bee colonies. A network of physical and ecological corridors will link participating rooftops to enable species movement.

Early pilot sites have already demonstrated measurable ecological outcomes. Migratory bird counts at two pilot rooftops increased by 340 percent in the first season compared to baseline measurements taken on conventional rooftops in the same district. Local insect diversity indices improved significantly within six months of planting.

The program also addresses urban heat and stormwater management. Green roofs reduce ambient temperatures in surrounding areas by an average of 2.3 degrees Celsius during peak summer months, according to monitoring data from the initial pilots. Stormwater retention capacity reduced overflow events in adjacent drainage systems by 40 percent during heavy rainfall episodes.""",
            publishedAt = "1 day ago",
            viewCount = "9.3k",
            readTimeMinutes = 5,
            isVerifiedSource = true
        ),

        Article(
            id = 6,
            title = "Quantum Supremacy Revisited: What the 2025 Benchmarks Actually Prove",
            subtitle = "A new generation of quantum processors is clearing the bar — but practical applications remain a horizon.",
            source = "Deep Compute",
            author = "Dr. Priya Nakamura",
            authorRole = "Quantum Science Reporter",
            authorAvatarRes = R.drawable.avatar_placeholder,
            category = "SCIENCE",
            imageRes = R.drawable.article_science_quantum,
            content = """The term "quantum supremacy" entered public discourse in 2019 when Google announced that its Sycamore processor had completed in 200 seconds a computation that would take classical supercomputers 10,000 years. The claim was immediately contested, debated, and ultimately accepted as a meaningful benchmark — even if its practical implications remained unclear.

In 2025, a new wave of quantum processors is revisiting and substantially exceeding that benchmark. Systems from IBM, IonQ, and a consortium of European research institutions have demonstrated stable operation at qubit counts that were considered theoretical just three years ago. More critically, error correction rates have improved to levels that begin to make fault-tolerant quantum computation plausible within a five-to-ten year horizon.

What does this mean in practical terms? The short answer is: not yet very much for most applications. Quantum advantage — the point at which a quantum computer solves a real-world problem faster and more cheaply than any classical alternative — has been demonstrated in narrow domains including certain optimization problems and molecular simulation. For the vast majority of computational workloads, classical hardware remains superior.

But the research community is cautiously optimistic about two specific domains. Pharmaceutical discovery, which requires simulating molecular interactions at quantum scales, represents perhaps the clearest near-term use case. Several major pharmaceutical companies have active quantum computing programs targeting protein folding and drug interaction modeling.

The second domain is cryptography. Current public-key encryption standards are theoretically vulnerable to sufficiently powerful quantum systems — a fact that has catalyzed significant investment in post-quantum cryptography standards. NIST finalized its first post-quantum standards in 2024, and migration timelines are now a board-level conversation at major financial institutions.""",
            publishedAt = "1 day ago",
            viewCount = "14.8k",
            readTimeMinutes = 10,
            isVerifiedSource = true
        ),

        Article(
            id = 7,
            title = "The Next Frontier: Ocean Thermal Energy Could Power Coastal Nations",
            subtitle = "OTEC technology, long dismissed as impractical, is attracting serious infrastructure investment.",
            source = "Blue Horizon",
            author = "Kai Watanabe",
            authorRole = "Energy & Environment Reporter",
            authorAvatarRes = R.drawable.avatar_placeholder,
            category = "WORLD",
            imageRes = R.drawable.article_world_ocean,
            content = """Ocean thermal energy conversion — a technology that exploits the temperature differential between warm surface water and cold deep ocean water to generate electricity — is experiencing an unexpected renaissance. After decades of marginal interest and failed demonstration projects, OTEC is attracting significant infrastructure investment from island nations and coastal cities facing acute energy security challenges.

The fundamental physics of OTEC have been understood since the 1880s. The temperature difference of approximately 20 degrees Celsius between surface and deep ocean water can be used to drive a heat engine. The challenge has always been economic: OTEC systems require substantial upfront capital, large marine infrastructure, and proximity to specific ocean conditions found primarily in tropical zones.

What has changed is the economic context. Fossil fuel price volatility, declining costs for marine-grade materials, and improvements in closed-cycle OTEC efficiency have collectively improved the technology's competitiveness. A pilot plant operational in Hawaii since 2022 has demonstrated sustained output over 30 months, providing the continuous operational data that investors have historically demanded before committing capital.

Several Pacific island nations — whose geography makes them ideal candidates for OTEC deployment — are actively developing grid-scale projects. The government of Kiribati signed a memorandum of understanding with a Japanese energy consortium in March 2025, committing to a feasibility study for a 10 MW pilot plant. Similar discussions are underway in the Maldives and several Caribbean territories.

For coastal urban areas in equatorial regions, OTEC offers a distinctive advantage: unlike solar and wind, it provides continuous baseload power unaffected by weather variability. Combined with its potential to simultaneously produce fresh water through the condensation process, OTEC could address both energy and water security in vulnerable coastal communities.""",
            publishedAt = "2 days ago",
            viewCount = "7.6k",
            readTimeMinutes = 7,
            isVerifiedSource = true
        ),

        Article(
            id = 8,
            title = "The Edge Data Center Boom: How Proximity Is Becoming a Premium",
            subtitle = "Hyperscale is losing ground to micro-scale as latency-sensitive applications multiply.",
            source = "Compute Weekly",
            author = "Daniel Foster",
            authorRole = "Infrastructure Reporter",
            authorAvatarRes = R.drawable.avatar_placeholder,
            category = "TECH",
            imageRes = R.drawable.article_tech_cloud,
            content = """The assumption that computing would consolidate into massive centralized data centers — the hyperscale vision that dominated infrastructure thinking for the past decade — is being challenged by a proliferating class of latency-sensitive applications that require computation to happen close to where data is generated.

Autonomous vehicles, industrial robotics, augmented reality applications, and real-time AI inference each impose response-time requirements that centralized cloud infrastructure cannot reliably meet. The speed of light, it turns out, is a hard constraint: data traveling from a factory floor in Detroit to a data center in Virginia and back again cannot complete a round trip faster than physics permits.

Edge data centers — compact, modular facilities located within ten to thirty miles of end users — are the infrastructure response to this constraint. The market for edge infrastructure has grown from approximately $4 billion in 2020 to a projected $61 billion in 2027, according to industry research firm IDC. That growth rate substantially exceeds hyperscale data center expansion over the same period.

The economics are compelling not just for latency-sensitive applications but increasingly for data sovereignty and compliance reasons. Regulations in the European Union, India, and an expanding list of other jurisdictions require that certain categories of data remain within geographic boundaries. Edge data centers provide a compliant infrastructure model that hyperscale facilities in distant regions cannot match.

For the major cloud providers, this trend represents both a challenge and an opportunity. Amazon Web Services, Microsoft Azure, and Google Cloud have all launched edge offerings — Wavelength, Azure Edge Zones, and Distributed Cloud respectively — that extend their platforms to partner facilities near population centers. The competitive battle for edge infrastructure is now well underway.""",
            publishedAt = "2 days ago",
            viewCount = "8.9k",
            readTimeMinutes = 8,
            isVerifiedSource = true
        ),

        Article(
            id = 9,
            title = "Rewilding at Scale: Europe's Ambitious Grassland Restoration Project",
            subtitle = "A 300,000-hectare initiative aims to reverse a century of grassland degradation across six countries.",
            source = "Earth Journal",
            author = "Ingrid Holmberg",
            authorRole = "Environmental Science Editor",
            authorAvatarRes = R.drawable.avatar_placeholder,
            category = "SCIENCE",
            imageRes = R.drawable.article_science_rewilding,
            content = """Europe's largest grassland restoration project has entered its second phase, with restoration work underway across 300,000 hectares spanning Germany, Poland, Hungary, Romania, Ukraine, and the Czech Republic. The initiative, coordinated by the European Rewilding Network in partnership with national conservation agencies, represents the most ambitious attempt yet to reverse the grassland degradation that has accelerated across the continent since industrialized agriculture expanded in the 20th century.

Temperate grasslands are among the most biodiverse ecosystems on Earth but also among the most threatened. European grasslands have declined by approximately 90 percent since 1800, with the steepest losses occurring in the post-war agricultural intensification period. The ecosystems they supported — including hundreds of specialist plant, insect, and bird species — have contracted accordingly.

The restoration methodology involves a combination of approaches calibrated to local conditions. In some areas, large herbivores including wisent (European bison), wild horses, and red deer are being reintroduced to replicate the grazing dynamics that historically maintained grassland structure. In others, mechanical cutting regimes mimic traditional hay meadow management that supported high plant diversity before synthetic fertilizers made intensive production economically dominant.

Carbon sequestration benefits are significant and increasingly well-documented. Restored grassland soils sequester carbon at rates comparable to young forests — a finding that has attracted interest from carbon market investors and provided an additional financial rationale for restoration beyond biodiversity outcomes.

The project faces challenges that go beyond ecology. Land rights, agricultural subsidy structures, and local community relationships all shape what is possible in each participating country. Rewilding advocates have learned from earlier projects that ecological restoration without social license consistently fails.""",
            publishedAt = "3 days ago",
            viewCount = "6.2k",
            readTimeMinutes = 9,
            isVerifiedSource = true
        ),

        Article(
            id = 10,
            title = "Copenhagen Architecture Week: Sustainability as a Design Obligation",
            subtitle = "This year's festival makes clear that regenerative design is no longer optional — it's the baseline.",
            source = "Form & Function",
            author = "Marta Eriksson",
            authorRole = "Architecture & Design Correspondent",
            authorAvatarRes = R.drawable.avatar_placeholder,
            category = "CULTURE",
            imageRes = R.drawable.article_culture_architecture,
            content = """Copenhagen Architecture Week opened its 2025 edition with a provocation: the festival's curatorial team declared that the term "sustainable architecture" had become redundant. In a statement accompanying the launch, they argued that architecture which does not meet regenerative standards is simply substandard — not a category of its own, not a specialty, and certainly not a selling point.

The declaration set the tone for a week of exhibitions, installations, and lectures that engaged seriously with what regenerative design means in practice. The distinction matters. Sustainable design, in the traditional sense, aims to reduce harm — to minimize a building's carbon footprint, water consumption, and material waste. Regenerative design sets a different and higher ambition: to leave ecosystems better than they were found.

Among the installations generating the most discussion was a full-scale structural prototype using mycelium-based composite panels grown from agricultural waste. The panels demonstrated load-bearing performance comparable to conventional lightweight concrete while offering complete biological degradability at end of life. Several architecture firms indicated active interest in the technology for near-term projects.

The festival also hosted the first comprehensive retrospective of biophilic office design interventions across Scandinavia, documenting measurable outcomes in worker wellbeing, absenteeism, and cognitive performance across thirty-seven case studies spanning eight years. The data was unambiguous: spaces that incorporated natural light, vegetation, and acoustic variation produced consistently superior outcomes on all measured dimensions.

What was perhaps most striking about Copenhagen Architecture Week 2025 was not any single project but the baseline assumptions of the conversations. Questions that ten years ago would have been considered provocative or idealistic — can a building sequester more carbon than it emits? can a city district improve its local watershed? — were discussed as engineering challenges rather than philosophical aspirations.""",
            publishedAt = "3 days ago",
            viewCount = "5.1k",
            readTimeMinutes = 7,
            isVerifiedSource = false
        ),

        Article(
            id = 11,
            title = "The Political Economy of AI Regulation: Who Sets the Rules?",
            subtitle = "As AI governance frameworks proliferate, the contest over who controls AI's future is intensifying.",
            source = "Policy Prism",
            author = "Nadia Osei",
            authorRole = "Technology Policy Analyst",
            authorAvatarRes = R.drawable.avatar_placeholder,
            category = "POLITICS",
            imageRes = R.drawable.article_tech_ai,
            content = """The European Union's AI Act is now in force. The United States has issued executive orders and agency guidance documents. China has published its own algorithmic governance framework. And a growing cohort of middle-power nations — from Brazil to India to Singapore — are drafting their own regulatory approaches. The global AI governance landscape is fragmenting, and the consequences for both technology development and geopolitical competition are significant.

The EU approach is the most comprehensive enacted framework to date. The AI Act establishes a risk-tiered regulatory regime: low-risk applications face minimal oversight, high-risk applications require conformity assessments and ongoing monitoring, and prohibited applications are banned outright. The prohibited category includes social scoring systems, real-time biometric surveillance in public spaces (with law enforcement exceptions), and AI systems designed to manipulate users through subliminal techniques.

What the EU framework does not address — and what critics argue is its most significant omission — is the foundational models that underlie virtually all high-risk applications. Large language models, image generation systems, and multimodal AI platforms are classified as "general purpose AI" systems subject to transparency requirements but not the full conformity assessment regime. Critics argue this creates a regulatory gap at precisely the layer of the stack where the most consequential capabilities reside.

The US approach has prioritized sector-specific guidance over comprehensive legislation. Different agencies — the FDA for medical AI, the FTC for consumer protection, the CFTC for financial markets — have developed frameworks calibrated to their existing regulatory mandates. The result is coverage that is deep in some areas and absent in others, reflecting the structural difficulty of legislating technology that cuts across every economic sector simultaneously.

China's framework is distinctive in its emphasis on content and ideological outcomes rather than procedural compliance. Algorithmic systems that generate content are required to uphold "core socialist values" — a mandate that gives regulatory authorities broad latitude to intervene in AI outputs without a defined technical standard.

The contest over AI governance is simultaneously a contest over values, market access, and geopolitical influence. The framework that becomes the de facto global standard will shape not only what AI systems are built but who builds them and on whose terms.""",
            publishedAt = "4 days ago",
            viewCount = "16.3k",
            readTimeMinutes = 11,
            isVerifiedSource = true
        )
    )
}
