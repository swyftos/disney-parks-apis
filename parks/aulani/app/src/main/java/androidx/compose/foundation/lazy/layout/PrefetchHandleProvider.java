package androidx.compose.foundation.lazy.layout;

import android.os.Trace;
import androidx.compose.foundation.ComposeFoundationFlags;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.layout.SubcomposeLayoutState;
import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.util.AndroidTrace_androidKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.time.Duration;
import kotlin.time.TimeSource;

/* JADX INFO: compiled from: LazyLayoutPrefetchState.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001+B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u001bJH\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u000b2\u0019\u0010\u001f\u001a\u0015\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u001b\u0018\u00010 ¢\u0006\u0002\b\"¢\u0006\u0004\b#\u0010$J\u001a\u0010%\u001a\u00020\u001b*\u00020\u00072\u0006\u0010&\u001a\u00020'2\u0006\u0010\u0017\u001a\u00020\u000bJ%\u0010(\u001a\u00020'2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u0019¢\u0006\u0004\b)\u0010*J\u0016\u0010(\u001a\u00020'2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\f\u001a\u00020\u000b8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006,"}, d2 = {"Landroidx/compose/foundation/lazy/layout/PrefetchHandleProvider;", "", "itemContentFactory", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemContentFactory;", "subcomposeLayoutState", "Landroidx/compose/ui/layout/SubcomposeLayoutState;", "executor", "Landroidx/compose/foundation/lazy/layout/PrefetchScheduler;", "<init>", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemContentFactory;Landroidx/compose/ui/layout/SubcomposeLayoutState;Landroidx/compose/foundation/lazy/layout/PrefetchScheduler;)V", "isStateActive", "", "shouldPauseBetweenPrecompositionAndPremeasure", "getShouldPauseBetweenPrecompositionAndPremeasure$foundation_release$annotations", "()V", "getShouldPauseBetweenPrecompositionAndPremeasure$foundation_release", "()Z", "setShouldPauseBetweenPrecompositionAndPremeasure$foundation_release", "(Z)V", "schedulePrecomposition", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState$PrefetchHandle;", "index", "", "isHighPriority", "prefetchMetrics", "Landroidx/compose/foundation/lazy/layout/PrefetchMetrics;", "onDisposed", "", "schedulePremeasure", "constraints", "Landroidx/compose/ui/unit/Constraints;", "onItemPremeasured", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState$PrefetchResultScope;", "Lkotlin/ExtensionFunctionType;", "schedulePremeasure-m8Kt_7k", "(IJLandroidx/compose/foundation/lazy/layout/PrefetchMetrics;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState$PrefetchHandle;", "executeWithPriority", "request", "Landroidx/compose/foundation/lazy/layout/PrefetchRequest;", "createNestedPrefetchRequest", "createNestedPrefetchRequest-VKLhPVY", "(IJLandroidx/compose/foundation/lazy/layout/PrefetchMetrics;)Landroidx/compose/foundation/lazy/layout/PrefetchRequest;", "HandleAndRequestImpl", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PrefetchHandleProvider {
    public static final int $stable = 8;
    private final PrefetchScheduler executor;
    private boolean isStateActive;
    private final LazyLayoutItemContentFactory itemContentFactory;
    private boolean shouldPauseBetweenPrecompositionAndPremeasure;
    private final SubcomposeLayoutState subcomposeLayoutState;

    /* JADX INFO: compiled from: LazyLayoutPrefetchState.kt */
    @Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0083\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001MB<\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0019\u0010\n\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0002\b\r¢\u0006\u0004\b\u000e\u0010\u000fBF\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0019\u0010\n\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0002\b\r¢\u0006\u0004\b\u000e\u0010\u0012J\b\u0010'\u001a\u00020\fH\u0016J\b\u0010(\u001a\u00020\fH\u0016J\u0017\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0005H\u0016¢\u0006\u0004\b.\u0010/J\u0018\u00100\u001a\u00020\u001b2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000202H\u0002J\u0010\u00109\u001a\u00020\f2\u0006\u00104\u001a\u000202H\u0002J\b\u0010:\u001a\u00020\fH\u0002J\f\u0010;\u001a\u00020\u001b*\u00020<H\u0016J\b\u0010=\u001a\u00020\fH\u0002J\f\u0010>\u001a\u00020\u001b*\u00020<H\u0002J&\u0010@\u001a\u00020\f*\u00020<2\u0006\u0010A\u001a\u00020\u001f2\b\u0010B\u001a\u0004\u0018\u00010\u001f2\u0006\u0010C\u001a\u00020DH\u0002J\u001a\u0010E\u001a\u00020\f2\u0006\u0010A\u001a\u00020\u001f2\b\u0010B\u001a\u0004\u0018\u00010\u001fH\u0002J\b\u0010F\u001a\u00020\fH\u0002J\u0017\u0010G\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002¢\u0006\u0004\bH\u0010IJ\u0012\u0010J\u001a\f\u0018\u00010\"R\u00060\u0000R\u00020#H\u0002J\b\u0010K\u001a\u00020LH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\n\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0002\b\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010!\u001a\f\u0018\u00010\"R\u00060\u0000R\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010%\u001a\u00020\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\u0014R\u000e\u00104\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00106\u001a\u000207X\u0082\u000e¢\u0006\u0004\n\u0002\u00108R\u000e\u0010?\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006N"}, d2 = {"Landroidx/compose/foundation/lazy/layout/PrefetchHandleProvider$HandleAndRequestImpl;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState$PrefetchHandle;", "Landroidx/compose/foundation/lazy/layout/PrefetchRequest;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState$PrefetchResultScope;", "index", "", "prefetchMetrics", "Landroidx/compose/foundation/lazy/layout/PrefetchMetrics;", "priorityPrefetchScheduler", "Landroidx/compose/foundation/lazy/layout/PriorityPrefetchScheduler;", "onItemPremeasured", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "<init>", "(Landroidx/compose/foundation/lazy/layout/PrefetchHandleProvider;ILandroidx/compose/foundation/lazy/layout/PrefetchMetrics;Landroidx/compose/foundation/lazy/layout/PriorityPrefetchScheduler;Lkotlin/jvm/functions/Function1;)V", "constraints", "Landroidx/compose/ui/unit/Constraints;", "(Landroidx/compose/foundation/lazy/layout/PrefetchHandleProvider;IJLandroidx/compose/foundation/lazy/layout/PrefetchMetrics;Landroidx/compose/foundation/lazy/layout/PriorityPrefetchScheduler;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getIndex", "()I", "premeasureConstraints", "precomposeHandle", "Landroidx/compose/ui/layout/SubcomposeLayoutState$PrecomposedSlotHandle;", "pausedPrecomposition", "Landroidx/compose/ui/layout/SubcomposeLayoutState$PausedPrecomposition;", "isMeasured", "", "isCanceled", "isApplied", "keyUsedForComposition", "", "hasResolvedNestedPrefetches", "nestedPrefetchController", "Landroidx/compose/foundation/lazy/layout/PrefetchHandleProvider$HandleAndRequestImpl$NestedPrefetchController;", "Landroidx/compose/foundation/lazy/layout/PrefetchHandleProvider;", "isUrgent", "isComposed", "()Z", "cancel", "markAsUrgent", "placeablesCount", "getPlaceablesCount", "getSize", "Landroidx/compose/ui/unit/IntSize;", "placeableIndex", "getSize-YEO4UFw", "(I)J", "shouldExecute", "available", "", "average", "availableTimeNanos", "elapsedTimeNanos", "startTime", "Lkotlin/time/TimeSource$Monotonic$ValueTimeMark;", "J", "resetAvailableTimeTo", "updateElapsedAndAvailableTime", "execute", "Landroidx/compose/foundation/lazy/layout/PrefetchRequestScope;", "cleanUp", "executeRequest", "pauseRequested", "performPausableComposition", "key", "contentType", "averages", "Landroidx/compose/foundation/lazy/layout/Averages;", "performFullComposition", "performApply", "performMeasure", "performMeasure-BRTryo0", "(J)V", "resolveNestedPrefetchStates", "toString", "", "NestedPrefetchController", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private final class HandleAndRequestImpl implements LazyLayoutPrefetchState.PrefetchHandle, PrefetchRequest, LazyLayoutPrefetchState.PrefetchResultScope {
        private long availableTimeNanos;
        private long elapsedTimeNanos;
        private boolean hasResolvedNestedPrefetches;
        private final int index;
        private boolean isApplied;
        private boolean isCanceled;
        private boolean isMeasured;
        private boolean isUrgent;
        private Object keyUsedForComposition;
        private NestedPrefetchController nestedPrefetchController;
        private final Function1<LazyLayoutPrefetchState.PrefetchResultScope, Unit> onItemPremeasured;
        private boolean pauseRequested;
        private SubcomposeLayoutState.PausedPrecomposition pausedPrecomposition;
        private SubcomposeLayoutState.PrecomposedSlotHandle precomposeHandle;
        private final PrefetchMetrics prefetchMetrics;
        private Constraints premeasureConstraints;
        private final PriorityPrefetchScheduler priorityPrefetchScheduler;
        private long startTime;
        final /* synthetic */ PrefetchHandleProvider this$0;

        /* JADX INFO: compiled from: LazyLayoutPrefetchState.kt */
        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\u0014\u001a\u00020\u000f*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u000fJ\u0006\u0010\u0018\u001a\u00020\fJ\u0006\u0010\u0019\u001a\u00020\fR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00030\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001a"}, d2 = {"Landroidx/compose/foundation/lazy/layout/PrefetchHandleProvider$HandleAndRequestImpl$NestedPrefetchController;", "", "states", "", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", "<init>", "(Landroidx/compose/foundation/lazy/layout/PrefetchHandleProvider$HandleAndRequestImpl;Ljava/util/List;)V", "requestsByState", "", "Landroidx/compose/foundation/lazy/layout/PrefetchRequest;", "[Ljava/util/List;", "stateIndex", "", "requestIndex", "executedNestedPrefetch", "", "getExecutedNestedPrefetch", "()Z", "setExecutedNestedPrefetch", "(Z)V", "executeNestedPrefetches", "Landroidx/compose/foundation/lazy/layout/PrefetchRequestScope;", "nestedPrefetchCount", "isUrgent", "collectIdealNestedPrefetchCount", "collectNestedPrefetchedItemsCount", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        private final class NestedPrefetchController {
            private boolean executedNestedPrefetch;
            private int requestIndex;
            private final List<PrefetchRequest>[] requestsByState;
            private int stateIndex;
            private final List<LazyLayoutPrefetchState> states;
            final /* synthetic */ HandleAndRequestImpl this$0;

            public NestedPrefetchController(HandleAndRequestImpl r1, List<LazyLayoutPrefetchState> r2) {
                this.this$0 = r1;
                this.states = r2;
                this.requestsByState = new List[r2.size()];
                if (r2.isEmpty() == false) goto L6;
                InlineClassHelperKt.throwIllegalArgumentException("NestedPrefetchController shouldn't be created with no states");
                return;
            }

            public final boolean getExecutedNestedPrefetch() {
                return this.executedNestedPrefetch;
            }

            public final void setExecutedNestedPrefetch(boolean r1) {
                this.executedNestedPrefetch = r1;
            }

            public final boolean executeNestedPrefetches(PrefetchRequestScope r8, int r9, boolean r10) {
                if (this.stateIndex < this.states.size()) goto L6;
                return false;
            L6:
                if (HandleAndRequestImpl.access$isCanceled$p(this.this$0) == false) goto L9;
                InlineClassHelperKt.throwIllegalStateException("Should not execute nested prefetch on canceled request");
            L9:
                if (ComposeFoundationFlags.isAutomaticNestedPrefetchEnabled == false) goto L19;
                Trace.beginSection("compose:lazy:prefetch:update_nested_prefetch_count");
                List<LazyLayoutPrefetchState> r0 = this.states;     // Catch: Throwable -> L16
                int r1 = r0.size();     // Catch: Throwable -> L16
                int r3 = 0;
            L12:
                if (r3 >= r1) goto L14;
                r0.get(r3).setRealizedNestedPrefetchCount$foundation_release(r9);     // Catch: Throwable -> L16
                r3 = r3 + 1;     // Catch: Throwable -> L16
                goto L12
            L14:
                Unit r11 = Unit.INSTANCE;     // Catch: Throwable -> L16
                Trace.endSection();
            L16:
                th = move-exception;
                Trace.endSection();
                throw th;
            L19:
                Trace.beginSection("compose:lazy:prefetch:nested");
            L55:
            L50:
                th = move-exception;
                Trace.endSection();
                throw th;
            L21:
                if (this.stateIndex >= this.states.size()) goto L47;
                if (this.requestsByState[this.stateIndex] == null) goto L26;
            L30:
                List<PrefetchRequest> r12 = this.requestsByState[this.stateIndex];     // Catch: Throwable -> L50
                Intrinsics.checkNotNull(r12);     // Catch: Throwable -> L50
            L32:
                if (this.requestIndex >= r12.size()) goto L46;
                PrefetchRequest r2 = r12.get(this.requestIndex);     // Catch: Throwable -> L50
                if (r10 == true) goto L36;
            L41:
                this.executedNestedPrefetch = true;     // Catch: Throwable -> L50
                if (r2.execute(r8) == true) goto L43;
                this.requestIndex++;     // Catch: Throwable -> L50
                goto L32
            L43:
                Trace.endSection();
                return true;
            L36:
                if ((r2 instanceof HandleAndRequestImpl) == false) goto L38;
                HandleAndRequestImpl r4 = (HandleAndRequestImpl) r2;     // Catch: Throwable -> L50
            L39:
                if (r4 == null) goto L41;
                r4.markAsUrgent();     // Catch: Throwable -> L50
                goto L41
            L38:
                r4 = null;
                goto L39
            L46:
                this.requestIndex = 0;     // Catch: Throwable -> L50
                this.stateIndex++;     // Catch: Throwable -> L50
                goto L55
            L26:
                if (r8.availableTimeNanos() <= 0) goto L27;
                List<PrefetchRequest>[] r13 = this.requestsByState;     // Catch: Throwable -> L50
                int r5 = this.stateIndex;     // Catch: Throwable -> L50
                r13[r5] = this.states.get(r5).collectNestedPrefetchRequests$foundation_release();     // Catch: Throwable -> L50
                goto L30
            L27:
                Trace.endSection();
                return true;
            L47:
                Unit r7 = Unit.INSTANCE;     // Catch: Throwable -> L50
                Trace.endSection();
                return false;
            }

            public final int collectIdealNestedPrefetchCount() {
                List<LazyLayoutPrefetchState> r6 = this.states;
                int r0 = r6.size();
                int r4 = Integer.MAX_VALUE;
                int r3 = 0;
            L3:
                if (r3 >= r0) goto L5;
                r4 = Math.min(r4, r6.get(r3).getIdealNestedPrefetchCount$foundation_release());
                r3 = r3 + 1;
                goto L3
            L5:
                if (r4 != Integer.MAX_VALUE) goto L7;
                return 0;
            L7:
                return r4;
            }

            public final int collectNestedPrefetchedItemsCount() {
                List<LazyLayoutPrefetchState> r6 = this.states;
                int r0 = r6.size();
                int r4 = Integer.MAX_VALUE;
                int r3 = 0;
            L3:
                if (r3 >= r0) goto L5;
                r4 = Math.min(r4, r6.get(r3).getLastNumberOfNestedPrefetchItems$foundation_release());
                r3 = r3 + 1;
                goto L3
            L5:
                if (r4 != Integer.MAX_VALUE) goto L7;
                return 0;
            L7:
                return r4;
            }
        }

        public static /* synthetic */ boolean $r8$lambda$BNw9cQT1iE_GnArMyOAbZ9LXvIM(HandleAndRequestImpl r0, Averages r1) {
            return performPausableComposition$lambda$10(r0, r1);
        }

        public static /* synthetic */ TraversableNode.Companion.TraverseDescendantsAction $r8$lambda$bOtugVMrveKWsuhMn90Tq24dESI(Ref.ObjectRef r0, TraversableNode r1) {
            return resolveNestedPrefetchStates$lambda$19(r0, r1);
        }

        public /* synthetic */ HandleAndRequestImpl(PrefetchHandleProvider r1, int r2, long r3, PrefetchMetrics r5, PriorityPrefetchScheduler r6, Function1 r7, DefaultConstructorMarker r8) {
            this(r1, r2, r3, r5, r6, r7);
        }

        public static final /* synthetic */ boolean access$isCanceled$p(HandleAndRequestImpl r0) {
            return r0.isCanceled;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public HandleAndRequestImpl(PrefetchHandleProvider r1, int r2, PrefetchMetrics r3, PriorityPrefetchScheduler r4, Function1<? super LazyLayoutPrefetchState.PrefetchResultScope, Unit> r5) {
            this.this$0 = r1;
            this.index = r2;
            this.prefetchMetrics = r3;
            this.priorityPrefetchScheduler = r4;
            this.onItemPremeasured = r5;
            this.startTime = TimeSource.Monotonic.INSTANCE.markNow-z9LOYto();
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchResultScope
        public int getIndex() {
            return this.index;
        }

        private HandleAndRequestImpl(PrefetchHandleProvider r7, int r8, long r9, PrefetchMetrics r11, PriorityPrefetchScheduler r12, Function1<? super LazyLayoutPrefetchState.PrefetchResultScope, Unit> r13) {
            this(r7, r8, r11, r12, r13);
            this.premeasureConstraints = Constraints.box-impl(r9);
        }

        private final boolean isComposed() {
            if (this.isApplied == true) goto L11;
            SubcomposeLayoutState.PausedPrecomposition r2 = this.pausedPrecomposition;
            if (r2 != null) goto L7;
            return false;
        L7:
            if (r2.isComplete() == true) goto L11;
            return false;
        L11:
            return true;
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchHandle
        public void cancel() {
            if (this.isCanceled == true) goto L6;
            this.isCanceled = true;
            cleanUp();
            return;
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchHandle
        public void markAsUrgent() {
            this.isUrgent = true;
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchResultScope
        public int getPlaceablesCount() {
            SubcomposeLayoutState.PrecomposedSlotHandle r0 = this.precomposeHandle;
            if (r0 != null) goto L5;
            return 0;
        L5:
            return r0.getPlaceablesCount();
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchResultScope
        /* JADX INFO: renamed from: getSize-YEO4UFw */
        public long mo1286getSizeYEO4UFw(int r1) {
            SubcomposeLayoutState.PrecomposedSlotHandle r0 = this.precomposeHandle;
            if (r0 == null) goto L7;
            return r0.getSize-YEO4UFw(r1);
        L7:
            return IntSize.Companion.getZero-YbymL2g();
        }

        private final boolean shouldExecute(long r1, long r3) {
            if (this.isUrgent == false) goto L6;
            r3 = 0;
        L6:
            if (r1 <= r3) goto L9;
            return true;
        L9:
            return false;
        }

        private final void resetAvailableTimeTo(long r3) {
            this.availableTimeNanos = r3;
            this.startTime = TimeSource.Monotonic.INSTANCE.markNow-z9LOYto();
            this.elapsedTimeNanos = 0;
            AndroidTrace_androidKt.traceValue("compose:lazy:prefetch:available_time_nanos", r3);
        }

        private final void updateElapsedAndAvailableTime() {
            long r0 = TimeSource.Monotonic.INSTANCE.markNow-z9LOYto();
            long r2 = Duration.getInWholeNanoseconds-impl(TimeSource.Monotonic.ValueTimeMark.minus-6eNON_k(r0, this.startTime));
            this.elapsedTimeNanos = r2;
            long r4 = this.availableTimeNanos - r2;
            this.availableTimeNanos = r4;
            this.startTime = r0;
            AndroidTrace_androidKt.traceValue("compose:lazy:prefetch:available_time_nanos", r4);
        }

        @Override // androidx.compose.foundation.lazy.layout.PrefetchRequest
        public boolean execute(PrefetchRequestScope r3) {
            if (PrefetchHandleProvider.access$isStateActive$p(this.this$0) == true) goto L7;
            return false;
        L7:
            if (this.isUrgent == false) goto L14;
            Trace.beginSection("compose:lazy:prefetch:execute:urgent");
            boolean r2 = executeRequest(r3);     // Catch: Throwable -> L11
            Trace.endSection();
        L15:
            AndroidTrace_androidKt.traceValue("compose:lazy:prefetch:execute:item", -1);
            return r2;
        L11:
            th = move-exception;
            Trace.endSection();
            throw th;
        L14:
            r2 = executeRequest(r3);
            goto L15
        }

        private final void cleanUp() {
            SubcomposeLayoutState.PausedPrecomposition r0 = this.pausedPrecomposition;
            if (r0 == null) goto L5;
            r0.cancel();
        L5:
            this.pausedPrecomposition = null;
            SubcomposeLayoutState.PrecomposedSlotHandle r1 = this.precomposeHandle;
            if (r1 == null) goto L8;
            r1.dispose();
        L8:
            this.precomposeHandle = null;
            this.nestedPrefetchController = null;
        }

        private final boolean executeRequest(PrefetchRequestScope r18) {
            AndroidTrace_androidKt.traceValue("compose:lazy:prefetch:execute:item", getIndex());
            LazyLayoutItemProvider r2 = (LazyLayoutItemProvider) PrefetchHandleProvider.access$getItemContentFactory$p(this.this$0).getItemProvider().invoke();
            if (this.isCanceled == true) goto L103;
            int r3 = r2.getItemCount();
            int r6 = getIndex();
            if (r6 < 0) goto L103;
            if (r6 >= r3) goto L103;
            Object r4 = r2.getKey(getIndex());
            Object r7 = this.keyUsedForComposition;
            if (r7 != null) goto L10;
        L13:
            Object r5 = r2.getContentType(getIndex());
            Averages r8 = this.prefetchMetrics.getAverage(r5);
            boolean r9 = isComposed();
            resetAvailableTimeTo(r18.availableTimeNanos());
            if (isComposed() == true) goto L37;
            if (ComposeFoundationFlags.isPausableCompositionInPrefetchEnabled == false) goto L26;
            if (shouldExecute(this.availableTimeNanos, r8.getResumeTimeNanos() + r8.getPauseTimeNanos()) == false) goto L34;
            Trace.beginSection("compose:lazy:prefetch:compose");
            performPausableComposition(r18, r4, r5, r8);     // Catch: Throwable -> L22
            Unit r10 = Unit.INSTANCE;     // Catch: Throwable -> L22
            Trace.endSection();
        L22:
            th = move-exception;
            Trace.endSection();
            throw th;
        L34:
            if (isComposed() == true) goto L37;
            return true;
        L26:
            if (shouldExecute(this.availableTimeNanos, r8.getCompositionTimeNanos()) == false) goto L34;
            Trace.beginSection("compose:lazy:prefetch:compose");
            performFullComposition(r4, r5);     // Catch: Throwable -> L30
            Unit r11 = Unit.INSTANCE;     // Catch: Throwable -> L30
            Trace.endSection();
            updateElapsedAndAvailableTime();
            r8.saveCompositionTimeNanos(this.elapsedTimeNanos);
        L30:
            th = move-exception;
            Trace.endSection();
            throw th;
        L37:
            if (this.pausedPrecomposition == null) goto L48;
            if (shouldExecute(this.availableTimeNanos, r8.getApplyTimeNanos()) == false) goto L46;
            Trace.beginSection("compose:lazy:prefetch:apply");
            performApply();     // Catch: Throwable -> L43
            Unit r12 = Unit.INSTANCE;     // Catch: Throwable -> L43
            Trace.endSection();
            updateElapsedAndAvailableTime();
            r8.saveApplyTimeNanos(this.elapsedTimeNanos);
        L43:
            th = move-exception;
            Trace.endSection();
            throw th;
        L46:
            return true;
        L48:
            if (this.hasResolvedNestedPrefetches == false) goto L50;
        L58:
            NestedPrefetchController r13 = this.nestedPrefetchController;
            if (r13 == null) goto L61;
            boolean r1 = r13.executeNestedPrefetches(r18, r8.getNestedPrefetchCount(), this.isUrgent);
        L62:
            if (r1 == false) goto L64;
            return true;
        L64:
            NestedPrefetchController r14 = this.nestedPrefetchController;
            if (r14 != null) goto L67;
        L69:
            boolean r15 = false;
        L70:
            if (r15 == false) goto L74;
            updateElapsedAndAvailableTime();
            AndroidTrace_androidKt.traceValue("compose:lazy:prefetch:execute:item", getIndex());
            NestedPrefetchController r16 = this.nestedPrefetchController;
            if (r16 == null) goto L74;
            r16.setExecutedNestedPrefetch(false);
        L74:
            Constraints r17 = this.premeasureConstraints;
            if (this.isMeasured == true) goto L92;
            if (r17 == null) goto L92;
            if (this.this$0.getShouldPauseBetweenPrecompositionAndPremeasure$foundation_release() == false) goto L82;
            if (r9 == true) goto L82;
            return true;
        L82:
            if (shouldExecute(this.availableTimeNanos, r8.getMeasureTimeNanos()) == false) goto L91;
            Trace.beginSection("compose:lazy:prefetch:measure");
            m1308performMeasureBRTryo0(r17.unbox-impl());     // Catch: Throwable -> L88
            Unit r19 = Unit.INSTANCE;     // Catch: Throwable -> L88
            Trace.endSection();
            updateElapsedAndAvailableTime();
            r8.saveMeasureTimeNanos(this.elapsedTimeNanos);
            Function1<LazyLayoutPrefetchState.PrefetchResultScope, Unit> r20 = this.onItemPremeasured;
            if (r20 == null) goto L92;
            r20.invoke(this);
        L88:
            th = move-exception;
            Trace.endSection();
            throw th;
        L91:
            return true;
        L92:
            NestedPrefetchController r21 = this.nestedPrefetchController;
            if (ComposeFoundationFlags.isAutomaticNestedPrefetchEnabled == true) goto L95;
        L102:
            return false;
        L95:
            if (this.isMeasured == false) goto L102;
            if (this.hasResolvedNestedPrefetches == false) goto L102;
            if (r21 == null) goto L102;
            int r0 = r21.collectIdealNestedPrefetchCount();
            r8.saveNestedPrefetchCount(r0);
            if (r21.collectNestedPrefetchedItemsCount() >= r0) goto L102;
            r8.clearMeasureTime();
            goto L102
        L67:
            if (r14.getExecutedNestedPrefetch() != true) goto L69;
            r15 = true;
            goto L70
        L61:
            r1 = false;
            goto L62
        L50:
            if (this.availableTimeNanos <= 0) goto L57;
            Trace.beginSection("compose:lazy:prefetch:resolve-nested");
            this.nestedPrefetchController = resolveNestedPrefetchStates();     // Catch: Throwable -> L54
            this.hasResolvedNestedPrefetches = true;     // Catch: Throwable -> L54
            Unit r22 = Unit.INSTANCE;     // Catch: Throwable -> L54
            Trace.endSection();
        L54:
            th = move-exception;
            Trace.endSection();
            throw th;
        L57:
            return true;
        L10:
            if (Intrinsics.areEqual(r4, r7) == true) goto L13;
            cleanUp();
            return false;
        L103:
            cleanUp();
            return false;
        }

        private final void performPausableComposition(PrefetchRequestScope r3, Object r4, Object r5, final Averages r6) {
            SubcomposeLayoutState.PausedPrecomposition r7 = this.pausedPrecomposition;
            if (r7 != null) goto L5;
            PrefetchHandleProvider r8 = this.this$0;
            Function2<Composer, Integer, Unit> r9 = PrefetchHandleProvider.access$getItemContentFactory$p(r8).getContent(getIndex(), r4, r5);
            r7 = PrefetchHandleProvider.access$getSubcomposeLayoutState$p(r8).createPausedPrecomposition(r4, r9);
            this.pausedPrecomposition = r7;
            this.keyUsedForComposition = r4;
        L5:
            this.pauseRequested = false;
        L7:
            if (r7.isComplete() == true) goto L11;
            if (this.pauseRequested == true) goto L11;
            r7.resume(new PrefetchHandleProvider$HandleAndRequestImpl$$ExternalSyntheticLambda1(this, r6));
        L11:
            updateElapsedAndAvailableTime();
            if (this.pauseRequested == false) goto L15;
            r6.savePauseTimeNanos(this.elapsedTimeNanos);
            return;
        L15:
            r6.saveResumeTimeNanos(this.elapsedTimeNanos);
        }

        private static final boolean performPausableComposition$lambda$10(HandleAndRequestImpl r6, Averages r7) {
            if (r6.pauseRequested == true) goto L6;
            r6.updateElapsedAndAvailableTime();
            r7.saveResumeTimeNanos(r6.elapsedTimeNanos);
            r6.pauseRequested = !r6.shouldExecute(r6.availableTimeNanos, r7.getResumeTimeNanos() + r7.getPauseTimeNanos());
        L6:
            return r6.pauseRequested;
        }

        private final void performFullComposition(Object r4, Object r5) {
            if (this.precomposeHandle != null) goto L5;
            boolean r0 = true;
        L6:
            if (r0 == true) goto L8;
            InlineClassHelperKt.throwIllegalArgumentException("Request was already composed!");
        L8:
            Function2<Composer, Integer, Unit> r6 = PrefetchHandleProvider.access$getItemContentFactory$p(this.this$0).getContent(getIndex(), r4, r5);
            this.keyUsedForComposition = r4;
            this.precomposeHandle = PrefetchHandleProvider.access$getSubcomposeLayoutState$p(this.this$0).precompose(r4, r6);
            this.isApplied = true;
            return;
        L5:
            r0 = false;
            goto L6
        }

        private final void performApply() {
            SubcomposeLayoutState.PausedPrecomposition r0 = this.pausedPrecomposition;
            if (r0 == null) goto L7;
            this.precomposeHandle = r0.apply();
            this.pausedPrecomposition = null;
            this.isApplied = true;
            return;
        L7:
            throw new IllegalArgumentException("Nothing to apply!".toString());
        }

        /* JADX INFO: renamed from: performMeasure-BRTryo0, reason: not valid java name */
        private final void m1308performMeasureBRTryo0(long r3) {
            if (this.isCanceled == false) goto L6;
            InlineClassHelperKt.throwIllegalArgumentException("Callers should check whether the request is still valid before calling performMeasure()");
        L6:
            if (this.isMeasured == false) goto L8;
            InlineClassHelperKt.throwIllegalArgumentException("Request was already measured!");
        L8:
            this.isMeasured = true;
            SubcomposeLayoutState.PrecomposedSlotHandle r2 = this.precomposeHandle;
            if (r2 == null) goto L14;
            int r0 = r2.getPlaceablesCount();
            int r1 = 0;
        L11:
            if (r1 >= r0) goto L13;
            r2.premeasure-0kLqBqw(r1, r3);
            r1 = r1 + 1;
            goto L11
        L13:
            return;
        L14:
            InlineClassHelperKt.throwIllegalArgumentExceptionForNullCheck("performComposition() must be called before performMeasure()");
            throw new KotlinNothingValueException();
        }

        private final NestedPrefetchController resolveNestedPrefetchStates() {
            SubcomposeLayoutState.PrecomposedSlotHandle r0 = this.precomposeHandle;
            if (r0 == null) goto L10;
            final Ref.ObjectRef r1 = new Ref.ObjectRef();
            r0.traverseDescendants("androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode", new PrefetchHandleProvider$HandleAndRequestImpl$$ExternalSyntheticLambda0(r1));
            List r2 = (List) r1.element;
            if (r2 != null) goto L7;
            return null;
        L7:
            return new NestedPrefetchController(this, r2);
        L10:
            InlineClassHelperKt.throwIllegalArgumentExceptionForNullCheck("Should precompose before resolving nested prefetch states");
            throw new KotlinNothingValueException();
        }

        private static final TraversableNode.Companion.TraverseDescendantsAction resolveNestedPrefetchStates$lambda$19(Ref.ObjectRef r2, TraversableNode r3) {
            Intrinsics.checkNotNull(r3, "null cannot be cast to non-null type androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode");
            LazyLayoutPrefetchState r4 = ((TraversablePrefetchStateNode) r3).getPrefetchState();
            List r0 = (List) r2.element;
            if (r0 == null) goto L5;
            r0.add(r4);
        L6:
            r2.element = r0;
            return TraversableNode.Companion.TraverseDescendantsAction.SkipSubtreeAndContinueTraversal;
        L5:
            r0 = CollectionsKt.mutableListOf(new LazyLayoutPrefetchState[]{r4});
            goto L6
        }

        public String toString() {
            return "HandleAndRequestImpl { index = " + getIndex() + ", constraints = " + this.premeasureConstraints + ", isComposed = " + isComposed() + ", isMeasured = " + this.isMeasured + ", isCanceled = " + this.isCanceled + " }";
        }
    }

    static {
    }

    public static /* synthetic */ void getShouldPauseBetweenPrecompositionAndPremeasure$foundation_release$annotations() {
    }

    public static final /* synthetic */ LazyLayoutItemContentFactory access$getItemContentFactory$p(PrefetchHandleProvider r0) {
        return r0.itemContentFactory;
    }

    public static final /* synthetic */ SubcomposeLayoutState access$getSubcomposeLayoutState$p(PrefetchHandleProvider r0) {
        return r0.subcomposeLayoutState;
    }

    public static final /* synthetic */ boolean access$isStateActive$p(PrefetchHandleProvider r0) {
        return r0.isStateActive;
    }

    public PrefetchHandleProvider(LazyLayoutItemContentFactory r1, SubcomposeLayoutState r2, PrefetchScheduler r3) {
        this.itemContentFactory = r1;
        this.subcomposeLayoutState = r2;
        this.executor = r3;
        this.isStateActive = true;
    }

    public final boolean getShouldPauseBetweenPrecompositionAndPremeasure$foundation_release() {
        return this.shouldPauseBetweenPrecompositionAndPremeasure;
    }

    public final void setShouldPauseBetweenPrecompositionAndPremeasure$foundation_release(boolean r1) {
        this.shouldPauseBetweenPrecompositionAndPremeasure = r1;
    }

    public final LazyLayoutPrefetchState.PrefetchHandle schedulePrecomposition(int r7, boolean r8, PrefetchMetrics r9) {
        PrefetchScheduler r1 = this.executor;
        if ((r1 instanceof PriorityPrefetchScheduler) == false) goto L5;
        PriorityPrefetchScheduler r2 = (PriorityPrefetchScheduler) r1;
    L6:
        HandleAndRequestImpl r0 = new HandleAndRequestImpl(this, r7, r9, r2, null);
        executeWithPriority(this.executor, r0, r8);
        AndroidTrace_androidKt.traceValue("compose:lazy:schedule_prefetch:index", r7);
        return r0;
    L5:
        r2 = null;
        goto L6
    }

    public final void onDisposed() {
        this.isStateActive = false;
    }

    /* JADX INFO: renamed from: schedulePremeasure-m8Kt_7k, reason: not valid java name */
    public final LazyLayoutPrefetchState.PrefetchHandle m1307schedulePremeasurem8Kt_7k(int r10, long r11, PrefetchMetrics r13, boolean r14, Function1<? super LazyLayoutPrefetchState.PrefetchResultScope, Unit> r15) {
        PrefetchScheduler r1 = this.executor;
        if ((r1 instanceof PriorityPrefetchScheduler) == false) goto L5;
        PriorityPrefetchScheduler r2 = (PriorityPrefetchScheduler) r1;
    L6:
        HandleAndRequestImpl r0 = new HandleAndRequestImpl(this, r10, r11, r13, r2, r15, null);
        executeWithPriority(this.executor, r0, r14);
        AndroidTrace_androidKt.traceValue("compose:lazy:schedule_prefetch:index", r10);
        return r0;
    L5:
        r2 = null;
        goto L6
    }

    public final void executeWithPriority(PrefetchScheduler r1, PrefetchRequest r2, boolean r3) {
        if ((r1 instanceof PriorityPrefetchScheduler) == false) goto L9;
        if (r3 == false) goto L7;
        ((PriorityPrefetchScheduler) r1).scheduleHighPriorityPrefetch(r2);
        return;
    L7:
        ((PriorityPrefetchScheduler) r1).scheduleLowPriorityPrefetch(r2);
        return;
    L9:
        r1.schedulePrefetch(r2);
    }

    /* JADX INFO: renamed from: createNestedPrefetchRequest-VKLhPVY, reason: not valid java name */
    public final PrefetchRequest m1306createNestedPrefetchRequestVKLhPVY(int r10, long r11, PrefetchMetrics r13) {
        PrefetchScheduler r1 = this.executor;
        if ((r1 instanceof PriorityPrefetchScheduler) == false) goto L5;
        PriorityPrefetchScheduler r2 = (PriorityPrefetchScheduler) r1;
    L7:
        return new HandleAndRequestImpl(this, r10, r11, r13, r2, null, null);
    L5:
        r2 = null;
        goto L7
    }

    public final PrefetchRequest createNestedPrefetchRequest(int r7, PrefetchMetrics r8) {
        PrefetchScheduler r1 = this.executor;
        if ((r1 instanceof PriorityPrefetchScheduler) == false) goto L5;
        PriorityPrefetchScheduler r2 = (PriorityPrefetchScheduler) r1;
    L7:
        return new HandleAndRequestImpl(this, r7, r8, r2, null);
    L5:
        r2 = null;
        goto L7
    }
}
