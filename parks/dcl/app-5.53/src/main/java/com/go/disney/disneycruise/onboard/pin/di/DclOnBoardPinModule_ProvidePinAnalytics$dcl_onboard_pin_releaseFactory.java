package com.go.disney.disneycruise.onboard.pin.di;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.pin.data.analytics.PinAnalytics;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardPinModule_ProvidePinAnalytics$dcl_onboard_pin_releaseFactory implements Factory<PinAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider;
    private final DclOnBoardPinModule module;

    private DclOnBoardPinModule_ProvidePinAnalytics$dcl_onboard_pin_releaseFactory(DclOnBoardPinModule dclOnBoardPinModule, Provider<DclOnBoardAnalyticsHelper> provider) {
        this.module = dclOnBoardPinModule;
        this.dclOnBoardAnalyticsHelperProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PinAnalytics m1608get() {
        return providePinAnalytics$dcl_onboard_pin_release(this.module, (DclOnBoardAnalyticsHelper) this.dclOnBoardAnalyticsHelperProvider.get());
    }

    public static DclOnBoardPinModule_ProvidePinAnalytics$dcl_onboard_pin_releaseFactory create(DclOnBoardPinModule dclOnBoardPinModule, Provider<DclOnBoardAnalyticsHelper> provider) {
        return new DclOnBoardPinModule_ProvidePinAnalytics$dcl_onboard_pin_releaseFactory(dclOnBoardPinModule, provider);
    }

    public static PinAnalytics providePinAnalytics$dcl_onboard_pin_release(DclOnBoardPinModule dclOnBoardPinModule, DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return (PinAnalytics) Preconditions.checkNotNullFromProvides(dclOnBoardPinModule.providePinAnalytics$dcl_onboard_pin_release(dclOnBoardAnalyticsHelper));
    }
}
