package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.profile_ui.utils.ProfileIdentityNewRelicLogger;
import com.disney.wdpro.service.model.ProfileEnvironment;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ProfileUIModule_ProvideProfileIdentityNewRelicLoggerFactory implements e<ProfileIdentityNewRelicLogger> {
    private final j<o> crashHelperProvider;
    private final ProfileUIModule module;
    private final j<ProfileEnvironment> profileEnvironmentProvider;

    private ProfileUIModule_ProvideProfileIdentityNewRelicLoggerFactory(ProfileUIModule profileUIModule, j<o> jVar, j<ProfileEnvironment> jVar2) {
        this.module = profileUIModule;
        this.crashHelperProvider = jVar;
        this.profileEnvironmentProvider = jVar2;
    }

    public static ProfileUIModule_ProvideProfileIdentityNewRelicLoggerFactory create(ProfileUIModule profileUIModule, j<o> jVar, j<ProfileEnvironment> jVar2) {
        return new ProfileUIModule_ProvideProfileIdentityNewRelicLoggerFactory(profileUIModule, jVar, jVar2);
    }

    public static ProfileIdentityNewRelicLogger provideProfileIdentityNewRelicLogger(ProfileUIModule profileUIModule, o oVar, ProfileEnvironment profileEnvironment) {
        return (ProfileIdentityNewRelicLogger) i.e(profileUIModule.provideProfileIdentityNewRelicLogger(oVar, profileEnvironment));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProfileIdentityNewRelicLogger m514get() {
        return provideProfileIdentityNewRelicLogger(this.module, (o) this.crashHelperProvider.get(), (ProfileEnvironment) this.profileEnvironmentProvider.get());
    }
}
