import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.LibraryExtension
import com.emanueleborges.androidhub.buildlogic.configureAndroidCompose
import org.gradle.api.Plugin
import org.gradle.api.Project

/** Aplicar depois de androidhub.android.application ou androidhub.android.library. */
class AndroidComposeConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply("org.jetbrains.kotlin.plugin.compose")

        val extension = extensions.findByType(ApplicationExtension::class.java)
            ?: extensions.getByType(LibraryExtension::class.java)
        configureAndroidCompose(extension)
    }
}
