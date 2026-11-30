package com.disney.cruise.disneycruise.feature.menu.scroll;

import android.content.Context;
import androidx.recyclerview.widget.LinearSmoothScroller;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiningMenuDetailsLinearSmoothScroller.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001\u001cB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\u0011\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/menu/scroll/DiningMenuDetailsLinearSmoothScroller;", "Landroidx/recyclerview/widget/LinearSmoothScroller;", "", "scrollOffsetToTop", "Landroid/content/Context;", "context", "Lcom/disney/cruise/disneycruise/feature/menu/scroll/DiningMenuDetailsLinearSmoothScroller$SmoothScrollerStopListener;", "smoothScrollerStopListener", "<init>", "(ILandroid/content/Context;Lcom/disney/cruise/disneycruise/feature/menu/scroll/DiningMenuDetailsLinearSmoothScroller$SmoothScrollerStopListener;)V", "getVerticalSnapPreference", "()I", "viewStart", "viewEnd", "boxStart", "boxEnd", "snapPreference", "calculateDtToFit", "(IIIII)I", "", "onStop", "()V", "I", "Lcom/disney/cruise/disneycruise/feature/menu/scroll/DiningMenuDetailsLinearSmoothScroller$SmoothScrollerStopListener;", "getSmoothScrollerStopListener", "()Lcom/disney/cruise/disneycruise/feature/menu/scroll/DiningMenuDetailsLinearSmoothScroller$SmoothScrollerStopListener;", "setSmoothScrollerStopListener", "(Lcom/disney/cruise/disneycruise/feature/menu/scroll/DiningMenuDetailsLinearSmoothScroller$SmoothScrollerStopListener;)V", "SmoothScrollerStopListener", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DiningMenuDetailsLinearSmoothScroller extends LinearSmoothScroller {
    private final int scrollOffsetToTop;
    private SmoothScrollerStopListener smoothScrollerStopListener;

    /* JADX INFO: compiled from: DiningMenuDetailsLinearSmoothScroller.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/menu/scroll/DiningMenuDetailsLinearSmoothScroller$SmoothScrollerStopListener;", "", "onSmoothScrollStops", "", "targetedPosition", "", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface SmoothScrollerStopListener {
        void onSmoothScrollStops(int targetedPosition);
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    protected int getVerticalSnapPreference() {
        return -1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiningMenuDetailsLinearSmoothScroller(int i, Context context, SmoothScrollerStopListener smoothScrollerStopListener) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.scrollOffsetToTop = i;
        this.smoothScrollerStopListener = smoothScrollerStopListener;
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    public int calculateDtToFit(int viewStart, int viewEnd, int boxStart, int boxEnd, int snapPreference) {
        return this.scrollOffsetToTop + super.calculateDtToFit(viewStart, viewEnd, boxStart, boxEnd, snapPreference);
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
    protected void onStop() {
        super.onStop();
        SmoothScrollerStopListener smoothScrollerStopListener = this.smoothScrollerStopListener;
        if (smoothScrollerStopListener != null) {
            smoothScrollerStopListener.onSmoothScrollStops(getTargetPosition());
        }
    }
}
