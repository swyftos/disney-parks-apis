package com.go.disney.disneycruise.chat.feature.guestmessaging.di;

import com.go.disney.disneycruise.chat.feature.guestmessaging.analytics.PreferenceCenterAnalytics;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardGuestMessagingModule_ProvidePreferenceCenterAnalyticsFactory implements Factory<PreferenceCenterAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider;
    private final DclOnBoardGuestMessagingModule module;

    private DclOnBoardGuestMessagingModule_ProvidePreferenceCenterAnalyticsFactory(DclOnBoardGuestMessagingModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        this.module = module;
        this.dclOnBoardAnalyticsHelperProvider = dclOnBoardAnalyticsHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PreferenceCenterAnalytics m725get() {
        return providePreferenceCenterAnalytics(this.module, (DclOnBoardAnalyticsHelper) this.dclOnBoardAnalyticsHelperProvider.get());
    }

    public static DclOnBoardGuestMessagingModule_ProvidePreferenceCenterAnalyticsFactory create(DclOnBoardGuestMessagingModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        return new DclOnBoardGuestMessagingModule_ProvidePreferenceCenterAnalyticsFactory(module, dclOnBoardAnalyticsHelperProvider);
    }

    public static PreferenceCenterAnalytics providePreferenceCenterAnalytics(DclOnBoardGuestMessagingModule instance, DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return (PreferenceCenterAnalytics) Preconditions.checkNotNullFromProvides(instance.providePreferenceCenterAnalytics(dclOnBoardAnalyticsHelper));
    }
}
