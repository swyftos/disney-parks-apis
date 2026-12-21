package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing;

import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.analytics.ManagementOptionsAnalytics;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.reporting.eventmodule.HawkeyeReporterProvider;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeFindDeviceForVidUseCase;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeUploadNewMbpThemeToBandUseCase;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class HawkeyePairingViewModel_Factory implements Factory<HawkeyePairingViewModel> {
    private final Provider<ManagementOptionsAnalytics> analyticsProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<HawkeyeFindDeviceForVidUseCase> findDeviceForVidProvider;
    private final Provider<HawkeyeHeadless> hawkeyeHeadlessProvider;
    private final Provider<HawkeyeReporterProvider> hawkeyeReporterProvider;
    private final Provider<HawkeyeUploadNewMbpThemeToBandUseCase> uploadNewMbpThemeAssetsProvider;

    private HawkeyePairingViewModel_Factory(Provider<HawkeyeHeadless> provider, Provider<CrashHelper> provider2, Provider<HawkeyeFindDeviceForVidUseCase> provider3, Provider<HawkeyeUploadNewMbpThemeToBandUseCase> provider4, Provider<HawkeyeReporterProvider> provider5, Provider<ManagementOptionsAnalytics> provider6) {
        this.hawkeyeHeadlessProvider = provider;
        this.crashHelperProvider = provider2;
        this.findDeviceForVidProvider = provider3;
        this.uploadNewMbpThemeAssetsProvider = provider4;
        this.hawkeyeReporterProvider = provider5;
        this.analyticsProvider = provider6;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HawkeyePairingViewModel m1044get() {
        return newInstance((HawkeyeHeadless) this.hawkeyeHeadlessProvider.get(), (CrashHelper) this.crashHelperProvider.get(), (HawkeyeFindDeviceForVidUseCase) this.findDeviceForVidProvider.get(), (HawkeyeUploadNewMbpThemeToBandUseCase) this.uploadNewMbpThemeAssetsProvider.get(), (HawkeyeReporterProvider) this.hawkeyeReporterProvider.get(), (ManagementOptionsAnalytics) this.analyticsProvider.get());
    }

    public static HawkeyePairingViewModel_Factory create(Provider<HawkeyeHeadless> provider, Provider<CrashHelper> provider2, Provider<HawkeyeFindDeviceForVidUseCase> provider3, Provider<HawkeyeUploadNewMbpThemeToBandUseCase> provider4, Provider<HawkeyeReporterProvider> provider5, Provider<ManagementOptionsAnalytics> provider6) {
        return new HawkeyePairingViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6);
    }

    public static HawkeyePairingViewModel newInstance(HawkeyeHeadless hawkeyeHeadless, CrashHelper crashHelper, HawkeyeFindDeviceForVidUseCase hawkeyeFindDeviceForVidUseCase, HawkeyeUploadNewMbpThemeToBandUseCase hawkeyeUploadNewMbpThemeToBandUseCase, HawkeyeReporterProvider hawkeyeReporterProvider, ManagementOptionsAnalytics managementOptionsAnalytics) {
        return new HawkeyePairingViewModel(hawkeyeHeadless, crashHelper, hawkeyeFindDeviceForVidUseCase, hawkeyeUploadNewMbpThemeToBandUseCase, hawkeyeReporterProvider, managementOptionsAnalytics);
    }
}
