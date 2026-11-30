package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.utils.ProfileNewRelicLogger;
import com.disney.wdpro.service.model.ProfileEnvironment;
import dl0.e;
import dl0.i;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class ProfileUIModule_ProvideProfileNewRelicLoggerFactory implements e<ProfileNewRelicLogger> {
    private final j<n> crashHelperProvider;
    private final ProfileUIModule module;
    private final j<ProfileEnvironment> profileEnvironmentProvider;

    private ProfileUIModule_ProvideProfileNewRelicLoggerFactory(ProfileUIModule profileUIModule, j<n> jVar, j<ProfileEnvironment> jVar2) {
        this.module = profileUIModule;
        this.crashHelperProvider = jVar;
        this.profileEnvironmentProvider = jVar2;
    }

    public static ProfileUIModule_ProvideProfileNewRelicLoggerFactory create(ProfileUIModule profileUIModule, j<n> jVar, j<ProfileEnvironment> jVar2) {
        return new ProfileUIModule_ProvideProfileNewRelicLoggerFactory(profileUIModule, jVar, jVar2);
    }

    public static ProfileNewRelicLogger provideProfileNewRelicLogger(ProfileUIModule profileUIModule, n nVar, ProfileEnvironment profileEnvironment) {
        return (ProfileNewRelicLogger) i.e(profileUIModule.provideProfileNewRelicLogger(nVar, profileEnvironment));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProfileNewRelicLogger m31get() {
        return provideProfileNewRelicLogger(this.module, (n) this.crashHelperProvider.get(), (ProfileEnvironment) this.profileEnvironmentProvider.get());
    }
}
