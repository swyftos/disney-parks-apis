package com.go.disney.disneycruise.di.components;

import android.content.Context;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.commons.adobe.AdobeNotificationTrackingHelper;
import com.disney.wdpro.commons.config.CacheTTlConfigUtil;
import com.disney.wdpro.commons.config.CacheTTlConfigUtil_Factory;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.config.LiveConfigurations_Factory;
import com.disney.wdpro.commons.di.CommonsComponent;
import com.disney.wdpro.commons.monitor.ReachabilityMonitor;
import com.disney.wdpro.commons.screenreporter.ScreenReporterLifecycleObserver;
import com.disney.wdpro.commons.settings.SecretConfig;
import com.disney.wdpro.commons.utils.AppVersionUtils;
import com.disney.wdpro.commons.utils.AppVersionUtils_Factory;
import com.disney.wdpro.commons.utils.GlueTextUtil;
import com.disney.wdpro.commons.utils.SharedPreferenceUtilityWrapper;
import com.disney.wdpro.commons.utils.SharedPreferenceUtilityWrapper_Factory;
import com.disney.wdpro.dash.couchbase.Database;
import com.disney.wdpro.facility.repository.DashboardRepository;
import com.disney.wdpro.facility.repository.ExperienceRepository;
import com.disney.wdpro.facility.repository.FinderConfigurationRepository;
import com.disney.wdpro.facility.repository.GlueTextRepository;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.video.VideoPlayerActivity_MembersInjector;
import com.disney.wdpro.support.video.VideoPlayerDelegate;
import com.go.disney.disneycruise.di.modules.DclVideoPlayerModule;
import com.go.disney.disneycruise.di.modules.DclVideoPlayerModule_ProvideContextFactory;
import com.go.disney.disneycruise.di.modules.DclVideoPlayerModule_ProvideCoroutineDispatcherFactory;
import com.go.disney.disneycruise.di.modules.DclVideoPlayerModule_ProvideDashboardRepository$dcl_commons_releaseFactory;
import com.go.disney.disneycruise.di.modules.DclVideoPlayerModule_ProvideEmptyCrashHelperFactory;
import com.go.disney.disneycruise.di.modules.DclVideoPlayerModule_ProvideExperienceRepository$dcl_commons_releaseFactory;
import com.go.disney.disneycruise.di.modules.DclVideoPlayerModule_ProvideFinderConfigurationRepository$dcl_commons_releaseFactory;
import com.go.disney.disneycruise.di.modules.DclVideoPlayerModule_ProvideFinderDBFactory;
import com.go.disney.disneycruise.di.modules.DclVideoPlayerModule_ProvideGlueTextRepository$dcl_commons_releaseFactory;
import com.go.disney.disneycruise.di.modules.DclVideoPlayerModule_ProvideParkAppConfigurationFactory;
import com.go.disney.disneycruise.di.modules.DclVideoPlayerModule_ProvideSecretConfigFactory;
import com.go.disney.disneycruise.di.modules.DclVideoPlayerModule_ProvidesVideoPlayerDelegate$dcl_commons_releaseFactory;
import com.go.disney.disneycruise.di.video.DclVideoPlayerActivity;
import com.go.disney.disneycruise.di.video.EmptyCrashHelper;
import com.google.common.collect.ImmutableMap;
import com.squareup.otto.StickyEventBus;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.DispatchingAndroidInjector_Factory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Optional;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DaggerDclVideoPlayerComponent {
    private DaggerDclVideoPlayerComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private CommonsComponent commonsComponent;
        private DclVideoPlayerModule dclVideoPlayerModule;

        private Builder() {
        }

        public Builder dclVideoPlayerModule(DclVideoPlayerModule dclVideoPlayerModule) {
            this.dclVideoPlayerModule = (DclVideoPlayerModule) Preconditions.checkNotNull(dclVideoPlayerModule);
            return this;
        }

        public Builder commonsComponent(CommonsComponent commonsComponent) {
            this.commonsComponent = (CommonsComponent) Preconditions.checkNotNull(commonsComponent);
            return this;
        }

        public DclVideoPlayerComponent build() {
            Preconditions.checkBuilderRequirement(this.dclVideoPlayerModule, DclVideoPlayerModule.class);
            Preconditions.checkBuilderRequirement(this.commonsComponent, CommonsComponent.class);
            return new DclVideoPlayerComponentImpl(this.dclVideoPlayerModule, this.commonsComponent);
        }
    }

    private static final class DclVideoPlayerComponentImpl implements DclVideoPlayerComponent {
        Provider<AppVersionUtils> appVersionUtilsProvider;
        Provider<CacheTTlConfigUtil> cacheTTlConfigUtilProvider;
        private final CommonsComponent commonsComponent;
        private final DclVideoPlayerComponentImpl dclVideoPlayerComponentImpl = this;
        private final DclVideoPlayerModule dclVideoPlayerModule;
        Provider<AnalyticsHelper> getAnalyticsHelperProvider;
        Provider<LiveConfigurations> liveConfigurationsProvider;
        Provider<Context> provideContextProvider;
        Provider<CoroutineDispatcher> provideCoroutineDispatcherProvider;
        Provider<DashboardRepository> provideDashboardRepository$dcl_commons_releaseProvider;
        Provider<EmptyCrashHelper> provideEmptyCrashHelperProvider;
        Provider<ExperienceRepository> provideExperienceRepository$dcl_commons_releaseProvider;
        Provider<FinderConfigurationRepository> provideFinderConfigurationRepository$dcl_commons_releaseProvider;
        Provider<Database> provideFinderDBProvider;
        Provider<GlueTextRepository> provideGlueTextRepository$dcl_commons_releaseProvider;
        Provider<ParkAppConfiguration> provideParkAppConfigurationProvider;
        Provider<VideoPlayerDelegate> providesVideoPlayerDelegate$dcl_commons_releaseProvider;
        Provider<SharedPreferenceUtilityWrapper> sharedPreferenceUtilityWrapperProvider;

        DclVideoPlayerComponentImpl(DclVideoPlayerModule dclVideoPlayerModule, CommonsComponent commonsComponent) {
            this.commonsComponent = commonsComponent;
            this.dclVideoPlayerModule = dclVideoPlayerModule;
            initialize(dclVideoPlayerModule, commonsComponent);
        }

        DispatchingAndroidInjector<Object> dispatchingAndroidInjectorOfObject() {
            return DispatchingAndroidInjector_Factory.newInstance(ImmutableMap.of(), ImmutableMap.of());
        }

        SecretConfig secretConfig() {
            DclVideoPlayerModule dclVideoPlayerModule = this.dclVideoPlayerModule;
            return DclVideoPlayerModule_ProvideSecretConfigFactory.provideSecretConfig(dclVideoPlayerModule, DclVideoPlayerModule_ProvideContextFactory.provideContext(dclVideoPlayerModule));
        }

        GlueTextUtil glueTextUtil() {
            return new GlueTextUtil((LiveConfigurations) this.liveConfigurationsProvider.get(), (CrashHelper) Preconditions.checkNotNullFromComponent(this.commonsComponent.getCrashHelper()));
        }

        private void initialize(DclVideoPlayerModule dclVideoPlayerModule, CommonsComponent commonsComponent) {
            this.providesVideoPlayerDelegate$dcl_commons_releaseProvider = DoubleCheck.provider(DclVideoPlayerModule_ProvidesVideoPlayerDelegate$dcl_commons_releaseFactory.create(dclVideoPlayerModule));
            this.provideContextProvider = DclVideoPlayerModule_ProvideContextFactory.create(dclVideoPlayerModule);
            Provider<EmptyCrashHelper> provider = DoubleCheck.provider(DclVideoPlayerModule_ProvideEmptyCrashHelperFactory.create(dclVideoPlayerModule));
            this.provideEmptyCrashHelperProvider = provider;
            DclVideoPlayerModule_ProvideFinderDBFactory dclVideoPlayerModule_ProvideFinderDBFactoryCreate = DclVideoPlayerModule_ProvideFinderDBFactory.create(dclVideoPlayerModule, this.provideContextProvider, provider);
            this.provideFinderDBProvider = dclVideoPlayerModule_ProvideFinderDBFactoryCreate;
            this.provideExperienceRepository$dcl_commons_releaseProvider = DoubleCheck.provider(DclVideoPlayerModule_ProvideExperienceRepository$dcl_commons_releaseFactory.create(dclVideoPlayerModule, dclVideoPlayerModule_ProvideFinderDBFactoryCreate));
            this.provideFinderConfigurationRepository$dcl_commons_releaseProvider = DoubleCheck.provider(DclVideoPlayerModule_ProvideFinderConfigurationRepository$dcl_commons_releaseFactory.create(dclVideoPlayerModule, this.provideFinderDBProvider));
            this.provideGlueTextRepository$dcl_commons_releaseProvider = DoubleCheck.provider(DclVideoPlayerModule_ProvideGlueTextRepository$dcl_commons_releaseFactory.create(dclVideoPlayerModule, this.provideFinderDBProvider));
            DclVideoPlayerModule_ProvideParkAppConfigurationFactory dclVideoPlayerModule_ProvideParkAppConfigurationFactoryCreate = DclVideoPlayerModule_ProvideParkAppConfigurationFactory.create(dclVideoPlayerModule);
            this.provideParkAppConfigurationProvider = dclVideoPlayerModule_ProvideParkAppConfigurationFactoryCreate;
            AppVersionUtils_Factory appVersionUtils_FactoryCreate = AppVersionUtils_Factory.create(dclVideoPlayerModule_ProvideParkAppConfigurationFactoryCreate);
            this.appVersionUtilsProvider = appVersionUtils_FactoryCreate;
            this.provideDashboardRepository$dcl_commons_releaseProvider = DoubleCheck.provider(DclVideoPlayerModule_ProvideDashboardRepository$dcl_commons_releaseFactory.create(dclVideoPlayerModule, this.provideFinderDBProvider, appVersionUtils_FactoryCreate));
            Provider<SharedPreferenceUtilityWrapper> provider2 = DoubleCheck.provider(SharedPreferenceUtilityWrapper_Factory.create());
            this.sharedPreferenceUtilityWrapperProvider = provider2;
            this.cacheTTlConfigUtilProvider = DoubleCheck.provider(CacheTTlConfigUtil_Factory.create(this.provideContextProvider, provider2));
            this.getAnalyticsHelperProvider = new GetAnalyticsHelperProvider(commonsComponent);
            DclVideoPlayerModule_ProvideCoroutineDispatcherFactory dclVideoPlayerModule_ProvideCoroutineDispatcherFactoryCreate = DclVideoPlayerModule_ProvideCoroutineDispatcherFactory.create(dclVideoPlayerModule);
            this.provideCoroutineDispatcherProvider = dclVideoPlayerModule_ProvideCoroutineDispatcherFactoryCreate;
            this.liveConfigurationsProvider = DoubleCheck.provider(LiveConfigurations_Factory.create(this.provideExperienceRepository$dcl_commons_releaseProvider, this.provideFinderConfigurationRepository$dcl_commons_releaseProvider, this.provideGlueTextRepository$dcl_commons_releaseProvider, this.provideDashboardRepository$dcl_commons_releaseProvider, this.appVersionUtilsProvider, this.cacheTTlConfigUtilProvider, this.getAnalyticsHelperProvider, this.provideContextProvider, dclVideoPlayerModule_ProvideCoroutineDispatcherFactoryCreate));
        }

        @Override // com.go.disney.disneycruise.di.components.DclVideoPlayerComponent
        public void inject(DclVideoPlayerActivity dclVideoPlayerActivity) {
            injectDclVideoPlayerActivity(dclVideoPlayerActivity);
        }

        private DclVideoPlayerActivity injectDclVideoPlayerActivity(DclVideoPlayerActivity dclVideoPlayerActivity) {
            BaseActivity_MembersInjector.injectBus(dclVideoPlayerActivity, (StickyEventBus) Preconditions.checkNotNullFromComponent(this.commonsComponent.getStickyEventBus()));
            BaseActivity_MembersInjector.injectAuthenticationManager(dclVideoPlayerActivity, (AuthenticationManager) Preconditions.checkNotNullFromComponent(this.commonsComponent.getAuthenticationManager()));
            BaseActivity_MembersInjector.injectNavigationListener(dclVideoPlayerActivity, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.commonsComponent.getNavigationListener()));
            BaseActivity_MembersInjector.injectAnalyticsHelper(dclVideoPlayerActivity, (AnalyticsHelper) Preconditions.checkNotNullFromComponent(this.commonsComponent.getAnalyticsHelper()));
            BaseActivity_MembersInjector.injectCrashHelper(dclVideoPlayerActivity, (CrashHelper) Preconditions.checkNotNullFromComponent(this.commonsComponent.getCrashHelper()));
            BaseActivity_MembersInjector.injectAdobeNotificationTrackingHelper(dclVideoPlayerActivity, (AdobeNotificationTrackingHelper) Preconditions.checkNotNullFromComponent(this.commonsComponent.getAdobeNotificationTrackingHelper()));
            BaseActivity_MembersInjector.injectAndroidInjector(dclVideoPlayerActivity, dispatchingAndroidInjectorOfObject());
            BaseActivity_MembersInjector.injectScreenReporter(dclVideoPlayerActivity, (Optional) Preconditions.checkNotNullFromComponent(this.commonsComponent.getScreenReporter()));
            BaseActivity_MembersInjector.injectScreenReporterLifecycleObserver(dclVideoPlayerActivity, (ScreenReporterLifecycleObserver) Preconditions.checkNotNullFromComponent(this.commonsComponent.getScreenReporterLifecycleObserver()));
            BaseActivity_MembersInjector.injectSecretConfig(dclVideoPlayerActivity, secretConfig());
            VideoPlayerActivity_MembersInjector.injectReachabilityMonitor(dclVideoPlayerActivity, (ReachabilityMonitor) Preconditions.checkNotNullFromComponent(this.commonsComponent.getReachabilityMonitor()));
            VideoPlayerActivity_MembersInjector.injectVideoPlayerDelegate(dclVideoPlayerActivity, (VideoPlayerDelegate) this.providesVideoPlayerDelegate$dcl_commons_releaseProvider.get());
            VideoPlayerActivity_MembersInjector.injectExperienceRepository(dclVideoPlayerActivity, (ExperienceRepository) this.provideExperienceRepository$dcl_commons_releaseProvider.get());
            VideoPlayerActivity_MembersInjector.injectGlueTextUtil(dclVideoPlayerActivity, glueTextUtil());
            return dclVideoPlayerActivity;
        }

        private static final class GetAnalyticsHelperProvider implements Provider<AnalyticsHelper> {
            private final CommonsComponent commonsComponent;

            GetAnalyticsHelperProvider(CommonsComponent commonsComponent) {
                this.commonsComponent = commonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public AnalyticsHelper m1114get() {
                return (AnalyticsHelper) Preconditions.checkNotNullFromComponent(this.commonsComponent.getAnalyticsHelper());
            }
        }
    }
}
