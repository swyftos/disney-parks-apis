package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.authentication.UserDataStorage;
import com.disney.wdpro.midichlorian.InvocationCache;
import com.disney.wdpro.profile_ui.authentication.OAuthNotifier;
import com.disney.wdpro.profile_ui.lightbox.LightBoxSession;
import com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager;
import com.disney.wdpro.profile_ui.model.AffiliationsCache;
import com.disney.wdpro.profile_ui.utils.ProfileNewRelicLogger;
import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ProfileUIModule_ProvideLightBoxSessionManagerFactory implements Factory<LightBoxSessionManager> {
    private final Provider<AffiliationsCache> affiliationsCacheProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<InvocationCache> invocationCacheProvider;
    private final Provider<LightBoxSession> lightBoxSessionProvider;
    private final ProfileUIModule module;
    private final Provider<OAuthNotifier> oAuthNotifierProvider;
    private final Provider<ProfileNewRelicLogger> profileNewRelicLoggerProvider;
    private final Provider<UserDataStorage> userDataStorageProvider;

    public ProfileUIModule_ProvideLightBoxSessionManagerFactory(ProfileUIModule profileUIModule, Provider<LightBoxSession> provider, Provider<AuthenticationManager> provider2, Provider<StickyEventBus> provider3, Provider<OAuthNotifier> provider4, Provider<AffiliationsCache> provider5, Provider<InvocationCache> provider6, Provider<UserDataStorage> provider7, Provider<AnalyticsHelper> provider8, Provider<ProfileNewRelicLogger> provider9) {
        this.module = profileUIModule;
        this.lightBoxSessionProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.busProvider = provider3;
        this.oAuthNotifierProvider = provider4;
        this.affiliationsCacheProvider = provider5;
        this.invocationCacheProvider = provider6;
        this.userDataStorageProvider = provider7;
        this.analyticsHelperProvider = provider8;
        this.profileNewRelicLoggerProvider = provider9;
    }

    @Override // javax.inject.Provider
    public LightBoxSessionManager get() {
        return provideLightBoxSessionManager(this.module, this.lightBoxSessionProvider.get(), this.authenticationManagerProvider.get(), this.busProvider.get(), this.oAuthNotifierProvider.get(), this.affiliationsCacheProvider.get(), this.invocationCacheProvider.get(), this.userDataStorageProvider.get(), this.analyticsHelperProvider.get(), this.profileNewRelicLoggerProvider.get());
    }

    public static ProfileUIModule_ProvideLightBoxSessionManagerFactory create(ProfileUIModule profileUIModule, Provider<LightBoxSession> provider, Provider<AuthenticationManager> provider2, Provider<StickyEventBus> provider3, Provider<OAuthNotifier> provider4, Provider<AffiliationsCache> provider5, Provider<InvocationCache> provider6, Provider<UserDataStorage> provider7, Provider<AnalyticsHelper> provider8, Provider<ProfileNewRelicLogger> provider9) {
        return new ProfileUIModule_ProvideLightBoxSessionManagerFactory(profileUIModule, provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static LightBoxSessionManager provideLightBoxSessionManager(ProfileUIModule profileUIModule, LightBoxSession lightBoxSession, AuthenticationManager authenticationManager, StickyEventBus stickyEventBus, OAuthNotifier oAuthNotifier, AffiliationsCache affiliationsCache, InvocationCache invocationCache, UserDataStorage userDataStorage, AnalyticsHelper analyticsHelper, ProfileNewRelicLogger profileNewRelicLogger) {
        return (LightBoxSessionManager) Preconditions.checkNotNullFromProvides(profileUIModule.provideLightBoxSessionManager(lightBoxSession, authenticationManager, stickyEventBus, oAuthNotifier, affiliationsCache, invocationCache, userDataStorage, analyticsHelper, profileNewRelicLogger));
    }
}
