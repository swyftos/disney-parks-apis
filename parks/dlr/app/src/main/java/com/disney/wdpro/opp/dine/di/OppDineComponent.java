package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.opp.dine.activity.di.OppDineActivitySubcomponent;
import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.menu_list.ui.activities.di.MenuListDinningActivitySubcomponent;
import com.disney.wdpro.opp.dine.mvvm.home.data.db.dao.HomeScreenDao;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.di.MobileOrderHomeActivitySubcomponent;
import com.disney.wdpro.opp.dine.mvvm.restaurant.di.MobileOrderFinderDetailsActivitySubcomponent;
import com.disney.wdpro.opp.dine.mvvm.router.presentation.di.MobileOrderRouterActivitySubcomponent;
import com.disney.wdpro.opp.dine.mvvm.warning.di.MobileOrderAlcoholWarningActivitySubcomponent;
import com.disney.wdpro.opp.dine.mvvm.web_dining_menu.di.MobileOrderDiningMenuHybridActivitySubcomponent;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public interface OppDineComponent {
    HomeScreenDao getHomeScreenDao();

    OppConfiguration getOppConfiguration();

    MobileOrderHomeActivitySubcomponent.Builder mobileOderHomeActivitySubComponent();

    MobileOrderAlcoholWarningActivitySubcomponent.Builder mobileOrderAlcoholWarningActivitySubComponent();

    MobileOrderDiningMenuHybridActivitySubcomponent.Builder mobileOrderDiningMenuHybridActivitySubComponent();

    MobileOrderFinderDetailsActivitySubcomponent.Builder mobileOrderFinderDetailsActivitySubcomponent();

    MenuListDinningActivitySubcomponent.Builder mobileOrderMenuListActivitySubComponent();

    MobileOrderRouterActivitySubcomponent.Builder mobileOrderRouterActivitySubcomponent();

    OppDineActivitySubcomponent.Builder oppDineActivitySubcomponent();
}
