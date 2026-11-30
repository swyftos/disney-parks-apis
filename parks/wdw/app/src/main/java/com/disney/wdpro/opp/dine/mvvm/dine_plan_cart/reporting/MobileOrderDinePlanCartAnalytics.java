package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.reporting;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntry;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.presentation.components.MobileOrderInventoryCheckDialogModel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\u0018\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011H&J\b\u0010\u0012\u001a\u00020\u0003H&J\u0012\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u0011H&J\u0012\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0018À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/reporting/MobileOrderDinePlanCartAnalytics;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "endTimeTrackingAction", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "startTimeTrackingAction", "trackReviewAndPurchaseAction", "trackStateUnavailableItems", "dialogModel", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/MobileOrderInventoryCheckDialogModel;", "trackActionDeleteItem", "cartEntry", "Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "trackActionEditItem", "trackActionChooseDinePlanOption", "trackAnalyticsInventoryCheckDialogDismissed", "model", "isDismissedBySwipe", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "trackActionViewMenu", "trackStateCart", "emptyCart", "trackActionCartUpsellTap", "product", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MobileOrderDinePlanCartAnalytics {
    static /* synthetic */ void trackStateCart$default(MobileOrderDinePlanCartAnalytics mobileOrderDinePlanCartAnalytics, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackStateCart");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        mobileOrderDinePlanCartAnalytics.trackStateCart(z);
    }

    void endTimeTrackingAction();

    void startTimeTrackingAction();

    void trackActionCartUpsellTap(@Nullable MenuProduct product);

    void trackActionChooseDinePlanOption();

    void trackActionDeleteItem(@Nullable CartEntry cartEntry);

    void trackActionEditItem();

    void trackActionViewMenu();

    void trackAnalyticsInventoryCheckDialogDismissed(@NotNull MobileOrderInventoryCheckDialogModel model, boolean isDismissedBySwipe);

    void trackReviewAndPurchaseAction();

    void trackStateCart(boolean emptyCart);

    void trackStateUnavailableItems(@NotNull MobileOrderInventoryCheckDialogModel dialogModel);
}
