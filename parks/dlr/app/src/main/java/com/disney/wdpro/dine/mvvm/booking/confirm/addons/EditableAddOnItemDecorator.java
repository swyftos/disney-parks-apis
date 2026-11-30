package com.disney.wdpro.dine.mvvm.booking.confirm.addons;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dine.mvvm.common.adapter.HorizontalGrayLineDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductHeaderDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductQuantityDA;
import com.disney.wdpro.dine.ui.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/EditableAddOnItemDecorator;", "Landroidx/recyclerview/widget/RecyclerView$p;", "<init>", "()V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$c0;", "state", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$c0;)V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EditableAddOnItemDecorator extends RecyclerView.p {
    public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.c0 state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        RecyclerView.h adapter = parent.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.disney.wdpro.commons.adapter.GenericBaseRecyclerViewAdapter<*>");
        com.disney.wdpro.commons.adapter.e eVar = (com.disney.wdpro.commons.adapter.e) adapter;
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        int i = childAdapterPosition + 1;
        int dimensionPixelSize = view.getResources().getDimensionPixelSize(R.dimen.margin_xlarge);
        int dimensionPixelSize2 = view.getResources().getDimensionPixelSize(R.dimen.margin_normal);
        int dimensionPixelSize3 = view.getResources().getDimensionPixelSize(R.dimen.margin_small);
        int dimensionPixelSize4 = view.getResources().getDimensionPixelSize(R.dimen.margin_2);
        if (childAdapterPosition == -1) {
            return;
        }
        if (eVar.getItems().get(childAdapterPosition) instanceof AddOnSummaryProductHeaderDA.Model) {
            outRect.top = dimensionPixelSize;
            if (eVar.getItems().get(i) == null || !(eVar.getItems().get(i) instanceof AddOnSummaryProductQuantityDA.Model)) {
                outRect.bottom = dimensionPixelSize3;
                return;
            } else {
                outRect.bottom = dimensionPixelSize4;
                return;
            }
        }
        if (eVar.getItems().get(childAdapterPosition) instanceof AddOnSummaryProductQuantityDA.Model) {
            if (childAdapterPosition >= eVar.getItems().size() - 2 || !(eVar.getItems().get(i) instanceof HorizontalGrayLineDA.Model)) {
                outRect.bottom = dimensionPixelSize2;
                return;
            } else {
                outRect.bottom = dimensionPixelSize;
                return;
            }
        }
        List items = eVar.getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        if (childAdapterPosition == CollectionsKt.getLastIndex(items)) {
            outRect.bottom = dimensionPixelSize;
        }
    }
}
