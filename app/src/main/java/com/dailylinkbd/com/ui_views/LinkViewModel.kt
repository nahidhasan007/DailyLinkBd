package com.dailylinkbd.com.ui_views

import androidx.lifecycle.ViewModel
import com.dailylinkbd.com.domain.LinkItem
import com.dailylinkbd.com.domain.LinkRepositoryImpl
import com.dailylinkbd.com.domain.usecase.GetLinksUseCase

class LinkViewModel : ViewModel() {

    private val repo = LinkRepositoryImpl()
    private val useCase = GetLinksUseCase(repo)

    fun getLinks(category: String): List<LinkItem> {
        return useCase(category)
    }
}