package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.reporting;

import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.opp.dine.analytics.CartScreenAnalyticsManager;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntry;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.CartAnalyticsExtensionKt;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.presentation.components.MobileOrderInventoryCheckDialogModel;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import com.disney.wdpro.opp.dine.util.TrackTimeAction;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u000bH\u0016J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0012\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u000bH\u0016J\b\u0010\u0015\u001a\u00020\u000bH\u0016J\u0018\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u000bH\u0016J\u0010\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u0019H\u0016J\u0012\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/reporting/MobileOrderDinePlanCartAnalyticsImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/reporting/MobileOrderDinePlanCartAnalytics;", "analyticsHelper", "Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;", "cartScreenAnalytics", "Lcom/disney/wdpro/opp/dine/analytics/CartScreenAnalyticsManager;", "repository", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/repository/MobileOrderDinePlanCartRepository;", "<init>", "(Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;Lcom/disney/wdpro/opp/dine/analytics/CartScreenAnalyticsManager;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/repository/MobileOrderDinePlanCartRepository;)V", "endTimeTrackingAction", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "startTimeTrackingAction", "trackReviewAndPurchaseAction", "trackStateUnavailableItems", "dialogModel", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/MobileOrderInventoryCheckDialogModel;", "trackActionDeleteItem", "cartEntry", "Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "trackActionEditItem", "trackActionChooseDinePlanOption", "trackAnalyticsInventoryCheckDialogDismissed", "model", "isDismissedBySwipe", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "trackActionViewMenu", "trackStateCart", "emptyCart", "trackActionCartUpsellTap", "product", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderDinePlanCartAnalyticsImpl implements MobileOrderDinePlanCartAnalytics {
    public static final int $stable = 8;

    @NotNull
    private final OppAnalyticsHelper analyticsHelper;

    @NotNull
    private final CartScreenAnalyticsManager cartScreenAnalytics;

    @NotNull
    private final MobileOrderDinePlanCartRepository repository;

    @Inject
    public MobileOrderDinePlanCartAnalyticsImpl(@NotNull OppAnalyticsHelper oppAnalyticsHelper, @NotNull CartScreenAnalyticsManager cartScreenAnalyticsManager, @NotNull MobileOrderDinePlanCartRepository mobileOrderDinePlanCartRepository) {
        Intrinsics.checkNotNullParameter(oppAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(cartScreenAnalyticsManager, "cartScreenAnalytics");
        Intrinsics.checkNotNullParameter(mobileOrderDinePlanCartRepository, "repository");
        this.analyticsHelper = oppAnalyticsHelper;
        this.cartScreenAnalytics = cartScreenAnalyticsManager;
        this.repository = mobileOrderDinePlanCartRepository;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.reporting.MobileOrderDinePlanCartAnalytics
    public void endTimeTrackingAction() {
        this.analyticsHelper.endTimeTrackingAction();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.reporting.MobileOrderDinePlanCartAnalytics
    public void startTimeTrackingAction() {
        this.analyticsHelper.startTimeTrackingAction(TrackTimeAction.reviewOrder);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.reporting.MobileOrderDinePlanCartAnalytics
    public void trackActionCartUpsellTap(@Nullable MenuProduct product) {
        if (product != null) {
            this.cartScreenAnalytics.trackActionCartUpsellTap(product);
        }
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.reporting.MobileOrderDinePlanCartAnalytics
    public void trackActionChooseDinePlanOption() {
        this.analyticsHelper.trackActionChooseDinePlanOption();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.reporting.MobileOrderDinePlanCartAnalytics
    public void trackActionDeleteItem(@Nullable CartEntry cartEntry) {
        if (cartEntry != null) {
            this.analyticsHelper.trackActionDeleteItem(cartEntry, this.repository.getCart());
        }
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.reporting.MobileOrderDinePlanCartAnalytics
    public void trackActionEditItem() {
        this.analyticsHelper.trackActionEditItem(y.e(this.repository.getFacilityId()));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.reporting.MobileOrderDinePlanCartAnalytics
    public void trackActionViewMenu() {
        this.analyticsHelper.trackActionViewMenu(this.repository.getFacility().getName(), y.e(this.repository.getFacilityId()));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.reporting.MobileOrderDinePlanCartAnalytics
    public void trackAnalyticsInventoryCheckDialogDismissed(@NotNull MobileOrderInventoryCheckDialogModel model, boolean isDismissedBySwipe) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.cartScreenAnalytics.trackOnDismissUnavailableItemsDialog(CartAnalyticsExtensionKt.toAnalyticsScreen(model.getScreen()), isDismissedBySwipe, model.getNumberOfItemsUnavailable(), this.repository.getCart());
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.reporting.MobileOrderDinePlanCartAnalytics
    public void trackReviewAndPurchaseAction() {
        this.cartScreenAnalytics.trackReviewAndPurchaseAction(this.repository.getCart());
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.reporting.MobileOrderDinePlanCartAnalytics
    public void trackStateCart(boolean emptyCart) {
        if (emptyCart) {
            this.cartScreenAnalytics.trackStateCartEmpty();
        } else {
            this.cartScreenAnalytics.trackStateCart(this.repository.getCart());
        }
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.reporting.MobileOrderDinePlanCartAnalytics
    public void trackStateUnavailableItems(@NotNull MobileOrderInventoryCheckDialogModel dialogModel) {
        Intrinsics.checkNotNullParameter(dialogModel, "dialogModel");
        this.cartScreenAnalytics.trackStateUnavailableItems(CartAnalyticsExtensionKt.toAnalyticsScreen(dialogModel.getScreen()), dialogModel.getNumberOfItemsUnavailable(), this.repository.getCart(), dialogModel.getHeaderText(), dialogModel.getFullMessage());
    }
}
