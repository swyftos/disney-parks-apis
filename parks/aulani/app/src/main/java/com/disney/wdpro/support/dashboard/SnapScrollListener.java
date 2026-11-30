package com.disney.wdpro.support.dashboard;

import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SnapScrollListener.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0018\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\nH\u0016J \u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\nH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/support/dashboard/SnapScrollListener;", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/disney/wdpro/support/dashboard/OnSnapPositionChangeListener;", "snapHelper", "Lcom/disney/wdpro/support/dashboard/FirstItemSnapHelper;", "(Lcom/disney/wdpro/support/dashboard/OnSnapPositionChangeListener;Lcom/disney/wdpro/support/dashboard/FirstItemSnapHelper;)V", "hasScrolled", "", "snapPosition", "", "notifySnapPositionChange", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "onScrollStateChanged", "newState", "onScrolled", "dx", "dy", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SnapScrollListener extends RecyclerView.OnScrollListener {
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

    private final void notifySnapPositionChange(RecyclerView recyclerView) {
        int snapPosition = this.snapHelper.getSnapPosition(recyclerView);
        if (this.snapPosition != snapPosition) {
            this.listener.onSnapPositionChanged(snapPosition);
            this.snapPosition = snapPosition;
        }
    }
}
