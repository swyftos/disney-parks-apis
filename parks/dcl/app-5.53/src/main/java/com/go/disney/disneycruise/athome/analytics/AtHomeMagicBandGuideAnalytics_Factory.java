package com.go.disney.disneycruise.athome.analytics;

import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeMagicBandGuideAnalytics_Factory implements Factory<AtHomeMagicBandGuideAnalytics> {
    private final Provider<AtHomeAnalytics> analyticsHelperProvider;

    private AtHomeMagicBandGuideAnalytics_Factory(Provider<AtHomeAnalytics> analyticsHelperProvider) {
        this.analyticsHelperProvider = analyticsHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AtHomeMagicBandGuideAnalytics m224get() {
        return newInstance((AtHomeAnalytics) this.analyticsHelperProvider.get());
    }

    public static AtHomeMagicBandGuideAnalytics_Factory create(Provider<AtHomeAnalytics> analyticsHelperProvider) {
        return new AtHomeMagicBandGuideAnalytics_Factory(analyticsHelperProvider);
    }

    public static AtHomeMagicBandGuideAnalytics newInstance(AtHomeAnalytics analyticsHelper) {
        return new AtHomeMagicBandGuideAnalytics(analyticsHelper);
    }
}
