package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.profile_ui.utils.ProfileNewRelicLogger;
import com.disney.wdpro.service.model.ProfileEnvironment;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ProfileUIModule_ProvideProfileNewRelicLoggerFactory implements e<ProfileNewRelicLogger> {
    private final j<o> crashHelperProvider;
    private final ProfileUIModule module;
    private final j<ProfileEnvironment> profileEnvironmentProvider;

    private ProfileUIModule_ProvideProfileNewRelicLoggerFactory(ProfileUIModule profileUIModule, j<o> jVar, j<ProfileEnvironment> jVar2) {
        this.module = profileUIModule;
        this.crashHelperProvider = jVar;
        this.profileEnvironmentProvider = jVar2;
    }

    public static ProfileUIModule_ProvideProfileNewRelicLoggerFactory create(ProfileUIModule profileUIModule, j<o> jVar, j<ProfileEnvironment> jVar2) {
        return new ProfileUIModule_ProvideProfileNewRelicLoggerFactory(profileUIModule, jVar, jVar2);
    }

    public static ProfileNewRelicLogger provideProfileNewRelicLogger(ProfileUIModule profileUIModule, o oVar, ProfileEnvironment profileEnvironment) {
        return (ProfileNewRelicLogger) i.e(profileUIModule.provideProfileNewRelicLogger(oVar, profileEnvironment));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProfileNewRelicLogger m517get() {
        return provideProfileNewRelicLogger(this.module, (o) this.crashHelperProvider.get(), (ProfileEnvironment) this.profileEnvironmentProvider.get());
    }
}
