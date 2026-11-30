package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.OnBoardPNAnalyticsManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardCommonsModule_ProvideOnBoardPNAnalyticsManagerFactory implements Factory<OnBoardPNAnalyticsManager> {
    private final Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider;
    private final DclOnBoardCommonsModule module;

    private DclOnBoardCommonsModule_ProvideOnBoardPNAnalyticsManagerFactory(DclOnBoardCommonsModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        this.module = module;
        this.dclOnBoardAnalyticsHelperProvider = dclOnBoardAnalyticsHelperProvider;
    }

    @Override // javax.inject.Provider
    public OnBoardPNAnalyticsManager get() {
        return provideOnBoardPNAnalyticsManager(this.module, this.dclOnBoardAnalyticsHelperProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideOnBoardPNAnalyticsManagerFactory create(DclOnBoardCommonsModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        return new DclOnBoardCommonsModule_ProvideOnBoardPNAnalyticsManagerFactory(module, dclOnBoardAnalyticsHelperProvider);
    }

    public static OnBoardPNAnalyticsManager provideOnBoardPNAnalyticsManager(DclOnBoardCommonsModule instance, DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return (OnBoardPNAnalyticsManager) Preconditions.checkNotNullFromProvides(instance.provideOnBoardPNAnalyticsManager(dclOnBoardAnalyticsHelper));
    }
}
