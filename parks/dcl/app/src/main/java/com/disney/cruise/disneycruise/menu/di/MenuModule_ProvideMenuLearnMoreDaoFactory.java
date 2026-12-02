package com.disney.cruise.disneycruise.menu.di;

import com.go.disney.disneycruise.onboard.data.local.MenuDatabase;
import com.go.disney.disneycruise.onboard.data.menu.local.MenuLearnMoreDao;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class MenuModule_ProvideMenuLearnMoreDaoFactory implements Factory<MenuLearnMoreDao> {
    private final Provider<MenuDatabase> menuDatabaseProvider;
    private final MenuModule module;

    private MenuModule_ProvideMenuLearnMoreDaoFactory(MenuModule module, Provider<MenuDatabase> menuDatabaseProvider) {
        this.module = module;
        this.menuDatabaseProvider = menuDatabaseProvider;
    }

    @Override // javax.inject.Provider
    public MenuLearnMoreDao get() {
        return provideMenuLearnMoreDao(this.module, this.menuDatabaseProvider.get());
    }

    public static MenuModule_ProvideMenuLearnMoreDaoFactory create(MenuModule module, Provider<MenuDatabase> menuDatabaseProvider) {
        return new MenuModule_ProvideMenuLearnMoreDaoFactory(module, menuDatabaseProvider);
    }

    public static MenuLearnMoreDao provideMenuLearnMoreDao(MenuModule instance, MenuDatabase menuDatabase) {
        return (MenuLearnMoreDao) Preconditions.checkNotNullFromProvides(instance.provideMenuLearnMoreDao(menuDatabase));
    }
}
