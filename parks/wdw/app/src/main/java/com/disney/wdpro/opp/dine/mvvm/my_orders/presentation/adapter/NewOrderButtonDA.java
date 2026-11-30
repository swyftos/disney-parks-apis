package com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.databinding.MobileOrderMyOrdersNewOrderItemBinding;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.NewOrderButtonRecyclerModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00122\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0013\u0014\u0012B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/NewOrderButtonDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/NewOrderButtonDA$NewOrderButtonViewHolder;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/NewOrderButtonRecyclerModel;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/NewOrderButtonDA$NewOrderButtonActions;", "actions", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/NewOrderButtonDA$NewOrderButtonActions;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/NewOrderButtonDA$NewOrderButtonViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/NewOrderButtonDA$NewOrderButtonViewHolder;Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/NewOrderButtonRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/NewOrderButtonDA$NewOrderButtonActions;", "Companion", "NewOrderButtonViewHolder", "NewOrderButtonActions", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NewOrderButtonDA implements com.disney.wdpro.commons.adapter.c<NewOrderButtonViewHolder, NewOrderButtonRecyclerModel> {
    public static final int VIEW_TYPE = 2204;

    @NotNull
    private final NewOrderButtonActions actions;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/NewOrderButtonDA$NewOrderButtonActions;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onClickCreateNewOrder", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface NewOrderButtonActions {
        void onClickCreateNewOrder();
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/NewOrderButtonDA$NewOrderButtonViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/opp/dine/databinding/MobileOrderMyOrdersNewOrderItemBinding;", "binding", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/NewOrderButtonDA$NewOrderButtonActions;", "actions", "<init>", "(Lcom/disney/wdpro/opp/dine/databinding/MobileOrderMyOrdersNewOrderItemBinding;Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/NewOrderButtonDA$NewOrderButtonActions;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "contentDescription", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "setContentDescriptionForCreateNewOrderView", "(Ljava/lang/CharSequence;)V", "Lcom/disney/wdpro/opp/dine/databinding/MobileOrderMyOrdersNewOrderItemBinding;", "getBinding", "()Lcom/disney/wdpro/opp/dine/databinding/MobileOrderMyOrdersNewOrderItemBinding;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NewOrderButtonViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final MobileOrderMyOrdersNewOrderItemBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NewOrderButtonViewHolder(@NotNull MobileOrderMyOrdersNewOrderItemBinding mobileOrderMyOrdersNewOrderItemBinding, @NotNull final NewOrderButtonActions newOrderButtonActions) {
            super(mobileOrderMyOrdersNewOrderItemBinding.getRoot());
            Intrinsics.checkNotNullParameter(mobileOrderMyOrdersNewOrderItemBinding, "binding");
            Intrinsics.checkNotNullParameter(newOrderButtonActions, "actions");
            this.binding = mobileOrderMyOrdersNewOrderItemBinding;
            mobileOrderMyOrdersNewOrderItemBinding.newOrderButtonLayout.oppDineCreateNewOrderCta.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.adapter.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    newOrderButtonActions.onClickCreateNewOrder();
                }
            });
        }

        @NotNull
        public final MobileOrderMyOrdersNewOrderItemBinding getBinding() {
            return this.binding;
        }

        public final void setContentDescriptionForCreateNewOrderView(@Nullable CharSequence contentDescription) {
            this.binding.newOrderButtonLayout.oppDineCreateNewOrderCta.setContentDescription(contentDescription);
        }
    }

    public NewOrderButtonDA(@NotNull NewOrderButtonActions newOrderButtonActions) {
        Intrinsics.checkNotNullParameter(newOrderButtonActions, "actions");
        this.actions = newOrderButtonActions;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public NewOrderButtonViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        MobileOrderMyOrdersNewOrderItemBinding mobileOrderMyOrdersNewOrderItemBindingInflate = MobileOrderMyOrdersNewOrderItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(mobileOrderMyOrdersNewOrderItemBindingInflate, "inflate(...)");
        return new NewOrderButtonViewHolder(mobileOrderMyOrdersNewOrderItemBindingInflate, this.actions);
    }

    public void onBindViewHolder(@NotNull NewOrderButtonViewHolder holder, @NotNull NewOrderButtonRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getBinding().newOrderButtonLayout.oppDineCreateNewOrderCta.setText(item.getCta());
    }
}
