package com.disney.cruise.disneycruise.deeplink;

import com.go.disney.disneycruise.deeplink.DeepLinkDispatcher;
import dagger.Lazy;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
