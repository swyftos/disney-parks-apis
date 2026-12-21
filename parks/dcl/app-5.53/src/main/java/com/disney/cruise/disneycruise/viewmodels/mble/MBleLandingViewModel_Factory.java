package com.disney.cruise.disneycruise.viewmodels.mble;

import android.app.Application;
import com.disney.cruise.disneycruise.analytics.mble.MBleAnalytics;
import com.disney.cruise.disneycruise.repositories.mble.usecase.GetMBleTemplate42Usecase;
import com.disney.cruise.disneycruise.vmtm.MagicBLEEventLogger;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MBleLandingViewModel_Factory implements Factory<MBleLandingViewModel> {
    private final Provider<MBleAnalytics> analyticsProvider;
    private final Provider<Application> applicationProvider;
    private final Provider<GetMBleTemplate42Usecase> getMBleTemplate42UsecaseProvider;
    private final Provider<MagicBLEEventLogger> magicBLEEventLoggerProvider;

    private MBleLandingViewModel_Factory(Provider<Application> applicationProvider, Provider<GetMBleTemplate42Usecase> getMBleTemplate42UsecaseProvider, Provider<MBleAnalytics> analyticsProvider, Provider<MagicBLEEventLogger> magicBLEEventLoggerProvider) {
        this.applicationProvider = applicationProvider;
        this.getMBleTemplate42UsecaseProvider = getMBleTemplate42UsecaseProvider;
        this.analyticsProvider = analyticsProvider;
        this.magicBLEEventLoggerProvider = magicBLEEventLoggerProvider;
    }

    @Override // javax.inject.Provider
    public MBleLandingViewModel get() {
        return newInstance(this.applicationProvider.get(), this.getMBleTemplate42UsecaseProvider.get(), this.analyticsProvider.get(), this.magicBLEEventLoggerProvider.get());
    }

    public static MBleLandingViewModel_Factory create(Provider<Application> applicationProvider, Provider<GetMBleTemplate42Usecase> getMBleTemplate42UsecaseProvider, Provider<MBleAnalytics> analyticsProvider, Provider<MagicBLEEventLogger> magicBLEEventLoggerProvider) {
        return new MBleLandingViewModel_Factory(applicationProvider, getMBleTemplate42UsecaseProvider, analyticsProvider, magicBLEEventLoggerProvider);
    }

    public static MBleLandingViewModel newInstance(Application application, GetMBleTemplate42Usecase getMBleTemplate42Usecase, MBleAnalytics analytics, MagicBLEEventLogger magicBLEEventLogger) {
        return new MBleLandingViewModel(application, getMBleTemplate42Usecase, analytics, magicBLEEventLogger);
    }
}
