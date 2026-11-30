package com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.adapter;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/NewOrderButtonAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/NewOrderButtonDA$NewOrderButtonViewHolder;", "Lcom/disney/wdpro/commons/adapter/g;", "<init>", "()V", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/NewOrderButtonDA$NewOrderButtonViewHolder;Lcom/disney/wdpro/commons/adapter/g;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NewOrderButtonAccessibilityDA implements com.disney.wdpro.commons.adapter.a<NewOrderButtonDA.NewOrderButtonViewHolder, g> {
    public static final int $stable = 0;

    public void onBindViewHolderAccessibility(@NotNull NewOrderButtonDA.NewOrderButtonViewHolder holder, @NotNull g item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        com.disney.wdpro.support.accessibility.d dVarA = new com.disney.wdpro.support.accessibility.d(((RecyclerView.g0) holder).itemView.getContext()).f(holder.getBinding().newOrderButtonLayout.oppDineCreateNewOrderCta.getText().toString()).k(R.string.accessibility_button_suffix).a(R.string.opp_dine_accessibility_create_new_order_btn_hint);
        Intrinsics.checkNotNullExpressionValue(dVarA, "append(...)");
        holder.setContentDescriptionForCreateNewOrderView(dVarA.toString());
    }
}
