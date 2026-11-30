package com.disney.hkdlcore.extensions;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/hkdlcore/extensions/GridMarginDecoration;", "Landroidx/recyclerview/widget/RecyclerView$p;", C4Constants.LogDomain.DEFAULT, "spacing", "<init>", "(I)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$b0;", "state", C4Constants.LogDomain.DEFAULT, "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$b0;)V", "I", "getSpacing", "()I", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class GridMarginDecoration extends RecyclerView.p {
    public static final int $stable = 8;
    private final int spacing;

    public GridMarginDecoration(int i) {
        this.spacing = i;
    }

    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.b0 state) {
        int iE;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        GridLayoutManager layoutManager = parent.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            iE = layoutManager.A();
        } else {
            iE = layoutManager instanceof StaggeredGridLayoutManager ? ((StaggeredGridLayoutManager) layoutManager).E() : 1;
        }
        int width = (parent.getWidth() / iE) - ((int) ((parent.getWidth() - (this.spacing * (iE - 1))) / iE));
        RecyclerView.r layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        int iA = layoutParams.a();
        outRect.top = iA < iE ? 0 : this.spacing;
        outRect.bottom = 0;
        int i = iA % iE;
        if (i == 0) {
            outRect.left = 0;
            outRect.right = width;
        } else if ((iA + 1) % iE == 0) {
            outRect.left = width;
            outRect.right = 0;
        } else {
            boolean z = i == 1;
            boolean z2 = i == iE + (-2);
            outRect.left = z ? this.spacing - width : this.spacing / 2;
            outRect.right = z2 ? this.spacing - width : this.spacing / 2;
        }
    }

    public final int getSpacing() {
        return this.spacing;
    }
}
