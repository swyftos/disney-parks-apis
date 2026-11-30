package com.disney.wdpro.ma.support.list_ui.adapter;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.disney.wdpro.dlog.DLog;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jivesoftware.smackx.jingle_filetransfer.element.Range;

/* JADX INFO: compiled from: MAStickyHeaderLinearLayoutManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0002mnJ\u001d\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0017\u001a\u00020\u00042\n\u0010\u0015\u001a\u00060\u0013R\u00020\u00142\u0006\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u0019\u001a\u00020\u00042\n\u0010\u0015\u001a\u00060\u0013R\u00020\u00142\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010\u001d\u001a\u00020\u00042\n\u0010\u0015\u001a\u00060\u0013R\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010!\u001a\u00020\u00042\f\u0010\u0015\u001a\b\u0018\u00010\u0013R\u00020\u0014H\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010&\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u001bH\u0002¢\u0006\u0004\b(\u0010)J!\u0010-\u001a\u00020,2\u0006\u0010*\u001a\u00020\u001b2\b\u0010+\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b-\u0010.J!\u0010/\u001a\u00020,2\u0006\u0010*\u001a\u00020\u001b2\b\u0010+\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b/\u0010.J\u0017\u00100\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b2\u00101J\u0017\u00103\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b3\u00101J\u001f\u00104\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\u00042\u0006\u00106\u001a\u00020\u0014H\u0016¢\u0006\u0004\b7\u00108J+\u0010:\u001a\u00020\u00042\f\u00109\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b=\u0010>J\u0019\u0010@\u001a\u00020\u00042\b\u0010?\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\b@\u0010AJ-\u0010D\u001a\u00020\u00072\u0006\u0010B\u001a\u00020\u00072\n\u0010\u0015\u001a\u00060\u0013R\u00020\u00142\b\u0010?\u001a\u0004\u0018\u00010CH\u0016¢\u0006\u0004\bD\u0010EJ-\u0010G\u001a\u00020\u00072\u0006\u0010F\u001a\u00020\u00072\n\u0010\u0015\u001a\u00060\u0013R\u00020\u00142\b\u0010?\u001a\u0004\u0018\u00010CH\u0016¢\u0006\u0004\bG\u0010EJ#\u0010H\u001a\u00020\u00042\n\u0010\u0015\u001a\u00060\u0013R\u00020\u00142\u0006\u0010?\u001a\u00020CH\u0016¢\u0006\u0004\bH\u0010IJ\u0017\u0010J\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\bJ\u0010KJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u00105J+\u0010L\u001a\u00020\u00042\b\u00106\u001a\u0004\u0018\u00010\u00142\b\u0010?\u001a\u0004\u0018\u00010C2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\u00020\u00072\u0006\u0010?\u001a\u00020CH\u0016¢\u0006\u0004\bN\u0010OJ\u0017\u0010P\u001a\u00020\u00072\u0006\u0010?\u001a\u00020CH\u0016¢\u0006\u0004\bP\u0010OJ\u0017\u0010Q\u001a\u00020\u00072\u0006\u0010?\u001a\u00020CH\u0016¢\u0006\u0004\bQ\u0010OJ\u0017\u0010R\u001a\u00020\u00072\u0006\u0010?\u001a\u00020CH\u0016¢\u0006\u0004\bR\u0010OJ\u0017\u0010S\u001a\u00020\u00072\u0006\u0010?\u001a\u00020CH\u0016¢\u0006\u0004\bS\u0010OJ\u0017\u0010T\u001a\u00020\u00072\u0006\u0010?\u001a\u00020CH\u0016¢\u0006\u0004\bT\u0010OJ\u0019\u0010W\u001a\u0004\u0018\u00010V2\u0006\u0010U\u001a\u00020\u0007H\u0016¢\u0006\u0004\bW\u0010XJ5\u0010[\u001a\u0004\u0018\u00010\u001b2\u0006\u0010Y\u001a\u00020\u001b2\u0006\u0010Z\u001a\u00020\u00072\n\u0010\u0015\u001a\u00060\u0013R\u00020\u00142\u0006\u0010?\u001a\u00020CH\u0016¢\u0006\u0004\b[\u0010\\R\u001c\u0010]\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010_\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010a\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010`R\u001a\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00070b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010f\u001a\u00060eR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010hR\u0016\u0010i\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010k\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010jR\u0016\u0010l\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010j¨\u0006o"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/MAStickyHeaderLinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "newAdapter", "", "setAdapter", "(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V", "", "position", Range.ATTR_OFFSET, "", "adjustForStickyHeader", "scrollToPositionWithOffset", "(IIZ)V", "T", "Lkotlin/Function0;", "operation", "restoreView", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Landroidx/recyclerview/widget/RecyclerView$Recycler;", "Landroidx/recyclerview/widget/RecyclerView;", "recycler", "layout", "updateStickyHeader", "(Landroidx/recyclerview/widget/RecyclerView$Recycler;Z)V", "createStickyHeader", "(Landroidx/recyclerview/widget/RecyclerView$Recycler;I)V", "Landroid/view/View;", "stickyHeader", "bindStickyHeader", "(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroid/view/View;I)V", "measureAndLayout", "(Landroid/view/View;)V", "scrapStickyHeader", "(Landroidx/recyclerview/widget/RecyclerView$Recycler;)V", "view", "Landroidx/recyclerview/widget/RecyclerView$LayoutParams;", "params", "isViewValidAnchor", "(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$LayoutParams;)Z", "isViewOnBoundary", "(Landroid/view/View;)Z", "headerView", "nextHeaderView", "", "getY", "(Landroid/view/View;Landroid/view/View;)F", "getX", "findHeaderIndex", "(I)I", "findHeaderIndexOrBefore", "findHeaderIndexOrNext", "setScrollState", "(II)V", "recyclerView", "onAttachedToWindow", "(Landroidx/recyclerview/widget/RecyclerView;)V", "oldAdapter", "onAdapterChanged", "(Landroidx/recyclerview/widget/RecyclerView$Adapter;Landroidx/recyclerview/widget/RecyclerView$Adapter;)V", "Landroid/os/Parcelable;", "onSaveInstanceState", "()Landroid/os/Parcelable;", "state", "onRestoreInstanceState", "(Landroid/os/Parcelable;)V", "dy", "Landroidx/recyclerview/widget/RecyclerView$State;", "scrollVerticallyBy", "(ILandroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)I", "dx", "scrollHorizontallyBy", "onLayoutChildren", "(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)V", "scrollToPosition", "(I)V", "smoothScrollToPosition", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;I)V", "computeVerticalScrollExtent", "(Landroidx/recyclerview/widget/RecyclerView$State;)I", "computeVerticalScrollOffset", "computeVerticalScrollRange", "computeHorizontalScrollExtent", "computeHorizontalScrollOffset", "computeHorizontalScrollRange", "targetPosition", "Landroid/graphics/PointF;", "computeScrollVectorForPosition", "(I)Landroid/graphics/PointF;", "focused", "focusDirection", "onFocusSearchFailed", "(Landroid/view/View;ILandroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)Landroid/view/View;", "adapter", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "translationX", CoreConstants.Wrapper.Type.FLUTTER, "translationY", "", "headerPositions", "Ljava/util/List;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/MAStickyHeaderLinearLayoutManager$HeaderPositionsAdapterDataObserver;", "headerPositionsObserver", "Lcom/disney/wdpro/ma/support/list_ui/adapter/MAStickyHeaderLinearLayoutManager$HeaderPositionsAdapterDataObserver;", "Landroid/view/View;", "stickyHeaderPosition", "I", "scrollPosition", "scrollOffset", "HeaderPositionsAdapterDataObserver", "SavedState", "ma-list-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAStickyHeaderLinearLayoutManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAStickyHeaderLinearLayoutManager.kt\ncom/disney/wdpro/ma/support/list_ui/adapter/MAStickyHeaderLinearLayoutManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,747:1\n1#2:748\n*E\n"})
public final class MAStickyHeaderLinearLayoutManager extends LinearLayoutManager {
    private RecyclerView.Adapter<?> adapter;
    private final List<Integer> headerPositions;
    private final HeaderPositionsAdapterDataObserver headerPositionsObserver;
    private int scrollOffset;
    private int scrollPosition;
    private View stickyHeader;
    private int stickyHeaderPosition;
    private float translationX;
    private float translationY;

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToWindow(recyclerView);
        setAdapter(recyclerView.getAdapter());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAdapterChanged(RecyclerView.Adapter<?> oldAdapter, RecyclerView.Adapter<?> newAdapter) {
        super.onAdapterChanged(oldAdapter, newAdapter);
        setAdapter(newAdapter);
    }

    private final void setAdapter(RecyclerView.Adapter<?> newAdapter) {
        RecyclerView.Adapter<?> adapter = this.adapter;
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver(this.headerPositionsObserver);
        }
        if (newAdapter instanceof MAStickyHeaderAdapter) {
            this.adapter = newAdapter;
            if (newAdapter != null) {
                newAdapter.registerAdapterDataObserver(this.headerPositionsObserver);
            }
            this.headerPositionsObserver.onChanged();
            return;
        }
        this.adapter = null;
        this.headerPositions.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        return new SavedState(super.onSaveInstanceState(), this.scrollPosition, this.scrollOffset);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable state) {
        SavedState savedState = state instanceof SavedState ? (SavedState) state : null;
        if (savedState != null) {
            this.scrollPosition = savedState.getScrollPosition();
            this.scrollOffset = savedState.getScrollOffset();
            super.onRestoreInstanceState(savedState.getSuperState());
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(final int dy, final RecyclerView.Recycler recycler, final RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        int iIntValue = ((Number) restoreView(new Function0<Integer>() { // from class: com.disney.wdpro.ma.support.list_ui.adapter.MAStickyHeaderLinearLayoutManager$scrollVerticallyBy$scrolled$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                return Integer.valueOf(super/*androidx.recyclerview.widget.LinearLayoutManager*/.scrollVerticallyBy(dy, recycler, state));
            }
        })).intValue();
        if (iIntValue != 0) {
            updateStickyHeader(recycler, false);
        }
        return iIntValue;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(final int dx, final RecyclerView.Recycler recycler, final RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        int iIntValue = ((Number) restoreView(new Function0<Integer>() { // from class: com.disney.wdpro.ma.support.list_ui.adapter.MAStickyHeaderLinearLayoutManager$scrollHorizontallyBy$scrolled$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                return Integer.valueOf(super/*androidx.recyclerview.widget.LinearLayoutManager*/.scrollHorizontallyBy(dx, recycler, state));
            }
        })).intValue();
        if (iIntValue != 0) {
            updateStickyHeader(recycler, false);
        }
        return iIntValue;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(final RecyclerView.Recycler recycler, final RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        restoreView(new Function0<Unit>() { // from class: com.disney.wdpro.ma.support.list_ui.adapter.MAStickyHeaderLinearLayoutManager.onLayoutChildren.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MAStickyHeaderLinearLayoutManager.super.onLayoutChildren(recycler, state);
            }
        });
        if (state.isPreLayout()) {
            return;
        }
        updateStickyHeader(recycler, true);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int position) {
        scrollToPositionWithOffset(position, Integer.MIN_VALUE);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void scrollToPositionWithOffset(int position, int offset) {
        scrollToPositionWithOffset(position, offset, true);
    }

    private final void scrollToPositionWithOffset(int position, int offset, boolean adjustForStickyHeader) {
        setScrollState(-1, Integer.MIN_VALUE);
        if (!adjustForStickyHeader) {
            super.scrollToPositionWithOffset(position, offset);
            return;
        }
        int iFindHeaderIndexOrBefore = findHeaderIndexOrBefore(position);
        if (iFindHeaderIndexOrBefore == -1 || findHeaderIndex(position) != -1) {
            super.scrollToPositionWithOffset(position, offset);
            return;
        }
        int i = position - 1;
        if (findHeaderIndex(i) != -1) {
            super.scrollToPositionWithOffset(i, offset);
            return;
        }
        if (this.stickyHeader != null && iFindHeaderIndexOrBefore == findHeaderIndex(this.stickyHeaderPosition)) {
            if (offset == Integer.MIN_VALUE) {
                offset = 0;
            }
            View view = this.stickyHeader;
            Intrinsics.checkNotNull(view);
            super.scrollToPositionWithOffset(position, offset + view.getHeight());
            return;
        }
        setScrollState(position, offset);
        super.scrollToPositionWithOffset(position, offset);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(final RecyclerView recyclerView, RecyclerView.State state, final int position) {
        final Context context = recyclerView != null ? recyclerView.getContext() : null;
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: com.disney.wdpro.ma.support.list_ui.adapter.MAStickyHeaderLinearLayoutManager$smoothScrollToPosition$smoothScroller$1
            private boolean scrollOnceMore;

            @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
            protected void onTargetFound(View targetView, RecyclerView.State state2, RecyclerView.SmoothScroller.Action action) {
                RecyclerView recyclerView2;
                Intrinsics.checkNotNullParameter(targetView, "targetView");
                Intrinsics.checkNotNullParameter(state2, "state");
                Intrinsics.checkNotNullParameter(action, "action");
                super.onTargetFound(targetView, state2, action);
                if (this.scrollOnceMore || (recyclerView2 = recyclerView) == null) {
                    return;
                }
                recyclerView2.smoothScrollToPosition(position);
            }
        };
        linearSmoothScroller.setTargetPosition(position);
        startSmoothScroll(linearSmoothScroller);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(final RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return ((Number) restoreView(new Function0<Integer>() { // from class: com.disney.wdpro.ma.support.list_ui.adapter.MAStickyHeaderLinearLayoutManager.computeVerticalScrollExtent.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                return Integer.valueOf(MAStickyHeaderLinearLayoutManager.super.computeVerticalScrollExtent(state));
            }
        })).intValue();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(final RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return ((Number) restoreView(new Function0<Integer>() { // from class: com.disney.wdpro.ma.support.list_ui.adapter.MAStickyHeaderLinearLayoutManager.computeVerticalScrollOffset.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                return Integer.valueOf(MAStickyHeaderLinearLayoutManager.super.computeVerticalScrollOffset(state));
            }
        })).intValue();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(final RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return ((Number) restoreView(new Function0<Integer>() { // from class: com.disney.wdpro.ma.support.list_ui.adapter.MAStickyHeaderLinearLayoutManager.computeVerticalScrollRange.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                return Integer.valueOf(MAStickyHeaderLinearLayoutManager.super.computeVerticalScrollRange(state));
            }
        })).intValue();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollExtent(final RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return ((Number) restoreView(new Function0<Integer>() { // from class: com.disney.wdpro.ma.support.list_ui.adapter.MAStickyHeaderLinearLayoutManager.computeHorizontalScrollExtent.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                return Integer.valueOf(MAStickyHeaderLinearLayoutManager.super.computeHorizontalScrollExtent(state));
            }
        })).intValue();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(final RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return ((Number) restoreView(new Function0<Integer>() { // from class: com.disney.wdpro.ma.support.list_ui.adapter.MAStickyHeaderLinearLayoutManager.computeHorizontalScrollOffset.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                return Integer.valueOf(MAStickyHeaderLinearLayoutManager.super.computeHorizontalScrollOffset(state));
            }
        })).intValue();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(final RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return ((Number) restoreView(new Function0<Integer>() { // from class: com.disney.wdpro.ma.support.list_ui.adapter.MAStickyHeaderLinearLayoutManager.computeHorizontalScrollRange.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                return Integer.valueOf(MAStickyHeaderLinearLayoutManager.super.computeHorizontalScrollRange(state));
            }
        })).intValue();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public PointF computeScrollVectorForPosition(final int targetPosition) {
        return (PointF) restoreView(new Function0<PointF>() { // from class: com.disney.wdpro.ma.support.list_ui.adapter.MAStickyHeaderLinearLayoutManager.computeScrollVectorForPosition.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final PointF invoke() {
                return MAStickyHeaderLinearLayoutManager.super.computeScrollVectorForPosition(targetPosition);
            }
        });
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View onFocusSearchFailed(final View focused, final int focusDirection, final RecyclerView.Recycler recycler, final RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(focused, "focused");
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        return (View) restoreView(new Function0<View>() { // from class: com.disney.wdpro.ma.support.list_ui.adapter.MAStickyHeaderLinearLayoutManager.onFocusSearchFailed.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final View invoke() {
                return MAStickyHeaderLinearLayoutManager.super.onFocusSearchFailed(focused, focusDirection, recycler, state);
            }
        });
    }

    private final <T> T restoreView(Function0<? extends T> operation) {
        View view = this.stickyHeader;
        if (view != null) {
            detachView(view);
        }
        T tInvoke = operation.invoke();
        View view2 = this.stickyHeader;
        if (view2 != null) {
            attachView(view2);
        }
        return tInvoke;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0084  */
    /* JADX WARN: Code duplicated, block: B:43:0x009b  */
    private final void updateStickyHeader(RecyclerView.Recycler recycler, boolean layout) {
        View view;
        View childAt;
        int viewAdapterPosition;
        View childAt2;
        int size = this.headerPositions.size();
        int childCount = getChildCount();
        if (size > 0 && childCount > 0) {
            int i = 0;
            while (true) {
                view = null;
                if (i >= childCount) {
                    childAt = null;
                    viewAdapterPosition = -1;
                    i = -1;
                    break;
                }
                childAt = getChildAt(i);
                Intrinsics.checkNotNull(childAt);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
                if (isViewValidAnchor(childAt, layoutParams2)) {
                    viewAdapterPosition = layoutParams2.getViewAdapterPosition();
                    break;
                }
                i++;
            }
            if (childAt != null && viewAdapterPosition != -1) {
                int iFindHeaderIndexOrBefore = findHeaderIndexOrBefore(viewAdapterPosition);
                int iIntValue = iFindHeaderIndexOrBefore != -1 ? this.headerPositions.get(iFindHeaderIndexOrBefore).intValue() : -1;
                int i2 = iFindHeaderIndexOrBefore + 1;
                int iIntValue2 = size > i2 ? this.headerPositions.get(i2).intValue() : -1;
                if (iIntValue != -1 && ((iIntValue != viewAdapterPosition || isViewOnBoundary(childAt)) && iIntValue2 != iIntValue + 1)) {
                    View view2 = this.stickyHeader;
                    if (view2 != null) {
                        RecyclerView.Adapter<?> adapter = this.adapter;
                        if (adapter != null) {
                            Intrinsics.checkNotNull(view2);
                            if (getItemViewType(view2) != adapter.getItemViewType(iIntValue)) {
                                scrapStickyHeader(recycler);
                            }
                        } else {
                            scrapStickyHeader(recycler);
                        }
                    }
                    if (this.stickyHeader == null) {
                        createStickyHeader(recycler, iIntValue);
                    }
                    if (layout) {
                        View view3 = this.stickyHeader;
                        Intrinsics.checkNotNull(view3);
                        bindStickyHeader(recycler, view3, iIntValue);
                    } else {
                        View view4 = this.stickyHeader;
                        Intrinsics.checkNotNull(view4);
                        if (getPosition(view4) != iIntValue) {
                            View view5 = this.stickyHeader;
                            Intrinsics.checkNotNull(view5);
                            bindStickyHeader(recycler, view5, iIntValue);
                        }
                    }
                    View view6 = this.stickyHeader;
                    if (view6 != null) {
                        if (iIntValue2 != -1 && (childAt2 = getChildAt(i + (iIntValue2 - viewAdapterPosition))) != this.stickyHeader) {
                            view = childAt2;
                        }
                        view6.setTranslationX(getX(view6, view));
                        view6.setTranslationY(getY(view6, view));
                        return;
                    }
                    return;
                }
            }
        }
        if (this.stickyHeader != null) {
            scrapStickyHeader(recycler);
        }
    }

    private final void createStickyHeader(RecyclerView.Recycler recycler, int position) {
        try {
            View viewForPosition = recycler.getViewForPosition(position);
            Intrinsics.checkNotNullExpressionValue(viewForPosition, "recycler.getViewForPosition(position)");
            Object obj = this.adapter;
            if (obj != null && (obj instanceof MAStickyHeaderAdapter)) {
                ((MAStickyHeaderAdapter) obj).setupStickyHeaderView(viewForPosition);
            }
            addView(viewForPosition);
            measureAndLayout(viewForPosition);
            ignoreView(viewForPosition);
            this.stickyHeader = viewForPosition;
            this.stickyHeaderPosition = position;
        } catch (Exception e) {
            DLog.e("MAStickyHeaderLinearLayoutManager: Error creating sticky header: " + e, new Object[0]);
        }
    }

    private final void bindStickyHeader(RecyclerView.Recycler recycler, final View stickyHeader, int position) {
        recycler.bindViewToPosition(stickyHeader, position);
        this.stickyHeaderPosition = position;
        measureAndLayout(stickyHeader);
        if (this.scrollPosition != -1) {
            stickyHeader.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.ma.support.list_ui.adapter.MAStickyHeaderLinearLayoutManager.bindStickyHeader.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    stickyHeader.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    if (this.scrollPosition != -1) {
                        MAStickyHeaderLinearLayoutManager mAStickyHeaderLinearLayoutManager = this;
                        mAStickyHeaderLinearLayoutManager.scrollToPositionWithOffset(mAStickyHeaderLinearLayoutManager.scrollPosition, this.scrollOffset);
                        this.setScrollState(-1, Integer.MIN_VALUE);
                    }
                }
            });
        }
    }

    private final void measureAndLayout(View stickyHeader) {
        measureChildWithMargins(stickyHeader, 0, 0);
        if (getOrientation() == 1) {
            stickyHeader.layout(getPaddingLeft(), 0, getWidth() - getPaddingRight(), stickyHeader.getMeasuredHeight());
        } else {
            stickyHeader.layout(0, getPaddingTop(), stickyHeader.getMeasuredWidth(), getHeight() - getPaddingBottom());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scrapStickyHeader(RecyclerView.Recycler recycler) {
        View view = this.stickyHeader;
        if (view == null) {
            return;
        }
        this.stickyHeader = null;
        this.stickyHeaderPosition = -1;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        Object obj = this.adapter;
        if (obj != null && (obj instanceof MAStickyHeaderAdapter)) {
            ((MAStickyHeaderAdapter) obj).teardownStickyHeaderView(view);
        }
        stopIgnoringView(view);
        removeView(view);
        if (recycler != null) {
            recycler.recycleView(view);
        }
    }

    private final boolean isViewValidAnchor(View view, RecyclerView.LayoutParams params) {
        if (!params.isItemRemoved() && !params.isViewInvalid()) {
            if (getOrientation() == 1) {
                if (getReverseLayout()) {
                    return ((float) view.getTop()) + view.getTranslationY() <= ((float) getHeight()) + this.translationY;
                }
                return ((float) view.getBottom()) - view.getTranslationY() >= this.translationY;
            }
            if (getReverseLayout()) {
                return ((float) view.getLeft()) + view.getTranslationX() <= ((float) getWidth()) + this.translationX;
            }
            if (view.getRight() - view.getTranslationX() >= this.translationX) {
                return true;
            }
        }
        return false;
    }

    private final boolean isViewOnBoundary(View view) {
        if (getOrientation() == 1) {
            if (getReverseLayout()) {
                return ((float) view.getBottom()) - view.getTranslationY() > ((float) getHeight()) + this.translationY;
            }
            return ((float) view.getTop()) + view.getTranslationY() < this.translationY;
        }
        if (getReverseLayout()) {
            return ((float) view.getRight()) - view.getTranslationX() > ((float) getWidth()) + this.translationX;
        }
        return ((float) view.getLeft()) + view.getTranslationX() < this.translationX;
    }

    private final float getY(View headerView, View nextHeaderView) {
        if (getOrientation() == 1) {
            float height = this.translationY;
            if (getReverseLayout()) {
                height += getHeight() - headerView.getHeight();
            }
            if (nextHeaderView == null) {
                return height;
            }
            ViewGroup.LayoutParams layoutParams = nextHeaderView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            int i = marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0;
            ViewGroup.LayoutParams layoutParams2 = nextHeaderView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            return getReverseLayout() ? RangesKt.coerceAtLeast(nextHeaderView.getBottom() + i, height) : RangesKt.coerceAtMost((nextHeaderView.getTop() - (marginLayoutParams2 != null ? marginLayoutParams2.topMargin : 0)) - headerView.getHeight(), height);
        }
        return this.translationY;
    }

    private final float getX(View headerView, View nextHeaderView) {
        if (getOrientation() == 0) {
            float width = this.translationX;
            if (getReverseLayout()) {
                width += getWidth() - headerView.getWidth();
            }
            if (nextHeaderView == null) {
                return width;
            }
            ViewGroup.LayoutParams layoutParams = nextHeaderView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            int i = marginLayoutParams != null ? marginLayoutParams.leftMargin : 0;
            ViewGroup.LayoutParams layoutParams2 = nextHeaderView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            return getReverseLayout() ? RangesKt.coerceAtLeast(nextHeaderView.getRight() + (marginLayoutParams2 != null ? marginLayoutParams2.rightMargin : 0), width) : RangesKt.coerceAtMost((nextHeaderView.getLeft() - i) - headerView.getWidth(), width);
        }
        return this.translationX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int findHeaderIndex(int position) {
        int size = this.headerPositions.size() - 1;
        int i = 0;
        while (i <= size) {
            int i2 = (i + size) / 2;
            if (this.headerPositions.get(i2).intValue() > position) {
                size = i2 - 1;
            } else {
                if (this.headerPositions.get(i2).intValue() >= position) {
                    return i2;
                }
                i = i2 + 1;
            }
        }
        return -1;
    }

    private final int findHeaderIndexOrBefore(int position) {
        int size = this.headerPositions.size() - 1;
        int i = 0;
        while (i <= size) {
            int i2 = (i + size) / 2;
            if (this.headerPositions.get(i2).intValue() <= position) {
                if (i2 < this.headerPositions.size() - 1) {
                    int i3 = i2 + 1;
                    if (this.headerPositions.get(i3).intValue() <= position) {
                        i = i3;
                    }
                }
                return i2;
            }
            size = i2 - 1;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int findHeaderIndexOrNext(int position) {
        int size = this.headerPositions.size() - 1;
        int i = 0;
        while (i <= size) {
            int i2 = (i + size) / 2;
            if (i2 > 0) {
                int i3 = i2 - 1;
                if (this.headerPositions.get(i3).intValue() >= position) {
                    size = i3;
                }
            }
            if (this.headerPositions.get(i2).intValue() >= position) {
                return i2;
            }
            i = i2 + 1;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setScrollState(int position, int offset) {
        this.scrollPosition = position;
        this.scrollOffset = offset;
    }

    /* JADX INFO: compiled from: MAStickyHeaderLinearLayoutManager.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0012\u0010\fJ \u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001e\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/MAStickyHeaderLinearLayoutManager$SavedState;", "Landroid/os/Parcelable;", "superState", "", "scrollPosition", "scrollOffset", "<init>", "(Landroid/os/Parcelable;II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Landroid/os/Parcelable;", "getSuperState", "()Landroid/os/Parcelable;", "I", "getScrollPosition", "getScrollOffset", "ma-list-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Creator();
        private final int scrollOffset;
        private final int scrollPosition;
        private final Parcelable superState;

        /* JADX INFO: compiled from: MAStickyHeaderLinearLayoutManager.kt */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<SavedState> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new SavedState(parcel.readParcelable(SavedState.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SavedState)) {
                return false;
            }
            SavedState savedState = (SavedState) other;
            return Intrinsics.areEqual(this.superState, savedState.superState) && this.scrollPosition == savedState.scrollPosition && this.scrollOffset == savedState.scrollOffset;
        }

        public int hashCode() {
            Parcelable parcelable = this.superState;
            return ((((parcelable == null ? 0 : parcelable.hashCode()) * 31) + Integer.hashCode(this.scrollPosition)) * 31) + Integer.hashCode(this.scrollOffset);
        }

        public String toString() {
            return "SavedState(superState=" + this.superState + ", scrollPosition=" + this.scrollPosition + ", scrollOffset=" + this.scrollOffset + ")";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "out");
            parcel.writeParcelable(this.superState, flags);
            parcel.writeInt(this.scrollPosition);
            parcel.writeInt(this.scrollOffset);
        }

        public SavedState(Parcelable parcelable, int i, int i2) {
            this.superState = parcelable;
            this.scrollPosition = i;
            this.scrollOffset = i2;
        }

        public final Parcelable getSuperState() {
            return this.superState;
        }

        public final int getScrollPosition() {
            return this.scrollPosition;
        }

        public final int getScrollOffset() {
            return this.scrollOffset;
        }
    }

    /* JADX INFO: compiled from: MAStickyHeaderLinearLayoutManager.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0082\u0004\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\fJ'\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/MAStickyHeaderLinearLayoutManager$HeaderPositionsAdapterDataObserver;", "Landroidx/recyclerview/widget/RecyclerView$AdapterDataObserver;", "", "index", "", "sortHeaderAtIndex", "(I)V", "onChanged", "()V", "positionStart", "itemCount", "onItemRangeInserted", "(II)V", "onItemRangeRemoved", "fromPosition", "toPosition", "onItemRangeMoved", "(III)V", "ma-list-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private final class HeaderPositionsAdapterDataObserver extends RecyclerView.AdapterDataObserver {
        final /* synthetic */ MAStickyHeaderLinearLayoutManager this$0;

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            DLog.d("Header Positions: onChanged", new Object[0]);
            this.this$0.headerPositions.clear();
            RecyclerView.Adapter adapter = this.this$0.adapter;
            int itemCount = adapter != null ? adapter.getItemCount() : 0;
            Object obj = this.this$0.adapter;
            MAStickyHeaderAdapter mAStickyHeaderAdapter = obj instanceof MAStickyHeaderAdapter ? (MAStickyHeaderAdapter) obj : null;
            for (int i = 0; i < itemCount; i++) {
                if (mAStickyHeaderAdapter != null ? mAStickyHeaderAdapter.isStickyHeader(i) : false) {
                    this.this$0.headerPositions.add(Integer.valueOf(i));
                }
            }
            if (this.this$0.stickyHeader == null || this.this$0.headerPositions.contains(Integer.valueOf(this.this$0.stickyHeaderPosition))) {
                return;
            }
            this.this$0.scrapStickyHeader(null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int positionStart, int itemCount) {
            DLog.d("Header Positions: onItemRangeInserted", new Object[0]);
            int size = this.this$0.headerPositions.size();
            if (size > 0) {
                for (int iFindHeaderIndexOrNext = this.this$0.findHeaderIndexOrNext(positionStart); iFindHeaderIndexOrNext != -1 && iFindHeaderIndexOrNext < size; iFindHeaderIndexOrNext++) {
                    this.this$0.headerPositions.set(iFindHeaderIndexOrNext, Integer.valueOf(((Number) this.this$0.headerPositions.get(iFindHeaderIndexOrNext)).intValue() + itemCount));
                }
            }
            Object obj = this.this$0.adapter;
            MAStickyHeaderAdapter mAStickyHeaderAdapter = obj instanceof MAStickyHeaderAdapter ? (MAStickyHeaderAdapter) obj : null;
            int i = itemCount + positionStart;
            while (positionStart < i) {
                if (mAStickyHeaderAdapter != null ? mAStickyHeaderAdapter.isStickyHeader(positionStart) : false) {
                    int iFindHeaderIndexOrNext2 = this.this$0.findHeaderIndexOrNext(positionStart);
                    if (iFindHeaderIndexOrNext2 != -1) {
                        this.this$0.headerPositions.add(iFindHeaderIndexOrNext2, Integer.valueOf(positionStart));
                    } else {
                        this.this$0.headerPositions.add(Integer.valueOf(positionStart));
                    }
                }
                positionStart++;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int positionStart, int itemCount) {
            DLog.d("Header Positions: onItemRangeRemoved", new Object[0]);
            int size = this.this$0.headerPositions.size();
            if (size > 0) {
                int i = positionStart + itemCount;
                int i2 = i - 1;
                if (positionStart <= i2) {
                    while (true) {
                        int iFindHeaderIndex = this.this$0.findHeaderIndex(i2);
                        if (iFindHeaderIndex != -1) {
                            this.this$0.headerPositions.remove(iFindHeaderIndex);
                            size--;
                        }
                        if (i2 == positionStart) {
                            break;
                        } else {
                            i2--;
                        }
                    }
                }
                if (this.this$0.stickyHeader != null && !this.this$0.headerPositions.contains(Integer.valueOf(this.this$0.stickyHeaderPosition))) {
                    this.this$0.scrapStickyHeader(null);
                }
                for (int iFindHeaderIndexOrNext = this.this$0.findHeaderIndexOrNext(i); iFindHeaderIndexOrNext != -1 && iFindHeaderIndexOrNext < size; iFindHeaderIndexOrNext++) {
                    this.this$0.headerPositions.set(iFindHeaderIndexOrNext, Integer.valueOf(((Number) this.this$0.headerPositions.get(iFindHeaderIndexOrNext)).intValue() - itemCount));
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int fromPosition, int toPosition, int itemCount) {
            DLog.d("Header Positions: omItemRangeMoved", new Object[0]);
            int size = this.this$0.headerPositions.size();
            if (size > 0) {
                if (fromPosition < toPosition) {
                    for (int iFindHeaderIndexOrNext = this.this$0.findHeaderIndexOrNext(fromPosition); iFindHeaderIndexOrNext != -1 && iFindHeaderIndexOrNext < size; iFindHeaderIndexOrNext++) {
                        int iIntValue = ((Number) this.this$0.headerPositions.get(iFindHeaderIndexOrNext)).intValue();
                        if (iIntValue >= fromPosition && iIntValue < fromPosition + itemCount) {
                            this.this$0.headerPositions.set(iFindHeaderIndexOrNext, Integer.valueOf(iIntValue - (toPosition - fromPosition)));
                            sortHeaderAtIndex(iFindHeaderIndexOrNext);
                        } else {
                            if (iIntValue < fromPosition + itemCount || iIntValue > toPosition) {
                                return;
                            }
                            this.this$0.headerPositions.set(iFindHeaderIndexOrNext, Integer.valueOf(iIntValue - itemCount));
                            sortHeaderAtIndex(iFindHeaderIndexOrNext);
                        }
                    }
                    return;
                }
                for (int iFindHeaderIndexOrNext2 = this.this$0.findHeaderIndexOrNext(toPosition); iFindHeaderIndexOrNext2 != -1 && iFindHeaderIndexOrNext2 < size; iFindHeaderIndexOrNext2++) {
                    int iIntValue2 = ((Number) this.this$0.headerPositions.get(iFindHeaderIndexOrNext2)).intValue();
                    if (iIntValue2 >= fromPosition && iIntValue2 < fromPosition + itemCount) {
                        this.this$0.headerPositions.set(iFindHeaderIndexOrNext2, Integer.valueOf(iIntValue2 + (toPosition - fromPosition)));
                        sortHeaderAtIndex(iFindHeaderIndexOrNext2);
                    } else {
                        if (toPosition > iIntValue2 || iIntValue2 > fromPosition) {
                            return;
                        }
                        this.this$0.headerPositions.set(iFindHeaderIndexOrNext2, Integer.valueOf(iIntValue2 + itemCount));
                        sortHeaderAtIndex(iFindHeaderIndexOrNext2);
                    }
                }
            }
        }

        private final void sortHeaderAtIndex(int index) {
            int iIntValue = ((Number) this.this$0.headerPositions.remove(index)).intValue();
            int iFindHeaderIndexOrNext = this.this$0.findHeaderIndexOrNext(iIntValue);
            if (iFindHeaderIndexOrNext != -1) {
                this.this$0.headerPositions.add(iFindHeaderIndexOrNext, Integer.valueOf(iIntValue));
            } else {
                this.this$0.headerPositions.add(Integer.valueOf(iIntValue));
            }
        }
    }
}
