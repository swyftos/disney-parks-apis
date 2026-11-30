package com.disney.wdpro.ma.support.list_ui.adapter;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0002yzB%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0017\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001d\u001a\u00020\f2\n\u0010\u001b\u001a\u00060\u0019R\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010\u001f\u001a\u00020\f2\n\u0010\u001b\u001a\u00060\u0019R\u00020\u001a2\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010 J+\u0010#\u001a\u00020\f2\n\u0010\u001b\u001a\u00060\u0019R\u00020\u001a2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\f2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b%\u0010&J\u001d\u0010'\u001a\u00020\f2\f\u0010\u001b\u001a\b\u0018\u00010\u0019R\u00020\u001aH\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010,\u001a\u00020\u00062\u0006\u0010)\u001a\u00020!2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00062\u0006\u0010)\u001a\u00020!H\u0002¢\u0006\u0004\b.\u0010/J!\u00103\u001a\u0002022\u0006\u00100\u001a\u00020!2\b\u00101\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b3\u00104J!\u00105\u001a\u0002022\u0006\u00100\u001a\u00020!2\b\u00101\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b5\u00104J\u0017\u00106\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b8\u00107J\u0017\u00109\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b9\u00107J\u001f\u0010:\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020\f2\u0006\u0010<\u001a\u00020\u001aH\u0016¢\u0006\u0004\b=\u0010>J+\u0010@\u001a\u00020\f2\f\u0010?\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n2\f\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\nH\u0016¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020\f¢\u0006\u0004\bB\u0010CJ\u000f\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bE\u0010FJ\u0019\u0010H\u001a\u00020\f2\b\u0010G\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bH\u0010IJ-\u0010L\u001a\u00020\u00042\u0006\u0010J\u001a\u00020\u00042\n\u0010\u001b\u001a\u00060\u0019R\u00020\u001a2\b\u0010G\u001a\u0004\u0018\u00010KH\u0016¢\u0006\u0004\bL\u0010MJ-\u0010O\u001a\u00020\u00042\u0006\u0010N\u001a\u00020\u00042\n\u0010\u001b\u001a\u00060\u0019R\u00020\u001a2\b\u0010G\u001a\u0004\u0018\u00010KH\u0016¢\u0006\u0004\bO\u0010MJ#\u0010P\u001a\u00020\f2\n\u0010\u001b\u001a\u00060\u0019R\u00020\u001a2\u0006\u0010G\u001a\u00020KH\u0016¢\u0006\u0004\bP\u0010QJ\u0017\u0010R\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\bR\u0010SJ\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010;J+\u0010T\u001a\u00020\f2\b\u0010<\u001a\u0004\u0018\u00010\u001a2\b\u0010G\u001a\u0004\u0018\u00010K2\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\bT\u0010UJ\u0017\u0010V\u001a\u00020\u00042\u0006\u0010G\u001a\u00020KH\u0016¢\u0006\u0004\bV\u0010WJ\u0017\u0010X\u001a\u00020\u00042\u0006\u0010G\u001a\u00020KH\u0016¢\u0006\u0004\bX\u0010WJ\u0017\u0010Y\u001a\u00020\u00042\u0006\u0010G\u001a\u00020KH\u0016¢\u0006\u0004\bY\u0010WJ\u0017\u0010Z\u001a\u00020\u00042\u0006\u0010G\u001a\u00020KH\u0016¢\u0006\u0004\bZ\u0010WJ\u0017\u0010[\u001a\u00020\u00042\u0006\u0010G\u001a\u00020KH\u0016¢\u0006\u0004\b[\u0010WJ\u0017\u0010\\\u001a\u00020\u00042\u0006\u0010G\u001a\u00020KH\u0016¢\u0006\u0004\b\\\u0010WJ\u0019\u0010_\u001a\u0004\u0018\u00010^2\u0006\u0010]\u001a\u00020\u0004H\u0016¢\u0006\u0004\b_\u0010`J5\u0010c\u001a\u0004\u0018\u00010!2\u0006\u0010a\u001a\u00020!2\u0006\u0010b\u001a\u00020\u00042\n\u0010\u001b\u001a\u00060\u0019R\u00020\u001a2\u0006\u0010G\u001a\u00020KH\u0016¢\u0006\u0004\bc\u0010dJ\u0015\u0010f\u001a\u00020\f2\u0006\u0010e\u001a\u000202¢\u0006\u0004\bf\u0010gJ\u0015\u0010i\u001a\u00020\f2\u0006\u0010h\u001a\u000202¢\u0006\u0004\bi\u0010gJ\u0015\u0010j\u001a\u00020\u00062\u0006\u0010)\u001a\u00020!¢\u0006\u0004\bj\u0010/R\u001c\u0010k\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010h\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010mR\u0016\u0010e\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010mR\u001a\u0010o\u001a\b\u0012\u0004\u0012\u00020\u00040n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u0018\u0010r\u001a\u00060qR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010sR\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010tR\u0016\u0010u\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0016\u0010w\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010vR\u0016\u0010x\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010v¨\u0006{"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/MAStickyHeaderLinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Landroid/content/Context;", "context", "", "orientation", "", "reverseLayout", "<init>", "(Landroid/content/Context;IZ)V", "Landroidx/recyclerview/widget/RecyclerView$h;", "newAdapter", "", "setAdapter", "(Landroidx/recyclerview/widget/RecyclerView$h;)V", "position", "offset", "adjustForStickyHeader", "scrollToPositionWithOffset", "(IIZ)V", "T", "Lkotlin/Function0;", "operation", "restoreView", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Landroidx/recyclerview/widget/RecyclerView$x;", "Landroidx/recyclerview/widget/RecyclerView;", "recycler", "layout", "updateStickyHeader", "(Landroidx/recyclerview/widget/RecyclerView$x;Z)V", "createStickyHeader", "(Landroidx/recyclerview/widget/RecyclerView$x;I)V", "Landroid/view/View;", "stickyHeader", "bindStickyHeader", "(Landroidx/recyclerview/widget/RecyclerView$x;Landroid/view/View;I)V", "measureAndLayout", "(Landroid/view/View;)V", "scrapStickyHeader", "(Landroidx/recyclerview/widget/RecyclerView$x;)V", "view", "Landroidx/recyclerview/widget/RecyclerView$r;", "params", "isViewValidAnchor", "(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$r;)Z", "isViewOnBoundary", "(Landroid/view/View;)Z", "headerView", "nextHeaderView", "", "getY", "(Landroid/view/View;Landroid/view/View;)F", "getX", "findHeaderIndex", "(I)I", "findHeaderIndexOrBefore", "findHeaderIndexOrNext", "setScrollState", "(II)V", "recyclerView", "onAttachedToWindow", "(Landroidx/recyclerview/widget/RecyclerView;)V", "oldAdapter", "onAdapterChanged", "(Landroidx/recyclerview/widget/RecyclerView$h;Landroidx/recyclerview/widget/RecyclerView$h;)V", "invalidate", "()V", "Landroid/os/Parcelable;", "onSaveInstanceState", "()Landroid/os/Parcelable;", "state", "onRestoreInstanceState", "(Landroid/os/Parcelable;)V", "dy", "Landroidx/recyclerview/widget/RecyclerView$c0;", "scrollVerticallyBy", "(ILandroidx/recyclerview/widget/RecyclerView$x;Landroidx/recyclerview/widget/RecyclerView$c0;)I", "dx", "scrollHorizontallyBy", "onLayoutChildren", "(Landroidx/recyclerview/widget/RecyclerView$x;Landroidx/recyclerview/widget/RecyclerView$c0;)V", "scrollToPosition", "(I)V", "smoothScrollToPosition", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$c0;I)V", "computeVerticalScrollExtent", "(Landroidx/recyclerview/widget/RecyclerView$c0;)I", "computeVerticalScrollOffset", "computeVerticalScrollRange", "computeHorizontalScrollExtent", "computeHorizontalScrollOffset", "computeHorizontalScrollRange", "targetPosition", "Landroid/graphics/PointF;", "computeScrollVectorForPosition", "(I)Landroid/graphics/PointF;", "focused", "focusDirection", "onFocusSearchFailed", "(Landroid/view/View;ILandroidx/recyclerview/widget/RecyclerView$x;Landroidx/recyclerview/widget/RecyclerView$c0;)Landroid/view/View;", "translationY", "setStickyHeaderTranslationY", "(F)V", "translationX", "setStickyHeaderTranslationX", "isStickyHeader", "adapter", "Landroidx/recyclerview/widget/RecyclerView$h;", "F", "", "headerPositions", "Ljava/util/List;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/MAStickyHeaderLinearLayoutManager$HeaderPositionsAdapterDataObserver;", "headerPositionsObserver", "Lcom/disney/wdpro/ma/support/list_ui/adapter/MAStickyHeaderLinearLayoutManager$HeaderPositionsAdapterDataObserver;", "Landroid/view/View;", "stickyHeaderPosition", "I", "scrollPosition", "scrollOffset", "SavedState", "HeaderPositionsAdapterDataObserver", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAStickyHeaderLinearLayoutManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAStickyHeaderLinearLayoutManager.kt\ncom/disney/wdpro/ma/support/list_ui/adapter/MAStickyHeaderLinearLayoutManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,747:1\n1#2:748\n*E\n"})
public final class MAStickyHeaderLinearLayoutManager extends LinearLayoutManager {

    @Nullable
    private RecyclerView.h<?> adapter;

    @NotNull
    private final List<Integer> headerPositions;

    @NotNull
    private final HeaderPositionsAdapterDataObserver headerPositionsObserver;
    private int scrollOffset;
    private int scrollPosition;

    @Nullable
    private View stickyHeader;
    private int stickyHeaderPosition;
    private float translationX;
    private float translationY;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ'\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/MAStickyHeaderLinearLayoutManager$HeaderPositionsAdapterDataObserver;", "Landroidx/recyclerview/widget/RecyclerView$j;", "<init>", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/MAStickyHeaderLinearLayoutManager;)V", "", "index", "", "sortHeaderAtIndex", "(I)V", "onChanged", "()V", "positionStart", "itemCount", "onItemRangeInserted", "(II)V", "onItemRangeRemoved", "fromPosition", "toPosition", "onItemRangeMoved", "(III)V", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class HeaderPositionsAdapterDataObserver extends RecyclerView.j {
        public HeaderPositionsAdapterDataObserver() {
        }

        private final void sortHeaderAtIndex(int index) {
            int iIntValue = ((Number) MAStickyHeaderLinearLayoutManager.this.headerPositions.remove(index)).intValue();
            int iFindHeaderIndexOrNext = MAStickyHeaderLinearLayoutManager.this.findHeaderIndexOrNext(iIntValue);
            if (iFindHeaderIndexOrNext != -1) {
                MAStickyHeaderLinearLayoutManager.this.headerPositions.add(iFindHeaderIndexOrNext, Integer.valueOf(iIntValue));
            } else {
                MAStickyHeaderLinearLayoutManager.this.headerPositions.add(Integer.valueOf(iIntValue));
            }
        }

        public void onChanged() {
            MAStickyHeaderLinearLayoutManager.this.headerPositions.clear();
            RecyclerView.h hVar = MAStickyHeaderLinearLayoutManager.this.adapter;
            int itemCount = hVar != null ? hVar.getItemCount() : 0;
            MAStickyHeaderAdapter mAStickyHeaderAdapter = MAStickyHeaderLinearLayoutManager.this.adapter;
            MAStickyHeaderAdapter mAStickyHeaderAdapter2 = mAStickyHeaderAdapter instanceof MAStickyHeaderAdapter ? mAStickyHeaderAdapter : null;
            for (int i = 0; i < itemCount; i++) {
                if (mAStickyHeaderAdapter2 != null ? mAStickyHeaderAdapter2.isStickyHeader(i) : false) {
                    MAStickyHeaderLinearLayoutManager.this.headerPositions.add(Integer.valueOf(i));
                }
            }
            if (MAStickyHeaderLinearLayoutManager.this.stickyHeader == null || MAStickyHeaderLinearLayoutManager.this.headerPositions.contains(Integer.valueOf(MAStickyHeaderLinearLayoutManager.this.stickyHeaderPosition))) {
                return;
            }
            MAStickyHeaderLinearLayoutManager.this.scrapStickyHeader(null);
        }

        public void onItemRangeInserted(int positionStart, int itemCount) {
            int size = MAStickyHeaderLinearLayoutManager.this.headerPositions.size();
            if (size > 0) {
                for (int iFindHeaderIndexOrNext = MAStickyHeaderLinearLayoutManager.this.findHeaderIndexOrNext(positionStart); iFindHeaderIndexOrNext != -1 && iFindHeaderIndexOrNext < size; iFindHeaderIndexOrNext++) {
                    MAStickyHeaderLinearLayoutManager.this.headerPositions.set(iFindHeaderIndexOrNext, Integer.valueOf(((Number) MAStickyHeaderLinearLayoutManager.this.headerPositions.get(iFindHeaderIndexOrNext)).intValue() + itemCount));
                }
            }
            MAStickyHeaderAdapter mAStickyHeaderAdapter = MAStickyHeaderLinearLayoutManager.this.adapter;
            MAStickyHeaderAdapter mAStickyHeaderAdapter2 = mAStickyHeaderAdapter instanceof MAStickyHeaderAdapter ? mAStickyHeaderAdapter : null;
            int i = itemCount + positionStart;
            while (positionStart < i) {
                if (mAStickyHeaderAdapter2 != null ? mAStickyHeaderAdapter2.isStickyHeader(positionStart) : false) {
                    int iFindHeaderIndexOrNext2 = MAStickyHeaderLinearLayoutManager.this.findHeaderIndexOrNext(positionStart);
                    if (iFindHeaderIndexOrNext2 != -1) {
                        MAStickyHeaderLinearLayoutManager.this.headerPositions.add(iFindHeaderIndexOrNext2, Integer.valueOf(positionStart));
                    } else {
                        MAStickyHeaderLinearLayoutManager.this.headerPositions.add(Integer.valueOf(positionStart));
                    }
                }
                positionStart++;
            }
        }

        public void onItemRangeMoved(int fromPosition, int toPosition, int itemCount) {
            int size = MAStickyHeaderLinearLayoutManager.this.headerPositions.size();
            if (size > 0) {
                if (fromPosition < toPosition) {
                    for (int iFindHeaderIndexOrNext = MAStickyHeaderLinearLayoutManager.this.findHeaderIndexOrNext(fromPosition); iFindHeaderIndexOrNext != -1 && iFindHeaderIndexOrNext < size; iFindHeaderIndexOrNext++) {
                        int iIntValue = ((Number) MAStickyHeaderLinearLayoutManager.this.headerPositions.get(iFindHeaderIndexOrNext)).intValue();
                        if (iIntValue >= fromPosition && iIntValue < fromPosition + itemCount) {
                            MAStickyHeaderLinearLayoutManager.this.headerPositions.set(iFindHeaderIndexOrNext, Integer.valueOf(iIntValue - (toPosition - fromPosition)));
                            sortHeaderAtIndex(iFindHeaderIndexOrNext);
                        } else {
                            if (iIntValue < fromPosition + itemCount || iIntValue > toPosition) {
                                return;
                            }
                            MAStickyHeaderLinearLayoutManager.this.headerPositions.set(iFindHeaderIndexOrNext, Integer.valueOf(iIntValue - itemCount));
                            sortHeaderAtIndex(iFindHeaderIndexOrNext);
                        }
                    }
                    return;
                }
                for (int iFindHeaderIndexOrNext2 = MAStickyHeaderLinearLayoutManager.this.findHeaderIndexOrNext(toPosition); iFindHeaderIndexOrNext2 != -1 && iFindHeaderIndexOrNext2 < size; iFindHeaderIndexOrNext2++) {
                    int iIntValue2 = ((Number) MAStickyHeaderLinearLayoutManager.this.headerPositions.get(iFindHeaderIndexOrNext2)).intValue();
                    if (iIntValue2 >= fromPosition && iIntValue2 < fromPosition + itemCount) {
                        MAStickyHeaderLinearLayoutManager.this.headerPositions.set(iFindHeaderIndexOrNext2, Integer.valueOf(iIntValue2 + (toPosition - fromPosition)));
                        sortHeaderAtIndex(iFindHeaderIndexOrNext2);
                    } else {
                        if (toPosition > iIntValue2 || iIntValue2 > fromPosition) {
                            return;
                        }
                        MAStickyHeaderLinearLayoutManager.this.headerPositions.set(iFindHeaderIndexOrNext2, Integer.valueOf(iIntValue2 + itemCount));
                        sortHeaderAtIndex(iFindHeaderIndexOrNext2);
                    }
                }
            }
        }

        public void onItemRangeRemoved(int positionStart, int itemCount) {
            int size = MAStickyHeaderLinearLayoutManager.this.headerPositions.size();
            if (size > 0) {
                int i = positionStart + itemCount;
                int i2 = i - 1;
                if (positionStart <= i2) {
                    while (true) {
                        int iFindHeaderIndex = MAStickyHeaderLinearLayoutManager.this.findHeaderIndex(i2);
                        if (iFindHeaderIndex != -1) {
                            MAStickyHeaderLinearLayoutManager.this.headerPositions.remove(iFindHeaderIndex);
                            size--;
                        }
                        if (i2 == positionStart) {
                            break;
                        } else {
                            i2--;
                        }
                    }
                }
                if (MAStickyHeaderLinearLayoutManager.this.stickyHeader != null && !MAStickyHeaderLinearLayoutManager.this.headerPositions.contains(Integer.valueOf(MAStickyHeaderLinearLayoutManager.this.stickyHeaderPosition))) {
                    MAStickyHeaderLinearLayoutManager.this.scrapStickyHeader(null);
                }
                for (int iFindHeaderIndexOrNext = MAStickyHeaderLinearLayoutManager.this.findHeaderIndexOrNext(i); iFindHeaderIndexOrNext != -1 && iFindHeaderIndexOrNext < size; iFindHeaderIndexOrNext++) {
                    MAStickyHeaderLinearLayoutManager.this.headerPositions.set(iFindHeaderIndexOrNext, Integer.valueOf(((Number) MAStickyHeaderLinearLayoutManager.this.headerPositions.get(iFindHeaderIndexOrNext)).intValue() - itemCount));
                }
            }
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0004HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0004HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0006\u0010\u0011\u001a\u00020\u0004J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/MAStickyHeaderLinearLayoutManager$SavedState;", "Landroid/os/Parcelable;", "superState", "scrollPosition", "", "scrollOffset", "<init>", "(Landroid/os/Parcelable;II)V", "getSuperState", "()Landroid/os/Parcelable;", "getScrollPosition", "()I", "getScrollOffset", "component1", "component2", "component3", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SavedState implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<SavedState> CREATOR = new Creator();
        private final int scrollOffset;
        private final int scrollPosition;

        @Nullable
        private final Parcelable superState;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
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

        public SavedState(@Nullable Parcelable parcelable, int i, int i2) {
            this.superState = parcelable;
            this.scrollPosition = i;
            this.scrollOffset = i2;
        }

        public static /* synthetic */ SavedState copy$default(SavedState savedState, Parcelable parcelable, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                parcelable = savedState.superState;
            }
            if ((i3 & 2) != 0) {
                i = savedState.scrollPosition;
            }
            if ((i3 & 4) != 0) {
                i2 = savedState.scrollOffset;
            }
            return savedState.copy(parcelable, i, i2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Parcelable getSuperState() {
            return this.superState;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getScrollPosition() {
            return this.scrollPosition;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getScrollOffset() {
            return this.scrollOffset;
        }

        @NotNull
        public final SavedState copy(@Nullable Parcelable superState, int scrollPosition, int scrollOffset) {
            return new SavedState(superState, scrollPosition, scrollOffset);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SavedState)) {
                return false;
            }
            SavedState savedState = (SavedState) other;
            return Intrinsics.areEqual(this.superState, savedState.superState) && this.scrollPosition == savedState.scrollPosition && this.scrollOffset == savedState.scrollOffset;
        }

        public final int getScrollOffset() {
            return this.scrollOffset;
        }

        public final int getScrollPosition() {
            return this.scrollPosition;
        }

        @Nullable
        public final Parcelable getSuperState() {
            return this.superState;
        }

        public int hashCode() {
            Parcelable parcelable = this.superState;
            return ((((parcelable == null ? 0 : parcelable.hashCode()) * 31) + Integer.hashCode(this.scrollPosition)) * 31) + Integer.hashCode(this.scrollOffset);
        }

        @NotNull
        public String toString() {
            return "SavedState(superState=" + this.superState + ", scrollPosition=" + this.scrollPosition + ", scrollOffset=" + this.scrollOffset + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeParcelable(this.superState, flags);
            dest.writeInt(this.scrollPosition);
            dest.writeInt(this.scrollOffset);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAStickyHeaderLinearLayoutManager(@NotNull Context context) {
        this(context, 0, false, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void bindStickyHeader(RecyclerView.x recycler, final View stickyHeader, int position) {
        recycler.c(stickyHeader, position);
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

    private final void createStickyHeader(RecyclerView.x recycler, int position) {
        try {
            View viewP = recycler.p(position);
            Intrinsics.checkNotNullExpressionValue(viewP, "getViewForPosition(...)");
            MAStickyHeaderAdapter mAStickyHeaderAdapter = this.adapter;
            if (mAStickyHeaderAdapter != null && (mAStickyHeaderAdapter instanceof MAStickyHeaderAdapter)) {
                mAStickyHeaderAdapter.setupStickyHeaderView(viewP);
            }
            addView(viewP);
            measureAndLayout(viewP);
            ignoreView(viewP);
            this.stickyHeader = viewP;
            this.stickyHeaderPosition = position;
        } catch (Exception e) {
            e.toString();
        }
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

    private final float getX(View headerView, View nextHeaderView) {
        if (getOrientation() != 0) {
            return this.translationX;
        }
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

    private final float getY(View headerView, View nextHeaderView) {
        if (getOrientation() != 1) {
            return this.translationY;
        }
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

    private final boolean isViewValidAnchor(View view, RecyclerView.r params) {
        if (!params.d() && !params.e()) {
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

    private final void measureAndLayout(View stickyHeader) {
        measureChildWithMargins(stickyHeader, 0, 0);
        if (getOrientation() == 1) {
            stickyHeader.layout(getPaddingLeft(), 0, getWidth() - getPaddingRight(), stickyHeader.getMeasuredHeight());
        } else {
            stickyHeader.layout(0, getPaddingTop(), stickyHeader.getMeasuredWidth(), getHeight() - getPaddingBottom());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onLayoutChildren$lambda$0(MAStickyHeaderLinearLayoutManager mAStickyHeaderLinearLayoutManager, RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        super.onLayoutChildren(xVar, c0Var);
        return Unit.INSTANCE;
    }

    private final <T> T restoreView(Function0<? extends T> operation) {
        View view = this.stickyHeader;
        if (view != null) {
            detachView(view);
        }
        T t = (T) operation.invoke();
        View view2 = this.stickyHeader;
        if (view2 != null) {
            attachView(view2);
        }
        return t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scrapStickyHeader(RecyclerView.x recycler) {
        View view = this.stickyHeader;
        if (view == null) {
            return;
        }
        this.stickyHeader = null;
        this.stickyHeaderPosition = -1;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        MAStickyHeaderAdapter mAStickyHeaderAdapter = this.adapter;
        if (mAStickyHeaderAdapter != null && (mAStickyHeaderAdapter instanceof MAStickyHeaderAdapter)) {
            mAStickyHeaderAdapter.teardownStickyHeaderView(view);
        }
        stopIgnoringView(view);
        removeView(view);
        if (recycler != null) {
            recycler.H(view);
        }
    }

    private final void setAdapter(RecyclerView.h<?> newAdapter) {
        RecyclerView.h<?> hVar = this.adapter;
        if (hVar != null) {
            hVar.unregisterAdapterDataObserver(this.headerPositionsObserver);
        }
        if (!(newAdapter instanceof MAStickyHeaderAdapter)) {
            this.adapter = null;
            this.headerPositions.clear();
        } else {
            this.adapter = newAdapter;
            if (newAdapter != null) {
                newAdapter.registerAdapterDataObserver(this.headerPositionsObserver);
            }
            this.headerPositionsObserver.onChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setScrollState(int position, int offset) {
        this.scrollPosition = position;
        this.scrollOffset = offset;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0084  */
    /* JADX WARN: Code duplicated, block: B:43:0x009b  */
    private final void updateStickyHeader(RecyclerView.x recycler, boolean layout) {
        View view;
        View childAt;
        int iA;
        View childAt2;
        int size = this.headerPositions.size();
        int childCount = getChildCount();
        if (size > 0 && childCount > 0) {
            int i = 0;
            while (true) {
                view = null;
                if (i >= childCount) {
                    childAt = null;
                    iA = -1;
                    i = -1;
                    break;
                }
                childAt = getChildAt(i);
                Intrinsics.checkNotNull(childAt);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                RecyclerView.r rVar = (RecyclerView.r) layoutParams;
                if (isViewValidAnchor(childAt, rVar)) {
                    iA = rVar.a();
                    break;
                }
                i++;
            }
            if (childAt != null && iA != -1) {
                int iFindHeaderIndexOrBefore = findHeaderIndexOrBefore(iA);
                int iIntValue = iFindHeaderIndexOrBefore != -1 ? this.headerPositions.get(iFindHeaderIndexOrBefore).intValue() : -1;
                int i2 = iFindHeaderIndexOrBefore + 1;
                int iIntValue2 = size > i2 ? this.headerPositions.get(i2).intValue() : -1;
                if (iIntValue != -1 && ((iIntValue != iA || isViewOnBoundary(childAt)) && iIntValue2 != iIntValue + 1)) {
                    View view2 = this.stickyHeader;
                    if (view2 != null) {
                        RecyclerView.h<?> hVar = this.adapter;
                        if (hVar != null) {
                            Intrinsics.checkNotNull(view2);
                            if (getItemViewType(view2) != hVar.getItemViewType(iIntValue)) {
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
                        if (iIntValue2 != -1 && (childAt2 = getChildAt(i + (iIntValue2 - iA))) != this.stickyHeader) {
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

    public int computeHorizontalScrollExtent(@NotNull final RecyclerView.c0 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return ((Number) restoreView(new Function0() { // from class: com.disney.wdpro.ma.support.list_ui.adapter.h
            public final Object invoke() {
                return Integer.valueOf(super/*androidx.recyclerview.widget.LinearLayoutManager*/.computeHorizontalScrollExtent(state));
            }
        })).intValue();
    }

    public int computeHorizontalScrollOffset(@NotNull final RecyclerView.c0 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return ((Number) restoreView(new Function0() { // from class: com.disney.wdpro.ma.support.list_ui.adapter.f
            public final Object invoke() {
                return Integer.valueOf(super/*androidx.recyclerview.widget.LinearLayoutManager*/.computeHorizontalScrollOffset(state));
            }
        })).intValue();
    }

    public int computeHorizontalScrollRange(@NotNull final RecyclerView.c0 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return ((Number) restoreView(new Function0() { // from class: com.disney.wdpro.ma.support.list_ui.adapter.c
            public final Object invoke() {
                return Integer.valueOf(super/*androidx.recyclerview.widget.LinearLayoutManager*/.computeHorizontalScrollRange(state));
            }
        })).intValue();
    }

    @Nullable
    public PointF computeScrollVectorForPosition(final int targetPosition) {
        return (PointF) restoreView(new Function0() { // from class: com.disney.wdpro.ma.support.list_ui.adapter.a
            public final Object invoke() {
                return super/*androidx.recyclerview.widget.LinearLayoutManager*/.computeScrollVectorForPosition(targetPosition);
            }
        });
    }

    public int computeVerticalScrollExtent(@NotNull final RecyclerView.c0 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return ((Number) restoreView(new Function0() { // from class: com.disney.wdpro.ma.support.list_ui.adapter.i
            public final Object invoke() {
                return Integer.valueOf(super/*androidx.recyclerview.widget.LinearLayoutManager*/.computeVerticalScrollExtent(state));
            }
        })).intValue();
    }

    public int computeVerticalScrollOffset(@NotNull final RecyclerView.c0 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return ((Number) restoreView(new Function0() { // from class: com.disney.wdpro.ma.support.list_ui.adapter.g
            public final Object invoke() {
                return Integer.valueOf(super/*androidx.recyclerview.widget.LinearLayoutManager*/.computeVerticalScrollOffset(state));
            }
        })).intValue();
    }

    public int computeVerticalScrollRange(@NotNull final RecyclerView.c0 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return ((Number) restoreView(new Function0() { // from class: com.disney.wdpro.ma.support.list_ui.adapter.b
            public final Object invoke() {
                return Integer.valueOf(super/*androidx.recyclerview.widget.LinearLayoutManager*/.computeVerticalScrollRange(state));
            }
        })).intValue();
    }

    public final void invalidate() {
        this.headerPositionsObserver.onChanged();
    }

    public final boolean isStickyHeader(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return view == this.stickyHeader;
    }

    public void onAdapterChanged(@Nullable RecyclerView.h<?> oldAdapter, @Nullable RecyclerView.h<?> newAdapter) {
        super/*androidx.recyclerview.widget.RecyclerView.q*/.onAdapterChanged(oldAdapter, newAdapter);
        setAdapter(newAdapter);
    }

    public void onAttachedToWindow(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super/*androidx.recyclerview.widget.RecyclerView.q*/.onAttachedToWindow(recyclerView);
        setAdapter(recyclerView.getAdapter());
    }

    @Nullable
    public View onFocusSearchFailed(@NotNull final View focused, final int focusDirection, @NotNull final RecyclerView.x recycler, @NotNull final RecyclerView.c0 state) {
        Intrinsics.checkNotNullParameter(focused, "focused");
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        return (View) restoreView(new Function0() { // from class: com.disney.wdpro.ma.support.list_ui.adapter.e
            public final Object invoke() {
                return super/*androidx.recyclerview.widget.LinearLayoutManager*/.onFocusSearchFailed(focused, focusDirection, recycler, state);
            }
        });
    }

    public void onLayoutChildren(@NotNull final RecyclerView.x recycler, @NotNull final RecyclerView.c0 state) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        restoreView(new Function0() { // from class: com.disney.wdpro.ma.support.list_ui.adapter.d
            public final Object invoke() {
                return MAStickyHeaderLinearLayoutManager.onLayoutChildren$lambda$0(this.a, recycler, state);
            }
        });
        if (state.e()) {
            return;
        }
        updateStickyHeader(recycler, true);
    }

    public void onRestoreInstanceState(@Nullable Parcelable state) {
        SavedState savedState = state instanceof SavedState ? (SavedState) state : null;
        if (savedState != null) {
            this.scrollPosition = savedState.getScrollPosition();
            this.scrollOffset = savedState.getScrollOffset();
            super.onRestoreInstanceState(savedState.getSuperState());
        }
    }

    @NotNull
    public Parcelable onSaveInstanceState() {
        return new SavedState(super.onSaveInstanceState(), this.scrollPosition, this.scrollOffset);
    }

    public int scrollHorizontallyBy(final int dx, @NotNull final RecyclerView.x recycler, @Nullable final RecyclerView.c0 state) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        int iIntValue = ((Number) restoreView(new Function0() { // from class: com.disney.wdpro.ma.support.list_ui.adapter.j
            public final Object invoke() {
                return Integer.valueOf(super/*androidx.recyclerview.widget.LinearLayoutManager*/.scrollHorizontallyBy(dx, recycler, state));
            }
        })).intValue();
        if (iIntValue != 0) {
            updateStickyHeader(recycler, false);
        }
        return iIntValue;
    }

    public void scrollToPosition(int position) {
        scrollToPositionWithOffset(position, Integer.MIN_VALUE);
    }

    public void scrollToPositionWithOffset(int position, int offset) {
        scrollToPositionWithOffset(position, offset, true);
    }

    public int scrollVerticallyBy(final int dy, @NotNull final RecyclerView.x recycler, @Nullable final RecyclerView.c0 state) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        int iIntValue = ((Number) restoreView(new Function0() { // from class: com.disney.wdpro.ma.support.list_ui.adapter.k
            public final Object invoke() {
                return Integer.valueOf(super/*androidx.recyclerview.widget.LinearLayoutManager*/.scrollVerticallyBy(dy, recycler, state));
            }
        })).intValue();
        if (iIntValue != 0) {
            updateStickyHeader(recycler, false);
        }
        return iIntValue;
    }

    public final void setStickyHeaderTranslationX(float translationX) {
        this.translationX = translationX;
        requestLayout();
    }

    public final void setStickyHeaderTranslationY(float translationY) {
        this.translationY = translationY;
        requestLayout();
    }

    public void smoothScrollToPosition(@Nullable final RecyclerView recyclerView, @Nullable RecyclerView.c0 state, final int position) {
        final Context context = recyclerView != null ? recyclerView.getContext() : null;
        p pVar = new p(context) { // from class: com.disney.wdpro.ma.support.list_ui.adapter.MAStickyHeaderLinearLayoutManager$smoothScrollToPosition$smoothScroller$1
            private boolean scrollOnceMore;

            public final boolean getScrollOnceMore() {
                return this.scrollOnceMore;
            }

            protected void onTargetFound(View targetView, RecyclerView.c0 state2, RecyclerView.b0.a action) {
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

            public final void setScrollOnceMore(boolean z) {
                this.scrollOnceMore = z;
            }
        };
        pVar.setTargetPosition(position);
        startSmoothScroll(pVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAStickyHeaderLinearLayoutManager(@NotNull Context context, int i) {
        this(context, i, false, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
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
        if (this.stickyHeader == null || iFindHeaderIndexOrBefore != findHeaderIndex(this.stickyHeaderPosition)) {
            setScrollState(position, offset);
            super.scrollToPositionWithOffset(position, offset);
            return;
        }
        if (offset == Integer.MIN_VALUE) {
            offset = 0;
        }
        View view = this.stickyHeader;
        Intrinsics.checkNotNull(view);
        super.scrollToPositionWithOffset(position, offset + view.getHeight());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAStickyHeaderLinearLayoutManager(@NotNull Context context, int i, boolean z) {
        super(context, i, z);
        Intrinsics.checkNotNullParameter(context, "context");
        this.headerPositions = new ArrayList();
        this.headerPositionsObserver = new HeaderPositionsAdapterDataObserver();
        this.stickyHeaderPosition = -1;
        this.scrollPosition = -1;
    }

    public /* synthetic */ MAStickyHeaderLinearLayoutManager(Context context, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? 1 : i, (i2 & 4) != 0 ? false : z);
    }
}
