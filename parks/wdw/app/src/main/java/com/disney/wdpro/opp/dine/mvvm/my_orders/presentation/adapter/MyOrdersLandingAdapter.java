package com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.adapter;

import androidx.collection.m1;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.data.services.util.CollectionUtils;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.MyOrderRecyclerModel;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.MyOrdersGroupByStatusRecyclerModel;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersLandingAdapter;", "Lcom/disney/wdpro/commons/adapter/b;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardWithStatusAndBarDA$Listener;", "cardWithButtonListener", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardViewHolder$Listener;", "cardListener", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/OrdersListEmptyDA$OrderListEmptyViewActions;", "emptyViewActions", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/NewOrderButtonDA$NewOrderButtonActions;", "newOrderButtonActions", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardWithStatusAndBarDA$Listener;Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardViewHolder$Listener;Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/OrdersListEmptyDA$OrderListEmptyViewActions;Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/NewOrderButtonDA$NewOrderButtonActions;)V", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersViewModelWrapper;", "myOrdersViewModelWrapper", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "setMyOrders", "(Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersViewModelWrapper;)V", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerModel;", "oldRecyclerModel", "newRecyclerModel", "updateOrderCard", "(Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerModel;Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerModel;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MyOrdersLandingAdapter extends com.disney.wdpro.commons.adapter.b {
    public static final int $stable = 8;

    public MyOrdersLandingAdapter(@Nullable MyOrdersCardWithStatusAndBarDA.Listener listener, @NotNull MyOrdersCardViewHolder.Listener listener2, @Nullable OrdersListEmptyDA.OrderListEmptyViewActions orderListEmptyViewActions, @NotNull NewOrderButtonDA.NewOrderButtonActions newOrderButtonActions) {
        Intrinsics.checkNotNullParameter(listener2, "cardListener");
        Intrinsics.checkNotNullParameter(newOrderButtonActions, "newOrderButtonActions");
        m1 m1Var = new m1(0, 1, (DefaultConstructorMarker) null);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = m1Var;
        m1Var.k(MyOrdersHeaderDA.VIEW_TYPE, new MyOrdersHeaderDA());
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(MyOrdersCardDefaultDA.VIEW_TYPE, new MyOrdersCardDefaultDA(listener2));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(MyOrdersCardWithStatusAndBarDA.VIEW_TYPE, new MyOrdersCardWithStatusAndBarDA(listener, listener2));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(OrdersListEmptyDA.VIEW_TYPE, new OrdersListEmptyDA(orderListEmptyViewActions));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(NewOrderButtonDA.VIEW_TYPE, new NewOrderButtonDA(newOrderButtonActions));
        m1 m1Var2 = new m1(0, 1, (DefaultConstructorMarker) null);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters = m1Var2;
        m1Var2.k(MyOrdersHeaderDA.VIEW_TYPE, new MyOrdersHeaderAccessibilityDA());
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(MyOrdersCardDefaultDA.VIEW_TYPE, new MyOrdersCardAccessibilityDA());
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(MyOrdersCardWithStatusAndBarDA.VIEW_TYPE, new MyOrdersCardAccessibilityDA());
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(OrdersListEmptyDA.VIEW_TYPE, new OrdersListEmptyAccessibilityDA());
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(NewOrderButtonDA.VIEW_TYPE, new NewOrderButtonAccessibilityDA());
    }

    public final void setMyOrders(@NotNull MyOrdersViewModelWrapper myOrdersViewModelWrapper) {
        Intrinsics.checkNotNullParameter(myOrdersViewModelWrapper, "myOrdersViewModelWrapper");
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
        for (MyOrdersGroupByStatusRecyclerModel myOrdersGroupByStatusRecyclerModel : myOrdersViewModelWrapper.getGroups()) {
            Collection<MyOrderRecyclerModel> ordersInSortedOrder = myOrdersGroupByStatusRecyclerModel.getOrdersInSortedOrder();
            if (!CollectionUtils.isNullOrEmpty(ordersInSortedOrder)) {
                ((com.disney.wdpro.commons.adapter.e) this).items.add(myOrdersGroupByStatusRecyclerModel);
                ((com.disney.wdpro.commons.adapter.e) this).items.addAll(ordersInSortedOrder);
            } else if (myOrdersGroupByStatusRecyclerModel.getOrdersGroup() == 0) {
                ((com.disney.wdpro.commons.adapter.e) this).items.add(myOrdersViewModelWrapper.getEmptyRecyclerModel());
            }
        }
        if (((com.disney.wdpro.commons.adapter.e) this).items.isEmpty()) {
            ((com.disney.wdpro.commons.adapter.e) this).items.add(myOrdersViewModelWrapper.getEmptyRecyclerModel());
        }
        if (!((com.disney.wdpro.commons.adapter.e) this).items.contains(myOrdersViewModelWrapper.getEmptyRecyclerModel())) {
            ((com.disney.wdpro.commons.adapter.e) this).items.add(0, myOrdersViewModelWrapper.getNewOrderButtonRecyclerModel());
        }
        notifyDataSetChanged();
    }

    public final void updateOrderCard(@Nullable MyOrderRecyclerModel oldRecyclerModel, @Nullable MyOrderRecyclerModel newRecyclerModel) {
        int iIndexOf = ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(oldRecyclerModel);
        if (iIndexOf != -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.set(iIndexOf, newRecyclerModel);
            notifyItemChanged(iIndexOf);
        }
    }
}
