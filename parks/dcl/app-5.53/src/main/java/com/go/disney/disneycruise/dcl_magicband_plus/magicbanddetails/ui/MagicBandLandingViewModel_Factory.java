package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui;

import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.analytics.DisneyBandPlusMagicBLETracker;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update.HawkeyeMbpUpdateContentRepository;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.ResourceProvider;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.SingleCoroutineJobManager;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.reporting.eventmodule.HawkeyeReporterProvider;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.media.mbp.usecase.HawkeyeGetMagicBandPlusDetailsUseCase;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.media.mbp.usecase.HawkeyeGetMbpWithBondedDevicesUseCase;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeFindDeviceForVidUseCase;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeMBPlusConnectionUseCase;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.commons.HawkeyeThrottledExecutor;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.perission.PairingPermissionsPreferences;
import com.go.disney.disneycruise.network.UnauthorizedHelper;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class MagicBandLandingViewModel_Factory implements Factory<MagicBandLandingViewModel> {
    private final Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider;
    private final Provider<HawkeyeMBPlusConnectionUseCase> connectionUseCaseProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<HawkeyeFindDeviceForVidUseCase> findDeviceForVidUseCaseProvider;
    private final Provider<HawkeyeGetMagicBandPlusDetailsUseCase> getMbpDetailsUseCaseProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<HawkeyeGetMbpWithBondedDevicesUseCase> hawkeyeGetMbpWithBondedDevicesUseCaseProvider;
    private final Provider<HawkeyeHeadless> hawkeyeHeadlessProvider;
    private final Provider<HawkeyeMbpUpdateContentRepository> hawkeyeMbpUpdateContentRepositoryProvider;
    private final Provider<HawkeyeReporterProvider> hawkeyeReporterProvider;
    private final Provider<ResourceProvider> mResourceProvider;
    private final Provider<DisneyBandPlusMagicBLETracker> magicBLETrackerProvider;
    private final Provider<PairingPermissionsPreferences> pairingPermissionsPreferencesProvider;
    private final Provider<SingleCoroutineJobManager> singleJobManagerProvider;
    private final Provider<HawkeyeThrottledExecutor> throttledExecutorProvider;
    private final Provider<UnauthorizedHelper> unauthorizedHelperProvider;

    private MagicBandLandingViewModel_Factory(Provider<HawkeyeHeadless> provider, Provider<HawkeyeFindDeviceForVidUseCase> provider2, Provider<HawkeyeMBPlusConnectionUseCase> provider3, Provider<CrashHelper> provider4, Provider<SingleCoroutineJobManager> provider5, Provider<HawkeyeGetMbpWithBondedDevicesUseCase> provider6, Provider<HawkeyeGetMagicBandPlusDetailsUseCase> provider7, Provider<ResourceProvider> provider8, Provider<HawkeyeThrottledExecutor> provider9, Provider<PairingPermissionsPreferences> provider10, Provider<UnauthorizedHelper> provider11, Provider<HawkeyeMbpUpdateContentRepository> provider12, Provider<AssemblyServiceApiClient> provider13, Provider<HawkeyeReporterProvider> provider14, Provider<GuestData> provider15, Provider<DisneyBandPlusMagicBLETracker> provider16) {
        this.hawkeyeHeadlessProvider = provider;
        this.findDeviceForVidUseCaseProvider = provider2;
        this.connectionUseCaseProvider = provider3;
        this.crashHelperProvider = provider4;
        this.singleJobManagerProvider = provider5;
        this.hawkeyeGetMbpWithBondedDevicesUseCaseProvider = provider6;
        this.getMbpDetailsUseCaseProvider = provider7;
        this.mResourceProvider = provider8;
        this.throttledExecutorProvider = provider9;
        this.pairingPermissionsPreferencesProvider = provider10;
        this.unauthorizedHelperProvider = provider11;
        this.hawkeyeMbpUpdateContentRepositoryProvider = provider12;
        this.assemblyServiceApiClientProvider = provider13;
        this.hawkeyeReporterProvider = provider14;
        this.guestDataProvider = provider15;
        this.magicBLETrackerProvider = provider16;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicBandLandingViewModel m1011get() {
        return newInstance((HawkeyeHeadless) this.hawkeyeHeadlessProvider.get(), (HawkeyeFindDeviceForVidUseCase) this.findDeviceForVidUseCaseProvider.get(), (HawkeyeMBPlusConnectionUseCase) this.connectionUseCaseProvider.get(), (CrashHelper) this.crashHelperProvider.get(), (SingleCoroutineJobManager) this.singleJobManagerProvider.get(), (HawkeyeGetMbpWithBondedDevicesUseCase) this.hawkeyeGetMbpWithBondedDevicesUseCaseProvider.get(), (HawkeyeGetMagicBandPlusDetailsUseCase) this.getMbpDetailsUseCaseProvider.get(), (ResourceProvider) this.mResourceProvider.get(), (HawkeyeThrottledExecutor) this.throttledExecutorProvider.get(), (PairingPermissionsPreferences) this.pairingPermissionsPreferencesProvider.get(), (UnauthorizedHelper) this.unauthorizedHelperProvider.get(), (HawkeyeMbpUpdateContentRepository) this.hawkeyeMbpUpdateContentRepositoryProvider.get(), (AssemblyServiceApiClient) this.assemblyServiceApiClientProvider.get(), (HawkeyeReporterProvider) this.hawkeyeReporterProvider.get(), (GuestData) this.guestDataProvider.get(), (DisneyBandPlusMagicBLETracker) this.magicBLETrackerProvider.get());
    }

    public static MagicBandLandingViewModel_Factory create(Provider<HawkeyeHeadless> provider, Provider<HawkeyeFindDeviceForVidUseCase> provider2, Provider<HawkeyeMBPlusConnectionUseCase> provider3, Provider<CrashHelper> provider4, Provider<SingleCoroutineJobManager> provider5, Provider<HawkeyeGetMbpWithBondedDevicesUseCase> provider6, Provider<HawkeyeGetMagicBandPlusDetailsUseCase> provider7, Provider<ResourceProvider> provider8, Provider<HawkeyeThrottledExecutor> provider9, Provider<PairingPermissionsPreferences> provider10, Provider<UnauthorizedHelper> provider11, Provider<HawkeyeMbpUpdateContentRepository> provider12, Provider<AssemblyServiceApiClient> provider13, Provider<HawkeyeReporterProvider> provider14, Provider<GuestData> provider15, Provider<DisneyBandPlusMagicBLETracker> provider16) {
        return new MagicBandLandingViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16);
    }

    public static MagicBandLandingViewModel newInstance(HawkeyeHeadless hawkeyeHeadless, HawkeyeFindDeviceForVidUseCase hawkeyeFindDeviceForVidUseCase, HawkeyeMBPlusConnectionUseCase hawkeyeMBPlusConnectionUseCase, CrashHelper crashHelper, SingleCoroutineJobManager singleCoroutineJobManager, HawkeyeGetMbpWithBondedDevicesUseCase hawkeyeGetMbpWithBondedDevicesUseCase, HawkeyeGetMagicBandPlusDetailsUseCase hawkeyeGetMagicBandPlusDetailsUseCase, ResourceProvider resourceProvider, HawkeyeThrottledExecutor hawkeyeThrottledExecutor, PairingPermissionsPreferences pairingPermissionsPreferences, UnauthorizedHelper unauthorizedHelper, HawkeyeMbpUpdateContentRepository hawkeyeMbpUpdateContentRepository, AssemblyServiceApiClient assemblyServiceApiClient, HawkeyeReporterProvider hawkeyeReporterProvider, GuestData guestData, DisneyBandPlusMagicBLETracker disneyBandPlusMagicBLETracker) {
        return new MagicBandLandingViewModel(hawkeyeHeadless, hawkeyeFindDeviceForVidUseCase, hawkeyeMBPlusConnectionUseCase, crashHelper, singleCoroutineJobManager, hawkeyeGetMbpWithBondedDevicesUseCase, hawkeyeGetMagicBandPlusDetailsUseCase, resourceProvider, hawkeyeThrottledExecutor, pairingPermissionsPreferences, unauthorizedHelper, hawkeyeMbpUpdateContentRepository, assemblyServiceApiClient, hawkeyeReporterProvider, guestData, disneyBandPlusMagicBLETracker);
    }
}
