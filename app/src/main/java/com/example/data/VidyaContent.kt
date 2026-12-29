package com.example.data

object VidyaScholarshipsContent {
    const val LAST_VERIFIED_DATE = "Dec 2026"

    val scholarships: List<ScholarshipItem> = listOf(
        ScholarshipItem(
            id = "nsp_gateway",
            title = BiText(
                "National Scholarship Portal (NSP) — Central & UGC Schemes",
                "నేషనల్ స్కాలర్‌షిప్ పోర్టల్ (NSP) — కేంద్ర & UGC పథకాలు"
            ),
            provider = BiText(
                "Government of India (Official Unified Gateway)",
                "భారత ప్రభుత్వం (అధికారిక ఉమ్మడి పోర్టల్)"
            ),
            category = ScholarshipCategory.CENTRAL,
            status = VerificationStatus.OFFICIAL_PORTAL,
            lastVerified = LAST_VERIFIED_DATE,
            summary = BiText(
                "NSP is the single official portal where Indian students apply for many Central Government, UGC, AICTE, and participating State scholarship schemes (including Pre-Matric, Post-Matric, and Merit-cum-Means categories).",
                "కేంద్ర ప్రభుత్వం, UGC, AICTE మరియు పలు రాష్ట్ర ప్రభుత్వ స్కాలర్‌షిప్‌లకు (ప్రీ-మెట్రిక్, పోస్ట్-మెట్రిక్, మెరిట్-కమ్-మీన్స్) దరఖాస్తు చేసుకోవడానికి NSP ఒకే ఒక్క అధికారిక పోర్టల్."
            ),
            eligibility = listOf(
                BiText(
                    "Varies by scheme: typically depends on course level, category, family annual income limit, and previous exam percentage.",
                    "పథకాన్ని బట్టి మారుతుంది: సాధారణంగా కోర్సు స్థాయి, వర్గం, కుటుంబ వార్షిక ఆదాయ పరిమితి మరియు మార్కులపై ఆధారపడి ఉంటుంది."
                ),
                BiText(
                    "Must complete One-Time Registration (OTR) using Aadhaar / valid identity as specified by NSP.",
                    "NSP నిబంధనల ప్రకారం ఆధార్‌తో వన్-టైమ్ రిజిస్ట్రేషన్ (OTR) పూర్తి చేయాలి."
                ),
                BiText(
                    "Confirm exact current-year criteria inside each scheme's official PDF guideline on NSP.",
                    "ప్రతి పథకం ఖచ్చితమైన అర్హత నియమాలను NSPలోని అధికారిక మార్గదర్శకాలలో తప్పనిసరిగా తనిఖీ చేయండి."
                )
            ),
            benefits = BiText(
                "Scholarship amount, tuition/maintenance allowance, and renewal rules vary by scheme and are credited via DBT (Direct Benefit Transfer) to Aadhaar-seeded bank accounts. Confirm current amounts on scholarships.gov.in.",
                "స్కాలర్‌షిప్ మొత్తం, ట్యూషన్/మెయింటెనెన్స్ భత్యం పథకాన్ని బట్టి మారుతాయి మరియు DBT ద్వారా ఆధార్ లింక్ చేసిన బ్యాంక్ ఖాతాలో జమ అవుతాయి. ఖచ్చితమైన మొత్తాన్ని scholarships.gov.in లో చూడండి."
            ),
            documents = listOf(
                BiText("Aadhaar card & Aadhaar-seeded active bank account", "ఆధార్ కార్డ్ & ఆధార్ లింక్ చేసిన బ్యాంక్ ఖాతా"),
                BiText("Valid Income Certificate from competent authority", "సమర్థ అధికారి జారీ చేసిన ఆదాయ ధృవీకరణ పత్రం"),
                BiText("Caste / Community Certificate (if applicable)", "కుల ధృవీకరణ పత్రం (అవసరమైతే)"),
                BiText("Previous academic marksheets & current admission/bonafide proof", "గత మార్కుల మెమోలు & ప్రస్తుత బోనఫైడ్ సర్టిఫికేట్")
            ),
            howToApply = listOf(
                BiText("Visit scholarships.gov.in and complete OTR (One-Time Registration).", "scholarships.gov.in తెరిచి OTR (వన్-టైమ్ రిజిస్ట్రేషన్) పూర్తి చేయండి."),
                BiText("Log in and select the scheme matching your state, course, and eligibility.", "లాగిన్ అయి మీ రాష్ట్రం, కోర్సుకు సరిపోయే పథకాన్ని ఎంచుకోండి."),
                BiText("Fill in academic details carefully matching your certificates and upload clear scans.", "సర్టిఫికేట్లలోని విధంగానే వివరాలు నమోదు చేసి స్పష్టమైన పత్రాలను అప్‌లోడ్ చేయండి."),
                BiText("Submit and track institute-level and district/nodal verification status.", "సబ్మిట్ చేసిన తర్వాత కళాశాల మరియు జిల్లా స్థాయి ధృవీకరణ స్థితిని ట్రాక్ చేయండి.")
            ),
            deadlineNote = BiText(
                "Deadlines open and close each academic cycle per scheme. Always verify active closing dates on NSP.",
                "చివరి తేదీలు ప్రతి విద్యా సంవత్సరం పథకాన్ని బట్టి మారుతాయి. NSPలో తాజా తేదీలను తప్పనిసరిగా చూడండి."
            ),
            officialUrl = "https://scholarships.gov.in",
            officialLinkLabel = BiText("Visit scholarships.gov.in", "scholarships.gov.in తెరవండి")
        ),
        ScholarshipItem(
            id = "aicte_pragati_saksham",
            title = BiText(
                "AICTE Schemes (Pragati, Saksham & Swanath)",
                "AICTE పథకాలు (ప్రగతి, సక్షమ్ & స్వానాథ్)"
            ),
            provider = BiText(
                "All India Council for Technical Education (AICTE)",
                "ఆల్ ఇండియా కౌన్సిల్ ఫర్ టెక్నికల్ ఎడ్యుకేషన్ (AICTE)"
            ),
            category = ScholarshipCategory.GIRLS_SPECIAL,
            status = VerificationStatus.OFFICIAL_PORTAL,
            lastVerified = LAST_VERIFIED_DATE,
            summary = BiText(
                "AICTE offers dedicated support programmes for girl students in technical degree/diploma courses (Pragati), specially-abled students (Saksham), and eligible orphan/special-circumstance students (Swanath). Applications are generally routed through NSP.",
                "టెక్నికల్ డిగ్రీ/డిప్లొమా చదివే బాలికల కోసం (ప్రగతి), దివ్యాంగ విద్యార్థుల కోసం (సక్షమ్), మరియు ప్రత్యేక పరిస్థితుల విద్యార్థుల కోసం (స్వానాథ్) AICTE పథకాలు ఉన్నాయి. దరఖాస్తులు సాధారణంగా NSP ద్వారా జరుగుతాయి."
            ),
            eligibility = listOf(
                BiText(
                    "Enrolled in an AICTE-approved institution/programme (first year or lateral entry as per scheme notification).",
                    "AICTE ఆమోదించిన కళాశాలలో ప్రవేశం పొంది ఉండాలి (నోటిఫికేషన్ ప్రకారం మొదటి సంవత్సరం లేదా లేటరల్ ఎంట్రీ)."
                ),
                BiText(
                    "Family income limit, disability percentage (for Saksham), and special document proofs apply — confirm in the official AICTE notification.",
                    "కుటుంబ ఆదాయ పరిమితి, దివ్యాంగత శాతం (సక్షమ్ కోసం) మరియు ప్రత్యేక పత్రాలు వర్తిస్తాయి — అధికారిక నోటిఫికేషన్‌లో నిర్ధారించండి."
                )
            ),
            benefits = BiText(
                "Annual financial assistance toward tuition/college expenses as notified by AICTE for the active academic year. Always confirm exact amount on aicte-india.org and NSP.",
                "యాక్టివ్ విద్యా సంవత్సరానికి AICTE ప్రకటించిన ప్రకారం వార్షిక ఆర్థిక సహాయం లభిస్తుంది. ఖచ్చితమైన మొత్తాన్ని aicte-india.org మరియు NSPలో చూడండి."
            ),
            documents = listOf(
                BiText("10th / 12th / Diploma marksheets", "10వ / ఇంటర్ / డిప్లొమా మార్కుల మెమోలు"),
                BiText("Income Certificate & Admission Confirmation Letter", "ఆదాయ ధృవీకరణ పత్రం & అడ్మిషన్ లేఖ"),
                BiText("Bank passbook seeded with Aadhaar", "ఆధార్ లింక్ చేసిన బ్యాంక్ పాస్‌బుక్"),
                BiText("Disability / Death / Special Certificate (where applicable)", "దివ్యాంగ / ప్రత్యేక ధృవీకరణ పత్రం (అవసరమైతే)")
            ),
            howToApply = listOf(
                BiText("Check current-year scheme guidelines on aicte-india.org.", "aicte-india.orgలో తాజా పథకం మార్గదర్శకాలను చూడండి."),
                BiText("Apply online via the National Scholarship Portal (scholarships.gov.in).", "నేషనల్ స్కాలర్‌షిప్ పోర్టల్ (scholarships.gov.in) ద్వారా ఆన్‌లైన్‌లో దరఖాస్తు చేయండి."),
                BiText("Ensure your college verifies the application before the institute deadline.", "గడువు లోపు మీ కళాశాల దరఖాస్తును ధృవీకరించేలా చూసుకోండి.")
            ),
            deadlineNote = BiText(
                "Timeline varies each academic year. Check NSP & AICTE student scheme notices.",
                "ప్రతి సంవత్సరం తేదీలు మారుతాయి. NSP & AICTE నోటీసులను తనిఖీ చేయండి."
            ),
            officialUrl = "https://www.aicte-india.org/schemes/students-development-schemes",
            officialLinkLabel = BiText("Visit AICTE Schemes", "AICTE పథకాలు చూడండి")
        ),
        ScholarshipItem(
            id = "ap_jnanabhumi",
            title = BiText(
                "Andhra Pradesh — Jnanabhumi Portal (Post-Matric)",
                "ఆంధ్రప్రదేశ్ — జ్ఞానభూమి పోర్టల్ (పోస్ట్-మెట్రిక్)"
            ),
            provider = BiText(
                "Government of Andhra Pradesh",
                "ఆంధ్రప్రదేశ్ ప్రభుత్వం"
            ),
            category = ScholarshipCategory.STATE,
            status = VerificationStatus.OFFICIAL_PORTAL,
            lastVerified = LAST_VERIFIED_DATE,
            summary = BiText(
                "Official AP portal for Post-Matric scholarships, tuition fee support, and hostel/maintenance applications. Verify active scheme names, eligibility, and renewal steps directly on the portal.",
                "ఆంధ్రప్రదేశ్‌లో పోస్ట్-మెట్రిక్ స్కాలర్‌షిప్‌లు, ట్యూషన్ ఫీజు సహాయం మరియు హాస్టల్/మెయింటెనెన్స్ దరఖాస్తుల కోసం అధికారిక పోర్టల్. తాజా పథకం పేర్లు మరియు అర్హతలను పోర్టల్‌లో తనిఖీ చేయండి."
            ),
            eligibility = listOf(
                BiText("Applicable to eligible AP resident students pursuing approved post-matric courses.", "ఆమోదించిన పోస్ట్-మెట్రిక్ కోర్సులు చదివే అర్హులైన ఆంధ్రప్రదేశ్ విద్యార్థులకు."),
                BiText("Attendance, income, caste, and Aadhaar–bank seeding rules apply — check latest G.O. / portal circular.", "హాజరు, ఆదాయం, కులం మరియు ఆధార్-బ్యాంక్ లింక్ నియమాలు వర్తిస్తాయి — తాజా G.O./పోర్టల్ సర్క్యులర్ చూడండి.")
            ),
            benefits = BiText(
                "Supports eligible tuition fees and maintenance allowances subject to current state government norms. Verify exact details on jnanabhumi.ap.gov.in.",
                "రాష్ట్ర ప్రభుత్వ ప్రస్తుత నిబంధనల ప్రకారం అర్హత గల ట్యూషన్ ఫీజు మరియు మెయింటెనెన్స్ సహాయం. ఖచ్చితమైన వివరాలకు jnanabhumi.ap.gov.in చూడండి."
            ),
            documents = listOf(
                BiText("Aadhaar card & eKYC completion (via Sachivalayam / college)", "ఆధార్ కార్డ్ & eKYC పూర్తి (సచివాలయం / కళాశాల ద్వారా)"),
                BiText("Integrated Caste & Income Certificate / Rice Card (as required)", "కుల & ఆదాయ ధృవీకరణ పత్రం / రైస్ కార్డ్ (అవసరం మేరకు)"),
                BiText("Student/Mother active Aadhaar-linked bank account details", "ఆధార్ లింక్ చేసిన బ్యాంక్ ఖాతా వివరాలు"),
                BiText("Previous marksheet, CET allotment order, study certificates", "గత మార్కుల మెమో, అలాట్‌మెంట్ ఆర్డర్, స్టడీ సర్టిఫికేట్లు")
            ),
            howToApply = listOf(
                BiText("Log in or coordinate with your college/Grama-Ward Sachivalayam during open windows.", "దరఖాస్తు సమయంలో మీ కళాశాల లేదా గ్రామ/వార్డు సచివాలయంతో సంప్రదించండి."),
                BiText("Confirm biometric/eKYC and Aadhaar-NPCI mapping with your bank.", "బ్యాంక్‌లో ఆధార్-NPCI లింకింగ్ మరియు eKYC పూర్తి చేయండి."),
                BiText("Review your college submission status on jnanabhumi.ap.gov.in.", "jnanabhumi.ap.gov.inలో మీ దరఖాస్తు స్థితిని తనిఖీ చేయండి.")
            ),
            deadlineNote = BiText(
                "Check current academic year announcements on Jnanabhumi & your college notice board.",
                "తాజా తేదీలను జ్ఞానభూమి పోర్టల్ మరియు మీ కళాశాల నోటీస్ బోర్డులో చూడండి."
            ),
            officialUrl = "https://jnanabhumi.ap.gov.in",
            officialLinkLabel = BiText("Visit jnanabhumi.ap.gov.in", "జ్ఞానభూమి తెరవండి")
        ),
        ScholarshipItem(
            id = "ts_epass",
            title = BiText(
                "Telangana — TS ePASS Portal (Post-Matric)",
                "తెలంగాణ — TS ePASS పోర్టల్ (పోస్ట్-మెట్రిక్)"
            ),
            provider = BiText(
                "Government of Telangana",
                "తెలంగాణ ప్రభుత్వం"
            ),
            category = ScholarshipCategory.STATE,
            status = VerificationStatus.OFFICIAL_PORTAL,
            lastVerified = LAST_VERIFIED_DATE,
            summary = BiText(
                "Official Telangana ePASS portal handling Post-Matric scholarship registration, fee reimbursement tracking, renewal, and application status checks.",
                "తెలంగాణలో పోస్ట్-మెట్రిక్ స్కాలర్‌షిప్ రిజిస్ట్రేషన్, ఫీజు రీయింబర్స్‌మెంట్ ట్రాకింగ్, రెన్యువల్ మరియు స్టేటస్ చెక్ కోసం అధికారిక ePASS పోర్టల్."
            ),
            eligibility = listOf(
                BiText("Eligible Telangana resident students admitted to recognized post-matric courses.", "గుర్తింపు పొందిన పోస్ట్-మెట్రిక్ కోర్సులలో చేరిన అర్హులైన తెలంగాణ విద్యార్థులు."),
                BiText("Confirm exact income threshold, attendance requirements, and fresh/renewal eligibility on TS ePASS.", "ఖచ్చితమైన ఆదాయ పరిమితి, హాజరు మరియు ఫ్రెష్/రెన్యువల్ నియమాలను TS ePASSలో తనిఖీ చేయండి.")
            ),
            benefits = BiText(
                "Covers eligible tuition fee reimbursement (RTF) and maintenance fee (MTF) as notified by Telangana government departments.",
                "తెలంగాణ ప్రభుత్వ నిబంధనల ప్రకారం అర్హత గల ట్యూషన్ ఫీజు రీయింబర్స్‌మెంట్ (RTF) మరియు మెయింటెనెన్స్ ఫీజు (MTF) సహాయం."
            ),
            documents = listOf(
                BiText("SSC/10th hall ticket number, Aadhaar & mobile number", "SSC/10వ హాల్ టికెట్ నంబర్, ఆధార్ & మొబైల్ నంబర్"),
                BiText("MeeSeva Income Certificate & Caste Certificate (if applicable)", "మీసేవ ఆదాయ & కుల ధృవీకరణ పత్రం (అవసరమైతే)"),
                BiText("Bank passbook front page & study/bonafide certificates", "బ్యాంక్ పాస్‌బుక్ మొదటి పేజీ & స్టడీ/బోనఫైడ్ సర్టిఫికేట్లు"),
                BiText("Allotment order (for CET/counselling admissions)", "సీటు అలాట్‌మెంట్ ఆర్డర్ (కౌన్సెలింగ్ ప్రవేశాలకు)")
            ),
            howToApply = listOf(
                BiText("Open telanganaepass.cgg.gov.in → Post-Matric Services.", "telanganaepass.cgg.gov.in → పోస్ట్-మెట్రిక్ సేవలకు వెళ్లండి."),
                BiText("Complete Fresh Registration or Renewal with your verified details.", "సరైన వివరాలతో ఫ్రెష్ రిజిస్ట్రేషన్ లేదా రెన్యువల్ పూర్తి చేయండి."),
                BiText("Print the acknowledgement and submit signed copies to your college office.", "రసీదు ప్రింట్ తీసి సంతకం చేసిన కాపీలను మీ కళాశాల కార్యాలయంలో సమర్పించండి.")
            ),
            deadlineNote = BiText(
                "Fresh & Renewal deadlines are announced per academic year on TS ePASS.",
                "ఫ్రెష్ & రెన్యువల్ చివరి తేదీలు ప్రతి ఏడాది TS ePASSలో ప్రకటిస్తారు."
            ),
            officialUrl = "https://telanganaepass.cgg.gov.in",
            officialLinkLabel = BiText("Visit TS ePASS", "TS ePASS తెరవండి")
        ),
        ScholarshipItem(
            id = "ugc_scholarships",
            title = BiText(
                "UGC Scholarships & Fellowships Gateway",
                "UGC స్కాలర్‌షిప్‌లు & ఫెలోషిప్‌ల పోర్టల్"
            ),
            provider = BiText(
                "University Grants Commission (UGC)",
                "యూనివర్శిటీ గ్రాంట్స్ కమిషన్ (UGC)"
            ),
            category = ScholarshipCategory.CENTRAL,
            status = VerificationStatus.OFFICIAL_PORTAL,
            lastVerified = LAST_VERIFIED_DATE,
            summary = BiText(
                "Official UGC resource page for higher-education scholarships and fellowships (including undergraduate, postgraduate, and research-level notices). Always check which active schemes route through NSP.",
                "డిగ్రీ, పీజీ మరియు పరిశోధన స్థాయి విద్యార్థుల కోసం UGC స్కాలర్‌షిప్‌లు మరియు ఫెలోషిప్‌ల అధికారిక సమాచార పేజీ. యాక్టివ్ పథకాల కోసం NSPని కూడా చూడండి."
            ),
            eligibility = listOf(
                BiText("Depends on specific UGC programme (merit, regional, single-child, or research fellowship rules).", "ప్రతి UGC పథకాన్ని బట్టి (మెరిట్, ప్రాంతీయ, రీసెర్చ్ ఫెలోషిప్) నియమాలు మారుతాయి."),
                BiText("Must be enrolled in a UGC-recognized university or college.", "UGC గుర్తింపు పొందిన విశ్వవిద్యాలయం లేదా కళాశాలలో చదువుతూ ఉండాలి.")
            ),
            benefits = BiText(
                "Varies widely by scheme — verify official stipend/grant amounts directly on ugc.gov.in.",
                "పథకాన్ని బట్టి సహాయ మొత్తం మారుతుంది — ugc.gov.inలో ఖచ్చితమైన వివరాలను చూడండి."
            ),
            documents = listOf(
                BiText("Academic transcripts & university enrollment proof", "మార్కుల మెమోలు & కళాశాల ప్రవేశ ధృవీకరణ"),
                BiText("Aadhaar / ID proof & bank details", "ఆధార్ / గుర్తింపు కార్డ్ & బ్యాంక్ వివరాలు"),
                BiText("Scheme-specific affidavit or certificate if notified", "పథకానికి అవసరమైన ప్రత్యేక సర్టిఫికేట్")
            ),
            howToApply = listOf(
                BiText("Review current active notifications on ugc.gov.in.", "ugc.gov.inలో తాజా నోటిఫికేషన్లను చదవండి."),
                BiText("Submit online via NSP or the designated UGC portal listed in the notice.", "నోటీసులో చెప్పినట్లుగా NSP లేదా UGC పోర్టల్ ద్వారా దరఖాస్తు చేయండి.")
            ),
            deadlineNote = BiText(
                "Check active notice PDFs for exact opening and closing dates.",
                "ఖచ్చితమైన తేదీల కోసం యాక్టివ్ నోటీస్ PDFలను తనిఖీ చేయండి."
            ),
            officialUrl = "https://www.ugc.gov.in",
            officialLinkLabel = BiText("Visit ugc.gov.in", "ugc.gov.in తెరవండి")
        ),
        ScholarshipItem(
            id = "sample_walkthrough_scholarship",
            title = BiText(
                "Sample Entry: How to Read a Scholarship Notification",
                "నమూనా ఉదాహరణ: స్కాలర్‌షిప్ నోటిఫికేషన్‌ను ఎలా చదవాలి"
            ),
            provider = BiText(
                "vidyaSahayak Illustrative Sample (Not a Real Scheme)",
                "విద్యాసహాయక్ నమూనా ఉదాహరణ (నిజమైన పథకం కాదు)"
            ),
            category = ScholarshipCategory.SAMPLE,
            status = VerificationStatus.SAMPLE_GUIDE,
            lastVerified = LAST_VERIFIED_DATE,
            summary = BiText(
                "Sample illustration only: Never trust forwarded WhatsApp messages promising guaranteed money. Always check 5 key sections inside an official PDF before applying.",
                "ఇది నమూనా మాత్రమే: గ్యారెంటీ డబ్బు ఇస్తామనే వాట్సాప్ మెసేజ్‌లను నమ్మకండి. దరఖాస్తు చేసే ముందు అధికారిక PDFలో 5 ముఖ్య భాగాలను తప్పక చదవండి."
            ),
            eligibility = listOf(
                BiText("Sample Check 1: Is your course, year, and institution type explicitly listed?", "నమూనా చెక్ 1: మీ కోర్సు, సంవత్సరం మరియు కళాశాల పేరు స్పష్టంగా ఉన్నాయా?"),
                BiText("Sample Check 2: Check family income certificate financial year validity.", "నమూనా చెక్ 2: ఆదాయ ధృవీకరణ పత్రం ఏ ఆర్థిక సంవత్సరానికి చెల్లుతుందో చూడండి.")
            ),
            benefits = BiText(
                "Sample note: Real notifications state exact amount, whether tuition vs. maintenance is included, and renewal conditions (like minimum attendance or marks). No fee is charged to apply on official portals.",
                "నమూనా గమనిక: నిజమైన నోటిఫికేషన్లలో ఖచ్చితమైన మొత్తం, ట్యూషన్/మెయింటెనెన్స్ వివరాలు మరియు రెన్యువల్ నియమాలు ఉంటాయి. అధికారిక పోర్టల్‌లో దరఖాస్తుకు ఫీజు ఉండదు."
            ),
            documents = listOf(
                BiText("Sample: Verify file format (PDF/JPG) and size limit (often under 200 KB–500 KB).", "నమూనా: ఫైల్ ఫార్మాట్ (PDF/JPG) మరియు సైజ్ పరిమితిని తనిఖీ చేయండి."),
                BiText("Sample: Confirm your name matches across 10th Memo, Aadhaar & Bank Passbook.", "నమూనా: 10వ మెమో, ఆధార్ మరియు బ్యాంక్ పాస్‌బుక్‌లో మీ పేరు ఒకేలా ఉందో లేదో చూడండి.")
            ),
            howToApply = listOf(
                BiText("Download official PDF directly from a .gov.in or .nic.in website.", ".gov.in లేదా .nic.in వెబ్‌సైట్ నుండి మాత్రమే అధికారిక PDF డౌన్‌లోడ్ చేయండి."),
                BiText("Save your application ID & printed receipt safely for renewals.", "భవిష్యత్తు రెన్యువల్ కోసం అప్లికేషన్ ID మరియు రసీదును జాగ్రత్తగా దాచుకోండి.")
            ),
            deadlineNote = BiText(
                "Sample reminder: Apply at least 7 days before the closing date to avoid server slowdown.",
                "నమూనా సూచన: సర్వర్ సమస్యలు రాకుండా చివరి తేదీకి కనీసం 7 రోజుల ముందే దరఖాస్తు చేయండి."
            ),
            officialUrl = "https://scholarships.gov.in",
            officialLinkLabel = BiText("Verify via NSP (.gov.in)", "NSP (.gov.in)లో చూడండి")
        )
    )
}
