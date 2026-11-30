package com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.MyOrderRecyclerModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0013\u0012B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardDefaultDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardDefaultDA$CardDefaultViewHolder;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerModel;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardViewHolder$Listener;", "listener", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardViewHolder$Listener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardDefaultDA$CardDefaultViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardDefaultDA$CardDefaultViewHolder;Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardViewHolder$Listener;", "Companion", "CardDefaultViewHolder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MyOrdersCardDefaultDA implements com.disney.wdpro.commons.adapter.c<CardDefaultViewHolder, MyOrderRecyclerModel> {
    public static final int VIEW_TYPE = 2201;

    @NotNull
    private final MyOrdersCardViewHolder.Listener listener;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardDefaultDA$CardDefaultViewHolder;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardViewHolder;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardDefaultDA;Landroid/view/ViewGroup;)V", "date", "Landroid/widget/TextView;", "bind", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "item", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class CardDefaultViewHolder extends MyOrdersCardViewHolder {

        @NotNull
        private final TextView date;
        final /* synthetic */ MyOrdersCardDefaultDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CardDefaultViewHolder(@NotNull MyOrdersCardDefaultDA myOrdersCardDefaultDA, ViewGroup viewGroup) {
            super(viewGroup, R.layout.opp_dine_my_orders_list_card_default);
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = myOrdersCardDefaultDA;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_my_orders_date);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
            this.date = (TextView) viewFindViewById;
        }

        public final void bind(@NotNull MyOrderRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            super.bind(item, this.this$0.listener);
            this.date.setText(item.getDateWithFormat());
        }
    }

    public MyOrdersCardDefaultDA(@NotNull MyOrdersCardViewHolder.Listener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public CardDefaultViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new CardDefaultViewHolder(this, parent);
    }

    public void onBindViewHolder(@NotNull CardDefaultViewHolder holder, @NotNull MyOrderRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
