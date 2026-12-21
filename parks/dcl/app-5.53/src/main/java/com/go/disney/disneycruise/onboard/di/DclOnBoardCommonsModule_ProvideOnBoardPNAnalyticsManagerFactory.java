package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.OnBoardPNAnalyticsManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardCommonsModule_ProvideOnBoardPNAnalyticsManagerFactory implements Factory<OnBoardPNAnalyticsManager> {
    private final Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider;
    private final DclOnBoardCommonsModule module;

    private DclOnBoardCommonsModule_ProvideOnBoardPNAnalyticsManagerFactory(DclOnBoardCommonsModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        this.module = module;
        this.dclOnBoardAnalyticsHelperProvider = dclOnBoardAnalyticsHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OnBoardPNAnalyticsManager m1399get() {
        return provideOnBoardPNAnalyticsManager(this.module, (DclOnBoardAnalyticsHelper) this.dclOnBoardAnalyticsHelperProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideOnBoardPNAnalyticsManagerFactory create(DclOnBoardCommonsModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        return new DclOnBoardCommonsModule_ProvideOnBoardPNAnalyticsManagerFactory(module, dclOnBoardAnalyticsHelperProvider);
    }

    public static OnBoardPNAnalyticsManager provideOnBoardPNAnalyticsManager(DclOnBoardCommonsModule instance, DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return (OnBoardPNAnalyticsManager) Preconditions.checkNotNullFromProvides(instance.provideOnBoardPNAnalyticsManager(dclOnBoardAnalyticsHelper));
    }
}
