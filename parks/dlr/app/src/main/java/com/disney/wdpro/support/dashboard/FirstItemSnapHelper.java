package com.disney.wdpro.support.dashboard;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.u;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0016\u001a\u0004\u0018\u00010\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u001e\u0010\u001fR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010 R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010!¨\u0006\""}, d2 = {"Lcom/disney/wdpro/support/dashboard/FirstItemSnapHelper;", "Landroidx/recyclerview/widget/q;", "<init>", "()V", "Landroidx/recyclerview/widget/RecyclerView$q;", "layoutManager", "Landroidx/recyclerview/widget/u;", "getOrientationHelper", "(Landroidx/recyclerview/widget/RecyclerView$q;)Landroidx/recyclerview/widget/u;", "helper", "Landroid/view/View;", "findFirstView", "(Landroidx/recyclerview/widget/RecyclerView$q;Landroidx/recyclerview/widget/u;)Landroid/view/View;", "targetView", "", "distanceToStart", "(Landroid/view/View;Landroidx/recyclerview/widget/u;)I", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "attachToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "findSnapView", "(Landroidx/recyclerview/widget/RecyclerView$q;)Landroid/view/View;", "", "calculateDistanceToFinalSnap", "(Landroidx/recyclerview/widget/RecyclerView$q;Landroid/view/View;)[I", "", "isItemAtFinalPosition", "()Z", "getSnapPosition", "(Landroidx/recyclerview/widget/RecyclerView;)I", "Landroidx/recyclerview/widget/u;", "Landroidx/recyclerview/widget/RecyclerView;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FirstItemSnapHelper extends androidx.recyclerview.widget.q {
    public static final int $stable = 8;

    @Nullable
    private u helper;
    private RecyclerView recyclerView;

    private final int distanceToStart(View targetView, u helper) {
        return helper.g(targetView) - helper.n();
    }

    private final View findFirstView(RecyclerView.q layoutManager, u helper) {
        int childCount;
        View view = null;
        if (layoutManager == null || (childCount = layoutManager.getChildCount()) == 0) {
            return null;
        }
        int iN = helper.n();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = layoutManager.getChildAt(i2);
            int iAbs = Math.abs(helper.g(childAt) - iN);
            if (iAbs < i) {
                view = childAt;
                i = iAbs;
            }
        }
        return view;
    }

    private final u getOrientationHelper(RecyclerView.q layoutManager) {
        u uVar = this.helper;
        if ((uVar != null ? uVar.k() : null) != layoutManager) {
            this.helper = u.a(layoutManager);
        }
        u uVar2 = this.helper;
        Intrinsics.checkNotNull(uVar2);
        return uVar2;
    }

    public void attachToRecyclerView(@Nullable RecyclerView recyclerView) {
        if (recyclerView != null) {
            super/*androidx.recyclerview.widget.z*/.attachToRecyclerView(recyclerView);
            this.recyclerView = recyclerView;
        }
    }

    @NotNull
    public int[] calculateDistanceToFinalSnap(@NotNull RecyclerView.q layoutManager, @NotNull View targetView) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        return new int[]{distanceToStart(targetView, getOrientationHelper(layoutManager)), 0};
    }

    @Nullable
    public View findSnapView(@Nullable RecyclerView.q layoutManager) {
        return findFirstView(layoutManager, getOrientationHelper(layoutManager));
    }

    public final int getSnapPosition(@NotNull RecyclerView recyclerView) {
        View viewFindSnapView;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.q layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || (viewFindSnapView = findSnapView(layoutManager)) == null) {
            return -1;
        }
        return layoutManager.getPosition(viewFindSnapView);
    }

    public final boolean isItemAtFinalPosition() {
        Integer numFirstOrNull;
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        RecyclerView.q layoutManager = recyclerView.getLayoutManager();
        if (layoutManager != null) {
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager != null && linearLayoutManager.findLastCompletelyVisibleItemPosition() == linearLayoutManager.getItemCount() - 1) {
                return true;
            }
            View viewFindSnapView = findSnapView(layoutManager);
            if (viewFindSnapView != null && (numFirstOrNull = ArraysKt.firstOrNull(calculateDistanceToFinalSnap(layoutManager, viewFindSnapView))) != null && numFirstOrNull.intValue() == 0) {
                return true;
            }
        }
        return false;
    }
}
