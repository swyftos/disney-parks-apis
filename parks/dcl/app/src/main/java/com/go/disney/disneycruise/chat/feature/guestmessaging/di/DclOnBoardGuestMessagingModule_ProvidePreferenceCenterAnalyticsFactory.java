package com.go.disney.disneycruise.chat.feature.guestmessaging.di;

import com.go.disney.disneycruise.chat.feature.guestmessaging.analytics.PreferenceCenterAnalytics;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardGuestMessagingModule_ProvidePreferenceCenterAnalyticsFactory implements Factory<PreferenceCenterAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider;
    private final DclOnBoardGuestMessagingModule module;

    private DclOnBoardGuestMessagingModule_ProvidePreferenceCenterAnalyticsFactory(DclOnBoardGuestMessagingModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        this.module = module;
        this.dclOnBoardAnalyticsHelperProvider = dclOnBoardAnalyticsHelperProvider;
    }

    @Override // javax.inject.Provider
    public PreferenceCenterAnalytics get() {
        return providePreferenceCenterAnalytics(this.module, this.dclOnBoardAnalyticsHelperProvider.get());
    }

    public static DclOnBoardGuestMessagingModule_ProvidePreferenceCenterAnalyticsFactory create(DclOnBoardGuestMessagingModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        return new DclOnBoardGuestMessagingModule_ProvidePreferenceCenterAnalyticsFactory(module, dclOnBoardAnalyticsHelperProvider);
    }

    public static PreferenceCenterAnalytics providePreferenceCenterAnalytics(DclOnBoardGuestMessagingModule instance, DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return (PreferenceCenterAnalytics) Preconditions.checkNotNullFromProvides(instance.providePreferenceCenterAnalytics(dclOnBoardAnalyticsHelper));
    }
}
