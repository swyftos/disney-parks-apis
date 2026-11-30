package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.foundation.lazy.layout.NestedPrefetchScope;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LazyListPrefetchStrategy.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u000e\u001a\u00020\u000f*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0014\u0010\u0014\u001a\u00020\u000f*\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0014\u0010\u0015\u001a\u00020\u000f*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0003H\u0016J\b\u0010\u0018\u001a\u00020\u000fH\u0002J\u0014\u0010\u0019\u001a\u00020\u0003*\u00020\u00132\u0006\u0010\u001a\u001a\u00020\nH\u0002J\u001c\u0010\u001b\u001a\u00020\u000f*\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/lazy/DefaultLazyListPrefetchStrategy;", "Landroidx/compose/foundation/lazy/LazyListPrefetchStrategy;", "initialNestedPrefetchItemCount", "", "<init>", "(I)V", "indexToPrefetch", "currentPrefetchHandle", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState$PrefetchHandle;", "wasScrollingForward", "", "previousPassItemCount", "previousPassDelta", "", "onScroll", "", "Landroidx/compose/foundation/lazy/LazyListPrefetchScope;", "delta", "layoutInfo", "Landroidx/compose/foundation/lazy/LazyListLayoutInfo;", "onVisibleItemsUpdated", "onNestedPrefetch", "Landroidx/compose/foundation/lazy/layout/NestedPrefetchScope;", "firstVisibleItemIndex", "resetPrefetchState", "calculateIndexToPrefetch", "scrollingForward", "evaluatePrefetchForCancellation", "currentPrefetchingIndex", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class DefaultLazyListPrefetchStrategy implements LazyListPrefetchStrategy {
    private LazyLayoutPrefetchState.PrefetchHandle currentPrefetchHandle;
    private int indexToPrefetch;
    private final int initialNestedPrefetchItemCount;
    private float previousPassDelta;
    private int previousPassItemCount;
    private boolean wasScrollingForward;

    public DefaultLazyListPrefetchStrategy() {
        int r2 = 0;
        this(r2, 1, null);
    }

    public DefaultLazyListPrefetchStrategy(int r1) {
        this.initialNestedPrefetchItemCount = r1;
        this.indexToPrefetch = -1;
        this.previousPassItemCount = -1;
    }

    public /* synthetic */ DefaultLazyListPrefetchStrategy(int r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = 2;
    L5:
        this(r1);
    }

    @Override // androidx.compose.foundation.lazy.LazyListPrefetchStrategy
    public void onScroll(LazyListPrefetchScope r5, float r6, LazyListLayoutInfo r7) {
        if (r7.getVisibleItemsInfo().isEmpty() == false) goto L5;
    L29:
        this.previousPassDelta = r6;
        return;
    L5:
        if (r6 >= 0.0f) goto L7;
        boolean r0 = true;
    L8:
        int r1 = calculateIndexToPrefetch(r7, r0);
        if (r1 < 0) goto L29;
        if (r1 >= r7.getTotalItemsCount()) goto L29;
        if (r1 != this.indexToPrefetch) goto L15;
    L18:
        if (r0 == false) goto L25;
        LazyListItemInfo r8 = (LazyListItemInfo) CollectionsKt.last(r7.getVisibleItemsInfo());
        if ((((r8.getOffset() + r8.getSize()) + r7.getMainAxisItemSpacing()) - r7.getViewportEndOffset()) >= (-r6)) goto L29;
        LazyLayoutPrefetchState.PrefetchHandle r9 = this.currentPrefetchHandle;
        if (r9 == null) goto L29;
        r9.markAsUrgent();
        goto L29
    L25:
        if ((r7.getViewportStartOffset() - ((LazyListItemInfo) CollectionsKt.first(r7.getVisibleItemsInfo())).getOffset()) >= r6) goto L29;
        LazyLayoutPrefetchState.PrefetchHandle r10 = this.currentPrefetchHandle;
        if (r10 == null) goto L29;
        r10.markAsUrgent();
        goto L29
    L15:
        if (this.wasScrollingForward == r0) goto L17;
        resetPrefetchState();
    L17:
        this.wasScrollingForward = r0;
        this.indexToPrefetch = r1;
        this.currentPrefetchHandle = LazyListPrefetchScope.schedulePrefetch$default(r5, r1, null, 2, null);
        goto L18
    L7:
        r0 = false;
        goto L8
    }

    @Override // androidx.compose.foundation.lazy.LazyListPrefetchStrategy
    public void onVisibleItemsUpdated(LazyListPrefetchScope r5, LazyListLayoutInfo r6) {
        evaluatePrefetchForCancellation(r6, this.indexToPrefetch, this.wasScrollingForward);
        int r0 = r6.getTotalItemsCount();
        int r1 = this.previousPassItemCount;
        if (r1 != (-1)) goto L5;
    L18:
        this.previousPassItemCount = r0;
        return;
    L5:
        if (this.previousPassDelta == 0.0f) goto L18;
        if (r1 == r0) goto L18;
        if (r6.getVisibleItemsInfo().isEmpty() == true) goto L18;
        if (this.previousPassDelta >= 0.0f) goto L13;
        boolean r2 = true;
    L14:
        int r7 = calculateIndexToPrefetch(r6, r2);
        if (r7 < 0) goto L18;
        if (r7 >= r0) goto L18;
        this.indexToPrefetch = r7;
        this.currentPrefetchHandle = LazyListPrefetchScope.schedulePrefetch$default(r5, r7, null, 2, null);
        goto L18
    L13:
        r2 = false;
        goto L14
    }

    @Override // androidx.compose.foundation.lazy.LazyListPrefetchStrategy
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

    private final void resetPrefetchState() {
        this.indexToPrefetch = -1;
        LazyLayoutPrefetchState.PrefetchHandle r0 = this.currentPrefetchHandle;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        this.currentPrefetchHandle = null;
    }

    private final int calculateIndexToPrefetch(LazyListLayoutInfo r1, boolean r2) {
        if (r2 == false) goto L6;
        return ((LazyListItemInfo) CollectionsKt.last(r1.getVisibleItemsInfo())).getIndex() + 1;
    L6:
        return ((LazyListItemInfo) CollectionsKt.first(r1.getVisibleItemsInfo())).getIndex() - 1;
    }

    private final void evaluatePrefetchForCancellation(LazyListLayoutInfo r2, int r3, boolean r4) {
        if (r3 != (-1)) goto L5;
        return;
    L5:
        if (r2.getVisibleItemsInfo().isEmpty() == false) goto L7;
        return;
    L7:
        if (r3 == calculateIndexToPrefetch(r2, r4)) goto L12;
        resetPrefetchState();
        return;
    }
}
