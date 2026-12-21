package com.go.disney.disneycruise.onboard.content.feature.privacylegal.di;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.feature.privacylegal.analytics.PrivacyLegalAnalytics;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardPrivacyLegalModule_ProvidePrivacyLegalAnalyticsFactory implements Factory<PrivacyLegalAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider;
    private final DclOnBoardPrivacyLegalModule module;

    private DclOnBoardPrivacyLegalModule_ProvidePrivacyLegalAnalyticsFactory(DclOnBoardPrivacyLegalModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        this.module = module;
        this.dclOnBoardAnalyticsHelperProvider = dclOnBoardAnalyticsHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PrivacyLegalAnalytics m1308get() {
        return providePrivacyLegalAnalytics(this.module, (DclOnBoardAnalyticsHelper) this.dclOnBoardAnalyticsHelperProvider.get());
    }

    public static DclOnBoardPrivacyLegalModule_ProvidePrivacyLegalAnalyticsFactory create(DclOnBoardPrivacyLegalModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        return new DclOnBoardPrivacyLegalModule_ProvidePrivacyLegalAnalyticsFactory(module, dclOnBoardAnalyticsHelperProvider);
    }

    public static PrivacyLegalAnalytics providePrivacyLegalAnalytics(DclOnBoardPrivacyLegalModule instance, DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return (PrivacyLegalAnalytics) Preconditions.checkNotNullFromProvides(instance.providePrivacyLegalAnalytics(dclOnBoardAnalyticsHelper));
    }
}
