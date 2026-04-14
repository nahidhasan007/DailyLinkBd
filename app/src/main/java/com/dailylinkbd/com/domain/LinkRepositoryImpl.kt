package com.dailylinkbd.com.domain

import com.dailylinkbd.com.data.LinkRepository
import com.dailylinkbd.com.data.LocalLinksData

class LinkRepositoryImpl : LinkRepository {

    override fun getLinks(category: String): List<LinkItem> {
        return LocalLinksData.links.filter {
            it.category == category
        }
    }
}