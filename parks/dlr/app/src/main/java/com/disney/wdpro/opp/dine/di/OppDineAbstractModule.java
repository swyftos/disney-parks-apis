package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.opp.dine.activity.OppDineActivity;
import com.disney.wdpro.opp.dine.common.MyOrdersActivity;
import com.disney.wdpro.opp.dine.menu_list.ui.activities.MenuListDiningActivity;
import com.disney.wdpro.opp.dine.menu_list.ui.fragments.MenuListFragment;
import com.disney.wdpro.opp.dine.menu_list.ui.fragments.MenuListFragmentLanding;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.MobileOrderHomeActivity;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.mapwidget.MobileOrderHomeMapWidgetFragment;
import com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsActivity;
import com.disney.wdpro.opp.dine.mvvm.router.presentation.MobileOrderRouterActivity;
import com.disney.wdpro.opp.dine.mvvm.warning.presentation.MobileOrderAlcoholWarningActivity;
import com.disney.wdpro.opp.dine.mvvm.web_dining_menu.presentation.MobileOrderDiningMenuHybridActivity;
import com.disney.wdpro.opp.dine.review.OppDpayAnalyticsService;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\u0006\u001a\u00020\u0007H'J\b\u0010\b\u001a\u00020\tH'J\b\u0010\n\u001a\u00020\u000bH'J\b\u0010\f\u001a\u00020\rH'J\b\u0010\u000e\u001a\u00020\u000fH'J\b\u0010\u0010\u001a\u00020\u0011H'J\b\u0010\u0012\u001a\u00020\u0013H'J\b\u0010\u0014\u001a\u00020\u0015H'J\b\u0010\u0016\u001a\u00020\u0017H'J\b\u0010\u0018\u001a\u00020\u0019H'J\b\u0010\u001a\u001a\u00020\u001bH'¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/opp/dine/di/OppDineAbstractModule;", "", "<init>", "()V", "contributesOppDineActivity", "Lcom/disney/wdpro/opp/dine/activity/OppDineActivity;", "contributesMobileOrderHomeActivity", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/MobileOrderHomeActivity;", "contributesMyOrdersActivity", "Lcom/disney/wdpro/opp/dine/common/MyOrdersActivity;", "contributesMobileOrderFinderDetailsActivity", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsActivity;", "contributesMobileOrderDiningMenuHybridActivity", "Lcom/disney/wdpro/opp/dine/mvvm/web_dining_menu/presentation/MobileOrderDiningMenuHybridActivity;", "contributesMobileOrderRouterActivity", "Lcom/disney/wdpro/opp/dine/mvvm/router/presentation/MobileOrderRouterActivity;", "contributesAlcoholWarningActivity", "Lcom/disney/wdpro/opp/dine/mvvm/warning/presentation/MobileOrderAlcoholWarningActivity;", "contributesMenuListDiningActivity", "Lcom/disney/wdpro/opp/dine/menu_list/ui/activities/MenuListDiningActivity;", "contributesMobileOrderHomeMapWidgetFragment", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/mapwidget/MobileOrderHomeMapWidgetFragment;", "contributesMenuListFragmentLanding", "Lcom/disney/wdpro/opp/dine/menu_list/ui/fragments/MenuListFragmentLanding;", "contributesMenuListFragment", "Lcom/disney/wdpro/opp/dine/menu_list/ui/fragments/MenuListFragment;", "contributesOppDpayAnalyticsService", "Lcom/disney/wdpro/opp/dine/review/OppDpayAnalyticsService;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OppDineAbstractModule {
    public static final int $stable = 0;

    @NotNull
    public abstract MobileOrderAlcoholWarningActivity contributesAlcoholWarningActivity();

    @NotNull
    public abstract MenuListDiningActivity contributesMenuListDiningActivity();

    @NotNull
    public abstract MenuListFragment contributesMenuListFragment();

    @NotNull
    public abstract MenuListFragmentLanding contributesMenuListFragmentLanding();

    @NotNull
    public abstract MobileOrderDiningMenuHybridActivity contributesMobileOrderDiningMenuHybridActivity();

    @NotNull
    public abstract MobileOrderFinderDetailsActivity contributesMobileOrderFinderDetailsActivity();

    @NotNull
    public abstract MobileOrderHomeActivity contributesMobileOrderHomeActivity();

    @NotNull
    public abstract MobileOrderHomeMapWidgetFragment contributesMobileOrderHomeMapWidgetFragment();

    @NotNull
    public abstract MobileOrderRouterActivity contributesMobileOrderRouterActivity();

    @NotNull
    public abstract MyOrdersActivity contributesMyOrdersActivity();

    @NotNull
    public abstract OppDineActivity contributesOppDineActivity();

    @NotNull
    public abstract OppDpayAnalyticsService contributesOppDpayAnalyticsService();
}
