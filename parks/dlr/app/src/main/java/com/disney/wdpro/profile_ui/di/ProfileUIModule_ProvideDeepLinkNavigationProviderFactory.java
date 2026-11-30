package com.disney.wdpro.profile_ui.di;

import android.content.Context;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ProfileUIModule_ProvideDeepLinkNavigationProviderFactory implements e<ProfileDeepLinkNavigationProvider> {
    private final j<Context> contextProvider;
    private final ProfileUIModule module;
    private final j<ProfileConfiguration> profileConfigurationProvider;

    private ProfileUIModule_ProvideDeepLinkNavigationProviderFactory(ProfileUIModule profileUIModule, j<Context> jVar, j<ProfileConfiguration> jVar2) {
        this.module = profileUIModule;
        this.contextProvider = jVar;
        this.profileConfigurationProvider = jVar2;
    }

    public static ProfileUIModule_ProvideDeepLinkNavigationProviderFactory create(ProfileUIModule profileUIModule, j<Context> jVar, j<ProfileConfiguration> jVar2) {
        return new ProfileUIModule_ProvideDeepLinkNavigationProviderFactory(profileUIModule, jVar, jVar2);
    }

    public static ProfileDeepLinkNavigationProvider provideDeepLinkNavigationProvider(ProfileUIModule profileUIModule, Context context, ProfileConfiguration profileConfiguration) {
        return (ProfileDeepLinkNavigationProvider) i.e(profileUIModule.provideDeepLinkNavigationProvider(context, profileConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProfileDeepLinkNavigationProvider m509get() {
        return provideDeepLinkNavigationProvider(this.module, (Context) this.contextProvider.get(), (ProfileConfiguration) this.profileConfigurationProvider.get());
    }
}
