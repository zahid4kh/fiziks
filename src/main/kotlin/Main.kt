@file:JvmName("Fiziks")
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import di.appModule
import theme.AppTheme
import java.awt.Dimension
import org.koin.core.context.startKoin
import org.koin.java.KoinJavaComponent.getKoin
import fiziks.resources.*
import org.jetbrains.compose.resources.painterResource
import ui.App
import vm.MainViewModel


fun main() {
    startKoin {
        modules(appModule)
    }

    application {
        val viewModel = getKoin().get<MainViewModel>()
        val windowState = rememberWindowState(size = DpSize(800.dp, 600.dp))

        Window(
            onCloseRequest = ::exitApplication,
            state = windowState,
            alwaysOnTop = true,
            title = "Fiziks",
            icon = painterResource(Res.drawable.physics)
        ) {
            window.minimumSize = Dimension(800, 600)

            AppTheme {
                App(
                    viewModel = viewModel
                )
            }
        }
    }
}