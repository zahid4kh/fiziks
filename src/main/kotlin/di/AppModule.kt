package di

import vm.MainViewModel
import org.koin.dsl.module
import vm.CurrentViewModel
import vm.ResistanceViewModel

val appModule = module {
    single { MainViewModel() }
    single { CurrentViewModel() }
    single { ResistanceViewModel() }
}