package com.disney.cruise.disneycruise.menu.di;

import com.disney.cruise.disneycruise.repositories.MenuLearnMoreRepository;
import com.disney.cruise.disneycruise.viewmodels.MenuLearnMoreViewModelFactory;
import com.go.disney.disneycruise.navigation.DclRouter;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MenuModule_ProvideMenuLearnMoreViewModelFactoryFactory implements Factory<MenuLearnMoreViewModelFactory> {
    private final Provider<DclRouter> dclRouterProvider;
    private final MenuModule module;
    private final Provider<MenuLearnMoreRepository> repositoryProvider;
    private final Provider<ResourceProvider> resourceProvider;

    private MenuModule_ProvideMenuLearnMoreViewModelFactoryFactory(MenuModule module, Provider<ResourceProvider> resourceProvider, Provider<DclRouter> dclRouterProvider, Provider<MenuLearnMoreRepository> repositoryProvider) {
        this.module = module;
        this.resourceProvider = resourceProvider;
        this.dclRouterProvider = dclRouterProvider;
        this.repositoryProvider = repositoryProvider;
    }

    @Override // javax.inject.Provider
    public MenuLearnMoreViewModelFactory get() {
        return provideMenuLearnMoreViewModelFactory(this.module, this.resourceProvider.get(), this.dclRouterProvider.get(), this.repositoryProvider.get());
    }

    public static MenuModule_ProvideMenuLearnMoreViewModelFactoryFactory create(MenuModule module, Provider<ResourceProvider> resourceProvider, Provider<DclRouter> dclRouterProvider, Provider<MenuLearnMoreRepository> repositoryProvider) {
        return new MenuModule_ProvideMenuLearnMoreViewModelFactoryFactory(module, resourceProvider, dclRouterProvider, repositoryProvider);
    }

    public static MenuLearnMoreViewModelFactory provideMenuLearnMoreViewModelFactory(MenuModule instance, ResourceProvider resourceProvider, DclRouter dclRouter, MenuLearnMoreRepository repository) {
        return (MenuLearnMoreViewModelFactory) Preconditions.checkNotNullFromProvides(instance.provideMenuLearnMoreViewModelFactory(resourceProvider, dclRouter, repository));
    }
}
