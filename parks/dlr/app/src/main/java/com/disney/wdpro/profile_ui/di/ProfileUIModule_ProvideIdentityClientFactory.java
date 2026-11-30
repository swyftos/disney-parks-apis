package com.disney.wdpro.profile_ui.di;

import android.content.Context;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.identity.IdentityClient;
import com.disney.wdpro.profile_ui.utils.ProfileIdentityNewRelicLogger;
import com.disney.wdpro.service.business.AgeBandManager;
import com.disney.wdpro.service.model.ProfileEnvironment;
import kotlinx.coroutines.l0;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ProfileUIModule_ProvideIdentityClientFactory implements e<IdentityClient> {
    private final j<AgeBandManager> ageBandManagerProvider;
    private final j<Context> contextProvider;
    private final j<l0> coroutineDispatcherProvider;
    private final j<com.disney.wdpro.commons.i18n.a> disneyLocaleProvider;
    private final ProfileUIModule module;
    private final j<ProfileConfiguration> profileConfigurationProvider;
    private final j<ProfileEnvironment> profileEnvironmentProvider;
    private final j<ProfileIdentityNewRelicLogger> profileIdentityNewRelicLoggerProvider;

    private ProfileUIModule_ProvideIdentityClientFactory(ProfileUIModule profileUIModule, j<ProfileConfiguration> jVar, j<Context> jVar2, j<com.disney.wdpro.commons.i18n.a> jVar3, j<ProfileEnvironment> jVar4, j<ProfileIdentityNewRelicLogger> jVar5, j<AgeBandManager> jVar6, j<l0> jVar7) {
        this.module = profileUIModule;
        this.profileConfigurationProvider = jVar;
        this.contextProvider = jVar2;
        this.disneyLocaleProvider = jVar3;
        this.profileEnvironmentProvider = jVar4;
        this.profileIdentityNewRelicLoggerProvider = jVar5;
        this.ageBandManagerProvider = jVar6;
        this.coroutineDispatcherProvider = jVar7;
    }

    public static ProfileUIModule_ProvideIdentityClientFactory create(ProfileUIModule profileUIModule, j<ProfileConfiguration> jVar, j<Context> jVar2, j<com.disney.wdpro.commons.i18n.a> jVar3, j<ProfileEnvironment> jVar4, j<ProfileIdentityNewRelicLogger> jVar5, j<AgeBandManager> jVar6, j<l0> jVar7) {
        return new ProfileUIModule_ProvideIdentityClientFactory(profileUIModule, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static IdentityClient provideIdentityClient(ProfileUIModule profileUIModule, ProfileConfiguration profileConfiguration, Context context, com.disney.wdpro.commons.i18n.a aVar, ProfileEnvironment profileEnvironment, ProfileIdentityNewRelicLogger profileIdentityNewRelicLogger, AgeBandManager ageBandManager, l0 l0Var) {
        return (IdentityClient) i.e(profileUIModule.provideIdentityClient(profileConfiguration, context, aVar, profileEnvironment, profileIdentityNewRelicLogger, ageBandManager, l0Var));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public IdentityClient m510get() {
        return provideIdentityClient(this.module, (ProfileConfiguration) this.profileConfigurationProvider.get(), (Context) this.contextProvider.get(), (com.disney.wdpro.commons.i18n.a) this.disneyLocaleProvider.get(), (ProfileEnvironment) this.profileEnvironmentProvider.get(), (ProfileIdentityNewRelicLogger) this.profileIdentityNewRelicLoggerProvider.get(), (AgeBandManager) this.ageBandManagerProvider.get(), (l0) this.coroutineDispatcherProvider.get());
    }
}
