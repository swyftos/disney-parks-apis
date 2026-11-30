package com.disney.wdpro.transportation.car_finder_ui.manual;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import com.disney.wdpro.transportation.car_finder_ui.util.TransformationUtilsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/manual/GridItemDecorator;", "Landroidx/recyclerview/widget/RecyclerView$p;", "", "horizontalPaddingBetweenItems", "verticalPaddingBetweenItems", "columns", "<init>", "(III)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$c0;", "state", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$c0;)V", "I", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public final class GridItemDecorator extends RecyclerView.p {
    private final int columns;
    private final int horizontalPaddingBetweenItems;
    private final int verticalPaddingBetweenItems;

    public GridItemDecorator(int i, int i2, int i3) {
        this.horizontalPaddingBetweenItems = i;
        this.verticalPaddingBetweenItems = i2;
        this.columns = i3;
    }

    public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.c0 state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        int i = this.columns;
        int i2 = childAdapterPosition % i;
        int i3 = childAdapterPosition / i;
        RecyclerView.h adapter = parent.getAdapter();
        int itemCount = (adapter != null ? adapter.getItemCount() : 0) / this.columns;
        if (i3 >= 0 && i3 < itemCount) {
            outRect.bottom = TransformationUtilsKt.toPx(Integer.valueOf(this.verticalPaddingBetweenItems));
        }
        if (i2 == 0) {
            outRect.right = TransformationUtilsKt.toPx(Integer.valueOf(this.horizontalPaddingBetweenItems / 2));
        } else if (i2 == this.columns - 1) {
            outRect.left = TransformationUtilsKt.toPx(Integer.valueOf(this.horizontalPaddingBetweenItems / 2));
        } else {
            outRect.right = TransformationUtilsKt.toPx(Integer.valueOf(this.horizontalPaddingBetweenItems / 2));
            outRect.left = TransformationUtilsKt.toPx(Integer.valueOf(this.horizontalPaddingBetweenItems / 2));
        }
    }
}
