package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.VacationPlanningAnalytics;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardVacationPlanningModule_ProvideVacationPlanningAnalyticsFactory implements Factory<VacationPlanningAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider;
    private final DclOnBoardVacationPlanningModule module;

    private DclOnBoardVacationPlanningModule_ProvideVacationPlanningAnalyticsFactory(DclOnBoardVacationPlanningModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        this.module = module;
        this.dclOnBoardAnalyticsHelperProvider = dclOnBoardAnalyticsHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VacationPlanningAnalytics m1415get() {
        return provideVacationPlanningAnalytics(this.module, (DclOnBoardAnalyticsHelper) this.dclOnBoardAnalyticsHelperProvider.get());
    }

    public static DclOnBoardVacationPlanningModule_ProvideVacationPlanningAnalyticsFactory create(DclOnBoardVacationPlanningModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        return new DclOnBoardVacationPlanningModule_ProvideVacationPlanningAnalyticsFactory(module, dclOnBoardAnalyticsHelperProvider);
    }

    public static VacationPlanningAnalytics provideVacationPlanningAnalytics(DclOnBoardVacationPlanningModule instance, DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return (VacationPlanningAnalytics) Preconditions.checkNotNullFromProvides(instance.provideVacationPlanningAnalytics(dclOnBoardAnalyticsHelper));
    }
}
