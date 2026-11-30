package i0;

import android.os.Trace;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState;
import androidx.compose.foundation.x2;
import androidx.compose.ui.platform.g1;
import androidx.core.app.NotificationCompat;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.j1;
import p005k0.n1;
import p005k0.w1;
import p008n1.b3;
import p008n1.w3;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a¤\u0001\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0017\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0018¢\u0006\u0002\b\u001bH\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0087\u0001\u0010)\u001a\u00020(2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\b\u0010'\u001a\u0004\u0018\u00010&H\u0003¢\u0006\u0004\b)\u0010*\u001a)\u00101\u001a\u00020\u001a*\u00020+2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102¨\u00063"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Landroidx/compose/foundation/lazy/LazyListState;", "state", "Landroidx/compose/foundation/layout/s2;", "contentPadding", "", "reverseLayout", "isVertical", "Ld0/w0;", "flingBehavior", "userScrollEnabled", "Landroidx/compose/foundation/OverscrollEffect;", "overscrollEffect", "", "beyondBoundsItemCount", "Lb2/e$b;", "horizontalAlignment", "Landroidx/compose/foundation/layout/j$m;", "verticalArrangement", "Lb2/e$c;", "verticalAlignment", "Landroidx/compose/foundation/layout/j$e;", "horizontalArrangement", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/LazyListScope;", "", "Lkotlin/ExtensionFunctionType;", "content", "b", "(Landroidx/compose/ui/e;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/s2;ZZLd0/w0;ZLandroidx/compose/foundation/OverscrollEffect;ILb2/e$b;Landroidx/compose/foundation/layout/j$m;Lb2/e$c;Landroidx/compose/foundation/layout/j$e;Lkotlin/jvm/functions/Function1;Ln1/m;III)V", "Lkotlin/Function0;", "Li0/t;", "itemProviderLambda", "Lkotlinx/coroutines/p0;", "coroutineScope", "Landroidx/compose/ui/graphics/v0;", "graphicsContext", "Lk0/w1;", "stickyItemsPlacement", "Lk0/g0;", "f", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/s2;ZZILb2/e$b;Lb2/e$c;Landroidx/compose/foundation/layout/j$e;Landroidx/compose/foundation/layout/j$m;Lkotlinx/coroutines/p0;Landroidx/compose/ui/graphics/v0;Lk0/w1;Ln1/m;II)Lk0/g0;", "Landroidx/compose/foundation/lazy/layout/a;", "", "Li0/k0;", "visibleItemsList", "Li0/l0;", "measuredItemProvider", "e", "(Landroidx/compose/foundation/lazy/layout/a;Ljava/util/List;Li0/l0;)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyList.kt\nandroidx/compose/foundation/lazy/LazyListKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n*L\n1#1,424:1\n607#2:425\n604#2,6:426\n1282#3,3:432\n1285#3,3:436\n1282#3,6:441\n605#4:435\n75#5:439\n75#5:440\n27#6,5:447\n*S KotlinDebug\n*F\n+ 1 LazyList.kt\nandroidx/compose/foundation/lazy/LazyListKt\n*L\n90#1:425\n90#1:426,6\n90#1:432,3\n90#1:436,3\n189#1:441,6\n90#1:435\n91#1:439\n92#1:440\n405#1:447,5\n*E\n"})
public final class b0 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyList.kt\nandroidx/compose/foundation/lazy/LazyListKt$rememberLazyListMeasurePolicy$1$1\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,424:1\n109#2,5:425\n109#2,5:430\n32#3:435\n32#3:437\n80#4:436\n80#4:438\n604#5,7:439\n*S KotlinDebug\n*F\n+ 1 LazyList.kt\nandroidx/compose/foundation/lazy/LazyListKt$rememberLazyListMeasurePolicy$1$1\n*L\n253#1:425,5\n258#1:430,5\n276#1:435\n283#1:437\n276#1:436\n283#1:438\n330#1:439,7\n*E\n"})
    static final class a implements p005k0.g0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ LazyListState f12440a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f12441b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ s2 f12442c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f12443d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0<t> f12444e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.j.m f12445f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.j.e f12446g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f12447h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.p0 f12448i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.v0 f12449j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ w1 f12450k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ b2.e.b f12451l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ b2.e.c f12452m;

        /* JADX INFO: renamed from: i0.b0$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J?\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"i0/b0$a$a", "Li0/l0;", "", "index", "", "key", "contentType", "", "Landroidx/compose/ui/layout/v;", "placeables", "Lx3/b;", "constraints", "Li0/k0;", "c", "(ILjava/lang/Object;Ljava/lang/Object;Ljava/util/List;J)Li0/k0;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class C0171a extends l0 {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ boolean f12453e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ p005k0.h0 f12454f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ int f12455g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ int f12456h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ b2.e.b f12457i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ b2.e.c f12458j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ boolean f12459k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ int f12460l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ int f12461m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            final /* synthetic */ long f12462n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            final /* synthetic */ LazyListState f12463o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0171a(long j6, boolean z5, t tVar, p005k0.h0 h0Var, int i6, int i7, b2.e.b bVar, b2.e.c cVar, boolean z6, int i8, int i9, long j7, LazyListState lazyListState) {
                super(j6, z5, tVar, h0Var, null);
                this.f12453e = z5;
                this.f12454f = h0Var;
                this.f12455g = i6;
                this.f12456h = i7;
                this.f12457i = bVar;
                this.f12458j = cVar;
                this.f12459k = z6;
                this.f12460l = i8;
                this.f12461m = i9;
                this.f12462n = j7;
                this.f12463o = lazyListState;
            }

            @Override // i0.l0
            public k0 c(int index, Object key, Object contentType, List<? extends androidx.compose.ui.layout.v> placeables, long constraints) {
                return new k0(index, placeables, this.f12453e, this.f12457i, this.f12458j, this.f12454f.getLayoutDirection(), this.f12459k, this.f12460l, this.f12461m, index == this.f12455g + (-1) ? 0 : this.f12456h, this.f12462n, key, contentType, this.f12463o.getItemAnimator$foundation_release(), constraints, null);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(LazyListState lazyListState, boolean z5, s2 s2Var, boolean z6, Function0<? extends t> function0, androidx.compose.foundation.layout.j.m mVar, androidx.compose.foundation.layout.j.e eVar, int i6, kotlinx.coroutines.p0 p0Var, androidx.compose.ui.graphics.v0 v0Var, w1 w1Var, b2.e.b bVar, b2.e.c cVar) {
            this.f12440a = lazyListState;
            this.f12441b = z5;
            this.f12442c = s2Var;
            this.f12443d = z6;
            this.f12444e = function0;
            this.f12445f = mVar;
            this.f12446g = eVar;
            this.f12447h = i6;
            this.f12448i = p0Var;
            this.f12449j = v0Var;
            this.f12450k = w1Var;
            this.f12451l = bVar;
            this.f12452m = cVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final x2.e0 c(p005k0.h0 h0Var, long j6, int i6, int i7, int i8, int i9, Function1 function1) {
            return h0Var.E1(x3.c.g(j6, i8 + i6), x3.c.f(j6, i9 + i7), MapsKt.emptyMap(), function1);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // p005k0.g0
        public final x2.e0 a(final p005k0.h0 h0Var, final long j6) throws KotlinNothingValueException {
            int i6;
            float spacing;
            long jD;
            n1.a(this.f12440a.m12getMeasurementScopeInvalidatorzYiylxw$foundation_release());
            boolean z5 = this.f12440a.getHasLookaheadOccurred() || h0Var.m1();
            androidx.compose.foundation.x.a(j6, this.f12441b ? j1.Vertical : j1.Horizontal);
            int iR1 = this.f12441b ? h0Var.r1(this.f12442c.c(h0Var.getLayoutDirection())) : h0Var.r1(p2.k(this.f12442c, h0Var.getLayoutDirection()));
            int iR2 = this.f12441b ? h0Var.r1(this.f12442c.b(h0Var.getLayoutDirection())) : h0Var.r1(p2.j(this.f12442c, h0Var.getLayoutDirection()));
            int iR3 = h0Var.r1(this.f12442c.getTop());
            int iR4 = h0Var.r1(this.f12442c.getBottom());
            final int i7 = iR3 + iR4;
            final int i8 = iR1 + iR2;
            boolean z6 = this.f12441b;
            int i9 = z6 ? i7 : i8;
            if (z6 && !this.f12443d) {
                i6 = iR3;
            } else if (z6 && this.f12443d) {
                i6 = iR4;
            } else {
                i6 = (z6 || this.f12443d) ? iR2 : iR1;
            }
            int i10 = i9 - i6;
            long jI = x3.c.i(j6, -i8, -i7);
            t tVar = (t) this.f12444e.invoke();
            tVar.getItemScope().g(x3.b.l(jI), x3.b.k(jI));
            if (this.f12441b) {
                androidx.compose.foundation.layout.j.m mVar = this.f12445f;
                if (mVar == null) {
                    g0.e.b("null verticalArrangement when isVertical == true");
                    throw new KotlinNothingValueException();
                }
                spacing = mVar.getSpacing();
            } else {
                androidx.compose.foundation.layout.j.e eVar = this.f12446g;
                if (eVar == null) {
                    g0.e.b("null horizontalAlignment when isVertical == false");
                    throw new KotlinNothingValueException();
                }
                spacing = eVar.getSpacing();
            }
            int iR5 = h0Var.r1(spacing);
            int itemCount = tVar.getItemCount();
            int iK = this.f12441b ? x3.b.k(j6) - i7 : x3.b.l(j6) - i8;
            if (!this.f12443d || iK > 0) {
                jD = x3.n.d((((long) iR3) & 4294967295L) | (((long) iR1) << 32));
            } else {
                boolean z7 = this.f12441b;
                if (!z7) {
                    iR1 += iK;
                }
                if (z7) {
                    iR3 += iK;
                }
                jD = x3.n.d((((long) iR3) & 4294967295L) | (((long) iR1) << 32));
            }
            C0171a c0171a = new C0171a(jI, this.f12441b, tVar, h0Var, itemCount, iR5, this.f12451l, this.f12452m, this.f12443d, i6, i10, jD, this.f12440a);
            androidx.compose.runtime.snapshots.g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
            LazyListState lazyListState = this.f12440a;
            androidx.compose.runtime.snapshots.g gVarD = companion.d();
            Function1<Object, Unit> function1G = gVarD != null ? gVarD.g() : null;
            androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
            try {
                int iUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release = lazyListState.updateScrollPositionIfTheFirstItemWasMoved$foundation_release(tVar, lazyListState.getFirstVisibleItemIndex());
                int firstVisibleItemScrollOffset = lazyListState.getFirstVisibleItemScrollOffset();
                Unit unit = Unit.INSTANCE;
                companion.l(gVarD, gVarE, function1G);
                j0 j0VarI = i0.i(itemCount, c0171a, iK, i6, i10, iR5, iUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release, firstVisibleItemScrollOffset, (h0Var.m1() || !z5) ? this.f12440a.getScrollToBeConsumed() : this.f12440a.getScrollDeltaBetweenPasses$foundation_release(), jI, this.f12441b, this.f12445f, this.f12446g, this.f12443d, h0Var, this.f12440a.getItemAnimator$foundation_release(), this.f12447h, p005k0.o.a(tVar, this.f12440a.getPinnedItems(), this.f12440a.getBeyondBoundsInfo()), z5, h0Var.m1(), this.f12440a.getApproachLayoutInfo(), this.f12448i, this.f12440a.m13getPlacementScopeInvalidatorzYiylxw$foundation_release(), this.f12449j, this.f12450k, new Function3() { // from class: i0.a0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return b0.a.c(h0Var, j6, i8, i7, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), (Function1) obj3);
                    }
                });
                LazyListState.applyMeasureResult$foundation_release$default(this.f12440a, j0VarI, h0Var.m1(), false, 4, null);
                Object prefetchStrategy = this.f12440a.getPrefetchStrategy();
                androidx.compose.foundation.lazy.layout.a aVar = prefetchStrategy instanceof androidx.compose.foundation.lazy.layout.a ? (androidx.compose.foundation.lazy.layout.a) prefetchStrategy : null;
                if (aVar != null) {
                    b0.e(aVar, j0VarI.h(), c0171a);
                }
                return j0VarI;
            } catch (Throwable th) {
                companion.l(gVarD, gVarE, function1G);
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011c  */
    /* JADX WARN: Code duplicated, block: B:102:0x0122  */
    /* JADX WARN: Code duplicated, block: B:104:0x0128  */
    /* JADX WARN: Code duplicated, block: B:105:0x012b  */
    /* JADX WARN: Code duplicated, block: B:109:0x0133  */
    /* JADX WARN: Code duplicated, block: B:110:0x013a  */
    /* JADX WARN: Code duplicated, block: B:112:0x013e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0148  */
    /* JADX WARN: Code duplicated, block: B:115:0x014b  */
    /* JADX WARN: Code duplicated, block: B:117:0x0150  */
    /* JADX WARN: Code duplicated, block: B:120:0x015a  */
    /* JADX WARN: Code duplicated, block: B:122:0x0161  */
    /* JADX WARN: Code duplicated, block: B:124:0x0165  */
    /* JADX WARN: Code duplicated, block: B:127:0x0170  */
    /* JADX WARN: Code duplicated, block: B:129:0x0175  */
    /* JADX WARN: Code duplicated, block: B:132:0x017e  */
    /* JADX WARN: Code duplicated, block: B:133:0x0181  */
    /* JADX WARN: Code duplicated, block: B:135:0x0187  */
    /* JADX WARN: Code duplicated, block: B:137:0x018f  */
    /* JADX WARN: Code duplicated, block: B:140:0x0196  */
    /* JADX WARN: Code duplicated, block: B:143:0x019f  */
    /* JADX WARN: Code duplicated, block: B:144:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:146:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:148:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:152:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:156:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:159:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:161:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:168:0x01eb A[PHI: r4 r8 r9 r11 r14
  0x01eb: PHI (r4v25 int) = (r4v15 int), (r4v28 int) binds: [B:182:0x0214, B:167:0x01e4] A[DONT_GENERATE, DONT_INLINE]
  0x01eb: PHI (r8v7 b2.e$b) = (r8v2 b2.e$b), (r8v8 b2.e$b) binds: [B:182:0x0214, B:167:0x01e4] A[DONT_GENERATE, DONT_INLINE]
  0x01eb: PHI (r9v12 b2.e$c) = (r9v6 b2.e$c), (r9v13 b2.e$c) binds: [B:182:0x0214, B:167:0x01e4] A[DONT_GENERATE, DONT_INLINE]
  0x01eb: PHI (r11v21 androidx.compose.foundation.layout.j$m) = (r11v16 androidx.compose.foundation.layout.j$m), (r11v22 androidx.compose.foundation.layout.j$m) binds: [B:182:0x0214, B:167:0x01e4] A[DONT_GENERATE, DONT_INLINE]
  0x01eb: PHI (r14v9 int) = (r14v3 int), (r14v1 int) binds: [B:182:0x0214, B:167:0x01e4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:169:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:171:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:173:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:174:0x0200  */
    /* JADX WARN: Code duplicated, block: B:176:0x0204  */
    /* JADX WARN: Code duplicated, block: B:177:0x0206  */
    /* JADX WARN: Code duplicated, block: B:179:0x020a  */
    /* JADX WARN: Code duplicated, block: B:180:0x020d  */
    /* JADX WARN: Code duplicated, block: B:183:0x0216  */
    /* JADX WARN: Code duplicated, block: B:186:0x0220  */
    /* JADX WARN: Code duplicated, block: B:189:0x0250  */
    /* JADX WARN: Code duplicated, block: B:192:0x0277  */
    /* JADX WARN: Code duplicated, block: B:193:0x027e  */
    /* JADX WARN: Code duplicated, block: B:196:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:198:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:200:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:202:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:205:0x0361  */
    /* JADX WARN: Code duplicated, block: B:207:0x036e  */
    /* JADX WARN: Code duplicated, block: B:210:0x0380  */
    /* JADX WARN: Code duplicated, block: B:212:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0073  */
    /* JADX WARN: Code duplicated, block: B:37:0x0076  */
    /* JADX WARN: Code duplicated, block: B:39:0x007a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0080  */
    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    /* JADX WARN: Code duplicated, block: B:46:0x008a  */
    /* JADX WARN: Code duplicated, block: B:47:0x008d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0091  */
    /* JADX WARN: Code duplicated, block: B:51:0x0097  */
    /* JADX WARN: Code duplicated, block: B:52:0x009a  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:77:0x00db  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:92:0x0105  */
    /* JADX WARN: Code duplicated, block: B:93:0x0108  */
    /* JADX WARN: Code duplicated, block: B:96:0x010f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0117  */
    public static final void b(@NotNull final androidx.compose.ui.e eVar, @NotNull final LazyListState lazyListState, @NotNull final s2 s2Var, final boolean z5, final boolean z6, @NotNull final p001d0.w0 w0Var, final boolean z7, @Nullable final OverscrollEffect overscrollEffect, int i6, @Nullable b2.e.b bVar, @Nullable androidx.compose.foundation.layout.j.m mVar, @Nullable b2.e.c cVar, @Nullable androidx.compose.foundation.layout.j.e eVar2, @NotNull final Function1<? super LazyListScope, Unit> function1, @Nullable p008n1.m mVar2, final int i7, final int i8, final int i9) {
        int i10;
        s2 s2Var2;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int iA;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        boolean z8;
        final b2.e.b bVar2;
        final androidx.compose.foundation.layout.j.m mVar3;
        final b2.e.c cVar2;
        final androidx.compose.foundation.layout.j.e eVar3;
        final int i26;
        w3 w3VarC;
        b2.e.b bVar3;
        androidx.compose.foundation.layout.j.m mVar4;
        b2.e.c cVar3;
        b2.e.b bVar4;
        androidx.compose.foundation.layout.j.m mVar5;
        int i27;
        b2.e.c cVar4;
        androidx.compose.foundation.layout.j.e eVar4;
        int i28;
        Object objN;
        w1 w1VarA;
        int i29;
        int i30;
        j1 j1Var;
        j1 j1Var2;
        androidx.compose.ui.e eVarB;
        p008n1.m mVarA = mVar2.A(924924659);
        if ((i9 & 1) != 0) {
            i10 = i7 | 6;
        } else if ((i7 & 6) == 0) {
            i10 = (mVarA.changed(eVar) ? 4 : 2) | i7;
        } else {
            i10 = i7;
        }
        if ((i9 & 2) != 0) {
            i10 |= 48;
        } else if ((i7 & 48) == 0) {
            i10 |= mVarA.changed(lazyListState) ? 32 : 16;
        }
        if ((i9 & 4) == 0) {
            if ((i7 & 384) == 0) {
                s2Var2 = s2Var;
                i10 |= mVarA.changed(s2Var2) ? 256 : 128;
            }
            if ((i9 & 8) != 0) {
                i10 |= 3072;
            } else if ((i7 & 3072) == 0) {
                if (mVarA.t(z5)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i10 |= i11;
            }
            if ((i9 & 16) != 0) {
                i10 |= 24576;
            } else if ((i7 & 24576) == 0) {
                if (mVarA.t(z6)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i10 |= i12;
            }
            if ((i9 & 32) != 0) {
                if ((i7 & 196608) == 0) {
                    if (mVarA.changed(w0Var)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i10 |= i13;
                }
                if ((i9 & 64) != 0) {
                    i10 |= 1572864;
                } else if ((i7 & 1572864) == 0) {
                    if (mVarA.t(z7)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i10 |= i14;
                }
                if ((i9 & 128) != 0) {
                    if ((i7 & 12582912) == 0) {
                        if (mVarA.changed(overscrollEffect)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i10 |= i15;
                    }
                    if ((i7 & 100663296) == 0) {
                        if ((i9 & 256) == 0) {
                            iA = i6;
                            int i31 = mVarA.w(iA) ? 67108864 : 33554432;
                            i10 |= i31;
                        } else {
                            iA = i6;
                        }
                        i10 |= i31;
                    } else {
                        iA = i6;
                    }
                    i16 = i9 & 512;
                    if (i16 != 0) {
                        i10 |= 805306368;
                    } else if ((i7 & 805306368) == 0) {
                        if (mVarA.changed(bVar)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i10 |= i17;
                    }
                    i18 = i9 & 1024;
                    if (i18 != 0) {
                        i19 = i8 | 6;
                    } else if ((i8 & 6) == 0) {
                        if (mVarA.changed(mVar)) {
                            i20 = 4;
                        } else {
                            i20 = 2;
                        }
                        i19 = i8 | i20;
                    } else {
                        i19 = i8;
                    }
                    i21 = i9 & 2048;
                    if (i21 != 0) {
                        i19 |= 48;
                    } else if ((i8 & 48) != 0) {
                        i19 |= mVarA.changed(cVar) ? 32 : 16;
                    }
                    i22 = i19;
                    i23 = i9 & NotificationCompat.FLAG_BUBBLE;
                    if (i23 != 0) {
                        i25 = i22 | 384;
                    } else {
                        i24 = i22;
                        if ((i8 & 384) != 0) {
                            i24 |= mVarA.changed(eVar2) ? 256 : 128;
                        }
                        i25 = i24;
                    }
                    if ((i9 & 8192) != 0) {
                        i25 |= 3072;
                    } else if ((i8 & 3072) == 0) {
                        i25 |= mVarA.P(function1) ? 2048 : 1024;
                    }
                    if ((306783379 & i10) == 306783378 || (i25 & 1171) != 1170) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (mVarA.e(z8, i10 & 1)) {
                        mVarA.Q();
                        if ((i7 & 1) != 0 || mVarA.p()) {
                            if ((i9 & 256) != 0) {
                                i10 &= -234881025;
                                iA = b1.a(mVarA, 0);
                            }
                            if (i16 != 0) {
                                bVar3 = null;
                            } else {
                                bVar3 = bVar;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            if (i21 != 0) {
                                cVar3 = null;
                            } else {
                                cVar3 = cVar;
                            }
                            bVar4 = bVar3;
                            mVar5 = mVar4;
                            i27 = i10;
                            cVar4 = cVar3;
                            if (i23 != 0) {
                                eVar4 = null;
                            }
                            mVarA.H();
                            if (p008n1.w.P()) {
                                p008n1.w.Y(924924659, i27, i25, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:85)");
                            }
                            i28 = (i27 >> 3) & 14;
                            Function0<t> function0C = y.c(lazyListState, function1, mVarA, i28 | ((i25 >> 6) & 112));
                            int i32 = i27 >> 9;
                            int i33 = i25;
                            LazyLayoutSemanticState lazyLayoutSemanticStateA = u0.a(lazyListState, z6, mVarA, i28 | (i32 & 112));
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                                mVarA.G(objN);
                            }
                            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) objN;
                            androidx.compose.ui.graphics.v0 v0Var = (androidx.compose.ui.graphics.v0) mVarA.l(g1.i());
                            if (((Boolean) mVarA.l(g1.o())).booleanValue()) {
                                w1VarA = null;
                            } else {
                                w1VarA = w1.INSTANCE.a();
                            }
                            int i34 = i33 << 18;
                            int i35 = (i27 & 65520) | (i32 & 458752) | (i32 & 3670016) | (i34 & 29360128) | (i34 & 234881024) | ((i33 << 27) & 1879048192);
                            i29 = iA;
                            w1 w1Var = w1VarA;
                            i30 = i27;
                            p005k0.g0 g0VarF = f(function0C, lazyListState, s2Var2, z5, z6, i29, bVar4, cVar4, eVar4, mVar5, p0Var, v0Var, w1Var, mVarA, i35, 0);
                            b2.e.b bVar5 = bVar4;
                            b2.e.c cVar5 = cVar4;
                            androidx.compose.foundation.layout.j.e eVar5 = eVar4;
                            androidx.compose.foundation.layout.j.m mVar6 = mVar5;
                            if (z6) {
                                j1Var = j1.Vertical;
                            } else {
                                j1Var = j1.Horizontal;
                            }
                            j1Var2 = j1Var;
                            if (z7) {
                                mVarA.s(-2077085864);
                                eVarB = androidx.compose.foundation.lazy.layout.d.b(androidx.compose.ui.e.INSTANCE, j.a(lazyListState, i29, mVarA, i28 | ((i30 >> 21) & 112)), lazyListState.getBeyondBoundsInfo(), z5, j1Var2);
                                mVarA.q();
                            } else {
                                mVarA.s(-2076657041);
                                mVarA.q();
                                eVarB = androidx.compose.ui.e.INSTANCE;
                            }
                            p005k0.Function0.b(function0C, x2.a(androidx.compose.foundation.lazy.layout.l.c(eVar.then(lazyListState.getRemeasurementModifier()).then(lazyListState.getAwaitLayoutModifier()), function0C, lazyLayoutSemanticStateA, j1Var2, z7, z5, mVarA, ((i30 >> 6) & 57344) | ((i30 << 6) & 458752)).then(eVarB).then(lazyListState.getItemAnimator$foundation_release().getModifier()), lazyListState, j1Var2, z7, z5, w0Var, lazyListState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyListState.getPrefetchState(), g0VarF, mVarA, 0, 0);
                            if (p008n1.w.P()) {
                                p008n1.w.X();
                            }
                            i26 = i29;
                            bVar2 = bVar5;
                            cVar2 = cVar5;
                            eVar3 = eVar5;
                            mVar3 = mVar6;
                        } else {
                            mVarA.n();
                            if ((i9 & 256) != 0) {
                                i10 &= -234881025;
                            }
                            bVar4 = bVar;
                            mVar5 = mVar;
                            cVar4 = cVar;
                            i27 = i10;
                        }
                        eVar4 = eVar2;
                        mVarA.H();
                        if (p008n1.w.P()) {
                            p008n1.w.Y(924924659, i27, i25, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:85)");
                        }
                        i28 = (i27 >> 3) & 14;
                        Function0<t> function0C2 = y.c(lazyListState, function1, mVarA, i28 | ((i25 >> 6) & 112));
                        int i36 = i27 >> 9;
                        int i37 = i25;
                        LazyLayoutSemanticState lazyLayoutSemanticStateA2 = u0.a(lazyListState, z6, mVarA, i28 | (i36 & 112));
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                            mVarA.G(objN);
                        }
                        kotlinx.coroutines.p0 p0Var2 = (kotlinx.coroutines.p0) objN;
                        androidx.compose.ui.graphics.v0 v0Var2 = (androidx.compose.ui.graphics.v0) mVarA.l(g1.i());
                        if (((Boolean) mVarA.l(g1.o())).booleanValue()) {
                            w1VarA = w1.INSTANCE.a();
                        } else {
                            w1VarA = null;
                        }
                        int i38 = i37 << 18;
                        int i39 = (i27 & 65520) | (i36 & 458752) | (i36 & 3670016) | (i38 & 29360128) | (i38 & 234881024) | ((i37 << 27) & 1879048192);
                        i29 = iA;
                        w1 w1Var2 = w1VarA;
                        i30 = i27;
                        p005k0.g0 g0VarF2 = f(function0C2, lazyListState, s2Var2, z5, z6, i29, bVar4, cVar4, eVar4, mVar5, p0Var2, v0Var2, w1Var2, mVarA, i39, 0);
                        b2.e.b bVar6 = bVar4;
                        b2.e.c cVar6 = cVar4;
                        androidx.compose.foundation.layout.j.e eVar6 = eVar4;
                        androidx.compose.foundation.layout.j.m mVar7 = mVar5;
                        if (z6) {
                            j1Var = j1.Vertical;
                        } else {
                            j1Var = j1.Horizontal;
                        }
                        j1Var2 = j1Var;
                        if (z7) {
                            mVarA.s(-2077085864);
                            eVarB = androidx.compose.foundation.lazy.layout.d.b(androidx.compose.ui.e.INSTANCE, j.a(lazyListState, i29, mVarA, i28 | ((i30 >> 21) & 112)), lazyListState.getBeyondBoundsInfo(), z5, j1Var2);
                            mVarA.q();
                        } else {
                            mVarA.s(-2076657041);
                            mVarA.q();
                            eVarB = androidx.compose.ui.e.INSTANCE;
                        }
                        p005k0.Function0.b(function0C2, x2.a(androidx.compose.foundation.lazy.layout.l.c(eVar.then(lazyListState.getRemeasurementModifier()).then(lazyListState.getAwaitLayoutModifier()), function0C2, lazyLayoutSemanticStateA2, j1Var2, z7, z5, mVarA, ((i30 >> 6) & 57344) | ((i30 << 6) & 458752)).then(eVarB).then(lazyListState.getItemAnimator$foundation_release().getModifier()), lazyListState, j1Var2, z7, z5, w0Var, lazyListState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyListState.getPrefetchState(), g0VarF2, mVarA, 0, 0);
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        i26 = i29;
                        bVar2 = bVar6;
                        cVar2 = cVar6;
                        eVar3 = eVar6;
                        mVar3 = mVar7;
                    } else {
                        mVarA.n();
                        bVar2 = bVar;
                        mVar3 = mVar;
                        cVar2 = cVar;
                        eVar3 = eVar2;
                        i26 = iA;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i0.z
                            public final Object invoke(Object obj, Object obj2) {
                                return b0.c(eVar, lazyListState, s2Var, z5, z6, w0Var, z7, overscrollEffect, i26, bVar2, mVar3, cVar2, eVar3, function1, i7, i8, i9, (p008n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i10 |= 12582912;
                if ((i7 & 100663296) == 0) {
                    if ((i9 & 256) == 0) {
                        iA = i6;
                        if (mVarA.w(iA)) {
                        }
                        i10 |= i31;
                    } else {
                        iA = i6;
                    }
                    i10 |= i31;
                } else {
                    iA = i6;
                }
                i16 = i9 & 512;
                if (i16 != 0) {
                    i10 |= 805306368;
                } else if ((i7 & 805306368) == 0) {
                    if (mVarA.changed(bVar)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i10 |= i17;
                }
                i18 = i9 & 1024;
                if (i18 != 0) {
                    i19 = i8 | 6;
                } else if ((i8 & 6) == 0) {
                    if (mVarA.changed(mVar)) {
                        i20 = 4;
                    } else {
                        i20 = 2;
                    }
                    i19 = i8 | i20;
                } else {
                    i19 = i8;
                }
                i21 = i9 & 2048;
                if (i21 != 0) {
                    i19 |= 48;
                } else if ((i8 & 48) != 0) {
                    i19 |= mVarA.changed(cVar) ? 32 : 16;
                }
                i22 = i19;
                i23 = i9 & NotificationCompat.FLAG_BUBBLE;
                if (i23 != 0) {
                    i25 = i22 | 384;
                } else {
                    i24 = i22;
                    if ((i8 & 384) != 0) {
                        i24 |= mVarA.changed(eVar2) ? 256 : 128;
                    }
                    i25 = i24;
                }
                if ((i9 & 8192) != 0) {
                    i25 |= 3072;
                } else if ((i8 & 3072) == 0) {
                    i25 |= mVarA.P(function1) ? 2048 : 1024;
                }
                if ((306783379 & i10) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (mVarA.e(z8, i10 & 1)) {
                    mVarA.Q();
                    if ((i7 & 1) != 0) {
                        if ((i9 & 256) != 0) {
                            i10 &= -234881025;
                            iA = b1.a(mVarA, 0);
                        }
                        if (i16 != 0) {
                            bVar3 = null;
                        } else {
                            bVar3 = bVar;
                        }
                        if (i18 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        if (i21 != 0) {
                            cVar3 = null;
                        } else {
                            cVar3 = cVar;
                        }
                        bVar4 = bVar3;
                        mVar5 = mVar4;
                        i27 = i10;
                        cVar4 = cVar3;
                        if (i23 != 0) {
                            eVar4 = null;
                        } else {
                            eVar4 = eVar2;
                        }
                    } else {
                        if ((i9 & 256) != 0) {
                            i10 &= -234881025;
                            iA = b1.a(mVarA, 0);
                        }
                        if (i16 != 0) {
                            bVar3 = null;
                        } else {
                            bVar3 = bVar;
                        }
                        if (i18 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        if (i21 != 0) {
                            cVar3 = null;
                        } else {
                            cVar3 = cVar;
                        }
                        bVar4 = bVar3;
                        mVar5 = mVar4;
                        i27 = i10;
                        cVar4 = cVar3;
                        if (i23 != 0) {
                            eVar4 = null;
                        } else {
                            eVar4 = eVar2;
                        }
                    }
                    mVarA.H();
                    if (p008n1.w.P()) {
                        p008n1.w.Y(924924659, i27, i25, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:85)");
                    }
                    i28 = (i27 >> 3) & 14;
                    Function0<t> function0C3 = y.c(lazyListState, function1, mVarA, i28 | ((i25 >> 6) & 112));
                    int i310 = i27 >> 9;
                    int i311 = i25;
                    LazyLayoutSemanticState lazyLayoutSemanticStateA3 = u0.a(lazyListState, z6, mVarA, i28 | (i310 & 112));
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                        mVarA.G(objN);
                    }
                    kotlinx.coroutines.p0 p0Var3 = (kotlinx.coroutines.p0) objN;
                    androidx.compose.ui.graphics.v0 v0Var3 = (androidx.compose.ui.graphics.v0) mVarA.l(g1.i());
                    if (((Boolean) mVarA.l(g1.o())).booleanValue()) {
                        w1VarA = w1.INSTANCE.a();
                    } else {
                        w1VarA = null;
                    }
                    int i312 = i311 << 18;
                    int i313 = (i27 & 65520) | (i310 & 458752) | (i310 & 3670016) | (i312 & 29360128) | (i312 & 234881024) | ((i311 << 27) & 1879048192);
                    i29 = iA;
                    w1 w1Var3 = w1VarA;
                    i30 = i27;
                    p005k0.g0 g0VarF3 = f(function0C3, lazyListState, s2Var2, z5, z6, i29, bVar4, cVar4, eVar4, mVar5, p0Var3, v0Var3, w1Var3, mVarA, i313, 0);
                    b2.e.b bVar7 = bVar4;
                    b2.e.c cVar7 = cVar4;
                    androidx.compose.foundation.layout.j.e eVar7 = eVar4;
                    androidx.compose.foundation.layout.j.m mVar8 = mVar5;
                    if (z6) {
                        j1Var = j1.Vertical;
                    } else {
                        j1Var = j1.Horizontal;
                    }
                    j1Var2 = j1Var;
                    if (z7) {
                        mVarA.s(-2077085864);
                        eVarB = androidx.compose.foundation.lazy.layout.d.b(androidx.compose.ui.e.INSTANCE, j.a(lazyListState, i29, mVarA, i28 | ((i30 >> 21) & 112)), lazyListState.getBeyondBoundsInfo(), z5, j1Var2);
                        mVarA.q();
                    } else {
                        mVarA.s(-2076657041);
                        mVarA.q();
                        eVarB = androidx.compose.ui.e.INSTANCE;
                    }
                    p005k0.Function0.b(function0C3, x2.a(androidx.compose.foundation.lazy.layout.l.c(eVar.then(lazyListState.getRemeasurementModifier()).then(lazyListState.getAwaitLayoutModifier()), function0C3, lazyLayoutSemanticStateA3, j1Var2, z7, z5, mVarA, ((i30 >> 6) & 57344) | ((i30 << 6) & 458752)).then(eVarB).then(lazyListState.getItemAnimator$foundation_release().getModifier()), lazyListState, j1Var2, z7, z5, w0Var, lazyListState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyListState.getPrefetchState(), g0VarF3, mVarA, 0, 0);
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    i26 = i29;
                    bVar2 = bVar7;
                    cVar2 = cVar7;
                    eVar3 = eVar7;
                    mVar3 = mVar8;
                } else {
                    mVarA.n();
                    bVar2 = bVar;
                    mVar3 = mVar;
                    cVar2 = cVar;
                    eVar3 = eVar2;
                    i26 = iA;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i0.z
                        public final Object invoke(Object obj, Object obj2) {
                            return b0.c(eVar, lazyListState, s2Var, z5, z6, w0Var, z7, overscrollEffect, i26, bVar2, mVar3, cVar2, eVar3, function1, i7, i8, i9, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i10 |= 196608;
            if ((i9 & 64) != 0) {
                i10 |= 1572864;
            } else if ((i7 & 1572864) == 0) {
                if (mVarA.t(z7)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i10 |= i14;
            }
            if ((i9 & 128) != 0) {
                if ((i7 & 12582912) == 0) {
                    if (mVarA.changed(overscrollEffect)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i10 |= i15;
                }
                if ((i7 & 100663296) == 0) {
                    if ((i9 & 256) == 0) {
                        iA = i6;
                        if (mVarA.w(iA)) {
                        }
                        i10 |= i31;
                    } else {
                        iA = i6;
                    }
                    i10 |= i31;
                } else {
                    iA = i6;
                }
                i16 = i9 & 512;
                if (i16 != 0) {
                    i10 |= 805306368;
                } else if ((i7 & 805306368) == 0) {
                    if (mVarA.changed(bVar)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i10 |= i17;
                }
                i18 = i9 & 1024;
                if (i18 != 0) {
                    i19 = i8 | 6;
                } else if ((i8 & 6) == 0) {
                    if (mVarA.changed(mVar)) {
                        i20 = 4;
                    } else {
                        i20 = 2;
                    }
                    i19 = i8 | i20;
                } else {
                    i19 = i8;
                }
                i21 = i9 & 2048;
                if (i21 != 0) {
                    i19 |= 48;
                } else if ((i8 & 48) != 0) {
                    i19 |= mVarA.changed(cVar) ? 32 : 16;
                }
                i22 = i19;
                i23 = i9 & NotificationCompat.FLAG_BUBBLE;
                if (i23 != 0) {
                    i25 = i22 | 384;
                } else {
                    i24 = i22;
                    if ((i8 & 384) != 0) {
                        i24 |= mVarA.changed(eVar2) ? 256 : 128;
                    }
                    i25 = i24;
                }
                if ((i9 & 8192) != 0) {
                    i25 |= 3072;
                } else if ((i8 & 3072) == 0) {
                    i25 |= mVarA.P(function1) ? 2048 : 1024;
                }
                if ((306783379 & i10) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (mVarA.e(z8, i10 & 1)) {
                    mVarA.Q();
                    if ((i7 & 1) != 0) {
                        if ((i9 & 256) != 0) {
                            i10 &= -234881025;
                            iA = b1.a(mVarA, 0);
                        }
                        if (i16 != 0) {
                            bVar3 = null;
                        } else {
                            bVar3 = bVar;
                        }
                        if (i18 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        if (i21 != 0) {
                            cVar3 = null;
                        } else {
                            cVar3 = cVar;
                        }
                        bVar4 = bVar3;
                        mVar5 = mVar4;
                        i27 = i10;
                        cVar4 = cVar3;
                        if (i23 != 0) {
                            eVar4 = null;
                        } else {
                            eVar4 = eVar2;
                        }
                    } else {
                        if ((i9 & 256) != 0) {
                            i10 &= -234881025;
                            iA = b1.a(mVarA, 0);
                        }
                        if (i16 != 0) {
                            bVar3 = null;
                        } else {
                            bVar3 = bVar;
                        }
                        if (i18 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        if (i21 != 0) {
                            cVar3 = null;
                        } else {
                            cVar3 = cVar;
                        }
                        bVar4 = bVar3;
                        mVar5 = mVar4;
                        i27 = i10;
                        cVar4 = cVar3;
                        if (i23 != 0) {
                            eVar4 = null;
                        } else {
                            eVar4 = eVar2;
                        }
                    }
                    mVarA.H();
                    if (p008n1.w.P()) {
                        p008n1.w.Y(924924659, i27, i25, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:85)");
                    }
                    i28 = (i27 >> 3) & 14;
                    Function0<t> function0C4 = y.c(lazyListState, function1, mVarA, i28 | ((i25 >> 6) & 112));
                    int i314 = i27 >> 9;
                    int i315 = i25;
                    LazyLayoutSemanticState lazyLayoutSemanticStateA4 = u0.a(lazyListState, z6, mVarA, i28 | (i314 & 112));
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                        mVarA.G(objN);
                    }
                    kotlinx.coroutines.p0 p0Var4 = (kotlinx.coroutines.p0) objN;
                    androidx.compose.ui.graphics.v0 v0Var4 = (androidx.compose.ui.graphics.v0) mVarA.l(g1.i());
                    if (((Boolean) mVarA.l(g1.o())).booleanValue()) {
                        w1VarA = w1.INSTANCE.a();
                    } else {
                        w1VarA = null;
                    }
                    int i316 = i315 << 18;
                    int i317 = (i27 & 65520) | (i314 & 458752) | (i314 & 3670016) | (i316 & 29360128) | (i316 & 234881024) | ((i315 << 27) & 1879048192);
                    i29 = iA;
                    w1 w1Var4 = w1VarA;
                    i30 = i27;
                    p005k0.g0 g0VarF4 = f(function0C4, lazyListState, s2Var2, z5, z6, i29, bVar4, cVar4, eVar4, mVar5, p0Var4, v0Var4, w1Var4, mVarA, i317, 0);
                    b2.e.b bVar8 = bVar4;
                    b2.e.c cVar8 = cVar4;
                    androidx.compose.foundation.layout.j.e eVar8 = eVar4;
                    androidx.compose.foundation.layout.j.m mVar9 = mVar5;
                    if (z6) {
                        j1Var = j1.Vertical;
                    } else {
                        j1Var = j1.Horizontal;
                    }
                    j1Var2 = j1Var;
                    if (z7) {
                        mVarA.s(-2077085864);
                        eVarB = androidx.compose.foundation.lazy.layout.d.b(androidx.compose.ui.e.INSTANCE, j.a(lazyListState, i29, mVarA, i28 | ((i30 >> 21) & 112)), lazyListState.getBeyondBoundsInfo(), z5, j1Var2);
                        mVarA.q();
                    } else {
                        mVarA.s(-2076657041);
                        mVarA.q();
                        eVarB = androidx.compose.ui.e.INSTANCE;
                    }
                    p005k0.Function0.b(function0C4, x2.a(androidx.compose.foundation.lazy.layout.l.c(eVar.then(lazyListState.getRemeasurementModifier()).then(lazyListState.getAwaitLayoutModifier()), function0C4, lazyLayoutSemanticStateA4, j1Var2, z7, z5, mVarA, ((i30 >> 6) & 57344) | ((i30 << 6) & 458752)).then(eVarB).then(lazyListState.getItemAnimator$foundation_release().getModifier()), lazyListState, j1Var2, z7, z5, w0Var, lazyListState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyListState.getPrefetchState(), g0VarF4, mVarA, 0, 0);
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    i26 = i29;
                    bVar2 = bVar8;
                    cVar2 = cVar8;
                    eVar3 = eVar8;
                    mVar3 = mVar9;
                } else {
                    mVarA.n();
                    bVar2 = bVar;
                    mVar3 = mVar;
                    cVar2 = cVar;
                    eVar3 = eVar2;
                    i26 = iA;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i0.z
                        public final Object invoke(Object obj, Object obj2) {
                            return b0.c(eVar, lazyListState, s2Var, z5, z6, w0Var, z7, overscrollEffect, i26, bVar2, mVar3, cVar2, eVar3, function1, i7, i8, i9, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i10 |= 12582912;
            if ((i7 & 100663296) == 0) {
                if ((i9 & 256) == 0) {
                    iA = i6;
                    if (mVarA.w(iA)) {
                    }
                    i10 |= i31;
                } else {
                    iA = i6;
                }
                i10 |= i31;
            } else {
                iA = i6;
            }
            i16 = i9 & 512;
            if (i16 != 0) {
                i10 |= 805306368;
            } else if ((i7 & 805306368) == 0) {
                if (mVarA.changed(bVar)) {
                    i17 = 536870912;
                } else {
                    i17 = 268435456;
                }
                i10 |= i17;
            }
            i18 = i9 & 1024;
            if (i18 != 0) {
                i19 = i8 | 6;
            } else if ((i8 & 6) == 0) {
                if (mVarA.changed(mVar)) {
                    i20 = 4;
                } else {
                    i20 = 2;
                }
                i19 = i8 | i20;
            } else {
                i19 = i8;
            }
            i21 = i9 & 2048;
            if (i21 != 0) {
                i19 |= 48;
            } else if ((i8 & 48) != 0) {
                i19 |= mVarA.changed(cVar) ? 32 : 16;
            }
            i22 = i19;
            i23 = i9 & NotificationCompat.FLAG_BUBBLE;
            if (i23 != 0) {
                i25 = i22 | 384;
            } else {
                i24 = i22;
                if ((i8 & 384) != 0) {
                    i24 |= mVarA.changed(eVar2) ? 256 : 128;
                }
                i25 = i24;
            }
            if ((i9 & 8192) != 0) {
                i25 |= 3072;
            } else if ((i8 & 3072) == 0) {
                i25 |= mVarA.P(function1) ? 2048 : 1024;
            }
            if ((306783379 & i10) == 306783378) {
                z8 = true;
            } else {
                z8 = true;
            }
            if (mVarA.e(z8, i10 & 1)) {
                mVarA.Q();
                if ((i7 & 1) != 0) {
                    if ((i9 & 256) != 0) {
                        i10 &= -234881025;
                        iA = b1.a(mVarA, 0);
                    }
                    if (i16 != 0) {
                        bVar3 = null;
                    } else {
                        bVar3 = bVar;
                    }
                    if (i18 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar;
                    }
                    if (i21 != 0) {
                        cVar3 = null;
                    } else {
                        cVar3 = cVar;
                    }
                    bVar4 = bVar3;
                    mVar5 = mVar4;
                    i27 = i10;
                    cVar4 = cVar3;
                    if (i23 != 0) {
                        eVar4 = null;
                    } else {
                        eVar4 = eVar2;
                    }
                } else {
                    if ((i9 & 256) != 0) {
                        i10 &= -234881025;
                        iA = b1.a(mVarA, 0);
                    }
                    if (i16 != 0) {
                        bVar3 = null;
                    } else {
                        bVar3 = bVar;
                    }
                    if (i18 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar;
                    }
                    if (i21 != 0) {
                        cVar3 = null;
                    } else {
                        cVar3 = cVar;
                    }
                    bVar4 = bVar3;
                    mVar5 = mVar4;
                    i27 = i10;
                    cVar4 = cVar3;
                    if (i23 != 0) {
                        eVar4 = null;
                    } else {
                        eVar4 = eVar2;
                    }
                }
                mVarA.H();
                if (p008n1.w.P()) {
                    p008n1.w.Y(924924659, i27, i25, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:85)");
                }
                i28 = (i27 >> 3) & 14;
                Function0<t> function0C5 = y.c(lazyListState, function1, mVarA, i28 | ((i25 >> 6) & 112));
                int i318 = i27 >> 9;
                int i319 = i25;
                LazyLayoutSemanticState lazyLayoutSemanticStateA5 = u0.a(lazyListState, z6, mVarA, i28 | (i318 & 112));
                objN = mVarA.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                    mVarA.G(objN);
                }
                kotlinx.coroutines.p0 p0Var5 = (kotlinx.coroutines.p0) objN;
                androidx.compose.ui.graphics.v0 v0Var5 = (androidx.compose.ui.graphics.v0) mVarA.l(g1.i());
                if (((Boolean) mVarA.l(g1.o())).booleanValue()) {
                    w1VarA = w1.INSTANCE.a();
                } else {
                    w1VarA = null;
                }
                int i3110 = i319 << 18;
                int i3111 = (i27 & 65520) | (i318 & 458752) | (i318 & 3670016) | (i3110 & 29360128) | (i3110 & 234881024) | ((i319 << 27) & 1879048192);
                i29 = iA;
                w1 w1Var5 = w1VarA;
                i30 = i27;
                p005k0.g0 g0VarF5 = f(function0C5, lazyListState, s2Var2, z5, z6, i29, bVar4, cVar4, eVar4, mVar5, p0Var5, v0Var5, w1Var5, mVarA, i3111, 0);
                b2.e.b bVar9 = bVar4;
                b2.e.c cVar9 = cVar4;
                androidx.compose.foundation.layout.j.e eVar9 = eVar4;
                androidx.compose.foundation.layout.j.m mVar10 = mVar5;
                if (z6) {
                    j1Var = j1.Vertical;
                } else {
                    j1Var = j1.Horizontal;
                }
                j1Var2 = j1Var;
                if (z7) {
                    mVarA.s(-2077085864);
                    eVarB = androidx.compose.foundation.lazy.layout.d.b(androidx.compose.ui.e.INSTANCE, j.a(lazyListState, i29, mVarA, i28 | ((i30 >> 21) & 112)), lazyListState.getBeyondBoundsInfo(), z5, j1Var2);
                    mVarA.q();
                } else {
                    mVarA.s(-2076657041);
                    mVarA.q();
                    eVarB = androidx.compose.ui.e.INSTANCE;
                }
                p005k0.Function0.b(function0C5, x2.a(androidx.compose.foundation.lazy.layout.l.c(eVar.then(lazyListState.getRemeasurementModifier()).then(lazyListState.getAwaitLayoutModifier()), function0C5, lazyLayoutSemanticStateA5, j1Var2, z7, z5, mVarA, ((i30 >> 6) & 57344) | ((i30 << 6) & 458752)).then(eVarB).then(lazyListState.getItemAnimator$foundation_release().getModifier()), lazyListState, j1Var2, z7, z5, w0Var, lazyListState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyListState.getPrefetchState(), g0VarF5, mVarA, 0, 0);
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                i26 = i29;
                bVar2 = bVar9;
                cVar2 = cVar9;
                eVar3 = eVar9;
                mVar3 = mVar10;
            } else {
                mVarA.n();
                bVar2 = bVar;
                mVar3 = mVar;
                cVar2 = cVar;
                eVar3 = eVar2;
                i26 = iA;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i0.z
                    public final Object invoke(Object obj, Object obj2) {
                        return b0.c(eVar, lazyListState, s2Var, z5, z6, w0Var, z7, overscrollEffect, i26, bVar2, mVar3, cVar2, eVar3, function1, i7, i8, i9, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i10 |= 384;
        s2Var2 = s2Var;
        if ((i9 & 8) != 0) {
            i10 |= 3072;
        } else if ((i7 & 3072) == 0) {
            if (mVarA.t(z5)) {
                i11 = 2048;
            } else {
                i11 = 1024;
            }
            i10 |= i11;
        }
        if ((i9 & 16) != 0) {
            i10 |= 24576;
        } else if ((i7 & 24576) == 0) {
            if (mVarA.t(z6)) {
                i12 = 16384;
            } else {
                i12 = 8192;
            }
            i10 |= i12;
        }
        if ((i9 & 32) != 0) {
            if ((i7 & 196608) == 0) {
                if (mVarA.changed(w0Var)) {
                    i13 = 131072;
                } else {
                    i13 = 65536;
                }
                i10 |= i13;
            }
            if ((i9 & 64) != 0) {
                i10 |= 1572864;
            } else if ((i7 & 1572864) == 0) {
                if (mVarA.t(z7)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i10 |= i14;
            }
            if ((i9 & 128) != 0) {
                if ((i7 & 12582912) == 0) {
                    if (mVarA.changed(overscrollEffect)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i10 |= i15;
                }
                if ((i7 & 100663296) == 0) {
                    if ((i9 & 256) == 0) {
                        iA = i6;
                        if (mVarA.w(iA)) {
                        }
                        i10 |= i31;
                    } else {
                        iA = i6;
                    }
                    i10 |= i31;
                } else {
                    iA = i6;
                }
                i16 = i9 & 512;
                if (i16 != 0) {
                    i10 |= 805306368;
                } else if ((i7 & 805306368) == 0) {
                    if (mVarA.changed(bVar)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i10 |= i17;
                }
                i18 = i9 & 1024;
                if (i18 != 0) {
                    i19 = i8 | 6;
                } else if ((i8 & 6) == 0) {
                    if (mVarA.changed(mVar)) {
                        i20 = 4;
                    } else {
                        i20 = 2;
                    }
                    i19 = i8 | i20;
                } else {
                    i19 = i8;
                }
                i21 = i9 & 2048;
                if (i21 != 0) {
                    i19 |= 48;
                } else if ((i8 & 48) != 0) {
                    i19 |= mVarA.changed(cVar) ? 32 : 16;
                }
                i22 = i19;
                i23 = i9 & NotificationCompat.FLAG_BUBBLE;
                if (i23 != 0) {
                    i25 = i22 | 384;
                } else {
                    i24 = i22;
                    if ((i8 & 384) != 0) {
                        i24 |= mVarA.changed(eVar2) ? 256 : 128;
                    }
                    i25 = i24;
                }
                if ((i9 & 8192) != 0) {
                    i25 |= 3072;
                } else if ((i8 & 3072) == 0) {
                    i25 |= mVarA.P(function1) ? 2048 : 1024;
                }
                if ((306783379 & i10) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (mVarA.e(z8, i10 & 1)) {
                    mVarA.Q();
                    if ((i7 & 1) != 0) {
                        if ((i9 & 256) != 0) {
                            i10 &= -234881025;
                            iA = b1.a(mVarA, 0);
                        }
                        if (i16 != 0) {
                            bVar3 = null;
                        } else {
                            bVar3 = bVar;
                        }
                        if (i18 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        if (i21 != 0) {
                            cVar3 = null;
                        } else {
                            cVar3 = cVar;
                        }
                        bVar4 = bVar3;
                        mVar5 = mVar4;
                        i27 = i10;
                        cVar4 = cVar3;
                        if (i23 != 0) {
                            eVar4 = null;
                        } else {
                            eVar4 = eVar2;
                        }
                    } else {
                        if ((i9 & 256) != 0) {
                            i10 &= -234881025;
                            iA = b1.a(mVarA, 0);
                        }
                        if (i16 != 0) {
                            bVar3 = null;
                        } else {
                            bVar3 = bVar;
                        }
                        if (i18 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        if (i21 != 0) {
                            cVar3 = null;
                        } else {
                            cVar3 = cVar;
                        }
                        bVar4 = bVar3;
                        mVar5 = mVar4;
                        i27 = i10;
                        cVar4 = cVar3;
                        if (i23 != 0) {
                            eVar4 = null;
                        } else {
                            eVar4 = eVar2;
                        }
                    }
                    mVarA.H();
                    if (p008n1.w.P()) {
                        p008n1.w.Y(924924659, i27, i25, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:85)");
                    }
                    i28 = (i27 >> 3) & 14;
                    Function0<t> function0C6 = y.c(lazyListState, function1, mVarA, i28 | ((i25 >> 6) & 112));
                    int i3112 = i27 >> 9;
                    int i3113 = i25;
                    LazyLayoutSemanticState lazyLayoutSemanticStateA6 = u0.a(lazyListState, z6, mVarA, i28 | (i3112 & 112));
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                        mVarA.G(objN);
                    }
                    kotlinx.coroutines.p0 p0Var6 = (kotlinx.coroutines.p0) objN;
                    androidx.compose.ui.graphics.v0 v0Var6 = (androidx.compose.ui.graphics.v0) mVarA.l(g1.i());
                    if (((Boolean) mVarA.l(g1.o())).booleanValue()) {
                        w1VarA = w1.INSTANCE.a();
                    } else {
                        w1VarA = null;
                    }
                    int i3114 = i3113 << 18;
                    int i3115 = (i27 & 65520) | (i3112 & 458752) | (i3112 & 3670016) | (i3114 & 29360128) | (i3114 & 234881024) | ((i3113 << 27) & 1879048192);
                    i29 = iA;
                    w1 w1Var6 = w1VarA;
                    i30 = i27;
                    p005k0.g0 g0VarF6 = f(function0C6, lazyListState, s2Var2, z5, z6, i29, bVar4, cVar4, eVar4, mVar5, p0Var6, v0Var6, w1Var6, mVarA, i3115, 0);
                    b2.e.b bVar10 = bVar4;
                    b2.e.c cVar10 = cVar4;
                    androidx.compose.foundation.layout.j.e eVar10 = eVar4;
                    androidx.compose.foundation.layout.j.m mVar11 = mVar5;
                    if (z6) {
                        j1Var = j1.Vertical;
                    } else {
                        j1Var = j1.Horizontal;
                    }
                    j1Var2 = j1Var;
                    if (z7) {
                        mVarA.s(-2077085864);
                        eVarB = androidx.compose.foundation.lazy.layout.d.b(androidx.compose.ui.e.INSTANCE, j.a(lazyListState, i29, mVarA, i28 | ((i30 >> 21) & 112)), lazyListState.getBeyondBoundsInfo(), z5, j1Var2);
                        mVarA.q();
                    } else {
                        mVarA.s(-2076657041);
                        mVarA.q();
                        eVarB = androidx.compose.ui.e.INSTANCE;
                    }
                    p005k0.Function0.b(function0C6, x2.a(androidx.compose.foundation.lazy.layout.l.c(eVar.then(lazyListState.getRemeasurementModifier()).then(lazyListState.getAwaitLayoutModifier()), function0C6, lazyLayoutSemanticStateA6, j1Var2, z7, z5, mVarA, ((i30 >> 6) & 57344) | ((i30 << 6) & 458752)).then(eVarB).then(lazyListState.getItemAnimator$foundation_release().getModifier()), lazyListState, j1Var2, z7, z5, w0Var, lazyListState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyListState.getPrefetchState(), g0VarF6, mVarA, 0, 0);
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    i26 = i29;
                    bVar2 = bVar10;
                    cVar2 = cVar10;
                    eVar3 = eVar10;
                    mVar3 = mVar11;
                } else {
                    mVarA.n();
                    bVar2 = bVar;
                    mVar3 = mVar;
                    cVar2 = cVar;
                    eVar3 = eVar2;
                    i26 = iA;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i0.z
                        public final Object invoke(Object obj, Object obj2) {
                            return b0.c(eVar, lazyListState, s2Var, z5, z6, w0Var, z7, overscrollEffect, i26, bVar2, mVar3, cVar2, eVar3, function1, i7, i8, i9, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i10 |= 12582912;
            if ((i7 & 100663296) == 0) {
                if ((i9 & 256) == 0) {
                    iA = i6;
                    if (mVarA.w(iA)) {
                    }
                    i10 |= i31;
                } else {
                    iA = i6;
                }
                i10 |= i31;
            } else {
                iA = i6;
            }
            i16 = i9 & 512;
            if (i16 != 0) {
                i10 |= 805306368;
            } else if ((i7 & 805306368) == 0) {
                if (mVarA.changed(bVar)) {
                    i17 = 536870912;
                } else {
                    i17 = 268435456;
                }
                i10 |= i17;
            }
            i18 = i9 & 1024;
            if (i18 != 0) {
                i19 = i8 | 6;
            } else if ((i8 & 6) == 0) {
                if (mVarA.changed(mVar)) {
                    i20 = 4;
                } else {
                    i20 = 2;
                }
                i19 = i8 | i20;
            } else {
                i19 = i8;
            }
            i21 = i9 & 2048;
            if (i21 != 0) {
                i19 |= 48;
            } else if ((i8 & 48) != 0) {
                i19 |= mVarA.changed(cVar) ? 32 : 16;
            }
            i22 = i19;
            i23 = i9 & NotificationCompat.FLAG_BUBBLE;
            if (i23 != 0) {
                i25 = i22 | 384;
            } else {
                i24 = i22;
                if ((i8 & 384) != 0) {
                    i24 |= mVarA.changed(eVar2) ? 256 : 128;
                }
                i25 = i24;
            }
            if ((i9 & 8192) != 0) {
                i25 |= 3072;
            } else if ((i8 & 3072) == 0) {
                i25 |= mVarA.P(function1) ? 2048 : 1024;
            }
            if ((306783379 & i10) == 306783378) {
                z8 = true;
            } else {
                z8 = true;
            }
            if (mVarA.e(z8, i10 & 1)) {
                mVarA.Q();
                if ((i7 & 1) != 0) {
                    if ((i9 & 256) != 0) {
                        i10 &= -234881025;
                        iA = b1.a(mVarA, 0);
                    }
                    if (i16 != 0) {
                        bVar3 = null;
                    } else {
                        bVar3 = bVar;
                    }
                    if (i18 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar;
                    }
                    if (i21 != 0) {
                        cVar3 = null;
                    } else {
                        cVar3 = cVar;
                    }
                    bVar4 = bVar3;
                    mVar5 = mVar4;
                    i27 = i10;
                    cVar4 = cVar3;
                    if (i23 != 0) {
                        eVar4 = null;
                    } else {
                        eVar4 = eVar2;
                    }
                } else {
                    if ((i9 & 256) != 0) {
                        i10 &= -234881025;
                        iA = b1.a(mVarA, 0);
                    }
                    if (i16 != 0) {
                        bVar3 = null;
                    } else {
                        bVar3 = bVar;
                    }
                    if (i18 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar;
                    }
                    if (i21 != 0) {
                        cVar3 = null;
                    } else {
                        cVar3 = cVar;
                    }
                    bVar4 = bVar3;
                    mVar5 = mVar4;
                    i27 = i10;
                    cVar4 = cVar3;
                    if (i23 != 0) {
                        eVar4 = null;
                    } else {
                        eVar4 = eVar2;
                    }
                }
                mVarA.H();
                if (p008n1.w.P()) {
                    p008n1.w.Y(924924659, i27, i25, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:85)");
                }
                i28 = (i27 >> 3) & 14;
                Function0<t> function0C7 = y.c(lazyListState, function1, mVarA, i28 | ((i25 >> 6) & 112));
                int i3116 = i27 >> 9;
                int i3117 = i25;
                LazyLayoutSemanticState lazyLayoutSemanticStateA7 = u0.a(lazyListState, z6, mVarA, i28 | (i3116 & 112));
                objN = mVarA.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                    mVarA.G(objN);
                }
                kotlinx.coroutines.p0 p0Var7 = (kotlinx.coroutines.p0) objN;
                androidx.compose.ui.graphics.v0 v0Var7 = (androidx.compose.ui.graphics.v0) mVarA.l(g1.i());
                if (((Boolean) mVarA.l(g1.o())).booleanValue()) {
                    w1VarA = w1.INSTANCE.a();
                } else {
                    w1VarA = null;
                }
                int i3118 = i3117 << 18;
                int i3119 = (i27 & 65520) | (i3116 & 458752) | (i3116 & 3670016) | (i3118 & 29360128) | (i3118 & 234881024) | ((i3117 << 27) & 1879048192);
                i29 = iA;
                w1 w1Var7 = w1VarA;
                i30 = i27;
                p005k0.g0 g0VarF7 = f(function0C7, lazyListState, s2Var2, z5, z6, i29, bVar4, cVar4, eVar4, mVar5, p0Var7, v0Var7, w1Var7, mVarA, i3119, 0);
                b2.e.b bVar11 = bVar4;
                b2.e.c cVar11 = cVar4;
                androidx.compose.foundation.layout.j.e eVar11 = eVar4;
                androidx.compose.foundation.layout.j.m mVar12 = mVar5;
                if (z6) {
                    j1Var = j1.Vertical;
                } else {
                    j1Var = j1.Horizontal;
                }
                j1Var2 = j1Var;
                if (z7) {
                    mVarA.s(-2077085864);
                    eVarB = androidx.compose.foundation.lazy.layout.d.b(androidx.compose.ui.e.INSTANCE, j.a(lazyListState, i29, mVarA, i28 | ((i30 >> 21) & 112)), lazyListState.getBeyondBoundsInfo(), z5, j1Var2);
                    mVarA.q();
                } else {
                    mVarA.s(-2076657041);
                    mVarA.q();
                    eVarB = androidx.compose.ui.e.INSTANCE;
                }
                p005k0.Function0.b(function0C7, x2.a(androidx.compose.foundation.lazy.layout.l.c(eVar.then(lazyListState.getRemeasurementModifier()).then(lazyListState.getAwaitLayoutModifier()), function0C7, lazyLayoutSemanticStateA7, j1Var2, z7, z5, mVarA, ((i30 >> 6) & 57344) | ((i30 << 6) & 458752)).then(eVarB).then(lazyListState.getItemAnimator$foundation_release().getModifier()), lazyListState, j1Var2, z7, z5, w0Var, lazyListState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyListState.getPrefetchState(), g0VarF7, mVarA, 0, 0);
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                i26 = i29;
                bVar2 = bVar11;
                cVar2 = cVar11;
                eVar3 = eVar11;
                mVar3 = mVar12;
            } else {
                mVarA.n();
                bVar2 = bVar;
                mVar3 = mVar;
                cVar2 = cVar;
                eVar3 = eVar2;
                i26 = iA;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i0.z
                    public final Object invoke(Object obj, Object obj2) {
                        return b0.c(eVar, lazyListState, s2Var, z5, z6, w0Var, z7, overscrollEffect, i26, bVar2, mVar3, cVar2, eVar3, function1, i7, i8, i9, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i10 |= 196608;
        if ((i9 & 64) != 0) {
            i10 |= 1572864;
        } else if ((i7 & 1572864) == 0) {
            if (mVarA.t(z7)) {
                i14 = 1048576;
            } else {
                i14 = 524288;
            }
            i10 |= i14;
        }
        if ((i9 & 128) != 0) {
            if ((i7 & 12582912) == 0) {
                if (mVarA.changed(overscrollEffect)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i10 |= i15;
            }
            if ((i7 & 100663296) == 0) {
                if ((i9 & 256) == 0) {
                    iA = i6;
                    if (mVarA.w(iA)) {
                    }
                    i10 |= i31;
                } else {
                    iA = i6;
                }
                i10 |= i31;
            } else {
                iA = i6;
            }
            i16 = i9 & 512;
            if (i16 != 0) {
                i10 |= 805306368;
            } else if ((i7 & 805306368) == 0) {
                if (mVarA.changed(bVar)) {
                    i17 = 536870912;
                } else {
                    i17 = 268435456;
                }
                i10 |= i17;
            }
            i18 = i9 & 1024;
            if (i18 != 0) {
                i19 = i8 | 6;
            } else if ((i8 & 6) == 0) {
                if (mVarA.changed(mVar)) {
                    i20 = 4;
                } else {
                    i20 = 2;
                }
                i19 = i8 | i20;
            } else {
                i19 = i8;
            }
            i21 = i9 & 2048;
            if (i21 != 0) {
                i19 |= 48;
            } else if ((i8 & 48) != 0) {
                i19 |= mVarA.changed(cVar) ? 32 : 16;
            }
            i22 = i19;
            i23 = i9 & NotificationCompat.FLAG_BUBBLE;
            if (i23 != 0) {
                i25 = i22 | 384;
            } else {
                i24 = i22;
                if ((i8 & 384) != 0) {
                    i24 |= mVarA.changed(eVar2) ? 256 : 128;
                }
                i25 = i24;
            }
            if ((i9 & 8192) != 0) {
                i25 |= 3072;
            } else if ((i8 & 3072) == 0) {
                i25 |= mVarA.P(function1) ? 2048 : 1024;
            }
            if ((306783379 & i10) == 306783378) {
                z8 = true;
            } else {
                z8 = true;
            }
            if (mVarA.e(z8, i10 & 1)) {
                mVarA.Q();
                if ((i7 & 1) != 0) {
                    if ((i9 & 256) != 0) {
                        i10 &= -234881025;
                        iA = b1.a(mVarA, 0);
                    }
                    if (i16 != 0) {
                        bVar3 = null;
                    } else {
                        bVar3 = bVar;
                    }
                    if (i18 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar;
                    }
                    if (i21 != 0) {
                        cVar3 = null;
                    } else {
                        cVar3 = cVar;
                    }
                    bVar4 = bVar3;
                    mVar5 = mVar4;
                    i27 = i10;
                    cVar4 = cVar3;
                    if (i23 != 0) {
                        eVar4 = null;
                    } else {
                        eVar4 = eVar2;
                    }
                } else {
                    if ((i9 & 256) != 0) {
                        i10 &= -234881025;
                        iA = b1.a(mVarA, 0);
                    }
                    if (i16 != 0) {
                        bVar3 = null;
                    } else {
                        bVar3 = bVar;
                    }
                    if (i18 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar;
                    }
                    if (i21 != 0) {
                        cVar3 = null;
                    } else {
                        cVar3 = cVar;
                    }
                    bVar4 = bVar3;
                    mVar5 = mVar4;
                    i27 = i10;
                    cVar4 = cVar3;
                    if (i23 != 0) {
                        eVar4 = null;
                    } else {
                        eVar4 = eVar2;
                    }
                }
                mVarA.H();
                if (p008n1.w.P()) {
                    p008n1.w.Y(924924659, i27, i25, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:85)");
                }
                i28 = (i27 >> 3) & 14;
                Function0<t> function0C8 = y.c(lazyListState, function1, mVarA, i28 | ((i25 >> 6) & 112));
                int i31110 = i27 >> 9;
                int i31111 = i25;
                LazyLayoutSemanticState lazyLayoutSemanticStateA8 = u0.a(lazyListState, z6, mVarA, i28 | (i31110 & 112));
                objN = mVarA.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                    mVarA.G(objN);
                }
                kotlinx.coroutines.p0 p0Var8 = (kotlinx.coroutines.p0) objN;
                androidx.compose.ui.graphics.v0 v0Var8 = (androidx.compose.ui.graphics.v0) mVarA.l(g1.i());
                if (((Boolean) mVarA.l(g1.o())).booleanValue()) {
                    w1VarA = w1.INSTANCE.a();
                } else {
                    w1VarA = null;
                }
                int i31112 = i31111 << 18;
                int i31113 = (i27 & 65520) | (i31110 & 458752) | (i31110 & 3670016) | (i31112 & 29360128) | (i31112 & 234881024) | ((i31111 << 27) & 1879048192);
                i29 = iA;
                w1 w1Var8 = w1VarA;
                i30 = i27;
                p005k0.g0 g0VarF8 = f(function0C8, lazyListState, s2Var2, z5, z6, i29, bVar4, cVar4, eVar4, mVar5, p0Var8, v0Var8, w1Var8, mVarA, i31113, 0);
                b2.e.b bVar12 = bVar4;
                b2.e.c cVar12 = cVar4;
                androidx.compose.foundation.layout.j.e eVar12 = eVar4;
                androidx.compose.foundation.layout.j.m mVar13 = mVar5;
                if (z6) {
                    j1Var = j1.Vertical;
                } else {
                    j1Var = j1.Horizontal;
                }
                j1Var2 = j1Var;
                if (z7) {
                    mVarA.s(-2077085864);
                    eVarB = androidx.compose.foundation.lazy.layout.d.b(androidx.compose.ui.e.INSTANCE, j.a(lazyListState, i29, mVarA, i28 | ((i30 >> 21) & 112)), lazyListState.getBeyondBoundsInfo(), z5, j1Var2);
                    mVarA.q();
                } else {
                    mVarA.s(-2076657041);
                    mVarA.q();
                    eVarB = androidx.compose.ui.e.INSTANCE;
                }
                p005k0.Function0.b(function0C8, x2.a(androidx.compose.foundation.lazy.layout.l.c(eVar.then(lazyListState.getRemeasurementModifier()).then(lazyListState.getAwaitLayoutModifier()), function0C8, lazyLayoutSemanticStateA8, j1Var2, z7, z5, mVarA, ((i30 >> 6) & 57344) | ((i30 << 6) & 458752)).then(eVarB).then(lazyListState.getItemAnimator$foundation_release().getModifier()), lazyListState, j1Var2, z7, z5, w0Var, lazyListState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyListState.getPrefetchState(), g0VarF8, mVarA, 0, 0);
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                i26 = i29;
                bVar2 = bVar12;
                cVar2 = cVar12;
                eVar3 = eVar12;
                mVar3 = mVar13;
            } else {
                mVarA.n();
                bVar2 = bVar;
                mVar3 = mVar;
                cVar2 = cVar;
                eVar3 = eVar2;
                i26 = iA;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i0.z
                    public final Object invoke(Object obj, Object obj2) {
                        return b0.c(eVar, lazyListState, s2Var, z5, z6, w0Var, z7, overscrollEffect, i26, bVar2, mVar3, cVar2, eVar3, function1, i7, i8, i9, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i10 |= 12582912;
        if ((i7 & 100663296) == 0) {
            if ((i9 & 256) == 0) {
                iA = i6;
                if (mVarA.w(iA)) {
                }
                i10 |= i31;
            } else {
                iA = i6;
            }
            i10 |= i31;
        } else {
            iA = i6;
        }
        i16 = i9 & 512;
        if (i16 != 0) {
            i10 |= 805306368;
        } else if ((i7 & 805306368) == 0) {
            if (mVarA.changed(bVar)) {
                i17 = 536870912;
            } else {
                i17 = 268435456;
            }
            i10 |= i17;
        }
        i18 = i9 & 1024;
        if (i18 != 0) {
            i19 = i8 | 6;
        } else if ((i8 & 6) == 0) {
            if (mVarA.changed(mVar)) {
                i20 = 4;
            } else {
                i20 = 2;
            }
            i19 = i8 | i20;
        } else {
            i19 = i8;
        }
        i21 = i9 & 2048;
        if (i21 != 0) {
            i19 |= 48;
        } else if ((i8 & 48) != 0) {
            i19 |= mVarA.changed(cVar) ? 32 : 16;
        }
        i22 = i19;
        i23 = i9 & NotificationCompat.FLAG_BUBBLE;
        if (i23 != 0) {
            i25 = i22 | 384;
        } else {
            i24 = i22;
            if ((i8 & 384) != 0) {
                i24 |= mVarA.changed(eVar2) ? 256 : 128;
            }
            i25 = i24;
        }
        if ((i9 & 8192) != 0) {
            i25 |= 3072;
        } else if ((i8 & 3072) == 0) {
            i25 |= mVarA.P(function1) ? 2048 : 1024;
        }
        if ((306783379 & i10) == 306783378) {
            z8 = true;
        } else {
            z8 = true;
        }
        if (mVarA.e(z8, i10 & 1)) {
            mVarA.Q();
            if ((i7 & 1) != 0) {
                if ((i9 & 256) != 0) {
                    i10 &= -234881025;
                    iA = b1.a(mVarA, 0);
                }
                if (i16 != 0) {
                    bVar3 = null;
                } else {
                    bVar3 = bVar;
                }
                if (i18 != 0) {
                    mVar4 = null;
                } else {
                    mVar4 = mVar;
                }
                if (i21 != 0) {
                    cVar3 = null;
                } else {
                    cVar3 = cVar;
                }
                bVar4 = bVar3;
                mVar5 = mVar4;
                i27 = i10;
                cVar4 = cVar3;
                if (i23 != 0) {
                    eVar4 = null;
                } else {
                    eVar4 = eVar2;
                }
            } else {
                if ((i9 & 256) != 0) {
                    i10 &= -234881025;
                    iA = b1.a(mVarA, 0);
                }
                if (i16 != 0) {
                    bVar3 = null;
                } else {
                    bVar3 = bVar;
                }
                if (i18 != 0) {
                    mVar4 = null;
                } else {
                    mVar4 = mVar;
                }
                if (i21 != 0) {
                    cVar3 = null;
                } else {
                    cVar3 = cVar;
                }
                bVar4 = bVar3;
                mVar5 = mVar4;
                i27 = i10;
                cVar4 = cVar3;
                if (i23 != 0) {
                    eVar4 = null;
                } else {
                    eVar4 = eVar2;
                }
            }
            mVarA.H();
            if (p008n1.w.P()) {
                p008n1.w.Y(924924659, i27, i25, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:85)");
            }
            i28 = (i27 >> 3) & 14;
            Function0<t> function0C9 = y.c(lazyListState, function1, mVarA, i28 | ((i25 >> 6) & 112));
            int i31114 = i27 >> 9;
            int i31115 = i25;
            LazyLayoutSemanticState lazyLayoutSemanticStateA9 = u0.a(lazyListState, z6, mVarA, i28 | (i31114 & 112));
            objN = mVarA.N();
            if (objN == p008n1.m.INSTANCE.a()) {
                objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                mVarA.G(objN);
            }
            kotlinx.coroutines.p0 p0Var9 = (kotlinx.coroutines.p0) objN;
            androidx.compose.ui.graphics.v0 v0Var9 = (androidx.compose.ui.graphics.v0) mVarA.l(g1.i());
            if (((Boolean) mVarA.l(g1.o())).booleanValue()) {
                w1VarA = w1.INSTANCE.a();
            } else {
                w1VarA = null;
            }
            int i31116 = i31115 << 18;
            int i31117 = (i27 & 65520) | (i31114 & 458752) | (i31114 & 3670016) | (i31116 & 29360128) | (i31116 & 234881024) | ((i31115 << 27) & 1879048192);
            i29 = iA;
            w1 w1Var9 = w1VarA;
            i30 = i27;
            p005k0.g0 g0VarF9 = f(function0C9, lazyListState, s2Var2, z5, z6, i29, bVar4, cVar4, eVar4, mVar5, p0Var9, v0Var9, w1Var9, mVarA, i31117, 0);
            b2.e.b bVar13 = bVar4;
            b2.e.c cVar13 = cVar4;
            androidx.compose.foundation.layout.j.e eVar13 = eVar4;
            androidx.compose.foundation.layout.j.m mVar14 = mVar5;
            if (z6) {
                j1Var = j1.Vertical;
            } else {
                j1Var = j1.Horizontal;
            }
            j1Var2 = j1Var;
            if (z7) {
                mVarA.s(-2077085864);
                eVarB = androidx.compose.foundation.lazy.layout.d.b(androidx.compose.ui.e.INSTANCE, j.a(lazyListState, i29, mVarA, i28 | ((i30 >> 21) & 112)), lazyListState.getBeyondBoundsInfo(), z5, j1Var2);
                mVarA.q();
            } else {
                mVarA.s(-2076657041);
                mVarA.q();
                eVarB = androidx.compose.ui.e.INSTANCE;
            }
            p005k0.Function0.b(function0C9, x2.a(androidx.compose.foundation.lazy.layout.l.c(eVar.then(lazyListState.getRemeasurementModifier()).then(lazyListState.getAwaitLayoutModifier()), function0C9, lazyLayoutSemanticStateA9, j1Var2, z7, z5, mVarA, ((i30 >> 6) & 57344) | ((i30 << 6) & 458752)).then(eVarB).then(lazyListState.getItemAnimator$foundation_release().getModifier()), lazyListState, j1Var2, z7, z5, w0Var, lazyListState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyListState.getPrefetchState(), g0VarF9, mVarA, 0, 0);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            i26 = i29;
            bVar2 = bVar13;
            cVar2 = cVar13;
            eVar3 = eVar13;
            mVar3 = mVar14;
        } else {
            mVarA.n();
            bVar2 = bVar;
            mVar3 = mVar;
            cVar2 = cVar;
            eVar3 = eVar2;
            i26 = iA;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i0.z
                public final Object invoke(Object obj, Object obj2) {
                    return b0.c(eVar, lazyListState, s2Var, z5, z6, w0Var, z7, overscrollEffect, i26, bVar2, mVar3, cVar2, eVar3, function1, i7, i8, i9, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(androidx.compose.ui.e eVar, LazyListState lazyListState, s2 s2Var, boolean z5, boolean z6, p001d0.w0 w0Var, boolean z7, OverscrollEffect overscrollEffect, int i6, b2.e.b bVar, androidx.compose.foundation.layout.j.m mVar, b2.e.c cVar, androidx.compose.foundation.layout.j.e eVar2, Function1 function1, int i7, int i8, int i9, p008n1.m mVar2, int i10) {
        b(eVar, lazyListState, s2Var, z5, z6, w0Var, z7, overscrollEffect, i6, bVar, mVar, cVar, eVar2, function1, mVar2, b3.a(i7 | 1), b3.a(i8), i9);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(androidx.compose.foundation.lazy.layout.a aVar, List<k0> list, l0 l0Var) {
        Trace.beginSection("compose:lazy:cache_window:keepAroundItems");
        try {
            if (aVar.q() && !list.isEmpty()) {
                int index = ((k0) CollectionsKt.first(list)).getIndex();
                int index2 = ((k0) CollectionsKt.last(list)).getIndex();
                for (int prefetchWindowStartLine = aVar.getPrefetchWindowStartLine(); prefetchWindowStartLine < index; prefetchWindowStartLine++) {
                    l0Var.j(prefetchWindowStartLine);
                }
                int i6 = index2 + 1;
                int prefetchWindowEndLine = aVar.getPrefetchWindowEndLine();
                if (i6 <= prefetchWindowEndLine) {
                    while (true) {
                        l0Var.j(i6);
                        if (i6 == prefetchWindowEndLine) {
                            break;
                        } else {
                            i6++;
                        }
                    }
                }
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0133  */
    /* JADX WARN: Code duplicated, block: B:104:0x0153  */
    /* JADX WARN: Code duplicated, block: B:37:0x0074 A[PHI: r4
  0x0074: PHI (r4v17 boolean) = (r4v15 boolean), (r4v18 boolean) binds: [B:36:0x0072, B:32:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x009c  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00aa A[PHI: r9
  0x00aa: PHI (r9v17 b2.e$b) = (r9v14 b2.e$b), (r9v18 b2.e$b) binds: [B:54:0x00a8, B:50:0x00a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:56:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c6 A[PHI: r12
  0x00c6: PHI (r12v13 b2.e$c) = (r12v10 b2.e$c), (r12v14 b2.e$c) binds: [B:64:0x00c4, B:60:0x00be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:72:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e2 A[PHI: r13
  0x00e2: PHI (r13v13 androidx.compose.foundation.layout.j$e) = (r13v10 androidx.compose.foundation.layout.j$e), (r13v14 androidx.compose.foundation.layout.j$e) binds: [B:74:0x00e0, B:70:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:76:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fe A[PHI: r5
  0x00fe: PHI (r5v9 androidx.compose.foundation.layout.j$m) = (r5v7 androidx.compose.foundation.layout.j$m), (r5v10 androidx.compose.foundation.layout.j$m) binds: [B:84:0x00fc, B:80:0x00f6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:86:0x0100  */
    /* JADX WARN: Code duplicated, block: B:89:0x010f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0118  */
    /* JADX WARN: Code duplicated, block: B:95:0x011e A[PHI: r6
  0x011e: PHI (r6v7 k0.w1) = (r6v5 k0.w1), (r6v8 k0.w1) binds: [B:94:0x011c, B:90:0x0115] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:96:0x0121  */
    /* JADX WARN: Code duplicated, block: B:99:0x012b  */
    private static final p005k0.g0 f(Function0<? extends t> function0, LazyListState lazyListState, s2 s2Var, boolean z5, boolean z6, int i6, b2.e.b bVar, b2.e.c cVar, androidx.compose.foundation.layout.j.e eVar, androidx.compose.foundation.layout.j.m mVar, kotlinx.coroutines.p0 p0Var, androidx.compose.ui.graphics.v0 v0Var, w1 w1Var, p008n1.m mVar2, int i7, int i8) {
        boolean z7;
        boolean z8;
        b2.e.b bVar2;
        boolean z9;
        b2.e.c cVar2;
        boolean z10;
        androidx.compose.foundation.layout.j.e eVar2;
        boolean z11;
        androidx.compose.foundation.layout.j.m mVar3;
        boolean z12;
        w1 w1Var2;
        boolean z13;
        boolean z14;
        Object objN;
        if (p008n1.w.P()) {
            p008n1.w.Y(406165748, i7, i8, "androidx.compose.foundation.lazy.rememberLazyListMeasurePolicy (LazyList.kt:188)");
        }
        boolean z15 = ((((i7 & 112) ^ 48) > 32 && mVar2.changed(lazyListState)) || (i7 & 48) == 32) | ((((i7 & 896) ^ 384) > 256 && mVar2.changed(s2Var)) || (i7 & 384) == 256) | ((((i7 & 7168) ^ 3072) > 2048 && mVar2.t(z5)) || (i7 & 3072) == 2048);
        if (((57344 & i7) ^ 24576) > 16384) {
            z7 = z6;
            if (mVar2.t(z7)) {
                z8 = true;
            }
            boolean z16 = z15 | z8 | ((((458752 & i7) ^ 196608) <= 131072 && mVar2.w(i6)) || (i7 & 196608) == 131072);
            if (((3670016 & i7) ^ 1572864) > 1048576) {
                bVar2 = bVar;
                if (!mVar2.changed(bVar2)) {
                    z9 = true;
                }
                boolean z17 = z16 | z9;
                if (((29360128 & i7) ^ 12582912) > 8388608) {
                    cVar2 = cVar;
                    if (!mVar2.changed(cVar2)) {
                        z10 = true;
                    }
                    boolean z18 = z17 | z10;
                    if (((234881024 & i7) ^ 100663296) > 67108864) {
                        eVar2 = eVar;
                        if (!mVar2.changed(eVar2)) {
                            z11 = true;
                        }
                        boolean z19 = z18 | z11;
                        if (((1879048192 & i7) ^ 805306368) > 536870912) {
                            mVar3 = mVar;
                            if (!mVar2.changed(mVar3)) {
                                z12 = true;
                            }
                            boolean zChanged = z12 | z19 | mVar2.changed(v0Var);
                            if (((i8 & 896) ^ 384) > 256) {
                                w1Var2 = w1Var;
                                if (!mVar2.changed(w1Var2)) {
                                    z13 = true;
                                }
                                z14 = zChanged | z13;
                                objN = mVar2.N();
                                if (z14 || objN == p008n1.m.INSTANCE.a()) {
                                    a aVar = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                                    mVar2.G(aVar);
                                    objN = aVar;
                                }
                                p005k0.g0 g0Var = (p005k0.g0) objN;
                                if (p008n1.w.P()) {
                                    p008n1.w.X();
                                }
                                return g0Var;
                            }
                            w1Var2 = w1Var;
                            if ((i8 & 384) == 256) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            z14 = zChanged | z13;
                            objN = mVar2.N();
                            if (z14) {
                                a aVar2 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                                mVar2.G(aVar2);
                                objN = aVar2;
                            } else {
                                a aVar3 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                                mVar2.G(aVar3);
                                objN = aVar3;
                            }
                            p005k0.g0 g0Var2 = (p005k0.g0) objN;
                            if (p008n1.w.P()) {
                                p008n1.w.X();
                            }
                            return g0Var2;
                        }
                        mVar3 = mVar;
                        if ((i7 & 805306368) == 536870912) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        boolean zChanged2 = z12 | z19 | mVar2.changed(v0Var);
                        if (((i8 & 896) ^ 384) > 256) {
                            w1Var2 = w1Var;
                            if (!mVar2.changed(w1Var2)) {
                                z13 = true;
                            }
                            z14 = zChanged2 | z13;
                            objN = mVar2.N();
                            if (z14) {
                                a aVar4 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                                mVar2.G(aVar4);
                                objN = aVar4;
                            } else {
                                a aVar5 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                                mVar2.G(aVar5);
                                objN = aVar5;
                            }
                            p005k0.g0 g0Var3 = (p005k0.g0) objN;
                            if (p008n1.w.P()) {
                                p008n1.w.X();
                            }
                            return g0Var3;
                        }
                        w1Var2 = w1Var;
                        if ((i8 & 384) == 256) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        z14 = zChanged2 | z13;
                        objN = mVar2.N();
                        if (z14) {
                            a aVar6 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            mVar2.G(aVar6);
                            objN = aVar6;
                        } else {
                            a aVar7 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            mVar2.G(aVar7);
                            objN = aVar7;
                        }
                        p005k0.g0 g0Var4 = (p005k0.g0) objN;
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        return g0Var4;
                    }
                    eVar2 = eVar;
                    if ((100663296 & i7) == 67108864) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    boolean z110 = z18 | z11;
                    if (((1879048192 & i7) ^ 805306368) > 536870912) {
                        mVar3 = mVar;
                        if (!mVar2.changed(mVar3)) {
                            z12 = true;
                        }
                        boolean zChanged3 = z12 | z110 | mVar2.changed(v0Var);
                        if (((i8 & 896) ^ 384) > 256) {
                            w1Var2 = w1Var;
                            if (!mVar2.changed(w1Var2)) {
                                z13 = true;
                            }
                            z14 = zChanged3 | z13;
                            objN = mVar2.N();
                            if (z14) {
                                a aVar8 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                                mVar2.G(aVar8);
                                objN = aVar8;
                            } else {
                                a aVar9 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                                mVar2.G(aVar9);
                                objN = aVar9;
                            }
                            p005k0.g0 g0Var5 = (p005k0.g0) objN;
                            if (p008n1.w.P()) {
                                p008n1.w.X();
                            }
                            return g0Var5;
                        }
                        w1Var2 = w1Var;
                        if ((i8 & 384) == 256) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        z14 = zChanged3 | z13;
                        objN = mVar2.N();
                        if (z14) {
                            a aVar10 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            mVar2.G(aVar10);
                            objN = aVar10;
                        } else {
                            a aVar11 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            mVar2.G(aVar11);
                            objN = aVar11;
                        }
                        p005k0.g0 g0Var6 = (p005k0.g0) objN;
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        return g0Var6;
                    }
                    mVar3 = mVar;
                    if ((i7 & 805306368) == 536870912) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    boolean zChanged4 = z12 | z110 | mVar2.changed(v0Var);
                    if (((i8 & 896) ^ 384) > 256) {
                        w1Var2 = w1Var;
                        if (!mVar2.changed(w1Var2)) {
                            z13 = true;
                        }
                        z14 = zChanged4 | z13;
                        objN = mVar2.N();
                        if (z14) {
                            a aVar12 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            mVar2.G(aVar12);
                            objN = aVar12;
                        } else {
                            a aVar13 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            mVar2.G(aVar13);
                            objN = aVar13;
                        }
                        p005k0.g0 g0Var7 = (p005k0.g0) objN;
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        return g0Var7;
                    }
                    w1Var2 = w1Var;
                    if ((i8 & 384) == 256) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zChanged4 | z13;
                    objN = mVar2.N();
                    if (z14) {
                        a aVar14 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar14);
                        objN = aVar14;
                    } else {
                        a aVar15 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar15);
                        objN = aVar15;
                    }
                    p005k0.g0 g0Var8 = (p005k0.g0) objN;
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    return g0Var8;
                }
                cVar2 = cVar;
                if ((12582912 & i7) == 8388608) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z111 = z17 | z10;
                if (((234881024 & i7) ^ 100663296) > 67108864) {
                    eVar2 = eVar;
                    if (!mVar2.changed(eVar2)) {
                        z11 = true;
                    }
                    boolean z112 = z111 | z11;
                    if (((1879048192 & i7) ^ 805306368) > 536870912) {
                        mVar3 = mVar;
                        if (!mVar2.changed(mVar3)) {
                            z12 = true;
                        }
                        boolean zChanged5 = z12 | z112 | mVar2.changed(v0Var);
                        if (((i8 & 896) ^ 384) > 256) {
                            w1Var2 = w1Var;
                            if (!mVar2.changed(w1Var2)) {
                                z13 = true;
                            }
                            z14 = zChanged5 | z13;
                            objN = mVar2.N();
                            if (z14) {
                                a aVar16 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                                mVar2.G(aVar16);
                                objN = aVar16;
                            } else {
                                a aVar17 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                                mVar2.G(aVar17);
                                objN = aVar17;
                            }
                            p005k0.g0 g0Var9 = (p005k0.g0) objN;
                            if (p008n1.w.P()) {
                                p008n1.w.X();
                            }
                            return g0Var9;
                        }
                        w1Var2 = w1Var;
                        if ((i8 & 384) == 256) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        z14 = zChanged5 | z13;
                        objN = mVar2.N();
                        if (z14) {
                            a aVar18 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            mVar2.G(aVar18);
                            objN = aVar18;
                        } else {
                            a aVar19 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            mVar2.G(aVar19);
                            objN = aVar19;
                        }
                        p005k0.g0 g0Var10 = (p005k0.g0) objN;
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        return g0Var10;
                    }
                    mVar3 = mVar;
                    if ((i7 & 805306368) == 536870912) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    boolean zChanged6 = z12 | z112 | mVar2.changed(v0Var);
                    if (((i8 & 896) ^ 384) > 256) {
                        w1Var2 = w1Var;
                        if (!mVar2.changed(w1Var2)) {
                            z13 = true;
                        }
                        z14 = zChanged6 | z13;
                        objN = mVar2.N();
                        if (z14) {
                            a aVar110 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            mVar2.G(aVar110);
                            objN = aVar110;
                        } else {
                            a aVar111 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            mVar2.G(aVar111);
                            objN = aVar111;
                        }
                        p005k0.g0 g0Var11 = (p005k0.g0) objN;
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        return g0Var11;
                    }
                    w1Var2 = w1Var;
                    if ((i8 & 384) == 256) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zChanged6 | z13;
                    objN = mVar2.N();
                    if (z14) {
                        a aVar112 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar112);
                        objN = aVar112;
                    } else {
                        a aVar113 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar113);
                        objN = aVar113;
                    }
                    p005k0.g0 g0Var12 = (p005k0.g0) objN;
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    return g0Var12;
                }
                eVar2 = eVar;
                if ((100663296 & i7) == 67108864) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z113 = z111 | z11;
                if (((1879048192 & i7) ^ 805306368) > 536870912) {
                    mVar3 = mVar;
                    if (!mVar2.changed(mVar3)) {
                        z12 = true;
                    }
                    boolean zChanged7 = z12 | z113 | mVar2.changed(v0Var);
                    if (((i8 & 896) ^ 384) > 256) {
                        w1Var2 = w1Var;
                        if (!mVar2.changed(w1Var2)) {
                            z13 = true;
                        }
                        z14 = zChanged7 | z13;
                        objN = mVar2.N();
                        if (z14) {
                            a aVar114 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            mVar2.G(aVar114);
                            objN = aVar114;
                        } else {
                            a aVar115 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            mVar2.G(aVar115);
                            objN = aVar115;
                        }
                        p005k0.g0 g0Var13 = (p005k0.g0) objN;
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        return g0Var13;
                    }
                    w1Var2 = w1Var;
                    if ((i8 & 384) == 256) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zChanged7 | z13;
                    objN = mVar2.N();
                    if (z14) {
                        a aVar116 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar116);
                        objN = aVar116;
                    } else {
                        a aVar117 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar117);
                        objN = aVar117;
                    }
                    p005k0.g0 g0Var14 = (p005k0.g0) objN;
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    return g0Var14;
                }
                mVar3 = mVar;
                if ((i7 & 805306368) == 536870912) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean zChanged8 = z12 | z113 | mVar2.changed(v0Var);
                if (((i8 & 896) ^ 384) > 256) {
                    w1Var2 = w1Var;
                    if (!mVar2.changed(w1Var2)) {
                        z13 = true;
                    }
                    z14 = zChanged8 | z13;
                    objN = mVar2.N();
                    if (z14) {
                        a aVar118 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar118);
                        objN = aVar118;
                    } else {
                        a aVar119 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar119);
                        objN = aVar119;
                    }
                    p005k0.g0 g0Var15 = (p005k0.g0) objN;
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    return g0Var15;
                }
                w1Var2 = w1Var;
                if ((i8 & 384) == 256) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = zChanged8 | z13;
                objN = mVar2.N();
                if (z14) {
                    a aVar1110 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    mVar2.G(aVar1110);
                    objN = aVar1110;
                } else {
                    a aVar1111 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    mVar2.G(aVar1111);
                    objN = aVar1111;
                }
                p005k0.g0 g0Var16 = (p005k0.g0) objN;
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                return g0Var16;
            }
            bVar2 = bVar;
            if ((1572864 & i7) == 1048576) {
                z9 = true;
            } else {
                z9 = false;
            }
            boolean z114 = z16 | z9;
            if (((29360128 & i7) ^ 12582912) > 8388608) {
                cVar2 = cVar;
                if (!mVar2.changed(cVar2)) {
                    z10 = true;
                }
                boolean z115 = z114 | z10;
                if (((234881024 & i7) ^ 100663296) > 67108864) {
                    eVar2 = eVar;
                    if (!mVar2.changed(eVar2)) {
                        z11 = true;
                    }
                    boolean z116 = z115 | z11;
                    if (((1879048192 & i7) ^ 805306368) > 536870912) {
                        mVar3 = mVar;
                        if (!mVar2.changed(mVar3)) {
                            z12 = true;
                        }
                        boolean zChanged9 = z12 | z116 | mVar2.changed(v0Var);
                        if (((i8 & 896) ^ 384) > 256) {
                            w1Var2 = w1Var;
                            if (!mVar2.changed(w1Var2)) {
                                z13 = true;
                            }
                            z14 = zChanged9 | z13;
                            objN = mVar2.N();
                            if (z14) {
                                a aVar1112 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                                mVar2.G(aVar1112);
                                objN = aVar1112;
                            } else {
                                a aVar1113 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                                mVar2.G(aVar1113);
                                objN = aVar1113;
                            }
                            p005k0.g0 g0Var17 = (p005k0.g0) objN;
                            if (p008n1.w.P()) {
                                p008n1.w.X();
                            }
                            return g0Var17;
                        }
                        w1Var2 = w1Var;
                        if ((i8 & 384) == 256) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        z14 = zChanged9 | z13;
                        objN = mVar2.N();
                        if (z14) {
                            a aVar1114 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            mVar2.G(aVar1114);
                            objN = aVar1114;
                        } else {
                            a aVar1115 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            mVar2.G(aVar1115);
                            objN = aVar1115;
                        }
                        p005k0.g0 g0Var18 = (p005k0.g0) objN;
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        return g0Var18;
                    }
                    mVar3 = mVar;
                    if ((i7 & 805306368) == 536870912) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    boolean zChanged10 = z12 | z116 | mVar2.changed(v0Var);
                    if (((i8 & 896) ^ 384) > 256) {
                        w1Var2 = w1Var;
                        if (!mVar2.changed(w1Var2)) {
                            z13 = true;
                        }
                        z14 = zChanged10 | z13;
                        objN = mVar2.N();
                        if (z14) {
                            a aVar1116 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            mVar2.G(aVar1116);
                            objN = aVar1116;
                        } else {
                            a aVar1117 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            mVar2.G(aVar1117);
                            objN = aVar1117;
                        }
                        p005k0.g0 g0Var19 = (p005k0.g0) objN;
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        return g0Var19;
                    }
                    w1Var2 = w1Var;
                    if ((i8 & 384) == 256) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zChanged10 | z13;
                    objN = mVar2.N();
                    if (z14) {
                        a aVar1118 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar1118);
                        objN = aVar1118;
                    } else {
                        a aVar1119 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar1119);
                        objN = aVar1119;
                    }
                    p005k0.g0 g0Var110 = (p005k0.g0) objN;
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    return g0Var110;
                }
                eVar2 = eVar;
                if ((100663296 & i7) == 67108864) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z117 = z115 | z11;
                if (((1879048192 & i7) ^ 805306368) > 536870912) {
                    mVar3 = mVar;
                    if (!mVar2.changed(mVar3)) {
                        z12 = true;
                    }
                    boolean zChanged11 = z12 | z117 | mVar2.changed(v0Var);
                    if (((i8 & 896) ^ 384) > 256) {
                        w1Var2 = w1Var;
                        if (!mVar2.changed(w1Var2)) {
                            z13 = true;
                        }
                        z14 = zChanged11 | z13;
                        objN = mVar2.N();
                        if (z14) {
                            a aVar11110 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            mVar2.G(aVar11110);
                            objN = aVar11110;
                        } else {
                            a aVar11111 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            mVar2.G(aVar11111);
                            objN = aVar11111;
                        }
                        p005k0.g0 g0Var111 = (p005k0.g0) objN;
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        return g0Var111;
                    }
                    w1Var2 = w1Var;
                    if ((i8 & 384) == 256) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zChanged11 | z13;
                    objN = mVar2.N();
                    if (z14) {
                        a aVar11112 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar11112);
                        objN = aVar11112;
                    } else {
                        a aVar11113 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar11113);
                        objN = aVar11113;
                    }
                    p005k0.g0 g0Var112 = (p005k0.g0) objN;
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    return g0Var112;
                }
                mVar3 = mVar;
                if ((i7 & 805306368) == 536870912) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean zChanged12 = z12 | z117 | mVar2.changed(v0Var);
                if (((i8 & 896) ^ 384) > 256) {
                    w1Var2 = w1Var;
                    if (!mVar2.changed(w1Var2)) {
                        z13 = true;
                    }
                    z14 = zChanged12 | z13;
                    objN = mVar2.N();
                    if (z14) {
                        a aVar11114 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar11114);
                        objN = aVar11114;
                    } else {
                        a aVar11115 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar11115);
                        objN = aVar11115;
                    }
                    p005k0.g0 g0Var113 = (p005k0.g0) objN;
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    return g0Var113;
                }
                w1Var2 = w1Var;
                if ((i8 & 384) == 256) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = zChanged12 | z13;
                objN = mVar2.N();
                if (z14) {
                    a aVar11116 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    mVar2.G(aVar11116);
                    objN = aVar11116;
                } else {
                    a aVar11117 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    mVar2.G(aVar11117);
                    objN = aVar11117;
                }
                p005k0.g0 g0Var114 = (p005k0.g0) objN;
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                return g0Var114;
            }
            cVar2 = cVar;
            if ((12582912 & i7) == 8388608) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z118 = z114 | z10;
            if (((234881024 & i7) ^ 100663296) > 67108864) {
                eVar2 = eVar;
                if (!mVar2.changed(eVar2)) {
                    z11 = true;
                }
                boolean z119 = z118 | z11;
                if (((1879048192 & i7) ^ 805306368) > 536870912) {
                    mVar3 = mVar;
                    if (!mVar2.changed(mVar3)) {
                        z12 = true;
                    }
                    boolean zChanged13 = z12 | z119 | mVar2.changed(v0Var);
                    if (((i8 & 896) ^ 384) > 256) {
                        w1Var2 = w1Var;
                        if (!mVar2.changed(w1Var2)) {
                            z13 = true;
                        }
                        z14 = zChanged13 | z13;
                        objN = mVar2.N();
                        if (z14) {
                            a aVar11118 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            mVar2.G(aVar11118);
                            objN = aVar11118;
                        } else {
                            a aVar11119 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            mVar2.G(aVar11119);
                            objN = aVar11119;
                        }
                        p005k0.g0 g0Var115 = (p005k0.g0) objN;
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        return g0Var115;
                    }
                    w1Var2 = w1Var;
                    if ((i8 & 384) == 256) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zChanged13 | z13;
                    objN = mVar2.N();
                    if (z14) {
                        a aVar111110 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar111110);
                        objN = aVar111110;
                    } else {
                        a aVar111111 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar111111);
                        objN = aVar111111;
                    }
                    p005k0.g0 g0Var116 = (p005k0.g0) objN;
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    return g0Var116;
                }
                mVar3 = mVar;
                if ((i7 & 805306368) == 536870912) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean zChanged14 = z12 | z119 | mVar2.changed(v0Var);
                if (((i8 & 896) ^ 384) > 256) {
                    w1Var2 = w1Var;
                    if (!mVar2.changed(w1Var2)) {
                        z13 = true;
                    }
                    z14 = zChanged14 | z13;
                    objN = mVar2.N();
                    if (z14) {
                        a aVar111112 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar111112);
                        objN = aVar111112;
                    } else {
                        a aVar111113 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar111113);
                        objN = aVar111113;
                    }
                    p005k0.g0 g0Var117 = (p005k0.g0) objN;
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    return g0Var117;
                }
                w1Var2 = w1Var;
                if ((i8 & 384) == 256) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = zChanged14 | z13;
                objN = mVar2.N();
                if (z14) {
                    a aVar111114 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    mVar2.G(aVar111114);
                    objN = aVar111114;
                } else {
                    a aVar111115 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    mVar2.G(aVar111115);
                    objN = aVar111115;
                }
                p005k0.g0 g0Var118 = (p005k0.g0) objN;
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                return g0Var118;
            }
            eVar2 = eVar;
            if ((100663296 & i7) == 67108864) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean z1110 = z118 | z11;
            if (((1879048192 & i7) ^ 805306368) > 536870912) {
                mVar3 = mVar;
                if (!mVar2.changed(mVar3)) {
                    z12 = true;
                }
                boolean zChanged15 = z12 | z1110 | mVar2.changed(v0Var);
                if (((i8 & 896) ^ 384) > 256) {
                    w1Var2 = w1Var;
                    if (!mVar2.changed(w1Var2)) {
                        z13 = true;
                    }
                    z14 = zChanged15 | z13;
                    objN = mVar2.N();
                    if (z14) {
                        a aVar111116 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar111116);
                        objN = aVar111116;
                    } else {
                        a aVar111117 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar111117);
                        objN = aVar111117;
                    }
                    p005k0.g0 g0Var119 = (p005k0.g0) objN;
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    return g0Var119;
                }
                w1Var2 = w1Var;
                if ((i8 & 384) == 256) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = zChanged15 | z13;
                objN = mVar2.N();
                if (z14) {
                    a aVar111118 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    mVar2.G(aVar111118);
                    objN = aVar111118;
                } else {
                    a aVar111119 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    mVar2.G(aVar111119);
                    objN = aVar111119;
                }
                p005k0.g0 g0Var1110 = (p005k0.g0) objN;
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                return g0Var1110;
            }
            mVar3 = mVar;
            if ((i7 & 805306368) == 536870912) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean zChanged16 = z12 | z1110 | mVar2.changed(v0Var);
            if (((i8 & 896) ^ 384) > 256) {
                w1Var2 = w1Var;
                if (!mVar2.changed(w1Var2)) {
                    z13 = true;
                }
                z14 = zChanged16 | z13;
                objN = mVar2.N();
                if (z14) {
                    a aVar1111110 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    mVar2.G(aVar1111110);
                    objN = aVar1111110;
                } else {
                    a aVar1111111 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    mVar2.G(aVar1111111);
                    objN = aVar1111111;
                }
                p005k0.g0 g0Var1111 = (p005k0.g0) objN;
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                return g0Var1111;
            }
            w1Var2 = w1Var;
            if ((i8 & 384) == 256) {
                z13 = true;
            } else {
                z13 = false;
            }
            z14 = zChanged16 | z13;
            objN = mVar2.N();
            if (z14) {
                a aVar1111112 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                mVar2.G(aVar1111112);
                objN = aVar1111112;
            } else {
                a aVar1111113 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                mVar2.G(aVar1111113);
                objN = aVar1111113;
            }
            p005k0.g0 g0Var1112 = (p005k0.g0) objN;
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            return g0Var1112;
        }
        z7 = z6;
        if ((i7 & 24576) == 16384) {
            z8 = true;
        } else {
            z8 = false;
        }
        boolean z120 = z15 | z8 | ((((458752 & i7) ^ 196608) <= 131072 && mVar2.w(i6)) || (i7 & 196608) == 131072);
        if (((3670016 & i7) ^ 1572864) > 1048576) {
            bVar2 = bVar;
            if (!mVar2.changed(bVar2)) {
                z9 = true;
            }
            boolean z1111 = z120 | z9;
            if (((29360128 & i7) ^ 12582912) > 8388608) {
                cVar2 = cVar;
                if (!mVar2.changed(cVar2)) {
                    z10 = true;
                }
                boolean z1112 = z1111 | z10;
                if (((234881024 & i7) ^ 100663296) > 67108864) {
                    eVar2 = eVar;
                    if (!mVar2.changed(eVar2)) {
                        z11 = true;
                    }
                    boolean z1113 = z1112 | z11;
                    if (((1879048192 & i7) ^ 805306368) > 536870912) {
                        mVar3 = mVar;
                        if (!mVar2.changed(mVar3)) {
                            z12 = true;
                        }
                        boolean zChanged17 = z12 | z1113 | mVar2.changed(v0Var);
                        if (((i8 & 896) ^ 384) > 256) {
                            w1Var2 = w1Var;
                            if (!mVar2.changed(w1Var2)) {
                                z13 = true;
                            }
                            z14 = zChanged17 | z13;
                            objN = mVar2.N();
                            if (z14) {
                                a aVar1111114 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                                mVar2.G(aVar1111114);
                                objN = aVar1111114;
                            } else {
                                a aVar1111115 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                                mVar2.G(aVar1111115);
                                objN = aVar1111115;
                            }
                            p005k0.g0 g0Var1113 = (p005k0.g0) objN;
                            if (p008n1.w.P()) {
                                p008n1.w.X();
                            }
                            return g0Var1113;
                        }
                        w1Var2 = w1Var;
                        if ((i8 & 384) == 256) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        z14 = zChanged17 | z13;
                        objN = mVar2.N();
                        if (z14) {
                            a aVar1111116 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            mVar2.G(aVar1111116);
                            objN = aVar1111116;
                        } else {
                            a aVar1111117 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            mVar2.G(aVar1111117);
                            objN = aVar1111117;
                        }
                        p005k0.g0 g0Var1114 = (p005k0.g0) objN;
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        return g0Var1114;
                    }
                    mVar3 = mVar;
                    if ((i7 & 805306368) == 536870912) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    boolean zChanged18 = z12 | z1113 | mVar2.changed(v0Var);
                    if (((i8 & 896) ^ 384) > 256) {
                        w1Var2 = w1Var;
                        if (!mVar2.changed(w1Var2)) {
                            z13 = true;
                        }
                        z14 = zChanged18 | z13;
                        objN = mVar2.N();
                        if (z14) {
                            a aVar1111118 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            mVar2.G(aVar1111118);
                            objN = aVar1111118;
                        } else {
                            a aVar1111119 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            mVar2.G(aVar1111119);
                            objN = aVar1111119;
                        }
                        p005k0.g0 g0Var1115 = (p005k0.g0) objN;
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        return g0Var1115;
                    }
                    w1Var2 = w1Var;
                    if ((i8 & 384) == 256) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zChanged18 | z13;
                    objN = mVar2.N();
                    if (z14) {
                        a aVar11111110 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar11111110);
                        objN = aVar11111110;
                    } else {
                        a aVar11111111 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar11111111);
                        objN = aVar11111111;
                    }
                    p005k0.g0 g0Var1116 = (p005k0.g0) objN;
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    return g0Var1116;
                }
                eVar2 = eVar;
                if ((100663296 & i7) == 67108864) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z1114 = z1112 | z11;
                if (((1879048192 & i7) ^ 805306368) > 536870912) {
                    mVar3 = mVar;
                    if (!mVar2.changed(mVar3)) {
                        z12 = true;
                    }
                    boolean zChanged19 = z12 | z1114 | mVar2.changed(v0Var);
                    if (((i8 & 896) ^ 384) > 256) {
                        w1Var2 = w1Var;
                        if (!mVar2.changed(w1Var2)) {
                            z13 = true;
                        }
                        z14 = zChanged19 | z13;
                        objN = mVar2.N();
                        if (z14) {
                            a aVar11111112 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            mVar2.G(aVar11111112);
                            objN = aVar11111112;
                        } else {
                            a aVar11111113 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            mVar2.G(aVar11111113);
                            objN = aVar11111113;
                        }
                        p005k0.g0 g0Var1117 = (p005k0.g0) objN;
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        return g0Var1117;
                    }
                    w1Var2 = w1Var;
                    if ((i8 & 384) == 256) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zChanged19 | z13;
                    objN = mVar2.N();
                    if (z14) {
                        a aVar11111114 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar11111114);
                        objN = aVar11111114;
                    } else {
                        a aVar11111115 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar11111115);
                        objN = aVar11111115;
                    }
                    p005k0.g0 g0Var1118 = (p005k0.g0) objN;
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    return g0Var1118;
                }
                mVar3 = mVar;
                if ((i7 & 805306368) == 536870912) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean zChanged110 = z12 | z1114 | mVar2.changed(v0Var);
                if (((i8 & 896) ^ 384) > 256) {
                    w1Var2 = w1Var;
                    if (!mVar2.changed(w1Var2)) {
                        z13 = true;
                    }
                    z14 = zChanged110 | z13;
                    objN = mVar2.N();
                    if (z14) {
                        a aVar11111116 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar11111116);
                        objN = aVar11111116;
                    } else {
                        a aVar11111117 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar11111117);
                        objN = aVar11111117;
                    }
                    p005k0.g0 g0Var1119 = (p005k0.g0) objN;
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    return g0Var1119;
                }
                w1Var2 = w1Var;
                if ((i8 & 384) == 256) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = zChanged110 | z13;
                objN = mVar2.N();
                if (z14) {
                    a aVar11111118 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    mVar2.G(aVar11111118);
                    objN = aVar11111118;
                } else {
                    a aVar11111119 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    mVar2.G(aVar11111119);
                    objN = aVar11111119;
                }
                p005k0.g0 g0Var11110 = (p005k0.g0) objN;
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                return g0Var11110;
            }
            cVar2 = cVar;
            if ((12582912 & i7) == 8388608) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z1115 = z1111 | z10;
            if (((234881024 & i7) ^ 100663296) > 67108864) {
                eVar2 = eVar;
                if (!mVar2.changed(eVar2)) {
                    z11 = true;
                }
                boolean z1116 = z1115 | z11;
                if (((1879048192 & i7) ^ 805306368) > 536870912) {
                    mVar3 = mVar;
                    if (!mVar2.changed(mVar3)) {
                        z12 = true;
                    }
                    boolean zChanged111 = z12 | z1116 | mVar2.changed(v0Var);
                    if (((i8 & 896) ^ 384) > 256) {
                        w1Var2 = w1Var;
                        if (!mVar2.changed(w1Var2)) {
                            z13 = true;
                        }
                        z14 = zChanged111 | z13;
                        objN = mVar2.N();
                        if (z14) {
                            a aVar111111110 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            mVar2.G(aVar111111110);
                            objN = aVar111111110;
                        } else {
                            a aVar111111111 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            mVar2.G(aVar111111111);
                            objN = aVar111111111;
                        }
                        p005k0.g0 g0Var11111 = (p005k0.g0) objN;
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        return g0Var11111;
                    }
                    w1Var2 = w1Var;
                    if ((i8 & 384) == 256) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zChanged111 | z13;
                    objN = mVar2.N();
                    if (z14) {
                        a aVar111111112 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar111111112);
                        objN = aVar111111112;
                    } else {
                        a aVar111111113 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar111111113);
                        objN = aVar111111113;
                    }
                    p005k0.g0 g0Var11112 = (p005k0.g0) objN;
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    return g0Var11112;
                }
                mVar3 = mVar;
                if ((i7 & 805306368) == 536870912) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean zChanged112 = z12 | z1116 | mVar2.changed(v0Var);
                if (((i8 & 896) ^ 384) > 256) {
                    w1Var2 = w1Var;
                    if (!mVar2.changed(w1Var2)) {
                        z13 = true;
                    }
                    z14 = zChanged112 | z13;
                    objN = mVar2.N();
                    if (z14) {
                        a aVar111111114 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar111111114);
                        objN = aVar111111114;
                    } else {
                        a aVar111111115 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar111111115);
                        objN = aVar111111115;
                    }
                    p005k0.g0 g0Var11113 = (p005k0.g0) objN;
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    return g0Var11113;
                }
                w1Var2 = w1Var;
                if ((i8 & 384) == 256) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = zChanged112 | z13;
                objN = mVar2.N();
                if (z14) {
                    a aVar111111116 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    mVar2.G(aVar111111116);
                    objN = aVar111111116;
                } else {
                    a aVar111111117 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    mVar2.G(aVar111111117);
                    objN = aVar111111117;
                }
                p005k0.g0 g0Var11114 = (p005k0.g0) objN;
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                return g0Var11114;
            }
            eVar2 = eVar;
            if ((100663296 & i7) == 67108864) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean z1117 = z1115 | z11;
            if (((1879048192 & i7) ^ 805306368) > 536870912) {
                mVar3 = mVar;
                if (!mVar2.changed(mVar3)) {
                    z12 = true;
                }
                boolean zChanged113 = z12 | z1117 | mVar2.changed(v0Var);
                if (((i8 & 896) ^ 384) > 256) {
                    w1Var2 = w1Var;
                    if (!mVar2.changed(w1Var2)) {
                        z13 = true;
                    }
                    z14 = zChanged113 | z13;
                    objN = mVar2.N();
                    if (z14) {
                        a aVar111111118 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar111111118);
                        objN = aVar111111118;
                    } else {
                        a aVar111111119 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar111111119);
                        objN = aVar111111119;
                    }
                    p005k0.g0 g0Var11115 = (p005k0.g0) objN;
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    return g0Var11115;
                }
                w1Var2 = w1Var;
                if ((i8 & 384) == 256) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = zChanged113 | z13;
                objN = mVar2.N();
                if (z14) {
                    a aVar1111111110 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    mVar2.G(aVar1111111110);
                    objN = aVar1111111110;
                } else {
                    a aVar1111111111 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    mVar2.G(aVar1111111111);
                    objN = aVar1111111111;
                }
                p005k0.g0 g0Var11116 = (p005k0.g0) objN;
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                return g0Var11116;
            }
            mVar3 = mVar;
            if ((i7 & 805306368) == 536870912) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean zChanged114 = z12 | z1117 | mVar2.changed(v0Var);
            if (((i8 & 896) ^ 384) > 256) {
                w1Var2 = w1Var;
                if (!mVar2.changed(w1Var2)) {
                    z13 = true;
                }
                z14 = zChanged114 | z13;
                objN = mVar2.N();
                if (z14) {
                    a aVar1111111112 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    mVar2.G(aVar1111111112);
                    objN = aVar1111111112;
                } else {
                    a aVar1111111113 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    mVar2.G(aVar1111111113);
                    objN = aVar1111111113;
                }
                p005k0.g0 g0Var11117 = (p005k0.g0) objN;
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                return g0Var11117;
            }
            w1Var2 = w1Var;
            if ((i8 & 384) == 256) {
                z13 = true;
            } else {
                z13 = false;
            }
            z14 = zChanged114 | z13;
            objN = mVar2.N();
            if (z14) {
                a aVar1111111114 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                mVar2.G(aVar1111111114);
                objN = aVar1111111114;
            } else {
                a aVar1111111115 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                mVar2.G(aVar1111111115);
                objN = aVar1111111115;
            }
            p005k0.g0 g0Var11118 = (p005k0.g0) objN;
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            return g0Var11118;
        }
        bVar2 = bVar;
        if ((1572864 & i7) == 1048576) {
            z9 = true;
        } else {
            z9 = false;
        }
        boolean z1118 = z120 | z9;
        if (((29360128 & i7) ^ 12582912) > 8388608) {
            cVar2 = cVar;
            if (!mVar2.changed(cVar2)) {
                z10 = true;
            }
            boolean z1119 = z1118 | z10;
            if (((234881024 & i7) ^ 100663296) > 67108864) {
                eVar2 = eVar;
                if (!mVar2.changed(eVar2)) {
                    z11 = true;
                }
                boolean z11110 = z1119 | z11;
                if (((1879048192 & i7) ^ 805306368) > 536870912) {
                    mVar3 = mVar;
                    if (!mVar2.changed(mVar3)) {
                        z12 = true;
                    }
                    boolean zChanged115 = z12 | z11110 | mVar2.changed(v0Var);
                    if (((i8 & 896) ^ 384) > 256) {
                        w1Var2 = w1Var;
                        if (!mVar2.changed(w1Var2)) {
                            z13 = true;
                        }
                        z14 = zChanged115 | z13;
                        objN = mVar2.N();
                        if (z14) {
                            a aVar1111111116 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            mVar2.G(aVar1111111116);
                            objN = aVar1111111116;
                        } else {
                            a aVar1111111117 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            mVar2.G(aVar1111111117);
                            objN = aVar1111111117;
                        }
                        p005k0.g0 g0Var11119 = (p005k0.g0) objN;
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        return g0Var11119;
                    }
                    w1Var2 = w1Var;
                    if ((i8 & 384) == 256) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zChanged115 | z13;
                    objN = mVar2.N();
                    if (z14) {
                        a aVar1111111118 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar1111111118);
                        objN = aVar1111111118;
                    } else {
                        a aVar1111111119 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar1111111119);
                        objN = aVar1111111119;
                    }
                    p005k0.g0 g0Var111110 = (p005k0.g0) objN;
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    return g0Var111110;
                }
                mVar3 = mVar;
                if ((i7 & 805306368) == 536870912) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean zChanged116 = z12 | z11110 | mVar2.changed(v0Var);
                if (((i8 & 896) ^ 384) > 256) {
                    w1Var2 = w1Var;
                    if (!mVar2.changed(w1Var2)) {
                        z13 = true;
                    }
                    z14 = zChanged116 | z13;
                    objN = mVar2.N();
                    if (z14) {
                        a aVar11111111110 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar11111111110);
                        objN = aVar11111111110;
                    } else {
                        a aVar11111111111 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar11111111111);
                        objN = aVar11111111111;
                    }
                    p005k0.g0 g0Var111111 = (p005k0.g0) objN;
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    return g0Var111111;
                }
                w1Var2 = w1Var;
                if ((i8 & 384) == 256) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = zChanged116 | z13;
                objN = mVar2.N();
                if (z14) {
                    a aVar11111111112 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    mVar2.G(aVar11111111112);
                    objN = aVar11111111112;
                } else {
                    a aVar11111111113 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    mVar2.G(aVar11111111113);
                    objN = aVar11111111113;
                }
                p005k0.g0 g0Var111112 = (p005k0.g0) objN;
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                return g0Var111112;
            }
            eVar2 = eVar;
            if ((100663296 & i7) == 67108864) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean z11111 = z1119 | z11;
            if (((1879048192 & i7) ^ 805306368) > 536870912) {
                mVar3 = mVar;
                if (!mVar2.changed(mVar3)) {
                    z12 = true;
                }
                boolean zChanged117 = z12 | z11111 | mVar2.changed(v0Var);
                if (((i8 & 896) ^ 384) > 256) {
                    w1Var2 = w1Var;
                    if (!mVar2.changed(w1Var2)) {
                        z13 = true;
                    }
                    z14 = zChanged117 | z13;
                    objN = mVar2.N();
                    if (z14) {
                        a aVar11111111114 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar11111111114);
                        objN = aVar11111111114;
                    } else {
                        a aVar11111111115 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar11111111115);
                        objN = aVar11111111115;
                    }
                    p005k0.g0 g0Var111113 = (p005k0.g0) objN;
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    return g0Var111113;
                }
                w1Var2 = w1Var;
                if ((i8 & 384) == 256) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = zChanged117 | z13;
                objN = mVar2.N();
                if (z14) {
                    a aVar11111111116 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    mVar2.G(aVar11111111116);
                    objN = aVar11111111116;
                } else {
                    a aVar11111111117 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    mVar2.G(aVar11111111117);
                    objN = aVar11111111117;
                }
                p005k0.g0 g0Var111114 = (p005k0.g0) objN;
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                return g0Var111114;
            }
            mVar3 = mVar;
            if ((i7 & 805306368) == 536870912) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean zChanged118 = z12 | z11111 | mVar2.changed(v0Var);
            if (((i8 & 896) ^ 384) > 256) {
                w1Var2 = w1Var;
                if (!mVar2.changed(w1Var2)) {
                    z13 = true;
                }
                z14 = zChanged118 | z13;
                objN = mVar2.N();
                if (z14) {
                    a aVar11111111118 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    mVar2.G(aVar11111111118);
                    objN = aVar11111111118;
                } else {
                    a aVar11111111119 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    mVar2.G(aVar11111111119);
                    objN = aVar11111111119;
                }
                p005k0.g0 g0Var111115 = (p005k0.g0) objN;
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                return g0Var111115;
            }
            w1Var2 = w1Var;
            if ((i8 & 384) == 256) {
                z13 = true;
            } else {
                z13 = false;
            }
            z14 = zChanged118 | z13;
            objN = mVar2.N();
            if (z14) {
                a aVar111111111110 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                mVar2.G(aVar111111111110);
                objN = aVar111111111110;
            } else {
                a aVar111111111111 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                mVar2.G(aVar111111111111);
                objN = aVar111111111111;
            }
            p005k0.g0 g0Var111116 = (p005k0.g0) objN;
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            return g0Var111116;
        }
        cVar2 = cVar;
        if ((12582912 & i7) == 8388608) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z11112 = z1118 | z10;
        if (((234881024 & i7) ^ 100663296) > 67108864) {
            eVar2 = eVar;
            if (!mVar2.changed(eVar2)) {
                z11 = true;
            }
            boolean z11113 = z11112 | z11;
            if (((1879048192 & i7) ^ 805306368) > 536870912) {
                mVar3 = mVar;
                if (!mVar2.changed(mVar3)) {
                    z12 = true;
                }
                boolean zChanged119 = z12 | z11113 | mVar2.changed(v0Var);
                if (((i8 & 896) ^ 384) > 256) {
                    w1Var2 = w1Var;
                    if (!mVar2.changed(w1Var2)) {
                        z13 = true;
                    }
                    z14 = zChanged119 | z13;
                    objN = mVar2.N();
                    if (z14) {
                        a aVar111111111112 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar111111111112);
                        objN = aVar111111111112;
                    } else {
                        a aVar111111111113 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        mVar2.G(aVar111111111113);
                        objN = aVar111111111113;
                    }
                    p005k0.g0 g0Var111117 = (p005k0.g0) objN;
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    return g0Var111117;
                }
                w1Var2 = w1Var;
                if ((i8 & 384) == 256) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = zChanged119 | z13;
                objN = mVar2.N();
                if (z14) {
                    a aVar111111111114 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    mVar2.G(aVar111111111114);
                    objN = aVar111111111114;
                } else {
                    a aVar111111111115 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    mVar2.G(aVar111111111115);
                    objN = aVar111111111115;
                }
                p005k0.g0 g0Var111118 = (p005k0.g0) objN;
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                return g0Var111118;
            }
            mVar3 = mVar;
            if ((i7 & 805306368) == 536870912) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean zChanged1110 = z12 | z11113 | mVar2.changed(v0Var);
            if (((i8 & 896) ^ 384) > 256) {
                w1Var2 = w1Var;
                if (!mVar2.changed(w1Var2)) {
                    z13 = true;
                }
                z14 = zChanged1110 | z13;
                objN = mVar2.N();
                if (z14) {
                    a aVar111111111116 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    mVar2.G(aVar111111111116);
                    objN = aVar111111111116;
                } else {
                    a aVar111111111117 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    mVar2.G(aVar111111111117);
                    objN = aVar111111111117;
                }
                p005k0.g0 g0Var111119 = (p005k0.g0) objN;
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                return g0Var111119;
            }
            w1Var2 = w1Var;
            if ((i8 & 384) == 256) {
                z13 = true;
            } else {
                z13 = false;
            }
            z14 = zChanged1110 | z13;
            objN = mVar2.N();
            if (z14) {
                a aVar111111111118 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                mVar2.G(aVar111111111118);
                objN = aVar111111111118;
            } else {
                a aVar111111111119 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                mVar2.G(aVar111111111119);
                objN = aVar111111111119;
            }
            p005k0.g0 g0Var1111110 = (p005k0.g0) objN;
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            return g0Var1111110;
        }
        eVar2 = eVar;
        if ((100663296 & i7) == 67108864) {
            z11 = true;
        } else {
            z11 = false;
        }
        boolean z11114 = z11112 | z11;
        if (((1879048192 & i7) ^ 805306368) > 536870912) {
            mVar3 = mVar;
            if (!mVar2.changed(mVar3)) {
                z12 = true;
            }
            boolean zChanged1111 = z12 | z11114 | mVar2.changed(v0Var);
            if (((i8 & 896) ^ 384) > 256) {
                w1Var2 = w1Var;
                if (!mVar2.changed(w1Var2)) {
                    z13 = true;
                }
                z14 = zChanged1111 | z13;
                objN = mVar2.N();
                if (z14) {
                    a aVar1111111111110 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    mVar2.G(aVar1111111111110);
                    objN = aVar1111111111110;
                } else {
                    a aVar1111111111111 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    mVar2.G(aVar1111111111111);
                    objN = aVar1111111111111;
                }
                p005k0.g0 g0Var1111111 = (p005k0.g0) objN;
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                return g0Var1111111;
            }
            w1Var2 = w1Var;
            if ((i8 & 384) == 256) {
                z13 = true;
            } else {
                z13 = false;
            }
            z14 = zChanged1111 | z13;
            objN = mVar2.N();
            if (z14) {
                a aVar1111111111112 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                mVar2.G(aVar1111111111112);
                objN = aVar1111111111112;
            } else {
                a aVar1111111111113 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                mVar2.G(aVar1111111111113);
                objN = aVar1111111111113;
            }
            p005k0.g0 g0Var1111112 = (p005k0.g0) objN;
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            return g0Var1111112;
        }
        mVar3 = mVar;
        if ((i7 & 805306368) == 536870912) {
            z12 = true;
        } else {
            z12 = false;
        }
        boolean zChanged1112 = z12 | z11114 | mVar2.changed(v0Var);
        if (((i8 & 896) ^ 384) > 256) {
            w1Var2 = w1Var;
            if (!mVar2.changed(w1Var2)) {
                z13 = true;
            }
            z14 = zChanged1112 | z13;
            objN = mVar2.N();
            if (z14) {
                a aVar1111111111114 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                mVar2.G(aVar1111111111114);
                objN = aVar1111111111114;
            } else {
                a aVar1111111111115 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                mVar2.G(aVar1111111111115);
                objN = aVar1111111111115;
            }
            p005k0.g0 g0Var1111113 = (p005k0.g0) objN;
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            return g0Var1111113;
        }
        w1Var2 = w1Var;
        if ((i8 & 384) == 256) {
            z13 = true;
        } else {
            z13 = false;
        }
        z14 = zChanged1112 | z13;
        objN = mVar2.N();
        if (z14) {
            a aVar1111111111116 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
            mVar2.G(aVar1111111111116);
            objN = aVar1111111111116;
        } else {
            a aVar1111111111117 = new a(lazyListState, z7, s2Var, z5, function0, mVar3, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
            mVar2.G(aVar1111111111117);
            objN = aVar1111111111117;
        }
        p005k0.g0 g0Var1111114 = (p005k0.g0) objN;
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return g0Var1111114;
    }
}
