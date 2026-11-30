package com.disney.wdpro.opp.dine.review.adapter;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.ui.model.TotalDiscountRecyclerModel;
import com.disney.wdpro.opp.dine.util.AccessibilityUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u00020\t2\n\u0010\u0007\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/adapter/TotalDiscountAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/opp/dine/review/adapter/BaseTotalDiscountDA$TotalDiscountViewHolder;", "Lcom/disney/wdpro/opp/dine/review/adapter/BaseTotalDiscountDA;", "Lcom/disney/wdpro/opp/dine/ui/model/TotalDiscountRecyclerModel;", "<init>", "()V", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/opp/dine/review/adapter/BaseTotalDiscountDA$TotalDiscountViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/TotalDiscountRecyclerModel;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TotalDiscountAccessibilityDA implements com.disney.wdpro.commons.adapter.a<BaseTotalDiscountDA.TotalDiscountViewHolder, TotalDiscountRecyclerModel> {
    public static final int $stable = 0;

    public void onBindViewHolderAccessibility(@NotNull BaseTotalDiscountDA.TotalDiscountViewHolder holder, @NotNull TotalDiscountRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Context context = ((RecyclerView.g0) holder).itemView.getContext();
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(context);
        boolean zIsRefunded = item.isRefunded();
        int totalDiscount = item.getTotalDiscount();
        if (zIsRefunded) {
            totalDiscount = Math.abs(totalDiscount);
        }
        AccessibilityUtil.appendPriceDescription(context, dVar, totalDiscount);
        holder.setTotalDiscountTextViewContentDescription(dVar.p());
    }
}
