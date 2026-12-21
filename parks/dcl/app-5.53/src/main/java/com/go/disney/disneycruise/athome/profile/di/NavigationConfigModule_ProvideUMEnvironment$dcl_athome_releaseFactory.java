package com.go.disney.disneycruise.athome.profile.di;

import android.app.Application;
import com.go.disney.disneycruise.athome.profile.settings.Settings;
import com.go.disney.disneycruise.athome.um.UmEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class NavigationConfigModule_ProvideUMEnvironment$dcl_athome_releaseFactory implements Factory<UmEnvironment> {
    private final Provider<Application> contextProvider;
    private final Provider<Settings> settingsProvider;

    private NavigationConfigModule_ProvideUMEnvironment$dcl_athome_releaseFactory(Provider<Settings> settingsProvider, Provider<Application> contextProvider) {
        this.settingsProvider = settingsProvider;
        this.contextProvider = contextProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UmEnvironment m459get() {
        return provideUMEnvironment$dcl_athome_release((Settings) this.settingsProvider.get(), (Application) this.contextProvider.get());
    }

    public static NavigationConfigModule_ProvideUMEnvironment$dcl_athome_releaseFactory create(Provider<Settings> settingsProvider, Provider<Application> contextProvider) {
        return new NavigationConfigModule_ProvideUMEnvironment$dcl_athome_releaseFactory(settingsProvider, contextProvider);
    }

    public static UmEnvironment provideUMEnvironment$dcl_athome_release(Settings settings, Application context) {
        return (UmEnvironment) Preconditions.checkNotNullFromProvides(NavigationConfigModule.provideUMEnvironment$dcl_athome_release(settings, context));
    }
}
