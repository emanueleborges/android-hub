import com.emanueleborges.androidhub.buildlogic.lib
import com.emanueleborges.androidhub.buildlogic.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

/**
 * Tudo que um módulo de feature precisa: Android library + Compose + Hilt,
 * acesso ao domínio e ao design system, ViewModel e dependências de teste.
 */
class AndroidFeatureConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply("androidhub.android.library")
        pluginManager.apply("androidhub.android.compose")
        pluginManager.apply("androidhub.android.hilt")

        dependencies {
            add("implementation", project(":core:domain"))
            add("implementation", project(":core:designsystem"))

            add("implementation", libs.lib("androidx-lifecycle-viewmodel-compose"))
            add("implementation", libs.lib("androidx-lifecycle-runtime-compose"))
            add("implementation", libs.lib("androidx-hilt-navigation-compose"))

            add("testImplementation", libs.lib("junit"))
            add("testImplementation", libs.lib("kotlinx-coroutines-test"))
            add("testImplementation", libs.lib("mockk"))
        }
    }
}
