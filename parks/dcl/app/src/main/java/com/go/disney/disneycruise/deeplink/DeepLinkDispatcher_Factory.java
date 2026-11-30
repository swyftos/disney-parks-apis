package com.go.disney.disneycruise.deeplink;

import com.go.disney.disneycruise.analytics.NewRelicAnalyticsHelper;
import com.go.disney.disneycruise.deeplink.manager.DeepLinkManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DeepLinkDispatcher_Factory implements Factory<DeepLinkDispatcher> {
    private final Provider<DeepLinkManager> deepLinkManagerProvider;
    private final Provider<NewRelicAnalyticsHelper> newRelicAnalyticsHelperProvider;

    private DeepLinkDispatcher_Factory(Provider<DeepLinkManager> provider, Provider<NewRelicAnalyticsHelper> provider2) {
        this.deepLinkManagerProvider = provider;
        this.newRelicAnalyticsHelperProvider = provider2;
    }

    @Override // javax.inject.Provider
    public DeepLinkDispatcher get() {
        return newInstance(this.deepLinkManagerProvider.get(), this.newRelicAnalyticsHelperProvider.get());
    }

    public static DeepLinkDispatcher_Factory create(Provider<DeepLinkManager> provider, Provider<NewRelicAnalyticsHelper> provider2) {
        return new DeepLinkDispatcher_Factory(provider, provider2);
    }

    public static DeepLinkDispatcher newInstance(DeepLinkManager deepLinkManager, NewRelicAnalyticsHelper newRelicAnalyticsHelper) {
        return new DeepLinkDispatcher(deepLinkManager, newRelicAnalyticsHelper);
    }
}
