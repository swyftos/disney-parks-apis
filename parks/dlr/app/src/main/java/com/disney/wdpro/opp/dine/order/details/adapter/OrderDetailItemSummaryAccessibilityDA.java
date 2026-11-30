package com.disney.wdpro.opp.dine.order.details.adapter;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.a;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.support.accessibility.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\n\u001a\u00020\t2\n\u0010\u0007\u001a\u00060\u0002R\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/order/details/adapter/OrderDetailItemSummaryAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/opp/dine/order/details/adapter/OrderDetailItemSummaryDA$OrderDetailItemSummaryViewHolder;", "Lcom/disney/wdpro/opp/dine/order/details/adapter/OrderDetailItemSummaryDA;", "Lcom/disney/wdpro/opp/dine/order/details/adapter/OrderDetailItemSummaryDA$ItemSummary;", "<init>", "()V", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/opp/dine/order/details/adapter/OrderDetailItemSummaryDA$OrderDetailItemSummaryViewHolder;Lcom/disney/wdpro/opp/dine/order/details/adapter/OrderDetailItemSummaryDA$ItemSummary;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrderDetailItemSummaryAccessibilityDA implements a<OrderDetailItemSummaryDA.OrderDetailItemSummaryViewHolder, OrderDetailItemSummaryDA.ItemSummary> {
    public static final int $stable = 0;

    public void onBindViewHolderAccessibility(@NotNull OrderDetailItemSummaryDA.OrderDetailItemSummaryViewHolder holder, @Nullable OrderDetailItemSummaryDA.ItemSummary item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Context context = ((RecyclerView.g0) holder).itemView.getContext();
        String string = context.getResources().getString(R.string.opp_dine_accessibility_order_packaging_format);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        CharSequence charSequenceP = new d(context).f(context.getString(R.string.opp_dine_order_detail_item_summary)).p();
        Intrinsics.checkNotNull(charSequenceP);
        holder.setTitleAccessibility(charSequenceP);
        CharSequence charSequenceP2 = new d(context).f(item != null ? item.getPackagingOption() : null).m(string).p();
        Intrinsics.checkNotNull(charSequenceP2);
        holder.setPackagingAccessibility(charSequenceP2);
    }
}
