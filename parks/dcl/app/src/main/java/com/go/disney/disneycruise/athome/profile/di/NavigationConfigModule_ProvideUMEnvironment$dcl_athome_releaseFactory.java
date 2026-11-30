package com.go.disney.disneycruise.athome.profile.di;

import android.app.Application;
import com.go.disney.disneycruise.athome.profile.settings.Settings;
import com.go.disney.disneycruise.athome.um.UmEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class NavigationConfigModule_ProvideUMEnvironment$dcl_athome_releaseFactory implements Factory<UmEnvironment> {
    private final Provider<Application> contextProvider;
    private final Provider<Settings> settingsProvider;

    private NavigationConfigModule_ProvideUMEnvironment$dcl_athome_releaseFactory(Provider<Settings> settingsProvider, Provider<Application> contextProvider) {
        this.settingsProvider = settingsProvider;
        this.contextProvider = contextProvider;
    }

    @Override // javax.inject.Provider
    public UmEnvironment get() {
        return provideUMEnvironment$dcl_athome_release(this.settingsProvider.get(), this.contextProvider.get());
    }

    public static NavigationConfigModule_ProvideUMEnvironment$dcl_athome_releaseFactory create(Provider<Settings> settingsProvider, Provider<Application> contextProvider) {
        return new NavigationConfigModule_ProvideUMEnvironment$dcl_athome_releaseFactory(settingsProvider, contextProvider);
    }

    public static UmEnvironment provideUMEnvironment$dcl_athome_release(Settings settings, Application context) {
        return (UmEnvironment) Preconditions.checkNotNullFromProvides(NavigationConfigModule.provideUMEnvironment$dcl_athome_release(settings, context));
    }
}
