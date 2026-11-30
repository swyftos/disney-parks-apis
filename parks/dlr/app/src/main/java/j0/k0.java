package j0;

import android.os.Trace;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState;
import androidx.compose.foundation.x2;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.TuplesKt;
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
import p001d0.t1;
import p005k0.w1;
import p008n1.b3;
import p008n1.w3;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u008a\u0001\u0010\u0019\u001a\u00020\u00162\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0017\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014¢\u0006\u0002\b\u0017H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001as\u0010%\u001a\u00020$2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0003¢\u0006\u0004\b%\u0010&\u001a1\u0010/\u001a\u00020\u0016*\u00020'2\u0006\u0010)\u001a\u00020(2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100¨\u00061"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "state", "Lj0/f1;", "slots", "Landroidx/compose/foundation/layout/s2;", "contentPadding", "", "reverseLayout", "isVertical", "Ld0/w0;", "flingBehavior", "userScrollEnabled", "Landroidx/compose/foundation/OverscrollEffect;", "overscrollEffect", "Landroidx/compose/foundation/layout/j$m;", "verticalArrangement", "Landroidx/compose/foundation/layout/j$e;", "horizontalArrangement", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/grid/LazyGridScope;", "", "Lkotlin/ExtensionFunctionType;", "content", "b", "(Landroidx/compose/ui/e;Landroidx/compose/foundation/lazy/grid/LazyGridState;Lj0/f1;Landroidx/compose/foundation/layout/s2;ZZLd0/w0;ZLandroidx/compose/foundation/OverscrollEffect;Landroidx/compose/foundation/layout/j$m;Landroidx/compose/foundation/layout/j$e;Lkotlin/jvm/functions/Function1;Ln1/m;III)V", "Lkotlin/Function0;", "Lj0/x;", "itemProviderLambda", "Lkotlinx/coroutines/p0;", "coroutineScope", "Landroidx/compose/ui/graphics/v0;", "graphicsContext", "Lk0/w1;", "stickyItemsScrollBehavior", "Lk0/g0;", "f", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/grid/LazyGridState;Lj0/f1;Landroidx/compose/foundation/layout/s2;ZZLandroidx/compose/foundation/layout/j$e;Landroidx/compose/foundation/layout/j$m;Lkotlinx/coroutines/p0;Landroidx/compose/ui/graphics/v0;Lk0/w1;Ln1/m;II)Lk0/g0;", "Landroidx/compose/foundation/lazy/layout/a;", "Ld0/j1;", "orientation", "", "Lj0/t0;", "visibleItemsList", "Lj0/w0;", "measuredLineProvider", "e", "(Landroidx/compose/foundation/lazy/layout/a;Ld0/j1;Ljava/util/List;Lj0/w0;)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyGrid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGrid.kt\nandroidx/compose/foundation/lazy/grid/LazyGridKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n*L\n1#1,458:1\n113#2:459\n607#3:460\n604#3,6:461\n1282#4,3:467\n1285#4,3:471\n1282#4,6:476\n605#5:470\n75#6:474\n75#6:475\n27#7,5:482\n*S KotlinDebug\n*F\n+ 1 LazyGrid.kt\nandroidx/compose/foundation/lazy/grid/LazyGridKt\n*L\n67#1:459\n89#1:460\n89#1:461,6\n89#1:467,3\n89#1:471,3\n181#1:476,6\n89#1:470\n90#1:474\n91#1:475\n441#1:482,5\n*E\n"})
public final class k0 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyGrid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGrid.kt\nandroidx/compose/foundation/lazy/grid/LazyGridKt$rememberLazyGridMeasurePolicy$1$1\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 6 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,458:1\n109#2,5:459\n109#2,5:464\n32#3:469\n32#3:471\n80#4:470\n80#4:472\n604#5,7:473\n35#6,5:480\n*S KotlinDebug\n*F\n+ 1 LazyGrid.kt\nandroidx/compose/foundation/lazy/grid/LazyGridKt$rememberLazyGridMeasurePolicy$1$1\n*L\n241#1:459,5\n246#1:464,5\n263#1:469\n270#1:471\n263#1:470\n270#1:472\n354#1:473,7\n338#1:480,5\n*E\n"})
    static final class a implements p005k0.g0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ LazyGridState f16321a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f16322b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ s2 f16323c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f16324d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0<x> f16325e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ f1 f16326f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.j.m f16327g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.j.e f16328h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.p0 f16329i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.v0 f16330j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ w1 f16331k;

        /* JADX INFO: renamed from: j0.k0$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J_\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"j0/k0$a$a", "Lj0/u0;", "", "index", "", "key", "contentType", "crossAxisSize", "mainAxisSpacing", "", "Landroidx/compose/ui/layout/v;", "placeables", "Lx3/b;", "constraints", "lane", "span", "Lj0/t0;", "c", "(ILjava/lang/Object;Ljava/lang/Object;IILjava/util/List;JII)Lj0/t0;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class C0199a extends u0 {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ p005k0.h0 f16332e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ LazyGridState f16333f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ boolean f16334g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ boolean f16335h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ int f16336i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ int f16337j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ long f16338k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0199a(x xVar, p005k0.h0 h0Var, int i6, LazyGridState lazyGridState, boolean z5, boolean z6, int i7, int i8, long j6) {
                super(xVar, h0Var, i6);
                this.f16332e = h0Var;
                this.f16333f = lazyGridState;
                this.f16334g = z5;
                this.f16335h = z6;
                this.f16336i = i7;
                this.f16337j = i8;
                this.f16338k = j6;
            }

            @Override // j0.u0
            public t0 c(int index, Object key, Object contentType, int crossAxisSize, int mainAxisSpacing, List<? extends androidx.compose.ui.layout.v> placeables, long constraints, int lane, int span) {
                return new t0(index, key, this.f16334g, crossAxisSize, mainAxisSpacing, this.f16335h, this.f16332e.getLayoutDirection(), this.f16336i, this.f16337j, placeables, this.f16338k, contentType, this.f16333f.getItemAnimator$foundation_release(), constraints, lane, span, null);
            }
        }

        @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J;\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"j0/k0$a$b", "Lj0/w0;", "", "index", "", "Lj0/t0;", "items", "", "Lj0/c;", "spans", "mainAxisSpacing", "Lj0/v0;", "b", "(I[Lj0/t0;Ljava/util/List;I)Lj0/v0;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class b extends w0 {

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ boolean f16339g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ e1 f16340h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(boolean z5, e1 e1Var, int i6, int i7, C0199a c0199a, i1 i1Var) {
                super(z5, e1Var, i6, i7, c0199a, i1Var);
                this.f16339g = z5;
                this.f16340h = e1Var;
            }

            @Override // j0.w0
            public v0 b(int index, t0[] items, List<c> spans, int mainAxisSpacing) {
                return new v0(index, items, this.f16340h, spans, this.f16339g, mainAxisSpacing);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(LazyGridState lazyGridState, boolean z5, s2 s2Var, boolean z6, Function0<? extends x> function0, f1 f1Var, androidx.compose.foundation.layout.j.m mVar, androidx.compose.foundation.layout.j.e eVar, kotlinx.coroutines.p0 p0Var, androidx.compose.ui.graphics.v0 v0Var, w1 w1Var) {
            this.f16321a = lazyGridState;
            this.f16322b = z5;
            this.f16323c = s2Var;
            this.f16324d = z6;
            this.f16325e = function0;
            this.f16326f = f1Var;
            this.f16327g = mVar;
            this.f16328h = eVar;
            this.f16329i = p0Var;
            this.f16330j = v0Var;
            this.f16331k = w1Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ArrayList e(i1 i1Var, b bVar, int i6) {
            i1.c cVarD = i1Var.d(i6);
            int firstItemIndex = cVarD.getFirstItemIndex();
            ArrayList arrayList = new ArrayList(cVarD.b().size());
            List<c> listB = cVarD.b();
            int size = listB.size();
            int i7 = 0;
            for (int i8 = 0; i8 < size; i8++) {
                int iD = c.d(listB.get(i8).getPackedValue());
                arrayList.add(TuplesKt.to(Integer.valueOf(firstItemIndex), x3.b.a(bVar.a(i7, iD))));
                firstItemIndex++;
                i7 += iD;
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int f(i1 i1Var, int i6) {
            return i1Var.e(i6);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final x2.e0 g(p005k0.h0 h0Var, long j6, int i6, int i7, int i8, int i9, Function1 function1) {
            return h0Var.E1(x3.c.g(j6, i8 + i6), x3.c.f(j6, i9 + i7), MapsKt.emptyMap(), function1);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX WARN: Type inference failed for: r3v11, types: [j0.i0] */
        @Override // p005k0.g0
        public final x2.e0 a(final p005k0.h0 h0Var, final long j6) throws KotlinNothingValueException {
            float spacing;
            long jD;
            int iE;
            int firstVisibleItemScrollOffset;
            p005k0.n1.a(this.f16321a.m14getMeasurementScopeInvalidatorzYiylxw$foundation_release());
            boolean z5 = this.f16321a.getHasLookaheadOccurred() || h0Var.m1();
            androidx.compose.foundation.x.a(j6, this.f16322b ? p001d0.j1.Vertical : p001d0.j1.Horizontal);
            int iR1 = this.f16322b ? h0Var.r1(this.f16323c.c(h0Var.getLayoutDirection())) : h0Var.r1(p2.k(this.f16323c, h0Var.getLayoutDirection()));
            int iR2 = this.f16322b ? h0Var.r1(this.f16323c.b(h0Var.getLayoutDirection())) : h0Var.r1(p2.j(this.f16323c, h0Var.getLayoutDirection()));
            int iR3 = h0Var.r1(this.f16323c.getTop());
            int iR4 = h0Var.r1(this.f16323c.getBottom());
            final int i6 = iR3 + iR4;
            final int i7 = iR1 + iR2;
            boolean z6 = this.f16322b;
            int i8 = z6 ? i6 : i7;
            if (z6 && !this.f16324d) {
                iR2 = iR3;
            } else if (z6 && this.f16324d) {
                iR2 = iR4;
            } else if (!z6 && !this.f16324d) {
                iR2 = iR1;
            }
            int i9 = i8 - iR2;
            long jI = x3.c.i(j6, -i7, -i6);
            x xVar = (x) this.f16325e.invoke();
            final i1 i1VarH = xVar.h();
            e1 e1VarA = this.f16326f.a(h0Var, jI);
            int length = e1VarA.getSizes().length;
            i1VarH.j(length);
            if (this.f16322b) {
                androidx.compose.foundation.layout.j.m mVar = this.f16327g;
                if (mVar == null) {
                    g0.e.b("null verticalArrangement when isVertical == true");
                    throw new KotlinNothingValueException();
                }
                spacing = mVar.getSpacing();
            } else {
                androidx.compose.foundation.layout.j.e eVar = this.f16328h;
                if (eVar == null) {
                    g0.e.b("null horizontalArrangement when isVertical == false");
                    throw new KotlinNothingValueException();
                }
                spacing = eVar.getSpacing();
            }
            int iR5 = h0Var.r1(spacing);
            int itemCount = xVar.getItemCount();
            int iK = this.f16322b ? x3.b.k(j6) - i6 : x3.b.l(j6) - i7;
            if (!this.f16324d || iK > 0) {
                jD = x3.n.d((((long) iR1) << 32) | (((long) iR3) & 4294967295L));
            } else {
                boolean z7 = this.f16322b;
                if (!z7) {
                    iR1 += iK;
                }
                if (z7) {
                    iR3 += iK;
                }
                jD = x3.n.d((((long) iR1) << 32) | (((long) iR3) & 4294967295L));
            }
            int i10 = iR2;
            C0199a c0199a = new C0199a(xVar, h0Var, iR5, this.f16321a, this.f16322b, this.f16324d, i10, i9, jD);
            final b bVar = new b(this.f16322b, e1VarA, itemCount, iR5, c0199a, i1VarH);
            Function1 function1 = new Function1() { // from class: j0.h0
                public final Object invoke(Object obj) {
                    return k0.a.e(i1VarH, bVar, ((Integer) obj).intValue());
                }
            };
            ?? r6 = new Function1() { // from class: j0.i0
                public final Object invoke(Object obj) {
                    return Integer.valueOf(k0.a.f(i1VarH, ((Integer) obj).intValue()));
                }
            };
            androidx.compose.runtime.snapshots.g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
            LazyGridState lazyGridState = this.f16321a;
            androidx.compose.runtime.snapshots.g gVarD = companion.d();
            Function1<Object, Unit> function1G = gVarD != null ? gVarD.g() : null;
            androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
            try {
                int iUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release = lazyGridState.updateScrollPositionIfTheFirstItemWasMoved$foundation_release(xVar, lazyGridState.getFirstVisibleItemIndex());
                if (iUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release < itemCount || itemCount <= 0) {
                    iE = i1VarH.e(iUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release);
                    firstVisibleItemScrollOffset = lazyGridState.getFirstVisibleItemScrollOffset();
                } else {
                    iE = i1VarH.e(itemCount - 1);
                    firstVisibleItemScrollOffset = 0;
                }
                int i11 = iE;
                Unit unit = Unit.INSTANCE;
                companion.l(gVarD, gVarE, function1G);
                s0 s0VarI = r0.i(itemCount, bVar, c0199a, iK, i10, i9, iR5, i11, firstVisibleItemScrollOffset, (h0Var.m1() || !z5) ? this.f16321a.getScrollToBeConsumed() : this.f16321a.getScrollDeltaBetweenPasses$foundation_release(), jI, this.f16322b, this.f16327g, this.f16328h, this.f16324d, h0Var, this.f16321a.getItemAnimator$foundation_release(), length, p005k0.o.a(xVar, this.f16321a.getPinnedItems(), this.f16321a.getBeyondBoundsInfo()), z5, h0Var.m1(), this.f16321a.getApproachLayoutInfo(), this.f16329i, this.f16321a.m15getPlacementScopeInvalidatorzYiylxw$foundation_release(), this.f16330j, function1, r6, this.f16331k, new Function3() { // from class: j0.j0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return k0.a.g(h0Var, j6, i7, i6, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), (Function1) obj3);
                    }
                });
                LazyGridState.applyMeasureResult$foundation_release$default(this.f16321a, s0VarI, h0Var.m1(), false, 4, null);
                Object prefetchStrategy = this.f16321a.getPrefetchStrategy();
                androidx.compose.foundation.lazy.layout.a aVar = prefetchStrategy instanceof androidx.compose.foundation.lazy.layout.a ? (androidx.compose.foundation.lazy.layout.a) prefetchStrategy : null;
                if (aVar != null) {
                    k0.e(aVar, s0VarI.getOrientation(), s0VarI.h(), bVar);
                }
                return s0VarI;
            } catch (Throwable th) {
                companion.l(gVarD, gVarE, function1G);
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0119  */
    /* JADX WARN: Code duplicated, block: B:103:0x011e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0122  */
    /* JADX WARN: Code duplicated, block: B:107:0x012a  */
    /* JADX WARN: Code duplicated, block: B:108:0x012d  */
    /* JADX WARN: Code duplicated, block: B:112:0x0135  */
    /* JADX WARN: Code duplicated, block: B:113:0x013c  */
    /* JADX WARN: Code duplicated, block: B:115:0x0140  */
    /* JADX WARN: Code duplicated, block: B:117:0x0148  */
    /* JADX WARN: Code duplicated, block: B:118:0x014b  */
    /* JADX WARN: Code duplicated, block: B:120:0x0150  */
    /* JADX WARN: Code duplicated, block: B:123:0x0158  */
    /* JADX WARN: Code duplicated, block: B:125:0x015d  */
    /* JADX WARN: Code duplicated, block: B:127:0x0161  */
    /* JADX WARN: Code duplicated, block: B:130:0x0168  */
    /* JADX WARN: Code duplicated, block: B:134:0x0178  */
    /* JADX WARN: Code duplicated, block: B:138:0x0181  */
    /* JADX WARN: Code duplicated, block: B:141:0x018a  */
    /* JADX WARN: Code duplicated, block: B:143:0x0191  */
    /* JADX WARN: Code duplicated, block: B:150:0x01a6 A[PHI: r2 r3 r4 r11
  0x01a6: PHI (r2v17 androidx.compose.ui.e) = (r2v10 androidx.compose.ui.e), (r2v20 androidx.compose.ui.e) binds: [B:161:0x01c3, B:149:0x01a3] A[DONT_GENERATE, DONT_INLINE]
  0x01a6: PHI (r3v17 androidx.compose.foundation.layout.s2) = (r3v5 androidx.compose.foundation.layout.s2), (r3v18 androidx.compose.foundation.layout.s2) binds: [B:161:0x01c3, B:149:0x01a3] A[DONT_GENERATE, DONT_INLINE]
  0x01a6: PHI (r4v19 boolean) = (r4v13 boolean), (r4v20 boolean) binds: [B:161:0x01c3, B:149:0x01a3] A[DONT_GENERATE, DONT_INLINE]
  0x01a6: PHI (r11v34 int) = (r11v23 int), (r11v35 int) binds: [B:161:0x01c3, B:149:0x01a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:151:0x01aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:152:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:153:0x01af  */
    /* JADX WARN: Code duplicated, block: B:155:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:156:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:159:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:162:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:165:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:168:0x0204  */
    /* JADX WARN: Code duplicated, block: B:171:0x0229  */
    /* JADX WARN: Code duplicated, block: B:172:0x0230  */
    /* JADX WARN: Code duplicated, block: B:175:0x025d  */
    /* JADX WARN: Code duplicated, block: B:177:0x0261  */
    /* JADX WARN: Code duplicated, block: B:179:0x0266  */
    /* JADX WARN: Code duplicated, block: B:181:0x027f  */
    /* JADX WARN: Code duplicated, block: B:184:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:186:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:189:0x0307  */
    /* JADX WARN: Code duplicated, block: B:191:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x008e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0093  */
    /* JADX WARN: Code duplicated, block: B:53:0x0097  */
    /* JADX WARN: Code duplicated, block: B:55:0x009f  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:61:0x00af  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:77:0x00da  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:92:0x0100  */
    /* JADX WARN: Code duplicated, block: B:94:0x0104  */
    /* JADX WARN: Code duplicated, block: B:96:0x010c  */
    /* JADX WARN: Code duplicated, block: B:97:0x010f  */
    public static final void b(@Nullable androidx.compose.ui.e eVar, @NotNull final LazyGridState lazyGridState, @NotNull final f1 f1Var, @Nullable s2 s2Var, boolean z5, final boolean z6, @Nullable p001d0.w0 w0Var, final boolean z7, @Nullable final OverscrollEffect overscrollEffect, @NotNull final androidx.compose.foundation.layout.j.m mVar, @NotNull final androidx.compose.foundation.layout.j.e eVar2, @NotNull final Function1<? super LazyGridScope, Unit> function1, @Nullable p008n1.m mVar2, final int i6, final int i7, final int i8) {
        androidx.compose.ui.e eVar3;
        int i9;
        s2 s2Var2;
        int i10;
        boolean z8;
        int i11;
        int i12;
        p001d0.w0 w0Var2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z9;
        final s2 s2Var3;
        final boolean z10;
        final androidx.compose.ui.e eVar4;
        final p001d0.w0 w0Var3;
        w3 w3VarC;
        androidx.compose.ui.e eVar5;
        s2 s2VarE;
        boolean z11;
        p001d0.w0 w0VarA;
        int i19;
        int i20;
        Object objN;
        w1 w1VarA;
        p001d0.j1 j1Var;
        p001d0.j1 j1Var2;
        androidx.compose.ui.e eVarB;
        int i21;
        p008n1.m mVarA = mVar2.A(708740370);
        int i22 = i8 & 1;
        if (i22 != 0) {
            i9 = i6 | 6;
            eVar3 = eVar;
        } else if ((i6 & 6) == 0) {
            eVar3 = eVar;
            i9 = (mVarA.changed(eVar3) ? 4 : 2) | i6;
        } else {
            eVar3 = eVar;
            i9 = i6;
        }
        if ((i8 & 2) != 0) {
            i9 |= 48;
        } else if ((i6 & 48) == 0) {
            i9 |= mVarA.changed(lazyGridState) ? 32 : 16;
        }
        if ((i8 & 4) != 0) {
            i9 |= 384;
        } else if ((i6 & 384) == 0) {
            i9 |= (i6 & 512) == 0 ? mVarA.changed(f1Var) : mVarA.P(f1Var) ? 256 : 128;
        }
        int i23 = i8 & 8;
        if (i23 == 0) {
            if ((i6 & 3072) == 0) {
                s2Var2 = s2Var;
                i9 |= mVarA.changed(s2Var2) ? 2048 : 1024;
            }
            i10 = i8 & 16;
            if (i10 != 0) {
                if ((i6 & 24576) == 0) {
                    z8 = z5;
                    if (mVarA.t(z8)) {
                        i11 = 16384;
                    } else {
                        i11 = 8192;
                    }
                    i9 |= i11;
                }
                if ((i8 & 32) != 0) {
                    i9 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (mVarA.t(z6)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i9 |= i12;
                }
                if ((i6 & 1572864) == 0) {
                    w0Var2 = w0Var;
                    if ((i8 & 64) == 0 || !mVarA.changed(w0Var2)) {
                        i21 = 524288;
                    } else {
                        i21 = 1048576;
                    }
                    i9 |= i21;
                } else {
                    w0Var2 = w0Var;
                }
                if ((i8 & 128) != 0) {
                    i9 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (mVarA.t(z7)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i9 |= i13;
                }
                if ((i8 & 256) != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (mVarA.changed(overscrollEffect)) {
                            i14 = 67108864;
                        } else {
                            i14 = 33554432;
                        }
                        i9 |= i14;
                    }
                    if ((i8 & 512) != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (mVarA.changed(mVar)) {
                                i15 = 536870912;
                            } else {
                                i15 = 268435456;
                            }
                            i9 |= i15;
                        }
                        if ((i8 & 1024) != 0) {
                            i16 = i7 | 6;
                        } else if ((i7 & 6) == 0) {
                            if (mVarA.changed(eVar2)) {
                                i17 = 4;
                            } else {
                                i17 = 2;
                            }
                            i16 = i7 | i17;
                        } else {
                            i16 = i7;
                        }
                        if ((i8 & 2048) != 0) {
                            i16 |= 48;
                        } else if ((i7 & 48) == 0) {
                            i16 |= mVarA.P(function1) ? 32 : 16;
                        }
                        i18 = i16;
                        if ((i9 & 306783379) == 306783378 || (i18 & 19) != 18) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (mVarA.e(z9, i9 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0 || mVarA.p()) {
                                if (i22 != 0) {
                                    eVar5 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar5 = eVar3;
                                }
                                if (i23 != 0) {
                                    s2VarE = p2.e(x3.h.h(0));
                                } else {
                                    s2VarE = s2Var2;
                                }
                                z11 = i10 == 0 ? z8 : false;
                                if ((i8 & 64) != 0) {
                                    w0VarA = t1.f10934a.a(mVarA, 6);
                                    i19 = i9 & (-3670017);
                                }
                                mVarA.H();
                                if (p008n1.w.P()) {
                                    p008n1.w.Y(708740370, i19, i18, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:83)");
                                }
                                i20 = (i19 >> 3) & 14;
                                Function0<x> function0C = c0.c(lazyGridState, function1, mVarA, (i18 & 112) | i20);
                                int i24 = i19 >> 9;
                                LazyLayoutSemanticState lazyLayoutSemanticStateA = r1.a(lazyGridState, z11, mVarA, (i24 & 112) | i20);
                                objN = mVarA.N();
                                if (objN == p008n1.m.INSTANCE.a()) {
                                    objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                                    mVarA.G(objN);
                                }
                                kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) objN;
                                androidx.compose.ui.graphics.v0 v0Var = (androidx.compose.ui.graphics.v0) mVarA.l(androidx.compose.ui.platform.g1.i());
                                if (((Boolean) mVarA.l(androidx.compose.ui.platform.g1.o())).booleanValue()) {
                                    w1VarA = null;
                                } else {
                                    w1VarA = w1.INSTANCE.a();
                                }
                                androidx.compose.ui.e eVar6 = eVar5;
                                int i25 = i19;
                                p005k0.g0 g0VarF = f(function0C, lazyGridState, f1Var, s2VarE, z11, z6, eVar2, mVar, p0Var, v0Var, w1VarA, mVarA, ((i18 << 18) & 3670016) | (524272 & i19) | ((i19 >> 6) & 29360128), 0);
                                s2 s2Var4 = s2VarE;
                                if (z6) {
                                    j1Var = p001d0.j1.Vertical;
                                } else {
                                    j1Var = p001d0.j1.Horizontal;
                                }
                                j1Var2 = j1Var;
                                if (z7) {
                                    mVarA.s(27343139);
                                    eVarB = androidx.compose.foundation.lazy.layout.d.b(androidx.compose.ui.e.INSTANCE, d.a(lazyGridState, mVarA, i20), lazyGridState.getBeyondBoundsInfo(), z11, j1Var2);
                                    mVarA.q();
                                } else {
                                    mVarA.s(27639344);
                                    mVarA.q();
                                    eVarB = androidx.compose.ui.e.INSTANCE;
                                }
                                boolean z12 = z11;
                                p001d0.w0 w0Var4 = w0VarA;
                                p005k0.Function0.b(function0C, x2.a(androidx.compose.foundation.lazy.layout.l.c(eVar6.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0C, lazyLayoutSemanticStateA, j1Var2, z7, z12, mVarA, (i24 & 57344) | ((i25 << 3) & 458752)).then(eVarB).then(lazyGridState.getItemAnimator$foundation_release().getModifier()), lazyGridState, j1Var2, z7, z12, w0Var4, lazyGridState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyGridState.getPrefetchState(), g0VarF, mVarA, 0, 0);
                                mVarA = mVarA;
                                if (p008n1.w.P()) {
                                    p008n1.w.X();
                                }
                                w0Var3 = w0Var4;
                                z10 = z12;
                                s2Var3 = s2Var4;
                                eVar4 = eVar6;
                            } else {
                                mVarA.n();
                                if ((i8 & 64) != 0) {
                                    i9 &= -3670017;
                                }
                                s2VarE = s2Var2;
                                z11 = z8;
                                eVar5 = eVar3;
                            }
                            i19 = i9;
                            w0VarA = w0Var2;
                            mVarA.H();
                            if (p008n1.w.P()) {
                                p008n1.w.Y(708740370, i19, i18, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:83)");
                            }
                            i20 = (i19 >> 3) & 14;
                            Function0<x> function0C2 = c0.c(lazyGridState, function1, mVarA, (i18 & 112) | i20);
                            int i26 = i19 >> 9;
                            LazyLayoutSemanticState lazyLayoutSemanticStateA2 = r1.a(lazyGridState, z11, mVarA, (i26 & 112) | i20);
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                                mVarA.G(objN);
                            }
                            kotlinx.coroutines.p0 p0Var2 = (kotlinx.coroutines.p0) objN;
                            androidx.compose.ui.graphics.v0 v0Var2 = (androidx.compose.ui.graphics.v0) mVarA.l(androidx.compose.ui.platform.g1.i());
                            if (((Boolean) mVarA.l(androidx.compose.ui.platform.g1.o())).booleanValue()) {
                                w1VarA = w1.INSTANCE.a();
                            } else {
                                w1VarA = null;
                            }
                            androidx.compose.ui.e eVar7 = eVar5;
                            int i27 = i19;
                            p005k0.g0 g0VarF2 = f(function0C2, lazyGridState, f1Var, s2VarE, z11, z6, eVar2, mVar, p0Var2, v0Var2, w1VarA, mVarA, ((i18 << 18) & 3670016) | (524272 & i19) | ((i19 >> 6) & 29360128), 0);
                            s2 s2Var5 = s2VarE;
                            if (z6) {
                                j1Var = p001d0.j1.Vertical;
                            } else {
                                j1Var = p001d0.j1.Horizontal;
                            }
                            j1Var2 = j1Var;
                            if (z7) {
                                mVarA.s(27343139);
                                eVarB = androidx.compose.foundation.lazy.layout.d.b(androidx.compose.ui.e.INSTANCE, d.a(lazyGridState, mVarA, i20), lazyGridState.getBeyondBoundsInfo(), z11, j1Var2);
                                mVarA.q();
                            } else {
                                mVarA.s(27639344);
                                mVarA.q();
                                eVarB = androidx.compose.ui.e.INSTANCE;
                            }
                            boolean z13 = z11;
                            p001d0.w0 w0Var5 = w0VarA;
                            p005k0.Function0.b(function0C2, x2.a(androidx.compose.foundation.lazy.layout.l.c(eVar7.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0C2, lazyLayoutSemanticStateA2, j1Var2, z7, z13, mVarA, (i26 & 57344) | ((i27 << 3) & 458752)).then(eVarB).then(lazyGridState.getItemAnimator$foundation_release().getModifier()), lazyGridState, j1Var2, z7, z13, w0Var5, lazyGridState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyGridState.getPrefetchState(), g0VarF2, mVarA, 0, 0);
                            mVarA = mVarA;
                            if (p008n1.w.P()) {
                                p008n1.w.X();
                            }
                            w0Var3 = w0Var5;
                            z10 = z13;
                            s2Var3 = s2Var5;
                            eVar4 = eVar7;
                        } else {
                            mVarA.n();
                            s2Var3 = s2Var2;
                            z10 = z8;
                            eVar4 = eVar3;
                            w0Var3 = w0Var2;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: j0.g0
                                public final Object invoke(Object obj, Object obj2) {
                                    return k0.c(eVar4, lazyGridState, f1Var, s2Var3, z10, z6, w0Var3, z7, overscrollEffect, mVar, eVar2, function1, i6, i7, i8, (p008n1.m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 805306368;
                    if ((i8 & 1024) != 0) {
                        i16 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (mVarA.changed(eVar2)) {
                            i17 = 4;
                        } else {
                            i17 = 2;
                        }
                        i16 = i7 | i17;
                    } else {
                        i16 = i7;
                    }
                    if ((i8 & 2048) != 0) {
                        i16 |= 48;
                    } else if ((i7 & 48) == 0) {
                        i16 |= mVarA.P(function1) ? 32 : 16;
                    }
                    i18 = i16;
                    if ((i9 & 306783379) == 306783378) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (mVarA.e(z9, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                eVar5 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar5 = eVar3;
                            }
                            if (i23 != 0) {
                                s2VarE = p2.e(x3.h.h(0));
                            } else {
                                s2VarE = s2Var2;
                            }
                            if (i10 == 0) {
                            }
                            if ((i8 & 64) != 0) {
                                w0VarA = t1.f10934a.a(mVarA, 6);
                                i19 = i9 & (-3670017);
                            } else {
                                i19 = i9;
                                w0VarA = w0Var2;
                            }
                        } else {
                            if (i22 != 0) {
                                eVar5 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar5 = eVar3;
                            }
                            if (i23 != 0) {
                                s2VarE = p2.e(x3.h.h(0));
                            } else {
                                s2VarE = s2Var2;
                            }
                            if (i10 == 0) {
                            }
                            if ((i8 & 64) != 0) {
                                w0VarA = t1.f10934a.a(mVarA, 6);
                                i19 = i9 & (-3670017);
                            } else {
                                i19 = i9;
                                w0VarA = w0Var2;
                            }
                        }
                        mVarA.H();
                        if (p008n1.w.P()) {
                            p008n1.w.Y(708740370, i19, i18, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:83)");
                        }
                        i20 = (i19 >> 3) & 14;
                        Function0<x> function0C3 = c0.c(lazyGridState, function1, mVarA, (i18 & 112) | i20);
                        int i28 = i19 >> 9;
                        LazyLayoutSemanticState lazyLayoutSemanticStateA3 = r1.a(lazyGridState, z11, mVarA, (i28 & 112) | i20);
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                            mVarA.G(objN);
                        }
                        kotlinx.coroutines.p0 p0Var3 = (kotlinx.coroutines.p0) objN;
                        androidx.compose.ui.graphics.v0 v0Var3 = (androidx.compose.ui.graphics.v0) mVarA.l(androidx.compose.ui.platform.g1.i());
                        if (((Boolean) mVarA.l(androidx.compose.ui.platform.g1.o())).booleanValue()) {
                            w1VarA = w1.INSTANCE.a();
                        } else {
                            w1VarA = null;
                        }
                        androidx.compose.ui.e eVar8 = eVar5;
                        int i29 = i19;
                        p005k0.g0 g0VarF3 = f(function0C3, lazyGridState, f1Var, s2VarE, z11, z6, eVar2, mVar, p0Var3, v0Var3, w1VarA, mVarA, ((i18 << 18) & 3670016) | (524272 & i19) | ((i19 >> 6) & 29360128), 0);
                        s2 s2Var6 = s2VarE;
                        if (z6) {
                            j1Var = p001d0.j1.Vertical;
                        } else {
                            j1Var = p001d0.j1.Horizontal;
                        }
                        j1Var2 = j1Var;
                        if (z7) {
                            mVarA.s(27343139);
                            eVarB = androidx.compose.foundation.lazy.layout.d.b(androidx.compose.ui.e.INSTANCE, d.a(lazyGridState, mVarA, i20), lazyGridState.getBeyondBoundsInfo(), z11, j1Var2);
                            mVarA.q();
                        } else {
                            mVarA.s(27639344);
                            mVarA.q();
                            eVarB = androidx.compose.ui.e.INSTANCE;
                        }
                        boolean z14 = z11;
                        p001d0.w0 w0Var6 = w0VarA;
                        p005k0.Function0.b(function0C3, x2.a(androidx.compose.foundation.lazy.layout.l.c(eVar8.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0C3, lazyLayoutSemanticStateA3, j1Var2, z7, z14, mVarA, (i28 & 57344) | ((i29 << 3) & 458752)).then(eVarB).then(lazyGridState.getItemAnimator$foundation_release().getModifier()), lazyGridState, j1Var2, z7, z14, w0Var6, lazyGridState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyGridState.getPrefetchState(), g0VarF3, mVarA, 0, 0);
                        mVarA = mVarA;
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        w0Var3 = w0Var6;
                        z10 = z14;
                        s2Var3 = s2Var6;
                        eVar4 = eVar8;
                    } else {
                        mVarA.n();
                        s2Var3 = s2Var2;
                        z10 = z8;
                        eVar4 = eVar3;
                        w0Var3 = w0Var2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: j0.g0
                            public final Object invoke(Object obj, Object obj2) {
                                return k0.c(eVar4, lazyGridState, f1Var, s2Var3, z10, z6, w0Var3, z7, overscrollEffect, mVar, eVar2, function1, i6, i7, i8, (p008n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 100663296;
                if ((i8 & 512) != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (mVarA.changed(mVar)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                        i9 |= i15;
                    }
                    if ((i8 & 1024) != 0) {
                        i16 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (mVarA.changed(eVar2)) {
                            i17 = 4;
                        } else {
                            i17 = 2;
                        }
                        i16 = i7 | i17;
                    } else {
                        i16 = i7;
                    }
                    if ((i8 & 2048) != 0) {
                        i16 |= 48;
                    } else if ((i7 & 48) == 0) {
                        i16 |= mVarA.P(function1) ? 32 : 16;
                    }
                    i18 = i16;
                    if ((i9 & 306783379) == 306783378) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (mVarA.e(z9, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                eVar5 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar5 = eVar3;
                            }
                            if (i23 != 0) {
                                s2VarE = p2.e(x3.h.h(0));
                            } else {
                                s2VarE = s2Var2;
                            }
                            if (i10 == 0) {
                            }
                            if ((i8 & 64) != 0) {
                                w0VarA = t1.f10934a.a(mVarA, 6);
                                i19 = i9 & (-3670017);
                            } else {
                                i19 = i9;
                                w0VarA = w0Var2;
                            }
                        } else {
                            if (i22 != 0) {
                                eVar5 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar5 = eVar3;
                            }
                            if (i23 != 0) {
                                s2VarE = p2.e(x3.h.h(0));
                            } else {
                                s2VarE = s2Var2;
                            }
                            if (i10 == 0) {
                            }
                            if ((i8 & 64) != 0) {
                                w0VarA = t1.f10934a.a(mVarA, 6);
                                i19 = i9 & (-3670017);
                            } else {
                                i19 = i9;
                                w0VarA = w0Var2;
                            }
                        }
                        mVarA.H();
                        if (p008n1.w.P()) {
                            p008n1.w.Y(708740370, i19, i18, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:83)");
                        }
                        i20 = (i19 >> 3) & 14;
                        Function0<x> function0C4 = c0.c(lazyGridState, function1, mVarA, (i18 & 112) | i20);
                        int i210 = i19 >> 9;
                        LazyLayoutSemanticState lazyLayoutSemanticStateA4 = r1.a(lazyGridState, z11, mVarA, (i210 & 112) | i20);
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                            mVarA.G(objN);
                        }
                        kotlinx.coroutines.p0 p0Var4 = (kotlinx.coroutines.p0) objN;
                        androidx.compose.ui.graphics.v0 v0Var4 = (androidx.compose.ui.graphics.v0) mVarA.l(androidx.compose.ui.platform.g1.i());
                        if (((Boolean) mVarA.l(androidx.compose.ui.platform.g1.o())).booleanValue()) {
                            w1VarA = w1.INSTANCE.a();
                        } else {
                            w1VarA = null;
                        }
                        androidx.compose.ui.e eVar9 = eVar5;
                        int i211 = i19;
                        p005k0.g0 g0VarF4 = f(function0C4, lazyGridState, f1Var, s2VarE, z11, z6, eVar2, mVar, p0Var4, v0Var4, w1VarA, mVarA, ((i18 << 18) & 3670016) | (524272 & i19) | ((i19 >> 6) & 29360128), 0);
                        s2 s2Var7 = s2VarE;
                        if (z6) {
                            j1Var = p001d0.j1.Vertical;
                        } else {
                            j1Var = p001d0.j1.Horizontal;
                        }
                        j1Var2 = j1Var;
                        if (z7) {
                            mVarA.s(27343139);
                            eVarB = androidx.compose.foundation.lazy.layout.d.b(androidx.compose.ui.e.INSTANCE, d.a(lazyGridState, mVarA, i20), lazyGridState.getBeyondBoundsInfo(), z11, j1Var2);
                            mVarA.q();
                        } else {
                            mVarA.s(27639344);
                            mVarA.q();
                            eVarB = androidx.compose.ui.e.INSTANCE;
                        }
                        boolean z15 = z11;
                        p001d0.w0 w0Var7 = w0VarA;
                        p005k0.Function0.b(function0C4, x2.a(androidx.compose.foundation.lazy.layout.l.c(eVar9.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0C4, lazyLayoutSemanticStateA4, j1Var2, z7, z15, mVarA, (i210 & 57344) | ((i211 << 3) & 458752)).then(eVarB).then(lazyGridState.getItemAnimator$foundation_release().getModifier()), lazyGridState, j1Var2, z7, z15, w0Var7, lazyGridState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyGridState.getPrefetchState(), g0VarF4, mVarA, 0, 0);
                        mVarA = mVarA;
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        w0Var3 = w0Var7;
                        z10 = z15;
                        s2Var3 = s2Var7;
                        eVar4 = eVar9;
                    } else {
                        mVarA.n();
                        s2Var3 = s2Var2;
                        z10 = z8;
                        eVar4 = eVar3;
                        w0Var3 = w0Var2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: j0.g0
                            public final Object invoke(Object obj, Object obj2) {
                                return k0.c(eVar4, lazyGridState, f1Var, s2Var3, z10, z6, w0Var3, z7, overscrollEffect, mVar, eVar2, function1, i6, i7, i8, (p008n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i8 & 1024) != 0) {
                    i16 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.changed(eVar2)) {
                        i17 = 4;
                    } else {
                        i17 = 2;
                    }
                    i16 = i7 | i17;
                } else {
                    i16 = i7;
                }
                if ((i8 & 2048) != 0) {
                    i16 |= 48;
                } else if ((i7 & 48) == 0) {
                    i16 |= mVarA.P(function1) ? 32 : 16;
                }
                i18 = i16;
                if ((i9 & 306783379) == 306783378) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (mVarA.e(z9, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            eVar5 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar5 = eVar3;
                        }
                        if (i23 != 0) {
                            s2VarE = p2.e(x3.h.h(0));
                        } else {
                            s2VarE = s2Var2;
                        }
                        if (i10 == 0) {
                        }
                        if ((i8 & 64) != 0) {
                            w0VarA = t1.f10934a.a(mVarA, 6);
                            i19 = i9 & (-3670017);
                        } else {
                            i19 = i9;
                            w0VarA = w0Var2;
                        }
                    } else {
                        if (i22 != 0) {
                            eVar5 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar5 = eVar3;
                        }
                        if (i23 != 0) {
                            s2VarE = p2.e(x3.h.h(0));
                        } else {
                            s2VarE = s2Var2;
                        }
                        if (i10 == 0) {
                        }
                        if ((i8 & 64) != 0) {
                            w0VarA = t1.f10934a.a(mVarA, 6);
                            i19 = i9 & (-3670017);
                        } else {
                            i19 = i9;
                            w0VarA = w0Var2;
                        }
                    }
                    mVarA.H();
                    if (p008n1.w.P()) {
                        p008n1.w.Y(708740370, i19, i18, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:83)");
                    }
                    i20 = (i19 >> 3) & 14;
                    Function0<x> function0C5 = c0.c(lazyGridState, function1, mVarA, (i18 & 112) | i20);
                    int i212 = i19 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateA5 = r1.a(lazyGridState, z11, mVarA, (i212 & 112) | i20);
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                        mVarA.G(objN);
                    }
                    kotlinx.coroutines.p0 p0Var5 = (kotlinx.coroutines.p0) objN;
                    androidx.compose.ui.graphics.v0 v0Var5 = (androidx.compose.ui.graphics.v0) mVarA.l(androidx.compose.ui.platform.g1.i());
                    if (((Boolean) mVarA.l(androidx.compose.ui.platform.g1.o())).booleanValue()) {
                        w1VarA = w1.INSTANCE.a();
                    } else {
                        w1VarA = null;
                    }
                    androidx.compose.ui.e eVar10 = eVar5;
                    int i213 = i19;
                    p005k0.g0 g0VarF5 = f(function0C5, lazyGridState, f1Var, s2VarE, z11, z6, eVar2, mVar, p0Var5, v0Var5, w1VarA, mVarA, ((i18 << 18) & 3670016) | (524272 & i19) | ((i19 >> 6) & 29360128), 0);
                    s2 s2Var8 = s2VarE;
                    if (z6) {
                        j1Var = p001d0.j1.Vertical;
                    } else {
                        j1Var = p001d0.j1.Horizontal;
                    }
                    j1Var2 = j1Var;
                    if (z7) {
                        mVarA.s(27343139);
                        eVarB = androidx.compose.foundation.lazy.layout.d.b(androidx.compose.ui.e.INSTANCE, d.a(lazyGridState, mVarA, i20), lazyGridState.getBeyondBoundsInfo(), z11, j1Var2);
                        mVarA.q();
                    } else {
                        mVarA.s(27639344);
                        mVarA.q();
                        eVarB = androidx.compose.ui.e.INSTANCE;
                    }
                    boolean z16 = z11;
                    p001d0.w0 w0Var8 = w0VarA;
                    p005k0.Function0.b(function0C5, x2.a(androidx.compose.foundation.lazy.layout.l.c(eVar10.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0C5, lazyLayoutSemanticStateA5, j1Var2, z7, z16, mVarA, (i212 & 57344) | ((i213 << 3) & 458752)).then(eVarB).then(lazyGridState.getItemAnimator$foundation_release().getModifier()), lazyGridState, j1Var2, z7, z16, w0Var8, lazyGridState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyGridState.getPrefetchState(), g0VarF5, mVarA, 0, 0);
                    mVarA = mVarA;
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    w0Var3 = w0Var8;
                    z10 = z16;
                    s2Var3 = s2Var8;
                    eVar4 = eVar10;
                } else {
                    mVarA.n();
                    s2Var3 = s2Var2;
                    z10 = z8;
                    eVar4 = eVar3;
                    w0Var3 = w0Var2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: j0.g0
                        public final Object invoke(Object obj, Object obj2) {
                            return k0.c(eVar4, lazyGridState, f1Var, s2Var3, z10, z6, w0Var3, z7, overscrollEffect, mVar, eVar2, function1, i6, i7, i8, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 24576;
            z8 = z5;
            if ((i8 & 32) != 0) {
                i9 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (mVarA.t(z6)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i9 |= i12;
            }
            if ((i6 & 1572864) == 0) {
                w0Var2 = w0Var;
                if ((i8 & 64) == 0) {
                    i21 = 524288;
                } else {
                    i21 = 524288;
                }
                i9 |= i21;
            } else {
                w0Var2 = w0Var;
            }
            if ((i8 & 128) != 0) {
                i9 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (mVarA.t(z7)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i9 |= i13;
            }
            if ((i8 & 256) != 0) {
                if ((i6 & 100663296) == 0) {
                    if (mVarA.changed(overscrollEffect)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i9 |= i14;
                }
                if ((i8 & 512) != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (mVarA.changed(mVar)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                        i9 |= i15;
                    }
                    if ((i8 & 1024) != 0) {
                        i16 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (mVarA.changed(eVar2)) {
                            i17 = 4;
                        } else {
                            i17 = 2;
                        }
                        i16 = i7 | i17;
                    } else {
                        i16 = i7;
                    }
                    if ((i8 & 2048) != 0) {
                        i16 |= 48;
                    } else if ((i7 & 48) == 0) {
                        i16 |= mVarA.P(function1) ? 32 : 16;
                    }
                    i18 = i16;
                    if ((i9 & 306783379) == 306783378) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (mVarA.e(z9, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                eVar5 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar5 = eVar3;
                            }
                            if (i23 != 0) {
                                s2VarE = p2.e(x3.h.h(0));
                            } else {
                                s2VarE = s2Var2;
                            }
                            if (i10 == 0) {
                            }
                            if ((i8 & 64) != 0) {
                                w0VarA = t1.f10934a.a(mVarA, 6);
                                i19 = i9 & (-3670017);
                            } else {
                                i19 = i9;
                                w0VarA = w0Var2;
                            }
                        } else {
                            if (i22 != 0) {
                                eVar5 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar5 = eVar3;
                            }
                            if (i23 != 0) {
                                s2VarE = p2.e(x3.h.h(0));
                            } else {
                                s2VarE = s2Var2;
                            }
                            if (i10 == 0) {
                            }
                            if ((i8 & 64) != 0) {
                                w0VarA = t1.f10934a.a(mVarA, 6);
                                i19 = i9 & (-3670017);
                            } else {
                                i19 = i9;
                                w0VarA = w0Var2;
                            }
                        }
                        mVarA.H();
                        if (p008n1.w.P()) {
                            p008n1.w.Y(708740370, i19, i18, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:83)");
                        }
                        i20 = (i19 >> 3) & 14;
                        Function0<x> function0C6 = c0.c(lazyGridState, function1, mVarA, (i18 & 112) | i20);
                        int i214 = i19 >> 9;
                        LazyLayoutSemanticState lazyLayoutSemanticStateA6 = r1.a(lazyGridState, z11, mVarA, (i214 & 112) | i20);
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                            mVarA.G(objN);
                        }
                        kotlinx.coroutines.p0 p0Var6 = (kotlinx.coroutines.p0) objN;
                        androidx.compose.ui.graphics.v0 v0Var6 = (androidx.compose.ui.graphics.v0) mVarA.l(androidx.compose.ui.platform.g1.i());
                        if (((Boolean) mVarA.l(androidx.compose.ui.platform.g1.o())).booleanValue()) {
                            w1VarA = w1.INSTANCE.a();
                        } else {
                            w1VarA = null;
                        }
                        androidx.compose.ui.e eVar11 = eVar5;
                        int i215 = i19;
                        p005k0.g0 g0VarF6 = f(function0C6, lazyGridState, f1Var, s2VarE, z11, z6, eVar2, mVar, p0Var6, v0Var6, w1VarA, mVarA, ((i18 << 18) & 3670016) | (524272 & i19) | ((i19 >> 6) & 29360128), 0);
                        s2 s2Var9 = s2VarE;
                        if (z6) {
                            j1Var = p001d0.j1.Vertical;
                        } else {
                            j1Var = p001d0.j1.Horizontal;
                        }
                        j1Var2 = j1Var;
                        if (z7) {
                            mVarA.s(27343139);
                            eVarB = androidx.compose.foundation.lazy.layout.d.b(androidx.compose.ui.e.INSTANCE, d.a(lazyGridState, mVarA, i20), lazyGridState.getBeyondBoundsInfo(), z11, j1Var2);
                            mVarA.q();
                        } else {
                            mVarA.s(27639344);
                            mVarA.q();
                            eVarB = androidx.compose.ui.e.INSTANCE;
                        }
                        boolean z17 = z11;
                        p001d0.w0 w0Var9 = w0VarA;
                        p005k0.Function0.b(function0C6, x2.a(androidx.compose.foundation.lazy.layout.l.c(eVar11.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0C6, lazyLayoutSemanticStateA6, j1Var2, z7, z17, mVarA, (i214 & 57344) | ((i215 << 3) & 458752)).then(eVarB).then(lazyGridState.getItemAnimator$foundation_release().getModifier()), lazyGridState, j1Var2, z7, z17, w0Var9, lazyGridState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyGridState.getPrefetchState(), g0VarF6, mVarA, 0, 0);
                        mVarA = mVarA;
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        w0Var3 = w0Var9;
                        z10 = z17;
                        s2Var3 = s2Var9;
                        eVar4 = eVar11;
                    } else {
                        mVarA.n();
                        s2Var3 = s2Var2;
                        z10 = z8;
                        eVar4 = eVar3;
                        w0Var3 = w0Var2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: j0.g0
                            public final Object invoke(Object obj, Object obj2) {
                                return k0.c(eVar4, lazyGridState, f1Var, s2Var3, z10, z6, w0Var3, z7, overscrollEffect, mVar, eVar2, function1, i6, i7, i8, (p008n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i8 & 1024) != 0) {
                    i16 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.changed(eVar2)) {
                        i17 = 4;
                    } else {
                        i17 = 2;
                    }
                    i16 = i7 | i17;
                } else {
                    i16 = i7;
                }
                if ((i8 & 2048) != 0) {
                    i16 |= 48;
                } else if ((i7 & 48) == 0) {
                    i16 |= mVarA.P(function1) ? 32 : 16;
                }
                i18 = i16;
                if ((i9 & 306783379) == 306783378) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (mVarA.e(z9, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            eVar5 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar5 = eVar3;
                        }
                        if (i23 != 0) {
                            s2VarE = p2.e(x3.h.h(0));
                        } else {
                            s2VarE = s2Var2;
                        }
                        if (i10 == 0) {
                        }
                        if ((i8 & 64) != 0) {
                            w0VarA = t1.f10934a.a(mVarA, 6);
                            i19 = i9 & (-3670017);
                        } else {
                            i19 = i9;
                            w0VarA = w0Var2;
                        }
                    } else {
                        if (i22 != 0) {
                            eVar5 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar5 = eVar3;
                        }
                        if (i23 != 0) {
                            s2VarE = p2.e(x3.h.h(0));
                        } else {
                            s2VarE = s2Var2;
                        }
                        if (i10 == 0) {
                        }
                        if ((i8 & 64) != 0) {
                            w0VarA = t1.f10934a.a(mVarA, 6);
                            i19 = i9 & (-3670017);
                        } else {
                            i19 = i9;
                            w0VarA = w0Var2;
                        }
                    }
                    mVarA.H();
                    if (p008n1.w.P()) {
                        p008n1.w.Y(708740370, i19, i18, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:83)");
                    }
                    i20 = (i19 >> 3) & 14;
                    Function0<x> function0C7 = c0.c(lazyGridState, function1, mVarA, (i18 & 112) | i20);
                    int i216 = i19 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateA7 = r1.a(lazyGridState, z11, mVarA, (i216 & 112) | i20);
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                        mVarA.G(objN);
                    }
                    kotlinx.coroutines.p0 p0Var7 = (kotlinx.coroutines.p0) objN;
                    androidx.compose.ui.graphics.v0 v0Var7 = (androidx.compose.ui.graphics.v0) mVarA.l(androidx.compose.ui.platform.g1.i());
                    if (((Boolean) mVarA.l(androidx.compose.ui.platform.g1.o())).booleanValue()) {
                        w1VarA = w1.INSTANCE.a();
                    } else {
                        w1VarA = null;
                    }
                    androidx.compose.ui.e eVar12 = eVar5;
                    int i217 = i19;
                    p005k0.g0 g0VarF7 = f(function0C7, lazyGridState, f1Var, s2VarE, z11, z6, eVar2, mVar, p0Var7, v0Var7, w1VarA, mVarA, ((i18 << 18) & 3670016) | (524272 & i19) | ((i19 >> 6) & 29360128), 0);
                    s2 s2Var10 = s2VarE;
                    if (z6) {
                        j1Var = p001d0.j1.Vertical;
                    } else {
                        j1Var = p001d0.j1.Horizontal;
                    }
                    j1Var2 = j1Var;
                    if (z7) {
                        mVarA.s(27343139);
                        eVarB = androidx.compose.foundation.lazy.layout.d.b(androidx.compose.ui.e.INSTANCE, d.a(lazyGridState, mVarA, i20), lazyGridState.getBeyondBoundsInfo(), z11, j1Var2);
                        mVarA.q();
                    } else {
                        mVarA.s(27639344);
                        mVarA.q();
                        eVarB = androidx.compose.ui.e.INSTANCE;
                    }
                    boolean z18 = z11;
                    p001d0.w0 w0Var10 = w0VarA;
                    p005k0.Function0.b(function0C7, x2.a(androidx.compose.foundation.lazy.layout.l.c(eVar12.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0C7, lazyLayoutSemanticStateA7, j1Var2, z7, z18, mVarA, (i216 & 57344) | ((i217 << 3) & 458752)).then(eVarB).then(lazyGridState.getItemAnimator$foundation_release().getModifier()), lazyGridState, j1Var2, z7, z18, w0Var10, lazyGridState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyGridState.getPrefetchState(), g0VarF7, mVarA, 0, 0);
                    mVarA = mVarA;
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    w0Var3 = w0Var10;
                    z10 = z18;
                    s2Var3 = s2Var10;
                    eVar4 = eVar12;
                } else {
                    mVarA.n();
                    s2Var3 = s2Var2;
                    z10 = z8;
                    eVar4 = eVar3;
                    w0Var3 = w0Var2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: j0.g0
                        public final Object invoke(Object obj, Object obj2) {
                            return k0.c(eVar4, lazyGridState, f1Var, s2Var3, z10, z6, w0Var3, z7, overscrollEffect, mVar, eVar2, function1, i6, i7, i8, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 100663296;
            if ((i8 & 512) != 0) {
                if ((i6 & 805306368) == 0) {
                    if (mVarA.changed(mVar)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i9 |= i15;
                }
                if ((i8 & 1024) != 0) {
                    i16 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.changed(eVar2)) {
                        i17 = 4;
                    } else {
                        i17 = 2;
                    }
                    i16 = i7 | i17;
                } else {
                    i16 = i7;
                }
                if ((i8 & 2048) != 0) {
                    i16 |= 48;
                } else if ((i7 & 48) == 0) {
                    i16 |= mVarA.P(function1) ? 32 : 16;
                }
                i18 = i16;
                if ((i9 & 306783379) == 306783378) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (mVarA.e(z9, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            eVar5 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar5 = eVar3;
                        }
                        if (i23 != 0) {
                            s2VarE = p2.e(x3.h.h(0));
                        } else {
                            s2VarE = s2Var2;
                        }
                        if (i10 == 0) {
                        }
                        if ((i8 & 64) != 0) {
                            w0VarA = t1.f10934a.a(mVarA, 6);
                            i19 = i9 & (-3670017);
                        } else {
                            i19 = i9;
                            w0VarA = w0Var2;
                        }
                    } else {
                        if (i22 != 0) {
                            eVar5 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar5 = eVar3;
                        }
                        if (i23 != 0) {
                            s2VarE = p2.e(x3.h.h(0));
                        } else {
                            s2VarE = s2Var2;
                        }
                        if (i10 == 0) {
                        }
                        if ((i8 & 64) != 0) {
                            w0VarA = t1.f10934a.a(mVarA, 6);
                            i19 = i9 & (-3670017);
                        } else {
                            i19 = i9;
                            w0VarA = w0Var2;
                        }
                    }
                    mVarA.H();
                    if (p008n1.w.P()) {
                        p008n1.w.Y(708740370, i19, i18, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:83)");
                    }
                    i20 = (i19 >> 3) & 14;
                    Function0<x> function0C8 = c0.c(lazyGridState, function1, mVarA, (i18 & 112) | i20);
                    int i218 = i19 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateA8 = r1.a(lazyGridState, z11, mVarA, (i218 & 112) | i20);
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                        mVarA.G(objN);
                    }
                    kotlinx.coroutines.p0 p0Var8 = (kotlinx.coroutines.p0) objN;
                    androidx.compose.ui.graphics.v0 v0Var8 = (androidx.compose.ui.graphics.v0) mVarA.l(androidx.compose.ui.platform.g1.i());
                    if (((Boolean) mVarA.l(androidx.compose.ui.platform.g1.o())).booleanValue()) {
                        w1VarA = w1.INSTANCE.a();
                    } else {
                        w1VarA = null;
                    }
                    androidx.compose.ui.e eVar13 = eVar5;
                    int i219 = i19;
                    p005k0.g0 g0VarF8 = f(function0C8, lazyGridState, f1Var, s2VarE, z11, z6, eVar2, mVar, p0Var8, v0Var8, w1VarA, mVarA, ((i18 << 18) & 3670016) | (524272 & i19) | ((i19 >> 6) & 29360128), 0);
                    s2 s2Var11 = s2VarE;
                    if (z6) {
                        j1Var = p001d0.j1.Vertical;
                    } else {
                        j1Var = p001d0.j1.Horizontal;
                    }
                    j1Var2 = j1Var;
                    if (z7) {
                        mVarA.s(27343139);
                        eVarB = androidx.compose.foundation.lazy.layout.d.b(androidx.compose.ui.e.INSTANCE, d.a(lazyGridState, mVarA, i20), lazyGridState.getBeyondBoundsInfo(), z11, j1Var2);
                        mVarA.q();
                    } else {
                        mVarA.s(27639344);
                        mVarA.q();
                        eVarB = androidx.compose.ui.e.INSTANCE;
                    }
                    boolean z19 = z11;
                    p001d0.w0 w0Var11 = w0VarA;
                    p005k0.Function0.b(function0C8, x2.a(androidx.compose.foundation.lazy.layout.l.c(eVar13.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0C8, lazyLayoutSemanticStateA8, j1Var2, z7, z19, mVarA, (i218 & 57344) | ((i219 << 3) & 458752)).then(eVarB).then(lazyGridState.getItemAnimator$foundation_release().getModifier()), lazyGridState, j1Var2, z7, z19, w0Var11, lazyGridState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyGridState.getPrefetchState(), g0VarF8, mVarA, 0, 0);
                    mVarA = mVarA;
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    w0Var3 = w0Var11;
                    z10 = z19;
                    s2Var3 = s2Var11;
                    eVar4 = eVar13;
                } else {
                    mVarA.n();
                    s2Var3 = s2Var2;
                    z10 = z8;
                    eVar4 = eVar3;
                    w0Var3 = w0Var2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: j0.g0
                        public final Object invoke(Object obj, Object obj2) {
                            return k0.c(eVar4, lazyGridState, f1Var, s2Var3, z10, z6, w0Var3, z7, overscrollEffect, mVar, eVar2, function1, i6, i7, i8, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            if ((i8 & 1024) != 0) {
                i16 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (mVarA.changed(eVar2)) {
                    i17 = 4;
                } else {
                    i17 = 2;
                }
                i16 = i7 | i17;
            } else {
                i16 = i7;
            }
            if ((i8 & 2048) != 0) {
                i16 |= 48;
            } else if ((i7 & 48) == 0) {
                i16 |= mVarA.P(function1) ? 32 : 16;
            }
            i18 = i16;
            if ((i9 & 306783379) == 306783378) {
                z9 = true;
            } else {
                z9 = true;
            }
            if (mVarA.e(z9, i9 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i22 != 0) {
                        eVar5 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar5 = eVar3;
                    }
                    if (i23 != 0) {
                        s2VarE = p2.e(x3.h.h(0));
                    } else {
                        s2VarE = s2Var2;
                    }
                    if (i10 == 0) {
                    }
                    if ((i8 & 64) != 0) {
                        w0VarA = t1.f10934a.a(mVarA, 6);
                        i19 = i9 & (-3670017);
                    } else {
                        i19 = i9;
                        w0VarA = w0Var2;
                    }
                } else {
                    if (i22 != 0) {
                        eVar5 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar5 = eVar3;
                    }
                    if (i23 != 0) {
                        s2VarE = p2.e(x3.h.h(0));
                    } else {
                        s2VarE = s2Var2;
                    }
                    if (i10 == 0) {
                    }
                    if ((i8 & 64) != 0) {
                        w0VarA = t1.f10934a.a(mVarA, 6);
                        i19 = i9 & (-3670017);
                    } else {
                        i19 = i9;
                        w0VarA = w0Var2;
                    }
                }
                mVarA.H();
                if (p008n1.w.P()) {
                    p008n1.w.Y(708740370, i19, i18, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:83)");
                }
                i20 = (i19 >> 3) & 14;
                Function0<x> function0C9 = c0.c(lazyGridState, function1, mVarA, (i18 & 112) | i20);
                int i2110 = i19 >> 9;
                LazyLayoutSemanticState lazyLayoutSemanticStateA9 = r1.a(lazyGridState, z11, mVarA, (i2110 & 112) | i20);
                objN = mVarA.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                    mVarA.G(objN);
                }
                kotlinx.coroutines.p0 p0Var9 = (kotlinx.coroutines.p0) objN;
                androidx.compose.ui.graphics.v0 v0Var9 = (androidx.compose.ui.graphics.v0) mVarA.l(androidx.compose.ui.platform.g1.i());
                if (((Boolean) mVarA.l(androidx.compose.ui.platform.g1.o())).booleanValue()) {
                    w1VarA = w1.INSTANCE.a();
                } else {
                    w1VarA = null;
                }
                androidx.compose.ui.e eVar14 = eVar5;
                int i2111 = i19;
                p005k0.g0 g0VarF9 = f(function0C9, lazyGridState, f1Var, s2VarE, z11, z6, eVar2, mVar, p0Var9, v0Var9, w1VarA, mVarA, ((i18 << 18) & 3670016) | (524272 & i19) | ((i19 >> 6) & 29360128), 0);
                s2 s2Var12 = s2VarE;
                if (z6) {
                    j1Var = p001d0.j1.Vertical;
                } else {
                    j1Var = p001d0.j1.Horizontal;
                }
                j1Var2 = j1Var;
                if (z7) {
                    mVarA.s(27343139);
                    eVarB = androidx.compose.foundation.lazy.layout.d.b(androidx.compose.ui.e.INSTANCE, d.a(lazyGridState, mVarA, i20), lazyGridState.getBeyondBoundsInfo(), z11, j1Var2);
                    mVarA.q();
                } else {
                    mVarA.s(27639344);
                    mVarA.q();
                    eVarB = androidx.compose.ui.e.INSTANCE;
                }
                boolean z110 = z11;
                p001d0.w0 w0Var12 = w0VarA;
                p005k0.Function0.b(function0C9, x2.a(androidx.compose.foundation.lazy.layout.l.c(eVar14.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0C9, lazyLayoutSemanticStateA9, j1Var2, z7, z110, mVarA, (i2110 & 57344) | ((i2111 << 3) & 458752)).then(eVarB).then(lazyGridState.getItemAnimator$foundation_release().getModifier()), lazyGridState, j1Var2, z7, z110, w0Var12, lazyGridState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyGridState.getPrefetchState(), g0VarF9, mVarA, 0, 0);
                mVarA = mVarA;
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                w0Var3 = w0Var12;
                z10 = z110;
                s2Var3 = s2Var12;
                eVar4 = eVar14;
            } else {
                mVarA.n();
                s2Var3 = s2Var2;
                z10 = z8;
                eVar4 = eVar3;
                w0Var3 = w0Var2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: j0.g0
                    public final Object invoke(Object obj, Object obj2) {
                        return k0.c(eVar4, lazyGridState, f1Var, s2Var3, z10, z6, w0Var3, z7, overscrollEffect, mVar, eVar2, function1, i6, i7, i8, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 3072;
        s2Var2 = s2Var;
        i10 = i8 & 16;
        if (i10 != 0) {
            if ((i6 & 24576) == 0) {
                z8 = z5;
                if (mVarA.t(z8)) {
                    i11 = 16384;
                } else {
                    i11 = 8192;
                }
                i9 |= i11;
            }
            if ((i8 & 32) != 0) {
                i9 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (mVarA.t(z6)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i9 |= i12;
            }
            if ((i6 & 1572864) == 0) {
                w0Var2 = w0Var;
                if ((i8 & 64) == 0) {
                    i21 = 524288;
                } else {
                    i21 = 524288;
                }
                i9 |= i21;
            } else {
                w0Var2 = w0Var;
            }
            if ((i8 & 128) != 0) {
                i9 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (mVarA.t(z7)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i9 |= i13;
            }
            if ((i8 & 256) != 0) {
                if ((i6 & 100663296) == 0) {
                    if (mVarA.changed(overscrollEffect)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i9 |= i14;
                }
                if ((i8 & 512) != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (mVarA.changed(mVar)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                        i9 |= i15;
                    }
                    if ((i8 & 1024) != 0) {
                        i16 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (mVarA.changed(eVar2)) {
                            i17 = 4;
                        } else {
                            i17 = 2;
                        }
                        i16 = i7 | i17;
                    } else {
                        i16 = i7;
                    }
                    if ((i8 & 2048) != 0) {
                        i16 |= 48;
                    } else if ((i7 & 48) == 0) {
                        i16 |= mVarA.P(function1) ? 32 : 16;
                    }
                    i18 = i16;
                    if ((i9 & 306783379) == 306783378) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (mVarA.e(z9, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                eVar5 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar5 = eVar3;
                            }
                            if (i23 != 0) {
                                s2VarE = p2.e(x3.h.h(0));
                            } else {
                                s2VarE = s2Var2;
                            }
                            if (i10 == 0) {
                            }
                            if ((i8 & 64) != 0) {
                                w0VarA = t1.f10934a.a(mVarA, 6);
                                i19 = i9 & (-3670017);
                            } else {
                                i19 = i9;
                                w0VarA = w0Var2;
                            }
                        } else {
                            if (i22 != 0) {
                                eVar5 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar5 = eVar3;
                            }
                            if (i23 != 0) {
                                s2VarE = p2.e(x3.h.h(0));
                            } else {
                                s2VarE = s2Var2;
                            }
                            if (i10 == 0) {
                            }
                            if ((i8 & 64) != 0) {
                                w0VarA = t1.f10934a.a(mVarA, 6);
                                i19 = i9 & (-3670017);
                            } else {
                                i19 = i9;
                                w0VarA = w0Var2;
                            }
                        }
                        mVarA.H();
                        if (p008n1.w.P()) {
                            p008n1.w.Y(708740370, i19, i18, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:83)");
                        }
                        i20 = (i19 >> 3) & 14;
                        Function0<x> function0C10 = c0.c(lazyGridState, function1, mVarA, (i18 & 112) | i20);
                        int i2112 = i19 >> 9;
                        LazyLayoutSemanticState lazyLayoutSemanticStateA10 = r1.a(lazyGridState, z11, mVarA, (i2112 & 112) | i20);
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                            mVarA.G(objN);
                        }
                        kotlinx.coroutines.p0 p0Var10 = (kotlinx.coroutines.p0) objN;
                        androidx.compose.ui.graphics.v0 v0Var10 = (androidx.compose.ui.graphics.v0) mVarA.l(androidx.compose.ui.platform.g1.i());
                        if (((Boolean) mVarA.l(androidx.compose.ui.platform.g1.o())).booleanValue()) {
                            w1VarA = w1.INSTANCE.a();
                        } else {
                            w1VarA = null;
                        }
                        androidx.compose.ui.e eVar15 = eVar5;
                        int i2113 = i19;
                        p005k0.g0 g0VarF10 = f(function0C10, lazyGridState, f1Var, s2VarE, z11, z6, eVar2, mVar, p0Var10, v0Var10, w1VarA, mVarA, ((i18 << 18) & 3670016) | (524272 & i19) | ((i19 >> 6) & 29360128), 0);
                        s2 s2Var13 = s2VarE;
                        if (z6) {
                            j1Var = p001d0.j1.Vertical;
                        } else {
                            j1Var = p001d0.j1.Horizontal;
                        }
                        j1Var2 = j1Var;
                        if (z7) {
                            mVarA.s(27343139);
                            eVarB = androidx.compose.foundation.lazy.layout.d.b(androidx.compose.ui.e.INSTANCE, d.a(lazyGridState, mVarA, i20), lazyGridState.getBeyondBoundsInfo(), z11, j1Var2);
                            mVarA.q();
                        } else {
                            mVarA.s(27639344);
                            mVarA.q();
                            eVarB = androidx.compose.ui.e.INSTANCE;
                        }
                        boolean z111 = z11;
                        p001d0.w0 w0Var13 = w0VarA;
                        p005k0.Function0.b(function0C10, x2.a(androidx.compose.foundation.lazy.layout.l.c(eVar15.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0C10, lazyLayoutSemanticStateA10, j1Var2, z7, z111, mVarA, (i2112 & 57344) | ((i2113 << 3) & 458752)).then(eVarB).then(lazyGridState.getItemAnimator$foundation_release().getModifier()), lazyGridState, j1Var2, z7, z111, w0Var13, lazyGridState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyGridState.getPrefetchState(), g0VarF10, mVarA, 0, 0);
                        mVarA = mVarA;
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        w0Var3 = w0Var13;
                        z10 = z111;
                        s2Var3 = s2Var13;
                        eVar4 = eVar15;
                    } else {
                        mVarA.n();
                        s2Var3 = s2Var2;
                        z10 = z8;
                        eVar4 = eVar3;
                        w0Var3 = w0Var2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: j0.g0
                            public final Object invoke(Object obj, Object obj2) {
                                return k0.c(eVar4, lazyGridState, f1Var, s2Var3, z10, z6, w0Var3, z7, overscrollEffect, mVar, eVar2, function1, i6, i7, i8, (p008n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i8 & 1024) != 0) {
                    i16 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.changed(eVar2)) {
                        i17 = 4;
                    } else {
                        i17 = 2;
                    }
                    i16 = i7 | i17;
                } else {
                    i16 = i7;
                }
                if ((i8 & 2048) != 0) {
                    i16 |= 48;
                } else if ((i7 & 48) == 0) {
                    i16 |= mVarA.P(function1) ? 32 : 16;
                }
                i18 = i16;
                if ((i9 & 306783379) == 306783378) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (mVarA.e(z9, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            eVar5 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar5 = eVar3;
                        }
                        if (i23 != 0) {
                            s2VarE = p2.e(x3.h.h(0));
                        } else {
                            s2VarE = s2Var2;
                        }
                        if (i10 == 0) {
                        }
                        if ((i8 & 64) != 0) {
                            w0VarA = t1.f10934a.a(mVarA, 6);
                            i19 = i9 & (-3670017);
                        } else {
                            i19 = i9;
                            w0VarA = w0Var2;
                        }
                    } else {
                        if (i22 != 0) {
                            eVar5 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar5 = eVar3;
                        }
                        if (i23 != 0) {
                            s2VarE = p2.e(x3.h.h(0));
                        } else {
                            s2VarE = s2Var2;
                        }
                        if (i10 == 0) {
                        }
                        if ((i8 & 64) != 0) {
                            w0VarA = t1.f10934a.a(mVarA, 6);
                            i19 = i9 & (-3670017);
                        } else {
                            i19 = i9;
                            w0VarA = w0Var2;
                        }
                    }
                    mVarA.H();
                    if (p008n1.w.P()) {
                        p008n1.w.Y(708740370, i19, i18, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:83)");
                    }
                    i20 = (i19 >> 3) & 14;
                    Function0<x> function0C11 = c0.c(lazyGridState, function1, mVarA, (i18 & 112) | i20);
                    int i2114 = i19 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateA11 = r1.a(lazyGridState, z11, mVarA, (i2114 & 112) | i20);
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                        mVarA.G(objN);
                    }
                    kotlinx.coroutines.p0 p0Var11 = (kotlinx.coroutines.p0) objN;
                    androidx.compose.ui.graphics.v0 v0Var11 = (androidx.compose.ui.graphics.v0) mVarA.l(androidx.compose.ui.platform.g1.i());
                    if (((Boolean) mVarA.l(androidx.compose.ui.platform.g1.o())).booleanValue()) {
                        w1VarA = w1.INSTANCE.a();
                    } else {
                        w1VarA = null;
                    }
                    androidx.compose.ui.e eVar16 = eVar5;
                    int i2115 = i19;
                    p005k0.g0 g0VarF11 = f(function0C11, lazyGridState, f1Var, s2VarE, z11, z6, eVar2, mVar, p0Var11, v0Var11, w1VarA, mVarA, ((i18 << 18) & 3670016) | (524272 & i19) | ((i19 >> 6) & 29360128), 0);
                    s2 s2Var14 = s2VarE;
                    if (z6) {
                        j1Var = p001d0.j1.Vertical;
                    } else {
                        j1Var = p001d0.j1.Horizontal;
                    }
                    j1Var2 = j1Var;
                    if (z7) {
                        mVarA.s(27343139);
                        eVarB = androidx.compose.foundation.lazy.layout.d.b(androidx.compose.ui.e.INSTANCE, d.a(lazyGridState, mVarA, i20), lazyGridState.getBeyondBoundsInfo(), z11, j1Var2);
                        mVarA.q();
                    } else {
                        mVarA.s(27639344);
                        mVarA.q();
                        eVarB = androidx.compose.ui.e.INSTANCE;
                    }
                    boolean z112 = z11;
                    p001d0.w0 w0Var14 = w0VarA;
                    p005k0.Function0.b(function0C11, x2.a(androidx.compose.foundation.lazy.layout.l.c(eVar16.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0C11, lazyLayoutSemanticStateA11, j1Var2, z7, z112, mVarA, (i2114 & 57344) | ((i2115 << 3) & 458752)).then(eVarB).then(lazyGridState.getItemAnimator$foundation_release().getModifier()), lazyGridState, j1Var2, z7, z112, w0Var14, lazyGridState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyGridState.getPrefetchState(), g0VarF11, mVarA, 0, 0);
                    mVarA = mVarA;
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    w0Var3 = w0Var14;
                    z10 = z112;
                    s2Var3 = s2Var14;
                    eVar4 = eVar16;
                } else {
                    mVarA.n();
                    s2Var3 = s2Var2;
                    z10 = z8;
                    eVar4 = eVar3;
                    w0Var3 = w0Var2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: j0.g0
                        public final Object invoke(Object obj, Object obj2) {
                            return k0.c(eVar4, lazyGridState, f1Var, s2Var3, z10, z6, w0Var3, z7, overscrollEffect, mVar, eVar2, function1, i6, i7, i8, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 100663296;
            if ((i8 & 512) != 0) {
                if ((i6 & 805306368) == 0) {
                    if (mVarA.changed(mVar)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i9 |= i15;
                }
                if ((i8 & 1024) != 0) {
                    i16 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.changed(eVar2)) {
                        i17 = 4;
                    } else {
                        i17 = 2;
                    }
                    i16 = i7 | i17;
                } else {
                    i16 = i7;
                }
                if ((i8 & 2048) != 0) {
                    i16 |= 48;
                } else if ((i7 & 48) == 0) {
                    i16 |= mVarA.P(function1) ? 32 : 16;
                }
                i18 = i16;
                if ((i9 & 306783379) == 306783378) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (mVarA.e(z9, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            eVar5 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar5 = eVar3;
                        }
                        if (i23 != 0) {
                            s2VarE = p2.e(x3.h.h(0));
                        } else {
                            s2VarE = s2Var2;
                        }
                        if (i10 == 0) {
                        }
                        if ((i8 & 64) != 0) {
                            w0VarA = t1.f10934a.a(mVarA, 6);
                            i19 = i9 & (-3670017);
                        } else {
                            i19 = i9;
                            w0VarA = w0Var2;
                        }
                    } else {
                        if (i22 != 0) {
                            eVar5 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar5 = eVar3;
                        }
                        if (i23 != 0) {
                            s2VarE = p2.e(x3.h.h(0));
                        } else {
                            s2VarE = s2Var2;
                        }
                        if (i10 == 0) {
                        }
                        if ((i8 & 64) != 0) {
                            w0VarA = t1.f10934a.a(mVarA, 6);
                            i19 = i9 & (-3670017);
                        } else {
                            i19 = i9;
                            w0VarA = w0Var2;
                        }
                    }
                    mVarA.H();
                    if (p008n1.w.P()) {
                        p008n1.w.Y(708740370, i19, i18, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:83)");
                    }
                    i20 = (i19 >> 3) & 14;
                    Function0<x> function0C12 = c0.c(lazyGridState, function1, mVarA, (i18 & 112) | i20);
                    int i2116 = i19 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateA12 = r1.a(lazyGridState, z11, mVarA, (i2116 & 112) | i20);
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                        mVarA.G(objN);
                    }
                    kotlinx.coroutines.p0 p0Var12 = (kotlinx.coroutines.p0) objN;
                    androidx.compose.ui.graphics.v0 v0Var12 = (androidx.compose.ui.graphics.v0) mVarA.l(androidx.compose.ui.platform.g1.i());
                    if (((Boolean) mVarA.l(androidx.compose.ui.platform.g1.o())).booleanValue()) {
                        w1VarA = w1.INSTANCE.a();
                    } else {
                        w1VarA = null;
                    }
                    androidx.compose.ui.e eVar17 = eVar5;
                    int i2117 = i19;
                    p005k0.g0 g0VarF12 = f(function0C12, lazyGridState, f1Var, s2VarE, z11, z6, eVar2, mVar, p0Var12, v0Var12, w1VarA, mVarA, ((i18 << 18) & 3670016) | (524272 & i19) | ((i19 >> 6) & 29360128), 0);
                    s2 s2Var15 = s2VarE;
                    if (z6) {
                        j1Var = p001d0.j1.Vertical;
                    } else {
                        j1Var = p001d0.j1.Horizontal;
                    }
                    j1Var2 = j1Var;
                    if (z7) {
                        mVarA.s(27343139);
                        eVarB = androidx.compose.foundation.lazy.layout.d.b(androidx.compose.ui.e.INSTANCE, d.a(lazyGridState, mVarA, i20), lazyGridState.getBeyondBoundsInfo(), z11, j1Var2);
                        mVarA.q();
                    } else {
                        mVarA.s(27639344);
                        mVarA.q();
                        eVarB = androidx.compose.ui.e.INSTANCE;
                    }
                    boolean z113 = z11;
                    p001d0.w0 w0Var15 = w0VarA;
                    p005k0.Function0.b(function0C12, x2.a(androidx.compose.foundation.lazy.layout.l.c(eVar17.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0C12, lazyLayoutSemanticStateA12, j1Var2, z7, z113, mVarA, (i2116 & 57344) | ((i2117 << 3) & 458752)).then(eVarB).then(lazyGridState.getItemAnimator$foundation_release().getModifier()), lazyGridState, j1Var2, z7, z113, w0Var15, lazyGridState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyGridState.getPrefetchState(), g0VarF12, mVarA, 0, 0);
                    mVarA = mVarA;
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    w0Var3 = w0Var15;
                    z10 = z113;
                    s2Var3 = s2Var15;
                    eVar4 = eVar17;
                } else {
                    mVarA.n();
                    s2Var3 = s2Var2;
                    z10 = z8;
                    eVar4 = eVar3;
                    w0Var3 = w0Var2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: j0.g0
                        public final Object invoke(Object obj, Object obj2) {
                            return k0.c(eVar4, lazyGridState, f1Var, s2Var3, z10, z6, w0Var3, z7, overscrollEffect, mVar, eVar2, function1, i6, i7, i8, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            if ((i8 & 1024) != 0) {
                i16 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (mVarA.changed(eVar2)) {
                    i17 = 4;
                } else {
                    i17 = 2;
                }
                i16 = i7 | i17;
            } else {
                i16 = i7;
            }
            if ((i8 & 2048) != 0) {
                i16 |= 48;
            } else if ((i7 & 48) == 0) {
                i16 |= mVarA.P(function1) ? 32 : 16;
            }
            i18 = i16;
            if ((i9 & 306783379) == 306783378) {
                z9 = true;
            } else {
                z9 = true;
            }
            if (mVarA.e(z9, i9 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i22 != 0) {
                        eVar5 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar5 = eVar3;
                    }
                    if (i23 != 0) {
                        s2VarE = p2.e(x3.h.h(0));
                    } else {
                        s2VarE = s2Var2;
                    }
                    if (i10 == 0) {
                    }
                    if ((i8 & 64) != 0) {
                        w0VarA = t1.f10934a.a(mVarA, 6);
                        i19 = i9 & (-3670017);
                    } else {
                        i19 = i9;
                        w0VarA = w0Var2;
                    }
                } else {
                    if (i22 != 0) {
                        eVar5 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar5 = eVar3;
                    }
                    if (i23 != 0) {
                        s2VarE = p2.e(x3.h.h(0));
                    } else {
                        s2VarE = s2Var2;
                    }
                    if (i10 == 0) {
                    }
                    if ((i8 & 64) != 0) {
                        w0VarA = t1.f10934a.a(mVarA, 6);
                        i19 = i9 & (-3670017);
                    } else {
                        i19 = i9;
                        w0VarA = w0Var2;
                    }
                }
                mVarA.H();
                if (p008n1.w.P()) {
                    p008n1.w.Y(708740370, i19, i18, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:83)");
                }
                i20 = (i19 >> 3) & 14;
                Function0<x> function0C13 = c0.c(lazyGridState, function1, mVarA, (i18 & 112) | i20);
                int i2118 = i19 >> 9;
                LazyLayoutSemanticState lazyLayoutSemanticStateA13 = r1.a(lazyGridState, z11, mVarA, (i2118 & 112) | i20);
                objN = mVarA.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                    mVarA.G(objN);
                }
                kotlinx.coroutines.p0 p0Var13 = (kotlinx.coroutines.p0) objN;
                androidx.compose.ui.graphics.v0 v0Var13 = (androidx.compose.ui.graphics.v0) mVarA.l(androidx.compose.ui.platform.g1.i());
                if (((Boolean) mVarA.l(androidx.compose.ui.platform.g1.o())).booleanValue()) {
                    w1VarA = w1.INSTANCE.a();
                } else {
                    w1VarA = null;
                }
                androidx.compose.ui.e eVar18 = eVar5;
                int i2119 = i19;
                p005k0.g0 g0VarF13 = f(function0C13, lazyGridState, f1Var, s2VarE, z11, z6, eVar2, mVar, p0Var13, v0Var13, w1VarA, mVarA, ((i18 << 18) & 3670016) | (524272 & i19) | ((i19 >> 6) & 29360128), 0);
                s2 s2Var16 = s2VarE;
                if (z6) {
                    j1Var = p001d0.j1.Vertical;
                } else {
                    j1Var = p001d0.j1.Horizontal;
                }
                j1Var2 = j1Var;
                if (z7) {
                    mVarA.s(27343139);
                    eVarB = androidx.compose.foundation.lazy.layout.d.b(androidx.compose.ui.e.INSTANCE, d.a(lazyGridState, mVarA, i20), lazyGridState.getBeyondBoundsInfo(), z11, j1Var2);
                    mVarA.q();
                } else {
                    mVarA.s(27639344);
                    mVarA.q();
                    eVarB = androidx.compose.ui.e.INSTANCE;
                }
                boolean z114 = z11;
                p001d0.w0 w0Var16 = w0VarA;
                p005k0.Function0.b(function0C13, x2.a(androidx.compose.foundation.lazy.layout.l.c(eVar18.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0C13, lazyLayoutSemanticStateA13, j1Var2, z7, z114, mVarA, (i2118 & 57344) | ((i2119 << 3) & 458752)).then(eVarB).then(lazyGridState.getItemAnimator$foundation_release().getModifier()), lazyGridState, j1Var2, z7, z114, w0Var16, lazyGridState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyGridState.getPrefetchState(), g0VarF13, mVarA, 0, 0);
                mVarA = mVarA;
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                w0Var3 = w0Var16;
                z10 = z114;
                s2Var3 = s2Var16;
                eVar4 = eVar18;
            } else {
                mVarA.n();
                s2Var3 = s2Var2;
                z10 = z8;
                eVar4 = eVar3;
                w0Var3 = w0Var2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: j0.g0
                    public final Object invoke(Object obj, Object obj2) {
                        return k0.c(eVar4, lazyGridState, f1Var, s2Var3, z10, z6, w0Var3, z7, overscrollEffect, mVar, eVar2, function1, i6, i7, i8, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 24576;
        z8 = z5;
        if ((i8 & 32) != 0) {
            i9 |= 196608;
        } else if ((i6 & 196608) == 0) {
            if (mVarA.t(z6)) {
                i12 = 131072;
            } else {
                i12 = 65536;
            }
            i9 |= i12;
        }
        if ((i6 & 1572864) == 0) {
            w0Var2 = w0Var;
            if ((i8 & 64) == 0) {
                i21 = 524288;
            } else {
                i21 = 524288;
            }
            i9 |= i21;
        } else {
            w0Var2 = w0Var;
        }
        if ((i8 & 128) != 0) {
            i9 |= 12582912;
        } else if ((i6 & 12582912) == 0) {
            if (mVarA.t(z7)) {
                i13 = 8388608;
            } else {
                i13 = 4194304;
            }
            i9 |= i13;
        }
        if ((i8 & 256) != 0) {
            if ((i6 & 100663296) == 0) {
                if (mVarA.changed(overscrollEffect)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i9 |= i14;
            }
            if ((i8 & 512) != 0) {
                if ((i6 & 805306368) == 0) {
                    if (mVarA.changed(mVar)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i9 |= i15;
                }
                if ((i8 & 1024) != 0) {
                    i16 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.changed(eVar2)) {
                        i17 = 4;
                    } else {
                        i17 = 2;
                    }
                    i16 = i7 | i17;
                } else {
                    i16 = i7;
                }
                if ((i8 & 2048) != 0) {
                    i16 |= 48;
                } else if ((i7 & 48) == 0) {
                    i16 |= mVarA.P(function1) ? 32 : 16;
                }
                i18 = i16;
                if ((i9 & 306783379) == 306783378) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (mVarA.e(z9, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            eVar5 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar5 = eVar3;
                        }
                        if (i23 != 0) {
                            s2VarE = p2.e(x3.h.h(0));
                        } else {
                            s2VarE = s2Var2;
                        }
                        if (i10 == 0) {
                        }
                        if ((i8 & 64) != 0) {
                            w0VarA = t1.f10934a.a(mVarA, 6);
                            i19 = i9 & (-3670017);
                        } else {
                            i19 = i9;
                            w0VarA = w0Var2;
                        }
                    } else {
                        if (i22 != 0) {
                            eVar5 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar5 = eVar3;
                        }
                        if (i23 != 0) {
                            s2VarE = p2.e(x3.h.h(0));
                        } else {
                            s2VarE = s2Var2;
                        }
                        if (i10 == 0) {
                        }
                        if ((i8 & 64) != 0) {
                            w0VarA = t1.f10934a.a(mVarA, 6);
                            i19 = i9 & (-3670017);
                        } else {
                            i19 = i9;
                            w0VarA = w0Var2;
                        }
                    }
                    mVarA.H();
                    if (p008n1.w.P()) {
                        p008n1.w.Y(708740370, i19, i18, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:83)");
                    }
                    i20 = (i19 >> 3) & 14;
                    Function0<x> function0C14 = c0.c(lazyGridState, function1, mVarA, (i18 & 112) | i20);
                    int i21110 = i19 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateA14 = r1.a(lazyGridState, z11, mVarA, (i21110 & 112) | i20);
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                        mVarA.G(objN);
                    }
                    kotlinx.coroutines.p0 p0Var14 = (kotlinx.coroutines.p0) objN;
                    androidx.compose.ui.graphics.v0 v0Var14 = (androidx.compose.ui.graphics.v0) mVarA.l(androidx.compose.ui.platform.g1.i());
                    if (((Boolean) mVarA.l(androidx.compose.ui.platform.g1.o())).booleanValue()) {
                        w1VarA = w1.INSTANCE.a();
                    } else {
                        w1VarA = null;
                    }
                    androidx.compose.ui.e eVar19 = eVar5;
                    int i21111 = i19;
                    p005k0.g0 g0VarF14 = f(function0C14, lazyGridState, f1Var, s2VarE, z11, z6, eVar2, mVar, p0Var14, v0Var14, w1VarA, mVarA, ((i18 << 18) & 3670016) | (524272 & i19) | ((i19 >> 6) & 29360128), 0);
                    s2 s2Var17 = s2VarE;
                    if (z6) {
                        j1Var = p001d0.j1.Vertical;
                    } else {
                        j1Var = p001d0.j1.Horizontal;
                    }
                    j1Var2 = j1Var;
                    if (z7) {
                        mVarA.s(27343139);
                        eVarB = androidx.compose.foundation.lazy.layout.d.b(androidx.compose.ui.e.INSTANCE, d.a(lazyGridState, mVarA, i20), lazyGridState.getBeyondBoundsInfo(), z11, j1Var2);
                        mVarA.q();
                    } else {
                        mVarA.s(27639344);
                        mVarA.q();
                        eVarB = androidx.compose.ui.e.INSTANCE;
                    }
                    boolean z115 = z11;
                    p001d0.w0 w0Var17 = w0VarA;
                    p005k0.Function0.b(function0C14, x2.a(androidx.compose.foundation.lazy.layout.l.c(eVar19.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0C14, lazyLayoutSemanticStateA14, j1Var2, z7, z115, mVarA, (i21110 & 57344) | ((i21111 << 3) & 458752)).then(eVarB).then(lazyGridState.getItemAnimator$foundation_release().getModifier()), lazyGridState, j1Var2, z7, z115, w0Var17, lazyGridState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyGridState.getPrefetchState(), g0VarF14, mVarA, 0, 0);
                    mVarA = mVarA;
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    w0Var3 = w0Var17;
                    z10 = z115;
                    s2Var3 = s2Var17;
                    eVar4 = eVar19;
                } else {
                    mVarA.n();
                    s2Var3 = s2Var2;
                    z10 = z8;
                    eVar4 = eVar3;
                    w0Var3 = w0Var2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: j0.g0
                        public final Object invoke(Object obj, Object obj2) {
                            return k0.c(eVar4, lazyGridState, f1Var, s2Var3, z10, z6, w0Var3, z7, overscrollEffect, mVar, eVar2, function1, i6, i7, i8, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            if ((i8 & 1024) != 0) {
                i16 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (mVarA.changed(eVar2)) {
                    i17 = 4;
                } else {
                    i17 = 2;
                }
                i16 = i7 | i17;
            } else {
                i16 = i7;
            }
            if ((i8 & 2048) != 0) {
                i16 |= 48;
            } else if ((i7 & 48) == 0) {
                i16 |= mVarA.P(function1) ? 32 : 16;
            }
            i18 = i16;
            if ((i9 & 306783379) == 306783378) {
                z9 = true;
            } else {
                z9 = true;
            }
            if (mVarA.e(z9, i9 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i22 != 0) {
                        eVar5 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar5 = eVar3;
                    }
                    if (i23 != 0) {
                        s2VarE = p2.e(x3.h.h(0));
                    } else {
                        s2VarE = s2Var2;
                    }
                    if (i10 == 0) {
                    }
                    if ((i8 & 64) != 0) {
                        w0VarA = t1.f10934a.a(mVarA, 6);
                        i19 = i9 & (-3670017);
                    } else {
                        i19 = i9;
                        w0VarA = w0Var2;
                    }
                } else {
                    if (i22 != 0) {
                        eVar5 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar5 = eVar3;
                    }
                    if (i23 != 0) {
                        s2VarE = p2.e(x3.h.h(0));
                    } else {
                        s2VarE = s2Var2;
                    }
                    if (i10 == 0) {
                    }
                    if ((i8 & 64) != 0) {
                        w0VarA = t1.f10934a.a(mVarA, 6);
                        i19 = i9 & (-3670017);
                    } else {
                        i19 = i9;
                        w0VarA = w0Var2;
                    }
                }
                mVarA.H();
                if (p008n1.w.P()) {
                    p008n1.w.Y(708740370, i19, i18, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:83)");
                }
                i20 = (i19 >> 3) & 14;
                Function0<x> function0C15 = c0.c(lazyGridState, function1, mVarA, (i18 & 112) | i20);
                int i21112 = i19 >> 9;
                LazyLayoutSemanticState lazyLayoutSemanticStateA15 = r1.a(lazyGridState, z11, mVarA, (i21112 & 112) | i20);
                objN = mVarA.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                    mVarA.G(objN);
                }
                kotlinx.coroutines.p0 p0Var15 = (kotlinx.coroutines.p0) objN;
                androidx.compose.ui.graphics.v0 v0Var15 = (androidx.compose.ui.graphics.v0) mVarA.l(androidx.compose.ui.platform.g1.i());
                if (((Boolean) mVarA.l(androidx.compose.ui.platform.g1.o())).booleanValue()) {
                    w1VarA = w1.INSTANCE.a();
                } else {
                    w1VarA = null;
                }
                androidx.compose.ui.e eVar110 = eVar5;
                int i21113 = i19;
                p005k0.g0 g0VarF15 = f(function0C15, lazyGridState, f1Var, s2VarE, z11, z6, eVar2, mVar, p0Var15, v0Var15, w1VarA, mVarA, ((i18 << 18) & 3670016) | (524272 & i19) | ((i19 >> 6) & 29360128), 0);
                s2 s2Var18 = s2VarE;
                if (z6) {
                    j1Var = p001d0.j1.Vertical;
                } else {
                    j1Var = p001d0.j1.Horizontal;
                }
                j1Var2 = j1Var;
                if (z7) {
                    mVarA.s(27343139);
                    eVarB = androidx.compose.foundation.lazy.layout.d.b(androidx.compose.ui.e.INSTANCE, d.a(lazyGridState, mVarA, i20), lazyGridState.getBeyondBoundsInfo(), z11, j1Var2);
                    mVarA.q();
                } else {
                    mVarA.s(27639344);
                    mVarA.q();
                    eVarB = androidx.compose.ui.e.INSTANCE;
                }
                boolean z116 = z11;
                p001d0.w0 w0Var18 = w0VarA;
                p005k0.Function0.b(function0C15, x2.a(androidx.compose.foundation.lazy.layout.l.c(eVar110.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0C15, lazyLayoutSemanticStateA15, j1Var2, z7, z116, mVarA, (i21112 & 57344) | ((i21113 << 3) & 458752)).then(eVarB).then(lazyGridState.getItemAnimator$foundation_release().getModifier()), lazyGridState, j1Var2, z7, z116, w0Var18, lazyGridState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyGridState.getPrefetchState(), g0VarF15, mVarA, 0, 0);
                mVarA = mVarA;
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                w0Var3 = w0Var18;
                z10 = z116;
                s2Var3 = s2Var18;
                eVar4 = eVar110;
            } else {
                mVarA.n();
                s2Var3 = s2Var2;
                z10 = z8;
                eVar4 = eVar3;
                w0Var3 = w0Var2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: j0.g0
                    public final Object invoke(Object obj, Object obj2) {
                        return k0.c(eVar4, lazyGridState, f1Var, s2Var3, z10, z6, w0Var3, z7, overscrollEffect, mVar, eVar2, function1, i6, i7, i8, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 100663296;
        if ((i8 & 512) != 0) {
            if ((i6 & 805306368) == 0) {
                if (mVarA.changed(mVar)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i9 |= i15;
            }
            if ((i8 & 1024) != 0) {
                i16 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (mVarA.changed(eVar2)) {
                    i17 = 4;
                } else {
                    i17 = 2;
                }
                i16 = i7 | i17;
            } else {
                i16 = i7;
            }
            if ((i8 & 2048) != 0) {
                i16 |= 48;
            } else if ((i7 & 48) == 0) {
                i16 |= mVarA.P(function1) ? 32 : 16;
            }
            i18 = i16;
            if ((i9 & 306783379) == 306783378) {
                z9 = true;
            } else {
                z9 = true;
            }
            if (mVarA.e(z9, i9 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i22 != 0) {
                        eVar5 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar5 = eVar3;
                    }
                    if (i23 != 0) {
                        s2VarE = p2.e(x3.h.h(0));
                    } else {
                        s2VarE = s2Var2;
                    }
                    if (i10 == 0) {
                    }
                    if ((i8 & 64) != 0) {
                        w0VarA = t1.f10934a.a(mVarA, 6);
                        i19 = i9 & (-3670017);
                    } else {
                        i19 = i9;
                        w0VarA = w0Var2;
                    }
                } else {
                    if (i22 != 0) {
                        eVar5 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar5 = eVar3;
                    }
                    if (i23 != 0) {
                        s2VarE = p2.e(x3.h.h(0));
                    } else {
                        s2VarE = s2Var2;
                    }
                    if (i10 == 0) {
                    }
                    if ((i8 & 64) != 0) {
                        w0VarA = t1.f10934a.a(mVarA, 6);
                        i19 = i9 & (-3670017);
                    } else {
                        i19 = i9;
                        w0VarA = w0Var2;
                    }
                }
                mVarA.H();
                if (p008n1.w.P()) {
                    p008n1.w.Y(708740370, i19, i18, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:83)");
                }
                i20 = (i19 >> 3) & 14;
                Function0<x> function0C16 = c0.c(lazyGridState, function1, mVarA, (i18 & 112) | i20);
                int i21114 = i19 >> 9;
                LazyLayoutSemanticState lazyLayoutSemanticStateA16 = r1.a(lazyGridState, z11, mVarA, (i21114 & 112) | i20);
                objN = mVarA.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                    mVarA.G(objN);
                }
                kotlinx.coroutines.p0 p0Var16 = (kotlinx.coroutines.p0) objN;
                androidx.compose.ui.graphics.v0 v0Var16 = (androidx.compose.ui.graphics.v0) mVarA.l(androidx.compose.ui.platform.g1.i());
                if (((Boolean) mVarA.l(androidx.compose.ui.platform.g1.o())).booleanValue()) {
                    w1VarA = w1.INSTANCE.a();
                } else {
                    w1VarA = null;
                }
                androidx.compose.ui.e eVar111 = eVar5;
                int i21115 = i19;
                p005k0.g0 g0VarF16 = f(function0C16, lazyGridState, f1Var, s2VarE, z11, z6, eVar2, mVar, p0Var16, v0Var16, w1VarA, mVarA, ((i18 << 18) & 3670016) | (524272 & i19) | ((i19 >> 6) & 29360128), 0);
                s2 s2Var19 = s2VarE;
                if (z6) {
                    j1Var = p001d0.j1.Vertical;
                } else {
                    j1Var = p001d0.j1.Horizontal;
                }
                j1Var2 = j1Var;
                if (z7) {
                    mVarA.s(27343139);
                    eVarB = androidx.compose.foundation.lazy.layout.d.b(androidx.compose.ui.e.INSTANCE, d.a(lazyGridState, mVarA, i20), lazyGridState.getBeyondBoundsInfo(), z11, j1Var2);
                    mVarA.q();
                } else {
                    mVarA.s(27639344);
                    mVarA.q();
                    eVarB = androidx.compose.ui.e.INSTANCE;
                }
                boolean z117 = z11;
                p001d0.w0 w0Var19 = w0VarA;
                p005k0.Function0.b(function0C16, x2.a(androidx.compose.foundation.lazy.layout.l.c(eVar111.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0C16, lazyLayoutSemanticStateA16, j1Var2, z7, z117, mVarA, (i21114 & 57344) | ((i21115 << 3) & 458752)).then(eVarB).then(lazyGridState.getItemAnimator$foundation_release().getModifier()), lazyGridState, j1Var2, z7, z117, w0Var19, lazyGridState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyGridState.getPrefetchState(), g0VarF16, mVarA, 0, 0);
                mVarA = mVarA;
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                w0Var3 = w0Var19;
                z10 = z117;
                s2Var3 = s2Var19;
                eVar4 = eVar111;
            } else {
                mVarA.n();
                s2Var3 = s2Var2;
                z10 = z8;
                eVar4 = eVar3;
                w0Var3 = w0Var2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: j0.g0
                    public final Object invoke(Object obj, Object obj2) {
                        return k0.c(eVar4, lazyGridState, f1Var, s2Var3, z10, z6, w0Var3, z7, overscrollEffect, mVar, eVar2, function1, i6, i7, i8, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 805306368;
        if ((i8 & 1024) != 0) {
            i16 = i7 | 6;
        } else if ((i7 & 6) == 0) {
            if (mVarA.changed(eVar2)) {
                i17 = 4;
            } else {
                i17 = 2;
            }
            i16 = i7 | i17;
        } else {
            i16 = i7;
        }
        if ((i8 & 2048) != 0) {
            i16 |= 48;
        } else if ((i7 & 48) == 0) {
            i16 |= mVarA.P(function1) ? 32 : 16;
        }
        i18 = i16;
        if ((i9 & 306783379) == 306783378) {
            z9 = true;
        } else {
            z9 = true;
        }
        if (mVarA.e(z9, i9 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i22 != 0) {
                    eVar5 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar5 = eVar3;
                }
                if (i23 != 0) {
                    s2VarE = p2.e(x3.h.h(0));
                } else {
                    s2VarE = s2Var2;
                }
                if (i10 == 0) {
                }
                if ((i8 & 64) != 0) {
                    w0VarA = t1.f10934a.a(mVarA, 6);
                    i19 = i9 & (-3670017);
                } else {
                    i19 = i9;
                    w0VarA = w0Var2;
                }
            } else {
                if (i22 != 0) {
                    eVar5 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar5 = eVar3;
                }
                if (i23 != 0) {
                    s2VarE = p2.e(x3.h.h(0));
                } else {
                    s2VarE = s2Var2;
                }
                if (i10 == 0) {
                }
                if ((i8 & 64) != 0) {
                    w0VarA = t1.f10934a.a(mVarA, 6);
                    i19 = i9 & (-3670017);
                } else {
                    i19 = i9;
                    w0VarA = w0Var2;
                }
            }
            mVarA.H();
            if (p008n1.w.P()) {
                p008n1.w.Y(708740370, i19, i18, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:83)");
            }
            i20 = (i19 >> 3) & 14;
            Function0<x> function0C17 = c0.c(lazyGridState, function1, mVarA, (i18 & 112) | i20);
            int i21116 = i19 >> 9;
            LazyLayoutSemanticState lazyLayoutSemanticStateA17 = r1.a(lazyGridState, z11, mVarA, (i21116 & 112) | i20);
            objN = mVarA.N();
            if (objN == p008n1.m.INSTANCE.a()) {
                objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                mVarA.G(objN);
            }
            kotlinx.coroutines.p0 p0Var17 = (kotlinx.coroutines.p0) objN;
            androidx.compose.ui.graphics.v0 v0Var17 = (androidx.compose.ui.graphics.v0) mVarA.l(androidx.compose.ui.platform.g1.i());
            if (((Boolean) mVarA.l(androidx.compose.ui.platform.g1.o())).booleanValue()) {
                w1VarA = w1.INSTANCE.a();
            } else {
                w1VarA = null;
            }
            androidx.compose.ui.e eVar112 = eVar5;
            int i21117 = i19;
            p005k0.g0 g0VarF17 = f(function0C17, lazyGridState, f1Var, s2VarE, z11, z6, eVar2, mVar, p0Var17, v0Var17, w1VarA, mVarA, ((i18 << 18) & 3670016) | (524272 & i19) | ((i19 >> 6) & 29360128), 0);
            s2 s2Var110 = s2VarE;
            if (z6) {
                j1Var = p001d0.j1.Vertical;
            } else {
                j1Var = p001d0.j1.Horizontal;
            }
            j1Var2 = j1Var;
            if (z7) {
                mVarA.s(27343139);
                eVarB = androidx.compose.foundation.lazy.layout.d.b(androidx.compose.ui.e.INSTANCE, d.a(lazyGridState, mVarA, i20), lazyGridState.getBeyondBoundsInfo(), z11, j1Var2);
                mVarA.q();
            } else {
                mVarA.s(27639344);
                mVarA.q();
                eVarB = androidx.compose.ui.e.INSTANCE;
            }
            boolean z118 = z11;
            p001d0.w0 w0Var110 = w0VarA;
            p005k0.Function0.b(function0C17, x2.a(androidx.compose.foundation.lazy.layout.l.c(eVar112.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0C17, lazyLayoutSemanticStateA17, j1Var2, z7, z118, mVarA, (i21116 & 57344) | ((i21117 << 3) & 458752)).then(eVarB).then(lazyGridState.getItemAnimator$foundation_release().getModifier()), lazyGridState, j1Var2, z7, z118, w0Var110, lazyGridState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyGridState.getPrefetchState(), g0VarF17, mVarA, 0, 0);
            mVarA = mVarA;
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            w0Var3 = w0Var110;
            z10 = z118;
            s2Var3 = s2Var110;
            eVar4 = eVar112;
        } else {
            mVarA.n();
            s2Var3 = s2Var2;
            z10 = z8;
            eVar4 = eVar3;
            w0Var3 = w0Var2;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: j0.g0
                public final Object invoke(Object obj, Object obj2) {
                    return k0.c(eVar4, lazyGridState, f1Var, s2Var3, z10, z6, w0Var3, z7, overscrollEffect, mVar, eVar2, function1, i6, i7, i8, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(androidx.compose.ui.e eVar, LazyGridState lazyGridState, f1 f1Var, s2 s2Var, boolean z5, boolean z6, p001d0.w0 w0Var, boolean z7, OverscrollEffect overscrollEffect, androidx.compose.foundation.layout.j.m mVar, androidx.compose.foundation.layout.j.e eVar2, Function1 function1, int i6, int i7, int i8, p008n1.m mVar2, int i9) {
        b(eVar, lazyGridState, f1Var, s2Var, z5, z6, w0Var, z7, overscrollEffect, mVar, eVar2, function1, mVar2, b3.a(i6 | 1), b3.a(i7), i8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(androidx.compose.foundation.lazy.layout.a aVar, p001d0.j1 j1Var, List<t0> list, w0 w0Var) {
        Trace.beginSection("compose:lazy:cache_window:keepAroundItems");
        try {
            if (aVar.q() && !list.isEmpty()) {
                int iA = w.a((v) CollectionsKt.first(list), j1Var);
                int iA2 = w.a((v) CollectionsKt.last(list), j1Var);
                for (int prefetchWindowStartLine = aVar.getPrefetchWindowStartLine(); prefetchWindowStartLine < iA; prefetchWindowStartLine++) {
                    w0Var.d(prefetchWindowStartLine);
                }
                int i6 = iA2 + 1;
                int prefetchWindowEndLine = aVar.getPrefetchWindowEndLine();
                if (i6 <= prefetchWindowEndLine) {
                    while (true) {
                        w0Var.d(i6);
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

    /* JADX WARN: Code duplicated, block: B:45:0x008f A[PHI: r3
  0x008f: PHI (r3v23 boolean) = (r3v21 boolean), (r3v24 boolean) binds: [B:44:0x008d, B:40:0x0087] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x00da  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f4  */
    private static final p005k0.g0 f(Function0<? extends x> function0, LazyGridState lazyGridState, f1 f1Var, s2 s2Var, boolean z5, boolean z6, androidx.compose.foundation.layout.j.e eVar, androidx.compose.foundation.layout.j.m mVar, kotlinx.coroutines.p0 p0Var, androidx.compose.ui.graphics.v0 v0Var, w1 w1Var, p008n1.m mVar2, int i6, int i7) {
        boolean z7;
        boolean z8;
        boolean zChanged;
        Object objN;
        if (p008n1.w.P()) {
            p008n1.w.Y(-1030995717, i6, i7, "androidx.compose.foundation.lazy.grid.rememberLazyGridMeasurePolicy (LazyGrid.kt:180)");
        }
        boolean z9 = ((((i6 & 112) ^ 48) > 32 && mVar2.changed(lazyGridState)) || (i6 & 48) == 32) | ((((i6 & 896) ^ 384) > 256 && mVar2.changed(f1Var)) || (i6 & 384) == 256) | ((((i6 & 7168) ^ 3072) > 2048 && mVar2.changed(s2Var)) || (i6 & 3072) == 2048) | ((((57344 & i6) ^ 24576) > 16384 && mVar2.t(z5)) || (i6 & 24576) == 16384);
        if (((458752 & i6) ^ 196608) > 131072) {
            z7 = z6;
            if (mVar2.t(z7)) {
                z8 = true;
            }
            zChanged = z9 | z8 | ((((3670016 & i6) ^ 1572864) <= 1048576 && mVar2.changed(eVar)) || (i6 & 1572864) == 1048576) | ((((29360128 & i6) ^ 12582912) <= 8388608 && mVar2.changed(mVar)) || (i6 & 12582912) == 8388608) | mVar2.changed(v0Var);
            objN = mVar2.N();
            if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                a aVar = new a(lazyGridState, z7, s2Var, z5, function0, f1Var, mVar, eVar, p0Var, v0Var, w1Var);
                mVar2.G(aVar);
                objN = aVar;
            }
            p005k0.g0 g0Var = (p005k0.g0) objN;
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            return g0Var;
        }
        z7 = z6;
        if ((196608 & i6) == 131072) {
            z8 = true;
        } else {
            z8 = false;
        }
        zChanged = z9 | z8 | ((((3670016 & i6) ^ 1572864) <= 1048576 && mVar2.changed(eVar)) || (i6 & 1572864) == 1048576) | ((((29360128 & i6) ^ 12582912) <= 8388608 && mVar2.changed(mVar)) || (i6 & 12582912) == 8388608) | mVar2.changed(v0Var);
        objN = mVar2.N();
        if (zChanged) {
            a aVar2 = new a(lazyGridState, z7, s2Var, z5, function0, f1Var, mVar, eVar, p0Var, v0Var, w1Var);
            mVar2.G(aVar2);
            objN = aVar2;
        } else {
            a aVar3 = new a(lazyGridState, z7, s2Var, z5, function0, f1Var, mVar, eVar, p0Var, v0Var, w1Var);
            mVar2.G(aVar3);
            objN = aVar3;
        }
        p005k0.g0 g0Var2 = (p005k0.g0) objN;
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return g0Var2;
    }
}
