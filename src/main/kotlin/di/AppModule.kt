package di

import vm.MainViewModel
import org.koin.dsl.module

val appModule = module {
    single { MainViewModel() }
}