package com.go.disney.disneycruise.deeplink;

import com.go.disney.disneycruise.analytics.NewRelicAnalyticsHelper;
import com.go.disney.disneycruise.deeplink.manager.DeepLinkManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DeepLinkDispatcher_Factory implements Factory<DeepLinkDispatcher> {
    private final Provider<DeepLinkManager> deepLinkManagerProvider;
    private final Provider<NewRelicAnalyticsHelper> newRelicAnalyticsHelperProvider;

    private DeepLinkDispatcher_Factory(Provider<DeepLinkManager> provider, Provider<NewRelicAnalyticsHelper> provider2) {
        this.deepLinkManagerProvider = provider;
        this.newRelicAnalyticsHelperProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DeepLinkDispatcher m1047get() {
        return newInstance((DeepLinkManager) this.deepLinkManagerProvider.get(), (NewRelicAnalyticsHelper) this.newRelicAnalyticsHelperProvider.get());
    }

    public static DeepLinkDispatcher_Factory create(Provider<DeepLinkManager> provider, Provider<NewRelicAnalyticsHelper> provider2) {
        return new DeepLinkDispatcher_Factory(provider, provider2);
    }

    public static DeepLinkDispatcher newInstance(DeepLinkManager deepLinkManager, NewRelicAnalyticsHelper newRelicAnalyticsHelper) {
        return new DeepLinkDispatcher(deepLinkManager, newRelicAnalyticsHelper);
    }
}
