package com.disney.cruise.disneycruise.menu.di;

import android.app.Application;
import com.go.disney.disneycruise.onboard.data.local.MenuDatabase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MenuModule_ProvideMenuDatabaseFactory implements Factory<MenuDatabase> {
    private final Provider<Application> applicationProvider;
    private final MenuModule module;

    private MenuModule_ProvideMenuDatabaseFactory(MenuModule module, Provider<Application> applicationProvider) {
        this.module = module;
        this.applicationProvider = applicationProvider;
    }

    @Override // javax.inject.Provider
    public MenuDatabase get() {
        return provideMenuDatabase(this.module, this.applicationProvider.get());
    }

    public static MenuModule_ProvideMenuDatabaseFactory create(MenuModule module, Provider<Application> applicationProvider) {
        return new MenuModule_ProvideMenuDatabaseFactory(module, applicationProvider);
    }

    public static MenuDatabase provideMenuDatabase(MenuModule instance, Application application) {
        return (MenuDatabase) Preconditions.checkNotNullFromProvides(instance.provideMenuDatabase(application));
    }
}
