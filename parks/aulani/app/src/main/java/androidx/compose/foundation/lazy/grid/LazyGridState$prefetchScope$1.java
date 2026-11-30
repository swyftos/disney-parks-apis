package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.unit.Constraints;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: LazyGridState.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J1\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0019\u0010\u0007\u001a\u0015\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\u0002\b\u000bH\u0016¨\u0006\f"}, d2 = {"androidx/compose/foundation/lazy/grid/LazyGridState$prefetchScope$1", "Landroidx/compose/foundation/lazy/grid/LazyGridPrefetchScope;", "scheduleLinePrefetch", "", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState$PrefetchHandle;", "lineIndex", "", "onPrefetchFinished", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/grid/LazyGridPrefetchResultScope;", "", "Lkotlin/ExtensionFunctionType;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LazyGridState$prefetchScope$1 implements LazyGridPrefetchScope {
    final /* synthetic */ LazyGridState this$0;

    public static /* synthetic */ Unit $r8$lambda$9cCNq9rbNtPv3zI3HoTXV9lMVFU(List r0, Ref.IntRef r1, List r2, Function1 r3, int r4, LazyGridMeasureResult r5, LazyLayoutPrefetchState.PrefetchResultScope r6) {
        return scheduleLinePrefetch$lambda$4$lambda$3$lambda$2$lambda$1(r0, r1, r2, r3, r4, r5, r6);
    }

    LazyGridState$prefetchScope$1(LazyGridState r1) {
        this.this$0 = r1;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridPrefetchScope
    public List<LazyLayoutPrefetchState.PrefetchHandle> scheduleLinePrefetch(int r2) {
        return scheduleLinePrefetch(r2, null);
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridPrefetchScope
    public List<LazyLayoutPrefetchState.PrefetchHandle> scheduleLinePrefetch(final int r22, final Function1<? super LazyGridPrefetchResultScope, Unit> r23) {
        ArrayList r0 = new ArrayList();
        Function1 r1 = null;
        if (r23 != null) goto L5;
        final ArrayList r4 = null;
    L6:
        Snapshot.Companion r2 = Snapshot.Companion;
        LazyGridState r10 = this.this$0;
        Snapshot r11 = r2.getCurrentThreadSnapshot();
        if (r11 == null) goto L9;
        r1 = r11.getReadObserver();
    L9:
        Snapshot r12 = r2.makeCurrentNonObservable(r11);
    L22:
        th = move-exception;
        r2.restoreNonObservable(r11, r12, r1);
        throw th;
    L11:
        if (r10.getHasLookaheadOccurred$foundation_release() == false) goto L14;
        LazyGridMeasureResult r3 = r10.getApproachLayoutInfo$foundation_release();     // Catch: Throwable -> L22
    L13:
        final LazyGridMeasureResult r9 = r3;
        if (r9 == null) goto L20;
        final Ref.IntRef r5 = new Ref.IntRef();     // Catch: Throwable -> L22
        r5.element = 1;     // Catch: Throwable -> L22
        final List r6 = (List) r9.getPrefetchInfoRetriever().invoke(Integer.valueOf(r22));     // Catch: Throwable -> L22
        int r13 = r6.size();     // Catch: Throwable -> L22
        int r14 = 0;
    L17:
        if (r14 >= r13) goto L19;
        Pair r7 = (Pair) r6.get(r14);     // Catch: Throwable -> L22
        r0.add(r10.getPrefetchState$foundation_release().m1284schedulePrecompositionAndPremeasure_EkL_Y$foundation_release(((Number) r7.getFirst()).intValue(), ((Constraints) r7.getSecond()).unbox-impl(), LazyGridState.access$getExecuteRequestsInHighPriorityMode$p(r10), new LazyGridState$prefetchScope$1$$ExternalSyntheticLambda0(r4, r5, r6, r23, r22, r9)));     // Catch: Throwable -> L22
        r14 = r14 + 1;     // Catch: Throwable -> L22
        goto L17
    L19:
        Unit r8 = Unit.INSTANCE;     // Catch: Throwable -> L22
    L20:
        r2.restoreNonObservable(r11, r12, r1);
        return r0;
    L14:
        r3 = (LazyGridMeasureResult) LazyGridState.access$getLayoutInfoState$p(r10).getValue();     // Catch: Throwable -> L22
        goto L13
    L5:
        r4 = new ArrayList();
        goto L6
    }

    private static final Unit scheduleLinePrefetch$lambda$4$lambda$3$lambda$2$lambda$1(List r7, Ref.IntRef r8, List r9, Function1 r10, int r11, LazyGridMeasureResult r12, LazyLayoutPrefetchState.PrefetchResultScope r13) {
        int r0 = r13.getPlaceablesCount();
        int r1 = 0;
        int r2 = 0;
    L3:
        if (r1 >= r0) goto L9;
        if (r12.getOrientation() != Orientation.Vertical) goto L7;
        long r3 = r13.mo1286getSizeYEO4UFw(r1) & 4294967295L;
    L8:
        r2 = r2 + ((int) r3);
        r1 = r1 + 1;
        goto L3
    L7:
        r3 = r13.mo1286getSizeYEO4UFw(r1) >> 32;
        goto L8
    L9:
        if (r7 == null) goto L12;
        r7.add(Integer.valueOf(r2));
    L12:
        if (r8.element != r9.size()) goto L16;
        if (r10 == null) goto L18;
        if (r7 == null) goto L18;
        r10.invoke(new LazyGridPrefetchResultScopeImpl(r11, r7));
    L18:
        return Unit.INSTANCE;
    L16:
        r8.element++;
        goto L18
    }
}
