package com.disney.wdpro.profile_ui.di;

import android.content.Context;
import com.disney.wdpro.profile_ui.lightbox.LightBoxSession;
import com.disney.wdpro.profile_ui.utils.ProfileOneIdNewRelicLogger;
import com.disney.wdpro.service.model.ProfileEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ProfileUIModule_ProvideLightBoxSessionFactory implements Factory<LightBoxSession> {
    private final Provider<Context> contextProvider;
    private final ProfileUIModule module;
    private final Provider<ProfileEnvironment> profileEnvironmentProvider;
    private final Provider<ProfileOneIdNewRelicLogger> profileOneIdNewRelicLoggerProvider;

    public ProfileUIModule_ProvideLightBoxSessionFactory(ProfileUIModule profileUIModule, Provider<Context> provider, Provider<ProfileEnvironment> provider2, Provider<ProfileOneIdNewRelicLogger> provider3) {
        this.module = profileUIModule;
        this.contextProvider = provider;
        this.profileEnvironmentProvider = provider2;
        this.profileOneIdNewRelicLoggerProvider = provider3;
    }

    @Override // javax.inject.Provider
    public LightBoxSession get() {
        return provideLightBoxSession(this.module, this.contextProvider.get(), this.profileEnvironmentProvider.get(), this.profileOneIdNewRelicLoggerProvider.get());
    }

    public static ProfileUIModule_ProvideLightBoxSessionFactory create(ProfileUIModule profileUIModule, Provider<Context> provider, Provider<ProfileEnvironment> provider2, Provider<ProfileOneIdNewRelicLogger> provider3) {
        return new ProfileUIModule_ProvideLightBoxSessionFactory(profileUIModule, provider, provider2, provider3);
    }

    public static LightBoxSession provideLightBoxSession(ProfileUIModule profileUIModule, Context context, ProfileEnvironment profileEnvironment, ProfileOneIdNewRelicLogger profileOneIdNewRelicLogger) {
        return (LightBoxSession) Preconditions.checkNotNullFromProvides(profileUIModule.provideLightBoxSession(context, profileEnvironment, profileOneIdNewRelicLogger));
    }
}
