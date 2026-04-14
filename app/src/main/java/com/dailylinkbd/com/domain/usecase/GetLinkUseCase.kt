package com.dailylinkbd.com.domain.usecase

import com.dailylinkbd.com.data.LinkRepository
import com.dailylinkbd.com.domain.LinkItem

class GetLinksUseCase(
    private val repo: LinkRepository
) {
    operator fun invoke(category: String): List<LinkItem> {
        return repo.getLinks(category)
    }
}