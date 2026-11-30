package com.disney.wdpro.opp.dine.order.details.adapter;

import androidx.collection.m1;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.adapter.OppDividerDA;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.review.adapter.AmountChargedToCardAccessibilityDA;
import com.disney.wdpro.opp.dine.review.adapter.BaseAmountChargedToCardDA;
import com.disney.wdpro.opp.dine.review.adapter.BaseDinePlanSummaryDA;
import com.disney.wdpro.opp.dine.review.adapter.BaseItemCountDA;
import com.disney.wdpro.opp.dine.review.adapter.BaseLabelAndPriceDA;
import com.disney.wdpro.opp.dine.review.adapter.BaseTotalPaymentAccessibilityDA;
import com.disney.wdpro.opp.dine.review.adapter.BaseTotalPaymentDA;
import com.disney.wdpro.opp.dine.review.adapter.LabelAndPriceAccessibilityDA;
import com.disney.wdpro.opp.dine.review.adapter.OrderDetailAmountChargedToCardReadyForPickupDA;
import com.disney.wdpro.opp.dine.review.adapter.OrderDetailDinePlanSummaryReadyForPickUpDA;
import com.disney.wdpro.opp.dine.review.adapter.OrderDetailItemCountReadyPickUpDA;
import com.disney.wdpro.opp.dine.review.adapter.OrderDetailReadyForPickupLabelAndPriceDA;
import com.disney.wdpro.opp.dine.review.adapter.ReadyForPickupTotalPaymentDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.BasePromoLineItemDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.CartItemFooterCashAccessibilityDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.CartItemFooterDinePlanAccessibilityDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.CartItemFooterIncludedAccessibilityDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.CartItemTitleAccessibilityDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.CartModifierAccessibilityDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.CartModifierComboTitleAccessibilityDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.DinePlanCartDividerDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.DinePlanCartIncludedWithMealsHeaderAccessibilityDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.DinePlanCartIncludedWithMealsHeaderDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.OrderDetailCartItemFooterCashDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.OrderDetailCartItemFooterIncludedDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.OrderDetailCartItemTitleReadyForPickUpDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.OrderDetailCartModifierComboTitleDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.OrderDetailCartModifierReadyForPickUpDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.OrderDetailPromoLineItemDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.OrderDetailsCartItemFooterWithDinePlanDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.PromoLineItemAccessibilityDA;
import com.disney.wdpro.support.recyclerview.a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/order/details/adapter/OrderDetailSummaryRfpViewAdapter;", "Lcom/disney/wdpro/opp/dine/order/details/adapter/BaseOrderDetailSummaryViewAdapter;", "promoLineActionsListener", "Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BasePromoLineItemDA$ActionListener;", "<init>", "(Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BasePromoLineItemDA$ActionListener;)V", "addDelegateAdapters", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrderDetailSummaryRfpViewAdapter extends BaseOrderDetailSummaryViewAdapter {
    public static final int $stable = 8;

    @NotNull
    private final BasePromoLineItemDA.ActionListener promoLineActionsListener;

    public OrderDetailSummaryRfpViewAdapter(@NotNull BasePromoLineItemDA.ActionListener actionListener) {
        Intrinsics.checkNotNullParameter(actionListener, "promoLineActionsListener");
        this.promoLineActionsListener = actionListener;
        addDelegateAdapters();
    }

    @Override // com.disney.wdpro.opp.dine.order.details.adapter.BaseOrderDetailSummaryViewAdapter
    public void addDelegateAdapters() {
        m1 m1Var = ((e) this).delegateAdapters;
        m1Var.b();
        m1Var.k(2409, new a(new OrderDetailItemSummaryDA(), new OrderDetailItemSummaryAccessibilityDA()));
        m1Var.k(2010, new a(new OrderDetailCartItemTitleReadyForPickUpDA(), new CartItemTitleAccessibilityDA()));
        m1Var.k(BaseOrderDetailPaymentSummaryDA.VIEW_TYPE, new a(new OrderDetailPaymentSummaryReadyPickUpDA(), new BaseOrderDetailPaymentSummaryAccessibilityDA()));
        m1Var.k(2012, new a(new OrderDetailCartModifierReadyForPickUpDA(), new CartModifierAccessibilityDA()));
        m1Var.k(BaseDinePlanSummaryDA.VIEW_TYPE, new OrderDetailDinePlanSummaryReadyForPickUpDA());
        m1Var.k(BaseLabelAndPriceDA.VIEW_TYPE, new a(new OrderDetailReadyForPickupLabelAndPriceDA(), new LabelAndPriceAccessibilityDA()));
        m1Var.k(BaseItemCountDA.VIEW_TYPE, new OrderDetailItemCountReadyPickUpDA());
        m1Var.k(2020, new a(new DinePlanCartIncludedWithMealsHeaderDA(Integer.valueOf(R.layout.opp_dine_plan_cart_included_with_meal_header_order_detail_view_ready_for_pick_up)), new DinePlanCartIncludedWithMealsHeaderAccessibilityDA()));
        m1Var.k(2021, new a(new OrderDetailCartItemFooterCashDA(R.layout.opp_dine_order_detail_cart_item_footer_view_ready_for_pick_up), new CartItemFooterCashAccessibilityDA()));
        m1Var.k(2023, new a(new OrderDetailCartItemFooterIncludedDA(R.layout.opp_dine_order_detail_cart_item_footer_view_ready_for_pick_up), new CartItemFooterIncludedAccessibilityDA()));
        m1Var.k(2022, new a(new OrderDetailsCartItemFooterWithDinePlanDA(R.layout.opp_dine_order_detail_cart_item_footer_view_ready_for_pick_up), new CartItemFooterDinePlanAccessibilityDA()));
        m1Var.k(2019, new DinePlanCartDividerDA(R.layout.opp_dine_order_detail_cart_divider_view_ready_for_pick_up));
        m1Var.k(2103, new a(new OrderDetailPromoLineItemDA(R.layout.opp_order_detail_cart_product_item_promo_title_view_ready_for_pick_up, this.promoLineActionsListener), new PromoLineItemAccessibilityDA()));
        m1Var.k(2013, new a(new OrderDetailCartModifierComboTitleDA(R.layout.opp_dine_order_detail_cart_item_modifier_combo_title_view_ready_for_pick_up), new CartModifierComboTitleAccessibilityDA()));
        m1Var.k(BaseTotalPaymentDA.VIEW_TYPE, new a(new ReadyForPickupTotalPaymentDA(), new BaseTotalPaymentAccessibilityDA()));
        m1Var.k(BaseAmountChargedToCardDA.VIEW_TYPE, new a(new OrderDetailAmountChargedToCardReadyForPickupDA(), new AmountChargedToCardAccessibilityDA()));
        m1Var.k(14000, new OppDividerDA(0, 1, (DefaultConstructorMarker) null));
    }
}
