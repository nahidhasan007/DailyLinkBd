package com.dailylinkbd.com.domain

data class LinkCategory(
    val type: String
)

data class LinkItem(
    val id: String,
    val title: String,
    val category: String,
    val subCategory: String,
    val url: String
)