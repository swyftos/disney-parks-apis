package com.go.disney.disneycruise.onboard.pin.di;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.pin.data.analytics.PinAnalytics;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardPinModule_ProvidePinAnalytics$dcl_onboard_pin_releaseFactory implements Factory<PinAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider;
    private final DclOnBoardPinModule module;

    private DclOnBoardPinModule_ProvidePinAnalytics$dcl_onboard_pin_releaseFactory(DclOnBoardPinModule dclOnBoardPinModule, Provider<DclOnBoardAnalyticsHelper> provider) {
        this.module = dclOnBoardPinModule;
        this.dclOnBoardAnalyticsHelperProvider = provider;
    }

    @Override // javax.inject.Provider
    public PinAnalytics get() {
        return providePinAnalytics$dcl_onboard_pin_release(this.module, this.dclOnBoardAnalyticsHelperProvider.get());
    }

    public static DclOnBoardPinModule_ProvidePinAnalytics$dcl_onboard_pin_releaseFactory create(DclOnBoardPinModule dclOnBoardPinModule, Provider<DclOnBoardAnalyticsHelper> provider) {
        return new DclOnBoardPinModule_ProvidePinAnalytics$dcl_onboard_pin_releaseFactory(dclOnBoardPinModule, provider);
    }

    public static PinAnalytics providePinAnalytics$dcl_onboard_pin_release(DclOnBoardPinModule dclOnBoardPinModule, DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return (PinAnalytics) Preconditions.checkNotNullFromProvides(dclOnBoardPinModule.providePinAnalytics$dcl_onboard_pin_release(dclOnBoardAnalyticsHelper));
    }
}
