package com.disney.wdpro.opp.dine.analytics;

import com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.f;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.opp.dine.analytics.ext.AnalyticsExtKt;
import com.disney.wdpro.opp.dine.data.services.order.model.Cart;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.util.CartExtKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kp.d;
import kp.e;
import lp.a;
import mp.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\nJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\nJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\fJ\r\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\fJ\u0015\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\nJ\u0015\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\nJ\u0015\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\nJ\u0015\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\nJ\u001d\u0010 \u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010\nJ5\u0010)\u001a\u00020\b2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\u0014¢\u0006\u0004\b)\u0010*J-\u0010-\u001a\u00020\b2\u0006\u0010$\u001a\u00020#2\u0006\u0010,\u001a\u00020+2\u0006\u0010&\u001a\u00020%2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010/¨\u00060"}, d2 = {"Lcom/disney/wdpro/opp/dine/analytics/CartScreenAnalyticsManager;", "", "Lmp/c;", "cartScreenAnalytics", "<init>", "(Lmp/c;)V", "Lcom/disney/wdpro/opp/dine/data/services/order/model/Cart;", "cart", "", "trackStateCart", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/Cart;)V", "trackStateCartEmpty", "()V", "trackStateCartModify", "trackReviewAndPurchaseAction", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "menuProduct", "trackActionCartUpsell", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;)V", "trackActionCartUpsellTap", "", "facilityName", "trackActionEditItem", "(Ljava/lang/String;)V", "startTimeTrackingAction", "endTimeTrackingAction", "trackAddMoreItemsAction", "trackStepCounterAddAction", "trackStepCounterRemoveAction", "trackStepCounterDeleteAction", "Lkp/e;", "action", "trackModifyAction", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/Cart;Lkp/e;)V", "trackSwipeRemoveAction", "Llp/c;", "screenTriggered", "", "numberOfItemsUnavailable", "alertTitle", "alertMessage", "trackStateUnavailableItems", "(Llp/c;ILcom/disney/wdpro/opp/dine/data/services/order/model/Cart;Ljava/lang/String;Ljava/lang/String;)V", "", "isSwipeAction", "trackOnDismissUnavailableItemsDialog", "(Llp/c;ZILcom/disney/wdpro/opp/dine/data/services/order/model/Cart;)V", "Lmp/c;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CartScreenAnalyticsManager {
    public static final int $stable = c.$stable;

    @NotNull
    private final c cartScreenAnalytics;

    @Inject
    public CartScreenAnalyticsManager(@NotNull c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "cartScreenAnalytics");
        this.cartScreenAnalytics = cVar;
    }

    public final void endTimeTrackingAction() {
        this.cartScreenAnalytics.e();
    }

    public final void startTimeTrackingAction() {
        this.cartScreenAnalytics.f(f.reviewOrder);
    }

    public final void trackActionCartUpsell(@NotNull MenuProduct menuProduct) {
        Intrinsics.checkNotNullParameter(menuProduct, "menuProduct");
        this.cartScreenAnalytics.i(new c.c(AnalyticsExtKt.toAnalyticsProduct$default(menuProduct, 0, null, d.a.CartUpsell, 3, null)));
    }

    public final void trackActionCartUpsellTap(@NotNull MenuProduct menuProduct) {
        Intrinsics.checkNotNullParameter(menuProduct, "menuProduct");
        this.cartScreenAnalytics.j(new c.d(AnalyticsExtKt.toAnalyticsProduct$default(menuProduct, 0, null, d.a.CartUpsell, 3, null)));
    }

    public final void trackActionEditItem(@NotNull String facilityName) {
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        this.cartScreenAnalytics.k(new c.e(facilityName));
    }

    public final void trackAddMoreItemsAction(@NotNull Cart cart) {
        Intrinsics.checkNotNullParameter(cart, "cart");
        this.cartScreenAnalytics.g(new c.a(CartExtKt.getRestaurantName(cart), CartExtKt.getAnalyticsProductList(cart)));
    }

    public final void trackModifyAction(@NotNull Cart cart, @NotNull e action) {
        Intrinsics.checkNotNullParameter(cart, "cart");
        Intrinsics.checkNotNullParameter(action, "action");
        this.cartScreenAnalytics.m(new c.f(CartExtKt.getRestaurantName(cart), CartExtKt.getAnalyticsProductList(cart), action));
    }

    public final void trackOnDismissUnavailableItemsDialog(@NotNull lp.c screenTriggered, boolean isSwipeAction, int numberOfItemsUnavailable, @NotNull Cart cart) {
        Intrinsics.checkNotNullParameter(screenTriggered, "screenTriggered");
        Intrinsics.checkNotNullParameter(cart, "cart");
        c cVar = this.cartScreenAnalytics;
        boolean zIsEmpty = cart.getCartEntryList().isEmpty();
        String name = cart.getFacility().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        cVar.u(new a.a(screenTriggered, isSwipeAction, zIsEmpty, name, y.e(cart.getFacility().getId()), numberOfItemsUnavailable));
    }

    public final void trackReviewAndPurchaseAction(@NotNull Cart cart) {
        Intrinsics.checkNotNullParameter(cart, "cart");
        this.cartScreenAnalytics.p(new c.i(CartExtKt.getRestaurantName(cart), CartExtKt.getAnalyticsProductList(cart), y.e(cart.getFacility().getId())));
    }

    public final void trackStateCart(@NotNull Cart cart) {
        Intrinsics.checkNotNullParameter(cart, "cart");
        this.cartScreenAnalytics.o(new c.h(y.e(cart.getFacility().getId()), CartExtKt.getAnalyticsProductList(cart), cart.getTotalItemCount(), new com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.d(cart.getSubtotal())));
    }

    public final void trackStateCartEmpty() {
        this.cartScreenAnalytics.l();
    }

    public final void trackStateCartModify(@NotNull Cart cart) {
        Intrinsics.checkNotNullParameter(cart, "cart");
        c cVar = this.cartScreenAnalytics;
        String restaurantName = CartExtKt.getRestaurantName(cart);
        cVar.n(new c.g(CartExtKt.getAnalyticsProductList(cart), restaurantName, new com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.d(cart.getSubtotal()), cart.getTotalItemCount()));
    }

    public final void trackStateUnavailableItems(@NotNull lp.c screenTriggered, int numberOfItemsUnavailable, @NotNull Cart cart, @NotNull String alertTitle, @NotNull String alertMessage) {
        Intrinsics.checkNotNullParameter(screenTriggered, "screenTriggered");
        Intrinsics.checkNotNullParameter(cart, "cart");
        Intrinsics.checkNotNullParameter(alertTitle, "alertTitle");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        this.cartScreenAnalytics.v(new a.b(screenTriggered, cart.getCartEntryList().isEmpty(), cart.getFacility().getLocationLandArea(), cart.getFacility().getLocationParkResort(), cart.getFacility().getName(), y.e(cart.getFacility().getId()), alertTitle, alertMessage, numberOfItemsUnavailable));
    }

    public final void trackStepCounterAddAction(@NotNull Cart cart) {
        Intrinsics.checkNotNullParameter(cart, "cart");
        this.cartScreenAnalytics.q(new c.j(CartExtKt.getRestaurantName(cart), CartExtKt.getAnalyticsProductList(cart)));
    }

    public final void trackStepCounterDeleteAction(@NotNull Cart cart) {
        Intrinsics.checkNotNullParameter(cart, "cart");
        this.cartScreenAnalytics.r(new c.k(CartExtKt.getRestaurantName(cart), CartExtKt.getAnalyticsProductList(cart)));
    }

    public final void trackStepCounterRemoveAction(@NotNull Cart cart) {
        Intrinsics.checkNotNullParameter(cart, "cart");
        this.cartScreenAnalytics.s(new c.l(CartExtKt.getRestaurantName(cart), CartExtKt.getAnalyticsProductList(cart)));
    }

    public final void trackSwipeRemoveAction(@NotNull Cart cart) {
        Intrinsics.checkNotNullParameter(cart, "cart");
        this.cartScreenAnalytics.t(new c.m(CartExtKt.getRestaurantName(cart), CartExtKt.getAnalyticsProductList(cart)));
    }
}
