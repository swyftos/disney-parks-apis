package androidx.compose.foundation.lazy.layout;

import androidx.collection.g1;
import androidx.collection.i1;
import androidx.collection.t0;
import androidx.collection.u0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.v0;
import androidx.compose.ui.platform.y1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import p006j0.a0;
import p006j0.j0;
import p006j0.m0;
import w2.z0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u00037Y4B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0005J3\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\f2\u0012\b\u0002\u0010\u000f\u001a\f0\u000eR\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00028\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0017\u001a\u00020\f*\u00020\u00162\u0006\u0010\u000b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0089\u0001\u0010,\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000 2\u0006\u0010\"\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\f2\u0006\u0010'\u001a\u00020\f2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u0007¢\u0006\u0004\b.\u0010\u0005J\u001f\u00101\u001a\u0004\u0018\u0001002\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010/\u001a\u00020\f¢\u0006\u0004\b1\u00102R*\u00106\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u000e\u0012\f0\u000eR\b\u0012\u0004\u0012\u00028\u00000\u0000038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010;\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00030<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010@R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010@R\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010@R\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010@R\u001a\u0010I\u001a\b\u0012\u0004\u0012\u0002000\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010@R\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0017\u0010Q\u001a\u00020N8\u0006¢\u0006\f\n\u0004\b\u0010\u0010O\u001a\u0004\bK\u0010PR\u0018\u0010S\u001a\u00020\u0012*\u00028\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u0010RR\u0018\u0010\r\u001a\u00020\f*\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bF\u0010TR\u0018\u0010U\u001a\u00020\f*\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010TR\u0011\u0010X\u001a\u00020V8F¢\u0006\u0006\u001a\u0004\bH\u0010W¨\u0006Z"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "Lj0/j0;", "T", "", "<init>", "()V", "key", "", "o", "(Ljava/lang/Object;)V", "n", "item", "", "mainAxisOffset", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$b;", "itemInfo", "k", "(Lj0/j0;ILandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$b;)V", "", "isMovingAway", "q", "(Lj0/j0;Z)V", "", "s", "([ILj0/j0;)I", "consumedScroll", "layoutWidth", "layoutHeight", "", "positionedItems", "Lj0/a0;", "keyIndexMap", "Lj0/m0;", "itemProvider", "isVertical", "isLookingAhead", "laneCount", "hasLookaheadOccurred", "layoutMinOffset", "layoutMaxOffset", "Lkotlinx/coroutines/p0;", "coroutineScope", "Landroidx/compose/ui/graphics/v0;", "graphicsContext", "m", "(IIILjava/util/List;Lj0/a0;Lj0/m0;ZZIZIILkotlinx/coroutines/p0;Landroidx/compose/ui/graphics/v0;)V", "p", "placeableIndex", "Landroidx/compose/foundation/lazy/layout/e;", "e", "(Ljava/lang/Object;I)Landroidx/compose/foundation/lazy/layout/e;", "Landroidx/collection/t0;", "a", "Landroidx/collection/t0;", "keyToItemInfoMap", "b", "Lj0/a0;", "c", "I", "firstVisibleIndex", "Landroidx/collection/u0;", "d", "Landroidx/collection/u0;", "movingAwayKeys", "Ljava/util/List;", "movingInFromStartBound", "f", "movingInFromEndBound", "g", "movingAwayToStartBound", "h", "movingAwayToEndBound", "i", "disappearingItems", "Lw2/t;", "j", "Lw2/t;", "displayingNode", "Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/Modifier;", "()Landroidx/compose/ui/Modifier;", "modifier", "(Lj0/j0;)Z", "hasAnimations", "(Lj0/j0;)I", "crossAxisOffset", "Lu3/r;", "()J", "minSizeToFitDisappearingItems", "DisplayingDisappearingItemsElement", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyLayoutItemAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutItemAnimator.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 6 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 11 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 12 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,587:1\n103#2:588\n35#2,5:589\n104#2:594\n35#2,3:623\n39#2:633\n35#2,5:636\n35#2,5:643\n35#2,5:679\n35#2,5:686\n35#2,3:724\n39#2:733\n32#3:595\n32#3:597\n80#4:596\n80#4:598\n85#4:728\n90#4:730\n80#4:732\n365#5,3:599\n329#5,6:602\n339#5,3:609\n342#5,9:613\n368#5:622\n372#5,3:693\n329#5,6:696\n339#5,3:703\n342#5,2:707\n345#5,6:711\n375#5:717\n1399#6:608\n1270#6:612\n1399#6:658\n1270#6:662\n1399#6:702\n1270#6:706\n1#7:626\n13409#8,2:627\n13409#8,2:629\n13409#8,2:631\n13474#8,3:665\n12574#8,2:668\n13409#8,2:691\n13409#8,2:709\n13474#8,3:718\n13474#8,3:721\n1019#9,2:634\n1010#9,2:641\n1019#9,2:677\n1010#9,2:684\n231#10,3:648\n200#10,7:651\n211#10,3:659\n214#10,2:663\n217#10,6:670\n234#10:676\n54#11:727\n59#11:729\n30#12:731\n*S KotlinDebug\n*F\n+ 1 LazyLayoutItemAnimator.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator\n*L\n89#1:588\n89#1:589,5\n89#1:594\n113#1:623,3\n113#1:633\n189#1:636,5\n199#1:643,5\n289#1:679,5\n314#1:686,5\n433#1:724,3\n433#1:733\n102#1:595\n104#1:597\n102#1:596\n104#1:598\n438#1:728\n439#1:730\n437#1:732\n111#1:599,3\n111#1:602,6\n111#1:609,3\n111#1:613,9\n111#1:622\n368#1:693,3\n368#1:696,6\n368#1:703,3\n368#1:707,2\n368#1:711,6\n368#1:717\n111#1:608\n111#1:612\n210#1:658\n210#1:662\n368#1:702\n368#1:706\n145#1:627,2\n157#1:629,2\n166#1:631,2\n226#1:665,3\n264#1:668,2\n353#1:691,2\n369#1:709,2\n390#1:718,3\n401#1:721,3\n188#1:634,2\n198#1:641,2\n288#1:677,2\n313#1:684,2\n210#1:648,3\n210#1:651,7\n210#1:659,3\n210#1:663,2\n210#1:670,6\n210#1:676\n438#1:727\n439#1:729\n437#1:731\n*E\n"})
public final class LazyLayoutItemAnimator<T extends j0> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private a0 keyIndexMap;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int firstVisibleIndex;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private w2.t displayingNode;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final t0<Object, LazyLayoutItemAnimator<T>.b> keyToItemInfoMap = g1.c();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final u0<Object> movingAwayKeys = i1.b();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final List<T> movingInFromStartBound = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final List<T> movingInFromEndBound = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final List<T> movingAwayToStartBound = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final List<T> movingAwayToEndBound = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final List<androidx.compose.foundation.lazy.layout.e> disappearingItems = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final Modifier modifier = new DisplayingDisappearingItemsElement(this);

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\u00020\n*\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0018\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$DisplayingDisappearingItemsElement;", "Lw2/z0;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$a;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "animator", "<init>", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;)V", "p", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$a;", "node", "", "s", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$a;)V", "Landroidx/compose/ui/platform/y1;", "m", "(Landroidx/compose/ui/platform/y1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final /* data */ class DisplayingDisappearingItemsElement extends z0<DisplayingDisappearingItemsNode> {

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private final LazyLayoutItemAnimator<?> animator;

        public DisplayingDisappearingItemsElement(LazyLayoutItemAnimator<?> lazyLayoutItemAnimator) {
            this.animator = lazyLayoutItemAnimator;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DisplayingDisappearingItemsElement) && Intrinsics.areEqual(this.animator, ((DisplayingDisappearingItemsElement) other).animator);
        }

        public int hashCode() {
            return this.animator.hashCode();
        }

        @Override // w2.z0
        public void m(y1 y1Var) {
            y1Var.d("DisplayingDisappearingItemsElement");
        }

        @Override // w2.z0
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public DisplayingDisappearingItemsNode i() {
            return new DisplayingDisappearingItemsNode(this.animator);
        }

        @Override // w2.z0
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public void o(DisplayingDisappearingItemsNode node) {
            node.M2(this.animator);
        }

        public String toString() {
            return "DisplayingDisappearingItemsElement(animator=" + this.animator + ')';
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$a, reason: from toString */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0082\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0013\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\t\u001a\u00020\b*\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u0019\u0010\u000e\u001a\u00020\b2\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u000e\u0010\u0006J\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$a;", "Landroidx/compose/ui/Modifier$c;", "Lw2/t;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "animator", "<init>", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;)V", "Lg2/c;", "", "j", "(Lg2/c;)V", "v2", "()V", "w2", "M2", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyLayoutItemAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutItemAnimator.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$DisplayingDisappearingItemsNode\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,587:1\n35#2,3:588\n39#2:598\n120#3,7:591\n*S KotlinDebug\n*F\n+ 1 LazyLayoutItemAnimator.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$DisplayingDisappearingItemsNode\n*L\n552#1:588,3\n552#1:598\n556#1:591,7\n*E\n"})
    private static final /* data */ class DisplayingDisappearingItemsNode extends Modifier.c implements w2.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private LazyLayoutItemAnimator<?> animator;

        public DisplayingDisappearingItemsNode(LazyLayoutItemAnimator<?> lazyLayoutItemAnimator) {
            this.animator = lazyLayoutItemAnimator;
        }

        public final void M2(LazyLayoutItemAnimator<?> animator) {
            if (Intrinsics.areEqual(this.animator, animator) || !getNode().getIsAttached()) {
                return;
            }
            this.animator.p();
            ((LazyLayoutItemAnimator) animator).displayingNode = this;
            this.animator = animator;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DisplayingDisappearingItemsNode) && Intrinsics.areEqual(this.animator, ((DisplayingDisappearingItemsNode) other).animator);
        }

        public int hashCode() {
            return this.animator.hashCode();
        }

        @Override // w2.t
        public void j(g2.c cVar) {
            List list = ((LazyLayoutItemAnimator) this.animator).disappearingItems;
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                androidx.compose.foundation.lazy.layout.e eVar = (androidx.compose.foundation.lazy.layout.e) list.get(i6);
                h2.c cVarP = eVar.getLayer();
                if (cVarP != null) {
                    float fI = u3.n.i(eVar.getFinalOffset());
                    float fJ = u3.n.j(eVar.getFinalOffset());
                    float fI2 = fI - u3.n.i(cVarP.getTopLeft());
                    float fJ2 = fJ - u3.n.j(cVarP.getTopLeft());
                    cVar.getDrawContext().getTransform().d(fI2, fJ2);
                    try {
                        h2.e.a(cVar, cVarP);
                        cVar.getDrawContext().getTransform().d(-fI2, -fJ2);
                    } catch (Throwable th) {
                        cVar.getDrawContext().getTransform().d(-fI2, -fJ2);
                        throw th;
                    }
                }
            }
            cVar.M0();
        }

        public String toString() {
            return "DisplayingDisappearingItemsNode(animator=" + this.animator + ')';
        }

        @Override // androidx.compose.ui.Modifier.c
        public void v2() {
            ((LazyLayoutItemAnimator) this.animator).displayingNode = this;
        }

        @Override // androidx.compose.ui.Modifier.c
        public void w2() {
            this.animator.p();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fR4\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00102\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00108\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R$\u0010\u001e\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\f\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010&\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u001f\u001a\u0004\b$\u0010!\"\u0004\b%\u0010#R\"\u0010)\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001f\u001a\u0004\b'\u0010!\"\u0004\b(\u0010#R$\u0010\n\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b*\u0010\u001f\u001a\u0004\b+\u0010!R$\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b+\u0010\u001f\u001a\u0004\b*\u0010!R\u0014\u0010/\u001a\u00020,8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00060"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$b;", "", "<init>", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;)V", "positionedItem", "Lkotlinx/coroutines/p0;", "coroutineScope", "Landroidx/compose/ui/graphics/v0;", "graphicsContext", "", "layoutMinOffset", "layoutMaxOffset", "crossAxisOffset", "", "l", "(Lj0/j0;Lkotlinx/coroutines/p0;Landroidx/compose/ui/graphics/v0;III)V", "", "Landroidx/compose/foundation/lazy/layout/e;", "value", "a", "[Landroidx/compose/foundation/lazy/layout/e;", "b", "()[Landroidx/compose/foundation/lazy/layout/e;", "animations", "Lu3/b;", "Lu3/b;", "c", "()Lu3/b;", "setConstraints-_Sx5XlM", "(Lu3/b;)V", "constraints", "I", "d", "()I", "setCrossAxisOffset", "(I)V", "e", "j", "lane", "h", "k", "span", "f", "g", "", "i", "()Z", "isRunningPlacement", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyLayoutItemAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutItemAnimator.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$ItemInfo\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,587:1\n12574#2,2:588\n1#3:590\n*S KotlinDebug\n*F\n+ 1 LazyLayoutItemAnimator.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$ItemInfo\n*L\n479#1:588,2\n*E\n"})
    final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private u3.b constraints;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private int crossAxisOffset;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private int lane;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private int layoutMinOffset;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private int layoutMaxOffset;

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private androidx.compose.foundation.lazy.layout.e[] animations = p006j0.s.f17502a;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private int span = 1;

        public b() {
        }

        private final boolean i() {
            for (androidx.compose.foundation.lazy.layout.e eVar : this.animations) {
                if (eVar != null && eVar.getIsRunningMovingAwayAnimation()) {
                    return true;
                }
            }
            return false;
        }

        public static /* synthetic */ void m(b bVar, j0 j0Var, p0 p0Var, v0 v0Var, int i6, int i7, int i8, int i9, Object obj) {
            if ((i9 & 32) != 0) {
                i8 = LazyLayoutItemAnimator.this.f(j0Var);
            }
            bVar.l(j0Var, p0Var, v0Var, i6, i7, i8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit n(LazyLayoutItemAnimator lazyLayoutItemAnimator) {
            w2.t tVar = lazyLayoutItemAnimator.displayingNode;
            if (tVar != null) {
                w2.u.a(tVar);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final androidx.compose.foundation.lazy.layout.e[] getAnimations() {
            return this.animations;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final u3.b getConstraints() {
            return this.constraints;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getCrossAxisOffset() {
            return this.crossAxisOffset;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getLane() {
            return this.lane;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final int getLayoutMaxOffset() {
            return this.layoutMaxOffset;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final int getLayoutMinOffset() {
            return this.layoutMinOffset;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final int getSpan() {
            return this.span;
        }

        public final void j(int i6) {
            this.lane = i6;
        }

        public final void k(int i6) {
            this.span = i6;
        }

        public final void l(T positionedItem, p0 coroutineScope, v0 graphicsContext, int layoutMinOffset, int layoutMaxOffset, int crossAxisOffset) {
            if (!i()) {
                this.layoutMinOffset = layoutMinOffset;
                this.layoutMaxOffset = layoutMaxOffset;
            }
            int length = this.animations.length;
            for (int iB = positionedItem.b(); iB < length; iB++) {
                androidx.compose.foundation.lazy.layout.e eVar = this.animations[iB];
                if (eVar != null) {
                    eVar.y();
                }
            }
            if (this.animations.length != positionedItem.b()) {
                Object[] objArrCopyOf = Arrays.copyOf(this.animations, positionedItem.b());
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
                this.animations = (androidx.compose.foundation.lazy.layout.e[]) objArrCopyOf;
            }
            this.constraints = u3.b.a(positionedItem.getConstraints());
            this.crossAxisOffset = crossAxisOffset;
            this.lane = positionedItem.getLane();
            this.span = positionedItem.getSpan();
            int iB2 = positionedItem.b();
            for (int i6 = 0; i6 < iB2; i6++) {
                p006j0.s.c(positionedItem.m(i6));
                androidx.compose.foundation.lazy.layout.e eVar2 = this.animations[i6];
                if (eVar2 != null) {
                    eVar2.y();
                }
                this.animations[i6] = null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 LazyLayoutItemAnimator.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator\n*L\n1#1,102:1\n198#2:103\n*E\n"})
    public static final class c<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a0 f3860a;

        public c(a0 a0Var) {
            this.f3860a = a0Var;
        }

        @Override // java.util.Comparator
        public final int compare(T t6, T t7) {
            return ComparisonsKt.compareValues(Integer.valueOf(this.f3860a.b(((j0) t6).getKey())), Integer.valueOf(this.f3860a.b(((j0) t7).getKey())));
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 LazyLayoutItemAnimator.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator\n*L\n1#1,102:1\n313#2:103\n*E\n"})
    public static final class d<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a0 f3861a;

        public d(a0 a0Var) {
            this.f3861a = a0Var;
        }

        @Override // java.util.Comparator
        public final int compare(T t6, T t7) {
            return ComparisonsKt.compareValues(Integer.valueOf(this.f3861a.b(((j0) t6).getKey())), Integer.valueOf(this.f3861a.b(((j0) t7).getKey())));
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 LazyLayoutItemAnimator.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator\n*L\n1#1,121:1\n188#2:122\n*E\n"})
    public static final class e<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a0 f3862a;

        public e(a0 a0Var) {
            this.f3862a = a0Var;
        }

        @Override // java.util.Comparator
        public final int compare(T t6, T t7) {
            return ComparisonsKt.compareValues(Integer.valueOf(this.f3862a.b(((j0) t7).getKey())), Integer.valueOf(this.f3862a.b(((j0) t6).getKey())));
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 LazyLayoutItemAnimator.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator\n*L\n1#1,121:1\n288#2:122\n*E\n"})
    public static final class f<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a0 f3863a;

        public f(a0 a0Var) {
            this.f3863a = a0Var;
        }

        @Override // java.util.Comparator
        public final int compare(T t6, T t7) {
            return ComparisonsKt.compareValues(Integer.valueOf(this.f3863a.b(((j0) t7).getKey())), Integer.valueOf(this.f3863a.b(((j0) t6).getKey())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int f(j0 j0Var) {
        long jN = j0Var.n(0);
        return !j0Var.getIsVertical() ? u3.n.j(jN) : u3.n.i(jN);
    }

    private final boolean g(T t6) {
        int iB = t6.b();
        for (int i6 = 0; i6 < iB; i6++) {
            p006j0.s.c(t6.m(i6));
        }
        return false;
    }

    private final int h(j0 j0Var) {
        long jN = j0Var.n(0);
        return j0Var.getIsVertical() ? u3.n.j(jN) : u3.n.i(jN);
    }

    private final void k(T item, int mainAxisOffset, LazyLayoutItemAnimator<T>.b itemInfo) {
        int i6 = 0;
        long jN = item.n(0);
        long jF = item.getIsVertical() ? u3.n.f(jN, 0, mainAxisOffset, 1, null) : u3.n.f(jN, mainAxisOffset, 0, 2, null);
        androidx.compose.foundation.lazy.layout.e[] animations = itemInfo.getAnimations();
        int length = animations.length;
        int i7 = 0;
        while (i6 < length) {
            androidx.compose.foundation.lazy.layout.e eVar = animations[i6];
            int i8 = i7 + 1;
            if (eVar != null) {
                eVar.J(u3.n.m(jF, u3.n.l(item.n(i7), jN)));
            }
            i6++;
            i7 = i8;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void l(LazyLayoutItemAnimator lazyLayoutItemAnimator, j0 j0Var, int i6, b bVar, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            LazyLayoutItemAnimator<T>.b bVarE = lazyLayoutItemAnimator.keyToItemInfoMap.e(j0Var.getKey());
            Intrinsics.checkNotNull(bVarE);
            bVar = bVarE;
        }
        lazyLayoutItemAnimator.k(j0Var, i6, bVar);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x005b A[LOOP:0: B:7:0x0015->B:22:0x005b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x005e A[EDGE_INSN: B:26:0x005e->B:23:0x005e BREAK  A[LOOP:0: B:7:0x0015->B:22:0x005b], SYNTHETIC] */
    private final void n() {
        if (this.keyToItemInfoMap.i()) {
            t0<Object, LazyLayoutItemAnimator<T>.b> t0Var = this.keyToItemInfoMap;
            Object[] objArr = t0Var.values;
            long[] jArr = t0Var.metadata;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i6 = 0;
                while (true) {
                    long j6 = jArr[i6];
                    if ((((~j6) << 7) & j6 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i6 != length) {
                            break;
                            break;
                        }
                        i6++;
                    } else {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        for (int i8 = 0; i8 < i7; i8++) {
                            if ((255 & j6) < 128) {
                                for (androidx.compose.foundation.lazy.layout.e eVar : ((b) objArr[(i6 << 3) + i8]).getAnimations()) {
                                    if (eVar != null) {
                                        eVar.y();
                                    }
                                }
                            }
                            j6 >>= 8;
                        }
                        if (i7 != 8) {
                            break;
                        } else if (i6 != length) {
                            break;
                        } else {
                            i6++;
                        }
                    }
                }
            }
            this.keyToItemInfoMap.k();
        }
    }

    private final void o(Object key) {
        androidx.compose.foundation.lazy.layout.e[] animations;
        LazyLayoutItemAnimator<T>.b bVarU = this.keyToItemInfoMap.u(key);
        if (bVarU == null || (animations = bVarU.getAnimations()) == null) {
            return;
        }
        for (androidx.compose.foundation.lazy.layout.e eVar : animations) {
            if (eVar != null) {
                eVar.y();
            }
        }
    }

    private final void q(T item, boolean isMovingAway) {
        LazyLayoutItemAnimator<T>.b bVarE = this.keyToItemInfoMap.e(item.getKey());
        Intrinsics.checkNotNull(bVarE);
        androidx.compose.foundation.lazy.layout.e[] animations = bVarE.getAnimations();
        int length = animations.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length) {
            androidx.compose.foundation.lazy.layout.e eVar = animations[i6];
            int i8 = i7 + 1;
            if (eVar != null) {
                long jN = item.n(i7);
                long jS = eVar.getRawOffset();
                if (!u3.n.h(jS, androidx.compose.foundation.lazy.layout.e.INSTANCE.a()) && !u3.n.h(jS, jN)) {
                    eVar.m(u3.n.l(jN, jS), isMovingAway);
                }
                eVar.J(jN);
            }
            i6++;
            i7 = i8;
        }
    }

    static /* synthetic */ void r(LazyLayoutItemAnimator lazyLayoutItemAnimator, j0 j0Var, boolean z6, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z6 = false;
        }
        lazyLayoutItemAnimator.q(j0Var, z6);
    }

    private final int s(int[] iArr, T t6) {
        int iO = t6.getLane();
        int iJ = t6.getSpan() + iO;
        int iMax = 0;
        while (iO < iJ) {
            int iL = iArr[iO] + t6.getMainAxisSizeWithSpacings();
            iArr[iO] = iL;
            iMax = Math.max(iMax, iL);
            iO++;
        }
        return iMax;
    }

    public final androidx.compose.foundation.lazy.layout.e e(Object key, int placeableIndex) {
        androidx.compose.foundation.lazy.layout.e[] animations;
        LazyLayoutItemAnimator<T>.b bVarE = this.keyToItemInfoMap.e(key);
        if (bVarE == null || (animations = bVarE.getAnimations()) == null) {
            return null;
        }
        return animations[placeableIndex];
    }

    public final long i() {
        long jA = u3.r.INSTANCE.a();
        List<androidx.compose.foundation.lazy.layout.e> list = this.disappearingItems;
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            androidx.compose.foundation.lazy.layout.e eVar = list.get(i6);
            h2.c cVarP = eVar.getLayer();
            if (cVarP != null) {
                int iMax = Math.max((int) (jA >> 32), u3.n.i(eVar.getRawOffset()) + ((int) (cVarP.getSize() >> 32)));
                jA = u3.r.c((((long) Math.max((int) (jA & 4294967295L), u3.n.j(eVar.getRawOffset()) + ((int) (cVarP.getSize() & 4294967295L)))) & 4294967295L) | (((long) iMax) << 32));
            }
        }
        return jA;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Modifier getModifier() {
        return this.modifier;
    }

    /* JADX WARN: Code duplicated, block: B:230:0x00d4 A[EDGE_INSN: B:230:0x00d4->B:42:0x00d4 BREAK  A[LOOP:1: B:28:0x008c->B:40:0x00c9], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c9 A[LOOP:1: B:28:0x008c->B:40:0x00c9, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void m(int consumedScroll, int layoutWidth, int layoutHeight, List<T> positionedItems, a0 keyIndexMap, m0<T> itemProvider, boolean isVertical, boolean isLookingAhead, int laneCount, boolean hasLookaheadOccurred, int layoutMinOffset, int layoutMaxOffset, p0 coroutineScope, v0 graphicsContext) {
        List<T> list;
        boolean z6;
        int layoutMaxOffset2;
        long[] jArr;
        Object[] objArr;
        long[] jArr2;
        Object[] objArr2;
        int i6;
        Object obj;
        LazyLayoutItemAnimator<T>.b bVarE;
        int i7;
        int i8;
        int i9;
        a0 a0Var = this.keyIndexMap;
        this.keyIndexMap = keyIndexMap;
        List<T> list2 = positionedItems;
        int size = list2.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                if (!this.keyToItemInfoMap.h()) {
                    break;
                }
                n();
                return;
            } else if (g(positionedItems.get(i10))) {
                break;
            } else {
                i10++;
            }
        }
        int i11 = this.firstVisibleIndex;
        j0 j0Var = (j0) CollectionsKt.firstOrNull(positionedItems);
        this.firstVisibleIndex = j0Var != null ? j0Var.getIndex() : 0;
        long jD = isVertical ? u3.n.d((((long) consumedScroll) & 4294967295L) | (((long) 0) << 32)) : u3.n.d((((long) consumedScroll) << 32) | (((long) 0) & 4294967295L));
        boolean z7 = isLookingAhead || !hasLookaheadOccurred;
        t0<Object, LazyLayoutItemAnimator<T>.b> t0Var = this.keyToItemInfoMap;
        Object[] objArr3 = t0Var.keys;
        long[] jArr3 = t0Var.metadata;
        int length = jArr3.length - 2;
        if (length >= 0) {
            list = list2;
            int i12 = 0;
            while (true) {
                long j6 = jArr3[i12];
                z6 = z7;
                Object[] objArr4 = objArr3;
                if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i13 = 8 - ((~(i12 - length)) >>> 31);
                    for (int i14 = 0; i14 < i13; i14++) {
                        if ((j6 & 255) < 128) {
                            this.movingAwayKeys.h(objArr4[(i12 << 3) + i14]);
                        }
                        j6 >>= 8;
                    }
                    if (i13 != 8) {
                        break;
                    }
                    if (i12 != length) {
                        break;
                    }
                    i12++;
                    z7 = z6;
                    objArr3 = objArr4;
                } else if (i12 != length) {
                    break;
                    break;
                } else {
                    i12++;
                    z7 = z6;
                    objArr3 = objArr4;
                }
            }
        } else {
            list = list2;
            z6 = z7;
        }
        int size2 = list.size();
        int i15 = 0;
        while (i15 < size2) {
            T t6 = positionedItems.get(i15);
            this.movingAwayKeys.y(t6.getKey());
            if (g(t6)) {
                LazyLayoutItemAnimator<T>.b bVarE2 = this.keyToItemInfoMap.e(t6.getKey());
                int iB = a0Var != null ? a0Var.b(t6.getKey()) : -1;
                boolean z8 = iB == -1 && a0Var != null;
                if (bVarE2 == null) {
                    LazyLayoutItemAnimator<T>.b bVar = new b();
                    b.m(bVar, t6, coroutineScope, graphicsContext, layoutMinOffset, layoutMaxOffset, 0, 32, null);
                    i8 = size2;
                    i9 = i15;
                    this.keyToItemInfoMap.x(t6.getKey(), bVar);
                    if (t6.getIndex() == iB || iB == -1) {
                        long jN = t6.n(0);
                        k(t6, t6.getIsVertical() ? u3.n.j(jN) : u3.n.i(jN), bVar);
                        if (z8) {
                            androidx.compose.foundation.lazy.layout.e[] animations = bVar.getAnimations();
                            for (androidx.compose.foundation.lazy.layout.e eVar : animations) {
                                if (eVar != null) {
                                    eVar.k();
                                    Unit unit = Unit.INSTANCE;
                                }
                            }
                        }
                        Unit unit2 = Unit.INSTANCE;
                    } else if (iB < i11) {
                        this.movingInFromStartBound.add(t6);
                    } else {
                        this.movingInFromEndBound.add(t6);
                    }
                } else {
                    i8 = size2;
                    i9 = i15;
                    if (z6) {
                        b.m(bVarE2, t6, coroutineScope, graphicsContext, layoutMinOffset, layoutMaxOffset, 0, 32, null);
                        androidx.compose.foundation.lazy.layout.e[] animations2 = bVarE2.getAnimations();
                        int length2 = animations2.length;
                        int i16 = 0;
                        while (i16 < length2) {
                            androidx.compose.foundation.lazy.layout.e eVar2 = animations2[i16];
                            androidx.compose.foundation.lazy.layout.e[] eVarArr = animations2;
                            int i17 = length2;
                            if (eVar2 != null && !u3.n.h(eVar2.getRawOffset(), androidx.compose.foundation.lazy.layout.e.INSTANCE.a())) {
                                eVar2.J(u3.n.m(eVar2.getRawOffset(), jD));
                            }
                            i16++;
                            animations2 = eVarArr;
                            length2 = i17;
                        }
                        if (z8) {
                            for (androidx.compose.foundation.lazy.layout.e eVar3 : bVarE2.getAnimations()) {
                                if (eVar3 != null) {
                                    if (eVar3.v()) {
                                        this.disappearingItems.remove(eVar3);
                                        w2.t tVar = this.displayingNode;
                                        if (tVar != null) {
                                            w2.u.a(tVar);
                                            Unit unit3 = Unit.INSTANCE;
                                        }
                                    }
                                    eVar3.k();
                                }
                            }
                        }
                        r(this, t6, false, 2, null);
                    }
                    Unit unit4 = Unit.INSTANCE;
                }
            } else {
                i8 = size2;
                i9 = i15;
                o(t6.getKey());
                Unit unit5 = Unit.INSTANCE;
            }
            i15 = i9 + 1;
            size2 = i8;
        }
        int[] iArr = new int[laneCount];
        if (z6 && a0Var != null) {
            if (!this.movingInFromStartBound.isEmpty()) {
                List<T> list3 = this.movingInFromStartBound;
                if (list3.size() > 1) {
                    CollectionsKt.sortWith(list3, new e(a0Var));
                }
                List<T> list4 = this.movingInFromStartBound;
                int size3 = list4.size();
                for (int i18 = 0; i18 < size3; i18++) {
                    T t7 = list4.get(i18);
                    l(this, t7, layoutMinOffset - s(iArr, t7), null, 4, null);
                    r(this, t7, false, 2, null);
                }
                ArraysKt.fill$default(iArr, 0, 0, 0, 6, (Object) null);
            }
            if (!this.movingInFromEndBound.isEmpty()) {
                List<T> list5 = this.movingInFromEndBound;
                if (list5.size() > 1) {
                    CollectionsKt.sortWith(list5, new c(a0Var));
                }
                List<T> list6 = this.movingInFromEndBound;
                int size4 = list6.size();
                for (int i19 = 0; i19 < size4; i19++) {
                    T t8 = list6.get(i19);
                    l(this, t8, (layoutMaxOffset + s(iArr, t8)) - t8.getMainAxisSizeWithSpacings(), null, 4, null);
                    r(this, t8, false, 2, null);
                }
                ArraysKt.fill$default(iArr, 0, 0, 0, 6, (Object) null);
            }
        }
        u0<Object> u0Var = this.movingAwayKeys;
        Object[] objArr5 = u0Var.elements;
        long[] jArr4 = u0Var.metadata;
        int length3 = jArr4.length - 2;
        if (length3 >= 0) {
            int i20 = 0;
            while (true) {
                long j7 = jArr4[i20];
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i21 = 8 - ((~(i20 - length3)) >>> 31);
                    int i22 = 0;
                    while (i22 < i21) {
                        if ((j7 & 255) >= 128 || (bVarE = this.keyToItemInfoMap.e((obj = objArr5[(i20 << 3) + i22]))) == 0) {
                            jArr2 = jArr4;
                            objArr2 = objArr5;
                            i6 = i22;
                        } else {
                            jArr2 = jArr4;
                            int iB2 = keyIndexMap.b(obj);
                            objArr2 = objArr5;
                            bVarE.k(Math.min(laneCount, bVarE.getSpan()));
                            i6 = i22;
                            bVarE.j(Math.min(laneCount - bVarE.getSpan(), bVarE.getLane()));
                            if (iB2 == -1) {
                                androidx.compose.foundation.lazy.layout.e[] animations3 = bVarE.getAnimations();
                                int length4 = animations3.length;
                                int i23 = 0;
                                boolean z9 = false;
                                int i24 = 0;
                                while (i23 < length4) {
                                    androidx.compose.foundation.lazy.layout.e[] eVarArr2 = animations3;
                                    androidx.compose.foundation.lazy.layout.e eVar4 = eVarArr2[i23];
                                    int i25 = i24 + 1;
                                    if (eVar4 != null) {
                                        if (eVar4.v()) {
                                            Unit unit6 = Unit.INSTANCE;
                                            i7 = i23;
                                            z9 = true;
                                        } else if (eVar4.u()) {
                                            eVar4.y();
                                            bVarE.getAnimations()[i24] = null;
                                            i7 = i23;
                                            this.disappearingItems.remove(eVar4);
                                            w2.t tVar2 = this.displayingNode;
                                            if (tVar2 != null) {
                                                w2.u.a(tVar2);
                                                Unit unit7 = Unit.INSTANCE;
                                            }
                                        } else {
                                            i7 = i23;
                                            if (eVar4.getLayer() != null) {
                                                eVar4.l();
                                            }
                                            if (eVar4.v()) {
                                                this.disappearingItems.add(eVar4);
                                                w2.t tVar3 = this.displayingNode;
                                                if (tVar3 != null) {
                                                    w2.u.a(tVar3);
                                                    Unit unit8 = Unit.INSTANCE;
                                                }
                                                z9 = true;
                                            } else {
                                                eVar4.y();
                                                bVarE.getAnimations()[i24] = null;
                                            }
                                            Unit unit9 = Unit.INSTANCE;
                                        }
                                        i23 = i7 + 1;
                                        animations3 = eVarArr2;
                                        i24 = i25;
                                    } else {
                                        i7 = i23;
                                    }
                                    i23 = i7 + 1;
                                    animations3 = eVarArr2;
                                    i24 = i25;
                                }
                                if (!z9) {
                                    o(obj);
                                }
                                Unit unit10 = Unit.INSTANCE;
                            } else {
                                u3.b constraints = bVarE.getConstraints();
                                Intrinsics.checkNotNull(constraints);
                                j0 j0VarA = itemProvider.a(iB2, bVarE.getLane(), bVarE.getSpan(), constraints.getValue());
                                j0VarA.d(true);
                                androidx.compose.foundation.lazy.layout.e[] animations4 = bVarE.getAnimations();
                                int length5 = animations4.length;
                                int i26 = 0;
                                while (true) {
                                    if (i26 < length5) {
                                        androidx.compose.foundation.lazy.layout.e eVar5 = animations4[i26];
                                        int i27 = length5;
                                        if (eVar5 != null && eVar5.w()) {
                                        }
                                        i26++;
                                        length5 = i27;
                                    } else if (a0Var != null && iB2 == a0Var.b(obj)) {
                                        o(obj);
                                        Unit unit11 = Unit.INSTANCE;
                                    }
                                    bVarE.l(j0VarA, coroutineScope, graphicsContext, layoutMinOffset, layoutMaxOffset, bVarE.getCrossAxisOffset());
                                    if (iB2 < this.firstVisibleIndex) {
                                        this.movingAwayToStartBound.add((T) j0VarA);
                                    } else {
                                        this.movingAwayToEndBound.add((T) j0VarA);
                                    }
                                }
                            }
                        }
                        j7 >>= 8;
                        i22 = i6 + 1;
                        jArr4 = jArr2;
                        objArr5 = objArr2;
                    }
                    jArr = jArr4;
                    objArr = objArr5;
                    if (i21 != 8) {
                        break;
                    }
                } else {
                    jArr = jArr4;
                    objArr = objArr5;
                }
                if (i20 == length3) {
                    break;
                }
                i20++;
                jArr4 = jArr;
                objArr5 = objArr;
            }
        }
        if (!this.movingAwayToStartBound.isEmpty()) {
            List<T> list7 = this.movingAwayToStartBound;
            if (list7.size() > 1) {
                CollectionsKt.sortWith(list7, new f(keyIndexMap));
            }
            List<T> list8 = this.movingAwayToStartBound;
            int size5 = list8.size();
            for (int i28 = 0; i28 < size5; i28++) {
                T t9 = list8.get(i28);
                LazyLayoutItemAnimator<T>.b bVarE3 = this.keyToItemInfoMap.e(t9.getKey());
                Intrinsics.checkNotNull(bVarE3);
                LazyLayoutItemAnimator<T>.b bVar2 = bVarE3;
                t9.h((isLookingAhead ? h((j0) CollectionsKt.first(positionedItems)) : bVar2.getLayoutMinOffset()) - s(iArr, t9), bVar2.getCrossAxisOffset(), layoutWidth, layoutHeight);
                if (z6) {
                    q(t9, true);
                }
            }
            ArraysKt.fill$default(iArr, 0, 0, 0, 6, (Object) null);
        }
        if (!this.movingAwayToEndBound.isEmpty()) {
            List<T> list9 = this.movingAwayToEndBound;
            if (list9.size() > 1) {
                CollectionsKt.sortWith(list9, new d(keyIndexMap));
            }
            List<T> list10 = this.movingAwayToEndBound;
            int size6 = list10.size();
            for (int i29 = 0; i29 < size6; i29++) {
                T t10 = list10.get(i29);
                LazyLayoutItemAnimator<T>.b bVarE4 = this.keyToItemInfoMap.e(t10.getKey());
                Intrinsics.checkNotNull(bVarE4);
                LazyLayoutItemAnimator<T>.b bVar3 = bVarE4;
                int iS = s(iArr, t10);
                if (isLookingAhead) {
                    j0 j0Var2 = (j0) CollectionsKt.last(positionedItems);
                    layoutMaxOffset2 = h(j0Var2) + j0Var2.getMainAxisSizeWithSpacings();
                } else {
                    layoutMaxOffset2 = bVar3.getLayoutMaxOffset();
                }
                t10.h((layoutMaxOffset2 - t10.getMainAxisSizeWithSpacings()) + iS, bVar3.getCrossAxisOffset(), layoutWidth, layoutHeight);
                if (z6) {
                    q(t10, true);
                }
            }
        }
        List<T> list11 = this.movingAwayToStartBound;
        CollectionsKt.reverse(list11);
        Unit unit12 = Unit.INSTANCE;
        positionedItems.addAll(0, list11);
        positionedItems.addAll(this.movingAwayToEndBound);
        this.movingInFromStartBound.clear();
        this.movingInFromEndBound.clear();
        this.movingAwayToStartBound.clear();
        this.movingAwayToEndBound.clear();
        this.movingAwayKeys.m();
    }

    public final void p() {
        n();
        this.keyIndexMap = null;
        this.firstVisibleIndex = -1;
    }
}
