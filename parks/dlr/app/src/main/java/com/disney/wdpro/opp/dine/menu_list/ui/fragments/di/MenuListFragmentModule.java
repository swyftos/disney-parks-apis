package com.disney.wdpro.opp.dine.menu_list.ui.fragments.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.opp.dine.menu_list.manager.MenuManager;
import com.disney.wdpro.opp.dine.menu_list.manager.MenuManagerImpl;
import com.disney.wdpro.opp.dine.menu_list.services.MenuApiClient;
import com.disney.wdpro.opp.dine.menu_list.services.MenuApiClientImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/menu_list/ui/fragments/di/MenuListFragmentModule;", "", "<init>", "()V", "provideMenuApi", "Lcom/disney/wdpro/opp/dine/menu_list/services/MenuApiClient;", "proxyFactory", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "menuApiClientImpl", "Lcom/disney/wdpro/opp/dine/menu_list/services/MenuApiClientImpl;", "provideMenuManager", "Lcom/disney/wdpro/opp/dine/menu_list/manager/MenuManager;", "menuManagerImpl", "Lcom/disney/wdpro/opp/dine/menu_list/manager/MenuManagerImpl;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MenuListFragmentModule {
    public static final int $stable = 0;

    @NotNull
    public final MenuApiClient provideMenuApi(@NotNull ProxyFactory proxyFactory, @NotNull MenuApiClientImpl menuApiClientImpl) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(menuApiClientImpl, "menuApiClientImpl");
        Object objCreateProxy = proxyFactory.createProxy(menuApiClientImpl);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (MenuApiClient) objCreateProxy;
    }

    @NotNull
    public final MenuManager provideMenuManager(@NotNull ProxyFactory proxyFactory, @NotNull MenuManagerImpl menuManagerImpl) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(menuManagerImpl, "menuManagerImpl");
        Object objCreateProxy = proxyFactory.createProxy(menuManagerImpl);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (MenuManager) objCreateProxy;
    }
}
