package com.disney.cruise.disneycruise.analytics;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class Template415Analytics_Factory implements Factory<Template415Analytics> {
    private final Provider<DclOnBoardAnalyticsHelper> analyticsHelperProvider;

    private Template415Analytics_Factory(Provider<DclOnBoardAnalyticsHelper> analyticsHelperProvider) {
        this.analyticsHelperProvider = analyticsHelperProvider;
    }

    @Override // javax.inject.Provider
    public Template415Analytics get() {
        return newInstance(this.analyticsHelperProvider.get());
    }

    public static Template415Analytics_Factory create(Provider<DclOnBoardAnalyticsHelper> analyticsHelperProvider) {
        return new Template415Analytics_Factory(analyticsHelperProvider);
    }

    public static Template415Analytics newInstance(DclOnBoardAnalyticsHelper analyticsHelper) {
        return new Template415Analytics(analyticsHelper);
    }
}
