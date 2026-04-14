package com.dailylinkbd.com.data

import com.dailylinkbd.com.domain.LinkItem

interface LinkRepository {
    fun getLinks(category: String): List<LinkItem>
}