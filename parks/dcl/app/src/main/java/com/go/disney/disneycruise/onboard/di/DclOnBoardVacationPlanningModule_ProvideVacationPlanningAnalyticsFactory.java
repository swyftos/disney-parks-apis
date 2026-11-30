package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.VacationPlanningAnalytics;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardVacationPlanningModule_ProvideVacationPlanningAnalyticsFactory implements Factory<VacationPlanningAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider;
    private final DclOnBoardVacationPlanningModule module;

    private DclOnBoardVacationPlanningModule_ProvideVacationPlanningAnalyticsFactory(DclOnBoardVacationPlanningModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        this.module = module;
        this.dclOnBoardAnalyticsHelperProvider = dclOnBoardAnalyticsHelperProvider;
    }

    @Override // javax.inject.Provider
    public VacationPlanningAnalytics get() {
        return provideVacationPlanningAnalytics(this.module, this.dclOnBoardAnalyticsHelperProvider.get());
    }

    public static DclOnBoardVacationPlanningModule_ProvideVacationPlanningAnalyticsFactory create(DclOnBoardVacationPlanningModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        return new DclOnBoardVacationPlanningModule_ProvideVacationPlanningAnalyticsFactory(module, dclOnBoardAnalyticsHelperProvider);
    }

    public static VacationPlanningAnalytics provideVacationPlanningAnalytics(DclOnBoardVacationPlanningModule instance, DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return (VacationPlanningAnalytics) Preconditions.checkNotNullFromProvides(instance.provideVacationPlanningAnalytics(dclOnBoardAnalyticsHelper));
    }
}
