package h0;

import android.os.Trace;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState;
import androidx.compose.foundation.w2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.g1;
import com.baidu.location.LocationConst;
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
import p002c0.j1;
import p006j0.n1;
import p006j0.w1;
import p008k1.d3;
import p008k1.k2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a¤\u0001\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0017\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0018¢\u0006\u0002\b\u001bH\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0087\u0001\u0010)\u001a\u00020(2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\b\u0010'\u001a\u0004\u0018\u00010&H\u0003¢\u0006\u0004\b)\u0010*\u001a)\u00101\u001a\u00020\u001a*\u00020+2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102¨\u00063"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/lazy/LazyListState;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Landroidx/compose/foundation/layout/r2;", "contentPadding", "", "reverseLayout", "isVertical", "Lc0/w0;", "flingBehavior", "userScrollEnabled", "Landroidx/compose/foundation/OverscrollEffect;", "overscrollEffect", "", "beyondBoundsItemCount", "Ly1/e$b;", "horizontalAlignment", "Landroidx/compose/foundation/layout/i$m;", "verticalArrangement", "Ly1/e$c;", "verticalAlignment", "Landroidx/compose/foundation/layout/i$e;", "horizontalArrangement", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/LazyListScope;", "", "Lkotlin/ExtensionFunctionType;", "content", "b", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/r2;ZZLc0/w0;ZLandroidx/compose/foundation/OverscrollEffect;ILy1/e$b;Landroidx/compose/foundation/layout/i$m;Ly1/e$c;Landroidx/compose/foundation/layout/i$e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "Lkotlin/Function0;", "Lh0/t;", "itemProviderLambda", "Lkotlinx/coroutines/p0;", "coroutineScope", "Landroidx/compose/ui/graphics/v0;", "graphicsContext", "Lj0/w1;", "stickyItemsPlacement", "Lj0/g0;", "f", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/r2;ZZILy1/e$b;Ly1/e$c;Landroidx/compose/foundation/layout/i$e;Landroidx/compose/foundation/layout/i$m;Lkotlinx/coroutines/p0;Landroidx/compose/ui/graphics/v0;Lj0/w1;Landroidx/compose/runtime/Composer;II)Lj0/g0;", "Landroidx/compose/foundation/lazy/layout/a;", "", "Lh0/k0;", "visibleItemsList", "Lh0/l0;", "measuredItemProvider", "e", "(Landroidx/compose/foundation/lazy/layout/a;Ljava/util/List;Lh0/l0;)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyList.kt\nandroidx/compose/foundation/lazy/LazyListKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n*L\n1#1,424:1\n607#2:425\n604#2,6:426\n1282#3,3:432\n1285#3,3:436\n1282#3,6:441\n605#4:435\n75#5:439\n75#5:440\n27#6,5:447\n*S KotlinDebug\n*F\n+ 1 LazyList.kt\nandroidx/compose/foundation/lazy/LazyListKt\n*L\n90#1:425\n90#1:426,6\n90#1:432,3\n90#1:436,3\n189#1:441,6\n90#1:435\n91#1:439\n92#1:440\n405#1:447,5\n*E\n"})
public final class b0 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyList.kt\nandroidx/compose/foundation/lazy/LazyListKt$rememberLazyListMeasurePolicy$1$1\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,424:1\n109#2,5:425\n109#2,5:430\n32#3:435\n32#3:437\n80#4:436\n80#4:438\n604#5,7:439\n*S KotlinDebug\n*F\n+ 1 LazyList.kt\nandroidx/compose/foundation/lazy/LazyListKt$rememberLazyListMeasurePolicy$1$1\n*L\n253#1:425,5\n258#1:430,5\n276#1:435\n283#1:437\n276#1:436\n283#1:438\n330#1:439,7\n*E\n"})
    static final class a implements p006j0.g0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ LazyListState f15922a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f15923b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ r2 f15924c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f15925d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0<t> f15926e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.i.m f15927f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.i.e f15928g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f15929h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.p0 f15930i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.v0 f15931j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ w1 f15932k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ y1.e.b f15933l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ y1.e.c f15934m;

        /* JADX INFO: renamed from: h0.b0$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J?\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"h0/b0$a$a", "Lh0/l0;", "", "index", "", "key", "contentType", "", "Landroidx/compose/ui/layout/v;", "placeables", "Lu3/b;", "constraints", "Lh0/k0;", "c", "(ILjava/lang/Object;Ljava/lang/Object;Ljava/util/List;J)Lh0/k0;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class C0211a extends l0 {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ boolean f15935e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ p006j0.h0 f15936f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ int f15937g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ int f15938h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ y1.e.b f15939i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ y1.e.c f15940j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ boolean f15941k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ int f15942l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ int f15943m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            final /* synthetic */ long f15944n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            final /* synthetic */ LazyListState f15945o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0211a(long j6, boolean z6, t tVar, p006j0.h0 h0Var, int i6, int i7, y1.e.b bVar, y1.e.c cVar, boolean z7, int i8, int i9, long j7, LazyListState lazyListState) {
                super(j6, z6, tVar, h0Var, null);
                this.f15935e = z6;
                this.f15936f = h0Var;
                this.f15937g = i6;
                this.f15938h = i7;
                this.f15939i = bVar;
                this.f15940j = cVar;
                this.f15941k = z7;
                this.f15942l = i8;
                this.f15943m = i9;
                this.f15944n = j7;
                this.f15945o = lazyListState;
            }

            @Override // h0.l0
            public k0 c(int index, Object key, Object contentType, List<? extends androidx.compose.ui.layout.v> placeables, long constraints) {
                return new k0(index, placeables, this.f15935e, this.f15939i, this.f15940j, this.f15936f.getLayoutDirection(), this.f15941k, this.f15942l, this.f15943m, index == this.f15937g + (-1) ? 0 : this.f15938h, this.f15944n, key, contentType, this.f15945o.getItemAnimator$foundation_release(), constraints, null);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(LazyListState lazyListState, boolean z6, r2 r2Var, boolean z7, Function0<? extends t> function0, androidx.compose.foundation.layout.i.m mVar, androidx.compose.foundation.layout.i.e eVar, int i6, kotlinx.coroutines.p0 p0Var, androidx.compose.ui.graphics.v0 v0Var, w1 w1Var, y1.e.b bVar, y1.e.c cVar) {
            this.f15922a = lazyListState;
            this.f15923b = z6;
            this.f15924c = r2Var;
            this.f15925d = z7;
            this.f15926e = function0;
            this.f15927f = mVar;
            this.f15928g = eVar;
            this.f15929h = i6;
            this.f15930i = p0Var;
            this.f15931j = v0Var;
            this.f15932k = w1Var;
            this.f15933l = bVar;
            this.f15934m = cVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final u2.e0 c(p006j0.h0 h0Var, long j6, int i6, int i7, int i8, int i9, Function1 function1) {
            return h0Var.E1(u3.c.g(j6, i8 + i6), u3.c.f(j6, i9 + i7), MapsKt.emptyMap(), function1);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // p006j0.g0
        public final u2.e0 a(final p006j0.h0 h0Var, final long j6) throws KotlinNothingValueException {
            int i6;
            float spacing;
            long jD;
            n1.a(this.f15922a.m8getMeasurementScopeInvalidatorzYiylxw$foundation_release());
            boolean z6 = this.f15922a.getHasLookaheadOccurred() || h0Var.i1();
            androidx.compose.foundation.x.a(j6, this.f15923b ? j1.Vertical : j1.Horizontal);
            int iO1 = this.f15923b ? h0Var.o1(this.f15924c.c(h0Var.getLayoutDirection())) : h0Var.o1(o2.k(this.f15924c, h0Var.getLayoutDirection()));
            int iO2 = this.f15923b ? h0Var.o1(this.f15924c.b(h0Var.getLayoutDirection())) : h0Var.o1(o2.j(this.f15924c, h0Var.getLayoutDirection()));
            int iO3 = h0Var.o1(this.f15924c.getTop());
            int iO4 = h0Var.o1(this.f15924c.getBottom());
            final int i7 = iO3 + iO4;
            final int i8 = iO1 + iO2;
            boolean z7 = this.f15923b;
            int i9 = z7 ? i7 : i8;
            if (z7 && !this.f15925d) {
                i6 = iO3;
            } else if (z7 && this.f15925d) {
                i6 = iO4;
            } else {
                i6 = (z7 || this.f15925d) ? iO2 : iO1;
            }
            int i10 = i9 - i6;
            long jI = u3.c.i(j6, -i8, -i7);
            t tVar = (t) this.f15926e.invoke();
            tVar.getItemScope().e(u3.b.l(jI), u3.b.k(jI));
            if (this.f15923b) {
                androidx.compose.foundation.layout.i.m mVar = this.f15927f;
                if (mVar == null) {
                    f0.e.b("null verticalArrangement when isVertical == true");
                    throw new KotlinNothingValueException();
                }
                spacing = mVar.getSpacing();
            } else {
                androidx.compose.foundation.layout.i.e eVar = this.f15928g;
                if (eVar == null) {
                    f0.e.b("null horizontalAlignment when isVertical == false");
                    throw new KotlinNothingValueException();
                }
                spacing = eVar.getSpacing();
            }
            int iO5 = h0Var.o1(spacing);
            int itemCount = tVar.getItemCount();
            int iK = this.f15923b ? u3.b.k(j6) - i7 : u3.b.l(j6) - i8;
            if (!this.f15925d || iK > 0) {
                jD = u3.n.d((((long) iO3) & 4294967295L) | (((long) iO1) << 32));
            } else {
                boolean z8 = this.f15923b;
                if (!z8) {
                    iO1 += iK;
                }
                if (z8) {
                    iO3 += iK;
                }
                jD = u3.n.d((((long) iO3) & 4294967295L) | (((long) iO1) << 32));
            }
            C0211a c0211a = new C0211a(jI, this.f15923b, tVar, h0Var, itemCount, iO5, this.f15933l, this.f15934m, this.f15925d, i6, i10, jD, this.f15922a);
            androidx.compose.runtime.snapshots.g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
            LazyListState lazyListState = this.f15922a;
            androidx.compose.runtime.snapshots.g gVarD = companion.d();
            Function1<Object, Unit> function1G = gVarD != null ? gVarD.g() : null;
            androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
            try {
                int iUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release = lazyListState.updateScrollPositionIfTheFirstItemWasMoved$foundation_release(tVar, lazyListState.getFirstVisibleItemIndex());
                int firstVisibleItemScrollOffset = lazyListState.getFirstVisibleItemScrollOffset();
                Unit unit = Unit.INSTANCE;
                companion.l(gVarD, gVarE, function1G);
                j0 j0VarI = i0.i(itemCount, c0211a, iK, i6, i10, iO5, iUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release, firstVisibleItemScrollOffset, (h0Var.i1() || !z6) ? this.f15922a.getScrollToBeConsumed() : this.f15922a.getScrollDeltaBetweenPasses$foundation_release(), jI, this.f15923b, this.f15927f, this.f15928g, this.f15925d, h0Var, this.f15922a.getItemAnimator$foundation_release(), this.f15929h, p006j0.o.a(tVar, this.f15922a.getPinnedItems(), this.f15922a.getBeyondBoundsInfo()), z6, h0Var.i1(), this.f15922a.getApproachLayoutInfo(), this.f15930i, this.f15922a.m9getPlacementScopeInvalidatorzYiylxw$foundation_release(), this.f15931j, this.f15932k, new Function3() { // from class: h0.a0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return b0.a.c(h0Var, j6, i8, i7, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), (Function1) obj3);
                    }
                });
                LazyListState.applyMeasureResult$foundation_release$default(this.f15922a, j0VarI, h0Var.i1(), false, 4, null);
                Object prefetchStrategy = this.f15922a.getPrefetchStrategy();
                androidx.compose.foundation.lazy.layout.a aVar = prefetchStrategy instanceof androidx.compose.foundation.lazy.layout.a ? (androidx.compose.foundation.lazy.layout.a) prefetchStrategy : null;
                if (aVar != null) {
                    b0.e(aVar, j0VarI.h(), c0211a);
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
  0x01eb: PHI (r8v7 y1.e$b) = (r8v2 y1.e$b), (r8v8 y1.e$b) binds: [B:182:0x0214, B:167:0x01e4] A[DONT_GENERATE, DONT_INLINE]
  0x01eb: PHI (r9v12 y1.e$c) = (r9v6 y1.e$c), (r9v13 y1.e$c) binds: [B:182:0x0214, B:167:0x01e4] A[DONT_GENERATE, DONT_INLINE]
  0x01eb: PHI (r11v21 androidx.compose.foundation.layout.i$m) = (r11v16 androidx.compose.foundation.layout.i$m), (r11v22 androidx.compose.foundation.layout.i$m) binds: [B:182:0x0214, B:167:0x01e4] A[DONT_GENERATE, DONT_INLINE]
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
    public static final void b(final Modifier modifier, final LazyListState lazyListState, final r2 r2Var, final boolean z6, final boolean z7, final p002c0.w0 w0Var, final boolean z8, final OverscrollEffect overscrollEffect, int i6, y1.e.b bVar, androidx.compose.foundation.layout.i.m mVar, y1.e.c cVar, androidx.compose.foundation.layout.i.e eVar, final Function1<? super LazyListScope, Unit> function1, Composer composer, final int i7, final int i8, final int i9) {
        int i10;
        r2 r2Var2;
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
        boolean z9;
        final y1.e.b bVar2;
        final androidx.compose.foundation.layout.i.m mVar2;
        final y1.e.c cVar2;
        final androidx.compose.foundation.layout.i.e eVar2;
        final int i26;
        d3 d3VarF;
        y1.e.b bVar3;
        androidx.compose.foundation.layout.i.m mVar3;
        y1.e.c cVar3;
        y1.e.b bVar4;
        androidx.compose.foundation.layout.i.m mVar4;
        int i27;
        y1.e.c cVar4;
        androidx.compose.foundation.layout.i.e eVar3;
        int i28;
        Object objO;
        w1 w1VarA;
        int i29;
        int i30;
        j1 j1Var;
        j1 j1Var2;
        Modifier modifierB;
        Composer composerD = composer.D(924924659);
        if ((i9 & 1) != 0) {
            i10 = i7 | 6;
        } else if ((i7 & 6) == 0) {
            i10 = (composerD.changed(modifier) ? 4 : 2) | i7;
        } else {
            i10 = i7;
        }
        if ((i9 & 2) != 0) {
            i10 |= 48;
        } else if ((i7 & 48) == 0) {
            i10 |= composerD.changed(lazyListState) ? 32 : 16;
        }
        if ((i9 & 4) == 0) {
            if ((i7 & 384) == 0) {
                r2Var2 = r2Var;
                i10 |= composerD.changed(r2Var2) ? 256 : 128;
            }
            if ((i9 & 8) != 0) {
                i10 |= 3072;
            } else if ((i7 & 3072) == 0) {
                if (composerD.w(z6)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i10 |= i11;
            }
            if ((i9 & 16) != 0) {
                i10 |= 24576;
            } else if ((i7 & 24576) == 0) {
                if (composerD.w(z7)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i10 |= i12;
            }
            if ((i9 & 32) != 0) {
                if ((i7 & 196608) == 0) {
                    if (composerD.changed(w0Var)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i10 |= i13;
                }
                if ((i9 & 64) != 0) {
                    i10 |= 1572864;
                } else if ((i7 & 1572864) == 0) {
                    if (composerD.w(z8)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i10 |= i14;
                }
                if ((i9 & 128) != 0) {
                    if ((i7 & 12582912) == 0) {
                        if (composerD.changed(overscrollEffect)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i10 |= i15;
                    }
                    if ((i7 & 100663296) == 0) {
                        if ((i9 & 256) == 0) {
                            iA = i6;
                            int i31 = composerD.z(iA) ? 67108864 : 33554432;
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
                        if (composerD.changed(bVar)) {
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
                        if (composerD.changed(mVar)) {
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
                        i19 |= composerD.changed(cVar) ? 32 : 16;
                    }
                    i22 = i19;
                    i23 = i9 & 4096;
                    if (i23 != 0) {
                        i25 = i22 | 384;
                    } else {
                        i24 = i22;
                        if ((i8 & 384) != 0) {
                            i24 |= composerD.changed(eVar) ? 256 : 128;
                        }
                        i25 = i24;
                    }
                    if ((i9 & 8192) != 0) {
                        i25 |= 3072;
                    } else if ((i8 & 3072) == 0) {
                        i25 |= composerD.R(function1) ? 2048 : 1024;
                    }
                    if ((306783379 & i10) == 306783378 || (i25 & 1171) != 1170) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (composerD.g(z9, i10 & 1)) {
                        composerD.S();
                        if ((i7 & 1) != 0 || composerD.s()) {
                            if ((i9 & 256) != 0) {
                                i10 &= -234881025;
                                iA = b1.a(composerD, 0);
                            }
                            if (i16 != 0) {
                                bVar3 = null;
                            } else {
                                bVar3 = bVar;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            if (i21 != 0) {
                                cVar3 = null;
                            } else {
                                cVar3 = cVar;
                            }
                            bVar4 = bVar3;
                            mVar4 = mVar3;
                            i27 = i10;
                            cVar4 = cVar3;
                            if (i23 != 0) {
                                eVar3 = null;
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(924924659, i27, i25, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:85)");
                            }
                            i28 = (i27 >> 3) & 14;
                            Function0<t> function0C = y.c(lazyListState, function1, composerD, i28 | ((i25 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
                            int i32 = i27 >> 9;
                            int i33 = i25;
                            LazyLayoutSemanticState lazyLayoutSemanticStateA = u0.a(lazyListState, z7, composerD, i28 | (i32 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                                composerD.I(objO);
                            }
                            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) objO;
                            androidx.compose.ui.graphics.v0 v0Var = (androidx.compose.ui.graphics.v0) composerD.p(g1.i());
                            if (((Boolean) composerD.p(g1.o())).booleanValue()) {
                                w1VarA = null;
                            } else {
                                w1VarA = w1.INSTANCE.a();
                            }
                            int i34 = i33 << 18;
                            int i35 = (i27 & 65520) | (i32 & 458752) | (i32 & 3670016) | (i34 & 29360128) | (i34 & 234881024) | ((i33 << 27) & 1879048192);
                            i29 = iA;
                            w1 w1Var = w1VarA;
                            i30 = i27;
                            p006j0.g0 g0VarF = f(function0C, lazyListState, r2Var2, z6, z7, i29, bVar4, cVar4, eVar3, mVar4, p0Var, v0Var, w1Var, composerD, i35, 0);
                            y1.e.b bVar5 = bVar4;
                            y1.e.c cVar5 = cVar4;
                            androidx.compose.foundation.layout.i.e eVar4 = eVar3;
                            androidx.compose.foundation.layout.i.m mVar5 = mVar4;
                            if (z7) {
                                j1Var = j1.Vertical;
                            } else {
                                j1Var = j1.Horizontal;
                            }
                            j1Var2 = j1Var;
                            if (z8) {
                                composerD.v(-2077085864);
                                modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, j.a(lazyListState, i29, composerD, i28 | ((i30 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), lazyListState.getBeyondBoundsInfo(), z6, j1Var2);
                                composerD.t();
                            } else {
                                composerD.v(-2076657041);
                                composerD.t();
                                modifierB = Modifier.INSTANCE;
                            }
                            p006j0.Function0.b(function0C, w2.a(androidx.compose.foundation.lazy.layout.l.c(modifier.then(lazyListState.getRemeasurementModifier()).then(lazyListState.getAwaitLayoutModifier()), function0C, lazyLayoutSemanticStateA, j1Var2, z8, z6, composerD, ((i30 >> 6) & 57344) | ((i30 << 6) & 458752)).then(modifierB).then(lazyListState.getItemAnimator$foundation_release().getModifier()), lazyListState, j1Var2, z8, z6, w0Var, lazyListState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyListState.getPrefetchState(), g0VarF, composerD, 0, 0);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            i26 = i29;
                            bVar2 = bVar5;
                            cVar2 = cVar5;
                            eVar2 = eVar4;
                            mVar2 = mVar5;
                        } else {
                            composerD.r();
                            if ((i9 & 256) != 0) {
                                i10 &= -234881025;
                            }
                            bVar4 = bVar;
                            mVar4 = mVar;
                            cVar4 = cVar;
                            i27 = i10;
                        }
                        eVar3 = eVar;
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(924924659, i27, i25, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:85)");
                        }
                        i28 = (i27 >> 3) & 14;
                        Function0<t> function0C2 = y.c(lazyListState, function1, composerD, i28 | ((i25 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
                        int i36 = i27 >> 9;
                        int i37 = i25;
                        LazyLayoutSemanticState lazyLayoutSemanticStateA2 = u0.a(lazyListState, z7, composerD, i28 | (i36 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                            composerD.I(objO);
                        }
                        kotlinx.coroutines.p0 p0Var2 = (kotlinx.coroutines.p0) objO;
                        androidx.compose.ui.graphics.v0 v0Var2 = (androidx.compose.ui.graphics.v0) composerD.p(g1.i());
                        if (((Boolean) composerD.p(g1.o())).booleanValue()) {
                            w1VarA = w1.INSTANCE.a();
                        } else {
                            w1VarA = null;
                        }
                        int i38 = i37 << 18;
                        int i39 = (i27 & 65520) | (i36 & 458752) | (i36 & 3670016) | (i38 & 29360128) | (i38 & 234881024) | ((i37 << 27) & 1879048192);
                        i29 = iA;
                        w1 w1Var2 = w1VarA;
                        i30 = i27;
                        p006j0.g0 g0VarF2 = f(function0C2, lazyListState, r2Var2, z6, z7, i29, bVar4, cVar4, eVar3, mVar4, p0Var2, v0Var2, w1Var2, composerD, i39, 0);
                        y1.e.b bVar6 = bVar4;
                        y1.e.c cVar6 = cVar4;
                        androidx.compose.foundation.layout.i.e eVar5 = eVar3;
                        androidx.compose.foundation.layout.i.m mVar6 = mVar4;
                        if (z7) {
                            j1Var = j1.Vertical;
                        } else {
                            j1Var = j1.Horizontal;
                        }
                        j1Var2 = j1Var;
                        if (z8) {
                            composerD.v(-2077085864);
                            modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, j.a(lazyListState, i29, composerD, i28 | ((i30 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), lazyListState.getBeyondBoundsInfo(), z6, j1Var2);
                            composerD.t();
                        } else {
                            composerD.v(-2076657041);
                            composerD.t();
                            modifierB = Modifier.INSTANCE;
                        }
                        p006j0.Function0.b(function0C2, w2.a(androidx.compose.foundation.lazy.layout.l.c(modifier.then(lazyListState.getRemeasurementModifier()).then(lazyListState.getAwaitLayoutModifier()), function0C2, lazyLayoutSemanticStateA2, j1Var2, z8, z6, composerD, ((i30 >> 6) & 57344) | ((i30 << 6) & 458752)).then(modifierB).then(lazyListState.getItemAnimator$foundation_release().getModifier()), lazyListState, j1Var2, z8, z6, w0Var, lazyListState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyListState.getPrefetchState(), g0VarF2, composerD, 0, 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        i26 = i29;
                        bVar2 = bVar6;
                        cVar2 = cVar6;
                        eVar2 = eVar5;
                        mVar2 = mVar6;
                    } else {
                        composerD.r();
                        bVar2 = bVar;
                        mVar2 = mVar;
                        cVar2 = cVar;
                        eVar2 = eVar;
                        i26 = iA;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: h0.z
                            public final Object invoke(Object obj, Object obj2) {
                                return b0.c(modifier, lazyListState, r2Var, z6, z7, w0Var, z8, overscrollEffect, i26, bVar2, mVar2, cVar2, eVar2, function1, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i10 |= 12582912;
                if ((i7 & 100663296) == 0) {
                    if ((i9 & 256) == 0) {
                        iA = i6;
                        if (composerD.z(iA)) {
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
                    if (composerD.changed(bVar)) {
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
                    if (composerD.changed(mVar)) {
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
                    i19 |= composerD.changed(cVar) ? 32 : 16;
                }
                i22 = i19;
                i23 = i9 & 4096;
                if (i23 != 0) {
                    i25 = i22 | 384;
                } else {
                    i24 = i22;
                    if ((i8 & 384) != 0) {
                        i24 |= composerD.changed(eVar) ? 256 : 128;
                    }
                    i25 = i24;
                }
                if ((i9 & 8192) != 0) {
                    i25 |= 3072;
                } else if ((i8 & 3072) == 0) {
                    i25 |= composerD.R(function1) ? 2048 : 1024;
                }
                if ((306783379 & i10) == 306783378) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (composerD.g(z9, i10 & 1)) {
                    composerD.S();
                    if ((i7 & 1) != 0) {
                        if ((i9 & 256) != 0) {
                            i10 &= -234881025;
                            iA = b1.a(composerD, 0);
                        }
                        if (i16 != 0) {
                            bVar3 = null;
                        } else {
                            bVar3 = bVar;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if (i21 != 0) {
                            cVar3 = null;
                        } else {
                            cVar3 = cVar;
                        }
                        bVar4 = bVar3;
                        mVar4 = mVar3;
                        i27 = i10;
                        cVar4 = cVar3;
                        if (i23 != 0) {
                            eVar3 = null;
                        } else {
                            eVar3 = eVar;
                        }
                    } else {
                        if ((i9 & 256) != 0) {
                            i10 &= -234881025;
                            iA = b1.a(composerD, 0);
                        }
                        if (i16 != 0) {
                            bVar3 = null;
                        } else {
                            bVar3 = bVar;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if (i21 != 0) {
                            cVar3 = null;
                        } else {
                            cVar3 = cVar;
                        }
                        bVar4 = bVar3;
                        mVar4 = mVar3;
                        i27 = i10;
                        cVar4 = cVar3;
                        if (i23 != 0) {
                            eVar3 = null;
                        } else {
                            eVar3 = eVar;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(924924659, i27, i25, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:85)");
                    }
                    i28 = (i27 >> 3) & 14;
                    Function0<t> function0C3 = y.c(lazyListState, function1, composerD, i28 | ((i25 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
                    int i310 = i27 >> 9;
                    int i311 = i25;
                    LazyLayoutSemanticState lazyLayoutSemanticStateA3 = u0.a(lazyListState, z7, composerD, i28 | (i310 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO);
                    }
                    kotlinx.coroutines.p0 p0Var3 = (kotlinx.coroutines.p0) objO;
                    androidx.compose.ui.graphics.v0 v0Var3 = (androidx.compose.ui.graphics.v0) composerD.p(g1.i());
                    if (((Boolean) composerD.p(g1.o())).booleanValue()) {
                        w1VarA = w1.INSTANCE.a();
                    } else {
                        w1VarA = null;
                    }
                    int i312 = i311 << 18;
                    int i313 = (i27 & 65520) | (i310 & 458752) | (i310 & 3670016) | (i312 & 29360128) | (i312 & 234881024) | ((i311 << 27) & 1879048192);
                    i29 = iA;
                    w1 w1Var3 = w1VarA;
                    i30 = i27;
                    p006j0.g0 g0VarF3 = f(function0C3, lazyListState, r2Var2, z6, z7, i29, bVar4, cVar4, eVar3, mVar4, p0Var3, v0Var3, w1Var3, composerD, i313, 0);
                    y1.e.b bVar7 = bVar4;
                    y1.e.c cVar7 = cVar4;
                    androidx.compose.foundation.layout.i.e eVar6 = eVar3;
                    androidx.compose.foundation.layout.i.m mVar7 = mVar4;
                    if (z7) {
                        j1Var = j1.Vertical;
                    } else {
                        j1Var = j1.Horizontal;
                    }
                    j1Var2 = j1Var;
                    if (z8) {
                        composerD.v(-2077085864);
                        modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, j.a(lazyListState, i29, composerD, i28 | ((i30 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), lazyListState.getBeyondBoundsInfo(), z6, j1Var2);
                        composerD.t();
                    } else {
                        composerD.v(-2076657041);
                        composerD.t();
                        modifierB = Modifier.INSTANCE;
                    }
                    p006j0.Function0.b(function0C3, w2.a(androidx.compose.foundation.lazy.layout.l.c(modifier.then(lazyListState.getRemeasurementModifier()).then(lazyListState.getAwaitLayoutModifier()), function0C3, lazyLayoutSemanticStateA3, j1Var2, z8, z6, composerD, ((i30 >> 6) & 57344) | ((i30 << 6) & 458752)).then(modifierB).then(lazyListState.getItemAnimator$foundation_release().getModifier()), lazyListState, j1Var2, z8, z6, w0Var, lazyListState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyListState.getPrefetchState(), g0VarF3, composerD, 0, 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    i26 = i29;
                    bVar2 = bVar7;
                    cVar2 = cVar7;
                    eVar2 = eVar6;
                    mVar2 = mVar7;
                } else {
                    composerD.r();
                    bVar2 = bVar;
                    mVar2 = mVar;
                    cVar2 = cVar;
                    eVar2 = eVar;
                    i26 = iA;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: h0.z
                        public final Object invoke(Object obj, Object obj2) {
                            return b0.c(modifier, lazyListState, r2Var, z6, z7, w0Var, z8, overscrollEffect, i26, bVar2, mVar2, cVar2, eVar2, function1, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i10 |= 196608;
            if ((i9 & 64) != 0) {
                i10 |= 1572864;
            } else if ((i7 & 1572864) == 0) {
                if (composerD.w(z8)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i10 |= i14;
            }
            if ((i9 & 128) != 0) {
                if ((i7 & 12582912) == 0) {
                    if (composerD.changed(overscrollEffect)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i10 |= i15;
                }
                if ((i7 & 100663296) == 0) {
                    if ((i9 & 256) == 0) {
                        iA = i6;
                        if (composerD.z(iA)) {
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
                    if (composerD.changed(bVar)) {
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
                    if (composerD.changed(mVar)) {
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
                    i19 |= composerD.changed(cVar) ? 32 : 16;
                }
                i22 = i19;
                i23 = i9 & 4096;
                if (i23 != 0) {
                    i25 = i22 | 384;
                } else {
                    i24 = i22;
                    if ((i8 & 384) != 0) {
                        i24 |= composerD.changed(eVar) ? 256 : 128;
                    }
                    i25 = i24;
                }
                if ((i9 & 8192) != 0) {
                    i25 |= 3072;
                } else if ((i8 & 3072) == 0) {
                    i25 |= composerD.R(function1) ? 2048 : 1024;
                }
                if ((306783379 & i10) == 306783378) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (composerD.g(z9, i10 & 1)) {
                    composerD.S();
                    if ((i7 & 1) != 0) {
                        if ((i9 & 256) != 0) {
                            i10 &= -234881025;
                            iA = b1.a(composerD, 0);
                        }
                        if (i16 != 0) {
                            bVar3 = null;
                        } else {
                            bVar3 = bVar;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if (i21 != 0) {
                            cVar3 = null;
                        } else {
                            cVar3 = cVar;
                        }
                        bVar4 = bVar3;
                        mVar4 = mVar3;
                        i27 = i10;
                        cVar4 = cVar3;
                        if (i23 != 0) {
                            eVar3 = null;
                        } else {
                            eVar3 = eVar;
                        }
                    } else {
                        if ((i9 & 256) != 0) {
                            i10 &= -234881025;
                            iA = b1.a(composerD, 0);
                        }
                        if (i16 != 0) {
                            bVar3 = null;
                        } else {
                            bVar3 = bVar;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if (i21 != 0) {
                            cVar3 = null;
                        } else {
                            cVar3 = cVar;
                        }
                        bVar4 = bVar3;
                        mVar4 = mVar3;
                        i27 = i10;
                        cVar4 = cVar3;
                        if (i23 != 0) {
                            eVar3 = null;
                        } else {
                            eVar3 = eVar;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(924924659, i27, i25, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:85)");
                    }
                    i28 = (i27 >> 3) & 14;
                    Function0<t> function0C4 = y.c(lazyListState, function1, composerD, i28 | ((i25 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
                    int i314 = i27 >> 9;
                    int i315 = i25;
                    LazyLayoutSemanticState lazyLayoutSemanticStateA4 = u0.a(lazyListState, z7, composerD, i28 | (i314 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO);
                    }
                    kotlinx.coroutines.p0 p0Var4 = (kotlinx.coroutines.p0) objO;
                    androidx.compose.ui.graphics.v0 v0Var4 = (androidx.compose.ui.graphics.v0) composerD.p(g1.i());
                    if (((Boolean) composerD.p(g1.o())).booleanValue()) {
                        w1VarA = w1.INSTANCE.a();
                    } else {
                        w1VarA = null;
                    }
                    int i316 = i315 << 18;
                    int i317 = (i27 & 65520) | (i314 & 458752) | (i314 & 3670016) | (i316 & 29360128) | (i316 & 234881024) | ((i315 << 27) & 1879048192);
                    i29 = iA;
                    w1 w1Var4 = w1VarA;
                    i30 = i27;
                    p006j0.g0 g0VarF4 = f(function0C4, lazyListState, r2Var2, z6, z7, i29, bVar4, cVar4, eVar3, mVar4, p0Var4, v0Var4, w1Var4, composerD, i317, 0);
                    y1.e.b bVar8 = bVar4;
                    y1.e.c cVar8 = cVar4;
                    androidx.compose.foundation.layout.i.e eVar7 = eVar3;
                    androidx.compose.foundation.layout.i.m mVar8 = mVar4;
                    if (z7) {
                        j1Var = j1.Vertical;
                    } else {
                        j1Var = j1.Horizontal;
                    }
                    j1Var2 = j1Var;
                    if (z8) {
                        composerD.v(-2077085864);
                        modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, j.a(lazyListState, i29, composerD, i28 | ((i30 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), lazyListState.getBeyondBoundsInfo(), z6, j1Var2);
                        composerD.t();
                    } else {
                        composerD.v(-2076657041);
                        composerD.t();
                        modifierB = Modifier.INSTANCE;
                    }
                    p006j0.Function0.b(function0C4, w2.a(androidx.compose.foundation.lazy.layout.l.c(modifier.then(lazyListState.getRemeasurementModifier()).then(lazyListState.getAwaitLayoutModifier()), function0C4, lazyLayoutSemanticStateA4, j1Var2, z8, z6, composerD, ((i30 >> 6) & 57344) | ((i30 << 6) & 458752)).then(modifierB).then(lazyListState.getItemAnimator$foundation_release().getModifier()), lazyListState, j1Var2, z8, z6, w0Var, lazyListState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyListState.getPrefetchState(), g0VarF4, composerD, 0, 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    i26 = i29;
                    bVar2 = bVar8;
                    cVar2 = cVar8;
                    eVar2 = eVar7;
                    mVar2 = mVar8;
                } else {
                    composerD.r();
                    bVar2 = bVar;
                    mVar2 = mVar;
                    cVar2 = cVar;
                    eVar2 = eVar;
                    i26 = iA;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: h0.z
                        public final Object invoke(Object obj, Object obj2) {
                            return b0.c(modifier, lazyListState, r2Var, z6, z7, w0Var, z8, overscrollEffect, i26, bVar2, mVar2, cVar2, eVar2, function1, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i10 |= 12582912;
            if ((i7 & 100663296) == 0) {
                if ((i9 & 256) == 0) {
                    iA = i6;
                    if (composerD.z(iA)) {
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
                if (composerD.changed(bVar)) {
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
                if (composerD.changed(mVar)) {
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
                i19 |= composerD.changed(cVar) ? 32 : 16;
            }
            i22 = i19;
            i23 = i9 & 4096;
            if (i23 != 0) {
                i25 = i22 | 384;
            } else {
                i24 = i22;
                if ((i8 & 384) != 0) {
                    i24 |= composerD.changed(eVar) ? 256 : 128;
                }
                i25 = i24;
            }
            if ((i9 & 8192) != 0) {
                i25 |= 3072;
            } else if ((i8 & 3072) == 0) {
                i25 |= composerD.R(function1) ? 2048 : 1024;
            }
            if ((306783379 & i10) == 306783378) {
                z9 = true;
            } else {
                z9 = true;
            }
            if (composerD.g(z9, i10 & 1)) {
                composerD.S();
                if ((i7 & 1) != 0) {
                    if ((i9 & 256) != 0) {
                        i10 &= -234881025;
                        iA = b1.a(composerD, 0);
                    }
                    if (i16 != 0) {
                        bVar3 = null;
                    } else {
                        bVar3 = bVar;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    if (i21 != 0) {
                        cVar3 = null;
                    } else {
                        cVar3 = cVar;
                    }
                    bVar4 = bVar3;
                    mVar4 = mVar3;
                    i27 = i10;
                    cVar4 = cVar3;
                    if (i23 != 0) {
                        eVar3 = null;
                    } else {
                        eVar3 = eVar;
                    }
                } else {
                    if ((i9 & 256) != 0) {
                        i10 &= -234881025;
                        iA = b1.a(composerD, 0);
                    }
                    if (i16 != 0) {
                        bVar3 = null;
                    } else {
                        bVar3 = bVar;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    if (i21 != 0) {
                        cVar3 = null;
                    } else {
                        cVar3 = cVar;
                    }
                    bVar4 = bVar3;
                    mVar4 = mVar3;
                    i27 = i10;
                    cVar4 = cVar3;
                    if (i23 != 0) {
                        eVar3 = null;
                    } else {
                        eVar3 = eVar;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(924924659, i27, i25, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:85)");
                }
                i28 = (i27 >> 3) & 14;
                Function0<t> function0C5 = y.c(lazyListState, function1, composerD, i28 | ((i25 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
                int i318 = i27 >> 9;
                int i319 = i25;
                LazyLayoutSemanticState lazyLayoutSemanticStateA5 = u0.a(lazyListState, z7, composerD, i28 | (i318 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                    composerD.I(objO);
                }
                kotlinx.coroutines.p0 p0Var5 = (kotlinx.coroutines.p0) objO;
                androidx.compose.ui.graphics.v0 v0Var5 = (androidx.compose.ui.graphics.v0) composerD.p(g1.i());
                if (((Boolean) composerD.p(g1.o())).booleanValue()) {
                    w1VarA = w1.INSTANCE.a();
                } else {
                    w1VarA = null;
                }
                int i3110 = i319 << 18;
                int i3111 = (i27 & 65520) | (i318 & 458752) | (i318 & 3670016) | (i3110 & 29360128) | (i3110 & 234881024) | ((i319 << 27) & 1879048192);
                i29 = iA;
                w1 w1Var5 = w1VarA;
                i30 = i27;
                p006j0.g0 g0VarF5 = f(function0C5, lazyListState, r2Var2, z6, z7, i29, bVar4, cVar4, eVar3, mVar4, p0Var5, v0Var5, w1Var5, composerD, i3111, 0);
                y1.e.b bVar9 = bVar4;
                y1.e.c cVar9 = cVar4;
                androidx.compose.foundation.layout.i.e eVar8 = eVar3;
                androidx.compose.foundation.layout.i.m mVar9 = mVar4;
                if (z7) {
                    j1Var = j1.Vertical;
                } else {
                    j1Var = j1.Horizontal;
                }
                j1Var2 = j1Var;
                if (z8) {
                    composerD.v(-2077085864);
                    modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, j.a(lazyListState, i29, composerD, i28 | ((i30 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), lazyListState.getBeyondBoundsInfo(), z6, j1Var2);
                    composerD.t();
                } else {
                    composerD.v(-2076657041);
                    composerD.t();
                    modifierB = Modifier.INSTANCE;
                }
                p006j0.Function0.b(function0C5, w2.a(androidx.compose.foundation.lazy.layout.l.c(modifier.then(lazyListState.getRemeasurementModifier()).then(lazyListState.getAwaitLayoutModifier()), function0C5, lazyLayoutSemanticStateA5, j1Var2, z8, z6, composerD, ((i30 >> 6) & 57344) | ((i30 << 6) & 458752)).then(modifierB).then(lazyListState.getItemAnimator$foundation_release().getModifier()), lazyListState, j1Var2, z8, z6, w0Var, lazyListState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyListState.getPrefetchState(), g0VarF5, composerD, 0, 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                i26 = i29;
                bVar2 = bVar9;
                cVar2 = cVar9;
                eVar2 = eVar8;
                mVar2 = mVar9;
            } else {
                composerD.r();
                bVar2 = bVar;
                mVar2 = mVar;
                cVar2 = cVar;
                eVar2 = eVar;
                i26 = iA;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: h0.z
                    public final Object invoke(Object obj, Object obj2) {
                        return b0.c(modifier, lazyListState, r2Var, z6, z7, w0Var, z8, overscrollEffect, i26, bVar2, mVar2, cVar2, eVar2, function1, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i10 |= 384;
        r2Var2 = r2Var;
        if ((i9 & 8) != 0) {
            i10 |= 3072;
        } else if ((i7 & 3072) == 0) {
            if (composerD.w(z6)) {
                i11 = 2048;
            } else {
                i11 = 1024;
            }
            i10 |= i11;
        }
        if ((i9 & 16) != 0) {
            i10 |= 24576;
        } else if ((i7 & 24576) == 0) {
            if (composerD.w(z7)) {
                i12 = 16384;
            } else {
                i12 = 8192;
            }
            i10 |= i12;
        }
        if ((i9 & 32) != 0) {
            if ((i7 & 196608) == 0) {
                if (composerD.changed(w0Var)) {
                    i13 = 131072;
                } else {
                    i13 = 65536;
                }
                i10 |= i13;
            }
            if ((i9 & 64) != 0) {
                i10 |= 1572864;
            } else if ((i7 & 1572864) == 0) {
                if (composerD.w(z8)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i10 |= i14;
            }
            if ((i9 & 128) != 0) {
                if ((i7 & 12582912) == 0) {
                    if (composerD.changed(overscrollEffect)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i10 |= i15;
                }
                if ((i7 & 100663296) == 0) {
                    if ((i9 & 256) == 0) {
                        iA = i6;
                        if (composerD.z(iA)) {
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
                    if (composerD.changed(bVar)) {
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
                    if (composerD.changed(mVar)) {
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
                    i19 |= composerD.changed(cVar) ? 32 : 16;
                }
                i22 = i19;
                i23 = i9 & 4096;
                if (i23 != 0) {
                    i25 = i22 | 384;
                } else {
                    i24 = i22;
                    if ((i8 & 384) != 0) {
                        i24 |= composerD.changed(eVar) ? 256 : 128;
                    }
                    i25 = i24;
                }
                if ((i9 & 8192) != 0) {
                    i25 |= 3072;
                } else if ((i8 & 3072) == 0) {
                    i25 |= composerD.R(function1) ? 2048 : 1024;
                }
                if ((306783379 & i10) == 306783378) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (composerD.g(z9, i10 & 1)) {
                    composerD.S();
                    if ((i7 & 1) != 0) {
                        if ((i9 & 256) != 0) {
                            i10 &= -234881025;
                            iA = b1.a(composerD, 0);
                        }
                        if (i16 != 0) {
                            bVar3 = null;
                        } else {
                            bVar3 = bVar;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if (i21 != 0) {
                            cVar3 = null;
                        } else {
                            cVar3 = cVar;
                        }
                        bVar4 = bVar3;
                        mVar4 = mVar3;
                        i27 = i10;
                        cVar4 = cVar3;
                        if (i23 != 0) {
                            eVar3 = null;
                        } else {
                            eVar3 = eVar;
                        }
                    } else {
                        if ((i9 & 256) != 0) {
                            i10 &= -234881025;
                            iA = b1.a(composerD, 0);
                        }
                        if (i16 != 0) {
                            bVar3 = null;
                        } else {
                            bVar3 = bVar;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if (i21 != 0) {
                            cVar3 = null;
                        } else {
                            cVar3 = cVar;
                        }
                        bVar4 = bVar3;
                        mVar4 = mVar3;
                        i27 = i10;
                        cVar4 = cVar3;
                        if (i23 != 0) {
                            eVar3 = null;
                        } else {
                            eVar3 = eVar;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(924924659, i27, i25, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:85)");
                    }
                    i28 = (i27 >> 3) & 14;
                    Function0<t> function0C6 = y.c(lazyListState, function1, composerD, i28 | ((i25 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
                    int i3112 = i27 >> 9;
                    int i3113 = i25;
                    LazyLayoutSemanticState lazyLayoutSemanticStateA6 = u0.a(lazyListState, z7, composerD, i28 | (i3112 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO);
                    }
                    kotlinx.coroutines.p0 p0Var6 = (kotlinx.coroutines.p0) objO;
                    androidx.compose.ui.graphics.v0 v0Var6 = (androidx.compose.ui.graphics.v0) composerD.p(g1.i());
                    if (((Boolean) composerD.p(g1.o())).booleanValue()) {
                        w1VarA = w1.INSTANCE.a();
                    } else {
                        w1VarA = null;
                    }
                    int i3114 = i3113 << 18;
                    int i3115 = (i27 & 65520) | (i3112 & 458752) | (i3112 & 3670016) | (i3114 & 29360128) | (i3114 & 234881024) | ((i3113 << 27) & 1879048192);
                    i29 = iA;
                    w1 w1Var6 = w1VarA;
                    i30 = i27;
                    p006j0.g0 g0VarF6 = f(function0C6, lazyListState, r2Var2, z6, z7, i29, bVar4, cVar4, eVar3, mVar4, p0Var6, v0Var6, w1Var6, composerD, i3115, 0);
                    y1.e.b bVar10 = bVar4;
                    y1.e.c cVar10 = cVar4;
                    androidx.compose.foundation.layout.i.e eVar9 = eVar3;
                    androidx.compose.foundation.layout.i.m mVar10 = mVar4;
                    if (z7) {
                        j1Var = j1.Vertical;
                    } else {
                        j1Var = j1.Horizontal;
                    }
                    j1Var2 = j1Var;
                    if (z8) {
                        composerD.v(-2077085864);
                        modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, j.a(lazyListState, i29, composerD, i28 | ((i30 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), lazyListState.getBeyondBoundsInfo(), z6, j1Var2);
                        composerD.t();
                    } else {
                        composerD.v(-2076657041);
                        composerD.t();
                        modifierB = Modifier.INSTANCE;
                    }
                    p006j0.Function0.b(function0C6, w2.a(androidx.compose.foundation.lazy.layout.l.c(modifier.then(lazyListState.getRemeasurementModifier()).then(lazyListState.getAwaitLayoutModifier()), function0C6, lazyLayoutSemanticStateA6, j1Var2, z8, z6, composerD, ((i30 >> 6) & 57344) | ((i30 << 6) & 458752)).then(modifierB).then(lazyListState.getItemAnimator$foundation_release().getModifier()), lazyListState, j1Var2, z8, z6, w0Var, lazyListState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyListState.getPrefetchState(), g0VarF6, composerD, 0, 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    i26 = i29;
                    bVar2 = bVar10;
                    cVar2 = cVar10;
                    eVar2 = eVar9;
                    mVar2 = mVar10;
                } else {
                    composerD.r();
                    bVar2 = bVar;
                    mVar2 = mVar;
                    cVar2 = cVar;
                    eVar2 = eVar;
                    i26 = iA;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: h0.z
                        public final Object invoke(Object obj, Object obj2) {
                            return b0.c(modifier, lazyListState, r2Var, z6, z7, w0Var, z8, overscrollEffect, i26, bVar2, mVar2, cVar2, eVar2, function1, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i10 |= 12582912;
            if ((i7 & 100663296) == 0) {
                if ((i9 & 256) == 0) {
                    iA = i6;
                    if (composerD.z(iA)) {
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
                if (composerD.changed(bVar)) {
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
                if (composerD.changed(mVar)) {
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
                i19 |= composerD.changed(cVar) ? 32 : 16;
            }
            i22 = i19;
            i23 = i9 & 4096;
            if (i23 != 0) {
                i25 = i22 | 384;
            } else {
                i24 = i22;
                if ((i8 & 384) != 0) {
                    i24 |= composerD.changed(eVar) ? 256 : 128;
                }
                i25 = i24;
            }
            if ((i9 & 8192) != 0) {
                i25 |= 3072;
            } else if ((i8 & 3072) == 0) {
                i25 |= composerD.R(function1) ? 2048 : 1024;
            }
            if ((306783379 & i10) == 306783378) {
                z9 = true;
            } else {
                z9 = true;
            }
            if (composerD.g(z9, i10 & 1)) {
                composerD.S();
                if ((i7 & 1) != 0) {
                    if ((i9 & 256) != 0) {
                        i10 &= -234881025;
                        iA = b1.a(composerD, 0);
                    }
                    if (i16 != 0) {
                        bVar3 = null;
                    } else {
                        bVar3 = bVar;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    if (i21 != 0) {
                        cVar3 = null;
                    } else {
                        cVar3 = cVar;
                    }
                    bVar4 = bVar3;
                    mVar4 = mVar3;
                    i27 = i10;
                    cVar4 = cVar3;
                    if (i23 != 0) {
                        eVar3 = null;
                    } else {
                        eVar3 = eVar;
                    }
                } else {
                    if ((i9 & 256) != 0) {
                        i10 &= -234881025;
                        iA = b1.a(composerD, 0);
                    }
                    if (i16 != 0) {
                        bVar3 = null;
                    } else {
                        bVar3 = bVar;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    if (i21 != 0) {
                        cVar3 = null;
                    } else {
                        cVar3 = cVar;
                    }
                    bVar4 = bVar3;
                    mVar4 = mVar3;
                    i27 = i10;
                    cVar4 = cVar3;
                    if (i23 != 0) {
                        eVar3 = null;
                    } else {
                        eVar3 = eVar;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(924924659, i27, i25, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:85)");
                }
                i28 = (i27 >> 3) & 14;
                Function0<t> function0C7 = y.c(lazyListState, function1, composerD, i28 | ((i25 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
                int i3116 = i27 >> 9;
                int i3117 = i25;
                LazyLayoutSemanticState lazyLayoutSemanticStateA7 = u0.a(lazyListState, z7, composerD, i28 | (i3116 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                    composerD.I(objO);
                }
                kotlinx.coroutines.p0 p0Var7 = (kotlinx.coroutines.p0) objO;
                androidx.compose.ui.graphics.v0 v0Var7 = (androidx.compose.ui.graphics.v0) composerD.p(g1.i());
                if (((Boolean) composerD.p(g1.o())).booleanValue()) {
                    w1VarA = w1.INSTANCE.a();
                } else {
                    w1VarA = null;
                }
                int i3118 = i3117 << 18;
                int i3119 = (i27 & 65520) | (i3116 & 458752) | (i3116 & 3670016) | (i3118 & 29360128) | (i3118 & 234881024) | ((i3117 << 27) & 1879048192);
                i29 = iA;
                w1 w1Var7 = w1VarA;
                i30 = i27;
                p006j0.g0 g0VarF7 = f(function0C7, lazyListState, r2Var2, z6, z7, i29, bVar4, cVar4, eVar3, mVar4, p0Var7, v0Var7, w1Var7, composerD, i3119, 0);
                y1.e.b bVar11 = bVar4;
                y1.e.c cVar11 = cVar4;
                androidx.compose.foundation.layout.i.e eVar10 = eVar3;
                androidx.compose.foundation.layout.i.m mVar11 = mVar4;
                if (z7) {
                    j1Var = j1.Vertical;
                } else {
                    j1Var = j1.Horizontal;
                }
                j1Var2 = j1Var;
                if (z8) {
                    composerD.v(-2077085864);
                    modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, j.a(lazyListState, i29, composerD, i28 | ((i30 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), lazyListState.getBeyondBoundsInfo(), z6, j1Var2);
                    composerD.t();
                } else {
                    composerD.v(-2076657041);
                    composerD.t();
                    modifierB = Modifier.INSTANCE;
                }
                p006j0.Function0.b(function0C7, w2.a(androidx.compose.foundation.lazy.layout.l.c(modifier.then(lazyListState.getRemeasurementModifier()).then(lazyListState.getAwaitLayoutModifier()), function0C7, lazyLayoutSemanticStateA7, j1Var2, z8, z6, composerD, ((i30 >> 6) & 57344) | ((i30 << 6) & 458752)).then(modifierB).then(lazyListState.getItemAnimator$foundation_release().getModifier()), lazyListState, j1Var2, z8, z6, w0Var, lazyListState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyListState.getPrefetchState(), g0VarF7, composerD, 0, 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                i26 = i29;
                bVar2 = bVar11;
                cVar2 = cVar11;
                eVar2 = eVar10;
                mVar2 = mVar11;
            } else {
                composerD.r();
                bVar2 = bVar;
                mVar2 = mVar;
                cVar2 = cVar;
                eVar2 = eVar;
                i26 = iA;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: h0.z
                    public final Object invoke(Object obj, Object obj2) {
                        return b0.c(modifier, lazyListState, r2Var, z6, z7, w0Var, z8, overscrollEffect, i26, bVar2, mVar2, cVar2, eVar2, function1, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i10 |= 196608;
        if ((i9 & 64) != 0) {
            i10 |= 1572864;
        } else if ((i7 & 1572864) == 0) {
            if (composerD.w(z8)) {
                i14 = 1048576;
            } else {
                i14 = 524288;
            }
            i10 |= i14;
        }
        if ((i9 & 128) != 0) {
            if ((i7 & 12582912) == 0) {
                if (composerD.changed(overscrollEffect)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i10 |= i15;
            }
            if ((i7 & 100663296) == 0) {
                if ((i9 & 256) == 0) {
                    iA = i6;
                    if (composerD.z(iA)) {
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
                if (composerD.changed(bVar)) {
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
                if (composerD.changed(mVar)) {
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
                i19 |= composerD.changed(cVar) ? 32 : 16;
            }
            i22 = i19;
            i23 = i9 & 4096;
            if (i23 != 0) {
                i25 = i22 | 384;
            } else {
                i24 = i22;
                if ((i8 & 384) != 0) {
                    i24 |= composerD.changed(eVar) ? 256 : 128;
                }
                i25 = i24;
            }
            if ((i9 & 8192) != 0) {
                i25 |= 3072;
            } else if ((i8 & 3072) == 0) {
                i25 |= composerD.R(function1) ? 2048 : 1024;
            }
            if ((306783379 & i10) == 306783378) {
                z9 = true;
            } else {
                z9 = true;
            }
            if (composerD.g(z9, i10 & 1)) {
                composerD.S();
                if ((i7 & 1) != 0) {
                    if ((i9 & 256) != 0) {
                        i10 &= -234881025;
                        iA = b1.a(composerD, 0);
                    }
                    if (i16 != 0) {
                        bVar3 = null;
                    } else {
                        bVar3 = bVar;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    if (i21 != 0) {
                        cVar3 = null;
                    } else {
                        cVar3 = cVar;
                    }
                    bVar4 = bVar3;
                    mVar4 = mVar3;
                    i27 = i10;
                    cVar4 = cVar3;
                    if (i23 != 0) {
                        eVar3 = null;
                    } else {
                        eVar3 = eVar;
                    }
                } else {
                    if ((i9 & 256) != 0) {
                        i10 &= -234881025;
                        iA = b1.a(composerD, 0);
                    }
                    if (i16 != 0) {
                        bVar3 = null;
                    } else {
                        bVar3 = bVar;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    if (i21 != 0) {
                        cVar3 = null;
                    } else {
                        cVar3 = cVar;
                    }
                    bVar4 = bVar3;
                    mVar4 = mVar3;
                    i27 = i10;
                    cVar4 = cVar3;
                    if (i23 != 0) {
                        eVar3 = null;
                    } else {
                        eVar3 = eVar;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(924924659, i27, i25, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:85)");
                }
                i28 = (i27 >> 3) & 14;
                Function0<t> function0C8 = y.c(lazyListState, function1, composerD, i28 | ((i25 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
                int i31110 = i27 >> 9;
                int i31111 = i25;
                LazyLayoutSemanticState lazyLayoutSemanticStateA8 = u0.a(lazyListState, z7, composerD, i28 | (i31110 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                    composerD.I(objO);
                }
                kotlinx.coroutines.p0 p0Var8 = (kotlinx.coroutines.p0) objO;
                androidx.compose.ui.graphics.v0 v0Var8 = (androidx.compose.ui.graphics.v0) composerD.p(g1.i());
                if (((Boolean) composerD.p(g1.o())).booleanValue()) {
                    w1VarA = w1.INSTANCE.a();
                } else {
                    w1VarA = null;
                }
                int i31112 = i31111 << 18;
                int i31113 = (i27 & 65520) | (i31110 & 458752) | (i31110 & 3670016) | (i31112 & 29360128) | (i31112 & 234881024) | ((i31111 << 27) & 1879048192);
                i29 = iA;
                w1 w1Var8 = w1VarA;
                i30 = i27;
                p006j0.g0 g0VarF8 = f(function0C8, lazyListState, r2Var2, z6, z7, i29, bVar4, cVar4, eVar3, mVar4, p0Var8, v0Var8, w1Var8, composerD, i31113, 0);
                y1.e.b bVar12 = bVar4;
                y1.e.c cVar12 = cVar4;
                androidx.compose.foundation.layout.i.e eVar11 = eVar3;
                androidx.compose.foundation.layout.i.m mVar12 = mVar4;
                if (z7) {
                    j1Var = j1.Vertical;
                } else {
                    j1Var = j1.Horizontal;
                }
                j1Var2 = j1Var;
                if (z8) {
                    composerD.v(-2077085864);
                    modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, j.a(lazyListState, i29, composerD, i28 | ((i30 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), lazyListState.getBeyondBoundsInfo(), z6, j1Var2);
                    composerD.t();
                } else {
                    composerD.v(-2076657041);
                    composerD.t();
                    modifierB = Modifier.INSTANCE;
                }
                p006j0.Function0.b(function0C8, w2.a(androidx.compose.foundation.lazy.layout.l.c(modifier.then(lazyListState.getRemeasurementModifier()).then(lazyListState.getAwaitLayoutModifier()), function0C8, lazyLayoutSemanticStateA8, j1Var2, z8, z6, composerD, ((i30 >> 6) & 57344) | ((i30 << 6) & 458752)).then(modifierB).then(lazyListState.getItemAnimator$foundation_release().getModifier()), lazyListState, j1Var2, z8, z6, w0Var, lazyListState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyListState.getPrefetchState(), g0VarF8, composerD, 0, 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                i26 = i29;
                bVar2 = bVar12;
                cVar2 = cVar12;
                eVar2 = eVar11;
                mVar2 = mVar12;
            } else {
                composerD.r();
                bVar2 = bVar;
                mVar2 = mVar;
                cVar2 = cVar;
                eVar2 = eVar;
                i26 = iA;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: h0.z
                    public final Object invoke(Object obj, Object obj2) {
                        return b0.c(modifier, lazyListState, r2Var, z6, z7, w0Var, z8, overscrollEffect, i26, bVar2, mVar2, cVar2, eVar2, function1, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i10 |= 12582912;
        if ((i7 & 100663296) == 0) {
            if ((i9 & 256) == 0) {
                iA = i6;
                if (composerD.z(iA)) {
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
            if (composerD.changed(bVar)) {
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
            if (composerD.changed(mVar)) {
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
            i19 |= composerD.changed(cVar) ? 32 : 16;
        }
        i22 = i19;
        i23 = i9 & 4096;
        if (i23 != 0) {
            i25 = i22 | 384;
        } else {
            i24 = i22;
            if ((i8 & 384) != 0) {
                i24 |= composerD.changed(eVar) ? 256 : 128;
            }
            i25 = i24;
        }
        if ((i9 & 8192) != 0) {
            i25 |= 3072;
        } else if ((i8 & 3072) == 0) {
            i25 |= composerD.R(function1) ? 2048 : 1024;
        }
        if ((306783379 & i10) == 306783378) {
            z9 = true;
        } else {
            z9 = true;
        }
        if (composerD.g(z9, i10 & 1)) {
            composerD.S();
            if ((i7 & 1) != 0) {
                if ((i9 & 256) != 0) {
                    i10 &= -234881025;
                    iA = b1.a(composerD, 0);
                }
                if (i16 != 0) {
                    bVar3 = null;
                } else {
                    bVar3 = bVar;
                }
                if (i18 != 0) {
                    mVar3 = null;
                } else {
                    mVar3 = mVar;
                }
                if (i21 != 0) {
                    cVar3 = null;
                } else {
                    cVar3 = cVar;
                }
                bVar4 = bVar3;
                mVar4 = mVar3;
                i27 = i10;
                cVar4 = cVar3;
                if (i23 != 0) {
                    eVar3 = null;
                } else {
                    eVar3 = eVar;
                }
            } else {
                if ((i9 & 256) != 0) {
                    i10 &= -234881025;
                    iA = b1.a(composerD, 0);
                }
                if (i16 != 0) {
                    bVar3 = null;
                } else {
                    bVar3 = bVar;
                }
                if (i18 != 0) {
                    mVar3 = null;
                } else {
                    mVar3 = mVar;
                }
                if (i21 != 0) {
                    cVar3 = null;
                } else {
                    cVar3 = cVar;
                }
                bVar4 = bVar3;
                mVar4 = mVar3;
                i27 = i10;
                cVar4 = cVar3;
                if (i23 != 0) {
                    eVar3 = null;
                } else {
                    eVar3 = eVar;
                }
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(924924659, i27, i25, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:85)");
            }
            i28 = (i27 >> 3) & 14;
            Function0<t> function0C9 = y.c(lazyListState, function1, composerD, i28 | ((i25 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
            int i31114 = i27 >> 9;
            int i31115 = i25;
            LazyLayoutSemanticState lazyLayoutSemanticStateA9 = u0.a(lazyListState, z7, composerD, i28 | (i31114 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
            objO = composerD.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                composerD.I(objO);
            }
            kotlinx.coroutines.p0 p0Var9 = (kotlinx.coroutines.p0) objO;
            androidx.compose.ui.graphics.v0 v0Var9 = (androidx.compose.ui.graphics.v0) composerD.p(g1.i());
            if (((Boolean) composerD.p(g1.o())).booleanValue()) {
                w1VarA = w1.INSTANCE.a();
            } else {
                w1VarA = null;
            }
            int i31116 = i31115 << 18;
            int i31117 = (i27 & 65520) | (i31114 & 458752) | (i31114 & 3670016) | (i31116 & 29360128) | (i31116 & 234881024) | ((i31115 << 27) & 1879048192);
            i29 = iA;
            w1 w1Var9 = w1VarA;
            i30 = i27;
            p006j0.g0 g0VarF9 = f(function0C9, lazyListState, r2Var2, z6, z7, i29, bVar4, cVar4, eVar3, mVar4, p0Var9, v0Var9, w1Var9, composerD, i31117, 0);
            y1.e.b bVar13 = bVar4;
            y1.e.c cVar13 = cVar4;
            androidx.compose.foundation.layout.i.e eVar12 = eVar3;
            androidx.compose.foundation.layout.i.m mVar13 = mVar4;
            if (z7) {
                j1Var = j1.Vertical;
            } else {
                j1Var = j1.Horizontal;
            }
            j1Var2 = j1Var;
            if (z8) {
                composerD.v(-2077085864);
                modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, j.a(lazyListState, i29, composerD, i28 | ((i30 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), lazyListState.getBeyondBoundsInfo(), z6, j1Var2);
                composerD.t();
            } else {
                composerD.v(-2076657041);
                composerD.t();
                modifierB = Modifier.INSTANCE;
            }
            p006j0.Function0.b(function0C9, w2.a(androidx.compose.foundation.lazy.layout.l.c(modifier.then(lazyListState.getRemeasurementModifier()).then(lazyListState.getAwaitLayoutModifier()), function0C9, lazyLayoutSemanticStateA9, j1Var2, z8, z6, composerD, ((i30 >> 6) & 57344) | ((i30 << 6) & 458752)).then(modifierB).then(lazyListState.getItemAnimator$foundation_release().getModifier()), lazyListState, j1Var2, z8, z6, w0Var, lazyListState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyListState.getPrefetchState(), g0VarF9, composerD, 0, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            i26 = i29;
            bVar2 = bVar13;
            cVar2 = cVar13;
            eVar2 = eVar12;
            mVar2 = mVar13;
        } else {
            composerD.r();
            bVar2 = bVar;
            mVar2 = mVar;
            cVar2 = cVar;
            eVar2 = eVar;
            i26 = iA;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: h0.z
                public final Object invoke(Object obj, Object obj2) {
                    return b0.c(modifier, lazyListState, r2Var, z6, z7, w0Var, z8, overscrollEffect, i26, bVar2, mVar2, cVar2, eVar2, function1, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(Modifier modifier, LazyListState lazyListState, r2 r2Var, boolean z6, boolean z7, p002c0.w0 w0Var, boolean z8, OverscrollEffect overscrollEffect, int i6, y1.e.b bVar, androidx.compose.foundation.layout.i.m mVar, y1.e.c cVar, androidx.compose.foundation.layout.i.e eVar, Function1 function1, int i7, int i8, int i9, Composer composer, int i10) {
        b(modifier, lazyListState, r2Var, z6, z7, w0Var, z8, overscrollEffect, i6, bVar, mVar, cVar, eVar, function1, composer, k2.a(i7 | 1), k2.a(i8), i9);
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
  0x00aa: PHI (r9v17 y1.e$b) = (r9v14 y1.e$b), (r9v18 y1.e$b) binds: [B:54:0x00a8, B:50:0x00a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:56:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c6 A[PHI: r12
  0x00c6: PHI (r12v13 y1.e$c) = (r12v10 y1.e$c), (r12v14 y1.e$c) binds: [B:64:0x00c4, B:60:0x00be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:72:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e2 A[PHI: r13
  0x00e2: PHI (r13v13 androidx.compose.foundation.layout.i$e) = (r13v10 androidx.compose.foundation.layout.i$e), (r13v14 androidx.compose.foundation.layout.i$e) binds: [B:74:0x00e0, B:70:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:76:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fe A[PHI: r5
  0x00fe: PHI (r5v9 androidx.compose.foundation.layout.i$m) = (r5v7 androidx.compose.foundation.layout.i$m), (r5v10 androidx.compose.foundation.layout.i$m) binds: [B:84:0x00fc, B:80:0x00f6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:86:0x0100  */
    /* JADX WARN: Code duplicated, block: B:89:0x010f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0118  */
    /* JADX WARN: Code duplicated, block: B:95:0x011e A[PHI: r6
  0x011e: PHI (r6v7 j0.w1) = (r6v5 j0.w1), (r6v8 j0.w1) binds: [B:94:0x011c, B:90:0x0115] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:96:0x0121  */
    /* JADX WARN: Code duplicated, block: B:99:0x012b  */
    private static final p006j0.g0 f(Function0<? extends t> function0, LazyListState lazyListState, r2 r2Var, boolean z6, boolean z7, int i6, y1.e.b bVar, y1.e.c cVar, androidx.compose.foundation.layout.i.e eVar, androidx.compose.foundation.layout.i.m mVar, kotlinx.coroutines.p0 p0Var, androidx.compose.ui.graphics.v0 v0Var, w1 w1Var, Composer composer, int i7, int i8) {
        boolean z8;
        boolean z9;
        y1.e.b bVar2;
        boolean z10;
        y1.e.c cVar2;
        boolean z11;
        androidx.compose.foundation.layout.i.e eVar2;
        boolean z12;
        androidx.compose.foundation.layout.i.m mVar2;
        boolean z13;
        w1 w1Var2;
        boolean z14;
        boolean z15;
        Object objO;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(406165748, i7, i8, "androidx.compose.foundation.lazy.rememberLazyListMeasurePolicy (LazyList.kt:188)");
        }
        boolean z16 = ((((i7 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) > 32 && composer.changed(lazyListState)) || (i7 & 48) == 32) | ((((i7 & 896) ^ 384) > 256 && composer.changed(r2Var)) || (i7 & 384) == 256) | ((((i7 & 7168) ^ 3072) > 2048 && composer.w(z6)) || (i7 & 3072) == 2048);
        if (((57344 & i7) ^ 24576) > 16384) {
            z8 = z7;
            if (composer.w(z8)) {
                z9 = true;
            }
            boolean z17 = z16 | z9 | ((((458752 & i7) ^ 196608) <= 131072 && composer.z(i6)) || (i7 & 196608) == 131072);
            if (((3670016 & i7) ^ 1572864) > 1048576) {
                bVar2 = bVar;
                if (!composer.changed(bVar2)) {
                    z10 = true;
                }
                boolean z18 = z17 | z10;
                if (((29360128 & i7) ^ 12582912) > 8388608) {
                    cVar2 = cVar;
                    if (!composer.changed(cVar2)) {
                        z11 = true;
                    }
                    boolean z19 = z18 | z11;
                    if (((234881024 & i7) ^ 100663296) > 67108864) {
                        eVar2 = eVar;
                        if (!composer.changed(eVar2)) {
                            z12 = true;
                        }
                        boolean z20 = z19 | z12;
                        if (((1879048192 & i7) ^ 805306368) > 536870912) {
                            mVar2 = mVar;
                            if (!composer.changed(mVar2)) {
                                z13 = true;
                            }
                            boolean zChanged = z13 | z20 | composer.changed(v0Var);
                            if (((i8 & 896) ^ 384) > 256) {
                                w1Var2 = w1Var;
                                if (!composer.changed(w1Var2)) {
                                    z14 = true;
                                }
                                z15 = zChanged | z14;
                                objO = composer.O();
                                if (z15 || objO == Composer.INSTANCE.a()) {
                                    a aVar = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                                    composer.I(aVar);
                                    objO = aVar;
                                }
                                p006j0.g0 g0Var = (p006j0.g0) objO;
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.X();
                                }
                                return g0Var;
                            }
                            w1Var2 = w1Var;
                            if ((i8 & 384) == 256) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            z15 = zChanged | z14;
                            objO = composer.O();
                            if (z15) {
                                a aVar2 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                                composer.I(aVar2);
                                objO = aVar2;
                            } else {
                                a aVar3 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                                composer.I(aVar3);
                                objO = aVar3;
                            }
                            p006j0.g0 g0Var2 = (p006j0.g0) objO;
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            return g0Var2;
                        }
                        mVar2 = mVar;
                        if ((i7 & 805306368) == 536870912) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        boolean zChanged2 = z13 | z20 | composer.changed(v0Var);
                        if (((i8 & 896) ^ 384) > 256) {
                            w1Var2 = w1Var;
                            if (!composer.changed(w1Var2)) {
                                z14 = true;
                            }
                            z15 = zChanged2 | z14;
                            objO = composer.O();
                            if (z15) {
                                a aVar4 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                                composer.I(aVar4);
                                objO = aVar4;
                            } else {
                                a aVar5 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                                composer.I(aVar5);
                                objO = aVar5;
                            }
                            p006j0.g0 g0Var3 = (p006j0.g0) objO;
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            return g0Var3;
                        }
                        w1Var2 = w1Var;
                        if ((i8 & 384) == 256) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = zChanged2 | z14;
                        objO = composer.O();
                        if (z15) {
                            a aVar6 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            composer.I(aVar6);
                            objO = aVar6;
                        } else {
                            a aVar7 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            composer.I(aVar7);
                            objO = aVar7;
                        }
                        p006j0.g0 g0Var4 = (p006j0.g0) objO;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        return g0Var4;
                    }
                    eVar2 = eVar;
                    if ((100663296 & i7) == 67108864) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    boolean z21 = z19 | z12;
                    if (((1879048192 & i7) ^ 805306368) > 536870912) {
                        mVar2 = mVar;
                        if (!composer.changed(mVar2)) {
                            z13 = true;
                        }
                        boolean zChanged3 = z13 | z21 | composer.changed(v0Var);
                        if (((i8 & 896) ^ 384) > 256) {
                            w1Var2 = w1Var;
                            if (!composer.changed(w1Var2)) {
                                z14 = true;
                            }
                            z15 = zChanged3 | z14;
                            objO = composer.O();
                            if (z15) {
                                a aVar8 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                                composer.I(aVar8);
                                objO = aVar8;
                            } else {
                                a aVar9 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                                composer.I(aVar9);
                                objO = aVar9;
                            }
                            p006j0.g0 g0Var5 = (p006j0.g0) objO;
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            return g0Var5;
                        }
                        w1Var2 = w1Var;
                        if ((i8 & 384) == 256) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = zChanged3 | z14;
                        objO = composer.O();
                        if (z15) {
                            a aVar10 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            composer.I(aVar10);
                            objO = aVar10;
                        } else {
                            a aVar11 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            composer.I(aVar11);
                            objO = aVar11;
                        }
                        p006j0.g0 g0Var6 = (p006j0.g0) objO;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        return g0Var6;
                    }
                    mVar2 = mVar;
                    if ((i7 & 805306368) == 536870912) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    boolean zChanged4 = z13 | z21 | composer.changed(v0Var);
                    if (((i8 & 896) ^ 384) > 256) {
                        w1Var2 = w1Var;
                        if (!composer.changed(w1Var2)) {
                            z14 = true;
                        }
                        z15 = zChanged4 | z14;
                        objO = composer.O();
                        if (z15) {
                            a aVar12 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            composer.I(aVar12);
                            objO = aVar12;
                        } else {
                            a aVar13 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            composer.I(aVar13);
                            objO = aVar13;
                        }
                        p006j0.g0 g0Var7 = (p006j0.g0) objO;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        return g0Var7;
                    }
                    w1Var2 = w1Var;
                    if ((i8 & 384) == 256) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = zChanged4 | z14;
                    objO = composer.O();
                    if (z15) {
                        a aVar14 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar14);
                        objO = aVar14;
                    } else {
                        a aVar15 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar15);
                        objO = aVar15;
                    }
                    p006j0.g0 g0Var8 = (p006j0.g0) objO;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    return g0Var8;
                }
                cVar2 = cVar;
                if ((12582912 & i7) == 8388608) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z110 = z18 | z11;
                if (((234881024 & i7) ^ 100663296) > 67108864) {
                    eVar2 = eVar;
                    if (!composer.changed(eVar2)) {
                        z12 = true;
                    }
                    boolean z22 = z110 | z12;
                    if (((1879048192 & i7) ^ 805306368) > 536870912) {
                        mVar2 = mVar;
                        if (!composer.changed(mVar2)) {
                            z13 = true;
                        }
                        boolean zChanged5 = z13 | z22 | composer.changed(v0Var);
                        if (((i8 & 896) ^ 384) > 256) {
                            w1Var2 = w1Var;
                            if (!composer.changed(w1Var2)) {
                                z14 = true;
                            }
                            z15 = zChanged5 | z14;
                            objO = composer.O();
                            if (z15) {
                                a aVar16 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                                composer.I(aVar16);
                                objO = aVar16;
                            } else {
                                a aVar17 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                                composer.I(aVar17);
                                objO = aVar17;
                            }
                            p006j0.g0 g0Var9 = (p006j0.g0) objO;
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            return g0Var9;
                        }
                        w1Var2 = w1Var;
                        if ((i8 & 384) == 256) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = zChanged5 | z14;
                        objO = composer.O();
                        if (z15) {
                            a aVar18 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            composer.I(aVar18);
                            objO = aVar18;
                        } else {
                            a aVar19 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            composer.I(aVar19);
                            objO = aVar19;
                        }
                        p006j0.g0 g0Var10 = (p006j0.g0) objO;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        return g0Var10;
                    }
                    mVar2 = mVar;
                    if ((i7 & 805306368) == 536870912) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    boolean zChanged6 = z13 | z22 | composer.changed(v0Var);
                    if (((i8 & 896) ^ 384) > 256) {
                        w1Var2 = w1Var;
                        if (!composer.changed(w1Var2)) {
                            z14 = true;
                        }
                        z15 = zChanged6 | z14;
                        objO = composer.O();
                        if (z15) {
                            a aVar110 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            composer.I(aVar110);
                            objO = aVar110;
                        } else {
                            a aVar111 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            composer.I(aVar111);
                            objO = aVar111;
                        }
                        p006j0.g0 g0Var11 = (p006j0.g0) objO;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        return g0Var11;
                    }
                    w1Var2 = w1Var;
                    if ((i8 & 384) == 256) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = zChanged6 | z14;
                    objO = composer.O();
                    if (z15) {
                        a aVar112 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar112);
                        objO = aVar112;
                    } else {
                        a aVar113 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar113);
                        objO = aVar113;
                    }
                    p006j0.g0 g0Var12 = (p006j0.g0) objO;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    return g0Var12;
                }
                eVar2 = eVar;
                if ((100663296 & i7) == 67108864) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean z23 = z110 | z12;
                if (((1879048192 & i7) ^ 805306368) > 536870912) {
                    mVar2 = mVar;
                    if (!composer.changed(mVar2)) {
                        z13 = true;
                    }
                    boolean zChanged7 = z13 | z23 | composer.changed(v0Var);
                    if (((i8 & 896) ^ 384) > 256) {
                        w1Var2 = w1Var;
                        if (!composer.changed(w1Var2)) {
                            z14 = true;
                        }
                        z15 = zChanged7 | z14;
                        objO = composer.O();
                        if (z15) {
                            a aVar114 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            composer.I(aVar114);
                            objO = aVar114;
                        } else {
                            a aVar115 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            composer.I(aVar115);
                            objO = aVar115;
                        }
                        p006j0.g0 g0Var13 = (p006j0.g0) objO;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        return g0Var13;
                    }
                    w1Var2 = w1Var;
                    if ((i8 & 384) == 256) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = zChanged7 | z14;
                    objO = composer.O();
                    if (z15) {
                        a aVar116 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar116);
                        objO = aVar116;
                    } else {
                        a aVar117 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar117);
                        objO = aVar117;
                    }
                    p006j0.g0 g0Var14 = (p006j0.g0) objO;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    return g0Var14;
                }
                mVar2 = mVar;
                if ((i7 & 805306368) == 536870912) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                boolean zChanged8 = z13 | z23 | composer.changed(v0Var);
                if (((i8 & 896) ^ 384) > 256) {
                    w1Var2 = w1Var;
                    if (!composer.changed(w1Var2)) {
                        z14 = true;
                    }
                    z15 = zChanged8 | z14;
                    objO = composer.O();
                    if (z15) {
                        a aVar118 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar118);
                        objO = aVar118;
                    } else {
                        a aVar119 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar119);
                        objO = aVar119;
                    }
                    p006j0.g0 g0Var15 = (p006j0.g0) objO;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    return g0Var15;
                }
                w1Var2 = w1Var;
                if ((i8 & 384) == 256) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = zChanged8 | z14;
                objO = composer.O();
                if (z15) {
                    a aVar1110 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    composer.I(aVar1110);
                    objO = aVar1110;
                } else {
                    a aVar1111 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    composer.I(aVar1111);
                    objO = aVar1111;
                }
                p006j0.g0 g0Var16 = (p006j0.g0) objO;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                return g0Var16;
            }
            bVar2 = bVar;
            if ((1572864 & i7) == 1048576) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z111 = z17 | z10;
            if (((29360128 & i7) ^ 12582912) > 8388608) {
                cVar2 = cVar;
                if (!composer.changed(cVar2)) {
                    z11 = true;
                }
                boolean z112 = z111 | z11;
                if (((234881024 & i7) ^ 100663296) > 67108864) {
                    eVar2 = eVar;
                    if (!composer.changed(eVar2)) {
                        z12 = true;
                    }
                    boolean z24 = z112 | z12;
                    if (((1879048192 & i7) ^ 805306368) > 536870912) {
                        mVar2 = mVar;
                        if (!composer.changed(mVar2)) {
                            z13 = true;
                        }
                        boolean zChanged9 = z13 | z24 | composer.changed(v0Var);
                        if (((i8 & 896) ^ 384) > 256) {
                            w1Var2 = w1Var;
                            if (!composer.changed(w1Var2)) {
                                z14 = true;
                            }
                            z15 = zChanged9 | z14;
                            objO = composer.O();
                            if (z15) {
                                a aVar1112 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                                composer.I(aVar1112);
                                objO = aVar1112;
                            } else {
                                a aVar1113 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                                composer.I(aVar1113);
                                objO = aVar1113;
                            }
                            p006j0.g0 g0Var17 = (p006j0.g0) objO;
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            return g0Var17;
                        }
                        w1Var2 = w1Var;
                        if ((i8 & 384) == 256) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = zChanged9 | z14;
                        objO = composer.O();
                        if (z15) {
                            a aVar1114 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            composer.I(aVar1114);
                            objO = aVar1114;
                        } else {
                            a aVar1115 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            composer.I(aVar1115);
                            objO = aVar1115;
                        }
                        p006j0.g0 g0Var18 = (p006j0.g0) objO;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        return g0Var18;
                    }
                    mVar2 = mVar;
                    if ((i7 & 805306368) == 536870912) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    boolean zChanged10 = z13 | z24 | composer.changed(v0Var);
                    if (((i8 & 896) ^ 384) > 256) {
                        w1Var2 = w1Var;
                        if (!composer.changed(w1Var2)) {
                            z14 = true;
                        }
                        z15 = zChanged10 | z14;
                        objO = composer.O();
                        if (z15) {
                            a aVar1116 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            composer.I(aVar1116);
                            objO = aVar1116;
                        } else {
                            a aVar1117 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            composer.I(aVar1117);
                            objO = aVar1117;
                        }
                        p006j0.g0 g0Var19 = (p006j0.g0) objO;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        return g0Var19;
                    }
                    w1Var2 = w1Var;
                    if ((i8 & 384) == 256) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = zChanged10 | z14;
                    objO = composer.O();
                    if (z15) {
                        a aVar1118 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar1118);
                        objO = aVar1118;
                    } else {
                        a aVar1119 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar1119);
                        objO = aVar1119;
                    }
                    p006j0.g0 g0Var110 = (p006j0.g0) objO;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    return g0Var110;
                }
                eVar2 = eVar;
                if ((100663296 & i7) == 67108864) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean z25 = z112 | z12;
                if (((1879048192 & i7) ^ 805306368) > 536870912) {
                    mVar2 = mVar;
                    if (!composer.changed(mVar2)) {
                        z13 = true;
                    }
                    boolean zChanged11 = z13 | z25 | composer.changed(v0Var);
                    if (((i8 & 896) ^ 384) > 256) {
                        w1Var2 = w1Var;
                        if (!composer.changed(w1Var2)) {
                            z14 = true;
                        }
                        z15 = zChanged11 | z14;
                        objO = composer.O();
                        if (z15) {
                            a aVar11110 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            composer.I(aVar11110);
                            objO = aVar11110;
                        } else {
                            a aVar11111 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            composer.I(aVar11111);
                            objO = aVar11111;
                        }
                        p006j0.g0 g0Var111 = (p006j0.g0) objO;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        return g0Var111;
                    }
                    w1Var2 = w1Var;
                    if ((i8 & 384) == 256) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = zChanged11 | z14;
                    objO = composer.O();
                    if (z15) {
                        a aVar11112 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar11112);
                        objO = aVar11112;
                    } else {
                        a aVar11113 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar11113);
                        objO = aVar11113;
                    }
                    p006j0.g0 g0Var112 = (p006j0.g0) objO;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    return g0Var112;
                }
                mVar2 = mVar;
                if ((i7 & 805306368) == 536870912) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                boolean zChanged12 = z13 | z25 | composer.changed(v0Var);
                if (((i8 & 896) ^ 384) > 256) {
                    w1Var2 = w1Var;
                    if (!composer.changed(w1Var2)) {
                        z14 = true;
                    }
                    z15 = zChanged12 | z14;
                    objO = composer.O();
                    if (z15) {
                        a aVar11114 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar11114);
                        objO = aVar11114;
                    } else {
                        a aVar11115 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar11115);
                        objO = aVar11115;
                    }
                    p006j0.g0 g0Var113 = (p006j0.g0) objO;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    return g0Var113;
                }
                w1Var2 = w1Var;
                if ((i8 & 384) == 256) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = zChanged12 | z14;
                objO = composer.O();
                if (z15) {
                    a aVar11116 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    composer.I(aVar11116);
                    objO = aVar11116;
                } else {
                    a aVar11117 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    composer.I(aVar11117);
                    objO = aVar11117;
                }
                p006j0.g0 g0Var114 = (p006j0.g0) objO;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                return g0Var114;
            }
            cVar2 = cVar;
            if ((12582912 & i7) == 8388608) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean z113 = z111 | z11;
            if (((234881024 & i7) ^ 100663296) > 67108864) {
                eVar2 = eVar;
                if (!composer.changed(eVar2)) {
                    z12 = true;
                }
                boolean z26 = z113 | z12;
                if (((1879048192 & i7) ^ 805306368) > 536870912) {
                    mVar2 = mVar;
                    if (!composer.changed(mVar2)) {
                        z13 = true;
                    }
                    boolean zChanged13 = z13 | z26 | composer.changed(v0Var);
                    if (((i8 & 896) ^ 384) > 256) {
                        w1Var2 = w1Var;
                        if (!composer.changed(w1Var2)) {
                            z14 = true;
                        }
                        z15 = zChanged13 | z14;
                        objO = composer.O();
                        if (z15) {
                            a aVar11118 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            composer.I(aVar11118);
                            objO = aVar11118;
                        } else {
                            a aVar11119 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            composer.I(aVar11119);
                            objO = aVar11119;
                        }
                        p006j0.g0 g0Var115 = (p006j0.g0) objO;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        return g0Var115;
                    }
                    w1Var2 = w1Var;
                    if ((i8 & 384) == 256) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = zChanged13 | z14;
                    objO = composer.O();
                    if (z15) {
                        a aVar111110 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar111110);
                        objO = aVar111110;
                    } else {
                        a aVar111111 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar111111);
                        objO = aVar111111;
                    }
                    p006j0.g0 g0Var116 = (p006j0.g0) objO;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    return g0Var116;
                }
                mVar2 = mVar;
                if ((i7 & 805306368) == 536870912) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                boolean zChanged14 = z13 | z26 | composer.changed(v0Var);
                if (((i8 & 896) ^ 384) > 256) {
                    w1Var2 = w1Var;
                    if (!composer.changed(w1Var2)) {
                        z14 = true;
                    }
                    z15 = zChanged14 | z14;
                    objO = composer.O();
                    if (z15) {
                        a aVar111112 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar111112);
                        objO = aVar111112;
                    } else {
                        a aVar111113 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar111113);
                        objO = aVar111113;
                    }
                    p006j0.g0 g0Var117 = (p006j0.g0) objO;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    return g0Var117;
                }
                w1Var2 = w1Var;
                if ((i8 & 384) == 256) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = zChanged14 | z14;
                objO = composer.O();
                if (z15) {
                    a aVar111114 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    composer.I(aVar111114);
                    objO = aVar111114;
                } else {
                    a aVar111115 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    composer.I(aVar111115);
                    objO = aVar111115;
                }
                p006j0.g0 g0Var118 = (p006j0.g0) objO;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                return g0Var118;
            }
            eVar2 = eVar;
            if ((100663296 & i7) == 67108864) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean z27 = z113 | z12;
            if (((1879048192 & i7) ^ 805306368) > 536870912) {
                mVar2 = mVar;
                if (!composer.changed(mVar2)) {
                    z13 = true;
                }
                boolean zChanged15 = z13 | z27 | composer.changed(v0Var);
                if (((i8 & 896) ^ 384) > 256) {
                    w1Var2 = w1Var;
                    if (!composer.changed(w1Var2)) {
                        z14 = true;
                    }
                    z15 = zChanged15 | z14;
                    objO = composer.O();
                    if (z15) {
                        a aVar111116 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar111116);
                        objO = aVar111116;
                    } else {
                        a aVar111117 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar111117);
                        objO = aVar111117;
                    }
                    p006j0.g0 g0Var119 = (p006j0.g0) objO;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    return g0Var119;
                }
                w1Var2 = w1Var;
                if ((i8 & 384) == 256) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = zChanged15 | z14;
                objO = composer.O();
                if (z15) {
                    a aVar111118 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    composer.I(aVar111118);
                    objO = aVar111118;
                } else {
                    a aVar111119 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    composer.I(aVar111119);
                    objO = aVar111119;
                }
                p006j0.g0 g0Var1110 = (p006j0.g0) objO;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                return g0Var1110;
            }
            mVar2 = mVar;
            if ((i7 & 805306368) == 536870912) {
                z13 = true;
            } else {
                z13 = false;
            }
            boolean zChanged16 = z13 | z27 | composer.changed(v0Var);
            if (((i8 & 896) ^ 384) > 256) {
                w1Var2 = w1Var;
                if (!composer.changed(w1Var2)) {
                    z14 = true;
                }
                z15 = zChanged16 | z14;
                objO = composer.O();
                if (z15) {
                    a aVar1111110 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    composer.I(aVar1111110);
                    objO = aVar1111110;
                } else {
                    a aVar1111111 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    composer.I(aVar1111111);
                    objO = aVar1111111;
                }
                p006j0.g0 g0Var1111 = (p006j0.g0) objO;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                return g0Var1111;
            }
            w1Var2 = w1Var;
            if ((i8 & 384) == 256) {
                z14 = true;
            } else {
                z14 = false;
            }
            z15 = zChanged16 | z14;
            objO = composer.O();
            if (z15) {
                a aVar1111112 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                composer.I(aVar1111112);
                objO = aVar1111112;
            } else {
                a aVar1111113 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                composer.I(aVar1111113);
                objO = aVar1111113;
            }
            p006j0.g0 g0Var1112 = (p006j0.g0) objO;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            return g0Var1112;
        }
        z8 = z7;
        if ((i7 & 24576) == 16384) {
            z9 = true;
        } else {
            z9 = false;
        }
        boolean z114 = z16 | z9 | ((((458752 & i7) ^ 196608) <= 131072 && composer.z(i6)) || (i7 & 196608) == 131072);
        if (((3670016 & i7) ^ 1572864) > 1048576) {
            bVar2 = bVar;
            if (!composer.changed(bVar2)) {
                z10 = true;
            }
            boolean z115 = z114 | z10;
            if (((29360128 & i7) ^ 12582912) > 8388608) {
                cVar2 = cVar;
                if (!composer.changed(cVar2)) {
                    z11 = true;
                }
                boolean z116 = z115 | z11;
                if (((234881024 & i7) ^ 100663296) > 67108864) {
                    eVar2 = eVar;
                    if (!composer.changed(eVar2)) {
                        z12 = true;
                    }
                    boolean z28 = z116 | z12;
                    if (((1879048192 & i7) ^ 805306368) > 536870912) {
                        mVar2 = mVar;
                        if (!composer.changed(mVar2)) {
                            z13 = true;
                        }
                        boolean zChanged17 = z13 | z28 | composer.changed(v0Var);
                        if (((i8 & 896) ^ 384) > 256) {
                            w1Var2 = w1Var;
                            if (!composer.changed(w1Var2)) {
                                z14 = true;
                            }
                            z15 = zChanged17 | z14;
                            objO = composer.O();
                            if (z15) {
                                a aVar1111114 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                                composer.I(aVar1111114);
                                objO = aVar1111114;
                            } else {
                                a aVar1111115 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                                composer.I(aVar1111115);
                                objO = aVar1111115;
                            }
                            p006j0.g0 g0Var1113 = (p006j0.g0) objO;
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            return g0Var1113;
                        }
                        w1Var2 = w1Var;
                        if ((i8 & 384) == 256) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = zChanged17 | z14;
                        objO = composer.O();
                        if (z15) {
                            a aVar1111116 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            composer.I(aVar1111116);
                            objO = aVar1111116;
                        } else {
                            a aVar1111117 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            composer.I(aVar1111117);
                            objO = aVar1111117;
                        }
                        p006j0.g0 g0Var1114 = (p006j0.g0) objO;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        return g0Var1114;
                    }
                    mVar2 = mVar;
                    if ((i7 & 805306368) == 536870912) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    boolean zChanged18 = z13 | z28 | composer.changed(v0Var);
                    if (((i8 & 896) ^ 384) > 256) {
                        w1Var2 = w1Var;
                        if (!composer.changed(w1Var2)) {
                            z14 = true;
                        }
                        z15 = zChanged18 | z14;
                        objO = composer.O();
                        if (z15) {
                            a aVar1111118 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            composer.I(aVar1111118);
                            objO = aVar1111118;
                        } else {
                            a aVar1111119 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            composer.I(aVar1111119);
                            objO = aVar1111119;
                        }
                        p006j0.g0 g0Var1115 = (p006j0.g0) objO;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        return g0Var1115;
                    }
                    w1Var2 = w1Var;
                    if ((i8 & 384) == 256) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = zChanged18 | z14;
                    objO = composer.O();
                    if (z15) {
                        a aVar11111110 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar11111110);
                        objO = aVar11111110;
                    } else {
                        a aVar11111111 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar11111111);
                        objO = aVar11111111;
                    }
                    p006j0.g0 g0Var1116 = (p006j0.g0) objO;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    return g0Var1116;
                }
                eVar2 = eVar;
                if ((100663296 & i7) == 67108864) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean z29 = z116 | z12;
                if (((1879048192 & i7) ^ 805306368) > 536870912) {
                    mVar2 = mVar;
                    if (!composer.changed(mVar2)) {
                        z13 = true;
                    }
                    boolean zChanged19 = z13 | z29 | composer.changed(v0Var);
                    if (((i8 & 896) ^ 384) > 256) {
                        w1Var2 = w1Var;
                        if (!composer.changed(w1Var2)) {
                            z14 = true;
                        }
                        z15 = zChanged19 | z14;
                        objO = composer.O();
                        if (z15) {
                            a aVar11111112 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            composer.I(aVar11111112);
                            objO = aVar11111112;
                        } else {
                            a aVar11111113 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            composer.I(aVar11111113);
                            objO = aVar11111113;
                        }
                        p006j0.g0 g0Var1117 = (p006j0.g0) objO;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        return g0Var1117;
                    }
                    w1Var2 = w1Var;
                    if ((i8 & 384) == 256) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = zChanged19 | z14;
                    objO = composer.O();
                    if (z15) {
                        a aVar11111114 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar11111114);
                        objO = aVar11111114;
                    } else {
                        a aVar11111115 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar11111115);
                        objO = aVar11111115;
                    }
                    p006j0.g0 g0Var1118 = (p006j0.g0) objO;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    return g0Var1118;
                }
                mVar2 = mVar;
                if ((i7 & 805306368) == 536870912) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                boolean zChanged110 = z13 | z29 | composer.changed(v0Var);
                if (((i8 & 896) ^ 384) > 256) {
                    w1Var2 = w1Var;
                    if (!composer.changed(w1Var2)) {
                        z14 = true;
                    }
                    z15 = zChanged110 | z14;
                    objO = composer.O();
                    if (z15) {
                        a aVar11111116 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar11111116);
                        objO = aVar11111116;
                    } else {
                        a aVar11111117 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar11111117);
                        objO = aVar11111117;
                    }
                    p006j0.g0 g0Var1119 = (p006j0.g0) objO;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    return g0Var1119;
                }
                w1Var2 = w1Var;
                if ((i8 & 384) == 256) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = zChanged110 | z14;
                objO = composer.O();
                if (z15) {
                    a aVar11111118 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    composer.I(aVar11111118);
                    objO = aVar11111118;
                } else {
                    a aVar11111119 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    composer.I(aVar11111119);
                    objO = aVar11111119;
                }
                p006j0.g0 g0Var11110 = (p006j0.g0) objO;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                return g0Var11110;
            }
            cVar2 = cVar;
            if ((12582912 & i7) == 8388608) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean z117 = z115 | z11;
            if (((234881024 & i7) ^ 100663296) > 67108864) {
                eVar2 = eVar;
                if (!composer.changed(eVar2)) {
                    z12 = true;
                }
                boolean z210 = z117 | z12;
                if (((1879048192 & i7) ^ 805306368) > 536870912) {
                    mVar2 = mVar;
                    if (!composer.changed(mVar2)) {
                        z13 = true;
                    }
                    boolean zChanged111 = z13 | z210 | composer.changed(v0Var);
                    if (((i8 & 896) ^ 384) > 256) {
                        w1Var2 = w1Var;
                        if (!composer.changed(w1Var2)) {
                            z14 = true;
                        }
                        z15 = zChanged111 | z14;
                        objO = composer.O();
                        if (z15) {
                            a aVar111111110 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            composer.I(aVar111111110);
                            objO = aVar111111110;
                        } else {
                            a aVar111111111 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            composer.I(aVar111111111);
                            objO = aVar111111111;
                        }
                        p006j0.g0 g0Var11111 = (p006j0.g0) objO;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        return g0Var11111;
                    }
                    w1Var2 = w1Var;
                    if ((i8 & 384) == 256) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = zChanged111 | z14;
                    objO = composer.O();
                    if (z15) {
                        a aVar111111112 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar111111112);
                        objO = aVar111111112;
                    } else {
                        a aVar111111113 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar111111113);
                        objO = aVar111111113;
                    }
                    p006j0.g0 g0Var11112 = (p006j0.g0) objO;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    return g0Var11112;
                }
                mVar2 = mVar;
                if ((i7 & 805306368) == 536870912) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                boolean zChanged112 = z13 | z210 | composer.changed(v0Var);
                if (((i8 & 896) ^ 384) > 256) {
                    w1Var2 = w1Var;
                    if (!composer.changed(w1Var2)) {
                        z14 = true;
                    }
                    z15 = zChanged112 | z14;
                    objO = composer.O();
                    if (z15) {
                        a aVar111111114 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar111111114);
                        objO = aVar111111114;
                    } else {
                        a aVar111111115 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar111111115);
                        objO = aVar111111115;
                    }
                    p006j0.g0 g0Var11113 = (p006j0.g0) objO;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    return g0Var11113;
                }
                w1Var2 = w1Var;
                if ((i8 & 384) == 256) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = zChanged112 | z14;
                objO = composer.O();
                if (z15) {
                    a aVar111111116 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    composer.I(aVar111111116);
                    objO = aVar111111116;
                } else {
                    a aVar111111117 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    composer.I(aVar111111117);
                    objO = aVar111111117;
                }
                p006j0.g0 g0Var11114 = (p006j0.g0) objO;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                return g0Var11114;
            }
            eVar2 = eVar;
            if ((100663296 & i7) == 67108864) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean z211 = z117 | z12;
            if (((1879048192 & i7) ^ 805306368) > 536870912) {
                mVar2 = mVar;
                if (!composer.changed(mVar2)) {
                    z13 = true;
                }
                boolean zChanged113 = z13 | z211 | composer.changed(v0Var);
                if (((i8 & 896) ^ 384) > 256) {
                    w1Var2 = w1Var;
                    if (!composer.changed(w1Var2)) {
                        z14 = true;
                    }
                    z15 = zChanged113 | z14;
                    objO = composer.O();
                    if (z15) {
                        a aVar111111118 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar111111118);
                        objO = aVar111111118;
                    } else {
                        a aVar111111119 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar111111119);
                        objO = aVar111111119;
                    }
                    p006j0.g0 g0Var11115 = (p006j0.g0) objO;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    return g0Var11115;
                }
                w1Var2 = w1Var;
                if ((i8 & 384) == 256) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = zChanged113 | z14;
                objO = composer.O();
                if (z15) {
                    a aVar1111111110 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    composer.I(aVar1111111110);
                    objO = aVar1111111110;
                } else {
                    a aVar1111111111 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    composer.I(aVar1111111111);
                    objO = aVar1111111111;
                }
                p006j0.g0 g0Var11116 = (p006j0.g0) objO;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                return g0Var11116;
            }
            mVar2 = mVar;
            if ((i7 & 805306368) == 536870912) {
                z13 = true;
            } else {
                z13 = false;
            }
            boolean zChanged114 = z13 | z211 | composer.changed(v0Var);
            if (((i8 & 896) ^ 384) > 256) {
                w1Var2 = w1Var;
                if (!composer.changed(w1Var2)) {
                    z14 = true;
                }
                z15 = zChanged114 | z14;
                objO = composer.O();
                if (z15) {
                    a aVar1111111112 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    composer.I(aVar1111111112);
                    objO = aVar1111111112;
                } else {
                    a aVar1111111113 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    composer.I(aVar1111111113);
                    objO = aVar1111111113;
                }
                p006j0.g0 g0Var11117 = (p006j0.g0) objO;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                return g0Var11117;
            }
            w1Var2 = w1Var;
            if ((i8 & 384) == 256) {
                z14 = true;
            } else {
                z14 = false;
            }
            z15 = zChanged114 | z14;
            objO = composer.O();
            if (z15) {
                a aVar1111111114 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                composer.I(aVar1111111114);
                objO = aVar1111111114;
            } else {
                a aVar1111111115 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                composer.I(aVar1111111115);
                objO = aVar1111111115;
            }
            p006j0.g0 g0Var11118 = (p006j0.g0) objO;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            return g0Var11118;
        }
        bVar2 = bVar;
        if ((1572864 & i7) == 1048576) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z118 = z114 | z10;
        if (((29360128 & i7) ^ 12582912) > 8388608) {
            cVar2 = cVar;
            if (!composer.changed(cVar2)) {
                z11 = true;
            }
            boolean z119 = z118 | z11;
            if (((234881024 & i7) ^ 100663296) > 67108864) {
                eVar2 = eVar;
                if (!composer.changed(eVar2)) {
                    z12 = true;
                }
                boolean z212 = z119 | z12;
                if (((1879048192 & i7) ^ 805306368) > 536870912) {
                    mVar2 = mVar;
                    if (!composer.changed(mVar2)) {
                        z13 = true;
                    }
                    boolean zChanged115 = z13 | z212 | composer.changed(v0Var);
                    if (((i8 & 896) ^ 384) > 256) {
                        w1Var2 = w1Var;
                        if (!composer.changed(w1Var2)) {
                            z14 = true;
                        }
                        z15 = zChanged115 | z14;
                        objO = composer.O();
                        if (z15) {
                            a aVar1111111116 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            composer.I(aVar1111111116);
                            objO = aVar1111111116;
                        } else {
                            a aVar1111111117 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                            composer.I(aVar1111111117);
                            objO = aVar1111111117;
                        }
                        p006j0.g0 g0Var11119 = (p006j0.g0) objO;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        return g0Var11119;
                    }
                    w1Var2 = w1Var;
                    if ((i8 & 384) == 256) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = zChanged115 | z14;
                    objO = composer.O();
                    if (z15) {
                        a aVar1111111118 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar1111111118);
                        objO = aVar1111111118;
                    } else {
                        a aVar1111111119 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar1111111119);
                        objO = aVar1111111119;
                    }
                    p006j0.g0 g0Var111110 = (p006j0.g0) objO;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    return g0Var111110;
                }
                mVar2 = mVar;
                if ((i7 & 805306368) == 536870912) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                boolean zChanged116 = z13 | z212 | composer.changed(v0Var);
                if (((i8 & 896) ^ 384) > 256) {
                    w1Var2 = w1Var;
                    if (!composer.changed(w1Var2)) {
                        z14 = true;
                    }
                    z15 = zChanged116 | z14;
                    objO = composer.O();
                    if (z15) {
                        a aVar11111111110 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar11111111110);
                        objO = aVar11111111110;
                    } else {
                        a aVar11111111111 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar11111111111);
                        objO = aVar11111111111;
                    }
                    p006j0.g0 g0Var111111 = (p006j0.g0) objO;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    return g0Var111111;
                }
                w1Var2 = w1Var;
                if ((i8 & 384) == 256) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = zChanged116 | z14;
                objO = composer.O();
                if (z15) {
                    a aVar11111111112 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    composer.I(aVar11111111112);
                    objO = aVar11111111112;
                } else {
                    a aVar11111111113 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    composer.I(aVar11111111113);
                    objO = aVar11111111113;
                }
                p006j0.g0 g0Var111112 = (p006j0.g0) objO;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                return g0Var111112;
            }
            eVar2 = eVar;
            if ((100663296 & i7) == 67108864) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean z213 = z119 | z12;
            if (((1879048192 & i7) ^ 805306368) > 536870912) {
                mVar2 = mVar;
                if (!composer.changed(mVar2)) {
                    z13 = true;
                }
                boolean zChanged117 = z13 | z213 | composer.changed(v0Var);
                if (((i8 & 896) ^ 384) > 256) {
                    w1Var2 = w1Var;
                    if (!composer.changed(w1Var2)) {
                        z14 = true;
                    }
                    z15 = zChanged117 | z14;
                    objO = composer.O();
                    if (z15) {
                        a aVar11111111114 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar11111111114);
                        objO = aVar11111111114;
                    } else {
                        a aVar11111111115 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar11111111115);
                        objO = aVar11111111115;
                    }
                    p006j0.g0 g0Var111113 = (p006j0.g0) objO;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    return g0Var111113;
                }
                w1Var2 = w1Var;
                if ((i8 & 384) == 256) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = zChanged117 | z14;
                objO = composer.O();
                if (z15) {
                    a aVar11111111116 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    composer.I(aVar11111111116);
                    objO = aVar11111111116;
                } else {
                    a aVar11111111117 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    composer.I(aVar11111111117);
                    objO = aVar11111111117;
                }
                p006j0.g0 g0Var111114 = (p006j0.g0) objO;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                return g0Var111114;
            }
            mVar2 = mVar;
            if ((i7 & 805306368) == 536870912) {
                z13 = true;
            } else {
                z13 = false;
            }
            boolean zChanged118 = z13 | z213 | composer.changed(v0Var);
            if (((i8 & 896) ^ 384) > 256) {
                w1Var2 = w1Var;
                if (!composer.changed(w1Var2)) {
                    z14 = true;
                }
                z15 = zChanged118 | z14;
                objO = composer.O();
                if (z15) {
                    a aVar11111111118 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    composer.I(aVar11111111118);
                    objO = aVar11111111118;
                } else {
                    a aVar11111111119 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    composer.I(aVar11111111119);
                    objO = aVar11111111119;
                }
                p006j0.g0 g0Var111115 = (p006j0.g0) objO;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                return g0Var111115;
            }
            w1Var2 = w1Var;
            if ((i8 & 384) == 256) {
                z14 = true;
            } else {
                z14 = false;
            }
            z15 = zChanged118 | z14;
            objO = composer.O();
            if (z15) {
                a aVar111111111110 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                composer.I(aVar111111111110);
                objO = aVar111111111110;
            } else {
                a aVar111111111111 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                composer.I(aVar111111111111);
                objO = aVar111111111111;
            }
            p006j0.g0 g0Var111116 = (p006j0.g0) objO;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            return g0Var111116;
        }
        cVar2 = cVar;
        if ((12582912 & i7) == 8388608) {
            z11 = true;
        } else {
            z11 = false;
        }
        boolean z1110 = z118 | z11;
        if (((234881024 & i7) ^ 100663296) > 67108864) {
            eVar2 = eVar;
            if (!composer.changed(eVar2)) {
                z12 = true;
            }
            boolean z214 = z1110 | z12;
            if (((1879048192 & i7) ^ 805306368) > 536870912) {
                mVar2 = mVar;
                if (!composer.changed(mVar2)) {
                    z13 = true;
                }
                boolean zChanged119 = z13 | z214 | composer.changed(v0Var);
                if (((i8 & 896) ^ 384) > 256) {
                    w1Var2 = w1Var;
                    if (!composer.changed(w1Var2)) {
                        z14 = true;
                    }
                    z15 = zChanged119 | z14;
                    objO = composer.O();
                    if (z15) {
                        a aVar111111111112 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar111111111112);
                        objO = aVar111111111112;
                    } else {
                        a aVar111111111113 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                        composer.I(aVar111111111113);
                        objO = aVar111111111113;
                    }
                    p006j0.g0 g0Var111117 = (p006j0.g0) objO;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    return g0Var111117;
                }
                w1Var2 = w1Var;
                if ((i8 & 384) == 256) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = zChanged119 | z14;
                objO = composer.O();
                if (z15) {
                    a aVar111111111114 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    composer.I(aVar111111111114);
                    objO = aVar111111111114;
                } else {
                    a aVar111111111115 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    composer.I(aVar111111111115);
                    objO = aVar111111111115;
                }
                p006j0.g0 g0Var111118 = (p006j0.g0) objO;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                return g0Var111118;
            }
            mVar2 = mVar;
            if ((i7 & 805306368) == 536870912) {
                z13 = true;
            } else {
                z13 = false;
            }
            boolean zChanged1110 = z13 | z214 | composer.changed(v0Var);
            if (((i8 & 896) ^ 384) > 256) {
                w1Var2 = w1Var;
                if (!composer.changed(w1Var2)) {
                    z14 = true;
                }
                z15 = zChanged1110 | z14;
                objO = composer.O();
                if (z15) {
                    a aVar111111111116 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    composer.I(aVar111111111116);
                    objO = aVar111111111116;
                } else {
                    a aVar111111111117 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    composer.I(aVar111111111117);
                    objO = aVar111111111117;
                }
                p006j0.g0 g0Var111119 = (p006j0.g0) objO;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                return g0Var111119;
            }
            w1Var2 = w1Var;
            if ((i8 & 384) == 256) {
                z14 = true;
            } else {
                z14 = false;
            }
            z15 = zChanged1110 | z14;
            objO = composer.O();
            if (z15) {
                a aVar111111111118 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                composer.I(aVar111111111118);
                objO = aVar111111111118;
            } else {
                a aVar111111111119 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                composer.I(aVar111111111119);
                objO = aVar111111111119;
            }
            p006j0.g0 g0Var1111110 = (p006j0.g0) objO;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            return g0Var1111110;
        }
        eVar2 = eVar;
        if ((100663296 & i7) == 67108864) {
            z12 = true;
        } else {
            z12 = false;
        }
        boolean z215 = z1110 | z12;
        if (((1879048192 & i7) ^ 805306368) > 536870912) {
            mVar2 = mVar;
            if (!composer.changed(mVar2)) {
                z13 = true;
            }
            boolean zChanged1111 = z13 | z215 | composer.changed(v0Var);
            if (((i8 & 896) ^ 384) > 256) {
                w1Var2 = w1Var;
                if (!composer.changed(w1Var2)) {
                    z14 = true;
                }
                z15 = zChanged1111 | z14;
                objO = composer.O();
                if (z15) {
                    a aVar1111111111110 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    composer.I(aVar1111111111110);
                    objO = aVar1111111111110;
                } else {
                    a aVar1111111111111 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                    composer.I(aVar1111111111111);
                    objO = aVar1111111111111;
                }
                p006j0.g0 g0Var1111111 = (p006j0.g0) objO;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                return g0Var1111111;
            }
            w1Var2 = w1Var;
            if ((i8 & 384) == 256) {
                z14 = true;
            } else {
                z14 = false;
            }
            z15 = zChanged1111 | z14;
            objO = composer.O();
            if (z15) {
                a aVar1111111111112 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                composer.I(aVar1111111111112);
                objO = aVar1111111111112;
            } else {
                a aVar1111111111113 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                composer.I(aVar1111111111113);
                objO = aVar1111111111113;
            }
            p006j0.g0 g0Var1111112 = (p006j0.g0) objO;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            return g0Var1111112;
        }
        mVar2 = mVar;
        if ((i7 & 805306368) == 536870912) {
            z13 = true;
        } else {
            z13 = false;
        }
        boolean zChanged1112 = z13 | z215 | composer.changed(v0Var);
        if (((i8 & 896) ^ 384) > 256) {
            w1Var2 = w1Var;
            if (!composer.changed(w1Var2)) {
                z14 = true;
            }
            z15 = zChanged1112 | z14;
            objO = composer.O();
            if (z15) {
                a aVar1111111111114 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                composer.I(aVar1111111111114);
                objO = aVar1111111111114;
            } else {
                a aVar1111111111115 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
                composer.I(aVar1111111111115);
                objO = aVar1111111111115;
            }
            p006j0.g0 g0Var1111113 = (p006j0.g0) objO;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            return g0Var1111113;
        }
        w1Var2 = w1Var;
        if ((i8 & 384) == 256) {
            z14 = true;
        } else {
            z14 = false;
        }
        z15 = zChanged1112 | z14;
        objO = composer.O();
        if (z15) {
            a aVar1111111111116 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
            composer.I(aVar1111111111116);
            objO = aVar1111111111116;
        } else {
            a aVar1111111111117 = new a(lazyListState, z8, r2Var, z6, function0, mVar2, eVar2, i6, p0Var, v0Var, w1Var2, bVar2, cVar2);
            composer.I(aVar1111111111117);
            objO = aVar1111111111117;
        }
        p006j0.g0 g0Var1111114 = (p006j0.g0) objO;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return g0Var1111114;
    }
}
