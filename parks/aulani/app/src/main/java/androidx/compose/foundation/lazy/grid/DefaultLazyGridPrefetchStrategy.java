package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.snapping.LazyGridSnapLayoutInfoProviderKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.foundation.lazy.layout.NestedPrefetchScope;
import androidx.compose.runtime.collection.MutableVector;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LazyGridPrefetchStrategy.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u000f\u001a\u00020\u0010*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0014\u0010\u0015\u001a\u00020\u0010*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0014\u0010\u0016\u001a\u00020\u0010*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0003H\u0016J\u001c\u0010\u0019\u001a\u00020\u0010*\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u000bH\u0002J\u0014\u0010\u001c\u001a\u00020\u0003*\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u000bH\u0002J\u0014\u0010\u001d\u001a\u00020\u0003*\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u000bH\u0002J\b\u0010\u001e\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Landroidx/compose/foundation/lazy/grid/DefaultLazyGridPrefetchStrategy;", "Landroidx/compose/foundation/lazy/grid/LazyGridPrefetchStrategy;", "initialNestedPrefetchItemCount", "", "<init>", "(I)V", "lineToPrefetch", "currentLinePrefetchHandles", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState$PrefetchHandle;", "wasScrollingForward", "", "previousPassItemCount", "previousPassDelta", "", "onScroll", "", "Landroidx/compose/foundation/lazy/grid/LazyGridPrefetchScope;", "delta", "layoutInfo", "Landroidx/compose/foundation/lazy/grid/LazyGridLayoutInfo;", "onVisibleItemsUpdated", "onNestedPrefetch", "Landroidx/compose/foundation/lazy/layout/NestedPrefetchScope;", "firstVisibleItemIndex", "evaluatePrefetchForCancellation", "currentPrefetchingLineIndex", "scrollingForward", "calculateLineIndexToPrefetch", "calculateClosestNextItemToPrefetch", "resetPrefetchState", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class DefaultLazyGridPrefetchStrategy implements LazyGridPrefetchStrategy {
    private final MutableVector<LazyLayoutPrefetchState.PrefetchHandle> currentLinePrefetchHandles;
    private final int initialNestedPrefetchItemCount;
    private int lineToPrefetch;
    private float previousPassDelta;
    private int previousPassItemCount;
    private boolean wasScrollingForward;

    public DefaultLazyGridPrefetchStrategy() {
        int r2 = 0;
        this(r2, 1, null);
    }

    public DefaultLazyGridPrefetchStrategy(int r4) {
        this.initialNestedPrefetchItemCount = r4;
        this.lineToPrefetch = -1;
        this.currentLinePrefetchHandles = new MutableVector(new LazyLayoutPrefetchState.PrefetchHandle[16], 0);
        this.previousPassItemCount = -1;
    }

    public /* synthetic */ DefaultLazyGridPrefetchStrategy(int r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = 2;
    L5:
        this(r1);
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategy
    public void onScroll(LazyGridPrefetchScope r8, float r9, LazyGridLayoutInfo r10) {
        if (r10.getVisibleItemsInfo().isEmpty() == true) goto L32;
        int r1 = 0;
        if (r9 >= 0.0f) goto L7;
        boolean r0 = true;
    L8:
        int r2 = calculateLineIndexToPrefetch(r10, r0);
        int r3 = calculateClosestNextItemToPrefetch(r10, r0);
        if (r3 < 0) goto L32;
        if (r3 >= r10.getTotalItemsCount()) goto L32;
        if (r2 == this.lineToPrefetch) goto L21;
        if (r2 < 0) goto L21;
        if (this.wasScrollingForward == r0) goto L20;
        MutableVector<LazyLayoutPrefetchState.PrefetchHandle> r4 = this.currentLinePrefetchHandles;
        Object[] r5 = r4.content;
        int r6 = r4.getSize();
        int r7 = 0;
    L18:
        if (r7 >= r6) goto L20;
        ((LazyLayoutPrefetchState.PrefetchHandle) r5[r7]).cancel();
        r7 = r7 + 1;
    L20:
        this.wasScrollingForward = r0;
        this.lineToPrefetch = r2;
        this.currentLinePrefetchHandles.clear();
        MutableVector<LazyLayoutPrefetchState.PrefetchHandle> r11 = this.currentLinePrefetchHandles;
        r11.addAll(r11.getSize(), r8.scheduleLinePrefetch(r2));
    L21:
        if (r0 == false) goto L28;
        LazyGridItemInfo r12 = (LazyGridItemInfo) CollectionsKt.last(r10.getVisibleItemsInfo());
        int r13 = LazyGridSnapLayoutInfoProviderKt.sizeOnMainAxis(r12, r10.getOrientation());
        if ((((LazyGridSnapLayoutInfoProviderKt.offsetOnMainAxis(r12, r10.getOrientation()) + r13) + r10.getMainAxisItemSpacing()) - r10.getViewportEndOffset()) >= (-r9)) goto L32;
        MutableVector<LazyLayoutPrefetchState.PrefetchHandle> r14 = this.currentLinePrefetchHandles;
        Object[] r15 = r14.content;
        int r16 = r14.getSize();
    L25:
        if (r1 >= r16) goto L32;
        ((LazyLayoutPrefetchState.PrefetchHandle) r15[r1]).markAsUrgent();
        r1 = r1 + 1;
        goto L25
    L28:
        if ((r10.getViewportStartOffset() - LazyGridSnapLayoutInfoProviderKt.offsetOnMainAxis((LazyGridItemInfo) CollectionsKt.first(r10.getVisibleItemsInfo()), r10.getOrientation())) >= r9) goto L32;
        MutableVector<LazyLayoutPrefetchState.PrefetchHandle> r17 = this.currentLinePrefetchHandles;
        Object[] r18 = r17.content;
        int r19 = r17.getSize();
    L30:
        if (r1 >= r19) goto L32;
        ((LazyLayoutPrefetchState.PrefetchHandle) r18[r1]).markAsUrgent();
        r1 = r1 + 1;
        goto L30
    L7:
        r0 = false;
    L32:
        this.previousPassDelta = r9;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategy
    public void onVisibleItemsUpdated(LazyGridPrefetchScope r7, LazyGridLayoutInfo r8) {
        evaluatePrefetchForCancellation(r8, this.lineToPrefetch, this.wasScrollingForward);
        int r0 = r8.getTotalItemsCount();
        int r1 = this.previousPassItemCount;
        if (r1 != (-1)) goto L5;
    L26:
        this.previousPassItemCount = r0;
        return;
    L5:
        if (this.previousPassDelta == 0.0f) goto L26;
        if (r1 == r0) goto L26;
        if (r8.getVisibleItemsInfo().isEmpty() == true) goto L26;
        boolean r2 = true;
        if (this.previousPassDelta >= 0.0f) goto L13;
        boolean r3 = true;
    L14:
        int r4 = calculateLineIndexToPrefetch(r8, r3);
        if (this.previousPassDelta < 0.0f) goto L18;
        r2 = false;
    L18:
        int r5 = calculateClosestNextItemToPrefetch(r8, r2);
        if (r5 < 0) goto L26;
        if (r5 >= r8.getTotalItemsCount()) goto L26;
        if (r4 == this.lineToPrefetch) goto L26;
        if (r4 < 0) goto L26;
        this.lineToPrefetch = r4;
        this.currentLinePrefetchHandles.clear();
        MutableVector<LazyLayoutPrefetchState.PrefetchHandle> r9 = this.currentLinePrefetchHandles;
        r9.addAll(r9.getSize(), r7.scheduleLinePrefetch(r4));
        goto L26
    L13:
        r3 = false;
        goto L14
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategy
    public void onNestedPrefetch(NestedPrefetchScope r3, int r4) {
        if (r3.getNestedPrefetchItemCount() != (-1)) goto L5;
        int r2 = this.initialNestedPrefetchItemCount;
    L6:
        int r0 = 0;
    L7:
        if (r0 >= r2) goto L9;
        r3.schedulePrecomposition(r4 + r0);
        r0 = r0 + 1;
        goto L7
    L9:
        return;
    L5:
        r2 = r3.getNestedPrefetchItemCount();
        goto L6
    }

    private final void evaluatePrefetchForCancellation(LazyGridLayoutInfo r2, int r3, boolean r4) {
        if (r3 != (-1)) goto L5;
        return;
    L5:
        if (r2.getVisibleItemsInfo().isEmpty() == false) goto L7;
        return;
    L7:
        if (r3 == calculateLineIndexToPrefetch(r2, r4)) goto L12;
        resetPrefetchState();
        return;
    }

    private final int calculateLineIndexToPrefetch(LazyGridLayoutInfo r1, boolean r2) {
        if (r2 == false) goto L9;
        LazyGridItemInfo r0 = (LazyGridItemInfo) CollectionsKt.last(r1.getVisibleItemsInfo());
        if (r1.getOrientation() != Orientation.Vertical) goto L6;
        int r3 = r0.getRow();
    L8:
        return r3 + 1;
    L6:
        r3 = r0.getColumn();
        goto L8
    L9:
        LazyGridItemInfo r4 = (LazyGridItemInfo) CollectionsKt.first(r1.getVisibleItemsInfo());
        if (r1.getOrientation() != Orientation.Vertical) goto L12;
        int r5 = r4.getRow();
    L14:
        return r5 - 1;
    L12:
        r5 = r4.getColumn();
        goto L14
    }

    private final int calculateClosestNextItemToPrefetch(LazyGridLayoutInfo r1, boolean r2) {
        if (r2 == false) goto L6;
        return ((LazyGridItemInfo) CollectionsKt.last(r1.getVisibleItemsInfo())).getIndex() + 1;
    L6:
        return ((LazyGridItemInfo) CollectionsKt.first(r1.getVisibleItemsInfo())).getIndex() - 1;
    }

    private final void resetPrefetchState() {
        this.lineToPrefetch = -1;
        MutableVector<LazyLayoutPrefetchState.PrefetchHandle> r0 = this.currentLinePrefetchHandles;
        Object[] r1 = r0.content;
        int r2 = r0.getSize();
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L5;
        ((LazyLayoutPrefetchState.PrefetchHandle) r1[r3]).cancel();
        r3 = r3 + 1;
        goto L3
    L5:
        this.currentLinePrefetchHandles.clear();
    }
}
