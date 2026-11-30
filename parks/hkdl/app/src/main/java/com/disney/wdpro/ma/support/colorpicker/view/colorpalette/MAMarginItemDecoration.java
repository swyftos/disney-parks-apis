package com.disney.wdpro.ma.support.colorpicker.view.colorpalette;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAMarginItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$p;", "Landroid/graphics/Rect;", "rect", "<init>", "(Landroid/graphics/Rect;)V", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroid/view/View;", "view", MMEConstants.EMPTY, "checkIfViewIsLastItem", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)Z", "outRect", "Landroidx/recyclerview/widget/RecyclerView$b0;", "state", MMEConstants.EMPTY, "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$b0;)V", "Landroid/graphics/Rect;", MMEConstants.EMPTY, "lowestMarginOverride", "I", "getLowestMarginOverride", "()I", "setLowestMarginOverride", "(I)V", "ma-color-picker_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class MAMarginItemDecoration extends RecyclerView.p {
    private int lowestMarginOverride;
    private final Rect rect;

    public MAMarginItemDecoration(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        this.rect = rect;
    }

    private final boolean checkIfViewIsLastItem(RecyclerView parent, View view) {
        int iX0 = parent.x0(view);
        RecyclerView.h adapter = parent.getAdapter();
        return iX0 == (adapter != null ? adapter.getItemCount() : 1) - 1;
    }

    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.b0 state) {
        int i;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        if (parent.x0(view) == 0) {
            outRect.top = this.rect.top;
        }
        Rect rect = this.rect;
        outRect.left = rect.left;
        outRect.right = rect.right;
        if (!checkIfViewIsLastItem(parent, view) || (i = this.lowestMarginOverride) == 0) {
            i = this.rect.bottom;
        }
        outRect.bottom = i;
    }

    public final int getLowestMarginOverride() {
        return this.lowestMarginOverride;
    }

    public final void setLowestMarginOverride(int i) {
        this.lowestMarginOverride = i;
    }
}
