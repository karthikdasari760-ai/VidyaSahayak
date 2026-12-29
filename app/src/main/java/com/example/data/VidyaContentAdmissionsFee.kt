package com.example.data

object VidyaAdmissionsFeeContent {
    const val LAST_VERIFIED_DATE = "Dec 2026"

    val admissionPathways: List<AdmissionPathway> = listOf(
        AdmissionPathway(
            id = "eng_pharmacy",
            title = BiText("Engineering, Pharmacy & Agriculture", "ఇంజనీరింగ్, ఫార్మసీ & అగ్రికల్చర్"),
            streamTag = BiText("After 12th / Inter (MPC / BiPC)", "ఇంటర్ తర్వాత (MPC / BiPC)"),
            status = VerificationStatus.OFFICIAL_PORTAL,
            lastVerified = LAST_VERIFIED_DATE,
            overview = BiText(
                "Admission to B.Tech / B.E., B.Pharmacy, and related degrees typically happens through national exams (JEE Main / JoSAA) or state CET counselling (such as AP EAPCET / TG EAPCET).",
                "B.Tech / B.E., B.Pharmacy కోర్సులలో ప్రవేశం సాధారణంగా జాతీయ పరీక్షలు (JEE Main / JoSAA) లేదా రాష్ట్ర CET కౌన్సెలింగ్ (AP EAPCET / TG EAPCET) ద్వారా జరుగుతుంది."
            ),
            exams = BiText(
                "JEE Main (NTA) • State EAPCET / CETs • JoSAA / State Counselling",
                "JEE Main (NTA) • రాష్ట్ర EAPCET / CETలు • JoSAA / రాష్ట్ర కౌన్సెలింగ్"
            ),
            eligibility = listOf(
                BiText("10+2 / Intermediate pass with required subjects (Physics, Chemistry, Math/Biology).", "అవసరమైన సబ్జెక్టులతో ఇంటర్/12వ తరగతి ఉత్తీర్ణత."),
                BiText("Verify minimum marks %, age, and local/non-local rules on the active exam brochure.", "కనీస మార్కులు, వయస్సు మరియు లోకల్ నియమాలను తాజా అధికారిక బ్రోచర్‌లో చూడండి.")
            ),
            counsellingSteps = listOf(
                BiText("Download your rank card & keep original certificates ready.", "ర్యాంక్ కార్డ్ డౌన్‌లోడ్ చేసి ఒరిజినల్ సర్టిఫికేట్లను సిద్ధం చేసుకోండి."),
                BiText("Register online on the official counselling portal & pay processing fee.", "అధికారిక కౌన్సెలింగ్ పోర్టల్‌లో రిజిస్ట్రేషన్ చేసి ఫీజు చెల్లించండి."),
                BiText("Complete certificate verification (online or at Help Line Centre).", "సర్టిఫికేట్ ధృవీకరణ (ఆన్‌లైన్ లేదా హెల్ప్‌లైన్ సెంటర్‌లో) పూర్తి చేయండి."),
                BiText("Enter Web Options — list your preferred colleges and branches in priority order.", "వెబ్ ఆప్షన్లలో మీకు ఇష్టమైన కళాశాలలు, బ్రాంచీలను ప్రాధాన్యత క్రమంలో ఇవ్వండి."),
                BiText("Download seat allotment letter & report to college before the deadline.", "సీటు అలాట్‌మెంట్ లేఖ డౌన్‌లోడ్ చేసి గడువులోగా కళాశాలలో రిపోర్ట్ చేయండి.")
            ),
            officialUrl = "https://jeemain.nta.nic.in",
            officialLinkLabel = BiText("JEE Main Official Portal", "JEE Main అధికారిక పోర్టల్")
        ),
        AdmissionPathway(
            id = "medical_neet",
            title = BiText("Medical & Allied Health Sciences (MBBS / BDS)", "మెడికల్ & అనుబంధ ఆరోగ్య కోర్సులు (MBBS / BDS)"),
            streamTag = BiText("After 12th / Inter (BiPC)", "ఇంటర్ తర్వాత (BiPC)"),
            status = VerificationStatus.OFFICIAL_PORTAL,
            lastVerified = LAST_VERIFIED_DATE,
            overview = BiText(
                "NEET-UG is the national entrance exam for MBBS, BDS, and several AYUSH courses across India. All-India quota seats are filled through MCC, while state quota seats are handled by state health universities.",
                "భారతదేశంలో MBBS, BDS మరియు పలు AYUSH కోర్సుల కోసం NEET-UG జాతీయ ప్రవేశ పరీక్ష. ఆల్-ఇండియా కోటా MCC ద్వారా, రాష్ట్ర కోటా రాష్ట్ర హెల్త్ యూనివర్శిటీల ద్వారా జరుగుతుంది."
            ),
            exams = BiText(
                "NEET-UG (NTA) • MCC Counselling • State Health University Counselling",
                "NEET-UG (NTA) • MCC కౌన్సెలింగ్ • రాష్ట్ర హెల్త్ యూనివర్శిటీ కౌన్సెలింగ్"
            ),
            eligibility = listOf(
                BiText("10+2 with Physics, Chemistry, Biology/Biotechnology & English as per NMC/NTA rules.", "NMC/NTA నిబంధనల ప్రకారం BiPC మరియు ఇంగ్లీష్‌తో ఇంటర్ ఉత్తీర్ణత."),
                BiText("Check active NEET-UG Information Bulletin for exact qualifying criteria and age rules.", "ఖచ్చితమైన అర్హత నియమాల కోసం తాజా NEET-UG ఇన్ఫర్మేషన్ బులెటిన్‌ను చూడండి.")
            ),
            counsellingSteps = listOf(
                BiText("Appear for NEET-UG and download the official scorecard.", "NEET-UG రాసి అధికారిక స్కోర్‌కార్డ్ డౌన్‌లోడ్ చేసుకోండి."),
                BiText("Check separate notices for MCC (All India) and your State Health University.", "MCC (ఆల్ ఇండియా) మరియు మీ రాష్ట్ర హెల్త్ యూనివర్శిటీ నోటీసులను విడిగా చూడండి."),
                BiText("Register, upload documents, lock college choices, and track Round 1/2/Mop-up.", "రిజిస్ట్రేషన్, పత్రాల అప్‌లోడ్, ఛాయిస్ లాకింగ్ చేసి రౌండ్లను ట్రాక్ చేయండి.")
            ),
            officialUrl = "https://neet.nta.nic.in",
            officialLinkLabel = BiText("NEET-UG Official Portal", "NEET-UG అధికారిక పోర్టల్")
        ),
        AdmissionPathway(
            id = "degree_cuet",
            title = BiText("General Degree (B.A., B.Sc., B.Com., BBA)", "డిగ్రీ కోర్సులు (B.A., B.Sc., B.Com., BBA)"),
            streamTag = BiText("After 12th / Inter (Any Stream)", "ఇంటర్ తర్వాత (ఏ గ్రూప్ అయినా)"),
            status = VerificationStatus.OFFICIAL_PORTAL,
            lastVerified = LAST_VERIFIED_DATE,
            overview = BiText(
                "For Central Universities, CUET-UG is commonly used. For state government & aided degree colleges, unified state portals (like DOST in Telangana or OAMDC in Andhra Pradesh) streamline applications.",
                "కేంద్ర విశ్వవిద్యాలయాలకు సాధారణంగా CUET-UG ఉపయోగిస్తారు. రాష్ట్ర ప్రభుత్వ డిగ్రీ కళాశాలలకు DOST (తెలంగాణ), OAMDC (ఆంధ్రప్రదేశ్) వంటి పోర్టల్‌ల ద్వారా ప్రవేశాలు జరుగుతాయి."
            ),
            exams = BiText(
                "CUET-UG (Central Universities) • State Degree Portals (DOST / OAMDC)",
                "CUET-UG (కేంద్ర విశ్వవిద్యాలయాలు) • రాష్ట్ర డిగ్రీ పోర్టల్‌లు (DOST / OAMDC)"
            ),
            eligibility = listOf(
                BiText("Passed 10+2 / Intermediate or equivalent from a recognized board.", "గుర్తింపు పొందిన బోర్డు నుండి ఇంటర్ / 12వ తరగతి ఉత్తీర్ణత."),
                BiText("Specific subject combinations may apply for Honours / B.Sc. programmes.", "ఆనర్స్ / B.Sc. కోర్సులకు ప్రత్యేక సబ్జెక్టు నియమాలు ఉండవచ్చు.")
            ),
            counsellingSteps = listOf(
                BiText("Check whether your target university uses CUET-UG or a state admission portal.", "మీరు ఎంచుకున్న కళాశాల CUET-UG లేదా రాష్ట్ర పోర్టల్‌ను ఉపయోగిస్తుందో లేదో తనిఖీ చేయండి."),
                BiText("Keep 10th memo, Inter memo, TC, caste/income certificates ready before applying.", "10వ, ఇంటర్ మెమోలు, TC, కుల/ఆదాయ సర్టిఫికేట్లను సిద్ధంగా ఉంచండి."),
                BiText("Choose multiple colleges in order of preference and confirm seat allotment promptly.", "ప్రాధాన్యత క్రమంలో పలు కళాశాలలను ఎంచుకుని సీటును సమయానికి నిర్ధారించండి.")
            ),
            officialUrl = "https://cuet.nta.nic.in",
            officialLinkLabel = BiText("CUET-UG Official Portal", "CUET-UG అధికారిక పోర్టల్")
        ),
        AdmissionPathway(
            id = "diploma_poly",
            title = BiText("Diploma, Polytechnic & ITI Pathways", "డిప్లొమా, పాలిటెక్నిక్ & ITI మార్గాలు"),
            streamTag = BiText("After 10th Class / SSC", "10వ తరగతి తర్వాత"),
            status = VerificationStatus.SAMPLE_GUIDE,
            lastVerified = LAST_VERIFIED_DATE,
            overview = BiText(
                "General guidance: After 10th class, students looking for early technical skills and practical jobs can explore Polytechnic Diplomas (via state POLYCET exams) or ITI trades. Confirm exact state portal links on your state technical education board website.",
                "సాధారణ మార్గదర్శి: 10వ తరగతి తర్వాత సాంకేతిక నైపుణ్యాలు, ఉద్యోగ అవకాశాలు కోరుకునే విద్యార్థులు పాలిటెక్నిక్ డిప్లొమా (రాష్ట్ర POLYCET పరీక్షలు) లేదా ITI కోర్సులను పరిశీలించవచ్చు. ఖచ్చితమైన లింకుల కోసం మీ రాష్ట్ర సాంకేతిక విద్యా బోర్డు వెబ్‌సైట్ చూడండి."
            ),
            exams = BiText(
                "State POLYCET / Diploma Counselling • NCVT / State ITI Admissions",
                "రాష్ట్ర POLYCET / డిప్లొమా కౌన్సెలింగ్ • NCVT / రాష్ట్ర ITI ప్రవేశాలు"
            ),
            eligibility = listOf(
                BiText("10th / SSC pass from a recognized board (exact subject rules vary by state).", "గుర్తింపు పొందిన బోర్డు నుండి 10వ తరగతి ఉత్తీర్ణత."),
                BiText("Diploma holders can often enter 2nd year B.Tech later via lateral entry exams (e.g., ECET).", "డిప్లొమా తర్వాత లేటరల్ ఎంట్రీ పరీక్షల (ఉదా: ECET) ద్వారా B.Tech 2వ ఏడాదిలో చేరవచ్చు.")
            ),
            counsellingSteps = listOf(
                BiText("Register for your state POLYCET or ITI counselling during the official schedule.", "అధికారిక తేదీలలో రాష్ట్ర POLYCET లేదా ITI కౌన్సెలింగ్‌కు రిజిస్ట్రేషన్ చేయండి."),
                BiText("Attend certificate verification and select practical branches close to your goals.", "సర్టిఫికేట్ ధృవీకరణ పూర్తి చేసి మీ లక్ష్యానికి సరిపోయే బ్రాంచీని ఎంచుకోండి.")
            ),
            officialUrl = "https://www.aicte-india.org",
            officialLinkLabel = BiText("AICTE Technical Education", "AICTE పోర్టల్ చూడండి")
        )
    )

    val feeJourneySteps: List<FeeReimbursementStep> = listOf(
        FeeReimbursementStep(
            stepNumber = 1,
            title = BiText("Eligible Admission", "అర్హత గల ప్రవేశం"),
            description = BiText(
                "Most state fee reimbursement schemes cover students admitted through official counselling/convener quota in recognized colleges (verify management quota exclusions on your state portal).",
                "చాలా రాష్ట్ర ఫీజు రీయింబర్స్‌మెంట్ పథకాలు అధికారిక కౌన్సెలింగ్ / కన్వీనర్ కోటా ద్వారా చేరిన విద్యార్థులకు వర్తిస్తాయి (మీ రాష్ట్ర పోర్టల్‌లో నియమాలను నిర్ధారించండి)."
            )
        ),
        FeeReimbursementStep(
            stepNumber = 2,
            title = BiText("Aadhaar–Bank NPCI Link", "ఆధార్–బ్యాంక్ NPCI లింకింగ్"),
            description = BiText(
                "Ensure the student's (or designated parent's, per state rule) active bank account is Aadhaar-seeded and enabled for Direct Benefit Transfer (DBT).",
                "విద్యార్థి (లేదా రాష్ట్ర నియమం ప్రకారం తల్లి/తండ్రి) బ్యాంక్ ఖాతాకు ఆధార్ NPCI/DBT లింక్ అయి ఉందో లేదో బ్యాంక్‌లో నిర్ధారించుకోండి."
            )
        ),
        FeeReimbursementStep(
            stepNumber = 3,
            title = BiText("Online Application & Documents", "ఆన్‌లైన్ దరఖాస్తు & పత్రాలు"),
            description = BiText(
                "Submit fresh application on your official state portal with income certificate, caste certificate (if applicable), marksheets, and allotment order.",
                "మీ రాష్ట్ర అధికారిక పోర్టల్‌లో ఆదాయ, కుల (అవసరమైతే) సర్టిఫికేట్లు, మార్కుల మెమోలు మరియు అలాట్‌మెంట్ ఆర్డర్‌తో దరఖాస్తు చేయండి."
            )
        ),
        FeeReimbursementStep(
            stepNumber = 4,
            title = BiText("College Verification & eKYC", "కళాశాల ధృవీకరణ & eKYC"),
            description = BiText(
                "Submit the printed copy to your college scholarship cell and complete biometric / eKYC authentication within the portal deadline.",
                "ప్రింట్ చేసిన కాపీని కళాశాల స్కాలర్‌షిప్ సెల్‌లో ఇచ్చి గడువులోపు బయోమెట్రిక్ / eKYC పూర్తి చేయండి."
            )
        ),
        FeeReimbursementStep(
            stepNumber = 5,
            title = BiText("Sanction & Disbursement Tracking", "మంజూరు & జమ ట్రాకింగ్"),
            description = BiText(
                "Check status periodically on your official portal to see whether funds are credited to your account or your institution as per current state rules.",
                "నిధులు మీ ఖాతాకు లేదా కళాశాలకు జమ అయ్యాయో లేదో అధికారిక పోర్టల్‌లో తరచుగా తనిఖీ చేయండి."
            )
        )
    )

    val feeSections: List<FeeReimbursementSection> = listOf(
        FeeReimbursementSection(
            id = "fee_types",
            title = BiText("Tuition Fee vs. Maintenance Fee", "ట్యూషన్ ఫీజు & మెయింటెనెన్స్ ఫీజు"),
            subtitle = BiText("Understanding the two common parts", "రెండు సాధారణ భాగాలను అర్థం చేసుకోండి"),
            points = listOf(
                BiText(
                    "Tuition Fee Reimbursement (RTF / College Fee): Covers approved course tuition fees up to the government-notified ceiling.",
                    "ట్యూషన్ ఫీజు రీయింబర్స్‌మెంట్ (RTF): ప్రభుత్వ నిబంధనల పరిమితి వరకు కళాశాల ట్యూషన్ ఫీజుకు సహాయం."
                ),
                BiText(
                    "Maintenance / Mess Allowance (MTF): Supports hostel, food, or study expenses for eligible day-scholars and hostellers.",
                    "మెయింటెనెన్స్ భత్యం (MTF): అర్హత గల విద్యార్థుల హాస్టల్, భోజనం మరియు చదువు ఖర్చులకు సహాయం."
                ),
                BiText(
                    "Note: Exact amounts and whether payment goes to the college or mother/student account differ by state and academic year.",
                    "గమనిక: ఖచ్చితమైన మొత్తాలు మరియు చెల్లింపు విధానం రాష్ట్రాన్ని, విద్యా సంవత్సరాన్ని బట్టి మారుతాయి."
                )
            )
        ),
        FeeReimbursementSection(
            id = "fee_renewal",
            title = BiText("Annual Renewal Checklist", "వార్షిక రెన్యువల్ జాబితా"),
            subtitle = BiText("Complete every year of your course", "కోర్సు ప్రతి సంవత్సరం పూర్తి చేయాలి"),
            points = listOf(
                BiText("Maintain minimum required attendance (many states require 75% — confirm your state rule).", "కనీస హాజరు (చాలా రాష్ట్రాలలో 75% — మీ రాష్ట్ర నియమాన్ని నిర్ధారించండి) కలిగి ఉండండి."),
                BiText("Get promoted to the next academic year / pass required subjects.", "తదుపరి సంవత్సరానికి ప్రమోట్ అయి ఉండాలి / అవసరమైన సబ్జెక్టులలో ఉత్తీర్ణత పొందాలి."),
                BiText("Renew before the portal deadline using the previous year's application ID.", "గత సంవత్సరం అప్లికేషన్ IDతో గడువులోపు రెన్యువల్ చేయండి."),
                BiText("Keep Aadhaar eKYC and bank account active (avoid dormant accounts).", "ఆధార్ eKYC మరియు బ్యాంక్ ఖాతా యాక్టివ్‌గా ఉంచండి.")
            )
        ),
        FeeReimbursementSection(
            id = "fee_mistakes",
            title = BiText("Common Reasons for Delay or Rejection", "ఆలస్యం లేదా తిరస్కరణకు సాధారణ కారణాలు"),
            subtitle = BiText("Fix these early before applying", "దరఖాస్తుకు ముందే వీటిని సరిచేయండి"),
            points = listOf(
                BiText("Name spelling mismatch between 10th Memo, Aadhaar, and Bank Passbook.", "10వ మెమో, ఆధార్ మరియు బ్యాంక్ పాస్‌బుక్‌లో పేరు స్పెల్లింగ్ తేడా ఉండటం."),
                BiText("Bank account not seeded with Aadhaar for NPCI/DBT transfers.", "బ్యాంక్ ఖాతాకు ఆధార్ NPCI/DBT లింక్ కాకపోవడం."),
                BiText("Expired income certificate or blurry unreadable uploaded scans.", "ఆదాయ సర్టిఫికేట్ గడువు ముగియడం లేదా అస్పష్టమైన స్కాన్‌లు అప్‌లోడ్ చేయడం."),
                BiText("Missing college-level forwarding or skipping annual eKYC.", "కళాశాల ధృవీకరణ జరగకపోవడం లేదా వార్షిక eKYC చేయకపోవడం.")
            ),
            officialUrl = "https://scholarships.gov.in",
            officialLinkLabel = BiText("Check Official NSP Portal", "అధికారిక NSP పోర్టల్ చూడండి")
        )
    )
}
