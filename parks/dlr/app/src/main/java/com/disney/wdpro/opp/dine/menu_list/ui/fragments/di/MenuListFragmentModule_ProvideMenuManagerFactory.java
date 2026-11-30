package com.disney.wdpro.opp.dine.menu_list.ui.fragments.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.opp.dine.menu_list.manager.MenuManager;
import com.disney.wdpro.opp.dine.menu_list.manager.MenuManagerImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MenuListFragmentModule_ProvideMenuManagerFactory implements e<MenuManager> {
    private final j<MenuManagerImpl> menuManagerImplProvider;
    private final MenuListFragmentModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private MenuListFragmentModule_ProvideMenuManagerFactory(MenuListFragmentModule menuListFragmentModule, j<ProxyFactory> jVar, j<MenuManagerImpl> jVar2) {
        this.module = menuListFragmentModule;
        this.proxyFactoryProvider = jVar;
        this.menuManagerImplProvider = jVar2;
    }

    public static MenuListFragmentModule_ProvideMenuManagerFactory create(MenuListFragmentModule menuListFragmentModule, j<ProxyFactory> jVar, j<MenuManagerImpl> jVar2) {
        return new MenuListFragmentModule_ProvideMenuManagerFactory(menuListFragmentModule, jVar, jVar2);
    }

    public static MenuManager provideMenuManager(MenuListFragmentModule menuListFragmentModule, ProxyFactory proxyFactory, MenuManagerImpl menuManagerImpl) {
        return (MenuManager) i.e(menuListFragmentModule.provideMenuManager(proxyFactory, menuManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MenuManager m1292get() {
        return provideMenuManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (MenuManagerImpl) this.menuManagerImplProvider.get());
    }
}
