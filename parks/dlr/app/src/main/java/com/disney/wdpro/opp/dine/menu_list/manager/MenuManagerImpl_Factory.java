package com.disney.wdpro.opp.dine.menu_list.manager;

import com.disney.wdpro.opp.dine.menu_list.services.MenuApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MenuManagerImpl_Factory implements e<MenuManagerImpl> {
    private final j<MenuApiClient> menuApiClientProvider;

    private MenuManagerImpl_Factory(j<MenuApiClient> jVar) {
        this.menuApiClientProvider = jVar;
    }

    public static MenuManagerImpl_Factory create(j<MenuApiClient> jVar) {
        return new MenuManagerImpl_Factory(jVar);
    }

    public static MenuManagerImpl newInstance(MenuApiClient menuApiClient) {
        return new MenuManagerImpl(menuApiClient);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MenuManagerImpl m1289get() {
        return newInstance((MenuApiClient) this.menuApiClientProvider.get());
    }
}
