package com.go.disney.disneycruise.onboard.pin.ui.viewmodel;

import com.go.disney.disneycruise.onboard.pin.data.PinRepository;
import com.go.disney.disneycruise.onboard.pin.data.analytics.PinHalfStackAnalytics;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class PinHalfStackViewModel_Factory implements Factory<PinHalfStackViewModel> {
    private final Provider<PinHalfStackAnalytics> pinHalfStackAnalyticsProvider;
    private final Provider<PinRepository> pinRepositoryProvider;

    private PinHalfStackViewModel_Factory(Provider<PinRepository> provider, Provider<PinHalfStackAnalytics> provider2) {
        this.pinRepositoryProvider = provider;
        this.pinHalfStackAnalyticsProvider = provider2;
    }

    @Override // javax.inject.Provider
    public PinHalfStackViewModel get() {
        return newInstance(this.pinRepositoryProvider.get(), this.pinHalfStackAnalyticsProvider.get());
    }

    public static PinHalfStackViewModel_Factory create(Provider<PinRepository> provider, Provider<PinHalfStackAnalytics> provider2) {
        return new PinHalfStackViewModel_Factory(provider, provider2);
    }

    public static PinHalfStackViewModel newInstance(PinRepository pinRepository, PinHalfStackAnalytics pinHalfStackAnalytics) {
        return new PinHalfStackViewModel(pinRepository, pinHalfStackAnalytics);
    }
}
