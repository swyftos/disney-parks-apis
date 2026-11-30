package com.disney.wdpro.ma.orion.ui.experiences.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010!¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/views/MADividerItemDecoration;", "Landroidx/recyclerview/widget/i;", "Landroid/content/Context;", "context", "", "dividerHeightResId", "Landroid/graphics/drawable/Drawable;", "divider", "", "viewTypeToDividerHeightResIdMap", "<init>", "(Landroid/content/Context;ILandroid/graphics/drawable/Drawable;Ljava/util/Map;)V", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "viewType", "position", "getDividerHeight", "(Landroidx/recyclerview/widget/RecyclerView;II)I", "Landroid/graphics/Canvas;", "c", "Landroidx/recyclerview/widget/RecyclerView$c0;", "state", "", "onDraw", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$c0;)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$c0;)V", "I", "Landroid/graphics/drawable/Drawable;", "Ljava/util/Map;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MADividerItemDecoration extends i {
    public static final int $stable = 8;

    @NotNull
    private final Drawable divider;
    private final int dividerHeightResId;

    @NotNull
    private final Map<Integer, Integer> viewTypeToDividerHeightResIdMap;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MADividerItemDecoration(@NotNull Context context, int i, @NotNull Drawable drawable, @NotNull Map<Integer, Integer> map) {
        super(context, 1);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(drawable, "divider");
        Intrinsics.checkNotNullParameter(map, "viewTypeToDividerHeightResIdMap");
        this.dividerHeightResId = i;
        this.divider = drawable;
        this.viewTypeToDividerHeightResIdMap = map;
    }

    private final int getDividerHeight(RecyclerView parent, int viewType, int position) {
        int dividerDecorationHeight;
        Integer num = this.viewTypeToDividerHeightResIdMap.get(Integer.valueOf(viewType));
        MADividerItemDecorationAdapter adapter = parent.getAdapter();
        if (!(adapter instanceof MADividerItemDecorationAdapter) || (dividerDecorationHeight = adapter.getDividerDecorationHeight(position)) == -1) {
            return num != null ? parent.getResources().getDimensionPixelSize(num.intValue()) : parent.getResources().getDimensionPixelSize(this.dividerHeightResId);
        }
        return dividerDecorationHeight;
    }

    public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.c0 state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        RecyclerView.q layoutManager = parent.getLayoutManager();
        if (layoutManager != null) {
            int itemViewType = layoutManager.getItemViewType(view);
            RecyclerView.q layoutManager2 = parent.getLayoutManager();
            if (layoutManager2 != null) {
                outRect.set(0, 0, 0, getDividerHeight(parent, itemViewType, layoutManager2.getPosition(view)));
            }
        }
    }

    public void onDraw(@NotNull Canvas c, @NotNull RecyclerView parent, @NotNull RecyclerView.c0 state) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int paddingLeft = parent.getPaddingLeft();
        int width = parent.getWidth() - parent.getPaddingRight();
        int childCount = parent.getChildCount() - 1;
        for (int i = 0; i < childCount; i++) {
            View childAt = parent.getChildAt(i);
            RecyclerView.q layoutManager = parent.getLayoutManager();
            if (layoutManager == null) {
                return;
            }
            int itemViewType = layoutManager.getItemViewType(childAt);
            RecyclerView.q layoutManager2 = parent.getLayoutManager();
            if (layoutManager2 == null) {
                return;
            }
            int position = layoutManager2.getPosition(childAt);
            RecyclerView.r layoutParams = childAt.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            this.divider.setBounds(paddingLeft, bottom, width, getDividerHeight(parent, itemViewType, position) + bottom);
            this.divider.draw(c);
        }
    }

    public /* synthetic */ MADividerItemDecoration(Context context, int i, Drawable drawable, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, i, drawable, (i2 & 8) != 0 ? MapsKt.emptyMap() : map);
    }
}
