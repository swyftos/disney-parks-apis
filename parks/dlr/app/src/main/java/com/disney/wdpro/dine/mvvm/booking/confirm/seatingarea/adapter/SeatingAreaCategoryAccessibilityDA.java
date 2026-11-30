package com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.adapter;

import com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaWrapper;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.support.accessibility.d;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00020\u000b2\n\u0010\t\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaCategoryAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaCategoryDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaCategoryDA;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaCategoryRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaWrapper;", "seatingAreaWrapper", "<init>", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaWrapper;)V", "holder", "item", "", "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaCategoryDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaCategoryRecyclerModel;)V", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaWrapper;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SeatingAreaCategoryAccessibilityDA implements com.disney.wdpro.commons.adapter.a<SeatingAreaCategoryDA.ViewHolder, SeatingAreaCategoryRecyclerModel> {

    @NotNull
    private final SeatingAreaWrapper seatingAreaWrapper;

    @Inject
    public SeatingAreaCategoryAccessibilityDA(@NotNull SeatingAreaWrapper seatingAreaWrapper) {
        Intrinsics.checkNotNullParameter(seatingAreaWrapper, "seatingAreaWrapper");
        this.seatingAreaWrapper = seatingAreaWrapper;
    }

    @Override // com.disney.wdpro.commons.adapter.a
    public void onBindViewHolderAccessibility(@NotNull SeatingAreaCategoryDA.ViewHolder holder, @NotNull SeatingAreaCategoryRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getBinding().tvSeatingAreaCategoryTitle.setContentDescription(new d(holder.getBinding().getRoot().getContext()).f(holder.getBinding().tvSeatingAreaCategoryTitle.getText().toString()).k(R.string.dine_accessibility_heading_suffix).p());
    }
}
