package com.disney.cruise.disneycruise.menu.di;

import com.disney.cruise.disneycruise.repositories.MenuLearnMoreRepository;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.data.menu.local.MenuLearnMoreDao;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MenuModule_ProvideMenuLearnMoreRepositoryFactory implements Factory<MenuLearnMoreRepository> {
    private final Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider;
    private final Provider<MenuLearnMoreDao> menuLearnMoreDaoProvider;
    private final MenuModule module;

    private MenuModule_ProvideMenuLearnMoreRepositoryFactory(MenuModule module, Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider, Provider<MenuLearnMoreDao> menuLearnMoreDaoProvider) {
        this.module = module;
        this.assemblyServiceApiClientProvider = assemblyServiceApiClientProvider;
        this.menuLearnMoreDaoProvider = menuLearnMoreDaoProvider;
    }

    @Override // javax.inject.Provider
    public MenuLearnMoreRepository get() {
        return provideMenuLearnMoreRepository(this.module, this.assemblyServiceApiClientProvider.get(), this.menuLearnMoreDaoProvider.get());
    }

    public static MenuModule_ProvideMenuLearnMoreRepositoryFactory create(MenuModule module, Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider, Provider<MenuLearnMoreDao> menuLearnMoreDaoProvider) {
        return new MenuModule_ProvideMenuLearnMoreRepositoryFactory(module, assemblyServiceApiClientProvider, menuLearnMoreDaoProvider);
    }

    public static MenuLearnMoreRepository provideMenuLearnMoreRepository(MenuModule instance, AssemblyServiceApiClient assemblyServiceApiClient, MenuLearnMoreDao menuLearnMoreDao) {
        return (MenuLearnMoreRepository) Preconditions.checkNotNullFromProvides(instance.provideMenuLearnMoreRepository(assemblyServiceApiClient, menuLearnMoreDao));
    }
}
