package dagger.android.support;

import androidx.fragment.app.Fragment;
import dagger.Module;
import dagger.android.AndroidInjectionModule;
import dagger.android.AndroidInjector;
import dagger.multibindings.Multibinds;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Module(includes = {AndroidInjectionModule.class})
public abstract class AndroidSupportInjectionModule {
    @Multibinds
    abstract Map<Class<? extends Fragment>, AndroidInjector.Factory<? extends Fragment>> supportFragmentInjectorFactories();

    @Multibinds
    abstract Map<String, AndroidInjector.Factory<? extends Fragment>> supportFragmentInjectorFactoriesWithStringKeys();

    private AndroidSupportInjectionModule() {
    }
}
