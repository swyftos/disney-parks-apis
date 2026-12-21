package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update;

import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.analytics.ManagementOptionsAnalytics;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.HawkeyeContentRepository;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update.HawkeyeConfiguration$HawkeyeMediaTypeConfiguration;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update.HawkeyeMbpUpdateContent;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.reporting.eventmodule.HawkeyeReporterProvider;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.usecase.GetFirmwareImageUseCase;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.usecase.HawkeyeConnectToRetryUseCase;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeFindDeviceForVidUseCase;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeUploadNewMbpThemeToBandUseCase;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class HawkeyeMagicBandPlusUpdateViewModel_Factory implements Factory<HawkeyeMagicBandPlusUpdateViewModel> {
    private final Provider<ManagementOptionsAnalytics> analyticsProvider;
    private final Provider<HawkeyeConnectToRetryUseCase> connectWithRetryProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<HawkeyeFindDeviceForVidUseCase> findDeviceForVidProvider;
    private final Provider<GetFirmwareImageUseCase> firmwareImageUseCaseProvider;
    private final Provider<HawkeyeReporterProvider> hawkeyeReporterProvider;
    private final Provider<HawkeyeHeadless> headlessProvider;
    private final Provider<HawkeyeContentRepository<HawkeyeConfiguration$HawkeyeMediaTypeConfiguration.MagicBandPlus>> mbpConfigurationRepositoryProvider;
    private final Provider<HawkeyeContentRepository<HawkeyeMbpUpdateContent>> screenContentRepositoryProvider;
    private final Provider<HawkeyeUploadNewMbpThemeToBandUseCase> uploadNewMbpThemeAssetsProvider;

    private HawkeyeMagicBandPlusUpdateViewModel_Factory(Provider<CrashHelper> provider, Provider<HawkeyeHeadless> provider2, Provider<GetFirmwareImageUseCase> provider3, Provider<HawkeyeConnectToRetryUseCase> provider4, Provider<HawkeyeUploadNewMbpThemeToBandUseCase> provider5, Provider<HawkeyeFindDeviceForVidUseCase> provider6, Provider<HawkeyeContentRepository<HawkeyeConfiguration$HawkeyeMediaTypeConfiguration.MagicBandPlus>> provider7, Provider<HawkeyeContentRepository<HawkeyeMbpUpdateContent>> provider8, Provider<HawkeyeReporterProvider> provider9, Provider<ManagementOptionsAnalytics> provider10) {
        this.crashHelperProvider = provider;
        this.headlessProvider = provider2;
        this.firmwareImageUseCaseProvider = provider3;
        this.connectWithRetryProvider = provider4;
        this.uploadNewMbpThemeAssetsProvider = provider5;
        this.findDeviceForVidProvider = provider6;
        this.mbpConfigurationRepositoryProvider = provider7;
        this.screenContentRepositoryProvider = provider8;
        this.hawkeyeReporterProvider = provider9;
        this.analyticsProvider = provider10;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HawkeyeMagicBandPlusUpdateViewModel m1036get() {
        return newInstance((CrashHelper) this.crashHelperProvider.get(), (HawkeyeHeadless) this.headlessProvider.get(), (GetFirmwareImageUseCase) this.firmwareImageUseCaseProvider.get(), (HawkeyeConnectToRetryUseCase) this.connectWithRetryProvider.get(), (HawkeyeUploadNewMbpThemeToBandUseCase) this.uploadNewMbpThemeAssetsProvider.get(), (HawkeyeFindDeviceForVidUseCase) this.findDeviceForVidProvider.get(), (HawkeyeContentRepository) this.mbpConfigurationRepositoryProvider.get(), (HawkeyeContentRepository) this.screenContentRepositoryProvider.get(), (HawkeyeReporterProvider) this.hawkeyeReporterProvider.get(), (ManagementOptionsAnalytics) this.analyticsProvider.get());
    }

    public static HawkeyeMagicBandPlusUpdateViewModel_Factory create(Provider<CrashHelper> provider, Provider<HawkeyeHeadless> provider2, Provider<GetFirmwareImageUseCase> provider3, Provider<HawkeyeConnectToRetryUseCase> provider4, Provider<HawkeyeUploadNewMbpThemeToBandUseCase> provider5, Provider<HawkeyeFindDeviceForVidUseCase> provider6, Provider<HawkeyeContentRepository<HawkeyeConfiguration$HawkeyeMediaTypeConfiguration.MagicBandPlus>> provider7, Provider<HawkeyeContentRepository<HawkeyeMbpUpdateContent>> provider8, Provider<HawkeyeReporterProvider> provider9, Provider<ManagementOptionsAnalytics> provider10) {
        return new HawkeyeMagicBandPlusUpdateViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
    }

    public static HawkeyeMagicBandPlusUpdateViewModel newInstance(CrashHelper crashHelper, HawkeyeHeadless hawkeyeHeadless, GetFirmwareImageUseCase getFirmwareImageUseCase, HawkeyeConnectToRetryUseCase hawkeyeConnectToRetryUseCase, HawkeyeUploadNewMbpThemeToBandUseCase hawkeyeUploadNewMbpThemeToBandUseCase, HawkeyeFindDeviceForVidUseCase hawkeyeFindDeviceForVidUseCase, HawkeyeContentRepository<HawkeyeConfiguration$HawkeyeMediaTypeConfiguration.MagicBandPlus> hawkeyeContentRepository, HawkeyeContentRepository<HawkeyeMbpUpdateContent> hawkeyeContentRepository2, HawkeyeReporterProvider hawkeyeReporterProvider, ManagementOptionsAnalytics managementOptionsAnalytics) {
        return new HawkeyeMagicBandPlusUpdateViewModel(crashHelper, hawkeyeHeadless, getFirmwareImageUseCase, hawkeyeConnectToRetryUseCase, hawkeyeUploadNewMbpThemeToBandUseCase, hawkeyeFindDeviceForVidUseCase, hawkeyeContentRepository, hawkeyeContentRepository2, hawkeyeReporterProvider, managementOptionsAnalytics);
    }
}
