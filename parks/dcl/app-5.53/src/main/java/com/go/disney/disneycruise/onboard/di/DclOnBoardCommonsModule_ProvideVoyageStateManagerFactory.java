package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateCalculator;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateManager;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardCommonsModule_ProvideVoyageStateManagerFactory implements Factory<VoyageStateManager> {
    private final Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider;
    private final DclOnBoardCommonsModule module;
    private final Provider<OnBoardMetricsAnalyticsHelper> onBoardMetricsAnalyticsHelperProvider;
    private final Provider<VoyageStateCalculator> voyageStateCalculatorProvider;
    private final Provider<VoyageStateRepository> voyageStateRepositoryProvider;

    private DclOnBoardCommonsModule_ProvideVoyageStateManagerFactory(DclOnBoardCommonsModule module, Provider<OnBoardMetricsAnalyticsHelper> onBoardMetricsAnalyticsHelperProvider, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider, Provider<VoyageStateRepository> voyageStateRepositoryProvider, Provider<VoyageStateCalculator> voyageStateCalculatorProvider) {
        this.module = module;
        this.onBoardMetricsAnalyticsHelperProvider = onBoardMetricsAnalyticsHelperProvider;
        this.dclOnBoardAnalyticsHelperProvider = dclOnBoardAnalyticsHelperProvider;
        this.voyageStateRepositoryProvider = voyageStateRepositoryProvider;
        this.voyageStateCalculatorProvider = voyageStateCalculatorProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VoyageStateManager m1409get() {
        return provideVoyageStateManager(this.module, (OnBoardMetricsAnalyticsHelper) this.onBoardMetricsAnalyticsHelperProvider.get(), (DclOnBoardAnalyticsHelper) this.dclOnBoardAnalyticsHelperProvider.get(), (VoyageStateRepository) this.voyageStateRepositoryProvider.get(), (VoyageStateCalculator) this.voyageStateCalculatorProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideVoyageStateManagerFactory create(DclOnBoardCommonsModule module, Provider<OnBoardMetricsAnalyticsHelper> onBoardMetricsAnalyticsHelperProvider, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider, Provider<VoyageStateRepository> voyageStateRepositoryProvider, Provider<VoyageStateCalculator> voyageStateCalculatorProvider) {
        return new DclOnBoardCommonsModule_ProvideVoyageStateManagerFactory(module, onBoardMetricsAnalyticsHelperProvider, dclOnBoardAnalyticsHelperProvider, voyageStateRepositoryProvider, voyageStateCalculatorProvider);
    }

    public static VoyageStateManager provideVoyageStateManager(DclOnBoardCommonsModule instance, OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper, DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper, VoyageStateRepository voyageStateRepository, VoyageStateCalculator voyageStateCalculator) {
        return (VoyageStateManager) Preconditions.checkNotNullFromProvides(instance.provideVoyageStateManager(onBoardMetricsAnalyticsHelper, dclOnBoardAnalyticsHelper, voyageStateRepository, voyageStateCalculator));
    }
}
