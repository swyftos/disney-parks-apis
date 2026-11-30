package com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.databinding.OppDineOrdersListEmptyStateBinding;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.OrderListEmptyRecyclerModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0013\u0014\u0012B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/OrdersListEmptyDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/OrdersListEmptyDA$OrdersListEmptyViewHolder;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/OrderListEmptyRecyclerModel;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/OrdersListEmptyDA$OrderListEmptyViewActions;", "actions", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/OrdersListEmptyDA$OrderListEmptyViewActions;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/OrdersListEmptyDA$OrdersListEmptyViewHolder;", "holder", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/OrdersListEmptyDA$OrdersListEmptyViewHolder;Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/OrderListEmptyRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/OrdersListEmptyDA$OrderListEmptyViewActions;", "Companion", "OrdersListEmptyViewHolder", "OrderListEmptyViewActions", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrdersListEmptyDA implements com.disney.wdpro.commons.adapter.c<OrdersListEmptyViewHolder, OrderListEmptyRecyclerModel> {
    public static final int VIEW_TYPE = 2203;

    @Nullable
    private final OrderListEmptyViewActions actions;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/OrdersListEmptyDA$OrderListEmptyViewActions;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onClickCreateNewOrder", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OrderListEmptyViewActions {
        void onClickCreateNewOrder();
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/OrdersListEmptyDA$OrdersListEmptyViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/opp/dine/databinding/OppDineOrdersListEmptyStateBinding;", "binding", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/OrdersListEmptyDA;Lcom/disney/wdpro/opp/dine/databinding/OppDineOrdersListEmptyStateBinding;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "contentDescription", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "setContentDescriptionForCreateNewOrderView", "(Ljava/lang/CharSequence;)V", "Landroid/widget/TextView;", "orderListEmptyIcon", "Landroid/widget/TextView;", "getOrderListEmptyIcon", "()Landroid/widget/TextView;", "orderListEmptyTitle", "getOrderListEmptyTitle$opp_dine_ui_release", "createNewOrderView", "getCreateNewOrderView", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class OrdersListEmptyViewHolder extends RecyclerView.g0 {

        @NotNull
        private final TextView createNewOrderView;

        @NotNull
        private final TextView orderListEmptyIcon;

        @NotNull
        private final TextView orderListEmptyTitle;
        final /* synthetic */ OrdersListEmptyDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OrdersListEmptyViewHolder(@NotNull final OrdersListEmptyDA ordersListEmptyDA, OppDineOrdersListEmptyStateBinding oppDineOrdersListEmptyStateBinding) {
            super(oppDineOrdersListEmptyStateBinding.getRoot());
            Intrinsics.checkNotNullParameter(oppDineOrdersListEmptyStateBinding, "binding");
            this.this$0 = ordersListEmptyDA;
            TextView textView = oppDineOrdersListEmptyStateBinding.orderListEmptyIconTextView;
            Intrinsics.checkNotNullExpressionValue(textView, "orderListEmptyIconTextView");
            this.orderListEmptyIcon = textView;
            TextView textView2 = oppDineOrdersListEmptyStateBinding.orderListEmptyTitleTextView;
            Intrinsics.checkNotNullExpressionValue(textView2, "orderListEmptyTitleTextView");
            this.orderListEmptyTitle = textView2;
            TextView textView3 = oppDineOrdersListEmptyStateBinding.mobileOrderMyOrdersNewOrderButton.oppDineCreateNewOrderCta;
            Intrinsics.checkNotNullExpressionValue(textView3, "oppDineCreateNewOrderCta");
            this.createNewOrderView = textView3;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.adapter.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    OrdersListEmptyDA.OrdersListEmptyViewHolder._init_$lambda$0(ordersListEmptyDA, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(OrdersListEmptyDA ordersListEmptyDA, View view) {
            OrderListEmptyViewActions orderListEmptyViewActions = ordersListEmptyDA.actions;
            if (orderListEmptyViewActions != null) {
                orderListEmptyViewActions.onClickCreateNewOrder();
            }
        }

        @NotNull
        public final TextView getCreateNewOrderView() {
            return this.createNewOrderView;
        }

        @NotNull
        public final TextView getOrderListEmptyIcon() {
            return this.orderListEmptyIcon;
        }

        @NotNull
        /* JADX INFO: renamed from: getOrderListEmptyTitle$opp_dine_ui_release, reason: from getter */
        public final TextView getOrderListEmptyTitle() {
            return this.orderListEmptyTitle;
        }

        public final void setContentDescriptionForCreateNewOrderView(@Nullable CharSequence contentDescription) {
            this.createNewOrderView.setContentDescription(contentDescription);
        }
    }

    public OrdersListEmptyDA(@Nullable OrderListEmptyViewActions orderListEmptyViewActions) {
        this.actions = orderListEmptyViewActions;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public OrdersListEmptyViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OppDineOrdersListEmptyStateBinding oppDineOrdersListEmptyStateBindingInflate = OppDineOrdersListEmptyStateBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(oppDineOrdersListEmptyStateBindingInflate, "inflate(...)");
        return new OrdersListEmptyViewHolder(this, oppDineOrdersListEmptyStateBindingInflate);
    }

    public void onBindViewHolder(@NotNull OrdersListEmptyViewHolder holder, @NotNull OrderListEmptyRecyclerModel model) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(model, "model");
        holder.getOrderListEmptyTitle().setText(model.getTitle());
        holder.getCreateNewOrderView().setText(model.getCta());
        holder.getOrderListEmptyIcon().setText(model.getIcon());
    }
}
