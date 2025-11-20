package com.example.otbor.di

import com.example.otbor.feature_app.presentation.SignIn.SignInVM
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val moduleVM = module {
    viewModel<SignInVM> {
        SignInVM()
    }
}