package com.disney.wdpro.opp.dine.activity.di;

import com.disney.wdpro.opp.dine.activity.OppDineActivityPresenter;
import com.disney.wdpro.opp.dine.atw.order_limit_reached.di.ArrivalWindowOrderLimitReachedModule;
import com.disney.wdpro.opp.dine.atw.order_limit_reached.di.ArrivalWindowOrderLimitReachedSubComponent;
import com.disney.wdpro.opp.dine.cart_loader.di.CartLoaderModule;
import com.disney.wdpro.opp.dine.cart_loader.di.CartLoaderSubComponent;
import com.disney.wdpro.opp.dine.dine_plan_options.di.DinePlanOptionsModule;
import com.disney.wdpro.opp.dine.dine_plan_options.di.DinePlanOptionsSubComponent;
import com.disney.wdpro.opp.dine.launcher.di.BuyFlowLauncherModule;
import com.disney.wdpro.opp.dine.launcher.di.BuyFlowLauncherSubComponent;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.di.MobileOrderArrivalWindowErrorModule;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.di.MobileOrderArrivalWindowErrorSubComponent;
import com.disney.wdpro.opp.dine.mvvm.balance.di.MobileOrderDinePlanBalanceComponent;
import com.disney.wdpro.opp.dine.mvvm.balance.di.MobileOrderDinePlanBalanceModule;
import com.disney.wdpro.opp.dine.mvvm.cart.presentation.di.MobileOrderCartFragmentModule;
import com.disney.wdpro.opp.dine.mvvm.cart.presentation.di.MobileOrderCartFragmentSubComponent;
import com.disney.wdpro.opp.dine.mvvm.change_arrival_window.di.MobileOrderChangeArrivalWindowModule;
import com.disney.wdpro.opp.dine.mvvm.change_arrival_window.di.MobileOrderChangeArrivalWindowSubcomponent;
import com.disney.wdpro.opp.dine.mvvm.core.navigation.NavigationProvider;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.di.MobileOrderDinePlanCartFragmentModule;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.di.MobileOrderDinePlanCartFragmentSubComponent;
import com.disney.wdpro.opp.dine.mvvm.learn_more.di.SipAndSavorLearnMoreModule;
import com.disney.wdpro.opp.dine.mvvm.learn_more.di.SipAndSavorLearnMoreSubComponent;
import com.disney.wdpro.opp.dine.mvvm.menu.di.MobileOrderMenuModule;
import com.disney.wdpro.opp.dine.mvvm.menu.di.MobileOrderMenuSubComponent;
import com.disney.wdpro.opp.dine.mvvm.menu.di.MobileOrderSubMenuModule;
import com.disney.wdpro.opp.dine.mvvm.menu.di.MobileOrderSubMenuSubComponent;
import com.disney.wdpro.opp.dine.mvvm.my_orders.di.MobileOrderMyOrdersFragmentModule;
import com.disney.wdpro.opp.dine.mvvm.my_orders.di.MobileOrderMyOrdersFragmentSubcomponent;
import com.disney.wdpro.opp.dine.mvvm.offers.di.MobileOrderOfferDetailsModule;
import com.disney.wdpro.opp.dine.mvvm.offers.di.MobileOrderOfferDetailsSubComponent;
import com.disney.wdpro.opp.dine.mvvm.product.di.MobileOrderProductModule;
import com.disney.wdpro.opp.dine.mvvm.product.di.MobileOrderProductSubComponent;
import com.disney.wdpro.opp.dine.mvvm.promo.di.MobileOrderPromotionsModule;
import com.disney.wdpro.opp.dine.mvvm.promo.di.MobileOrderPromotionsSubComponent;
import com.disney.wdpro.opp.dine.mvvm.timeup.di.MobileOrderTimeUpFragmentModule;
import com.disney.wdpro.opp.dine.mvvm.timeup.di.MobileOrderTimeUpFragmentSubComponent;
import com.disney.wdpro.opp.dine.mvvm.wasabi.di.WasabiFoodPodOrderDetailModule;
import com.disney.wdpro.opp.dine.mvvm.wasabi.di.WasabiFoodPodOrderDetailSubComponent;
import com.disney.wdpro.opp.dine.mvvm.webpage.di.MobileOrderWebPageModule;
import com.disney.wdpro.opp.dine.mvvm.webpage.di.MobileOrderWebPageSubcomponent;
import com.disney.wdpro.opp.dine.order.details.di.OrderDetailModule;
import com.disney.wdpro.opp.dine.order.details.di.OrderDetailSubComponent;
import com.disney.wdpro.opp.dine.review.OppDpayAnalyticsService;
import com.disney.wdpro.opp.dine.review.di.RestaurantClosedErrorModule;
import com.disney.wdpro.opp.dine.review.di.RestaurantClosedErrorSubComponent;
import com.disney.wdpro.opp.dine.review.di.ReviewAndPurchaseModule;
import com.disney.wdpro.opp.dine.review.di.ReviewAndPurchaseSubComponent;
import com.disney.wdpro.opp.dine.ui.arrival_window.error_state.di.ArrivalWindowErrorStateModule;
import com.disney.wdpro.opp.dine.ui.arrival_window.error_state.di.ArrivalWindowErrorStateSubComponent;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public interface OppDineActivitySubcomponent {

    public interface Builder {
        OppDineActivitySubcomponent build();

        Builder navigationProvider(NavigationProvider navigationProvider);
    }

    OppDpayAnalyticsService getDpayAnalyticsService();

    OppDineActivityPresenter getPresenter();

    ArrivalWindowOrderLimitReachedSubComponent plus(ArrivalWindowOrderLimitReachedModule arrivalWindowOrderLimitReachedModule);

    CartLoaderSubComponent plus(CartLoaderModule cartLoaderModule);

    DinePlanOptionsSubComponent plus(DinePlanOptionsModule dinePlanOptionsModule);

    BuyFlowLauncherSubComponent plus(BuyFlowLauncherModule buyFlowLauncherModule);

    MobileOrderArrivalWindowErrorSubComponent plus(MobileOrderArrivalWindowErrorModule mobileOrderArrivalWindowErrorModule);

    MobileOrderDinePlanBalanceComponent plus(MobileOrderDinePlanBalanceModule mobileOrderDinePlanBalanceModule);

    MobileOrderCartFragmentSubComponent plus(MobileOrderCartFragmentModule mobileOrderCartFragmentModule);

    MobileOrderChangeArrivalWindowSubcomponent plus(MobileOrderChangeArrivalWindowModule mobileOrderChangeArrivalWindowModule);

    MobileOrderDinePlanCartFragmentSubComponent plus(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule);

    SipAndSavorLearnMoreSubComponent plus(SipAndSavorLearnMoreModule sipAndSavorLearnMoreModule);

    MobileOrderMenuSubComponent plus(MobileOrderMenuModule mobileOrderMenuModule);

    MobileOrderSubMenuSubComponent plus(MobileOrderSubMenuModule mobileOrderSubMenuModule);

    MobileOrderMyOrdersFragmentSubcomponent plus(MobileOrderMyOrdersFragmentModule mobileOrderMyOrdersFragmentModule);

    MobileOrderOfferDetailsSubComponent plus(MobileOrderOfferDetailsModule mobileOrderOfferDetailsModule);

    MobileOrderProductSubComponent plus(MobileOrderProductModule mobileOrderProductModule);

    MobileOrderPromotionsSubComponent plus(MobileOrderPromotionsModule mobileOrderPromotionsModule);

    MobileOrderTimeUpFragmentSubComponent plus(MobileOrderTimeUpFragmentModule mobileOrderTimeUpFragmentModule);

    WasabiFoodPodOrderDetailSubComponent plus(WasabiFoodPodOrderDetailModule wasabiFoodPodOrderDetailModule);

    MobileOrderWebPageSubcomponent plus(MobileOrderWebPageModule mobileOrderWebPageModule);

    OrderDetailSubComponent plus(OrderDetailModule orderDetailModule);

    RestaurantClosedErrorSubComponent plus(RestaurantClosedErrorModule restaurantClosedErrorModule);

    ReviewAndPurchaseSubComponent plus(ReviewAndPurchaseModule reviewAndPurchaseModule);

    ArrivalWindowErrorStateSubComponent plus(ArrivalWindowErrorStateModule arrivalWindowErrorStateModule);
}
