package com.go.disney.disneycruise.onboard.pin.ui.viewmodel;

import com.go.disney.disneycruise.onboard.pin.data.PinRepository;
import com.go.disney.disneycruise.onboard.pin.data.analytics.PinHalfStackAnalytics;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class PinHalfStackViewModel_Factory implements Factory<PinHalfStackViewModel> {
    private final Provider<PinHalfStackAnalytics> pinHalfStackAnalyticsProvider;
    private final Provider<PinRepository> pinRepositoryProvider;

    private PinHalfStackViewModel_Factory(Provider<PinRepository> provider, Provider<PinHalfStackAnalytics> provider2) {
        this.pinRepositoryProvider = provider;
        this.pinHalfStackAnalyticsProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PinHalfStackViewModel m1620get() {
        return newInstance((PinRepository) this.pinRepositoryProvider.get(), (PinHalfStackAnalytics) this.pinHalfStackAnalyticsProvider.get());
    }

    public static PinHalfStackViewModel_Factory create(Provider<PinRepository> provider, Provider<PinHalfStackAnalytics> provider2) {
        return new PinHalfStackViewModel_Factory(provider, provider2);
    }

    public static PinHalfStackViewModel newInstance(PinRepository pinRepository, PinHalfStackAnalytics pinHalfStackAnalytics) {
        return new PinHalfStackViewModel(pinRepository, pinHalfStackAnalytics);
    }
}
