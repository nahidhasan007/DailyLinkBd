package com.dailylinkbd.com.data

import com.dailylinkbd.com.domain.LinkItem

object LocalLinksData {

    val links = listOf(

        // Govt
        LinkItem("1", "Bangladesh Govt Portal", "govt", "main", "https://bangladesh.gov.bd"),
        LinkItem("2", "NID Services", "govt", "nid", "https://services.nidw.gov.bd"),
        LinkItem("3", "ePassport", "govt", "passport", "https://www.epassport.gov.bd"),

        // Jobs
        LinkItem("4", "BPSC Jobs", "jobs", "govt", "https://bpsc.gov.bd"),
        LinkItem("5", "BDJobs", "jobs", "private", "https://bdjobs.com"),
        LinkItem("6", "Chakri", "jobs", "private", "https://chakri.com"),

        // News
        LinkItem("7", "Prothom Alo", "news", "bd", "https://prothomalo.com"),
        LinkItem("8", "BBC News", "news", "world", "https://bbc.com/news"),

        // Education
        LinkItem("9", "NU", "education", "university", "https://nu.ac.bd"),

        // Banking
        LinkItem("10", "bKash", "banking", "mfs", "https://bkash.com"),

        // Emergency
        LinkItem("11", "Police", "emergency", "service", "https://police.gov.bd")
    )
}