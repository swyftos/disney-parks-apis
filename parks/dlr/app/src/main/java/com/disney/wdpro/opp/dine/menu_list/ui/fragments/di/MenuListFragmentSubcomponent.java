package com.disney.wdpro.opp.dine.menu_list.ui.fragments.di;

import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.opp.dine.menu_list.manager.MenuManager;
import com.disney.wdpro.opp.dine.menu_list.ui.fragments.MenuListFragment;
import com.disney.wdpro.opp.dine.menu_list.ui.fragments.MenuListFragmentLanding;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0007H&¢\u0006\u0004\b\u0005\u0010\bJ\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/menu_list/ui/fragments/di/MenuListFragmentSubcomponent;", "", "Lcom/disney/wdpro/opp/dine/menu_list/ui/fragments/MenuListFragmentLanding;", "fragment", "", "inject", "(Lcom/disney/wdpro/opp/dine/menu_list/ui/fragments/MenuListFragmentLanding;)V", "Lcom/disney/wdpro/opp/dine/menu_list/ui/fragments/MenuListFragment;", "(Lcom/disney/wdpro/opp/dine/menu_list/ui/fragments/MenuListFragment;)V", "Lcom/disney/wdpro/commons/monitor/v;", "getReachabilityMonitor", "()Lcom/disney/wdpro/commons/monitor/v;", "Lcom/disney/wdpro/opp/dine/menu_list/manager/MenuManager;", "getMenuManager", "()Lcom/disney/wdpro/opp/dine/menu_list/manager/MenuManager;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MenuListFragmentSubcomponent {
    @NotNull
    MenuManager getMenuManager();

    @NotNull
    v getReachabilityMonitor();

    void inject(@NotNull MenuListFragment fragment);

    void inject(@NotNull MenuListFragmentLanding fragment);
}
