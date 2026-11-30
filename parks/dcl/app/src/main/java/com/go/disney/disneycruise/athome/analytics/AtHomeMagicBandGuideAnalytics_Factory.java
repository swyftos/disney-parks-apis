package com.go.disney.disneycruise.athome.analytics;

import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeMagicBandGuideAnalytics_Factory implements Factory<AtHomeMagicBandGuideAnalytics> {
    private final Provider<AtHomeAnalytics> analyticsHelperProvider;

    private AtHomeMagicBandGuideAnalytics_Factory(Provider<AtHomeAnalytics> analyticsHelperProvider) {
        this.analyticsHelperProvider = analyticsHelperProvider;
    }

    @Override // javax.inject.Provider
    public AtHomeMagicBandGuideAnalytics get() {
        return newInstance(this.analyticsHelperProvider.get());
    }

    public static AtHomeMagicBandGuideAnalytics_Factory create(Provider<AtHomeAnalytics> analyticsHelperProvider) {
        return new AtHomeMagicBandGuideAnalytics_Factory(analyticsHelperProvider);
    }

    public static AtHomeMagicBandGuideAnalytics newInstance(AtHomeAnalytics analyticsHelper) {
        return new AtHomeMagicBandGuideAnalytics(analyticsHelper);
    }
}
