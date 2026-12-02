package com.disney.cruise.disneycruise.deeplink;

import com.go.disney.disneycruise.deeplink.DeepLinkDispatcher;
import dagger.Lazy;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class DeepLinkActivityLifecycleCallbacks_Factory implements Factory<DeepLinkActivityLifecycleCallbacks> {
    private final Provider<DeepLinkDispatcher> deepLinkDispatcherProvider;

    private DeepLinkActivityLifecycleCallbacks_Factory(Provider<DeepLinkDispatcher> deepLinkDispatcherProvider) {
        this.deepLinkDispatcherProvider = deepLinkDispatcherProvider;
    }

    @Override // javax.inject.Provider
    public DeepLinkActivityLifecycleCallbacks get() {
        return newInstance(DoubleCheck.lazy((Provider) this.deepLinkDispatcherProvider));
    }

    public static DeepLinkActivityLifecycleCallbacks_Factory create(Provider<DeepLinkDispatcher> deepLinkDispatcherProvider) {
        return new DeepLinkActivityLifecycleCallbacks_Factory(deepLinkDispatcherProvider);
    }

    public static DeepLinkActivityLifecycleCallbacks newInstance(Lazy<DeepLinkDispatcher> deepLinkDispatcher) {
        return new DeepLinkActivityLifecycleCallbacks(deepLinkDispatcher);
    }
}
