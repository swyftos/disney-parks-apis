package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.foundation.lazy.layout.j;
import androidx.compose.foundation.r1;
import androidx.compose.runtime.k0;
import e0.l;
import e0.m;
import i0.a1;
import i0.b1;
import i0.c1;
import i0.d1;
import i0.l0;
import i0.s0;
import i0.x;
import i0.x0;
import i0.z0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import p002c0.j1;
import p002c0.n1;
import p002c0.p1;
import p002c0.y1;
import p006j0.k;
import p006j0.m1;
import p006j0.p;
import p006j0.t0;
import p006j0.v0;
import p006j0.y0;
import p008k1.o1;
import u1.d0;
import u1.z;
import u2.r0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 ¹\u00012\u00020\u0001:\u0002º\u0001B'\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB%\b\u0017\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\u000bB\u001d\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J$\u0010\u0016\u001a\u00020\u00112\b\b\u0001\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0018\u001a\u00020\u00112\b\b\u0001\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\fJ'\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJA\u0010&\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u001e2'\u0010%\u001a#\b\u0001\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\"\u0012\u0006\u0012\u0004\u0018\u00010#0 ¢\u0006\u0002\b$H\u0096@¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\r2\u0006\u0010*\u001a\u00020\rH\u0000¢\u0006\u0004\b+\u0010)J$\u0010-\u001a\u00020\u00112\b\b\u0001\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b-\u0010\u0017J)\u00104\u001a\u00020\u00112\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020\u00192\b\b\u0002\u00101\u001a\u00020\u0019H\u0000¢\u0006\u0004\b2\u00103J\u001f\u0010:\u001a\u00020\u00022\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u00020\u0002H\u0000¢\u0006\u0004\b8\u00109R\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010;\u001a\u0004\b<\u0010=R$\u0010?\u001a\u00020\u00192\u0006\u0010>\u001a\u00020\u00198\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR(\u0010C\u001a\u0004\u0018\u00010.2\b\u0010>\u001a\u0004\u0018\u00010.8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0016\u0010G\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010@R\u0014\u0010I\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020.0K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u001a\u0010O\u001a\u00020N8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR$\u0010S\u001a\u00020\r2\u0006\u0010>\u001a\u00020\r8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0014\u0010W\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR$\u0010Y\u001a\u00020\u00022\u0006\u0010>\u001a\u00020\u00028\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\"\u0010]\u001a\u00020\u00198\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b]\u0010@\u001a\u0004\b^\u0010B\"\u0004\b_\u0010`R(\u0010b\u001a\u0004\u0018\u00010a2\b\u0010>\u001a\u0004\u0018\u00010a8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR\u001a\u0010g\u001a\u00020f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bg\u0010h\u001a\u0004\bi\u0010jR\u001a\u0010l\u001a\u00020k8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010oR \u0010r\u001a\b\u0012\u0004\u0012\u00020q0p8\u0000X\u0080\u0004¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010uR\u001a\u0010w\u001a\u00020v8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bw\u0010x\u001a\u0004\by\u0010zR\"\u0010|\u001a\u00020{8\u0000X\u0080\u0004¢\u0006\u0014\n\u0004\b|\u0010}\u0012\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0004\b~\u0010\u007fR\u0018\u0010\u0083\u0001\u001a\u00030\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R \u0010\u0086\u0001\u001a\u00030\u0085\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001f\u0010\u008b\u0001\u001a\u00030\u008a\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b\u008b\u0001\u0010M\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001f\u0010\u008e\u0001\u001a\u00030\u008a\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b\u008e\u0001\u0010M\u001a\u0006\b\u008f\u0001\u0010\u008d\u0001R0\u0010\u0094\u0001\u001a\u00020\u00192\u0007\u0010\u0090\u0001\u001a\u00020\u00198V@RX\u0096\u008e\u0002¢\u0006\u0015\n\u0005\b\u0091\u0001\u0010M\u001a\u0005\b\u0092\u0001\u0010B\"\u0005\b\u0093\u0001\u0010`R0\u0010\u0098\u0001\u001a\u00020\u00192\u0007\u0010\u0090\u0001\u001a\u00020\u00198V@RX\u0096\u008e\u0002¢\u0006\u0015\n\u0005\b\u0095\u0001\u0010M\u001a\u0005\b\u0096\u0001\u0010B\"\u0005\b\u0097\u0001\u0010`R\u0018\u0010\u009a\u0001\u001a\u00030\u0099\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0016\u0010\u009d\u0001\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u009c\u0001\u0010\\R\u0012\u0010\u0003\u001a\u00020\u00028G¢\u0006\u0007\u001a\u0005\b\u009e\u0001\u0010\\R\u0012\u0010\u0004\u001a\u00020\u00028G¢\u0006\u0007\u001a\u0005\b\u009f\u0001\u0010\\R\u0013\u0010\u0010\u001a\u00020\u000f8G¢\u0006\b\u001a\u0006\b \u0001\u0010¡\u0001R\u0015\u0010¥\u0001\u001a\u00030¢\u00018F¢\u0006\b\u001a\u0006\b£\u0001\u0010¤\u0001R\u0016\u0010§\u0001\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b¦\u0001\u0010\\R\u0018\u0010«\u0001\u001a\u00030¨\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b©\u0001\u0010ª\u0001R!\u0010±\u0001\u001a\u00030¬\u00018@X\u0080\u0084\u0002¢\u0006\u0010\u001a\u0006\b\u00ad\u0001\u0010®\u0001*\u0006\b¯\u0001\u0010°\u0001R\u0016\u0010²\u0001\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b²\u0001\u0010BR\u0016\u0010´\u0001\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b³\u0001\u0010BR\u0016\u0010¶\u0001\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bµ\u0001\u0010BR\u0016\u0010¸\u0001\u001a\u00020\r8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b·\u0001\u0010V¨\u0006»\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridState;", "Lc0/y1;", "", "firstVisibleItemIndex", "firstVisibleItemScrollOffset", "Li0/a1;", "prefetchStrategy", "<init>", "(IILi0/a1;)V", "Lj0/p;", "cacheWindow", "(Lj0/p;II)V", "(II)V", "", "delta", "Li0/l0;", "layoutInfo", "", "notifyPrefetchOnScroll", "(FLi0/l0;)V", "index", "scrollOffset", "scrollToItem", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestScrollToItem", "", "forceRemeasure", "snapToItemIndexInternal$foundation_release", "(IIZ)V", "snapToItemIndexInternal", "Landroidx/compose/foundation/r1;", "scrollPriority", "Lkotlin/Function2;", "Lc0/p1;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "scroll", "(Landroidx/compose/foundation/r1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dispatchRawDelta", "(F)F", "distance", "onScroll$foundation_release", "onScroll", "animateScrollToItem", "Li0/s0;", "result", "isLookingAhead", "visibleItemsStayedTheSame", "applyMeasureResult$foundation_release", "(Li0/s0;ZZ)V", "applyMeasureResult", "Li0/x;", "itemProvider", "firstItemIndex", "updateScrollPositionIfTheFirstItemWasMoved$foundation_release", "(Li0/x;I)I", "updateScrollPositionIfTheFirstItemWasMoved", "Li0/a1;", "getPrefetchStrategy$foundation_release", "()Li0/a1;", "value", "hasLookaheadOccurred", "Z", "getHasLookaheadOccurred$foundation_release", "()Z", "approachLayoutInfo", "Li0/s0;", "getApproachLayoutInfo$foundation_release", "()Li0/s0;", "executeRequestsInHighPriorityMode", "Li0/c1;", "scrollPosition", "Li0/c1;", "Lk1/o1;", "layoutInfoState", "Lk1/o1;", "Le0/m;", "internalInteractionSource", "Le0/m;", "getInternalInteractionSource$foundation_release", "()Le0/m;", "scrollToBeConsumed", "F", "getScrollToBeConsumed$foundation_release", "()F", "scrollableState", "Lc0/y1;", "numMeasurePasses", "I", "getNumMeasurePasses$foundation_release", "()I", "prefetchingEnabled", "getPrefetchingEnabled$foundation_release", "setPrefetchingEnabled$foundation_release", "(Z)V", "Lu2/r0;", "remeasurement", "Lu2/r0;", "getRemeasurement$foundation_release", "()Lu2/r0;", "Lu2/s0;", "remeasurementModifier", "Lu2/s0;", "getRemeasurementModifier$foundation_release", "()Lu2/s0;", "Lj0/d;", "awaitLayoutModifier", "Lj0/d;", "getAwaitLayoutModifier$foundation_release", "()Lj0/d;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "Li0/t0;", "itemAnimator", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "getItemAnimator$foundation_release", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "Lj0/k;", "beyondBoundsInfo", "Lj0/k;", "getBeyondBoundsInfo$foundation_release", "()Lj0/k;", "Landroidx/compose/foundation/lazy/layout/j;", "prefetchState", "Landroidx/compose/foundation/lazy/layout/j;", "getPrefetchState$foundation_release", "()Landroidx/compose/foundation/lazy/layout/j;", "getPrefetchState$foundation_release$annotations", "()V", "Li0/z0;", "prefetchScope", "Li0/z0;", "Lj0/s0;", "pinnedItems", "Lj0/s0;", "getPinnedItems$foundation_release", "()Lj0/s0;", "Lj0/n1;", "placementScopeInvalidator", "getPlacementScopeInvalidator-zYiylxw$foundation_release", "()Lk1/o1;", "measurementScopeInvalidator", "getMeasurementScopeInvalidator-zYiylxw$foundation_release", "<set-?>", "canScrollForward$delegate", "getCanScrollForward", "setCanScrollForward", "canScrollForward", "canScrollBackward$delegate", "getCanScrollBackward", "setCanScrollBackward", "canScrollBackward", "Lj0/t0;", "_lazyLayoutScrollDeltaBetweenPasses", "Lj0/t0;", "getNumOfItemsToTeleport", "numOfItemsToTeleport", "getFirstVisibleItemIndex", "getFirstVisibleItemScrollOffset", "getLayoutInfo", "()Li0/l0;", "Le0/k;", "getInteractionSource", "()Le0/k;", "interactionSource", "getSlotsPerLine$foundation_release", "slotsPerLine", "Lu3/d;", "getDensity$foundation_release", "()Lu3/d;", "density", "Lkotlin/ranges/IntRange;", "getNearestRange$foundation_release", "()Lkotlin/ranges/IntRange;", "getNearestRange$foundation_release$delegate", "(Landroidx/compose/foundation/lazy/grid/LazyGridState;)Ljava/lang/Object;", "nearestRange", "isScrollInProgress", "getLastScrolledForward", "lastScrolledForward", "getLastScrolledBackward", "lastScrolledBackward", "getScrollDeltaBetweenPasses$foundation_release", "scrollDeltaBetweenPasses", "Companion", "a", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyGridState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridState.kt\nandroidx/compose/foundation/lazy/grid/LazyGridState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,733:1\n85#2:734\n85#2:735\n117#2,2:736\n85#2:738\n117#2,2:739\n51#3,4:741\n1#4:745\n604#5,7:746\n*S KotlinDebug\n*F\n+ 1 LazyGridState.kt\nandroidx/compose/foundation/lazy/grid/LazyGridState\n*L\n395#1:734\n484#1:735\n484#1:736,2\n487#1:738\n487#1:739,2\n505#1:741,4\n317#1:746,7\n*E\n"})
public final class LazyGridState implements y1 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final z<LazyGridState, ?> Saver = u1.b.b(new Function2() { // from class: i0.l1
        public final Object invoke(Object obj, Object obj2) {
            return LazyGridState.Saver$lambda$7((u1.d0) obj, (LazyGridState) obj2);
        }
    }, new Function1() { // from class: i0.m1
        public final Object invoke(Object obj) {
            return LazyGridState.Saver$lambda$8((List) obj);
        }
    });
    private final t0 _lazyLayoutScrollDeltaBetweenPasses;
    private s0 approachLayoutInfo;
    private final p006j0.d awaitLayoutModifier;
    private final k beyondBoundsInfo;

    /* JADX INFO: renamed from: canScrollBackward$delegate, reason: from kotlin metadata */
    private final o1 canScrollBackward;

    /* JADX INFO: renamed from: canScrollForward$delegate, reason: from kotlin metadata */
    private final o1 canScrollForward;
    private boolean executeRequestsInHighPriorityMode;
    private boolean hasLookaheadOccurred;
    private final m internalInteractionSource;
    private final LazyLayoutItemAnimator<i0.t0> itemAnimator;
    private final o1<s0> layoutInfoState;
    private final o1<Unit> measurementScopeInvalidator;
    private int numMeasurePasses;
    private final p006j0.s0 pinnedItems;
    private final o1<Unit> placementScopeInvalidator;
    private final z0 prefetchScope;
    private final j prefetchState;
    private final a1 prefetchStrategy;
    private boolean prefetchingEnabled;
    private r0 remeasurement;
    private final u2.s0 remeasurementModifier;
    private final c1 scrollPosition;
    private float scrollToBeConsumed;
    private final y1 scrollableState;

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.grid.LazyGridState$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridState$a;", "", "<init>", "()V", "Lu1/z;", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "Saver", "Lu1/z;", "a", "()Lu1/z;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final z<LazyGridState, ?> a() {
            return LazyGridState.Saver;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lc0/p1;", "", "<anonymous>", "(Lc0/p1;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.grid.LazyGridState$animateScrollToItem$2", f = "LazyGridState.kt", i = {}, l = {590}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<p1, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f3807j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f3808k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ int f3810m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ int f3811n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i6, int i7, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f3810m = i6;
            this.f3811n = i7;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(p1 p1Var, Continuation<? super Unit> continuation) {
            return create(p1Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = LazyGridState.this.new b(this.f3810m, this.f3811n, continuation);
            bVar.f3808k = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3807j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                v0 v0VarA = d1.a(LazyGridState.this, (p1) this.f3808k);
                int i7 = this.f3810m;
                int i8 = this.f3811n;
                int numOfItemsToTeleport = LazyGridState.this.getNumOfItemsToTeleport();
                u3.d density$foundation_release = LazyGridState.this.getDensity$foundation_release();
                this.f3807j = 1;
                if (y0.c(v0VarA, i7, i8, numOfItemsToTeleport, density$foundation_release, this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J8\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0019\u0010\f\u001a\u0015\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\u0002\b\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"androidx/compose/foundation/lazy/grid/LazyGridState$c", "Li0/z0;", "", "lineIndex", "", "Landroidx/compose/foundation/lazy/layout/j$b;", "b", "(I)Ljava/util/List;", "Lkotlin/Function1;", "Li0/x0;", "", "Lkotlin/ExtensionFunctionType;", "onPrefetchFinished", "a", "(ILkotlin/jvm/functions/Function1;)Ljava/util/List;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyGridState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridState.kt\nandroidx/compose/foundation/lazy/grid/LazyGridState$prefetchScope$1\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,733:1\n604#2,5:734\n610#2:744\n35#3,5:739\n59#4:745\n54#4:747\n90#5:746\n85#5:748\n*S KotlinDebug\n*F\n+ 1 LazyGridState.kt\nandroidx/compose/foundation/lazy/grid/LazyGridState$prefetchScope$1\n*L\n341#1:734,5\n341#1:744\n352#1:739,5\n363#1:745\n365#1:747\n363#1:746\n365#1:748\n*E\n"})
    public static final class c implements z0 {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(List list, Ref.IntRef intRef, List list2, Function1 function1, int i6, s0 s0Var, j.c cVar) {
            int iB = cVar.b();
            int iC = 0;
            for (int i7 = 0; i7 < iB; i7++) {
                iC += (int) (s0Var.getOrientation() == j1.Vertical ? cVar.c(i7) & 4294967295L : cVar.c(i7) >> 32);
            }
            if (list != null) {
                list.add(Integer.valueOf(iC));
            }
            if (intRef.element != list2.size()) {
                intRef.element++;
            } else if (function1 != null && list != null) {
                function1.invoke(new i0.y0(i6, list));
            }
            return Unit.INSTANCE;
        }

        @Override // i0.z0
        public List<j.b> a(final int lineIndex, final Function1<? super x0, Unit> onPrefetchFinished) {
            ArrayList arrayList = new ArrayList();
            final ArrayList arrayList2 = onPrefetchFinished == null ? null : new ArrayList();
            androidx.compose.runtime.snapshots.g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
            LazyGridState lazyGridState = LazyGridState.this;
            androidx.compose.runtime.snapshots.g gVarD = companion.d();
            Function1<Object, Unit> function1G = gVarD != null ? gVarD.g() : null;
            androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
            try {
                final s0 approachLayoutInfo = lazyGridState.getHasLookaheadOccurred() ? lazyGridState.getApproachLayoutInfo() : (s0) lazyGridState.layoutInfoState.getValue();
                if (approachLayoutInfo != null) {
                    final Ref.IntRef intRef = new Ref.IntRef();
                    intRef.element = 1;
                    final List list = (List) approachLayoutInfo.u().invoke(Integer.valueOf(lineIndex));
                    int size = list.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        Pair pair = (Pair) list.get(i6);
                        arrayList.add(lazyGridState.getPrefetchState().i(((Number) pair.getFirst()).intValue(), ((u3.b) pair.getSecond()).getValue(), lazyGridState.executeRequestsInHighPriorityMode, new Function1() { // from class: i0.n1
                            public final Object invoke(Object obj) {
                                return LazyGridState.c.d(arrayList2, intRef, list, onPrefetchFinished, lineIndex, approachLayoutInfo, (androidx.compose.foundation.lazy.layout.j.c) obj);
                            }
                        }));
                    }
                    Unit unit = Unit.INSTANCE;
                }
                return arrayList;
            } finally {
                companion.l(gVarD, gVarE, function1G);
            }
        }

        @Override // i0.z0
        public List<j.b> b(int lineIndex) {
            return a(lineIndex, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/compose/foundation/lazy/grid/LazyGridState$d", "Lu2/s0;", "Lu2/r0;", "remeasurement", "", "f", "(Lu2/r0;)V", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d implements u2.s0 {
        d() {
        }

        @Override // u2.s0
        public void f(r0 remeasurement) {
            LazyGridState.this.remeasurement = remeasurement;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.grid.LazyGridState$requestScrollToItem$1", f = "LazyGridState.kt", i = {}, l = {432}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f3814j;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LazyGridState.this.new e(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3814j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                LazyGridState lazyGridState = LazyGridState.this;
                this.f3814j = 1;
                if (n1.c(lazyGridState, null, this, 1, null) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.lazy.grid.LazyGridState", f = "LazyGridState.kt", i = {0, 0}, l = {475, 476}, m = "scroll", n = {"scrollPriority", "block"}, s = {"L$0", "L$1"})
    static final class f extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f3816j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f3817k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f3818l;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f3820n;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f3818l = obj;
            this.f3820n |= Integer.MIN_VALUE;
            return LazyGridState.this.scroll(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lc0/p1;", "", "<anonymous>", "(Lc0/p1;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.grid.LazyGridState$scrollToItem$2", f = "LazyGridState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class g extends SuspendLambda implements Function2<p1, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f3821j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ int f3823l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ int f3824m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(int i6, int i7, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f3823l = i6;
            this.f3824m = i7;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(p1 p1Var, Continuation<? super Unit> continuation) {
            return create(p1Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LazyGridState.this.new g(this.f3823l, this.f3824m, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f3821j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LazyGridState.this.snapToItemIndexInternal$foundation_release(this.f3823l, this.f3824m, true);
            return Unit.INSTANCE;
        }
    }

    public LazyGridState() {
        this(0, 0, (a1) null, 7, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List Saver$lambda$7(d0 d0Var, LazyGridState lazyGridState) {
        return CollectionsKt.listOf(new Integer[]{Integer.valueOf(lazyGridState.getFirstVisibleItemIndex()), Integer.valueOf(lazyGridState.getFirstVisibleItemScrollOffset())});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LazyGridState Saver$lambda$8(List list) {
        return new LazyGridState(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
    }

    public static /* synthetic */ Object animateScrollToItem$default(LazyGridState lazyGridState, int i6, int i7, Continuation continuation, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i7 = 0;
        }
        return lazyGridState.animateScrollToItem(i6, i7, continuation);
    }

    public static /* synthetic */ void applyMeasureResult$foundation_release$default(LazyGridState lazyGridState, s0 s0Var, boolean z6, boolean z7, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            z7 = false;
        }
        lazyGridState.applyMeasureResult$foundation_release(s0Var, z6, z7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getNumOfItemsToTeleport() {
        return getSlotsPerLine$foundation_release() * 100;
    }

    public static /* synthetic */ void getPrefetchState$foundation_release$annotations() {
    }

    private final void notifyPrefetchOnScroll(float delta, l0 layoutInfo) {
        if (this.prefetchingEnabled) {
            this.prefetchStrategy.f(this.prefetchScope, delta, layoutInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prefetchState$lambda$3(LazyGridState lazyGridState, int i6, m1 m1Var) {
        a1 a1Var = lazyGridState.prefetchStrategy;
        androidx.compose.runtime.snapshots.g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
        androidx.compose.runtime.snapshots.g gVarD = companion.d();
        companion.l(gVarD, companion.e(gVarD), gVarD != null ? gVarD.g() : null);
        a1Var.a(m1Var, i6);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void requestScrollToItem$default(LazyGridState lazyGridState, int i6, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i7 = 0;
        }
        lazyGridState.requestScrollToItem(i6, i7);
    }

    public static /* synthetic */ Object scrollToItem$default(LazyGridState lazyGridState, int i6, int i7, Continuation continuation, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i7 = 0;
        }
        return lazyGridState.scrollToItem(i6, i7, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float scrollableState$lambda$0(LazyGridState lazyGridState, float f6) {
        return -lazyGridState.onScroll$foundation_release(-f6);
    }

    private void setCanScrollBackward(boolean z6) {
        this.canScrollBackward.setValue(Boolean.valueOf(z6));
    }

    private void setCanScrollForward(boolean z6) {
        this.canScrollForward.setValue(Boolean.valueOf(z6));
    }

    public final Object animateScrollToItem(int i6, int i7, Continuation<? super Unit> continuation) {
        Object objA = y1.a(this, null, new b(i6, i7, null), continuation, 1, null);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }

    public final void applyMeasureResult$foundation_release(s0 result, boolean isLookingAhead, boolean visibleItemsStayedTheSame) {
        this.prefetchState.j(result.h().size());
        if (!isLookingAhead && this.hasLookaheadOccurred) {
            this.approachLayoutInfo = result;
            return;
        }
        if (isLookingAhead) {
            this.hasLookaheadOccurred = true;
        }
        this.scrollToBeConsumed -= result.getConsumedScroll();
        this.layoutInfoState.setValue(result);
        setCanScrollBackward(result.j());
        setCanScrollForward(result.getCanScrollForward());
        if (visibleItemsStayedTheSame) {
            this.scrollPosition.i(result.getFirstVisibleLineScrollOffset());
        } else {
            this.scrollPosition.h(result);
            if (this.prefetchingEnabled) {
                this.prefetchStrategy.c(this.prefetchScope, result);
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
    public final s0 getApproachLayoutInfo() {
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

    public final LazyLayoutItemAnimator<i0.t0> getItemAnimator$foundation_release() {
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

    public final l0 getLayoutInfo() {
        return this.layoutInfoState.getValue();
    }

    /* JADX INFO: renamed from: getMeasurementScopeInvalidator-zYiylxw$foundation_release, reason: not valid java name */
    public final o1<Unit> m10getMeasurementScopeInvalidatorzYiylxw$foundation_release() {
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
    public final p006j0.s0 getPinnedItems() {
        return this.pinnedItems;
    }

    /* JADX INFO: renamed from: getPlacementScopeInvalidator-zYiylxw$foundation_release, reason: not valid java name */
    public final o1<Unit> m11getPlacementScopeInvalidatorzYiylxw$foundation_release() {
        return this.placementScopeInvalidator;
    }

    /* JADX INFO: renamed from: getPrefetchState$foundation_release, reason: from getter */
    public final j getPrefetchState() {
        return this.prefetchState;
    }

    /* JADX INFO: renamed from: getPrefetchStrategy$foundation_release, reason: from getter */
    public final a1 getPrefetchStrategy() {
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

    public final int getSlotsPerLine$foundation_release() {
        return this.layoutInfoState.getValue().getSlotsPerLine();
    }

    @Override // p002c0.y1
    public boolean isScrollInProgress() {
        return this.scrollableState.isScrollInProgress();
    }

    public final float onScroll$foundation_release(float distance) {
        s0 s0Var;
        if ((distance < 0.0f && !getCanScrollForward()) || (distance > 0.0f && !getCanScrollBackward())) {
            return 0.0f;
        }
        if (!(Math.abs(this.scrollToBeConsumed) <= 0.5f)) {
            f0.e.c("entered drag with non-zero pending scroll");
        }
        float f6 = this.scrollToBeConsumed + distance;
        this.scrollToBeConsumed = f6;
        if (Math.abs(f6) > 0.5f) {
            float f7 = this.scrollToBeConsumed;
            int iRoundToInt = MathKt.roundToInt(f7);
            s0 s0VarI = this.layoutInfoState.getValue().i(iRoundToInt, !this.hasLookaheadOccurred);
            if (s0VarI != null && (s0Var = this.approachLayoutInfo) != null) {
                s0 s0VarI2 = s0Var != null ? s0Var.i(iRoundToInt, true) : null;
                if (s0VarI2 != null) {
                    this.approachLayoutInfo = s0VarI2;
                } else {
                    s0VarI = null;
                }
            }
            if (s0VarI != null) {
                applyMeasureResult$foundation_release(s0VarI, this.hasLookaheadOccurred, true);
                p006j0.n1.d(this.placementScopeInvalidator);
                notifyPrefetchOnScroll(f7 - this.scrollToBeConsumed, s0VarI);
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
            int i6 = fVar.f3820n;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                fVar.f3820n = i6 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        Object obj = fVar.f3818l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = fVar.f3820n;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            p006j0.d dVar = this.awaitLayoutModifier;
            fVar.f3816j = r1Var;
            fVar.f3817k = function2;
            fVar.f3820n = 1;
            if (dVar.g(fVar) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i7 == 1) {
            function2 = (Function2) fVar.f3817k;
            r1Var = (r1) fVar.f3816j;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i7 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        y1 y1Var = this.scrollableState;
        fVar.f3816j = null;
        fVar.f3817k = null;
        fVar.f3820n = 2;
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
            p006j0.n1.d(this.measurementScopeInvalidator);
            return;
        }
        r0 r0Var = this.remeasurement;
        if (r0Var != null) {
            r0Var.g();
        }
    }

    public final int updateScrollPositionIfTheFirstItemWasMoved$foundation_release(x itemProvider, int firstItemIndex) {
        return this.scrollPosition.j(itemProvider, firstItemIndex);
    }

    public LazyGridState(final int i6, int i7, a1 a1Var) {
        this.prefetchStrategy = a1Var;
        c1 c1Var = new c1(i6, i7);
        this.scrollPosition = c1Var;
        this.layoutInfoState = androidx.compose.runtime.d0.h(androidx.compose.foundation.lazy.grid.b.f3829a, androidx.compose.runtime.d0.j());
        this.internalInteractionSource = l.a();
        this.scrollableState = p002c0.Function1.b(new Function1() { // from class: i0.j1
            public final Object invoke(Object obj) {
                return Float.valueOf(LazyGridState.scrollableState$lambda$0(this.f17111a, ((Float) obj).floatValue()));
            }
        });
        this.prefetchingEnabled = true;
        this.remeasurementModifier = new d();
        this.awaitLayoutModifier = new p006j0.d();
        this.itemAnimator = new LazyLayoutItemAnimator<>();
        this.beyondBoundsInfo = new k();
        this.prefetchState = new j(a1Var.b(), new Function1() { // from class: i0.k1
            public final Object invoke(Object obj) {
                return LazyGridState.prefetchState$lambda$3(this.f17146a, i6, (p006j0.m1) obj);
            }
        });
        this.prefetchScope = new c();
        this.pinnedItems = new p006j0.s0();
        c1Var.getNearestRangeState();
        this.placementScopeInvalidator = p006j0.n1.c(null, 1, null);
        this.measurementScopeInvalidator = p006j0.n1.c(null, 1, null);
        Boolean bool = Boolean.FALSE;
        this.canScrollForward = k0.d(bool, null, 2, null);
        this.canScrollBackward = k0.d(bool, null, 2, null);
        this._lazyLayoutScrollDeltaBetweenPasses = new t0();
    }

    public /* synthetic */ LazyGridState(int i6, int i7, a1 a1Var, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? 0 : i6, (i8 & 2) != 0 ? 0 : i7, (i8 & 4) != 0 ? b1.b(0, 1, null) : a1Var);
    }

    public /* synthetic */ LazyGridState(p pVar, int i6, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(pVar, (i8 & 2) != 0 ? 0 : i6, (i8 & 4) != 0 ? 0 : i7);
    }

    public LazyGridState(p pVar, int i6, int i7) {
        this(i6, i7, new i0.f(pVar));
    }

    public /* synthetic */ LazyGridState(int i6, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? 0 : i6, (i8 & 2) != 0 ? 0 : i7);
    }

    public LazyGridState(int i6, int i7) {
        this(i6, i7, b1.b(0, 1, null));
    }
}
