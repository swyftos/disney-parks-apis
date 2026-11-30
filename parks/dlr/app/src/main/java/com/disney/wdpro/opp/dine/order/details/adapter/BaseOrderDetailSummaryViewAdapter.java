package com.disney.wdpro.opp.dine.order.details.adapter;

import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.ui.cart.adapter.BaseDinePlanCartViewAdapter;
import com.disney.wdpro.opp.dine.ui.model.OrderDetailModelWrapper;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\t\u001a\u00020\u0005J\u0006\u0010\n\u001a\u00020\u0005R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/opp/dine/order/details/adapter/BaseOrderDetailSummaryViewAdapter;", "Lcom/disney/wdpro/opp/dine/ui/cart/adapter/BaseDinePlanCartViewAdapter;", "<init>", "()V", "addDelegateAdapters", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "orderDetailModelWrapper", "Lcom/disney/wdpro/opp/dine/ui/model/OrderDetailModelWrapper;", "setOrderDetails", "addCollapsibleItems", "removeExpandedItems", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BaseOrderDetailSummaryViewAdapter extends BaseDinePlanCartViewAdapter {
    public static final int $stable = 8;

    @Nullable
    private OrderDetailModelWrapper orderDetailModelWrapper;

    public final void addCollapsibleItems() {
        OrderDetailModelWrapper orderDetailModelWrapper = this.orderDetailModelWrapper;
        if (orderDetailModelWrapper != null) {
            ((e) this).items.add(orderDetailModelWrapper.getItemSummary());
            appendProductsAndIncludedWithMealsWithAccessibility(orderDetailModelWrapper.getProductCards(), orderDetailModelWrapper.getIncludedWithDinePlanCards());
            ((e) this).items.add(orderDetailModelWrapper.getOrderDetailPaymentSummaryRecyclerModel());
            if (orderDetailModelWrapper.hasOrderSummaryDetailsToShow()) {
                List list = ((e) this).items;
                List summaryDetails = orderDetailModelWrapper.getOrderSummaryViewModelWrapper().getSummaryDetails();
                Intrinsics.checkNotNullExpressionValue(summaryDetails, "getSummaryDetails(...)");
                list.addAll(summaryDetails);
            }
            notifyDataSetChanged();
        }
    }

    public abstract void addDelegateAdapters();

    public final void removeExpandedItems() {
        ((e) this).items.clear();
        notifyDataSetChanged();
    }

    public final void setOrderDetails(@NotNull OrderDetailModelWrapper orderDetailModelWrapper) {
        Intrinsics.checkNotNullParameter(orderDetailModelWrapper, "orderDetailModelWrapper");
        ((e) this).items.clear();
        this.orderDetailModelWrapper = orderDetailModelWrapper;
    }
}
