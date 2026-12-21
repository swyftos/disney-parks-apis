package expo.modules.core.interfaces;

import android.content.Context;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public interface Package {
    default List<? extends InternalModule> createInternalModules(Context context) {
        return Collections.emptyList();
    }

    default List<? extends SingletonModule> createSingletonModules(Context context) {
        return Collections.emptyList();
    }

    default List<? extends ApplicationLifecycleListener> createApplicationLifecycleListeners(Context context) {
        return Collections.emptyList();
    }

    default List<? extends ReactNativeHostHandler> createReactNativeHostHandlers(Context context) {
        return Collections.emptyList();
    }

    default List<? extends ReactActivityLifecycleListener> createReactActivityLifecycleListeners(Context context) {
        return Collections.emptyList();
    }

    default List<? extends ReactActivityHandler> createReactActivityHandlers(Context context) {
        return Collections.emptyList();
    }
}
