package dagger.android;

import android.app.Activity;
import android.app.Fragment;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ContentProvider;
import dagger.Module;
import dagger.multibindings.Multibinds;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Module
public abstract class AndroidInjectionModule {
    @Multibinds
    abstract Map<Class<? extends Activity>, AndroidInjector.Factory<? extends Activity>> activityInjectorFactories();

    @Multibinds
    abstract Map<String, AndroidInjector.Factory<? extends Activity>> activityInjectorFactoriesWithStringKeys();

    @Multibinds
    abstract Map<Class<? extends BroadcastReceiver>, AndroidInjector.Factory<? extends BroadcastReceiver>> broadcastReceiverInjectorFactories();

    @Multibinds
    abstract Map<String, AndroidInjector.Factory<? extends BroadcastReceiver>> broadcastReceiverInjectorFactoriesWithStringKeys();

    @Multibinds
    abstract Map<Class<? extends ContentProvider>, AndroidInjector.Factory<? extends ContentProvider>> contentProviderInjectorFactories();

    @Multibinds
    abstract Map<String, AndroidInjector.Factory<? extends ContentProvider>> contentProviderInjectorFactoriesWithStringKeys();

    @Multibinds
    abstract Map<Class<? extends Fragment>, AndroidInjector.Factory<? extends Fragment>> fragmentInjectorFactories();

    @Multibinds
    abstract Map<String, AndroidInjector.Factory<? extends Fragment>> fragmentInjectorFactoriesWithStringKeys();

    @Multibinds
    abstract Map<Class<? extends Service>, AndroidInjector.Factory<? extends Service>> serviceInjectorFactories();

    @Multibinds
    abstract Map<String, AndroidInjector.Factory<? extends Service>> serviceInjectorFactoriesWithStringKeys();

    private AndroidInjectionModule() {
    }
}
