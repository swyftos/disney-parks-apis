package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.analytics.NewRelicCrashHelper;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.assets.view.factory.MADefaultAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.assets.view.factory.MADefaultAssetTypeRendererFactory_Factory;
import com.disney.wdpro.ma.support.core.graphics.MACrossFadeAnimator_Factory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MADefaultImageLoader_Factory;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import com.disney.wdpro.ma.support.images.drawable.spec.di.MADrawableSpecModule;
import com.disney.wdpro.ma.support.images.drawable.spec.di.MADrawableSpecModule_ProvideBackgroundDrawableSpec;
import com.disney.wdpro.ma.support.images.drawable.spec.di.MADrawableSpecModule_ProvideColorDrawableFactory;
import com.disney.wdpro.ma.support.images.drawable.spec.di.MADrawableSpecModule_ProvidePeptasiaDrawableFactory;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MAColorDrawableFactory;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MAColorDrawableFactory_Factory;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MAColorDrawableSpec;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactory;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider_Factory;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MAGradientDrawableFactory;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MAGradientDrawableFactory_Factory;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MAGradientDrawableSpec;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MAPeptasiaDrawableFactory;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MAPeptasiaDrawableFactory_Factory;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MAPeptasiaDrawableSpec;
import com.disney.wdpro.ma.support.images.peptasia.MAFontDrawableCropStrategyFactory_Factory;
import com.disney.wdpro.ma.support.images.peptasia.MAImagePeptasiaLoader;
import com.disney.wdpro.ma.support.images.peptasia.MAImagePeptasiaLoader_Factory;
import com.disney.wdpro.ma.support.images.resource.MAResourceLoader_Factory;
import com.disney.wdpro.ma.support.images.url.MAImageUrlLoader;
import com.disney.wdpro.ma.support.images.url.MAImageUrlLoader_Factory;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import com.disney.wdpro.ma.ui.views.MASwitchWithLoader;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfig;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.analytics.NewRelicAnalyticsHelper;
import com.go.disney.disneycruise.analytics.NewRelicAnalyticsHelper_Factory;
import com.go.disney.disneycruise.app.DclFragment_MembersInjector;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.analytics.DisneyBandPlusMagicBLETracker;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.analytics.ManagementOptionsAnalytics;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.analytics.ManagementOptionsAnalytics_Factory;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.HawkeyeContentRepository;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update.HawkeyeConfiguration$HawkeyeMediaTypeConfiguration;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update.HawkeyeMbpUpdateContent;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update.HawkeyeMbpUpdateContentRepository;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update.HawkeyeMbpUpdateContentRepository_Factory;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.HawkeyeScaledPageTransformerFactory;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.ResourceProvider;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.SingleCoroutineJobManager;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.reporting.di.ReportingModule;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.reporting.di.ReportingModule_ProvideReporting$dcl_magicband_plus_releaseFactory;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.reporting.eventmodule.HawkeyeReporterProvider;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.assets.HawkeyeAssetsModule;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.assets.HawkeyeAssetsModule_ProvideAssetTypeRendererFactory$dcl_magicband_plus_releaseFactory;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.assets.HawkeyeAssetsModule_ProvideDefaultPeptasiaIconColor$dcl_magicband_plus_releaseFactory;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.assets.HawkeyeAssetsModule_ProvideMAImageTypeRendererWithImageLoader$dcl_magicband_plus_releaseFactory;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.dispatchers.HawkeyeDispatchersModule;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.dispatchers.HawkeyeDispatchersModule_ProvideMADispatchersFactory;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.manage.HawkeyeChangeThemeUseCaseModule;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.manage.HawkeyeChangeThemeUseCaseModule_ProvideUploadNewAssetsToMbpUseCase$dcl_magicband_plus_releaseFactory;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.mbp_update.HawkeyeMBPlusUpdateModule;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.mbp_update.HawkeyeMBPlusUpdateModule_ProvideDimensionTransformer$dcl_magicband_plus_releaseFactory;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.mbp_update.HawkeyeMBPlusUpdateModule_ProvideMagicBandPlusConfigurationRepository$dcl_magicband_plus_releaseFactory;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.mbp_update.HawkeyeMBPlusUpdateModule_ProvideUpdateContentRepository$dcl_magicband_plus_releaseFactory;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.mbp_update.HawkeyeMbpUpdateDomainModule;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.mbp_update.HawkeyeMbpUpdateDomainModule_ProvideGetFirmwareImage$dcl_magicband_plus_releaseFactory;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.mbp_update.HawkeyeMbpUpdateDomainModule_ProvideHawkeyeFirmwareRepository$dcl_magicband_plus_releaseFactory;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.mbp_update.HawkeyeUpdateDatasourceModule;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.mbp_update.HawkeyeUpdateDatasourceModule_ProvideMbpFileSystemFirmwareDatasource$dcl_magicband_plus_releaseFactory;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.pairing.HawkeyeHeadlessModule;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.pairing.HawkeyeHeadlessModule_ProvideHawkeyeHeadlessFactory;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.settings_modal.PhysicalDeviceUseCaseModule;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.settings_modal.PhysicalDeviceUseCaseModule_ProvideHawkeyeGetMbpPhysicalDeviceUseCase$dcl_magicband_plus_releaseFactory;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.datasource.HawkeyeMbpFirmwareFileSystemDatasource;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.repository.HawkeyeMbpFirmwareRepository;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.usecase.GetFirmwareImageUseCase;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.usecase.HawkeyeConnectToRetryUseCase;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.usecase.HawkeyeConnectToRetryUseCase_Factory;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.media.mbp.usecase.HawkeyeGetMagicBandPlusDetailsUseCase;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.media.mbp.usecase.HawkeyeGetMbpWithBondedDevicesUseCase;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeFindDeviceForVidUseCase_Factory;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeGetMbpPhysicalDeviceUseCase;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeMBPlusConnectionUseCase;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeMBPlusConnectionUseCase_Factory;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeUploadNewMbpThemeToBandUseCase;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel_Factory;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicbandLandingFragment;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicbandLandingFragment_MembersInjector;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.adapter.HawkeyeMagicBandPlusAdapter;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.adapter.MagicBandPlusItemCallback;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.commons.HawkeyeThrottledExecutor;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalFragment;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalFragment_MembersInjector;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalViewModel;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalViewModel_Factory;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateFragment;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateFragment_MembersInjector;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel_Factory;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingFragment;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingFragment_MembersInjector;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingViewModel;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingViewModel_Factory;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.confirmation.HawkeyeLinkingConfirmationFragment;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.confirmation.HawkeyeLinkingConfirmationFragment_MembersInjector;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.perission.PairingPermissionsPreferences;
import com.go.disney.disneycruise.location.GpsConnectionHelper;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.network.UnauthorizedHelper;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.util.BannerHelper;
import com.google.common.collect.ImmutableMap;
import dagger.internal.DoubleCheck;
import dagger.internal.MapFactory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DaggerManagementOptionsComponent {
    private DaggerManagementOptionsComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private DclOnBoardCommonsComponent dclOnBoardCommonsComponent;
        private HawkeyeAssetsModule hawkeyeAssetsModule;
        private HawkeyeChangeThemeUseCaseModule hawkeyeChangeThemeUseCaseModule;
        private HawkeyeDispatchersModule hawkeyeDispatchersModule;
        private HawkeyeHeadlessModule hawkeyeHeadlessModule;
        private HawkeyeMBPlusUpdateModule hawkeyeMBPlusUpdateModule;
        private HawkeyeManageMagicBandPlusUseCaseModule hawkeyeManageMagicBandPlusUseCaseModule;
        private HawkeyeMbpUpdateDomainModule hawkeyeMbpUpdateDomainModule;
        private HawkeyeSingleCoroutineJobManagerModule hawkeyeSingleCoroutineJobManagerModule;
        private HawkeyeUpdateDatasourceModule hawkeyeUpdateDatasourceModule;
        private MADrawableSpecModule mADrawableSpecModule;
        private ManagementOptionsModule managementOptionsModule;
        private PhysicalDeviceUseCaseModule physicalDeviceUseCaseModule;
        private ReportingModule reportingModule;

        private Builder() {
        }

        public Builder managementOptionsModule(ManagementOptionsModule managementOptionsModule) {
            this.managementOptionsModule = (ManagementOptionsModule) Preconditions.checkNotNull(managementOptionsModule);
            return this;
        }

        public Builder dclOnBoardCommonsComponent(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
            this.dclOnBoardCommonsComponent = (DclOnBoardCommonsComponent) Preconditions.checkNotNull(dclOnBoardCommonsComponent);
            return this;
        }

        public ManagementOptionsComponent build() {
            if (this.hawkeyeAssetsModule == null) {
                this.hawkeyeAssetsModule = new HawkeyeAssetsModule();
            }
            if (this.mADrawableSpecModule == null) {
                this.mADrawableSpecModule = new MADrawableSpecModule();
            }
            if (this.managementOptionsModule == null) {
                this.managementOptionsModule = new ManagementOptionsModule();
            }
            if (this.hawkeyeSingleCoroutineJobManagerModule == null) {
                this.hawkeyeSingleCoroutineJobManagerModule = new HawkeyeSingleCoroutineJobManagerModule();
            }
            if (this.hawkeyeHeadlessModule == null) {
                this.hawkeyeHeadlessModule = new HawkeyeHeadlessModule();
            }
            if (this.hawkeyeMBPlusUpdateModule == null) {
                this.hawkeyeMBPlusUpdateModule = new HawkeyeMBPlusUpdateModule();
            }
            if (this.hawkeyeMbpUpdateDomainModule == null) {
                this.hawkeyeMbpUpdateDomainModule = new HawkeyeMbpUpdateDomainModule();
            }
            if (this.hawkeyeUpdateDatasourceModule == null) {
                this.hawkeyeUpdateDatasourceModule = new HawkeyeUpdateDatasourceModule();
            }
            if (this.hawkeyeDispatchersModule == null) {
                this.hawkeyeDispatchersModule = new HawkeyeDispatchersModule();
            }
            if (this.physicalDeviceUseCaseModule == null) {
                this.physicalDeviceUseCaseModule = new PhysicalDeviceUseCaseModule();
            }
            if (this.hawkeyeChangeThemeUseCaseModule == null) {
                this.hawkeyeChangeThemeUseCaseModule = new HawkeyeChangeThemeUseCaseModule();
            }
            if (this.hawkeyeManageMagicBandPlusUseCaseModule == null) {
                this.hawkeyeManageMagicBandPlusUseCaseModule = new HawkeyeManageMagicBandPlusUseCaseModule();
            }
            if (this.reportingModule == null) {
                this.reportingModule = new ReportingModule();
            }
            Preconditions.checkBuilderRequirement(this.dclOnBoardCommonsComponent, DclOnBoardCommonsComponent.class);
            return new ManagementOptionsComponentImpl(this.hawkeyeAssetsModule, this.mADrawableSpecModule, this.managementOptionsModule, this.hawkeyeSingleCoroutineJobManagerModule, this.hawkeyeHeadlessModule, this.hawkeyeMBPlusUpdateModule, this.hawkeyeMbpUpdateDomainModule, this.hawkeyeUpdateDatasourceModule, this.hawkeyeDispatchersModule, this.physicalDeviceUseCaseModule, this.hawkeyeChangeThemeUseCaseModule, this.hawkeyeManageMagicBandPlusUseCaseModule, this.reportingModule, this.dclOnBoardCommonsComponent);
        }
    }

    private static final class ManagementOptionsComponentImpl implements ManagementOptionsComponent {
        Provider<SingleCoroutineJobManager> bindSingleCoroutineJobManagerProvider;
        private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;
        Provider<HawkeyeConnectToRetryUseCase> hawkeyeConnectToRetryUseCaseProvider;
        Provider<HawkeyeMBPlusConnectionUseCase> hawkeyeMBPlusConnectionUseCaseProvider;
        Provider<HawkeyeMagicBandPlusUpdateViewModel> hawkeyeMagicBandPlusUpdateViewModelProvider;
        Provider<HawkeyeMbpUpdateContentRepository> hawkeyeMbpUpdateContentRepositoryProvider;
        Provider<HawkeyePairingViewModel> hawkeyePairingViewModelProvider;
        Provider<HawkeyeSettingsModalViewModel> hawkeyeSettingsModalViewModelProvider;
        Provider<MADefaultAssetTypeRendererFactory> mADefaultAssetTypeRendererFactoryProvider;
        Provider<MADefaultImageLoader> mADefaultImageLoaderProvider;
        Provider<MADrawableFactoryProvider> mADrawableFactoryProvider;
        private final MADrawableSpecModule mADrawableSpecModule;
        Provider<MAGradientDrawableFactory> mAGradientDrawableFactoryProvider;
        Provider<MAImagePeptasiaLoader> mAImagePeptasiaLoaderProvider;
        Provider<MAImageUrlLoader> mAImageUrlLoaderProvider;
        Provider<MAPeptasiaDrawableFactory> mAPeptasiaDrawableFactoryProvider;
        Provider<MagicBandLandingViewModel> magicBandLandingViewModelProvider;
        Provider<ManagementOptionsAnalytics> managementOptionsAnalyticsProvider;
        private final ManagementOptionsComponentImpl managementOptionsComponentImpl = this;
        Provider<Map<Class<?>, MADrawableFactory<?>>> mapOfClassOfAndMADrawableFactoryOfProvider;
        Provider<NewRelicAnalyticsHelper> newRelicAnalyticsHelperProvider;
        Provider<AppMetricsHelper> provideAppMetricsHelperProvider;
        Provider<ParkAppConfiguration> provideApplicationConfigurationProvider;
        Provider<Context> provideApplicationContextProvider;
        Provider<AssemblyServiceApiClient> provideAssemblyServiceApiClientProvider;
        Provider<MAAssetTypeRendererFactory> provideAssetTypeRendererFactory$dcl_magicband_plus_releaseProvider;
        Provider<MADrawableFactory<?>> provideBackgroundDrawableSpec$ma_images_releaseProvider;
        Provider<MADrawableFactory<?>> provideColorDrawableFactory$ma_images_releaseProvider;
        Provider<CrashHelper> provideCrashHelper$dcl_magicband_plus_releaseProvider;
        Provider<DclOnBoardAnalyticsHelper> provideDclOnBoardAnalyticsHelperProvider;
        Provider<Integer> provideDefaultPeptasiaIconColor$dcl_magicband_plus_releaseProvider;
        Provider<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> provideDimensionTransformer$dcl_magicband_plus_releaseProvider;
        Provider<DisneyBandPlusMagicBLETracker> provideDisneyBandPlusMagicBLETrackerProvider;
        Provider<GetFirmwareImageUseCase> provideGetFirmwareImage$dcl_magicband_plus_releaseProvider;
        Provider<HawkeyeGetMbpWithBondedDevicesUseCase> provideGetMbpWithBondedDevicesUseCase$dcl_magicband_plus_releaseProvider;
        Provider<GuestData> provideGuestDataProvider;
        Provider<HawkeyeMbpFirmwareRepository> provideHawkeyeFirmwareRepository$dcl_magicband_plus_releaseProvider;
        Provider<HawkeyeGetMbpPhysicalDeviceUseCase> provideHawkeyeGetMbpPhysicalDeviceUseCase$dcl_magicband_plus_releaseProvider;
        Provider<HawkeyeHeadless> provideHawkeyeHeadlessProvider;
        Provider<HawkeyeScaledPageTransformerFactory> provideHawkeyeScaledPageTransformerFactoryProvider;
        Provider<MAContainerConfig> provideMAContainerConfigFactoryProvider;
        Provider<MADispatchers> provideMADispatchersProvider;
        Provider<MAImageLoader> provideMAImageTypeRendererWithImageLoader$dcl_magicband_plus_releaseProvider;
        Provider<HawkeyeContentRepository<HawkeyeConfiguration$HawkeyeMediaTypeConfiguration.MagicBandPlus>> provideMagicBandPlusConfigurationRepository$dcl_magicband_plus_releaseProvider;
        Provider<HawkeyeGetMagicBandPlusDetailsUseCase> provideMagicBandPlusDetailsUseCase$dcl_magicband_plus_releaseProvider;
        Provider<HawkeyeMbpFirmwareFileSystemDatasource> provideMbpFileSystemFirmwareDatasource$dcl_magicband_plus_releaseProvider;
        Provider<NewRelicCrashHelper> provideNewRelicCrashHelper$dcl_magicband_plus_releaseProvider;
        Provider<MADrawableFactory<?>> providePeptasiaDrawableFactory$ma_images_releaseProvider;
        Provider<MADrawable> providePlaceholderDrawable$dcl_magicband_plus_releaseProvider;
        Provider<HawkeyeReporterProvider> provideReporting$dcl_magicband_plus_releaseProvider;
        Provider<ResourceProvider> provideResourceProvider;
        Provider<SharedPreferences> provideSampleSharedPreferencesProvider;
        Provider<MALoaderLayout.Config> provideSettingsModalLoadingConfig$dcl_magicband_plus_releaseProvider;
        Provider<SharedPreferences> provideSharedPreferencesProvider;
        Provider<MASwitchWithLoader.MASwitchColors> provideSwitchWithLoaderColorsProvider;
        Provider<HawkeyeThrottledExecutor> provideThrottledExecutor$dcl_magicband_plus_releaseProvider;
        Provider<UnauthorizedHelper> provideUnauthorizedHelperProvider;
        Provider<HawkeyeContentRepository<HawkeyeMbpUpdateContent>> provideUpdateContentRepository$dcl_magicband_plus_releaseProvider;
        Provider<HawkeyeUploadNewMbpThemeToBandUseCase> provideUploadNewAssetsToMbpUseCase$dcl_magicband_plus_releaseProvider;
        Provider<PairingPermissionsPreferences> providesPairingPermissionSharedPreferencesProvider;

        ManagementOptionsComponentImpl(HawkeyeAssetsModule hawkeyeAssetsModule, MADrawableSpecModule mADrawableSpecModule, ManagementOptionsModule managementOptionsModule, HawkeyeSingleCoroutineJobManagerModule hawkeyeSingleCoroutineJobManagerModule, HawkeyeHeadlessModule hawkeyeHeadlessModule, HawkeyeMBPlusUpdateModule hawkeyeMBPlusUpdateModule, HawkeyeMbpUpdateDomainModule hawkeyeMbpUpdateDomainModule, HawkeyeUpdateDatasourceModule hawkeyeUpdateDatasourceModule, HawkeyeDispatchersModule hawkeyeDispatchersModule, PhysicalDeviceUseCaseModule physicalDeviceUseCaseModule, HawkeyeChangeThemeUseCaseModule hawkeyeChangeThemeUseCaseModule, HawkeyeManageMagicBandPlusUseCaseModule hawkeyeManageMagicBandPlusUseCaseModule, ReportingModule reportingModule, DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
            this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            this.mADrawableSpecModule = mADrawableSpecModule;
            initialize(hawkeyeAssetsModule, mADrawableSpecModule, managementOptionsModule, hawkeyeSingleCoroutineJobManagerModule, hawkeyeHeadlessModule, hawkeyeMBPlusUpdateModule, hawkeyeMbpUpdateDomainModule, hawkeyeUpdateDatasourceModule, hawkeyeDispatchersModule, physicalDeviceUseCaseModule, hawkeyeChangeThemeUseCaseModule, hawkeyeManageMagicBandPlusUseCaseModule, reportingModule, dclOnBoardCommonsComponent);
            initialize2(hawkeyeAssetsModule, mADrawableSpecModule, managementOptionsModule, hawkeyeSingleCoroutineJobManagerModule, hawkeyeHeadlessModule, hawkeyeMBPlusUpdateModule, hawkeyeMbpUpdateDomainModule, hawkeyeUpdateDatasourceModule, hawkeyeDispatchersModule, physicalDeviceUseCaseModule, hawkeyeChangeThemeUseCaseModule, hawkeyeManageMagicBandPlusUseCaseModule, reportingModule, dclOnBoardCommonsComponent);
            initialize3(hawkeyeAssetsModule, mADrawableSpecModule, managementOptionsModule, hawkeyeSingleCoroutineJobManagerModule, hawkeyeHeadlessModule, hawkeyeMBPlusUpdateModule, hawkeyeMbpUpdateDomainModule, hawkeyeUpdateDatasourceModule, hawkeyeDispatchersModule, physicalDeviceUseCaseModule, hawkeyeChangeThemeUseCaseModule, hawkeyeManageMagicBandPlusUseCaseModule, reportingModule, dclOnBoardCommonsComponent);
        }

        HawkeyeMagicBandPlusAdapter hawkeyeMagicBandPlusAdapter() {
            return new HawkeyeMagicBandPlusAdapter((MAAssetTypeRendererFactory) this.provideAssetTypeRendererFactory$dcl_magicband_plus_releaseProvider.get(), (MADrawable) this.providePlaceholderDrawable$dcl_magicband_plus_releaseProvider.get(), new MagicBandPlusItemCallback(), (ResourceProvider) this.provideResourceProvider.get());
        }

        ManagementOptionsAnalytics managementOptionsAnalytics() {
            return new ManagementOptionsAnalytics((DclOnBoardAnalyticsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper()), (ResourceProvider) this.provideResourceProvider.get());
        }

        DclViewModelFactory<MagicBandLandingViewModel> dclViewModelFactoryOfMagicBandLandingViewModel() {
            return new DclViewModelFactory<>(DoubleCheck.lazy(this.magicBandLandingViewModelProvider));
        }

        DclViewModelFactory<HawkeyePairingViewModel> dclViewModelFactoryOfHawkeyePairingViewModel() {
            return new DclViewModelFactory<>(DoubleCheck.lazy(this.hawkeyePairingViewModelProvider));
        }

        DclViewModelFactory<HawkeyeSettingsModalViewModel> dclViewModelFactoryOfHawkeyeSettingsModalViewModel() {
            return new DclViewModelFactory<>(DoubleCheck.lazy(this.hawkeyeSettingsModalViewModelProvider));
        }

        MAViewModelFactory<HawkeyeMagicBandPlusUpdateViewModel> mAViewModelFactoryOfHawkeyeMagicBandPlusUpdateViewModel() {
            return new MAViewModelFactory<>(DoubleCheck.lazy(this.hawkeyeMagicBandPlusUpdateViewModelProvider));
        }

        MADrawableFactory<?> provideColorDrawableFactory$ma_images_release() {
            return MADrawableSpecModule_ProvideColorDrawableFactory.ma_images_releaseFactory.provideColorDrawableFactory$ma_images_release(this.mADrawableSpecModule, new MAColorDrawableFactory());
        }

        MAPeptasiaDrawableFactory mAPeptasiaDrawableFactory() {
            return new MAPeptasiaDrawableFactory((Context) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideApplicationContext()));
        }

        MADrawableFactory<?> providePeptasiaDrawableFactory$ma_images_release() {
            return MADrawableSpecModule_ProvidePeptasiaDrawableFactory.ma_images_releaseFactory.providePeptasiaDrawableFactory$ma_images_release(this.mADrawableSpecModule, mAPeptasiaDrawableFactory());
        }

        MAGradientDrawableFactory mAGradientDrawableFactory() {
            return new MAGradientDrawableFactory((Context) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideApplicationContext()));
        }

        MADrawableFactory<?> provideBackgroundDrawableSpec$ma_images_release() {
            return MADrawableSpecModule_ProvideBackgroundDrawableSpec.ma_images_releaseFactory.provideBackgroundDrawableSpec$ma_images_release(this.mADrawableSpecModule, mAGradientDrawableFactory());
        }

        Map<Class<?>, MADrawableFactory<?>> mapOfClassOfAndMADrawableFactoryOf() {
            return ImmutableMap.of(MAColorDrawableSpec.class, provideColorDrawableFactory$ma_images_release(), MAPeptasiaDrawableSpec.class, providePeptasiaDrawableFactory$ma_images_release(), MAGradientDrawableSpec.class, provideBackgroundDrawableSpec$ma_images_release());
        }

        MADrawableFactoryProvider mADrawableFactoryProvider() {
            return new MADrawableFactoryProvider((CrashHelper) this.provideCrashHelper$dcl_magicband_plus_releaseProvider.get(), mapOfClassOfAndMADrawableFactoryOf());
        }

        private void initialize(HawkeyeAssetsModule hawkeyeAssetsModule, MADrawableSpecModule mADrawableSpecModule, ManagementOptionsModule managementOptionsModule, HawkeyeSingleCoroutineJobManagerModule hawkeyeSingleCoroutineJobManagerModule, HawkeyeHeadlessModule hawkeyeHeadlessModule, HawkeyeMBPlusUpdateModule hawkeyeMBPlusUpdateModule, HawkeyeMbpUpdateDomainModule hawkeyeMbpUpdateDomainModule, HawkeyeUpdateDatasourceModule hawkeyeUpdateDatasourceModule, HawkeyeDispatchersModule hawkeyeDispatchersModule, PhysicalDeviceUseCaseModule physicalDeviceUseCaseModule, HawkeyeChangeThemeUseCaseModule hawkeyeChangeThemeUseCaseModule, HawkeyeManageMagicBandPlusUseCaseModule hawkeyeManageMagicBandPlusUseCaseModule, ReportingModule reportingModule, DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
            ProvideApplicationContextProvider provideApplicationContextProvider = new ProvideApplicationContextProvider(dclOnBoardCommonsComponent);
            this.provideApplicationContextProvider = provideApplicationContextProvider;
            this.provideSharedPreferencesProvider = DoubleCheck.provider(ManagementOptionsModule_ProvideSharedPreferencesFactory.create(managementOptionsModule, provideApplicationContextProvider));
            ManagementOptionsModule_ProvideNewRelicCrashHelper$dcl_magicband_plus_releaseFactory managementOptionsModule_ProvideNewRelicCrashHelper$dcl_magicband_plus_releaseFactoryCreate = ManagementOptionsModule_ProvideNewRelicCrashHelper$dcl_magicband_plus_releaseFactory.create(managementOptionsModule, this.provideApplicationContextProvider);
            this.provideNewRelicCrashHelper$dcl_magicband_plus_releaseProvider = managementOptionsModule_ProvideNewRelicCrashHelper$dcl_magicband_plus_releaseFactoryCreate;
            this.provideCrashHelper$dcl_magicband_plus_releaseProvider = DoubleCheck.provider(ManagementOptionsModule_ProvideCrashHelper$dcl_magicband_plus_releaseFactory.create(managementOptionsModule, this.provideSharedPreferencesProvider, managementOptionsModule_ProvideNewRelicCrashHelper$dcl_magicband_plus_releaseFactoryCreate));
            this.provideColorDrawableFactory$ma_images_releaseProvider = MADrawableSpecModule_ProvideColorDrawableFactory.ma_images_releaseFactory.create(mADrawableSpecModule, MAColorDrawableFactory_Factory.create());
            MAPeptasiaDrawableFactory_Factory mAPeptasiaDrawableFactory_FactoryCreate = MAPeptasiaDrawableFactory_Factory.create(this.provideApplicationContextProvider);
            this.mAPeptasiaDrawableFactoryProvider = mAPeptasiaDrawableFactory_FactoryCreate;
            this.providePeptasiaDrawableFactory$ma_images_releaseProvider = MADrawableSpecModule_ProvidePeptasiaDrawableFactory.ma_images_releaseFactory.create(mADrawableSpecModule, mAPeptasiaDrawableFactory_FactoryCreate);
            MAGradientDrawableFactory_Factory mAGradientDrawableFactory_FactoryCreate = MAGradientDrawableFactory_Factory.create(this.provideApplicationContextProvider);
            this.mAGradientDrawableFactoryProvider = mAGradientDrawableFactory_FactoryCreate;
            this.provideBackgroundDrawableSpec$ma_images_releaseProvider = MADrawableSpecModule_ProvideBackgroundDrawableSpec.ma_images_releaseFactory.create(mADrawableSpecModule, mAGradientDrawableFactory_FactoryCreate);
            MapFactory<Class<?>, MADrawableFactory<?>> mapFactoryMapOfClassOfAndMADrawableFactoryOfBuilder = mapOfClassOfAndMADrawableFactoryOfBuilder(hawkeyeAssetsModule, mADrawableSpecModule, managementOptionsModule, hawkeyeSingleCoroutineJobManagerModule, hawkeyeHeadlessModule, hawkeyeMBPlusUpdateModule, hawkeyeMbpUpdateDomainModule, hawkeyeUpdateDatasourceModule, hawkeyeDispatchersModule, physicalDeviceUseCaseModule, hawkeyeChangeThemeUseCaseModule, hawkeyeManageMagicBandPlusUseCaseModule, reportingModule, dclOnBoardCommonsComponent);
            this.mapOfClassOfAndMADrawableFactoryOfProvider = mapFactoryMapOfClassOfAndMADrawableFactoryOfBuilder;
            MADrawableFactoryProvider_Factory mADrawableFactoryProvider_FactoryCreate = MADrawableFactoryProvider_Factory.create(this.provideCrashHelper$dcl_magicband_plus_releaseProvider, mapFactoryMapOfClassOfAndMADrawableFactoryOfBuilder);
            this.mADrawableFactoryProvider = mADrawableFactoryProvider_FactoryCreate;
            this.mAImageUrlLoaderProvider = MAImageUrlLoader_Factory.create(mADrawableFactoryProvider_FactoryCreate);
            Provider<Integer> provider = DoubleCheck.provider(HawkeyeAssetsModule_ProvideDefaultPeptasiaIconColor$dcl_magicband_plus_releaseFactory.create(hawkeyeAssetsModule));
            this.provideDefaultPeptasiaIconColor$dcl_magicband_plus_releaseProvider = provider;
            this.mAImagePeptasiaLoaderProvider = MAImagePeptasiaLoader_Factory.create(this.provideCrashHelper$dcl_magicband_plus_releaseProvider, provider, MAFontDrawableCropStrategyFactory_Factory.create());
            MADefaultImageLoader_Factory mADefaultImageLoader_FactoryCreate = MADefaultImageLoader_Factory.create(this.mAImageUrlLoaderProvider, MAResourceLoader_Factory.create(), this.mAImagePeptasiaLoaderProvider);
            this.mADefaultImageLoaderProvider = mADefaultImageLoader_FactoryCreate;
            Provider<MAImageLoader> provider2 = DoubleCheck.provider(HawkeyeAssetsModule_ProvideMAImageTypeRendererWithImageLoader$dcl_magicband_plus_releaseFactory.create(hawkeyeAssetsModule, mADefaultImageLoader_FactoryCreate));
            this.provideMAImageTypeRendererWithImageLoader$dcl_magicband_plus_releaseProvider = provider2;
            MADefaultAssetTypeRendererFactory_Factory mADefaultAssetTypeRendererFactory_FactoryCreate = MADefaultAssetTypeRendererFactory_Factory.create(provider2, this.provideCrashHelper$dcl_magicband_plus_releaseProvider, MACrossFadeAnimator_Factory.create());
            this.mADefaultAssetTypeRendererFactoryProvider = mADefaultAssetTypeRendererFactory_FactoryCreate;
            this.provideAssetTypeRendererFactory$dcl_magicband_plus_releaseProvider = DoubleCheck.provider(HawkeyeAssetsModule_ProvideAssetTypeRendererFactory$dcl_magicband_plus_releaseFactory.create(hawkeyeAssetsModule, mADefaultAssetTypeRendererFactory_FactoryCreate));
            this.provideHawkeyeScaledPageTransformerFactoryProvider = DoubleCheck.provider(ManagementOptionsModule_ProvideHawkeyeScaledPageTransformerFactoryFactory.create(managementOptionsModule));
            this.providePlaceholderDrawable$dcl_magicband_plus_releaseProvider = DoubleCheck.provider(ManagementOptionsModule_ProvidePlaceholderDrawable$dcl_magicband_plus_releaseFactory.create(managementOptionsModule));
            this.provideResourceProvider = DoubleCheck.provider(ManagementOptionsModule_ProvideResourceFactory.create(managementOptionsModule, this.provideApplicationContextProvider));
            Provider<HawkeyeHeadless> provider3 = DoubleCheck.provider(HawkeyeHeadlessModule_ProvideHawkeyeHeadlessFactory.create(hawkeyeHeadlessModule, this.provideApplicationContextProvider));
            this.provideHawkeyeHeadlessProvider = provider3;
            this.hawkeyeMBPlusConnectionUseCaseProvider = HawkeyeMBPlusConnectionUseCase_Factory.create(provider3);
            this.bindSingleCoroutineJobManagerProvider = DoubleCheck.provider(HawkeyeSingleCoroutineJobManagerModule_BindSingleCoroutineJobManagerFactory.create(hawkeyeSingleCoroutineJobManagerModule));
            this.provideGetMbpWithBondedDevicesUseCase$dcl_magicband_plus_releaseProvider = DoubleCheck.provider(HawkeyeManageMagicBandPlusUseCaseModule_ProvideGetMbpWithBondedDevicesUseCase$dcl_magicband_plus_releaseFactory.create(hawkeyeManageMagicBandPlusUseCaseModule, this.provideHawkeyeHeadlessProvider));
        }

        private void initialize2(HawkeyeAssetsModule hawkeyeAssetsModule, MADrawableSpecModule mADrawableSpecModule, ManagementOptionsModule managementOptionsModule, HawkeyeSingleCoroutineJobManagerModule hawkeyeSingleCoroutineJobManagerModule, HawkeyeHeadlessModule hawkeyeHeadlessModule, HawkeyeMBPlusUpdateModule hawkeyeMBPlusUpdateModule, HawkeyeMbpUpdateDomainModule hawkeyeMbpUpdateDomainModule, HawkeyeUpdateDatasourceModule hawkeyeUpdateDatasourceModule, HawkeyeDispatchersModule hawkeyeDispatchersModule, PhysicalDeviceUseCaseModule physicalDeviceUseCaseModule, HawkeyeChangeThemeUseCaseModule hawkeyeChangeThemeUseCaseModule, HawkeyeManageMagicBandPlusUseCaseModule hawkeyeManageMagicBandPlusUseCaseModule, ReportingModule reportingModule, DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
            this.provideMagicBandPlusDetailsUseCase$dcl_magicband_plus_releaseProvider = DoubleCheck.provider(HawkeyeManageMagicBandPlusUseCaseModule_ProvideMagicBandPlusDetailsUseCase$dcl_magicband_plus_releaseFactory.create(hawkeyeManageMagicBandPlusUseCaseModule));
            this.provideThrottledExecutor$dcl_magicband_plus_releaseProvider = DoubleCheck.provider(HawkeyeManageMagicBandPlusUseCaseModule_ProvideThrottledExecutor$dcl_magicband_plus_releaseFactory.create(hawkeyeManageMagicBandPlusUseCaseModule));
            Provider<SharedPreferences> provider = DoubleCheck.provider(ManagementOptionsModule_ProvideSampleSharedPreferencesFactory.create(managementOptionsModule, this.provideSharedPreferencesProvider));
            this.provideSampleSharedPreferencesProvider = provider;
            this.providesPairingPermissionSharedPreferencesProvider = DoubleCheck.provider(ManagementOptionsModule_ProvidesPairingPermissionSharedPreferencesFactory.create(managementOptionsModule, provider));
            this.provideUnauthorizedHelperProvider = new ProvideUnauthorizedHelperProvider(dclOnBoardCommonsComponent);
            ProvideAssemblyServiceApiClientProvider provideAssemblyServiceApiClientProvider = new ProvideAssemblyServiceApiClientProvider(dclOnBoardCommonsComponent);
            this.provideAssemblyServiceApiClientProvider = provideAssemblyServiceApiClientProvider;
            this.hawkeyeMbpUpdateContentRepositoryProvider = HawkeyeMbpUpdateContentRepository_Factory.create(provideAssemblyServiceApiClientProvider);
            ProvideApplicationConfigurationProvider provideApplicationConfigurationProvider = new ProvideApplicationConfigurationProvider(dclOnBoardCommonsComponent);
            this.provideApplicationConfigurationProvider = provideApplicationConfigurationProvider;
            NewRelicAnalyticsHelper_Factory newRelicAnalyticsHelper_FactoryCreate = NewRelicAnalyticsHelper_Factory.create(provideApplicationConfigurationProvider);
            this.newRelicAnalyticsHelperProvider = newRelicAnalyticsHelper_FactoryCreate;
            this.provideReporting$dcl_magicband_plus_releaseProvider = DoubleCheck.provider(ReportingModule_ProvideReporting$dcl_magicband_plus_releaseFactory.create(reportingModule, newRelicAnalyticsHelper_FactoryCreate));
            this.provideGuestDataProvider = new ProvideGuestDataProvider(dclOnBoardCommonsComponent);
            ProvideAppMetricsHelperProvider provideAppMetricsHelperProvider = new ProvideAppMetricsHelperProvider(dclOnBoardCommonsComponent);
            this.provideAppMetricsHelperProvider = provideAppMetricsHelperProvider;
            this.provideDisneyBandPlusMagicBLETrackerProvider = DoubleCheck.provider(ManagementOptionsModule_ProvideDisneyBandPlusMagicBLETrackerFactory.create(managementOptionsModule, provideAppMetricsHelperProvider));
            this.magicBandLandingViewModelProvider = MagicBandLandingViewModel_Factory.create(this.provideHawkeyeHeadlessProvider, HawkeyeFindDeviceForVidUseCase_Factory.create(), this.hawkeyeMBPlusConnectionUseCaseProvider, this.provideCrashHelper$dcl_magicband_plus_releaseProvider, this.bindSingleCoroutineJobManagerProvider, this.provideGetMbpWithBondedDevicesUseCase$dcl_magicband_plus_releaseProvider, this.provideMagicBandPlusDetailsUseCase$dcl_magicband_plus_releaseProvider, this.provideResourceProvider, this.provideThrottledExecutor$dcl_magicband_plus_releaseProvider, this.providesPairingPermissionSharedPreferencesProvider, this.provideUnauthorizedHelperProvider, this.hawkeyeMbpUpdateContentRepositoryProvider, this.provideAssemblyServiceApiClientProvider, this.provideReporting$dcl_magicband_plus_releaseProvider, this.provideGuestDataProvider, this.provideDisneyBandPlusMagicBLETrackerProvider);
            HawkeyeDispatchersModule_ProvideMADispatchersFactory hawkeyeDispatchersModule_ProvideMADispatchersFactoryCreate = HawkeyeDispatchersModule_ProvideMADispatchersFactory.create(hawkeyeDispatchersModule);
            this.provideMADispatchersProvider = hawkeyeDispatchersModule_ProvideMADispatchersFactoryCreate;
            this.provideUploadNewAssetsToMbpUseCase$dcl_magicband_plus_releaseProvider = DoubleCheck.provider(HawkeyeChangeThemeUseCaseModule_ProvideUploadNewAssetsToMbpUseCase$dcl_magicband_plus_releaseFactory.create(hawkeyeChangeThemeUseCaseModule, this.provideHawkeyeHeadlessProvider, hawkeyeDispatchersModule_ProvideMADispatchersFactoryCreate));
            ProvideDclOnBoardAnalyticsHelperProvider provideDclOnBoardAnalyticsHelperProvider = new ProvideDclOnBoardAnalyticsHelperProvider(dclOnBoardCommonsComponent);
            this.provideDclOnBoardAnalyticsHelperProvider = provideDclOnBoardAnalyticsHelperProvider;
            this.managementOptionsAnalyticsProvider = ManagementOptionsAnalytics_Factory.create(provideDclOnBoardAnalyticsHelperProvider, this.provideResourceProvider);
            this.hawkeyePairingViewModelProvider = HawkeyePairingViewModel_Factory.create(this.provideHawkeyeHeadlessProvider, this.provideCrashHelper$dcl_magicband_plus_releaseProvider, HawkeyeFindDeviceForVidUseCase_Factory.create(), this.provideUploadNewAssetsToMbpUseCase$dcl_magicband_plus_releaseProvider, this.provideReporting$dcl_magicband_plus_releaseProvider, this.managementOptionsAnalyticsProvider);
            this.provideSettingsModalLoadingConfig$dcl_magicband_plus_releaseProvider = DoubleCheck.provider(ManagementOptionsModule_ProvideSettingsModalLoadingConfig$dcl_magicband_plus_releaseFactory.create(managementOptionsModule, this.provideAssetTypeRendererFactory$dcl_magicband_plus_releaseProvider, this.provideApplicationContextProvider));
            this.provideSwitchWithLoaderColorsProvider = DoubleCheck.provider(ManagementOptionsModule_ProvideSwitchWithLoaderColorsFactory.create(managementOptionsModule));
            this.provideHawkeyeGetMbpPhysicalDeviceUseCase$dcl_magicband_plus_releaseProvider = DoubleCheck.provider(PhysicalDeviceUseCaseModule_ProvideHawkeyeGetMbpPhysicalDeviceUseCase$dcl_magicband_plus_releaseFactory.create(physicalDeviceUseCaseModule, this.provideHawkeyeHeadlessProvider));
            Provider<MAContainerConfig> provider2 = DoubleCheck.provider(ManagementOptionsModule_ProvideMAContainerConfigFactoryFactory.create(managementOptionsModule, this.provideApplicationContextProvider));
            this.provideMAContainerConfigFactoryProvider = provider2;
            this.hawkeyeSettingsModalViewModelProvider = HawkeyeSettingsModalViewModel_Factory.create(this.provideHawkeyeHeadlessProvider, this.provideHawkeyeGetMbpPhysicalDeviceUseCase$dcl_magicband_plus_releaseProvider, provider2, this.provideResourceProvider, this.provideReporting$dcl_magicband_plus_releaseProvider, this.managementOptionsAnalyticsProvider);
            this.provideMbpFileSystemFirmwareDatasource$dcl_magicband_plus_releaseProvider = HawkeyeUpdateDatasourceModule_ProvideMbpFileSystemFirmwareDatasource$dcl_magicband_plus_releaseFactory.create(hawkeyeUpdateDatasourceModule, this.provideApplicationContextProvider, this.provideCrashHelper$dcl_magicband_plus_releaseProvider);
        }

        private void initialize3(HawkeyeAssetsModule hawkeyeAssetsModule, MADrawableSpecModule mADrawableSpecModule, ManagementOptionsModule managementOptionsModule, HawkeyeSingleCoroutineJobManagerModule hawkeyeSingleCoroutineJobManagerModule, HawkeyeHeadlessModule hawkeyeHeadlessModule, HawkeyeMBPlusUpdateModule hawkeyeMBPlusUpdateModule, HawkeyeMbpUpdateDomainModule hawkeyeMbpUpdateDomainModule, HawkeyeUpdateDatasourceModule hawkeyeUpdateDatasourceModule, HawkeyeDispatchersModule hawkeyeDispatchersModule, PhysicalDeviceUseCaseModule physicalDeviceUseCaseModule, HawkeyeChangeThemeUseCaseModule hawkeyeChangeThemeUseCaseModule, HawkeyeManageMagicBandPlusUseCaseModule hawkeyeManageMagicBandPlusUseCaseModule, ReportingModule reportingModule, DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
            HawkeyeMbpUpdateDomainModule_ProvideHawkeyeFirmwareRepository$dcl_magicband_plus_releaseFactory hawkeyeMbpUpdateDomainModule_ProvideHawkeyeFirmwareRepository$dcl_magicband_plus_releaseFactoryCreate = HawkeyeMbpUpdateDomainModule_ProvideHawkeyeFirmwareRepository$dcl_magicband_plus_releaseFactory.create(hawkeyeMbpUpdateDomainModule, this.provideMADispatchersProvider, this.provideMbpFileSystemFirmwareDatasource$dcl_magicband_plus_releaseProvider, this.hawkeyeMbpUpdateContentRepositoryProvider);
            this.provideHawkeyeFirmwareRepository$dcl_magicband_plus_releaseProvider = hawkeyeMbpUpdateDomainModule_ProvideHawkeyeFirmwareRepository$dcl_magicband_plus_releaseFactoryCreate;
            this.provideGetFirmwareImage$dcl_magicband_plus_releaseProvider = HawkeyeMbpUpdateDomainModule_ProvideGetFirmwareImage$dcl_magicband_plus_releaseFactory.create(hawkeyeMbpUpdateDomainModule, hawkeyeMbpUpdateDomainModule_ProvideHawkeyeFirmwareRepository$dcl_magicband_plus_releaseFactoryCreate);
            this.hawkeyeConnectToRetryUseCaseProvider = HawkeyeConnectToRetryUseCase_Factory.create(this.provideHawkeyeHeadlessProvider);
            this.provideMagicBandPlusConfigurationRepository$dcl_magicband_plus_releaseProvider = DoubleCheck.provider(HawkeyeMBPlusUpdateModule_ProvideMagicBandPlusConfigurationRepository$dcl_magicband_plus_releaseFactory.create(hawkeyeMBPlusUpdateModule));
            this.provideUpdateContentRepository$dcl_magicband_plus_releaseProvider = DoubleCheck.provider(HawkeyeMBPlusUpdateModule_ProvideUpdateContentRepository$dcl_magicband_plus_releaseFactory.create(hawkeyeMBPlusUpdateModule, this.provideAssemblyServiceApiClientProvider));
            this.hawkeyeMagicBandPlusUpdateViewModelProvider = HawkeyeMagicBandPlusUpdateViewModel_Factory.create(this.provideCrashHelper$dcl_magicband_plus_releaseProvider, this.provideHawkeyeHeadlessProvider, this.provideGetFirmwareImage$dcl_magicband_plus_releaseProvider, this.hawkeyeConnectToRetryUseCaseProvider, this.provideUploadNewAssetsToMbpUseCase$dcl_magicband_plus_releaseProvider, HawkeyeFindDeviceForVidUseCase_Factory.create(), this.provideMagicBandPlusConfigurationRepository$dcl_magicband_plus_releaseProvider, this.provideUpdateContentRepository$dcl_magicband_plus_releaseProvider, this.provideReporting$dcl_magicband_plus_releaseProvider, this.managementOptionsAnalyticsProvider);
            this.provideDimensionTransformer$dcl_magicband_plus_releaseProvider = DoubleCheck.provider(HawkeyeMBPlusUpdateModule_ProvideDimensionTransformer$dcl_magicband_plus_releaseFactory.create(hawkeyeMBPlusUpdateModule, this.provideApplicationContextProvider));
        }

        MapFactory<Class<?>, MADrawableFactory<?>> mapOfClassOfAndMADrawableFactoryOfBuilder(HawkeyeAssetsModule hawkeyeAssetsModule, MADrawableSpecModule mADrawableSpecModule, ManagementOptionsModule managementOptionsModule, HawkeyeSingleCoroutineJobManagerModule hawkeyeSingleCoroutineJobManagerModule, HawkeyeHeadlessModule hawkeyeHeadlessModule, HawkeyeMBPlusUpdateModule hawkeyeMBPlusUpdateModule, HawkeyeMbpUpdateDomainModule hawkeyeMbpUpdateDomainModule, HawkeyeUpdateDatasourceModule hawkeyeUpdateDatasourceModule, HawkeyeDispatchersModule hawkeyeDispatchersModule, PhysicalDeviceUseCaseModule physicalDeviceUseCaseModule, HawkeyeChangeThemeUseCaseModule hawkeyeChangeThemeUseCaseModule, HawkeyeManageMagicBandPlusUseCaseModule hawkeyeManageMagicBandPlusUseCaseModule, ReportingModule reportingModule, DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
            MapFactory.Builder builder = MapFactory.builder(3);
            builder.put(MAColorDrawableSpec.class, this.provideColorDrawableFactory$ma_images_releaseProvider);
            builder.put(MAPeptasiaDrawableSpec.class, this.providePeptasiaDrawableFactory$ma_images_releaseProvider);
            builder.put(MAGradientDrawableSpec.class, this.provideBackgroundDrawableSpec$ma_images_releaseProvider);
            return builder.build();
        }

        @Override // com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options.ManagementOptionsComponent
        public void inject(MagicbandLandingFragment magicbandLandingFragment) {
            injectMagicbandLandingFragment(magicbandLandingFragment);
        }

        @Override // com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options.ManagementOptionsComponent
        public void inject(HawkeyePairingFragment hawkeyePairingFragment) {
            injectHawkeyePairingFragment(hawkeyePairingFragment);
        }

        @Override // com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options.ManagementOptionsComponent
        public void inject(HawkeyeSettingsModalFragment hawkeyeSettingsModalFragment) {
            injectHawkeyeSettingsModalFragment(hawkeyeSettingsModalFragment);
        }

        @Override // com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options.ManagementOptionsComponent
        public void inject(HawkeyeMagicBandPlusUpdateFragment hawkeyeMagicBandPlusUpdateFragment) {
            injectHawkeyeMagicBandPlusUpdateFragment(hawkeyeMagicBandPlusUpdateFragment);
        }

        @Override // com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options.ManagementOptionsComponent
        public void inject(HawkeyeLinkingConfirmationFragment hawkeyeLinkingConfirmationFragment) {
            injectHawkeyeLinkingConfirmationFragment(hawkeyeLinkingConfirmationFragment);
        }

        private MagicbandLandingFragment injectMagicbandLandingFragment(MagicbandLandingFragment magicbandLandingFragment) {
            DclFragment_MembersInjector.injectBannerHelper(magicbandLandingFragment, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(magicbandLandingFragment, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(magicbandLandingFragment, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(magicbandLandingFragment, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(magicbandLandingFragment, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            MagicbandLandingFragment_MembersInjector.injectGpsConnectionHelper(magicbandLandingFragment, (GpsConnectionHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGpsConnectionHelper()));
            MagicbandLandingFragment_MembersInjector.injectRendererFactory(magicbandLandingFragment, (MAAssetTypeRendererFactory) this.provideAssetTypeRendererFactory$dcl_magicband_plus_releaseProvider.get());
            MagicbandLandingFragment_MembersInjector.injectPageTransformerFactory(magicbandLandingFragment, (HawkeyeScaledPageTransformerFactory) this.provideHawkeyeScaledPageTransformerFactoryProvider.get());
            MagicbandLandingFragment_MembersInjector.injectAdapter(magicbandLandingFragment, hawkeyeMagicBandPlusAdapter());
            MagicbandLandingFragment_MembersInjector.injectAnalytics(magicbandLandingFragment, managementOptionsAnalytics());
            MagicbandLandingFragment_MembersInjector.injectDclRouter(magicbandLandingFragment, (OnBoardDclRouter) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideOnBoardDclRouter()));
            MagicbandLandingFragment_MembersInjector.injectViewModelFactory(magicbandLandingFragment, dclViewModelFactoryOfMagicBandLandingViewModel());
            return magicbandLandingFragment;
        }

        private HawkeyePairingFragment injectHawkeyePairingFragment(HawkeyePairingFragment hawkeyePairingFragment) {
            DclFragment_MembersInjector.injectBannerHelper(hawkeyePairingFragment, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(hawkeyePairingFragment, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(hawkeyePairingFragment, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(hawkeyePairingFragment, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(hawkeyePairingFragment, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            HawkeyePairingFragment_MembersInjector.injectHawkeyePairingViewModelFactory(hawkeyePairingFragment, dclViewModelFactoryOfHawkeyePairingViewModel());
            HawkeyePairingFragment_MembersInjector.injectAnalytics(hawkeyePairingFragment, managementOptionsAnalytics());
            return hawkeyePairingFragment;
        }

        private HawkeyeSettingsModalFragment injectHawkeyeSettingsModalFragment(HawkeyeSettingsModalFragment hawkeyeSettingsModalFragment) {
            HawkeyeSettingsModalFragment_MembersInjector.injectRendererFactory(hawkeyeSettingsModalFragment, (MAAssetTypeRendererFactory) this.provideAssetTypeRendererFactory$dcl_magicband_plus_releaseProvider.get());
            HawkeyeSettingsModalFragment_MembersInjector.injectLoaderConfig(hawkeyeSettingsModalFragment, (MALoaderLayout.Config) this.provideSettingsModalLoadingConfig$dcl_magicband_plus_releaseProvider.get());
            HawkeyeSettingsModalFragment_MembersInjector.injectSwitchColors(hawkeyeSettingsModalFragment, (MASwitchWithLoader.MASwitchColors) this.provideSwitchWithLoaderColorsProvider.get());
            HawkeyeSettingsModalFragment_MembersInjector.injectHawkeyeSettingsViewModelFactory(hawkeyeSettingsModalFragment, dclViewModelFactoryOfHawkeyeSettingsModalViewModel());
            return hawkeyeSettingsModalFragment;
        }

        private HawkeyeMagicBandPlusUpdateFragment injectHawkeyeMagicBandPlusUpdateFragment(HawkeyeMagicBandPlusUpdateFragment hawkeyeMagicBandPlusUpdateFragment) {
            HawkeyeMagicBandPlusUpdateFragment_MembersInjector.injectViewModelFactory(hawkeyeMagicBandPlusUpdateFragment, mAViewModelFactoryOfHawkeyeMagicBandPlusUpdateViewModel());
            HawkeyeMagicBandPlusUpdateFragment_MembersInjector.injectRendererFactory(hawkeyeMagicBandPlusUpdateFragment, (MAAssetTypeRendererFactory) this.provideAssetTypeRendererFactory$dcl_magicband_plus_releaseProvider.get());
            HawkeyeMagicBandPlusUpdateFragment_MembersInjector.injectDrawableFactory(hawkeyeMagicBandPlusUpdateFragment, mADrawableFactoryProvider());
            HawkeyeMagicBandPlusUpdateFragment_MembersInjector.injectDimensionTransformer(hawkeyeMagicBandPlusUpdateFragment, (MADimensionSpecTransformer) this.provideDimensionTransformer$dcl_magicband_plus_releaseProvider.get());
            HawkeyeMagicBandPlusUpdateFragment_MembersInjector.injectAnalytics(hawkeyeMagicBandPlusUpdateFragment, managementOptionsAnalytics());
            return hawkeyeMagicBandPlusUpdateFragment;
        }

        private HawkeyeLinkingConfirmationFragment injectHawkeyeLinkingConfirmationFragment(HawkeyeLinkingConfirmationFragment hawkeyeLinkingConfirmationFragment) {
            HawkeyeLinkingConfirmationFragment_MembersInjector.injectAnalytics(hawkeyeLinkingConfirmationFragment, managementOptionsAnalytics());
            return hawkeyeLinkingConfirmationFragment;
        }

        private static final class ProvideApplicationContextProvider implements Provider<Context> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideApplicationContextProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public Context m976get() {
                return (Context) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideApplicationContext());
            }
        }

        private static final class ProvideUnauthorizedHelperProvider implements Provider<UnauthorizedHelper> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideUnauthorizedHelperProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public UnauthorizedHelper m980get() {
                return (UnauthorizedHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideUnauthorizedHelper());
            }
        }

        private static final class ProvideAssemblyServiceApiClientProvider implements Provider<AssemblyServiceApiClient> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideAssemblyServiceApiClientProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public AssemblyServiceApiClient m977get() {
                return (AssemblyServiceApiClient) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAssemblyServiceApiClient());
            }
        }

        private static final class ProvideApplicationConfigurationProvider implements Provider<ParkAppConfiguration> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideApplicationConfigurationProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public ParkAppConfiguration m975get() {
                return (ParkAppConfiguration) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideApplicationConfiguration());
            }
        }

        private static final class ProvideGuestDataProvider implements Provider<GuestData> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideGuestDataProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public GuestData m979get() {
                return (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData());
            }
        }

        private static final class ProvideAppMetricsHelperProvider implements Provider<AppMetricsHelper> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideAppMetricsHelperProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public AppMetricsHelper m974get() {
                return (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper());
            }
        }

        private static final class ProvideDclOnBoardAnalyticsHelperProvider implements Provider<DclOnBoardAnalyticsHelper> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideDclOnBoardAnalyticsHelperProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public DclOnBoardAnalyticsHelper m978get() {
                return (DclOnBoardAnalyticsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper());
            }
        }
    }
}
