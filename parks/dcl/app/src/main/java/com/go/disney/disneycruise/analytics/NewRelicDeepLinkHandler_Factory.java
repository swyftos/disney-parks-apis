package com.go.disney.disneycruise.analytics;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class NewRelicDeepLinkHandler_Factory implements Factory<NewRelicDeepLinkHandler> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;

    private NewRelicDeepLinkHandler_Factory(Provider<AppMetricsHelper> provider) {
        this.appMetricsHelperProvider = provider;
    }

    @Override // javax.inject.Provider
    public NewRelicDeepLinkHandler get() {
        return newInstance(this.appMetricsHelperProvider.get());
    }

    public static NewRelicDeepLinkHandler_Factory create(Provider<AppMetricsHelper> provider) {
        return new NewRelicDeepLinkHandler_Factory(provider);
    }

    public static NewRelicDeepLinkHandler newInstance(AppMetricsHelper appMetricsHelper) {
        return new NewRelicDeepLinkHandler(appMetricsHelper);
    }
}
