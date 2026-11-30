package com.disney.wdpro.support.decorators;

import android.content.Context;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.dashboard.CardAdapter;
import com.disney.wdpro.support.dashboard.CardItem;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VerticalModuleItemDecoration.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ(\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/support/decorators/VerticalModuleItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "context", "Landroid/content/Context;", "verticalSpaceHeightTop", "", "verticalSpaceHeightBottom", "horizontalSpaceHeightLeft", "horizontalSpaceHeightRight", "cardAdapter", "Lcom/disney/wdpro/support/dashboard/CardAdapter;", "(Landroid/content/Context;FFFFLcom/disney/wdpro/support/dashboard/CardAdapter;)V", "marginBottom", "", "marginLeft", "marginRight", "marginTop", "getItemOffsets", "", "outRect", "Landroid/graphics/Rect;", "view", "Landroid/view/View;", "parent", "Landroidx/recyclerview/widget/RecyclerView;", "state", "Landroidx/recyclerview/widget/RecyclerView$State;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class VerticalModuleItemDecoration extends RecyclerView.ItemDecoration {
    private final CardAdapter cardAdapter;
    private final Context context;
    private final float horizontalSpaceHeightLeft;
    private final float horizontalSpaceHeightRight;
    private int marginBottom;
    private int marginLeft;
    private int marginRight;
    private int marginTop;
    private final float verticalSpaceHeightBottom;
    private final float verticalSpaceHeightTop;

    public /* synthetic */ VerticalModuleItemDecoration(Context context, float f, float f2, float f3, float f4, CardAdapter cardAdapter, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? 0.0f : f, (i & 4) != 0 ? 0.0f : f2, (i & 8) != 0 ? 0.0f : f3, (i & 16) != 0 ? 0.0f : f4, cardAdapter);
    }

    public VerticalModuleItemDecoration(Context context, float f, float f2, float f3, float f4, CardAdapter cardAdapter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardAdapter, "cardAdapter");
        this.context = context;
        this.verticalSpaceHeightTop = f;
        this.verticalSpaceHeightBottom = f2;
        this.horizontalSpaceHeightLeft = f3;
        this.horizontalSpaceHeightRight = f4;
        this.cardAdapter = cardAdapter;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.marginTop = (int) TypedValue.applyDimension(1, f, displayMetrics);
        this.marginLeft = (int) TypedValue.applyDimension(1, f3, displayMetrics);
        this.marginRight = (int) TypedValue.applyDimension(1, f4, displayMetrics);
        this.marginBottom = (int) TypedValue.applyDimension(1, f2, displayMetrics);
    }

    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.getItemOffsets(outRect, view, parent, state);
        if (CardItem.Template.values()[this.cardAdapter.getItemViewType(parent.getChildAdapterPosition(view))] == CardItem.Template.VERTICAL_MODULE) {
            outRect.setEmpty();
            outRect.bottom = this.marginBottom / 2;
        } else {
            outRect.bottom = this.marginBottom;
            outRect.top = this.marginTop;
            outRect.left = this.marginLeft;
            outRect.right = this.marginRight;
        }
    }
}
