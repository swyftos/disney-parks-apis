package com.disney.wdpro.support.dashboard;

import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0013\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0016\u0010\u0017\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/support/dashboard/SnapScrollListener;", "Landroidx/recyclerview/widget/RecyclerView$v;", "Lcom/disney/wdpro/support/dashboard/OnSnapPositionChangeListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/disney/wdpro/support/dashboard/FirstItemSnapHelper;", "snapHelper", "<init>", "(Lcom/disney/wdpro/support/dashboard/OnSnapPositionChangeListener;Lcom/disney/wdpro/support/dashboard/FirstItemSnapHelper;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "notifySnapPositionChange", "(Landroidx/recyclerview/widget/RecyclerView;)V", "", "newState", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", "dx", "dy", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "Lcom/disney/wdpro/support/dashboard/OnSnapPositionChangeListener;", "Lcom/disney/wdpro/support/dashboard/FirstItemSnapHelper;", "snapPosition", "I", "", "hasScrolled", "Z", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SnapScrollListener extends RecyclerView.v {
    public static final int $stable = 8;
    private boolean hasScrolled;
    private final OnSnapPositionChangeListener listener;
    private final FirstItemSnapHelper snapHelper;
    private int snapPosition;

    public SnapScrollListener(OnSnapPositionChangeListener onSnapPositionChangeListener, FirstItemSnapHelper firstItemSnapHelper) {
        Intrinsics.checkNotNullParameter(onSnapPositionChangeListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        Intrinsics.checkNotNullParameter(firstItemSnapHelper, "snapHelper");
        this.listener = onSnapPositionChangeListener;
        this.snapHelper = firstItemSnapHelper;
        this.snapPosition = -1;
    }

    private final void notifySnapPositionChange(RecyclerView recyclerView) {
        int snapPosition = this.snapHelper.getSnapPosition(recyclerView);
        if (this.snapPosition != snapPosition) {
            this.listener.onSnapPositionChanged(snapPosition);
            this.snapPosition = snapPosition;
        }
    }

    public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (newState == 0 && this.hasScrolled && this.snapHelper.isItemAtFinalPosition()) {
            notifySnapPositionChange(recyclerView);
        }
    }

    public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, dx, dy);
        if (dx != 0) {
            this.hasScrolled = true;
        }
    }
}
