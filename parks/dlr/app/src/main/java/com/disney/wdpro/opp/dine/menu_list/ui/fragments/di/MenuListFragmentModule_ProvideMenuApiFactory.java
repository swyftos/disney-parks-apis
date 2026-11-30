package com.disney.wdpro.opp.dine.menu_list.ui.fragments.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.opp.dine.menu_list.services.MenuApiClient;
import com.disney.wdpro.opp.dine.menu_list.services.MenuApiClientImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MenuListFragmentModule_ProvideMenuApiFactory implements e<MenuApiClient> {
    private final j<MenuApiClientImpl> menuApiClientImplProvider;
    private final MenuListFragmentModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private MenuListFragmentModule_ProvideMenuApiFactory(MenuListFragmentModule menuListFragmentModule, j<ProxyFactory> jVar, j<MenuApiClientImpl> jVar2) {
        this.module = menuListFragmentModule;
        this.proxyFactoryProvider = jVar;
        this.menuApiClientImplProvider = jVar2;
    }

    public static MenuListFragmentModule_ProvideMenuApiFactory create(MenuListFragmentModule menuListFragmentModule, j<ProxyFactory> jVar, j<MenuApiClientImpl> jVar2) {
        return new MenuListFragmentModule_ProvideMenuApiFactory(menuListFragmentModule, jVar, jVar2);
    }

    public static MenuApiClient provideMenuApi(MenuListFragmentModule menuListFragmentModule, ProxyFactory proxyFactory, MenuApiClientImpl menuApiClientImpl) {
        return (MenuApiClient) i.e(menuListFragmentModule.provideMenuApi(proxyFactory, menuApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MenuApiClient m1291get() {
        return provideMenuApi(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (MenuApiClientImpl) this.menuApiClientImplProvider.get());
    }
}
