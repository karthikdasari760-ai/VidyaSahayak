package com.example.data

object VidyaDocsFaqsContent {
    const val LAST_VERIFIED_DATE = "Dec 2026"

    val documents: List<DocumentItem> = listOf(
        DocumentItem(
            id = "doc_aadhaar",
            title = BiText("Aadhaar Card (Student & Parent)", "ఆధార్ కార్డ్ (విద్యార్థి & తల్లి/తండ్రి)"),
            category = DocumentCategory.IDENTITY,
            isMandatoryUsually = true,
            whyNeeded = BiText(
                "Used for identity verification, OTR registration, eKYC, and DBT bank seeding.",
                "గుర్తింపు ధృవీకరణ, OTR రిజిస్ట్రేషన్, eKYC మరియు DBT బ్యాంక్ లింకింగ్ కోసం అవసరం."
            ),
            whereToGet = BiText(
                "UIDAI / Authorized Aadhaar Seva Kendra (update mobile number & spelling if needed).",
                "UIDAI / అధికారిక ఆధార్ సేవా కేంద్రం (అవసరమైతే మొబైల్ నంబర్ & పేరు అప్‌డేట్ చేయండి)."
            ),
            tip = BiText(
                "Make sure student name & date of birth match your 10th class marksheet exactly.",
                "మీ పేరు మరియు పుట్టిన తేదీ 10వ తరగతి మెమోతో సరిగ్గా సరిపోలుతున్నాయో లేదో చూడండి."
            )
        ),
        DocumentItem(
            id = "doc_photo",
            title = BiText("Passport-Size Photographs", "పాస్‌పోర్ట్ సైజ్ ఫోటోలు"),
            category = DocumentCategory.IDENTITY,
            isMandatoryUsually = true,
            whyNeeded = BiText(
                "Required for online application uploads, exam admit cards, and college files.",
                "ఆన్‌లైన్ దరఖాస్తులు, హాల్ టికెట్లు మరియు కళాశాల ఫైళ్ల కోసం అవసరం."
            ),
            whereToGet = BiText(
                "Recent clear photo with light/white background (keep both printed & digital JPG).",
                "తెలుపు/లేత రంగు బ్యాక్‌గ్రౌండ్‌తో తాజా ఫోటో (ప్రింట్ & JPG ఫైల్ రెండూ ఉంచండి)."
            ),
            tip = BiText(
                "Avoid cropped selfies; most portals reject unclear or shadowed photos.",
                "సెల్ఫీలు ఉపయోగించవద్దు; స్పష్టమైన ఫోటోలు మాత్రమే అప్‌లోడ్ చేయండి."
            )
        ),
        DocumentItem(
            id = "doc_income",
            title = BiText("Income Certificate", "ఆదాయ ధృవీకరణ పత్రం"),
            category = DocumentCategory.INCOME_CATEGORY,
            isMandatoryUsually = true,
            whyNeeded = BiText(
                "Confirms family annual income to check eligibility for scholarships and fee reimbursement.",
                "స్కాలర్‌షిప్‌లు మరియు ఫీజు రీయింబర్స్‌మెంట్ అర్హత కోసం కుటుంబ వార్షిక ఆదాయాన్ని నిర్ధారిస్తుంది."
            ),
            whereToGet = BiText(
                "MeeSeva, Grama/Ward Sachivalayam, or Tehsildar / Revenue Office in your state.",
                "మీసేవ, గ్రామ/వార్డు సచివాలయం లేదా తహశీల్దార్ కార్యాలయం ద్వారా పొందవచ్చు."
            ),
            tip = BiText(
                "Check validity period — many portals require a certificate issued for the current financial year.",
                "గడువును తనిఖీ చేయండి — చాలా పోర్టల్‌లకు తాజా ఆర్థిక సంవత్సరం సర్టిఫికేట్ అవసరం."
            )
        ),
        DocumentItem(
            id = "doc_caste",
            title = BiText("Caste / Community Certificate", "కుల ధృవీకరణ పత్రం"),
            category = DocumentCategory.INCOME_CATEGORY,
            isMandatoryUsually = false,
            whyNeeded = BiText(
                "Required where applicable for SC, ST, BC, EWS, or Minority category reservations & schemes.",
                "SC, ST, BC, EWS లేదా మైనారిటీ రిజర్వేషన్ & పథకాల కోసం (అవసరమైన చోట) అవసరం."
            ),
            whereToGet = BiText(
                "MeeSeva, Grama/Ward Sachivalayam, or competent Revenue Officer (with digital QR/number).",
                "మీసేవ, గ్రామ/వార్డు సచివాలయం లేదా సమర్థ రెవెన్యూ అధికారి వద్ద పొందవచ్చు."
            ),
            tip = BiText(
                "Always keep an updated digitally signed integrated certificate if your state uses one.",
                "మీ రాష్ట్రంలో డిజిటల్ ఇంటిగ్రేటెడ్ సర్టిఫికేట్ అందుబాటులో ఉంటే దానిని ఉంచుకోండి."
            )
        ),
        DocumentItem(
            id = "doc_marksheets",
            title = BiText("Academic Marksheets (10th, 12th / Inter, Semesters)", "మార్కుల మెమోలు (10వ, ఇంటర్, సెమిస్టర్)"),
            category = DocumentCategory.ACADEMIC,
            isMandatoryUsually = true,
            whyNeeded = BiText(
                "Verifies educational qualification, promotion, and minimum percentage rules.",
                "విద్యార్హత, తదుపరి తరగతి ప్రమోషన్ మరియు కనీస మార్కుల నియమాలను నిర్ధారిస్తుంది."
            ),
            whereToGet = BiText(
                "Your school/college board or DigiLocker verified digital copies.",
                "మీ పాఠశాల/కళాశాల బోర్డు లేదా డిజీలాకర్ (DigiLocker) నుండి పొందవచ్చు."
            ),
            tip = BiText(
                "Keep both front and back clear scans saved in one folder on your phone.",
                "ముందు మరియు వెనుక స్పష్టమైన స్కాన్‌లను మీ ఫోన్‌లో ఒకే ఫోల్డర్‌లో సేవ్ చేయండి."
            )
        ),
        DocumentItem(
            id = "doc_allotment_rank",
            title = BiText("Entrance Rank Card & Allotment Order", "ప్రవేశ పరీక్ష ర్యాంక్ కార్డ్ & సీటు అలాట్‌మెంట్"),
            category = DocumentCategory.ACADEMIC,
            isMandatoryUsually = false,
            whyNeeded = BiText(
                "Needed for counselling-based admissions (EAPCET, JEE, NEET, DOST, etc.) and fee reimbursement.",
                "కౌన్సెలింగ్ ప్రవేశాలు (EAPCET, JEE, NEET, DOST మొదలైనవి) మరియు ఫీజు రీయింబర్స్‌మెంట్ కోసం అవసరం."
            ),
            whereToGet = BiText(
                "Official exam / counselling portal download page.",
                "అధికారిక పరీక్ష / కౌన్సెలింగ్ పోర్టల్ నుండి డౌన్‌లోడ్ చేయాలి."
            ),
            tip = BiText(
                "Print 3 extra copies right after downloading — colleges ask for them during admission.",
                "డౌన్‌లోడ్ చేసిన వెంటనే 3 అదనపు ప్రింట్లు తీసుకోండి."
            )
        ),
        DocumentItem(
            id = "doc_bank",
            title = BiText("Bank Passbook + Aadhaar NPCI Seeding", "బ్యాంక్ పాస్‌బుక్ + ఆధార్ NPCI లింకింగ్"),
            category = DocumentCategory.BANK_RESIDENCY,
            isMandatoryUsually = true,
            whyNeeded = BiText(
                "Ensures scholarship or allowance funds arrive directly via DBT without failure.",
                "స్కాలర్‌షిప్ మొత్తం నేరుగా DBT ద్వారా ఎలాంటి సమస్య లేకుండా బ్యాంక్ ఖాతాలో జమ అవడానికి అవసరం."
            ),
            whereToGet = BiText(
                "Your bank branch (confirm active account, IFSC code, and NPCI DBT mapper status).",
                "మీ బ్యాంక్ బ్రాంచ్‌లో ఖాతా యాక్టివ్ స్థితి, IFSC కోడ్ మరియు NPCI DBT లింకింగ్ నిర్ధారించండి."
            ),
            tip = BiText(
                "Aadhaar linked to bank KYC is different from NPCI DBT seeding — explicitly ask the bank for NPCI mapping.",
                "సాధారణ KYC కంటే NPCI DBT సీడింగ్ వేరు — బ్యాంక్‌లో ప్రత్యేకంగా NPCI మ్యాపింగ్ గురించి అడగండి."
            )
        ),
        DocumentItem(
            id = "doc_study",
            title = BiText("Study / Bonafide Certificate", "స్టడీ / బోనఫైడ్ సర్టిఫికేట్"),
            category = DocumentCategory.BANK_RESIDENCY,
            isMandatoryUsually = true,
            whyNeeded = BiText(
                "Proves current enrollment and past years of study (typically last 7 years for local status in several states).",
                "ప్రస్తుత కళాశాల ప్రవేశం మరియు గత చదువు వివరాలను (చాలా రాష్ట్రాలలో లోకల్ స్టేటస్ కోసం) ధృవీకరిస్తుంది."
            ),
            whereToGet = BiText(
                "Headmaster / Principal of your current and previously attended schools/colleges.",
                "మీ ప్రస్తుత మరియు గత పాఠశాల/కళాశాల ప్రిన్సిపాల్ నుండి పొందవచ్చు."
            ),
            tip = BiText(
                "Check that the official college stamp and principal's signature are clearly visible.",
                "కళాశాల స్టాంప్ మరియు ప్రిన్సిపాల్ సంతకం స్పష్టంగా ఉన్నాయో లేదో చూడండి."
            )
        ),
        DocumentItem(
            id = "doc_tc",
            title = BiText("Transfer Certificate (TC)", "ట్రాన్స్‌ఫర్ సర్టిఫికేట్ (TC)"),
            category = DocumentCategory.ACADEMIC,
            isMandatoryUsually = true,
            whyNeeded = BiText(
                "Required by the new college during final admission reporting.",
                "కొత్త కళాశాలలో తుది ప్రవేశ రిపోర్టింగ్ సమయంలో తప్పనిసరిగా అవసరం."
            ),
            whereToGet = BiText(
                "Issued by the last school or college you completed.",
                "మీరు చివరగా చదివిన పాఠశాల లేదా కళాశాల జారీ చేస్తుంది."
            ),
            tip = BiText(
                "Save a scanned PDF copy of your TC before submitting the original to your new college.",
                "ఒరిజినల్ TCని కళాశాలలో ఇచ్చే ముందు స్కాన్ చేసి PDF కాపీని దాచుకోండి."
            )
        ),
        DocumentItem(
            id = "doc_residence",
            title = BiText("Residence / Nativity Certificate (If Required)", "నివాస / నేటివిటీ సర్టిఫికేట్ (అవసరమైతే)"),
            category = DocumentCategory.BANK_RESIDENCY,
            isMandatoryUsually = false,
            whyNeeded = BiText(
                "Needed when local/state residency is not fully covered by study certificates.",
                "స్టడీ సర్టిఫికేట్ల ద్వారా లోకల్/రాష్ట్ర నివాసం పూర్తిగా ధృవీకరించబడనప్పుడు అవసరం."
            ),
            whereToGet = BiText(
                "MeeSeva, Grama/Ward Sachivalayam, or local Revenue Office.",
                "మీసేవ, గ్రామ/వార్డు సచివాలయం లేదా స్థానిక రెవెన్యూ కార్యాలయం."
            ),
            tip = BiText(
                "Keep a clean copy if applying for state quota seats or post-matric schemes.",
                "రాష్ట్ర కోటా సీట్లు లేదా స్కాలర్‌షిప్‌ల కోసం స్పష్టమైన కాపీ ఉంచండి."
            )
        )
    )

    val faqs: List<FaqItem> = listOf(
        FaqItem(
            id = "faq_1",
            category = FaqCategory.SCHOLARSHIPS,
            question = BiText(
                "Does any official government scholarship portal charge an application fee?",
                "ప్రభుత్వ స్కాలర్‌షిప్ పోర్టల్‌లో దరఖాస్తు చేయడానికి ఫీజు ఉంటుందా?"
            ),
            answer = BiText(
                "Official portals like the National Scholarship Portal (scholarships.gov.in) generally do not charge students to apply. Be cautious of middlemen or unofficial websites asking for fees or guaranteeing selection.",
                "నేషనల్ స్కాలర్‌షిప్ పోర్టల్ (scholarships.gov.in) వంటి అధికారిక పోర్టల్‌లలో దరఖాస్తుకు సాధారణంగా ఎలాంటి ఫీజు ఉండదు. డబ్బు అడిగే మధ్యవర్తులు లేదా అనధికార వెబ్‌సైట్ల పట్ల జాగ్రత్తగా ఉండండి."
            )
        ),
        FaqItem(
            id = "faq_2",
            category = FaqCategory.SCHOLARSHIPS,
            question = BiText(
                "Can I apply for two government scholarships at the same time?",
                "నేను ఒకేసారి రెండు ప్రభుత్వ స్కాలర్‌షిప్‌లకు దరఖాస్తు చేయవచ్చా?"
            ),
            answer = BiText(
                "Most government rules allow a student to receive only one major scholarship / fee reimbursement benefit per academic year (unless a specific scheme explicitly permits combining). Check the official guideline PDF before applying to multiple schemes.",
                "చాలా ప్రభుత్వ నిబంధనల ప్రకారం ఒక విద్యా సంవత్సరంలో ఒక ప్రధాన స్కాలర్‌షిప్ / ఫీజు రీయింబర్స్‌మెంట్ మాత్రమే పొందవచ్చు (ప్రత్యేక పథకం అనుమతిస్తే తప్ప). దరఖాస్తుకు ముందే అధికారిక మార్గదర్శకాలు చూడండి."
            )
        ),
        FaqItem(
            id = "faq_3",
            category = FaqCategory.FEE_REIMBURSEMENT,
            question = BiText(
                "Why do fee reimbursement payments sometimes get delayed?",
                "ఫీజు రీయింబర్స్‌మెంట్ డబ్బులు ఎందుకు ఆలస్యం అవుతాయి?"
            ),
            answer = BiText(
                "Common reasons include Aadhaar–bank NPCI seeding not being active, pending eKYC/biometric verification, college verification delays, name mismatches, or budget release cycles. Check your status on your state portal first.",
                "ఆధార్–బ్యాంక్ NPCI లింక్ కాకపోవడం, eKYC పెండింగ్‌లో ఉండటం, కళాశాల ధృవీకరణ ఆలస్యం, పేరు స్పెల్లింగ్ తేడాలు లేదా ప్రభుత్వ నిధుల విడుదల సమయం ప్రధాన కారణాలు. ముందుగా మీ రాష్ట్ర పోర్టల్‌లో స్టేటస్ చూడండి."
            )
        ),
        FaqItem(
            id = "faq_4",
            category = FaqCategory.DOCUMENTS,
            question = BiText(
                "My name spelling differs slightly between Aadhaar and 10th memo. What should I do?",
                "ఆధార్ మరియు 10వ మెమోలో నా పేరు స్పెల్లింగ్ కొంచెం తేడాగా ఉంది. ఏం చేయాలి?"
            ),
            answer = BiText(
                "Update Aadhaar at an authorized Aadhaar Seva Kendra to match your 10th class marksheet before starting OTR or scholarship registration. Mismatches are one of the top causes of eKYC failure.",
                "OTR లేదా స్కాలర్‌షిప్ రిజిస్ట్రేషన్ ప్రారంభించే ముందే 10వ మెమోలో ఉన్నట్లుగా అధికారిక ఆధార్ సేవా కేంద్రంలో పేరును సవరించండి. స్పెల్లింగ్ తేడాల వల్ల eKYC తరచుగా విఫలమవుతుంది."
            )
        ),
        FaqItem(
            id = "faq_5",
            category = FaqCategory.DOCUMENTS,
            question = BiText(
                "How do I confirm my bank account is NPCI DBT-seeded?",
                "నా బ్యాంక్ ఖాతాకు ఆధార్ NPCI DBT లింక్ అయిందో లేదో ఎలా తెలుసుకోవాలి?"
            ),
            answer = BiText(
                "Visit your bank branch and ask specifically to verify 'Aadhaar NPCI mapper / DBT seeding status' (not just regular KYC). You can also check bank seeding status via UIDAI's official portal.",
                "మీ బ్యాంక్ బ్రాంచ్‌కు వెళ్లి 'ఆధార్ NPCI మ్యాపర్ / DBT సీడింగ్ స్టేటస్' గురించి అడగండి (సాధారణ KYC కాదు). UIDAI అధికారిక పోర్టల్‌లో కూడా చెక్ చేసుకోవచ్చు."
            )
        ),
        FaqItem(
            id = "faq_6",
            category = FaqCategory.ADMISSIONS,
            question = BiText(
                "What are 'Web Options' during college counselling?",
                "కళాశాల కౌన్సెలింగ్‌లో 'వెబ్ ఆప్షన్లు' అంటే ఏమిటి?"
            ),
            answer = BiText(
                "Web Options allow you to enter your preferred colleges and courses in priority order online. Always put your most-wanted realistic college at #1 and include plenty of backup choices.",
                "వెబ్ ఆప్షన్ల ద్వారా మీకు ఇష్టమైన కళాశాలలు మరియు కోర్సులను ప్రాధాన్యత క్రమంలో ఆన్‌లైన్‌లో ఎంచుకోవచ్చు. మీకు బాగా ఇష్టమైన కళాశాలను 1వ స్థానంలో పెట్టి, అదనపు బ్యాకప్ ఎంపికలను కూడా ఇవ్వండి."
            )
        ),
        FaqItem(
            id = "faq_7",
            category = FaqCategory.ASSISTANT,
            question = BiText(
                "How does the vidyaSahayak Live Voice Assistant work?",
                "విద్యాసహాయక్ లైవ్ వాయిస్ అసిస్టెంట్ ఎలా పనిచేస్తుంది?"
            ),
            answer = BiText(
                "It connects directly to Google's Gemini Live API (models/gemini-4-live) via real-time bidirectional audio streaming (WebSocket), supporting automatic Telugu & English detection and live transcripts. Add your GEMINI_API_KEY in the AI Studio Secrets panel and rebuild to activate live voice.",
                "ఇది Google Gemini Live API (models/gemini-4-live)తో రియల్-టైమ్ ఆడియో స్ట్రీమింగ్ (WebSocket) ద్వారా కనెక్ట్ అవుతుంది, తెలుగు & ఇంగ్లీష్ ఆటో-డిటెక్షన్ మరియు లైవ్ ట్రాన్స్‌క్రిప్ట్‌లను అందిస్తుంది. AI Studio Secrets ప్యానెల్‌లో GEMINI_API_KEY చేర్చి రీబిల్డ్ చేయండి."
            )
        ),
        FaqItem(
            id = "faq_8",
            category = FaqCategory.SCHOLARSHIPS,
            question = BiText(
                "Are scholarship amounts and deadlines shown in this app final?",
                "ఈ యాప్‌లో చూపే వివరాలు, తేదీలు తుది సమాచారమా?"
            ),
            answer = BiText(
                "No. Educational schemes update amounts, income limits, and dates every academic year. vidyaSahayak intentionally avoids inventing numbers and directs you to official .gov.in portals to verify the latest notification.",
                "కాదు. ప్రతి విద్యా సంవత్సరం పథకాల మొత్తాలు, ఆదాయ పరిమితులు మరియు తేదీలు మారుతాయి. విద్యాసహాయక్ ఊహాజనిత అంకెలను ఇవ్వదు; తాజా వివరాల కోసం ఎల్లప్పుడూ అధికారిక .gov.in పోర్టల్‌లను చూడాలి."
            )
        )
    )

    fun searchAll(query: String): List<SearchResult> {
        val q = query.trim().lowercase()
        if (q.isEmpty()) return emptyList()

        val results = mutableListOf<SearchResult>()

        VidyaScholarshipsContent.scholarships.forEach { item ->
            val blob = listOf(
                item.title.en, item.title.te,
                item.provider.en, item.provider.te,
                item.summary.en, item.summary.te
            ).joinToString(" ").lowercase()
            if (q in blob) {
                results.add(
                    SearchResult(
                        id = "sch_${item.id}",
                        title = item.title,
                        snippet = item.summary,
                        categoryLabel = AppStrings.navScholarships,
                        destination = AppDestination.SCHOLARSHIPS,
                        isSample = item.status == VerificationStatus.SAMPLE_GUIDE
                    )
                )
            }
        }

        VidyaAdmissionsFeeContent.admissionPathways.forEach { item ->
            val blob = listOf(
                item.title.en, item.title.te,
                item.exams.en, item.exams.te,
                item.overview.en, item.overview.te
            ).joinToString(" ").lowercase()
            if (q in blob) {
                results.add(
                    SearchResult(
                        id = "adm_${item.id}",
                        title = item.title,
                        snippet = item.overview,
                        categoryLabel = AppStrings.navAdmissions,
                        destination = AppDestination.ADMISSIONS,
                        isSample = item.status == VerificationStatus.SAMPLE_GUIDE
                    )
                )
            }
        }

        VidyaAdmissionsFeeContent.feeSections.forEach { sec ->
            val blob = listOf(
                sec.title.en, sec.title.te,
                sec.subtitle.en, sec.subtitle.te,
                sec.points.joinToString(" ") { "${it.en} ${it.te}" }
            ).joinToString(" ").lowercase()
            if (q in blob || "fee" in q || "reimbursement" in q || "ఫీజు" in q) {
                if (q in blob || sec.id == "fee_types") {
                    results.add(
                        SearchResult(
                            id = "fee_${sec.id}",
                            title = sec.title,
                            snippet = sec.subtitle,
                            categoryLabel = AppStrings.navFeeReimbFull,
                            destination = AppDestination.FEE_REIMBURSEMENT
                        )
                    )
                }
            }
        }

        documents.forEach { doc ->
            val blob = listOf(
                doc.title.en, doc.title.te,
                doc.whyNeeded.en, doc.whyNeeded.te,
                doc.whereToGet.en, doc.whereToGet.te
            ).joinToString(" ").lowercase()
            if (q in blob) {
                results.add(
                    SearchResult(
                        id = "doc_${doc.id}",
                        title = doc.title,
                        snippet = doc.whyNeeded,
                        categoryLabel = AppStrings.navDocuments,
                        destination = AppDestination.DOCUMENTS
                    )
                )
            }
        }

        faqs.forEach { faq ->
            val blob = listOf(
                faq.question.en, faq.question.te,
                faq.answer.en, faq.answer.te
            ).joinToString(" ").lowercase()
            if (q in blob) {
                results.add(
                    SearchResult(
                        id = "faq_${faq.id}",
                        title = faq.question,
                        snippet = faq.answer,
                        categoryLabel = AppStrings.navFaqs,
                        destination = AppDestination.FAQS,
                        isSample = faq.status == VerificationStatus.SAMPLE_GUIDE
                    )
                )
            }
        }

        return results.distinctBy { it.id }
    }
}
