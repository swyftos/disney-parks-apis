package com.go.disney.disneycruise.analytics;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class NewRelicDeepLinkHandler_Factory implements Factory<NewRelicDeepLinkHandler> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;

    private NewRelicDeepLinkHandler_Factory(Provider<AppMetricsHelper> provider) {
        this.appMetricsHelperProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NewRelicDeepLinkHandler m11get() {
        return newInstance((AppMetricsHelper) this.appMetricsHelperProvider.get());
    }

    public static NewRelicDeepLinkHandler_Factory create(Provider<AppMetricsHelper> provider) {
        return new NewRelicDeepLinkHandler_Factory(provider);
    }

    public static NewRelicDeepLinkHandler newInstance(AppMetricsHelper appMetricsHelper) {
        return new NewRelicDeepLinkHandler(appMetricsHelper);
    }
}
