package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.foundation.lazy.layout.j;
import androidx.compose.foundation.r1;
import e0.l;
import e0.m;
import h0.c0;
import h0.j0;
import h0.k0;
import h0.m0;
import h0.n;
import h0.n0;
import h0.o0;
import h0.p0;
import h0.q0;
import h0.t;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.i;
import p002c0.j1;
import p002c0.p1;
import p002c0.y1;
import p006j0.k;
import p006j0.m1;
import p006j0.n1;
import p006j0.p;
import p006j0.s0;
import p006j0.t0;
import p006j0.v0;
import p006j0.y0;
import p008k1.o1;
import u1.d0;
import u1.z;
import u2.r0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 ¸\u00012\u00020\u0001:\u0002¹\u0001B'\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB%\b\u0017\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\u000bB\u001d\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J$\u0010\u001a\u001a\u00020\u00112\b\b\u0001\u0010\u0018\u001a\u00020\u00022\b\b\u0002\u0010\u0019\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001c\u001a\u00020\u00112\b\b\u0001\u0010\u0018\u001a\u00020\u00022\b\b\u0002\u0010\u0019\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\fJ'\u0010!\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001dH\u0000¢\u0006\u0004\b\u001f\u0010 JA\u0010*\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\"2'\u0010)\u001a#\b\u0001\u0012\u0004\u0012\u00020%\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110&\u0012\u0006\u0012\u0004\u0018\u00010'0$¢\u0006\u0002\b(H\u0096@¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\r2\u0006\u0010.\u001a\u00020\rH\u0000¢\u0006\u0004\b/\u0010-J$\u00101\u001a\u00020\u00112\b\b\u0001\u0010\u0018\u001a\u00020\u00022\b\b\u0002\u0010\u0019\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b1\u0010\u001bJ)\u00107\u001a\u00020\u00112\u0006\u00102\u001a\u00020\u00142\u0006\u00103\u001a\u00020\u001d2\b\b\u0002\u00104\u001a\u00020\u001dH\u0000¢\u0006\u0004\b5\u00106J\u001f\u0010=\u001a\u00020\u00022\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u00020\u0002H\u0000¢\u0006\u0004\b;\u0010<R\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010>\u001a\u0004\b?\u0010@R$\u0010B\u001a\u00020\u001d2\u0006\u0010A\u001a\u00020\u001d8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER(\u0010F\u001a\u0004\u0018\u00010\u00142\b\u0010A\u001a\u0004\u0018\u00010\u00148\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0016\u0010J\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010CR\u0014\u0010L\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00140N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u001a\u0010R\u001a\u00020Q8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR$\u0010V\u001a\u00020\r2\u0006\u0010A\u001a\u00020\r8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u0014\u0010Z\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R$\u0010\\\u001a\u00020\u00022\u0006\u0010A\u001a\u00020\u00028\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R\"\u0010`\u001a\u00020\u001d8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b`\u0010C\u001a\u0004\ba\u0010E\"\u0004\bb\u0010cR(\u0010e\u001a\u0004\u0018\u00010d2\b\u0010A\u001a\u0004\u0018\u00010d8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010hR\u001a\u0010j\u001a\u00020i8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR\u001a\u0010o\u001a\u00020n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u0010rR \u0010u\u001a\b\u0012\u0004\u0012\u00020t0s8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bw\u0010xR\u001a\u0010z\u001a\u00020y8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}R%\u0010\u007f\u001a\u00020~8\u0000X\u0080\u0004¢\u0006\u0017\n\u0005\b\u007f\u0010\u0080\u0001\u0012\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0018\u0010\u0086\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R \u0010\u0089\u0001\u001a\u00030\u0088\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001f\u0010\u008e\u0001\u001a\u00030\u008d\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b\u008e\u0001\u0010P\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R0\u0010\u0095\u0001\u001a\u00020\u001d2\u0007\u0010\u0091\u0001\u001a\u00020\u001d8V@RX\u0096\u008e\u0002¢\u0006\u0015\n\u0005\b\u0092\u0001\u0010P\u001a\u0005\b\u0093\u0001\u0010E\"\u0005\b\u0094\u0001\u0010cR0\u0010\u0099\u0001\u001a\u00020\u001d2\u0007\u0010\u0091\u0001\u001a\u00020\u001d8V@RX\u0096\u008e\u0002¢\u0006\u0015\n\u0005\b\u0096\u0001\u0010P\u001a\u0005\b\u0097\u0001\u0010E\"\u0005\b\u0098\u0001\u0010cR\u001f\u0010\u009a\u0001\u001a\u00030\u008d\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b\u009a\u0001\u0010P\u001a\u0006\b\u009b\u0001\u0010\u0090\u0001R\u0018\u0010\u009d\u0001\u001a\u00030\u009c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0012\u0010\u0003\u001a\u00020\u00028G¢\u0006\u0007\u001a\u0005\b\u009f\u0001\u0010_R\u0012\u0010\u0004\u001a\u00020\u00028G¢\u0006\u0007\u001a\u0005\b \u0001\u0010_R\u0013\u0010\u0010\u001a\u00020\u000f8G¢\u0006\b\u001a\u0006\b¡\u0001\u0010¢\u0001R\u0015\u0010¦\u0001\u001a\u00030£\u00018F¢\u0006\b\u001a\u0006\b¤\u0001\u0010¥\u0001R\u0018\u0010ª\u0001\u001a\u00030§\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b¨\u0001\u0010©\u0001R!\u0010°\u0001\u001a\u00030«\u00018@X\u0080\u0084\u0002¢\u0006\u0010\u001a\u0006\b¬\u0001\u0010\u00ad\u0001*\u0006\b®\u0001\u0010¯\u0001R\u0016\u0010±\u0001\u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b±\u0001\u0010ER\u0016\u0010³\u0001\u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b²\u0001\u0010ER\u0016\u0010µ\u0001\u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b´\u0001\u0010ER\u0016\u0010·\u0001\u001a\u00020\r8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b¶\u0001\u0010Y¨\u0006º\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListState;", "Lc0/y1;", "", "firstVisibleItemIndex", "firstVisibleItemScrollOffset", "Lh0/p0;", "prefetchStrategy", "<init>", "(IILh0/p0;)V", "Lj0/p;", "cacheWindow", "(Lj0/p;II)V", "(II)V", "", "delta", "Lh0/c0;", "layoutInfo", "", "notifyPrefetchOnScroll", "(FLh0/c0;)V", "Lh0/j0;", "measureResult", "traceVisibleItems", "(Lh0/j0;)V", "index", "scrollOffset", "scrollToItem", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestScrollToItem", "", "forceRemeasure", "snapToItemIndexInternal$foundation_release", "(IIZ)V", "snapToItemIndexInternal", "Landroidx/compose/foundation/r1;", "scrollPriority", "Lkotlin/Function2;", "Lc0/p1;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "scroll", "(Landroidx/compose/foundation/r1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dispatchRawDelta", "(F)F", "distance", "onScroll$foundation_release", "onScroll", "animateScrollToItem", "result", "isLookingAhead", "visibleItemsStayedTheSame", "applyMeasureResult$foundation_release", "(Lh0/j0;ZZ)V", "applyMeasureResult", "Lh0/t;", "itemProvider", "firstItemIndex", "updateScrollPositionIfTheFirstItemWasMoved$foundation_release", "(Lh0/t;I)I", "updateScrollPositionIfTheFirstItemWasMoved", "Lh0/p0;", "getPrefetchStrategy$foundation_release", "()Lh0/p0;", "value", "hasLookaheadOccurred", "Z", "getHasLookaheadOccurred$foundation_release", "()Z", "approachLayoutInfo", "Lh0/j0;", "getApproachLayoutInfo$foundation_release", "()Lh0/j0;", "executeRequestsInHighPriorityMode", "Lh0/s0;", "scrollPosition", "Lh0/s0;", "Lk1/o1;", "layoutInfoState", "Lk1/o1;", "Le0/m;", "internalInteractionSource", "Le0/m;", "getInternalInteractionSource$foundation_release", "()Le0/m;", "scrollToBeConsumed", "F", "getScrollToBeConsumed$foundation_release", "()F", "scrollableState", "Lc0/y1;", "numMeasurePasses", "I", "getNumMeasurePasses$foundation_release", "()I", "prefetchingEnabled", "getPrefetchingEnabled$foundation_release", "setPrefetchingEnabled$foundation_release", "(Z)V", "Lu2/r0;", "remeasurement", "Lu2/r0;", "getRemeasurement$foundation_release", "()Lu2/r0;", "Lu2/s0;", "remeasurementModifier", "Lu2/s0;", "getRemeasurementModifier$foundation_release", "()Lu2/s0;", "Lj0/d;", "awaitLayoutModifier", "Lj0/d;", "getAwaitLayoutModifier$foundation_release", "()Lj0/d;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "Lh0/k0;", "itemAnimator", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "getItemAnimator$foundation_release", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "Lj0/k;", "beyondBoundsInfo", "Lj0/k;", "getBeyondBoundsInfo$foundation_release", "()Lj0/k;", "Landroidx/compose/foundation/lazy/layout/j;", "prefetchState", "Landroidx/compose/foundation/lazy/layout/j;", "getPrefetchState$foundation_release", "()Landroidx/compose/foundation/lazy/layout/j;", "getPrefetchState$foundation_release$annotations", "()V", "Lh0/o0;", "prefetchScope", "Lh0/o0;", "Lj0/s0;", "pinnedItems", "Lj0/s0;", "getPinnedItems$foundation_release", "()Lj0/s0;", "Lj0/n1;", "measurementScopeInvalidator", "getMeasurementScopeInvalidator-zYiylxw$foundation_release", "()Lk1/o1;", "<set-?>", "canScrollForward$delegate", "getCanScrollForward", "setCanScrollForward", "canScrollForward", "canScrollBackward$delegate", "getCanScrollBackward", "setCanScrollBackward", "canScrollBackward", "placementScopeInvalidator", "getPlacementScopeInvalidator-zYiylxw$foundation_release", "Lj0/t0;", "_lazyLayoutScrollDeltaBetweenPasses", "Lj0/t0;", "getFirstVisibleItemIndex", "getFirstVisibleItemScrollOffset", "getLayoutInfo", "()Lh0/c0;", "Le0/k;", "getInteractionSource", "()Le0/k;", "interactionSource", "Lu3/d;", "getDensity$foundation_release", "()Lu3/d;", "density", "Lkotlin/ranges/IntRange;", "getNearestRange$foundation_release", "()Lkotlin/ranges/IntRange;", "getNearestRange$foundation_release$delegate", "(Landroidx/compose/foundation/lazy/LazyListState;)Ljava/lang/Object;", "nearestRange", "isScrollInProgress", "getLastScrolledForward", "lastScrolledForward", "getLastScrolledBackward", "lastScrolledBackward", "getScrollDeltaBetweenPasses$foundation_release", "scrollDeltaBetweenPasses", "Companion", "a", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyListState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListState.kt\nandroidx/compose/foundation/lazy/LazyListState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,719:1\n85#2:720\n85#2:721\n117#2,2:722\n85#2:724\n117#2,2:725\n51#3,4:727\n26#4:731\n1#5:732\n604#6,7:733\n604#6,7:740\n*S KotlinDebug\n*F\n+ 1 LazyListState.kt\nandroidx/compose/foundation/lazy/LazyListState\n*L\n360#1:720\n452#1:721\n452#1:722,2\n455#1:724\n455#1:725,2\n475#1:727,4\n486#1:731\n577#1:733,7\n319#1:740,7\n*E\n"})
public final class LazyListState implements y1 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final z<LazyListState, ?> Saver = u1.b.b(new Function2() { // from class: h0.v0
        public final Object invoke(Object obj, Object obj2) {
            return LazyListState.Saver$lambda$8((u1.d0) obj, (LazyListState) obj2);
        }
    }, new Function1() { // from class: h0.w0
        public final Object invoke(Object obj) {
            return LazyListState.Saver$lambda$9((List) obj);
        }
    });
    private final t0 _lazyLayoutScrollDeltaBetweenPasses;
    private j0 approachLayoutInfo;
    private final p006j0.d awaitLayoutModifier;
    private final k beyondBoundsInfo;

    /* JADX INFO: renamed from: canScrollBackward$delegate, reason: from kotlin metadata */
    private final o1 canScrollBackward;

    /* JADX INFO: renamed from: canScrollForward$delegate, reason: from kotlin metadata */
    private final o1 canScrollForward;
    private boolean executeRequestsInHighPriorityMode;
    private boolean hasLookaheadOccurred;
    private final m internalInteractionSource;
    private final LazyLayoutItemAnimator<k0> itemAnimator;
    private final o1<j0> layoutInfoState;
    private final o1<Unit> measurementScopeInvalidator;
    private int numMeasurePasses;
    private final s0 pinnedItems;
    private final o1<Unit> placementScopeInvalidator;
    private final o0 prefetchScope;
    private final j prefetchState;
    private final p0 prefetchStrategy;
    private boolean prefetchingEnabled;
    private r0 remeasurement;
    private final u2.s0 remeasurementModifier;
    private final h0.s0 scrollPosition;
    private float scrollToBeConsumed;
    private final y1 scrollableState;

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.LazyListState$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListState$a;", "", "<init>", "()V", "Lu1/z;", "Landroidx/compose/foundation/lazy/LazyListState;", "Saver", "Lu1/z;", "a", "()Lu1/z;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final z<LazyListState, ?> a() {
            return LazyListState.Saver;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lc0/p1;", "", "<anonymous>", "(Lc0/p1;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.LazyListState$animateScrollToItem$2", f = "LazyListState.kt", i = {}, l = {560}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<p1, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f3737j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f3738k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ int f3740m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ int f3741n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i6, int i7, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f3740m = i6;
            this.f3741n = i7;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(p1 p1Var, Continuation<? super Unit> continuation) {
            return create(p1Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = LazyListState.this.new b(this.f3740m, this.f3741n, continuation);
            bVar.f3738k = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3737j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                v0 v0VarA = h0.t0.a(LazyListState.this, (p1) this.f3738k);
                int i7 = this.f3740m;
                int i8 = this.f3741n;
                u3.d density$foundation_release = LazyListState.this.getDensity$foundation_release();
                this.f3737j = 1;
                if (y0.c(v0VarA, i7, i8, 100, density$foundation_release, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J2\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0019\u0010\b\u001a\u0015\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0002\b\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"androidx/compose/foundation/lazy/LazyListState$c", "Lh0/o0;", "", "index", "Lkotlin/Function1;", "Lh0/m0;", "", "Lkotlin/ExtensionFunctionType;", "onPrefetchFinished", "Landroidx/compose/foundation/lazy/layout/j$b;", "a", "(ILkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/lazy/layout/j$b;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyListState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListState.kt\nandroidx/compose/foundation/lazy/LazyListState$prefetchScope$1\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,719:1\n604#2,7:720\n59#3:727\n54#3:729\n90#4:728\n85#4:730\n*S KotlinDebug\n*F\n+ 1 LazyListState.kt\nandroidx/compose/foundation/lazy/LazyListState$prefetchScope$1\n*L\n332#1:720,7\n343#1:727\n345#1:729\n343#1:728\n345#1:730\n*E\n"})
    public static final class c implements o0 {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(Function1 function1, int i6, j0 j0Var, j.c cVar) {
            if (function1 != null) {
                int iB = cVar.b();
                int iC = 0;
                for (int i7 = 0; i7 < iB; i7++) {
                    iC += (int) (j0Var.getOrientation() == j1.Vertical ? cVar.c(i7) & 4294967295L : cVar.c(i7) >> 32);
                }
                function1.invoke(new n0(i6, iC));
            }
            return Unit.INSTANCE;
        }

        @Override // h0.o0
        public j.b a(final int index, final Function1<? super m0, Unit> onPrefetchFinished) {
            androidx.compose.runtime.snapshots.g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
            LazyListState lazyListState = LazyListState.this;
            androidx.compose.runtime.snapshots.g gVarD = companion.d();
            Function1<Object, Unit> function1G = gVarD != null ? gVarD.g() : null;
            androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
            try {
                final j0 j0Var = (j0) lazyListState.layoutInfoState.getValue();
                return LazyListState.this.getPrefetchState().i(index, j0Var.getChildConstraints(), LazyListState.this.executeRequestsInHighPriorityMode, new Function1() { // from class: h0.z0
                    public final Object invoke(Object obj) {
                        return LazyListState.c.d(onPrefetchFinished, index, j0Var, (androidx.compose.foundation.lazy.layout.j.c) obj);
                    }
                });
            } finally {
                companion.l(gVarD, gVarE, function1G);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/compose/foundation/lazy/LazyListState$d", "Lu2/s0;", "Lu2/r0;", "remeasurement", "", "f", "(Lu2/r0;)V", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d implements u2.s0 {
        d() {
        }

        @Override // u2.s0
        public void f(r0 remeasurement) {
            LazyListState.this.remeasurement = remeasurement;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.LazyListState$requestScrollToItem$1", f = "LazyListState.kt", i = {}, l = {395}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f3744j;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lc0/p1;", "", "<anonymous>", "(Lc0/p1;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.lazy.LazyListState$requestScrollToItem$1$1", f = "LazyListState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<p1, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f3746j;

            a(Continuation<? super a> continuation) {
                super(2, continuation);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(p1 p1Var, Continuation<? super Unit> continuation) {
                return create(p1Var, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f3746j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
        }

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LazyListState.this.new e(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3744j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                LazyListState lazyListState = LazyListState.this;
                a aVar = new a(null);
                this.f3744j = 1;
                if (y1.a(lazyListState, null, aVar, this, 1, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.lazy.LazyListState", f = "LazyListState.kt", i = {0, 0}, l = {443, 444}, m = "scroll", n = {"scrollPriority", "block"}, s = {"L$0", "L$1"})
    static final class f extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f3747j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f3748k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f3749l;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f3751n;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f3749l = obj;
            this.f3751n |= Integer.MIN_VALUE;
            return LazyListState.this.scroll(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lc0/p1;", "", "<anonymous>", "(Lc0/p1;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.LazyListState$scrollToItem$2", f = "LazyListState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class g extends SuspendLambda implements Function2<p1, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f3752j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ int f3754l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ int f3755m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(int i6, int i7, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f3754l = i6;
            this.f3755m = i7;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(p1 p1Var, Continuation<? super Unit> continuation) {
            return create(p1Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LazyListState.this.new g(this.f3754l, this.f3755m, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f3752j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LazyListState.this.snapToItemIndexInternal$foundation_release(this.f3754l, this.f3755m, true);
            return Unit.INSTANCE;
        }
    }

    public LazyListState() {
        this(0, 0, (p0) null, 7, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List Saver$lambda$8(d0 d0Var, LazyListState lazyListState) {
        return CollectionsKt.listOf(new Integer[]{Integer.valueOf(lazyListState.getFirstVisibleItemIndex()), Integer.valueOf(lazyListState.getFirstVisibleItemScrollOffset())});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LazyListState Saver$lambda$9(List list) {
        return new LazyListState(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
    }

    public static /* synthetic */ Object animateScrollToItem$default(LazyListState lazyListState, int i6, int i7, Continuation continuation, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i7 = 0;
        }
        return lazyListState.animateScrollToItem(i6, i7, continuation);
    }

    public static /* synthetic */ void applyMeasureResult$foundation_release$default(LazyListState lazyListState, j0 j0Var, boolean z6, boolean z7, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            z7 = false;
        }
        lazyListState.applyMeasureResult$foundation_release(j0Var, z6, z7);
    }

    public static /* synthetic */ void getPrefetchState$foundation_release$annotations() {
    }

    private final void notifyPrefetchOnScroll(float delta, c0 layoutInfo) {
        if (this.prefetchingEnabled) {
            this.prefetchStrategy.d(this.prefetchScope, delta, layoutInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prefetchState$lambda$3(LazyListState lazyListState, int i6, m1 m1Var) {
        p0 p0Var = lazyListState.prefetchStrategy;
        androidx.compose.runtime.snapshots.g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
        androidx.compose.runtime.snapshots.g gVarD = companion.d();
        companion.l(gVarD, companion.e(gVarD), gVarD != null ? gVarD.g() : null);
        p0Var.a(m1Var, i6);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void requestScrollToItem$default(LazyListState lazyListState, int i6, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i7 = 0;
        }
        lazyListState.requestScrollToItem(i6, i7);
    }

    public static /* synthetic */ Object scrollToItem$default(LazyListState lazyListState, int i6, int i7, Continuation continuation, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i7 = 0;
        }
        return lazyListState.scrollToItem(i6, i7, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float scrollableState$lambda$0(LazyListState lazyListState, float f6) {
        return -lazyListState.onScroll$foundation_release(-f6);
    }

    private void setCanScrollBackward(boolean z6) {
        this.canScrollBackward.setValue(Boolean.valueOf(z6));
    }

    private void setCanScrollForward(boolean z6) {
        this.canScrollForward.setValue(Boolean.valueOf(z6));
    }

    private final void traceVisibleItems(j0 measureResult) {
        k0 k0Var = (k0) CollectionsKt.firstOrNull(measureResult.h());
        k0 k0Var2 = (k0) CollectionsKt.lastOrNull(measureResult.h());
        w3.a.a("firstVisibleItem:index", k0Var != null ? k0Var.getIndex() : -1L);
        w3.a.a("lastVisibleItem:index", k0Var2 != null ? k0Var2.getIndex() : -1L);
    }

    public final Object animateScrollToItem(int i6, int i7, Continuation<? super Unit> continuation) {
        Object objA = y1.a(this, null, new b(i6, i7, null), continuation, 1, null);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }

    public final void applyMeasureResult$foundation_release(j0 result, boolean isLookingAhead, boolean visibleItemsStayedTheSame) {
        k0 firstVisibleItem;
        this.prefetchState.j(result.h().size());
        if (!isLookingAhead && this.hasLookaheadOccurred) {
            this.approachLayoutInfo = result;
            androidx.compose.runtime.snapshots.g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
            androidx.compose.runtime.snapshots.g gVarD = companion.d();
            Function1<Object, Unit> function1G = gVarD != null ? gVarD.g() : null;
            androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
            try {
                if (this._lazyLayoutScrollDeltaBetweenPasses.c() && (firstVisibleItem = result.getFirstVisibleItem()) != null && firstVisibleItem.getIndex() == this.scrollPosition.a() && result.getFirstVisibleItemScrollOffset() == this.scrollPosition.c()) {
                    this._lazyLayoutScrollDeltaBetweenPasses.d();
                }
                Unit unit = Unit.INSTANCE;
                return;
            } finally {
                companion.l(gVarD, gVarE, function1G);
            }
        }
        if (isLookingAhead) {
            this.hasLookaheadOccurred = true;
        }
        setCanScrollBackward(result.j());
        setCanScrollForward(result.getCanScrollForward());
        this.scrollToBeConsumed -= result.getConsumedScroll();
        this.layoutInfoState.setValue(result);
        if (visibleItemsStayedTheSame) {
            this.scrollPosition.i(result.getFirstVisibleItemScrollOffset());
        } else {
            traceVisibleItems(result);
            this.scrollPosition.h(result);
            if (this.prefetchingEnabled) {
                this.prefetchStrategy.e(this.prefetchScope, result);
            }
        }
        if (isLookingAhead) {
            this._lazyLayoutScrollDeltaBetweenPasses.e(result.getScrollBackAmount(), result.getDensity(), result.getCoroutineScope());
        }
        this.numMeasurePasses++;
    }

    @Override // p002c0.y1
    public float dispatchRawDelta(float delta) {
        return this.scrollableState.dispatchRawDelta(delta);
    }

    /* JADX INFO: renamed from: getApproachLayoutInfo$foundation_release, reason: from getter */
    public final j0 getApproachLayoutInfo() {
        return this.approachLayoutInfo;
    }

    /* JADX INFO: renamed from: getAwaitLayoutModifier$foundation_release, reason: from getter */
    public final p006j0.d getAwaitLayoutModifier() {
        return this.awaitLayoutModifier;
    }

    /* JADX INFO: renamed from: getBeyondBoundsInfo$foundation_release, reason: from getter */
    public final k getBeyondBoundsInfo() {
        return this.beyondBoundsInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p002c0.y1
    public boolean getCanScrollBackward() {
        return ((Boolean) this.canScrollBackward.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p002c0.y1
    public boolean getCanScrollForward() {
        return ((Boolean) this.canScrollForward.getValue()).booleanValue();
    }

    public final u3.d getDensity$foundation_release() {
        return this.layoutInfoState.getValue().getDensity();
    }

    public final int getFirstVisibleItemIndex() {
        return this.scrollPosition.a();
    }

    public final int getFirstVisibleItemScrollOffset() {
        return this.scrollPosition.c();
    }

    /* JADX INFO: renamed from: getHasLookaheadOccurred$foundation_release, reason: from getter */
    public final boolean getHasLookaheadOccurred() {
        return this.hasLookaheadOccurred;
    }

    public final e0.k getInteractionSource() {
        return this.internalInteractionSource;
    }

    /* JADX INFO: renamed from: getInternalInteractionSource$foundation_release, reason: from getter */
    public final m getInternalInteractionSource() {
        return this.internalInteractionSource;
    }

    public final LazyLayoutItemAnimator<k0> getItemAnimator$foundation_release() {
        return this.itemAnimator;
    }

    @Override // p002c0.y1
    public boolean getLastScrolledBackward() {
        return this.scrollableState.getLastScrolledBackward();
    }

    @Override // p002c0.y1
    public boolean getLastScrolledForward() {
        return this.scrollableState.getLastScrolledForward();
    }

    public final c0 getLayoutInfo() {
        return this.layoutInfoState.getValue();
    }

    /* JADX INFO: renamed from: getMeasurementScopeInvalidator-zYiylxw$foundation_release, reason: not valid java name */
    public final o1<Unit> m8getMeasurementScopeInvalidatorzYiylxw$foundation_release() {
        return this.measurementScopeInvalidator;
    }

    public final IntRange getNearestRange$foundation_release() {
        return this.scrollPosition.getNearestRangeState().getValue();
    }

    /* JADX INFO: renamed from: getNumMeasurePasses$foundation_release, reason: from getter */
    public final int getNumMeasurePasses() {
        return this.numMeasurePasses;
    }

    /* JADX INFO: renamed from: getPinnedItems$foundation_release, reason: from getter */
    public final s0 getPinnedItems() {
        return this.pinnedItems;
    }

    /* JADX INFO: renamed from: getPlacementScopeInvalidator-zYiylxw$foundation_release, reason: not valid java name */
    public final o1<Unit> m9getPlacementScopeInvalidatorzYiylxw$foundation_release() {
        return this.placementScopeInvalidator;
    }

    /* JADX INFO: renamed from: getPrefetchState$foundation_release, reason: from getter */
    public final j getPrefetchState() {
        return this.prefetchState;
    }

    /* JADX INFO: renamed from: getPrefetchStrategy$foundation_release, reason: from getter */
    public final p0 getPrefetchStrategy() {
        return this.prefetchStrategy;
    }

    /* JADX INFO: renamed from: getPrefetchingEnabled$foundation_release, reason: from getter */
    public final boolean getPrefetchingEnabled() {
        return this.prefetchingEnabled;
    }

    /* JADX INFO: renamed from: getRemeasurement$foundation_release, reason: from getter */
    public final r0 getRemeasurement() {
        return this.remeasurement;
    }

    /* JADX INFO: renamed from: getRemeasurementModifier$foundation_release, reason: from getter */
    public final u2.s0 getRemeasurementModifier() {
        return this.remeasurementModifier;
    }

    public final float getScrollDeltaBetweenPasses$foundation_release() {
        return this._lazyLayoutScrollDeltaBetweenPasses.b();
    }

    /* JADX INFO: renamed from: getScrollToBeConsumed$foundation_release, reason: from getter */
    public final float getScrollToBeConsumed() {
        return this.scrollToBeConsumed;
    }

    @Override // p002c0.y1
    public boolean isScrollInProgress() {
        return this.scrollableState.isScrollInProgress();
    }

    public final float onScroll$foundation_release(float distance) {
        j0 j0Var;
        if ((distance < 0.0f && !getCanScrollForward()) || (distance > 0.0f && !getCanScrollBackward())) {
            return 0.0f;
        }
        if (!(Math.abs(this.scrollToBeConsumed) <= 0.5f)) {
            f0.e.c("entered drag with non-zero pending scroll");
        }
        this.executeRequestsInHighPriorityMode = true;
        float f6 = this.scrollToBeConsumed + distance;
        this.scrollToBeConsumed = f6;
        if (Math.abs(f6) > 0.5f) {
            float f7 = this.scrollToBeConsumed;
            int iRound = Math.round(f7);
            j0 j0VarI = this.layoutInfoState.getValue().i(iRound, !this.hasLookaheadOccurred);
            if (j0VarI != null && (j0Var = this.approachLayoutInfo) != null) {
                j0 j0VarI2 = j0Var != null ? j0Var.i(iRound, true) : null;
                if (j0VarI2 != null) {
                    this.approachLayoutInfo = j0VarI2;
                } else {
                    j0VarI = null;
                }
            }
            if (j0VarI != null) {
                applyMeasureResult$foundation_release(j0VarI, this.hasLookaheadOccurred, true);
                n1.d(this.placementScopeInvalidator);
                notifyPrefetchOnScroll(f7 - this.scrollToBeConsumed, j0VarI);
            } else {
                r0 r0Var = this.remeasurement;
                if (r0Var != null) {
                    r0Var.g();
                }
                notifyPrefetchOnScroll(f7 - this.scrollToBeConsumed, getLayoutInfo());
            }
        }
        if (Math.abs(this.scrollToBeConsumed) <= 0.5f) {
            return distance;
        }
        float f8 = distance - this.scrollToBeConsumed;
        this.scrollToBeConsumed = 0.0f;
        return f8;
    }

    public final void requestScrollToItem(int index, int scrollOffset) {
        if (isScrollInProgress()) {
            i.d(this.layoutInfoState.getValue().getCoroutineScope(), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new e(null), 3, (Object) null);
        }
        snapToItemIndexInternal$foundation_release(index, scrollOffset, false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0060, code lost:
    
        if (r5.scroll(r6, r7, r0) == r1) goto L21;
     */
    @Override // p002c0.y1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object scroll(r1 r1Var, Function2<? super p1, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        f fVar;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i6 = fVar.f3751n;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                fVar.f3751n = i6 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        Object obj = fVar.f3749l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = fVar.f3751n;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            p006j0.d dVar = this.awaitLayoutModifier;
            fVar.f3747j = r1Var;
            fVar.f3748k = function2;
            fVar.f3751n = 1;
            if (dVar.g(fVar) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i7 == 1) {
            function2 = (Function2) fVar.f3748k;
            r1Var = (r1) fVar.f3747j;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i7 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        y1 y1Var = this.scrollableState;
        fVar.f3747j = null;
        fVar.f3748k = null;
        fVar.f3751n = 2;
    }

    public final Object scrollToItem(int i6, int i7, Continuation<? super Unit> continuation) {
        Object objA = y1.a(this, null, new g(i6, i7, null), continuation, 1, null);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }

    public final void setPrefetchingEnabled$foundation_release(boolean z6) {
        this.prefetchingEnabled = z6;
    }

    public final void snapToItemIndexInternal$foundation_release(int index, int scrollOffset, boolean forceRemeasure) {
        if (this.scrollPosition.a() != index || this.scrollPosition.c() != scrollOffset) {
            this.itemAnimator.p();
            Object obj = this.prefetchStrategy;
            androidx.compose.foundation.lazy.layout.a aVar = obj instanceof androidx.compose.foundation.lazy.layout.a ? (androidx.compose.foundation.lazy.layout.a) obj : null;
            if (aVar != null) {
                aVar.y();
            }
        }
        this.scrollPosition.d(index, scrollOffset);
        if (!forceRemeasure) {
            n1.d(this.measurementScopeInvalidator);
            return;
        }
        r0 r0Var = this.remeasurement;
        if (r0Var != null) {
            r0Var.g();
        }
    }

    public final int updateScrollPositionIfTheFirstItemWasMoved$foundation_release(t itemProvider, int firstItemIndex) {
        return this.scrollPosition.j(itemProvider, firstItemIndex);
    }

    public LazyListState(final int i6, int i7, p0 p0Var) {
        this.prefetchStrategy = p0Var;
        h0.s0 s0Var = new h0.s0(i6, i7);
        this.scrollPosition = s0Var;
        this.layoutInfoState = androidx.compose.runtime.d0.h(androidx.compose.foundation.lazy.b.f3762a, androidx.compose.runtime.d0.j());
        this.internalInteractionSource = l.a();
        this.scrollableState = p002c0.Function1.b(new Function1() { // from class: h0.x0
            public final Object invoke(Object obj) {
                return Float.valueOf(LazyListState.scrollableState$lambda$0(this.f16096a, ((Float) obj).floatValue()));
            }
        });
        this.prefetchingEnabled = true;
        this.remeasurementModifier = new d();
        this.awaitLayoutModifier = new p006j0.d();
        this.itemAnimator = new LazyLayoutItemAnimator<>();
        this.beyondBoundsInfo = new k();
        this.prefetchState = new j(p0Var.b(), new Function1() { // from class: h0.y0
            public final Object invoke(Object obj) {
                return LazyListState.prefetchState$lambda$3(this.f16097a, i6, (m1) obj);
            }
        });
        this.prefetchScope = new c();
        this.pinnedItems = new s0();
        s0Var.getNearestRangeState();
        this.measurementScopeInvalidator = n1.c(null, 1, null);
        Boolean bool = Boolean.FALSE;
        this.canScrollForward = androidx.compose.runtime.k0.d(bool, null, 2, null);
        this.canScrollBackward = androidx.compose.runtime.k0.d(bool, null, 2, null);
        this.placementScopeInvalidator = n1.c(null, 1, null);
        this._lazyLayoutScrollDeltaBetweenPasses = new t0();
    }

    public /* synthetic */ LazyListState(int i6, int i7, p0 p0Var, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? 0 : i6, (i8 & 2) != 0 ? 0 : i7, (i8 & 4) != 0 ? q0.b(0, 1, null) : p0Var);
    }

    public /* synthetic */ LazyListState(p pVar, int i6, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(pVar, (i8 & 2) != 0 ? 0 : i6, (i8 & 4) != 0 ? 0 : i7);
    }

    public LazyListState(p pVar, int i6, int i7) {
        this(i6, i7, new n(pVar));
    }

    public /* synthetic */ LazyListState(int i6, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? 0 : i6, (i8 & 2) != 0 ? 0 : i7);
    }

    public LazyListState(int i6, int i7) {
        this(i6, i7, q0.b(0, 1, null));
    }
}
