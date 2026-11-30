package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.autofill.HintConstants;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemProviderKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.snapshots.Snapshot;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: LazyStaggeredGridScrollPosition.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00126\u0010\u0005\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010 \u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0003H\u0002J\u0018\u0010!\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u0003H\u0002J\u000e\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-J\u000e\u0010.\u001a\u00020+2\u0006\u0010\u001a\u001a\u00020\u0003J\u0016\u0010/\u001a\u00020+2\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0007J\u0016\u00100\u001a\u00020\u00032\u0006\u00101\u001a\u0002022\u0006\u0010\u000f\u001a\u00020\u0003J\u0018\u00103\u001a\u00020+2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u0003H\u0002R>\u0010\u0005\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00030\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R+\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00078F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011R+\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00078F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b\u001d\u0010\u0015\"\u0004\b\u001e\u0010\u0017R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010&\u001a\u00020'¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)¨\u00064"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScrollPosition;", "", "initialIndices", "", "initialOffsets", "fillIndices", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "targetIndex", "laneCount", "<init>", "([I[ILkotlin/jvm/functions/Function2;)V", "value", "indices", "getIndices", "()[I", "<set-?>", "index", "getIndex", "()I", "setIndex", "(I)V", "index$delegate", "Landroidx/compose/runtime/MutableIntState;", "scrollOffsets", "getScrollOffsets", "scrollOffset", "getScrollOffset", "setScrollOffset", "scrollOffset$delegate", "calculateFirstVisibleIndex", "calculateFirstVisibleScrollOffset", "offsets", "hadFirstNotEmptyLayout", "", "lastKnownFirstItemKey", "nearestRangeState", "Landroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState;", "getNearestRangeState", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState;", "updateFromMeasureResult", "", "measureResult", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "updateScrollOffset", "requestPositionAndForgetLastKnownKey", "updateScrollPositionIfTheFirstItemWasMoved", "itemProvider", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemProvider;", "update", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LazyStaggeredGridScrollPosition {
    public static final int $stable = 8;
    private final Function2<Integer, Integer, int[]> fillIndices;
    private boolean hadFirstNotEmptyLayout;
    private final MutableIntState index$delegate;
    private int[] indices;
    private Object lastKnownFirstItemKey;
    private final LazyLayoutNearestRangeState nearestRangeState;
    private final MutableIntState scrollOffset$delegate;
    private int[] scrollOffsets;

    static {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LazyStaggeredGridScrollPosition(int[] r2, int[] r3, Function2<? super Integer, ? super Integer, int[]> r4) {
        this.fillIndices = r4;
        this.indices = r2;
        this.index$delegate = SnapshotIntStateKt.mutableIntStateOf(calculateFirstVisibleIndex(r2));
        this.scrollOffsets = r3;
        this.scrollOffset$delegate = SnapshotIntStateKt.mutableIntStateOf(calculateFirstVisibleScrollOffset(r2, r3));
        Integer r5 = ArraysKt.minOrNull(r2);
        if (r5 == null) goto L5;
        int r6 = r5.intValue();
    L6:
        this.nearestRangeState = new LazyLayoutNearestRangeState(r6, 90, 200);
        return;
    L5:
        r6 = 0;
        goto L6
    }

    public final int[] getIndices() {
        return this.indices;
    }

    private final void setIndex(int r1) {
        this.index$delegate.setIntValue(r1);
    }

    public final int getIndex() {
        return this.index$delegate.getIntValue();
    }

    public final int[] getScrollOffsets() {
        return this.scrollOffsets;
    }

    private final void setScrollOffset(int r1) {
        this.scrollOffset$delegate.setIntValue(r1);
    }

    public final int getScrollOffset() {
        return this.scrollOffset$delegate.getIntValue();
    }

    private final int calculateFirstVisibleScrollOffset(int[] r7, int[] r8) {
        int r6 = calculateFirstVisibleIndex(r7);
        int r0 = r8.length;
        int r4 = Integer.MAX_VALUE;
        int r3 = 0;
    L3:
        if (r3 >= r0) goto L8;
        if (r7[r3] != r6) goto L7;
        r4 = Math.min(r4, r8[r3]);
    L7:
        r3 = r3 + 1;
        goto L3
    L8:
        if (r4 != Integer.MAX_VALUE) goto L10;
        return 0;
    L10:
        return r4;
    }

    public final LazyLayoutNearestRangeState getNearestRangeState() {
        return this.nearestRangeState;
    }

    public final void updateFromMeasureResult(LazyStaggeredGridMeasureResult r8) {
        int r0 = calculateFirstVisibleIndex(r8.getFirstVisibleItemIndices());
        List<LazyStaggeredGridMeasuredItem> r1 = r8.getVisibleItemsInfo();
        int r2 = r1.size();
        int r3 = 0;
    L3:
        Function1 r4 = null;
        if (r3 >= r2) goto L9;
        LazyStaggeredGridMeasuredItem r5 = r1.get(r3);
        if (r5.getIndex() == r0) goto L10;
        r3 = r3 + 1;
    L10:
        LazyStaggeredGridMeasuredItem r6 = r5;
        if (r6 == null) goto L13;
        Object r7 = r6.getKey();
    L14:
        this.lastKnownFirstItemKey = r7;
        this.nearestRangeState.update(r0);
        if (this.hadFirstNotEmptyLayout == false) goto L17;
    L20:
        this.hadFirstNotEmptyLayout = true;
        Snapshot.Companion r9 = Snapshot.Companion;
        Snapshot r10 = r9.getCurrentThreadSnapshot();
        if (r10 == null) goto L23;
        r4 = r10.getReadObserver();
    L23:
        Snapshot r11 = r9.makeCurrentNonObservable(r10);
        update(r8.getFirstVisibleItemIndices(), r8.getFirstVisibleItemScrollOffsets());     // Catch: Throwable -> L27
        Unit r12 = Unit.INSTANCE;     // Catch: Throwable -> L27
        r9.restoreNonObservable(r10, r11, r4);
        return;
    L27:
        th = move-exception;
        r9.restoreNonObservable(r10, r11, r4);
        throw th;
    L17:
        if (r8.getTotalItemsCount() > 0) goto L20;
        return;
    L13:
        r7 = null;
        goto L14
    L9:
        r5 = null;
        goto L10
    }

    public final void updateScrollOffset(int[] r2) {
        this.scrollOffsets = r2;
        setScrollOffset(calculateFirstVisibleScrollOffset(this.indices, r2));
    }

    public final void requestPositionAndForgetLastKnownKey(int r5, int r6) {
        int[] r0 = (int[]) this.fillIndices.invoke(Integer.valueOf(r5), Integer.valueOf(this.indices.length));
        int r1 = r0.length;
        int[] r2 = new int[r1];
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L5;
        r2[r3] = r6;
        r3 = r3 + 1;
        goto L3
    L5:
        update(r0, r2);
        this.nearestRangeState.update(r5);
        this.lastKnownFirstItemKey = null;
    }

    public final int[] updateScrollPositionIfTheFirstItemWasMoved(LazyLayoutItemProvider r6, int[] r7) {
        Object r0 = this.lastKnownFirstItemKey;
        int r1 = 0;
        Integer r2 = ArraysKt.getOrNull(r7, 0);
        if (r2 == null) goto L5;
        r1 = r2.intValue();
    L5:
        int r8 = LazyLayoutItemProviderKt.findIndexByKey(r6, r0, r1);
        if (ArraysKt.contains(r7, r8) == true) goto L18;
        this.nearestRangeState.update(r8);
        Snapshot.Companion r3 = Snapshot.Companion;
        Snapshot r4 = r3.getCurrentThreadSnapshot();
        if (r4 == null) goto L10;
        Function1 r5 = r4.getReadObserver();
    L11:
        Snapshot r9 = r3.makeCurrentNonObservable(r4);
        int[] r10 = (int[]) this.fillIndices.invoke(Integer.valueOf(r8), Integer.valueOf(r7.length));     // Catch: Throwable -> L15
        r3.restoreNonObservable(r4, r9, r5);
        this.indices = r10;
        setIndex(calculateFirstVisibleIndex(r10));
        return r10;
    L15:
        th = move-exception;
        r3.restoreNonObservable(r4, r9, r5);
        throw th;
    L10:
        r5 = null;
        goto L11
    L18:
        return r7;
    }

    private final void update(int[] r2, int[] r3) {
        this.indices = r2;
        setIndex(calculateFirstVisibleIndex(r2));
        this.scrollOffsets = r3;
        setScrollOffset(calculateFirstVisibleScrollOffset(r2, r3));
    }

    private final int calculateFirstVisibleIndex(int[] r6) {
        int r5 = r6.length;
        int r3 = Integer.MAX_VALUE;
        int r2 = 0;
    L3:
        if (r2 >= r5) goto L10;
        int r4 = r6[r2];
        if (r4 <= 0) goto L6;
        if (r3 <= r4) goto L9;
        r3 = r4;
    L9:
        r2 = r2 + 1;
        goto L3
    L6:
        return 0;
    L10:
        if (r3 != Integer.MAX_VALUE) goto L12;
        return 0;
    L12:
        return r3;
    }
}
