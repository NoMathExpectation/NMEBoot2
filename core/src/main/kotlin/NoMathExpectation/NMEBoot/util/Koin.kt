package NoMathExpectation.NMEBoot.util

import org.koin.core.annotation.ComponentScan
import org.koin.core.annotation.KoinApplication
import org.koin.core.annotation.Module
import org.koin.plugin.module.dsl.startKoin

@Module
@ComponentScan("NoMathExpectation.NMEBoot")
class NMEBootModule

@KoinApplication(modules = [NMEBootModule::class])
object NMEBootApp

internal lateinit var koin: org.koin.core.KoinApplication
    private set

internal fun startKoinApplication() {
    if (::koin.isInitialized) return
    koin = startKoin<NMEBootApp>()
}
