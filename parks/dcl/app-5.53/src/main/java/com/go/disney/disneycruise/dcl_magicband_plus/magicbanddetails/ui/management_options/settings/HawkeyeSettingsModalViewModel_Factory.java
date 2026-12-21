package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings;

import com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfig;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.analytics.ManagementOptionsAnalytics;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.ResourceProvider;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.reporting.eventmodule.HawkeyeReporterProvider;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeGetMbpPhysicalDeviceUseCase;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class HawkeyeSettingsModalViewModel_Factory implements Factory<HawkeyeSettingsModalViewModel> {
    private final Provider<ManagementOptionsAnalytics> analyticsProvider;
    private final Provider<MAContainerConfig> containerConfigProvider;
    private final Provider<HawkeyeHeadless> hawkeyeHeadlessProvider;
    private final Provider<HawkeyeReporterProvider> hawkeyeReporterProvider;
    private final Provider<ResourceProvider> mResourceProvider;
    private final Provider<HawkeyeGetMbpPhysicalDeviceUseCase> physicalDeviceUseCaseProvider;

    private HawkeyeSettingsModalViewModel_Factory(Provider<HawkeyeHeadless> provider, Provider<HawkeyeGetMbpPhysicalDeviceUseCase> provider2, Provider<MAContainerConfig> provider3, Provider<ResourceProvider> provider4, Provider<HawkeyeReporterProvider> provider5, Provider<ManagementOptionsAnalytics> provider6) {
        this.hawkeyeHeadlessProvider = provider;
        this.physicalDeviceUseCaseProvider = provider2;
        this.containerConfigProvider = provider3;
        this.mResourceProvider = provider4;
        this.hawkeyeReporterProvider = provider5;
        this.analyticsProvider = provider6;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HawkeyeSettingsModalViewModel m1030get() {
        return newInstance((HawkeyeHeadless) this.hawkeyeHeadlessProvider.get(), (HawkeyeGetMbpPhysicalDeviceUseCase) this.physicalDeviceUseCaseProvider.get(), (MAContainerConfig) this.containerConfigProvider.get(), (ResourceProvider) this.mResourceProvider.get(), (HawkeyeReporterProvider) this.hawkeyeReporterProvider.get(), (ManagementOptionsAnalytics) this.analyticsProvider.get());
    }

    public static HawkeyeSettingsModalViewModel_Factory create(Provider<HawkeyeHeadless> provider, Provider<HawkeyeGetMbpPhysicalDeviceUseCase> provider2, Provider<MAContainerConfig> provider3, Provider<ResourceProvider> provider4, Provider<HawkeyeReporterProvider> provider5, Provider<ManagementOptionsAnalytics> provider6) {
        return new HawkeyeSettingsModalViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6);
    }

    public static HawkeyeSettingsModalViewModel newInstance(HawkeyeHeadless hawkeyeHeadless, HawkeyeGetMbpPhysicalDeviceUseCase hawkeyeGetMbpPhysicalDeviceUseCase, MAContainerConfig mAContainerConfig, ResourceProvider resourceProvider, HawkeyeReporterProvider hawkeyeReporterProvider, ManagementOptionsAnalytics managementOptionsAnalytics) {
        return new HawkeyeSettingsModalViewModel(hawkeyeHeadless, hawkeyeGetMbpPhysicalDeviceUseCase, mAContainerConfig, resourceProvider, hawkeyeReporterProvider, managementOptionsAnalytics);
    }
}
