package i0;

import android.os.Trace;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState;
import androidx.compose.foundation.w2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.baidu.location.LocationConst;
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
import p002c0.s1;
import p006j0.w1;
import p008k1.d3;
import p008k1.k2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u008a\u0001\u0010\u0019\u001a\u00020\u00162\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0017\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014¢\u0006\u0002\b\u0017H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001as\u0010%\u001a\u00020$2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0003¢\u0006\u0004\b%\u0010&\u001a1\u0010/\u001a\u00020\u0016*\u00020'2\u0006\u0010)\u001a\u00020(2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100¨\u00061"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Li0/f1;", "slots", "Landroidx/compose/foundation/layout/r2;", "contentPadding", "", "reverseLayout", "isVertical", "Lc0/w0;", "flingBehavior", "userScrollEnabled", "Landroidx/compose/foundation/OverscrollEffect;", "overscrollEffect", "Landroidx/compose/foundation/layout/i$m;", "verticalArrangement", "Landroidx/compose/foundation/layout/i$e;", "horizontalArrangement", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/grid/LazyGridScope;", "", "Lkotlin/ExtensionFunctionType;", "content", "b", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/grid/LazyGridState;Li0/f1;Landroidx/compose/foundation/layout/r2;ZZLc0/w0;ZLandroidx/compose/foundation/OverscrollEffect;Landroidx/compose/foundation/layout/i$m;Landroidx/compose/foundation/layout/i$e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "Lkotlin/Function0;", "Li0/x;", "itemProviderLambda", "Lkotlinx/coroutines/p0;", "coroutineScope", "Landroidx/compose/ui/graphics/v0;", "graphicsContext", "Lj0/w1;", "stickyItemsScrollBehavior", "Lj0/g0;", "f", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/grid/LazyGridState;Li0/f1;Landroidx/compose/foundation/layout/r2;ZZLandroidx/compose/foundation/layout/i$e;Landroidx/compose/foundation/layout/i$m;Lkotlinx/coroutines/p0;Landroidx/compose/ui/graphics/v0;Lj0/w1;Landroidx/compose/runtime/Composer;II)Lj0/g0;", "Landroidx/compose/foundation/lazy/layout/a;", "Lc0/j1;", "orientation", "", "Li0/t0;", "visibleItemsList", "Li0/w0;", "measuredLineProvider", "e", "(Landroidx/compose/foundation/lazy/layout/a;Lc0/j1;Ljava/util/List;Li0/w0;)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyGrid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGrid.kt\nandroidx/compose/foundation/lazy/grid/LazyGridKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n*L\n1#1,458:1\n113#2:459\n607#3:460\n604#3,6:461\n1282#4,3:467\n1285#4,3:471\n1282#4,6:476\n605#5:470\n75#6:474\n75#6:475\n27#7,5:482\n*S KotlinDebug\n*F\n+ 1 LazyGrid.kt\nandroidx/compose/foundation/lazy/grid/LazyGridKt\n*L\n67#1:459\n89#1:460\n89#1:461,6\n89#1:467,3\n89#1:471,3\n181#1:476,6\n89#1:470\n90#1:474\n91#1:475\n441#1:482,5\n*E\n"})
public final class k0 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyGrid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGrid.kt\nandroidx/compose/foundation/lazy/grid/LazyGridKt$rememberLazyGridMeasurePolicy$1$1\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 6 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,458:1\n109#2,5:459\n109#2,5:464\n32#3:469\n32#3:471\n80#4:470\n80#4:472\n604#5,7:473\n35#6,5:480\n*S KotlinDebug\n*F\n+ 1 LazyGrid.kt\nandroidx/compose/foundation/lazy/grid/LazyGridKt$rememberLazyGridMeasurePolicy$1$1\n*L\n241#1:459,5\n246#1:464,5\n263#1:469\n270#1:471\n263#1:470\n270#1:472\n354#1:473,7\n338#1:480,5\n*E\n"})
    static final class a implements p006j0.g0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ LazyGridState f17126a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f17127b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ r2 f17128c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f17129d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0<x> f17130e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ f1 f17131f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.i.m f17132g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.i.e f17133h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.p0 f17134i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.v0 f17135j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ w1 f17136k;

        /* JADX INFO: renamed from: i0.k0$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J_\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"i0/k0$a$a", "Li0/u0;", "", "index", "", "key", "contentType", "crossAxisSize", "mainAxisSpacing", "", "Landroidx/compose/ui/layout/v;", "placeables", "Lu3/b;", "constraints", "lane", "span", "Li0/t0;", "c", "(ILjava/lang/Object;Ljava/lang/Object;IILjava/util/List;JII)Li0/t0;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class C0221a extends u0 {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ p006j0.h0 f17137e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ LazyGridState f17138f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ boolean f17139g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ boolean f17140h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ int f17141i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ int f17142j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ long f17143k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0221a(x xVar, p006j0.h0 h0Var, int i6, LazyGridState lazyGridState, boolean z6, boolean z7, int i7, int i8, long j6) {
                super(xVar, h0Var, i6);
                this.f17137e = h0Var;
                this.f17138f = lazyGridState;
                this.f17139g = z6;
                this.f17140h = z7;
                this.f17141i = i7;
                this.f17142j = i8;
                this.f17143k = j6;
            }

            @Override // i0.u0
            public t0 c(int index, Object key, Object contentType, int crossAxisSize, int mainAxisSpacing, List<? extends androidx.compose.ui.layout.v> placeables, long constraints, int lane, int span) {
                return new t0(index, key, this.f17139g, crossAxisSize, mainAxisSpacing, this.f17140h, this.f17137e.getLayoutDirection(), this.f17141i, this.f17142j, placeables, this.f17143k, contentType, this.f17138f.getItemAnimator$foundation_release(), constraints, lane, span, null);
            }
        }

        @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J;\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"i0/k0$a$b", "Li0/w0;", "", "index", "", "Li0/t0;", "items", "", "Li0/c;", "spans", "mainAxisSpacing", "Li0/v0;", "b", "(I[Li0/t0;Ljava/util/List;I)Li0/v0;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class b extends w0 {

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ boolean f17144g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ e1 f17145h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(boolean z6, e1 e1Var, int i6, int i7, C0221a c0221a, i1 i1Var) {
                super(z6, e1Var, i6, i7, c0221a, i1Var);
                this.f17144g = z6;
                this.f17145h = e1Var;
            }

            @Override // i0.w0
            public v0 b(int index, t0[] items, List<c> spans, int mainAxisSpacing) {
                return new v0(index, items, this.f17145h, spans, this.f17144g, mainAxisSpacing);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(LazyGridState lazyGridState, boolean z6, r2 r2Var, boolean z7, Function0<? extends x> function0, f1 f1Var, androidx.compose.foundation.layout.i.m mVar, androidx.compose.foundation.layout.i.e eVar, kotlinx.coroutines.p0 p0Var, androidx.compose.ui.graphics.v0 v0Var, w1 w1Var) {
            this.f17126a = lazyGridState;
            this.f17127b = z6;
            this.f17128c = r2Var;
            this.f17129d = z7;
            this.f17130e = function0;
            this.f17131f = f1Var;
            this.f17132g = mVar;
            this.f17133h = eVar;
            this.f17134i = p0Var;
            this.f17135j = v0Var;
            this.f17136k = w1Var;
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
                arrayList.add(TuplesKt.to(Integer.valueOf(firstItemIndex), u3.b.a(bVar.a(i7, iD))));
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
        public static final u2.e0 g(p006j0.h0 h0Var, long j6, int i6, int i7, int i8, int i9, Function1 function1) {
            return h0Var.E1(u3.c.g(j6, i8 + i6), u3.c.f(j6, i9 + i7), MapsKt.emptyMap(), function1);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX WARN: Type inference failed for: r3v11, types: [i0.i0] */
        @Override // p006j0.g0
        public final u2.e0 a(final p006j0.h0 h0Var, final long j6) throws KotlinNothingValueException {
            float spacing;
            long jD;
            int iE;
            int firstVisibleItemScrollOffset;
            p006j0.n1.a(this.f17126a.m10getMeasurementScopeInvalidatorzYiylxw$foundation_release());
            boolean z6 = this.f17126a.getHasLookaheadOccurred() || h0Var.i1();
            androidx.compose.foundation.x.a(j6, this.f17127b ? p002c0.j1.Vertical : p002c0.j1.Horizontal);
            int iO1 = this.f17127b ? h0Var.o1(this.f17128c.c(h0Var.getLayoutDirection())) : h0Var.o1(o2.k(this.f17128c, h0Var.getLayoutDirection()));
            int iO2 = this.f17127b ? h0Var.o1(this.f17128c.b(h0Var.getLayoutDirection())) : h0Var.o1(o2.j(this.f17128c, h0Var.getLayoutDirection()));
            int iO3 = h0Var.o1(this.f17128c.getTop());
            int iO4 = h0Var.o1(this.f17128c.getBottom());
            final int i6 = iO3 + iO4;
            final int i7 = iO1 + iO2;
            boolean z7 = this.f17127b;
            int i8 = z7 ? i6 : i7;
            if (z7 && !this.f17129d) {
                iO2 = iO3;
            } else if (z7 && this.f17129d) {
                iO2 = iO4;
            } else if (!z7 && !this.f17129d) {
                iO2 = iO1;
            }
            int i9 = i8 - iO2;
            long jI = u3.c.i(j6, -i7, -i6);
            x xVar = (x) this.f17130e.invoke();
            final i1 i1VarH = xVar.h();
            e1 e1VarA = this.f17131f.a(h0Var, jI);
            int length = e1VarA.getSizes().length;
            i1VarH.j(length);
            if (this.f17127b) {
                androidx.compose.foundation.layout.i.m mVar = this.f17132g;
                if (mVar == null) {
                    f0.e.b("null verticalArrangement when isVertical == true");
                    throw new KotlinNothingValueException();
                }
                spacing = mVar.getSpacing();
            } else {
                androidx.compose.foundation.layout.i.e eVar = this.f17133h;
                if (eVar == null) {
                    f0.e.b("null horizontalArrangement when isVertical == false");
                    throw new KotlinNothingValueException();
                }
                spacing = eVar.getSpacing();
            }
            int iO5 = h0Var.o1(spacing);
            int itemCount = xVar.getItemCount();
            int iK = this.f17127b ? u3.b.k(j6) - i6 : u3.b.l(j6) - i7;
            if (!this.f17129d || iK > 0) {
                jD = u3.n.d((((long) iO1) << 32) | (((long) iO3) & 4294967295L));
            } else {
                boolean z8 = this.f17127b;
                if (!z8) {
                    iO1 += iK;
                }
                if (z8) {
                    iO3 += iK;
                }
                jD = u3.n.d((((long) iO1) << 32) | (((long) iO3) & 4294967295L));
            }
            int i10 = iO2;
            C0221a c0221a = new C0221a(xVar, h0Var, iO5, this.f17126a, this.f17127b, this.f17129d, i10, i9, jD);
            final b bVar = new b(this.f17127b, e1VarA, itemCount, iO5, c0221a, i1VarH);
            Function1 function1 = new Function1() { // from class: i0.h0
                public final Object invoke(Object obj) {
                    return k0.a.e(i1VarH, bVar, ((Integer) obj).intValue());
                }
            };
            ?? r6 = new Function1() { // from class: i0.i0
                public final Object invoke(Object obj) {
                    return Integer.valueOf(k0.a.f(i1VarH, ((Integer) obj).intValue()));
                }
            };
            androidx.compose.runtime.snapshots.g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
            LazyGridState lazyGridState = this.f17126a;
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
                s0 s0VarI = r0.i(itemCount, bVar, c0221a, iK, i10, i9, iO5, i11, firstVisibleItemScrollOffset, (h0Var.i1() || !z6) ? this.f17126a.getScrollToBeConsumed() : this.f17126a.getScrollDeltaBetweenPasses$foundation_release(), jI, this.f17127b, this.f17132g, this.f17133h, this.f17129d, h0Var, this.f17126a.getItemAnimator$foundation_release(), length, p006j0.o.a(xVar, this.f17126a.getPinnedItems(), this.f17126a.getBeyondBoundsInfo()), z6, h0Var.i1(), this.f17126a.getApproachLayoutInfo(), this.f17134i, this.f17126a.m11getPlacementScopeInvalidatorzYiylxw$foundation_release(), this.f17135j, function1, r6, this.f17136k, new Function3() { // from class: i0.j0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return k0.a.g(h0Var, j6, i7, i6, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), (Function1) obj3);
                    }
                });
                LazyGridState.applyMeasureResult$foundation_release$default(this.f17126a, s0VarI, h0Var.i1(), false, 4, null);
                Object prefetchStrategy = this.f17126a.getPrefetchStrategy();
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
  0x01a6: PHI (r2v17 androidx.compose.ui.Modifier) = (r2v10 androidx.compose.ui.Modifier), (r2v20 androidx.compose.ui.Modifier) binds: [B:161:0x01c3, B:149:0x01a3] A[DONT_GENERATE, DONT_INLINE]
  0x01a6: PHI (r3v17 androidx.compose.foundation.layout.r2) = (r3v5 androidx.compose.foundation.layout.r2), (r3v18 androidx.compose.foundation.layout.r2) binds: [B:161:0x01c3, B:149:0x01a3] A[DONT_GENERATE, DONT_INLINE]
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
    public static final void b(Modifier modifier, final LazyGridState lazyGridState, final f1 f1Var, r2 r2Var, boolean z6, final boolean z7, p002c0.w0 w0Var, final boolean z8, final OverscrollEffect overscrollEffect, final androidx.compose.foundation.layout.i.m mVar, final androidx.compose.foundation.layout.i.e eVar, final Function1<? super LazyGridScope, Unit> function1, Composer composer, final int i6, final int i7, final int i8) {
        Modifier modifier2;
        int i9;
        r2 r2Var2;
        int i10;
        boolean z9;
        int i11;
        int i12;
        p002c0.w0 w0Var2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z10;
        final r2 r2Var3;
        final boolean z11;
        final Modifier modifier3;
        final p002c0.w0 w0Var3;
        d3 d3VarF;
        Modifier modifier4;
        r2 r2VarE;
        boolean z12;
        p002c0.w0 w0VarA;
        int i19;
        int i20;
        Object objO;
        w1 w1VarA;
        p002c0.j1 j1Var;
        p002c0.j1 j1Var2;
        Modifier modifierB;
        int i21;
        Composer composerD = composer.D(708740370);
        int i22 = i8 & 1;
        if (i22 != 0) {
            i9 = i6 | 6;
            modifier2 = modifier;
        } else if ((i6 & 6) == 0) {
            modifier2 = modifier;
            i9 = (composerD.changed(modifier2) ? 4 : 2) | i6;
        } else {
            modifier2 = modifier;
            i9 = i6;
        }
        if ((i8 & 2) != 0) {
            i9 |= 48;
        } else if ((i6 & 48) == 0) {
            i9 |= composerD.changed(lazyGridState) ? 32 : 16;
        }
        if ((i8 & 4) != 0) {
            i9 |= 384;
        } else if ((i6 & 384) == 0) {
            i9 |= (i6 & 512) == 0 ? composerD.changed(f1Var) : composerD.R(f1Var) ? 256 : 128;
        }
        int i23 = i8 & 8;
        if (i23 == 0) {
            if ((i6 & 3072) == 0) {
                r2Var2 = r2Var;
                i9 |= composerD.changed(r2Var2) ? 2048 : 1024;
            }
            i10 = i8 & 16;
            if (i10 != 0) {
                if ((i6 & 24576) == 0) {
                    z9 = z6;
                    if (composerD.w(z9)) {
                        i11 = 16384;
                    } else {
                        i11 = 8192;
                    }
                    i9 |= i11;
                }
                if ((i8 & 32) != 0) {
                    i9 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (composerD.w(z7)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i9 |= i12;
                }
                if ((i6 & 1572864) == 0) {
                    w0Var2 = w0Var;
                    if ((i8 & 64) == 0 || !composerD.changed(w0Var2)) {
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
                    if (composerD.w(z8)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i9 |= i13;
                }
                if ((i8 & 256) != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerD.changed(overscrollEffect)) {
                            i14 = 67108864;
                        } else {
                            i14 = 33554432;
                        }
                        i9 |= i14;
                    }
                    if ((i8 & 512) != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (composerD.changed(mVar)) {
                                i15 = 536870912;
                            } else {
                                i15 = 268435456;
                            }
                            i9 |= i15;
                        }
                        if ((i8 & 1024) != 0) {
                            i16 = i7 | 6;
                        } else if ((i7 & 6) == 0) {
                            if (composerD.changed(eVar)) {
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
                            i16 |= composerD.R(function1) ? 32 : 16;
                        }
                        i18 = i16;
                        if ((i9 & 306783379) == 306783378 || (i18 & 19) != 18) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (composerD.g(z10, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0 || composerD.s()) {
                                if (i22 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if (i23 != 0) {
                                    r2VarE = o2.e(u3.h.h(0));
                                } else {
                                    r2VarE = r2Var2;
                                }
                                z12 = i10 == 0 ? z9 : false;
                                if ((i8 & 64) != 0) {
                                    w0VarA = s1.f10432a.a(composerD, 6);
                                    i19 = i9 & (-3670017);
                                }
                                composerD.J();
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.Y(708740370, i19, i18, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:83)");
                                }
                                i20 = (i19 >> 3) & 14;
                                Function0<x> function0C = c0.c(lazyGridState, function1, composerD, (i18 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | i20);
                                int i24 = i19 >> 9;
                                LazyLayoutSemanticState lazyLayoutSemanticStateA = r1.a(lazyGridState, z12, composerD, (i24 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | i20);
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                                    composerD.I(objO);
                                }
                                kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) objO;
                                androidx.compose.ui.graphics.v0 v0Var = (androidx.compose.ui.graphics.v0) composerD.p(androidx.compose.ui.platform.g1.i());
                                if (((Boolean) composerD.p(androidx.compose.ui.platform.g1.o())).booleanValue()) {
                                    w1VarA = null;
                                } else {
                                    w1VarA = w1.INSTANCE.a();
                                }
                                Modifier modifier5 = modifier4;
                                int i25 = i19;
                                p006j0.g0 g0VarF = f(function0C, lazyGridState, f1Var, r2VarE, z12, z7, eVar, mVar, p0Var, v0Var, w1VarA, composerD, ((i18 << 18) & 3670016) | (524272 & i19) | ((i19 >> 6) & 29360128), 0);
                                r2 r2Var4 = r2VarE;
                                if (z7) {
                                    j1Var = p002c0.j1.Vertical;
                                } else {
                                    j1Var = p002c0.j1.Horizontal;
                                }
                                j1Var2 = j1Var;
                                if (z8) {
                                    composerD.v(27343139);
                                    modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, d.a(lazyGridState, composerD, i20), lazyGridState.getBeyondBoundsInfo(), z12, j1Var2);
                                    composerD.t();
                                } else {
                                    composerD.v(27639344);
                                    composerD.t();
                                    modifierB = Modifier.INSTANCE;
                                }
                                boolean z13 = z12;
                                p002c0.w0 w0Var4 = w0VarA;
                                p006j0.Function0.b(function0C, w2.a(androidx.compose.foundation.lazy.layout.l.c(modifier5.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0C, lazyLayoutSemanticStateA, j1Var2, z8, z13, composerD, (i24 & 57344) | ((i25 << 3) & 458752)).then(modifierB).then(lazyGridState.getItemAnimator$foundation_release().getModifier()), lazyGridState, j1Var2, z8, z13, w0Var4, lazyGridState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyGridState.getPrefetchState(), g0VarF, composerD, 0, 0);
                                composerD = composerD;
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.X();
                                }
                                w0Var3 = w0Var4;
                                z11 = z13;
                                r2Var3 = r2Var4;
                                modifier3 = modifier5;
                            } else {
                                composerD.r();
                                if ((i8 & 64) != 0) {
                                    i9 &= -3670017;
                                }
                                r2VarE = r2Var2;
                                z12 = z9;
                                modifier4 = modifier2;
                            }
                            i19 = i9;
                            w0VarA = w0Var2;
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(708740370, i19, i18, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:83)");
                            }
                            i20 = (i19 >> 3) & 14;
                            Function0<x> function0C2 = c0.c(lazyGridState, function1, composerD, (i18 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | i20);
                            int i26 = i19 >> 9;
                            LazyLayoutSemanticState lazyLayoutSemanticStateA2 = r1.a(lazyGridState, z12, composerD, (i26 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | i20);
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                                composerD.I(objO);
                            }
                            kotlinx.coroutines.p0 p0Var2 = (kotlinx.coroutines.p0) objO;
                            androidx.compose.ui.graphics.v0 v0Var2 = (androidx.compose.ui.graphics.v0) composerD.p(androidx.compose.ui.platform.g1.i());
                            if (((Boolean) composerD.p(androidx.compose.ui.platform.g1.o())).booleanValue()) {
                                w1VarA = w1.INSTANCE.a();
                            } else {
                                w1VarA = null;
                            }
                            Modifier modifier6 = modifier4;
                            int i27 = i19;
                            p006j0.g0 g0VarF2 = f(function0C2, lazyGridState, f1Var, r2VarE, z12, z7, eVar, mVar, p0Var2, v0Var2, w1VarA, composerD, ((i18 << 18) & 3670016) | (524272 & i19) | ((i19 >> 6) & 29360128), 0);
                            r2 r2Var5 = r2VarE;
                            if (z7) {
                                j1Var = p002c0.j1.Vertical;
                            } else {
                                j1Var = p002c0.j1.Horizontal;
                            }
                            j1Var2 = j1Var;
                            if (z8) {
                                composerD.v(27343139);
                                modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, d.a(lazyGridState, composerD, i20), lazyGridState.getBeyondBoundsInfo(), z12, j1Var2);
                                composerD.t();
                            } else {
                                composerD.v(27639344);
                                composerD.t();
                                modifierB = Modifier.INSTANCE;
                            }
                            boolean z14 = z12;
                            p002c0.w0 w0Var5 = w0VarA;
                            p006j0.Function0.b(function0C2, w2.a(androidx.compose.foundation.lazy.layout.l.c(modifier6.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0C2, lazyLayoutSemanticStateA2, j1Var2, z8, z14, composerD, (i26 & 57344) | ((i27 << 3) & 458752)).then(modifierB).then(lazyGridState.getItemAnimator$foundation_release().getModifier()), lazyGridState, j1Var2, z8, z14, w0Var5, lazyGridState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyGridState.getPrefetchState(), g0VarF2, composerD, 0, 0);
                            composerD = composerD;
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            w0Var3 = w0Var5;
                            z11 = z14;
                            r2Var3 = r2Var5;
                            modifier3 = modifier6;
                        } else {
                            composerD.r();
                            r2Var3 = r2Var2;
                            z11 = z9;
                            modifier3 = modifier2;
                            w0Var3 = w0Var2;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: i0.g0
                                public final Object invoke(Object obj, Object obj2) {
                                    return k0.c(modifier3, lazyGridState, f1Var, r2Var3, z11, z7, w0Var3, z8, overscrollEffect, mVar, eVar, function1, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 805306368;
                    if ((i8 & 1024) != 0) {
                        i16 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (composerD.changed(eVar)) {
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
                        i16 |= composerD.R(function1) ? 32 : 16;
                    }
                    i18 = i16;
                    if ((i9 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (composerD.g(z10, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i23 != 0) {
                                r2VarE = o2.e(u3.h.h(0));
                            } else {
                                r2VarE = r2Var2;
                            }
                            if (i10 == 0) {
                            }
                            if ((i8 & 64) != 0) {
                                w0VarA = s1.f10432a.a(composerD, 6);
                                i19 = i9 & (-3670017);
                            } else {
                                i19 = i9;
                                w0VarA = w0Var2;
                            }
                        } else {
                            if (i22 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i23 != 0) {
                                r2VarE = o2.e(u3.h.h(0));
                            } else {
                                r2VarE = r2Var2;
                            }
                            if (i10 == 0) {
                            }
                            if ((i8 & 64) != 0) {
                                w0VarA = s1.f10432a.a(composerD, 6);
                                i19 = i9 & (-3670017);
                            } else {
                                i19 = i9;
                                w0VarA = w0Var2;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(708740370, i19, i18, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:83)");
                        }
                        i20 = (i19 >> 3) & 14;
                        Function0<x> function0C3 = c0.c(lazyGridState, function1, composerD, (i18 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | i20);
                        int i28 = i19 >> 9;
                        LazyLayoutSemanticState lazyLayoutSemanticStateA3 = r1.a(lazyGridState, z12, composerD, (i28 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | i20);
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                            composerD.I(objO);
                        }
                        kotlinx.coroutines.p0 p0Var3 = (kotlinx.coroutines.p0) objO;
                        androidx.compose.ui.graphics.v0 v0Var3 = (androidx.compose.ui.graphics.v0) composerD.p(androidx.compose.ui.platform.g1.i());
                        if (((Boolean) composerD.p(androidx.compose.ui.platform.g1.o())).booleanValue()) {
                            w1VarA = w1.INSTANCE.a();
                        } else {
                            w1VarA = null;
                        }
                        Modifier modifier7 = modifier4;
                        int i29 = i19;
                        p006j0.g0 g0VarF3 = f(function0C3, lazyGridState, f1Var, r2VarE, z12, z7, eVar, mVar, p0Var3, v0Var3, w1VarA, composerD, ((i18 << 18) & 3670016) | (524272 & i19) | ((i19 >> 6) & 29360128), 0);
                        r2 r2Var6 = r2VarE;
                        if (z7) {
                            j1Var = p002c0.j1.Vertical;
                        } else {
                            j1Var = p002c0.j1.Horizontal;
                        }
                        j1Var2 = j1Var;
                        if (z8) {
                            composerD.v(27343139);
                            modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, d.a(lazyGridState, composerD, i20), lazyGridState.getBeyondBoundsInfo(), z12, j1Var2);
                            composerD.t();
                        } else {
                            composerD.v(27639344);
                            composerD.t();
                            modifierB = Modifier.INSTANCE;
                        }
                        boolean z15 = z12;
                        p002c0.w0 w0Var6 = w0VarA;
                        p006j0.Function0.b(function0C3, w2.a(androidx.compose.foundation.lazy.layout.l.c(modifier7.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0C3, lazyLayoutSemanticStateA3, j1Var2, z8, z15, composerD, (i28 & 57344) | ((i29 << 3) & 458752)).then(modifierB).then(lazyGridState.getItemAnimator$foundation_release().getModifier()), lazyGridState, j1Var2, z8, z15, w0Var6, lazyGridState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyGridState.getPrefetchState(), g0VarF3, composerD, 0, 0);
                        composerD = composerD;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        w0Var3 = w0Var6;
                        z11 = z15;
                        r2Var3 = r2Var6;
                        modifier3 = modifier7;
                    } else {
                        composerD.r();
                        r2Var3 = r2Var2;
                        z11 = z9;
                        modifier3 = modifier2;
                        w0Var3 = w0Var2;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: i0.g0
                            public final Object invoke(Object obj, Object obj2) {
                                return k0.c(modifier3, lazyGridState, f1Var, r2Var3, z11, z7, w0Var3, z8, overscrollEffect, mVar, eVar, function1, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 100663296;
                if ((i8 & 512) != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.changed(mVar)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                        i9 |= i15;
                    }
                    if ((i8 & 1024) != 0) {
                        i16 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (composerD.changed(eVar)) {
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
                        i16 |= composerD.R(function1) ? 32 : 16;
                    }
                    i18 = i16;
                    if ((i9 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (composerD.g(z10, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i23 != 0) {
                                r2VarE = o2.e(u3.h.h(0));
                            } else {
                                r2VarE = r2Var2;
                            }
                            if (i10 == 0) {
                            }
                            if ((i8 & 64) != 0) {
                                w0VarA = s1.f10432a.a(composerD, 6);
                                i19 = i9 & (-3670017);
                            } else {
                                i19 = i9;
                                w0VarA = w0Var2;
                            }
                        } else {
                            if (i22 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i23 != 0) {
                                r2VarE = o2.e(u3.h.h(0));
                            } else {
                                r2VarE = r2Var2;
                            }
                            if (i10 == 0) {
                            }
                            if ((i8 & 64) != 0) {
                                w0VarA = s1.f10432a.a(composerD, 6);
                                i19 = i9 & (-3670017);
                            } else {
                                i19 = i9;
                                w0VarA = w0Var2;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(708740370, i19, i18, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:83)");
                        }
                        i20 = (i19 >> 3) & 14;
                        Function0<x> function0C4 = c0.c(lazyGridState, function1, composerD, (i18 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | i20);
                        int i210 = i19 >> 9;
                        LazyLayoutSemanticState lazyLayoutSemanticStateA4 = r1.a(lazyGridState, z12, composerD, (i210 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | i20);
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                            composerD.I(objO);
                        }
                        kotlinx.coroutines.p0 p0Var4 = (kotlinx.coroutines.p0) objO;
                        androidx.compose.ui.graphics.v0 v0Var4 = (androidx.compose.ui.graphics.v0) composerD.p(androidx.compose.ui.platform.g1.i());
                        if (((Boolean) composerD.p(androidx.compose.ui.platform.g1.o())).booleanValue()) {
                            w1VarA = w1.INSTANCE.a();
                        } else {
                            w1VarA = null;
                        }
                        Modifier modifier8 = modifier4;
                        int i211 = i19;
                        p006j0.g0 g0VarF4 = f(function0C4, lazyGridState, f1Var, r2VarE, z12, z7, eVar, mVar, p0Var4, v0Var4, w1VarA, composerD, ((i18 << 18) & 3670016) | (524272 & i19) | ((i19 >> 6) & 29360128), 0);
                        r2 r2Var7 = r2VarE;
                        if (z7) {
                            j1Var = p002c0.j1.Vertical;
                        } else {
                            j1Var = p002c0.j1.Horizontal;
                        }
                        j1Var2 = j1Var;
                        if (z8) {
                            composerD.v(27343139);
                            modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, d.a(lazyGridState, composerD, i20), lazyGridState.getBeyondBoundsInfo(), z12, j1Var2);
                            composerD.t();
                        } else {
                            composerD.v(27639344);
                            composerD.t();
                            modifierB = Modifier.INSTANCE;
                        }
                        boolean z16 = z12;
                        p002c0.w0 w0Var7 = w0VarA;
                        p006j0.Function0.b(function0C4, w2.a(androidx.compose.foundation.lazy.layout.l.c(modifier8.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0C4, lazyLayoutSemanticStateA4, j1Var2, z8, z16, composerD, (i210 & 57344) | ((i211 << 3) & 458752)).then(modifierB).then(lazyGridState.getItemAnimator$foundation_release().getModifier()), lazyGridState, j1Var2, z8, z16, w0Var7, lazyGridState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyGridState.getPrefetchState(), g0VarF4, composerD, 0, 0);
                        composerD = composerD;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        w0Var3 = w0Var7;
                        z11 = z16;
                        r2Var3 = r2Var7;
                        modifier3 = modifier8;
                    } else {
                        composerD.r();
                        r2Var3 = r2Var2;
                        z11 = z9;
                        modifier3 = modifier2;
                        w0Var3 = w0Var2;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: i0.g0
                            public final Object invoke(Object obj, Object obj2) {
                                return k0.c(modifier3, lazyGridState, f1Var, r2Var3, z11, z7, w0Var3, z8, overscrollEffect, mVar, eVar, function1, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i8 & 1024) != 0) {
                    i16 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.changed(eVar)) {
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
                    i16 |= composerD.R(function1) ? 32 : 16;
                }
                i18 = i16;
                if ((i9 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (composerD.g(z10, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i23 != 0) {
                            r2VarE = o2.e(u3.h.h(0));
                        } else {
                            r2VarE = r2Var2;
                        }
                        if (i10 == 0) {
                        }
                        if ((i8 & 64) != 0) {
                            w0VarA = s1.f10432a.a(composerD, 6);
                            i19 = i9 & (-3670017);
                        } else {
                            i19 = i9;
                            w0VarA = w0Var2;
                        }
                    } else {
                        if (i22 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i23 != 0) {
                            r2VarE = o2.e(u3.h.h(0));
                        } else {
                            r2VarE = r2Var2;
                        }
                        if (i10 == 0) {
                        }
                        if ((i8 & 64) != 0) {
                            w0VarA = s1.f10432a.a(composerD, 6);
                            i19 = i9 & (-3670017);
                        } else {
                            i19 = i9;
                            w0VarA = w0Var2;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(708740370, i19, i18, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:83)");
                    }
                    i20 = (i19 >> 3) & 14;
                    Function0<x> function0C5 = c0.c(lazyGridState, function1, composerD, (i18 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | i20);
                    int i212 = i19 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateA5 = r1.a(lazyGridState, z12, composerD, (i212 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | i20);
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO);
                    }
                    kotlinx.coroutines.p0 p0Var5 = (kotlinx.coroutines.p0) objO;
                    androidx.compose.ui.graphics.v0 v0Var5 = (androidx.compose.ui.graphics.v0) composerD.p(androidx.compose.ui.platform.g1.i());
                    if (((Boolean) composerD.p(androidx.compose.ui.platform.g1.o())).booleanValue()) {
                        w1VarA = w1.INSTANCE.a();
                    } else {
                        w1VarA = null;
                    }
                    Modifier modifier9 = modifier4;
                    int i213 = i19;
                    p006j0.g0 g0VarF5 = f(function0C5, lazyGridState, f1Var, r2VarE, z12, z7, eVar, mVar, p0Var5, v0Var5, w1VarA, composerD, ((i18 << 18) & 3670016) | (524272 & i19) | ((i19 >> 6) & 29360128), 0);
                    r2 r2Var8 = r2VarE;
                    if (z7) {
                        j1Var = p002c0.j1.Vertical;
                    } else {
                        j1Var = p002c0.j1.Horizontal;
                    }
                    j1Var2 = j1Var;
                    if (z8) {
                        composerD.v(27343139);
                        modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, d.a(lazyGridState, composerD, i20), lazyGridState.getBeyondBoundsInfo(), z12, j1Var2);
                        composerD.t();
                    } else {
                        composerD.v(27639344);
                        composerD.t();
                        modifierB = Modifier.INSTANCE;
                    }
                    boolean z17 = z12;
                    p002c0.w0 w0Var8 = w0VarA;
                    p006j0.Function0.b(function0C5, w2.a(androidx.compose.foundation.lazy.layout.l.c(modifier9.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0C5, lazyLayoutSemanticStateA5, j1Var2, z8, z17, composerD, (i212 & 57344) | ((i213 << 3) & 458752)).then(modifierB).then(lazyGridState.getItemAnimator$foundation_release().getModifier()), lazyGridState, j1Var2, z8, z17, w0Var8, lazyGridState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyGridState.getPrefetchState(), g0VarF5, composerD, 0, 0);
                    composerD = composerD;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    w0Var3 = w0Var8;
                    z11 = z17;
                    r2Var3 = r2Var8;
                    modifier3 = modifier9;
                } else {
                    composerD.r();
                    r2Var3 = r2Var2;
                    z11 = z9;
                    modifier3 = modifier2;
                    w0Var3 = w0Var2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: i0.g0
                        public final Object invoke(Object obj, Object obj2) {
                            return k0.c(modifier3, lazyGridState, f1Var, r2Var3, z11, z7, w0Var3, z8, overscrollEffect, mVar, eVar, function1, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 24576;
            z9 = z6;
            if ((i8 & 32) != 0) {
                i9 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (composerD.w(z7)) {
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
                if (composerD.w(z8)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i9 |= i13;
            }
            if ((i8 & 256) != 0) {
                if ((i6 & 100663296) == 0) {
                    if (composerD.changed(overscrollEffect)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i9 |= i14;
                }
                if ((i8 & 512) != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.changed(mVar)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                        i9 |= i15;
                    }
                    if ((i8 & 1024) != 0) {
                        i16 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (composerD.changed(eVar)) {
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
                        i16 |= composerD.R(function1) ? 32 : 16;
                    }
                    i18 = i16;
                    if ((i9 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (composerD.g(z10, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i23 != 0) {
                                r2VarE = o2.e(u3.h.h(0));
                            } else {
                                r2VarE = r2Var2;
                            }
                            if (i10 == 0) {
                            }
                            if ((i8 & 64) != 0) {
                                w0VarA = s1.f10432a.a(composerD, 6);
                                i19 = i9 & (-3670017);
                            } else {
                                i19 = i9;
                                w0VarA = w0Var2;
                            }
                        } else {
                            if (i22 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i23 != 0) {
                                r2VarE = o2.e(u3.h.h(0));
                            } else {
                                r2VarE = r2Var2;
                            }
                            if (i10 == 0) {
                            }
                            if ((i8 & 64) != 0) {
                                w0VarA = s1.f10432a.a(composerD, 6);
                                i19 = i9 & (-3670017);
                            } else {
                                i19 = i9;
                                w0VarA = w0Var2;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(708740370, i19, i18, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:83)");
                        }
                        i20 = (i19 >> 3) & 14;
                        Function0<x> function0C6 = c0.c(lazyGridState, function1, composerD, (i18 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | i20);
                        int i214 = i19 >> 9;
                        LazyLayoutSemanticState lazyLayoutSemanticStateA6 = r1.a(lazyGridState, z12, composerD, (i214 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | i20);
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                            composerD.I(objO);
                        }
                        kotlinx.coroutines.p0 p0Var6 = (kotlinx.coroutines.p0) objO;
                        androidx.compose.ui.graphics.v0 v0Var6 = (androidx.compose.ui.graphics.v0) composerD.p(androidx.compose.ui.platform.g1.i());
                        if (((Boolean) composerD.p(androidx.compose.ui.platform.g1.o())).booleanValue()) {
                            w1VarA = w1.INSTANCE.a();
                        } else {
                            w1VarA = null;
                        }
                        Modifier modifier10 = modifier4;
                        int i215 = i19;
                        p006j0.g0 g0VarF6 = f(function0C6, lazyGridState, f1Var, r2VarE, z12, z7, eVar, mVar, p0Var6, v0Var6, w1VarA, composerD, ((i18 << 18) & 3670016) | (524272 & i19) | ((i19 >> 6) & 29360128), 0);
                        r2 r2Var9 = r2VarE;
                        if (z7) {
                            j1Var = p002c0.j1.Vertical;
                        } else {
                            j1Var = p002c0.j1.Horizontal;
                        }
                        j1Var2 = j1Var;
                        if (z8) {
                            composerD.v(27343139);
                            modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, d.a(lazyGridState, composerD, i20), lazyGridState.getBeyondBoundsInfo(), z12, j1Var2);
                            composerD.t();
                        } else {
                            composerD.v(27639344);
                            composerD.t();
                            modifierB = Modifier.INSTANCE;
                        }
                        boolean z18 = z12;
                        p002c0.w0 w0Var9 = w0VarA;
                        p006j0.Function0.b(function0C6, w2.a(androidx.compose.foundation.lazy.layout.l.c(modifier10.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0C6, lazyLayoutSemanticStateA6, j1Var2, z8, z18, composerD, (i214 & 57344) | ((i215 << 3) & 458752)).then(modifierB).then(lazyGridState.getItemAnimator$foundation_release().getModifier()), lazyGridState, j1Var2, z8, z18, w0Var9, lazyGridState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyGridState.getPrefetchState(), g0VarF6, composerD, 0, 0);
                        composerD = composerD;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        w0Var3 = w0Var9;
                        z11 = z18;
                        r2Var3 = r2Var9;
                        modifier3 = modifier10;
                    } else {
                        composerD.r();
                        r2Var3 = r2Var2;
                        z11 = z9;
                        modifier3 = modifier2;
                        w0Var3 = w0Var2;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: i0.g0
                            public final Object invoke(Object obj, Object obj2) {
                                return k0.c(modifier3, lazyGridState, f1Var, r2Var3, z11, z7, w0Var3, z8, overscrollEffect, mVar, eVar, function1, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i8 & 1024) != 0) {
                    i16 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.changed(eVar)) {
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
                    i16 |= composerD.R(function1) ? 32 : 16;
                }
                i18 = i16;
                if ((i9 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (composerD.g(z10, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i23 != 0) {
                            r2VarE = o2.e(u3.h.h(0));
                        } else {
                            r2VarE = r2Var2;
                        }
                        if (i10 == 0) {
                        }
                        if ((i8 & 64) != 0) {
                            w0VarA = s1.f10432a.a(composerD, 6);
                            i19 = i9 & (-3670017);
                        } else {
                            i19 = i9;
                            w0VarA = w0Var2;
                        }
                    } else {
                        if (i22 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i23 != 0) {
                            r2VarE = o2.e(u3.h.h(0));
                        } else {
                            r2VarE = r2Var2;
                        }
                        if (i10 == 0) {
                        }
                        if ((i8 & 64) != 0) {
                            w0VarA = s1.f10432a.a(composerD, 6);
                            i19 = i9 & (-3670017);
                        } else {
                            i19 = i9;
                            w0VarA = w0Var2;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(708740370, i19, i18, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:83)");
                    }
                    i20 = (i19 >> 3) & 14;
                    Function0<x> function0C7 = c0.c(lazyGridState, function1, composerD, (i18 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | i20);
                    int i216 = i19 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateA7 = r1.a(lazyGridState, z12, composerD, (i216 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | i20);
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO);
                    }
                    kotlinx.coroutines.p0 p0Var7 = (kotlinx.coroutines.p0) objO;
                    androidx.compose.ui.graphics.v0 v0Var7 = (androidx.compose.ui.graphics.v0) composerD.p(androidx.compose.ui.platform.g1.i());
                    if (((Boolean) composerD.p(androidx.compose.ui.platform.g1.o())).booleanValue()) {
                        w1VarA = w1.INSTANCE.a();
                    } else {
                        w1VarA = null;
                    }
                    Modifier modifier11 = modifier4;
                    int i217 = i19;
                    p006j0.g0 g0VarF7 = f(function0C7, lazyGridState, f1Var, r2VarE, z12, z7, eVar, mVar, p0Var7, v0Var7, w1VarA, composerD, ((i18 << 18) & 3670016) | (524272 & i19) | ((i19 >> 6) & 29360128), 0);
                    r2 r2Var10 = r2VarE;
                    if (z7) {
                        j1Var = p002c0.j1.Vertical;
                    } else {
                        j1Var = p002c0.j1.Horizontal;
                    }
                    j1Var2 = j1Var;
                    if (z8) {
                        composerD.v(27343139);
                        modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, d.a(lazyGridState, composerD, i20), lazyGridState.getBeyondBoundsInfo(), z12, j1Var2);
                        composerD.t();
                    } else {
                        composerD.v(27639344);
                        composerD.t();
                        modifierB = Modifier.INSTANCE;
                    }
                    boolean z19 = z12;
                    p002c0.w0 w0Var10 = w0VarA;
                    p006j0.Function0.b(function0C7, w2.a(androidx.compose.foundation.lazy.layout.l.c(modifier11.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0C7, lazyLayoutSemanticStateA7, j1Var2, z8, z19, composerD, (i216 & 57344) | ((i217 << 3) & 458752)).then(modifierB).then(lazyGridState.getItemAnimator$foundation_release().getModifier()), lazyGridState, j1Var2, z8, z19, w0Var10, lazyGridState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyGridState.getPrefetchState(), g0VarF7, composerD, 0, 0);
                    composerD = composerD;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    w0Var3 = w0Var10;
                    z11 = z19;
                    r2Var3 = r2Var10;
                    modifier3 = modifier11;
                } else {
                    composerD.r();
                    r2Var3 = r2Var2;
                    z11 = z9;
                    modifier3 = modifier2;
                    w0Var3 = w0Var2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: i0.g0
                        public final Object invoke(Object obj, Object obj2) {
                            return k0.c(modifier3, lazyGridState, f1Var, r2Var3, z11, z7, w0Var3, z8, overscrollEffect, mVar, eVar, function1, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 100663296;
            if ((i8 & 512) != 0) {
                if ((i6 & 805306368) == 0) {
                    if (composerD.changed(mVar)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i9 |= i15;
                }
                if ((i8 & 1024) != 0) {
                    i16 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.changed(eVar)) {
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
                    i16 |= composerD.R(function1) ? 32 : 16;
                }
                i18 = i16;
                if ((i9 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (composerD.g(z10, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i23 != 0) {
                            r2VarE = o2.e(u3.h.h(0));
                        } else {
                            r2VarE = r2Var2;
                        }
                        if (i10 == 0) {
                        }
                        if ((i8 & 64) != 0) {
                            w0VarA = s1.f10432a.a(composerD, 6);
                            i19 = i9 & (-3670017);
                        } else {
                            i19 = i9;
                            w0VarA = w0Var2;
                        }
                    } else {
                        if (i22 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i23 != 0) {
                            r2VarE = o2.e(u3.h.h(0));
                        } else {
                            r2VarE = r2Var2;
                        }
                        if (i10 == 0) {
                        }
                        if ((i8 & 64) != 0) {
                            w0VarA = s1.f10432a.a(composerD, 6);
                            i19 = i9 & (-3670017);
                        } else {
                            i19 = i9;
                            w0VarA = w0Var2;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(708740370, i19, i18, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:83)");
                    }
                    i20 = (i19 >> 3) & 14;
                    Function0<x> function0C8 = c0.c(lazyGridState, function1, composerD, (i18 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | i20);
                    int i218 = i19 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateA8 = r1.a(lazyGridState, z12, composerD, (i218 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | i20);
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO);
                    }
                    kotlinx.coroutines.p0 p0Var8 = (kotlinx.coroutines.p0) objO;
                    androidx.compose.ui.graphics.v0 v0Var8 = (androidx.compose.ui.graphics.v0) composerD.p(androidx.compose.ui.platform.g1.i());
                    if (((Boolean) composerD.p(androidx.compose.ui.platform.g1.o())).booleanValue()) {
                        w1VarA = w1.INSTANCE.a();
                    } else {
                        w1VarA = null;
                    }
                    Modifier modifier12 = modifier4;
                    int i219 = i19;
                    p006j0.g0 g0VarF8 = f(function0C8, lazyGridState, f1Var, r2VarE, z12, z7, eVar, mVar, p0Var8, v0Var8, w1VarA, composerD, ((i18 << 18) & 3670016) | (524272 & i19) | ((i19 >> 6) & 29360128), 0);
                    r2 r2Var11 = r2VarE;
                    if (z7) {
                        j1Var = p002c0.j1.Vertical;
                    } else {
                        j1Var = p002c0.j1.Horizontal;
                    }
                    j1Var2 = j1Var;
                    if (z8) {
                        composerD.v(27343139);
                        modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, d.a(lazyGridState, composerD, i20), lazyGridState.getBeyondBoundsInfo(), z12, j1Var2);
                        composerD.t();
                    } else {
                        composerD.v(27639344);
                        composerD.t();
                        modifierB = Modifier.INSTANCE;
                    }
                    boolean z110 = z12;
                    p002c0.w0 w0Var11 = w0VarA;
                    p006j0.Function0.b(function0C8, w2.a(androidx.compose.foundation.lazy.layout.l.c(modifier12.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0C8, lazyLayoutSemanticStateA8, j1Var2, z8, z110, composerD, (i218 & 57344) | ((i219 << 3) & 458752)).then(modifierB).then(lazyGridState.getItemAnimator$foundation_release().getModifier()), lazyGridState, j1Var2, z8, z110, w0Var11, lazyGridState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyGridState.getPrefetchState(), g0VarF8, composerD, 0, 0);
                    composerD = composerD;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    w0Var3 = w0Var11;
                    z11 = z110;
                    r2Var3 = r2Var11;
                    modifier3 = modifier12;
                } else {
                    composerD.r();
                    r2Var3 = r2Var2;
                    z11 = z9;
                    modifier3 = modifier2;
                    w0Var3 = w0Var2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: i0.g0
                        public final Object invoke(Object obj, Object obj2) {
                            return k0.c(modifier3, lazyGridState, f1Var, r2Var3, z11, z7, w0Var3, z8, overscrollEffect, mVar, eVar, function1, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            if ((i8 & 1024) != 0) {
                i16 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (composerD.changed(eVar)) {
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
                i16 |= composerD.R(function1) ? 32 : 16;
            }
            i18 = i16;
            if ((i9 & 306783379) == 306783378) {
                z10 = true;
            } else {
                z10 = true;
            }
            if (composerD.g(z10, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i22 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i23 != 0) {
                        r2VarE = o2.e(u3.h.h(0));
                    } else {
                        r2VarE = r2Var2;
                    }
                    if (i10 == 0) {
                    }
                    if ((i8 & 64) != 0) {
                        w0VarA = s1.f10432a.a(composerD, 6);
                        i19 = i9 & (-3670017);
                    } else {
                        i19 = i9;
                        w0VarA = w0Var2;
                    }
                } else {
                    if (i22 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i23 != 0) {
                        r2VarE = o2.e(u3.h.h(0));
                    } else {
                        r2VarE = r2Var2;
                    }
                    if (i10 == 0) {
                    }
                    if ((i8 & 64) != 0) {
                        w0VarA = s1.f10432a.a(composerD, 6);
                        i19 = i9 & (-3670017);
                    } else {
                        i19 = i9;
                        w0VarA = w0Var2;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(708740370, i19, i18, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:83)");
                }
                i20 = (i19 >> 3) & 14;
                Function0<x> function0C9 = c0.c(lazyGridState, function1, composerD, (i18 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | i20);
                int i2110 = i19 >> 9;
                LazyLayoutSemanticState lazyLayoutSemanticStateA9 = r1.a(lazyGridState, z12, composerD, (i2110 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | i20);
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                    composerD.I(objO);
                }
                kotlinx.coroutines.p0 p0Var9 = (kotlinx.coroutines.p0) objO;
                androidx.compose.ui.graphics.v0 v0Var9 = (androidx.compose.ui.graphics.v0) composerD.p(androidx.compose.ui.platform.g1.i());
                if (((Boolean) composerD.p(androidx.compose.ui.platform.g1.o())).booleanValue()) {
                    w1VarA = w1.INSTANCE.a();
                } else {
                    w1VarA = null;
                }
                Modifier modifier13 = modifier4;
                int i2111 = i19;
                p006j0.g0 g0VarF9 = f(function0C9, lazyGridState, f1Var, r2VarE, z12, z7, eVar, mVar, p0Var9, v0Var9, w1VarA, composerD, ((i18 << 18) & 3670016) | (524272 & i19) | ((i19 >> 6) & 29360128), 0);
                r2 r2Var12 = r2VarE;
                if (z7) {
                    j1Var = p002c0.j1.Vertical;
                } else {
                    j1Var = p002c0.j1.Horizontal;
                }
                j1Var2 = j1Var;
                if (z8) {
                    composerD.v(27343139);
                    modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, d.a(lazyGridState, composerD, i20), lazyGridState.getBeyondBoundsInfo(), z12, j1Var2);
                    composerD.t();
                } else {
                    composerD.v(27639344);
                    composerD.t();
                    modifierB = Modifier.INSTANCE;
                }
                boolean z111 = z12;
                p002c0.w0 w0Var12 = w0VarA;
                p006j0.Function0.b(function0C9, w2.a(androidx.compose.foundation.lazy.layout.l.c(modifier13.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0C9, lazyLayoutSemanticStateA9, j1Var2, z8, z111, composerD, (i2110 & 57344) | ((i2111 << 3) & 458752)).then(modifierB).then(lazyGridState.getItemAnimator$foundation_release().getModifier()), lazyGridState, j1Var2, z8, z111, w0Var12, lazyGridState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyGridState.getPrefetchState(), g0VarF9, composerD, 0, 0);
                composerD = composerD;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                w0Var3 = w0Var12;
                z11 = z111;
                r2Var3 = r2Var12;
                modifier3 = modifier13;
            } else {
                composerD.r();
                r2Var3 = r2Var2;
                z11 = z9;
                modifier3 = modifier2;
                w0Var3 = w0Var2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: i0.g0
                    public final Object invoke(Object obj, Object obj2) {
                        return k0.c(modifier3, lazyGridState, f1Var, r2Var3, z11, z7, w0Var3, z8, overscrollEffect, mVar, eVar, function1, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 3072;
        r2Var2 = r2Var;
        i10 = i8 & 16;
        if (i10 != 0) {
            if ((i6 & 24576) == 0) {
                z9 = z6;
                if (composerD.w(z9)) {
                    i11 = 16384;
                } else {
                    i11 = 8192;
                }
                i9 |= i11;
            }
            if ((i8 & 32) != 0) {
                i9 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (composerD.w(z7)) {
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
                if (composerD.w(z8)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i9 |= i13;
            }
            if ((i8 & 256) != 0) {
                if ((i6 & 100663296) == 0) {
                    if (composerD.changed(overscrollEffect)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i9 |= i14;
                }
                if ((i8 & 512) != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.changed(mVar)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                        i9 |= i15;
                    }
                    if ((i8 & 1024) != 0) {
                        i16 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (composerD.changed(eVar)) {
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
                        i16 |= composerD.R(function1) ? 32 : 16;
                    }
                    i18 = i16;
                    if ((i9 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (composerD.g(z10, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i23 != 0) {
                                r2VarE = o2.e(u3.h.h(0));
                            } else {
                                r2VarE = r2Var2;
                            }
                            if (i10 == 0) {
                            }
                            if ((i8 & 64) != 0) {
                                w0VarA = s1.f10432a.a(composerD, 6);
                                i19 = i9 & (-3670017);
                            } else {
                                i19 = i9;
                                w0VarA = w0Var2;
                            }
                        } else {
                            if (i22 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i23 != 0) {
                                r2VarE = o2.e(u3.h.h(0));
                            } else {
                                r2VarE = r2Var2;
                            }
                            if (i10 == 0) {
                            }
                            if ((i8 & 64) != 0) {
                                w0VarA = s1.f10432a.a(composerD, 6);
                                i19 = i9 & (-3670017);
                            } else {
                                i19 = i9;
                                w0VarA = w0Var2;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(708740370, i19, i18, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:83)");
                        }
                        i20 = (i19 >> 3) & 14;
                        Function0<x> function0C10 = c0.c(lazyGridState, function1, composerD, (i18 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | i20);
                        int i2112 = i19 >> 9;
                        LazyLayoutSemanticState lazyLayoutSemanticStateA10 = r1.a(lazyGridState, z12, composerD, (i2112 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | i20);
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                            composerD.I(objO);
                        }
                        kotlinx.coroutines.p0 p0Var10 = (kotlinx.coroutines.p0) objO;
                        androidx.compose.ui.graphics.v0 v0Var10 = (androidx.compose.ui.graphics.v0) composerD.p(androidx.compose.ui.platform.g1.i());
                        if (((Boolean) composerD.p(androidx.compose.ui.platform.g1.o())).booleanValue()) {
                            w1VarA = w1.INSTANCE.a();
                        } else {
                            w1VarA = null;
                        }
                        Modifier modifier14 = modifier4;
                        int i2113 = i19;
                        p006j0.g0 g0VarF10 = f(function0C10, lazyGridState, f1Var, r2VarE, z12, z7, eVar, mVar, p0Var10, v0Var10, w1VarA, composerD, ((i18 << 18) & 3670016) | (524272 & i19) | ((i19 >> 6) & 29360128), 0);
                        r2 r2Var13 = r2VarE;
                        if (z7) {
                            j1Var = p002c0.j1.Vertical;
                        } else {
                            j1Var = p002c0.j1.Horizontal;
                        }
                        j1Var2 = j1Var;
                        if (z8) {
                            composerD.v(27343139);
                            modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, d.a(lazyGridState, composerD, i20), lazyGridState.getBeyondBoundsInfo(), z12, j1Var2);
                            composerD.t();
                        } else {
                            composerD.v(27639344);
                            composerD.t();
                            modifierB = Modifier.INSTANCE;
                        }
                        boolean z112 = z12;
                        p002c0.w0 w0Var13 = w0VarA;
                        p006j0.Function0.b(function0C10, w2.a(androidx.compose.foundation.lazy.layout.l.c(modifier14.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0C10, lazyLayoutSemanticStateA10, j1Var2, z8, z112, composerD, (i2112 & 57344) | ((i2113 << 3) & 458752)).then(modifierB).then(lazyGridState.getItemAnimator$foundation_release().getModifier()), lazyGridState, j1Var2, z8, z112, w0Var13, lazyGridState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyGridState.getPrefetchState(), g0VarF10, composerD, 0, 0);
                        composerD = composerD;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        w0Var3 = w0Var13;
                        z11 = z112;
                        r2Var3 = r2Var13;
                        modifier3 = modifier14;
                    } else {
                        composerD.r();
                        r2Var3 = r2Var2;
                        z11 = z9;
                        modifier3 = modifier2;
                        w0Var3 = w0Var2;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: i0.g0
                            public final Object invoke(Object obj, Object obj2) {
                                return k0.c(modifier3, lazyGridState, f1Var, r2Var3, z11, z7, w0Var3, z8, overscrollEffect, mVar, eVar, function1, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i8 & 1024) != 0) {
                    i16 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.changed(eVar)) {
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
                    i16 |= composerD.R(function1) ? 32 : 16;
                }
                i18 = i16;
                if ((i9 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (composerD.g(z10, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i23 != 0) {
                            r2VarE = o2.e(u3.h.h(0));
                        } else {
                            r2VarE = r2Var2;
                        }
                        if (i10 == 0) {
                        }
                        if ((i8 & 64) != 0) {
                            w0VarA = s1.f10432a.a(composerD, 6);
                            i19 = i9 & (-3670017);
                        } else {
                            i19 = i9;
                            w0VarA = w0Var2;
                        }
                    } else {
                        if (i22 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i23 != 0) {
                            r2VarE = o2.e(u3.h.h(0));
                        } else {
                            r2VarE = r2Var2;
                        }
                        if (i10 == 0) {
                        }
                        if ((i8 & 64) != 0) {
                            w0VarA = s1.f10432a.a(composerD, 6);
                            i19 = i9 & (-3670017);
                        } else {
                            i19 = i9;
                            w0VarA = w0Var2;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(708740370, i19, i18, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:83)");
                    }
                    i20 = (i19 >> 3) & 14;
                    Function0<x> function0C11 = c0.c(lazyGridState, function1, composerD, (i18 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | i20);
                    int i2114 = i19 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateA11 = r1.a(lazyGridState, z12, composerD, (i2114 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | i20);
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO);
                    }
                    kotlinx.coroutines.p0 p0Var11 = (kotlinx.coroutines.p0) objO;
                    androidx.compose.ui.graphics.v0 v0Var11 = (androidx.compose.ui.graphics.v0) composerD.p(androidx.compose.ui.platform.g1.i());
                    if (((Boolean) composerD.p(androidx.compose.ui.platform.g1.o())).booleanValue()) {
                        w1VarA = w1.INSTANCE.a();
                    } else {
                        w1VarA = null;
                    }
                    Modifier modifier15 = modifier4;
                    int i2115 = i19;
                    p006j0.g0 g0VarF11 = f(function0C11, lazyGridState, f1Var, r2VarE, z12, z7, eVar, mVar, p0Var11, v0Var11, w1VarA, composerD, ((i18 << 18) & 3670016) | (524272 & i19) | ((i19 >> 6) & 29360128), 0);
                    r2 r2Var14 = r2VarE;
                    if (z7) {
                        j1Var = p002c0.j1.Vertical;
                    } else {
                        j1Var = p002c0.j1.Horizontal;
                    }
                    j1Var2 = j1Var;
                    if (z8) {
                        composerD.v(27343139);
                        modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, d.a(lazyGridState, composerD, i20), lazyGridState.getBeyondBoundsInfo(), z12, j1Var2);
                        composerD.t();
                    } else {
                        composerD.v(27639344);
                        composerD.t();
                        modifierB = Modifier.INSTANCE;
                    }
                    boolean z113 = z12;
                    p002c0.w0 w0Var14 = w0VarA;
                    p006j0.Function0.b(function0C11, w2.a(androidx.compose.foundation.lazy.layout.l.c(modifier15.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0C11, lazyLayoutSemanticStateA11, j1Var2, z8, z113, composerD, (i2114 & 57344) | ((i2115 << 3) & 458752)).then(modifierB).then(lazyGridState.getItemAnimator$foundation_release().getModifier()), lazyGridState, j1Var2, z8, z113, w0Var14, lazyGridState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyGridState.getPrefetchState(), g0VarF11, composerD, 0, 0);
                    composerD = composerD;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    w0Var3 = w0Var14;
                    z11 = z113;
                    r2Var3 = r2Var14;
                    modifier3 = modifier15;
                } else {
                    composerD.r();
                    r2Var3 = r2Var2;
                    z11 = z9;
                    modifier3 = modifier2;
                    w0Var3 = w0Var2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: i0.g0
                        public final Object invoke(Object obj, Object obj2) {
                            return k0.c(modifier3, lazyGridState, f1Var, r2Var3, z11, z7, w0Var3, z8, overscrollEffect, mVar, eVar, function1, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 100663296;
            if ((i8 & 512) != 0) {
                if ((i6 & 805306368) == 0) {
                    if (composerD.changed(mVar)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i9 |= i15;
                }
                if ((i8 & 1024) != 0) {
                    i16 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.changed(eVar)) {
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
                    i16 |= composerD.R(function1) ? 32 : 16;
                }
                i18 = i16;
                if ((i9 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (composerD.g(z10, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i23 != 0) {
                            r2VarE = o2.e(u3.h.h(0));
                        } else {
                            r2VarE = r2Var2;
                        }
                        if (i10 == 0) {
                        }
                        if ((i8 & 64) != 0) {
                            w0VarA = s1.f10432a.a(composerD, 6);
                            i19 = i9 & (-3670017);
                        } else {
                            i19 = i9;
                            w0VarA = w0Var2;
                        }
                    } else {
                        if (i22 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i23 != 0) {
                            r2VarE = o2.e(u3.h.h(0));
                        } else {
                            r2VarE = r2Var2;
                        }
                        if (i10 == 0) {
                        }
                        if ((i8 & 64) != 0) {
                            w0VarA = s1.f10432a.a(composerD, 6);
                            i19 = i9 & (-3670017);
                        } else {
                            i19 = i9;
                            w0VarA = w0Var2;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(708740370, i19, i18, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:83)");
                    }
                    i20 = (i19 >> 3) & 14;
                    Function0<x> function0C12 = c0.c(lazyGridState, function1, composerD, (i18 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | i20);
                    int i2116 = i19 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateA12 = r1.a(lazyGridState, z12, composerD, (i2116 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | i20);
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO);
                    }
                    kotlinx.coroutines.p0 p0Var12 = (kotlinx.coroutines.p0) objO;
                    androidx.compose.ui.graphics.v0 v0Var12 = (androidx.compose.ui.graphics.v0) composerD.p(androidx.compose.ui.platform.g1.i());
                    if (((Boolean) composerD.p(androidx.compose.ui.platform.g1.o())).booleanValue()) {
                        w1VarA = w1.INSTANCE.a();
                    } else {
                        w1VarA = null;
                    }
                    Modifier modifier16 = modifier4;
                    int i2117 = i19;
                    p006j0.g0 g0VarF12 = f(function0C12, lazyGridState, f1Var, r2VarE, z12, z7, eVar, mVar, p0Var12, v0Var12, w1VarA, composerD, ((i18 << 18) & 3670016) | (524272 & i19) | ((i19 >> 6) & 29360128), 0);
                    r2 r2Var15 = r2VarE;
                    if (z7) {
                        j1Var = p002c0.j1.Vertical;
                    } else {
                        j1Var = p002c0.j1.Horizontal;
                    }
                    j1Var2 = j1Var;
                    if (z8) {
                        composerD.v(27343139);
                        modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, d.a(lazyGridState, composerD, i20), lazyGridState.getBeyondBoundsInfo(), z12, j1Var2);
                        composerD.t();
                    } else {
                        composerD.v(27639344);
                        composerD.t();
                        modifierB = Modifier.INSTANCE;
                    }
                    boolean z114 = z12;
                    p002c0.w0 w0Var15 = w0VarA;
                    p006j0.Function0.b(function0C12, w2.a(androidx.compose.foundation.lazy.layout.l.c(modifier16.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0C12, lazyLayoutSemanticStateA12, j1Var2, z8, z114, composerD, (i2116 & 57344) | ((i2117 << 3) & 458752)).then(modifierB).then(lazyGridState.getItemAnimator$foundation_release().getModifier()), lazyGridState, j1Var2, z8, z114, w0Var15, lazyGridState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyGridState.getPrefetchState(), g0VarF12, composerD, 0, 0);
                    composerD = composerD;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    w0Var3 = w0Var15;
                    z11 = z114;
                    r2Var3 = r2Var15;
                    modifier3 = modifier16;
                } else {
                    composerD.r();
                    r2Var3 = r2Var2;
                    z11 = z9;
                    modifier3 = modifier2;
                    w0Var3 = w0Var2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: i0.g0
                        public final Object invoke(Object obj, Object obj2) {
                            return k0.c(modifier3, lazyGridState, f1Var, r2Var3, z11, z7, w0Var3, z8, overscrollEffect, mVar, eVar, function1, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            if ((i8 & 1024) != 0) {
                i16 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (composerD.changed(eVar)) {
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
                i16 |= composerD.R(function1) ? 32 : 16;
            }
            i18 = i16;
            if ((i9 & 306783379) == 306783378) {
                z10 = true;
            } else {
                z10 = true;
            }
            if (composerD.g(z10, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i22 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i23 != 0) {
                        r2VarE = o2.e(u3.h.h(0));
                    } else {
                        r2VarE = r2Var2;
                    }
                    if (i10 == 0) {
                    }
                    if ((i8 & 64) != 0) {
                        w0VarA = s1.f10432a.a(composerD, 6);
                        i19 = i9 & (-3670017);
                    } else {
                        i19 = i9;
                        w0VarA = w0Var2;
                    }
                } else {
                    if (i22 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i23 != 0) {
                        r2VarE = o2.e(u3.h.h(0));
                    } else {
                        r2VarE = r2Var2;
                    }
                    if (i10 == 0) {
                    }
                    if ((i8 & 64) != 0) {
                        w0VarA = s1.f10432a.a(composerD, 6);
                        i19 = i9 & (-3670017);
                    } else {
                        i19 = i9;
                        w0VarA = w0Var2;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(708740370, i19, i18, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:83)");
                }
                i20 = (i19 >> 3) & 14;
                Function0<x> function0C13 = c0.c(lazyGridState, function1, composerD, (i18 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | i20);
                int i2118 = i19 >> 9;
                LazyLayoutSemanticState lazyLayoutSemanticStateA13 = r1.a(lazyGridState, z12, composerD, (i2118 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | i20);
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                    composerD.I(objO);
                }
                kotlinx.coroutines.p0 p0Var13 = (kotlinx.coroutines.p0) objO;
                androidx.compose.ui.graphics.v0 v0Var13 = (androidx.compose.ui.graphics.v0) composerD.p(androidx.compose.ui.platform.g1.i());
                if (((Boolean) composerD.p(androidx.compose.ui.platform.g1.o())).booleanValue()) {
                    w1VarA = w1.INSTANCE.a();
                } else {
                    w1VarA = null;
                }
                Modifier modifier17 = modifier4;
                int i2119 = i19;
                p006j0.g0 g0VarF13 = f(function0C13, lazyGridState, f1Var, r2VarE, z12, z7, eVar, mVar, p0Var13, v0Var13, w1VarA, composerD, ((i18 << 18) & 3670016) | (524272 & i19) | ((i19 >> 6) & 29360128), 0);
                r2 r2Var16 = r2VarE;
                if (z7) {
                    j1Var = p002c0.j1.Vertical;
                } else {
                    j1Var = p002c0.j1.Horizontal;
                }
                j1Var2 = j1Var;
                if (z8) {
                    composerD.v(27343139);
                    modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, d.a(lazyGridState, composerD, i20), lazyGridState.getBeyondBoundsInfo(), z12, j1Var2);
                    composerD.t();
                } else {
                    composerD.v(27639344);
                    composerD.t();
                    modifierB = Modifier.INSTANCE;
                }
                boolean z115 = z12;
                p002c0.w0 w0Var16 = w0VarA;
                p006j0.Function0.b(function0C13, w2.a(androidx.compose.foundation.lazy.layout.l.c(modifier17.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0C13, lazyLayoutSemanticStateA13, j1Var2, z8, z115, composerD, (i2118 & 57344) | ((i2119 << 3) & 458752)).then(modifierB).then(lazyGridState.getItemAnimator$foundation_release().getModifier()), lazyGridState, j1Var2, z8, z115, w0Var16, lazyGridState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyGridState.getPrefetchState(), g0VarF13, composerD, 0, 0);
                composerD = composerD;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                w0Var3 = w0Var16;
                z11 = z115;
                r2Var3 = r2Var16;
                modifier3 = modifier17;
            } else {
                composerD.r();
                r2Var3 = r2Var2;
                z11 = z9;
                modifier3 = modifier2;
                w0Var3 = w0Var2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: i0.g0
                    public final Object invoke(Object obj, Object obj2) {
                        return k0.c(modifier3, lazyGridState, f1Var, r2Var3, z11, z7, w0Var3, z8, overscrollEffect, mVar, eVar, function1, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 24576;
        z9 = z6;
        if ((i8 & 32) != 0) {
            i9 |= 196608;
        } else if ((i6 & 196608) == 0) {
            if (composerD.w(z7)) {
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
            if (composerD.w(z8)) {
                i13 = 8388608;
            } else {
                i13 = 4194304;
            }
            i9 |= i13;
        }
        if ((i8 & 256) != 0) {
            if ((i6 & 100663296) == 0) {
                if (composerD.changed(overscrollEffect)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i9 |= i14;
            }
            if ((i8 & 512) != 0) {
                if ((i6 & 805306368) == 0) {
                    if (composerD.changed(mVar)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i9 |= i15;
                }
                if ((i8 & 1024) != 0) {
                    i16 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.changed(eVar)) {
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
                    i16 |= composerD.R(function1) ? 32 : 16;
                }
                i18 = i16;
                if ((i9 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (composerD.g(z10, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i23 != 0) {
                            r2VarE = o2.e(u3.h.h(0));
                        } else {
                            r2VarE = r2Var2;
                        }
                        if (i10 == 0) {
                        }
                        if ((i8 & 64) != 0) {
                            w0VarA = s1.f10432a.a(composerD, 6);
                            i19 = i9 & (-3670017);
                        } else {
                            i19 = i9;
                            w0VarA = w0Var2;
                        }
                    } else {
                        if (i22 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i23 != 0) {
                            r2VarE = o2.e(u3.h.h(0));
                        } else {
                            r2VarE = r2Var2;
                        }
                        if (i10 == 0) {
                        }
                        if ((i8 & 64) != 0) {
                            w0VarA = s1.f10432a.a(composerD, 6);
                            i19 = i9 & (-3670017);
                        } else {
                            i19 = i9;
                            w0VarA = w0Var2;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(708740370, i19, i18, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:83)");
                    }
                    i20 = (i19 >> 3) & 14;
                    Function0<x> function0C14 = c0.c(lazyGridState, function1, composerD, (i18 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | i20);
                    int i21110 = i19 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateA14 = r1.a(lazyGridState, z12, composerD, (i21110 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | i20);
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO);
                    }
                    kotlinx.coroutines.p0 p0Var14 = (kotlinx.coroutines.p0) objO;
                    androidx.compose.ui.graphics.v0 v0Var14 = (androidx.compose.ui.graphics.v0) composerD.p(androidx.compose.ui.platform.g1.i());
                    if (((Boolean) composerD.p(androidx.compose.ui.platform.g1.o())).booleanValue()) {
                        w1VarA = w1.INSTANCE.a();
                    } else {
                        w1VarA = null;
                    }
                    Modifier modifier18 = modifier4;
                    int i21111 = i19;
                    p006j0.g0 g0VarF14 = f(function0C14, lazyGridState, f1Var, r2VarE, z12, z7, eVar, mVar, p0Var14, v0Var14, w1VarA, composerD, ((i18 << 18) & 3670016) | (524272 & i19) | ((i19 >> 6) & 29360128), 0);
                    r2 r2Var17 = r2VarE;
                    if (z7) {
                        j1Var = p002c0.j1.Vertical;
                    } else {
                        j1Var = p002c0.j1.Horizontal;
                    }
                    j1Var2 = j1Var;
                    if (z8) {
                        composerD.v(27343139);
                        modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, d.a(lazyGridState, composerD, i20), lazyGridState.getBeyondBoundsInfo(), z12, j1Var2);
                        composerD.t();
                    } else {
                        composerD.v(27639344);
                        composerD.t();
                        modifierB = Modifier.INSTANCE;
                    }
                    boolean z116 = z12;
                    p002c0.w0 w0Var17 = w0VarA;
                    p006j0.Function0.b(function0C14, w2.a(androidx.compose.foundation.lazy.layout.l.c(modifier18.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0C14, lazyLayoutSemanticStateA14, j1Var2, z8, z116, composerD, (i21110 & 57344) | ((i21111 << 3) & 458752)).then(modifierB).then(lazyGridState.getItemAnimator$foundation_release().getModifier()), lazyGridState, j1Var2, z8, z116, w0Var17, lazyGridState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyGridState.getPrefetchState(), g0VarF14, composerD, 0, 0);
                    composerD = composerD;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    w0Var3 = w0Var17;
                    z11 = z116;
                    r2Var3 = r2Var17;
                    modifier3 = modifier18;
                } else {
                    composerD.r();
                    r2Var3 = r2Var2;
                    z11 = z9;
                    modifier3 = modifier2;
                    w0Var3 = w0Var2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: i0.g0
                        public final Object invoke(Object obj, Object obj2) {
                            return k0.c(modifier3, lazyGridState, f1Var, r2Var3, z11, z7, w0Var3, z8, overscrollEffect, mVar, eVar, function1, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            if ((i8 & 1024) != 0) {
                i16 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (composerD.changed(eVar)) {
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
                i16 |= composerD.R(function1) ? 32 : 16;
            }
            i18 = i16;
            if ((i9 & 306783379) == 306783378) {
                z10 = true;
            } else {
                z10 = true;
            }
            if (composerD.g(z10, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i22 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i23 != 0) {
                        r2VarE = o2.e(u3.h.h(0));
                    } else {
                        r2VarE = r2Var2;
                    }
                    if (i10 == 0) {
                    }
                    if ((i8 & 64) != 0) {
                        w0VarA = s1.f10432a.a(composerD, 6);
                        i19 = i9 & (-3670017);
                    } else {
                        i19 = i9;
                        w0VarA = w0Var2;
                    }
                } else {
                    if (i22 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i23 != 0) {
                        r2VarE = o2.e(u3.h.h(0));
                    } else {
                        r2VarE = r2Var2;
                    }
                    if (i10 == 0) {
                    }
                    if ((i8 & 64) != 0) {
                        w0VarA = s1.f10432a.a(composerD, 6);
                        i19 = i9 & (-3670017);
                    } else {
                        i19 = i9;
                        w0VarA = w0Var2;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(708740370, i19, i18, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:83)");
                }
                i20 = (i19 >> 3) & 14;
                Function0<x> function0C15 = c0.c(lazyGridState, function1, composerD, (i18 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | i20);
                int i21112 = i19 >> 9;
                LazyLayoutSemanticState lazyLayoutSemanticStateA15 = r1.a(lazyGridState, z12, composerD, (i21112 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | i20);
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                    composerD.I(objO);
                }
                kotlinx.coroutines.p0 p0Var15 = (kotlinx.coroutines.p0) objO;
                androidx.compose.ui.graphics.v0 v0Var15 = (androidx.compose.ui.graphics.v0) composerD.p(androidx.compose.ui.platform.g1.i());
                if (((Boolean) composerD.p(androidx.compose.ui.platform.g1.o())).booleanValue()) {
                    w1VarA = w1.INSTANCE.a();
                } else {
                    w1VarA = null;
                }
                Modifier modifier19 = modifier4;
                int i21113 = i19;
                p006j0.g0 g0VarF15 = f(function0C15, lazyGridState, f1Var, r2VarE, z12, z7, eVar, mVar, p0Var15, v0Var15, w1VarA, composerD, ((i18 << 18) & 3670016) | (524272 & i19) | ((i19 >> 6) & 29360128), 0);
                r2 r2Var18 = r2VarE;
                if (z7) {
                    j1Var = p002c0.j1.Vertical;
                } else {
                    j1Var = p002c0.j1.Horizontal;
                }
                j1Var2 = j1Var;
                if (z8) {
                    composerD.v(27343139);
                    modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, d.a(lazyGridState, composerD, i20), lazyGridState.getBeyondBoundsInfo(), z12, j1Var2);
                    composerD.t();
                } else {
                    composerD.v(27639344);
                    composerD.t();
                    modifierB = Modifier.INSTANCE;
                }
                boolean z117 = z12;
                p002c0.w0 w0Var18 = w0VarA;
                p006j0.Function0.b(function0C15, w2.a(androidx.compose.foundation.lazy.layout.l.c(modifier19.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0C15, lazyLayoutSemanticStateA15, j1Var2, z8, z117, composerD, (i21112 & 57344) | ((i21113 << 3) & 458752)).then(modifierB).then(lazyGridState.getItemAnimator$foundation_release().getModifier()), lazyGridState, j1Var2, z8, z117, w0Var18, lazyGridState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyGridState.getPrefetchState(), g0VarF15, composerD, 0, 0);
                composerD = composerD;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                w0Var3 = w0Var18;
                z11 = z117;
                r2Var3 = r2Var18;
                modifier3 = modifier19;
            } else {
                composerD.r();
                r2Var3 = r2Var2;
                z11 = z9;
                modifier3 = modifier2;
                w0Var3 = w0Var2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: i0.g0
                    public final Object invoke(Object obj, Object obj2) {
                        return k0.c(modifier3, lazyGridState, f1Var, r2Var3, z11, z7, w0Var3, z8, overscrollEffect, mVar, eVar, function1, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 100663296;
        if ((i8 & 512) != 0) {
            if ((i6 & 805306368) == 0) {
                if (composerD.changed(mVar)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i9 |= i15;
            }
            if ((i8 & 1024) != 0) {
                i16 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (composerD.changed(eVar)) {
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
                i16 |= composerD.R(function1) ? 32 : 16;
            }
            i18 = i16;
            if ((i9 & 306783379) == 306783378) {
                z10 = true;
            } else {
                z10 = true;
            }
            if (composerD.g(z10, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i22 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i23 != 0) {
                        r2VarE = o2.e(u3.h.h(0));
                    } else {
                        r2VarE = r2Var2;
                    }
                    if (i10 == 0) {
                    }
                    if ((i8 & 64) != 0) {
                        w0VarA = s1.f10432a.a(composerD, 6);
                        i19 = i9 & (-3670017);
                    } else {
                        i19 = i9;
                        w0VarA = w0Var2;
                    }
                } else {
                    if (i22 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i23 != 0) {
                        r2VarE = o2.e(u3.h.h(0));
                    } else {
                        r2VarE = r2Var2;
                    }
                    if (i10 == 0) {
                    }
                    if ((i8 & 64) != 0) {
                        w0VarA = s1.f10432a.a(composerD, 6);
                        i19 = i9 & (-3670017);
                    } else {
                        i19 = i9;
                        w0VarA = w0Var2;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(708740370, i19, i18, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:83)");
                }
                i20 = (i19 >> 3) & 14;
                Function0<x> function0C16 = c0.c(lazyGridState, function1, composerD, (i18 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | i20);
                int i21114 = i19 >> 9;
                LazyLayoutSemanticState lazyLayoutSemanticStateA16 = r1.a(lazyGridState, z12, composerD, (i21114 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | i20);
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                    composerD.I(objO);
                }
                kotlinx.coroutines.p0 p0Var16 = (kotlinx.coroutines.p0) objO;
                androidx.compose.ui.graphics.v0 v0Var16 = (androidx.compose.ui.graphics.v0) composerD.p(androidx.compose.ui.platform.g1.i());
                if (((Boolean) composerD.p(androidx.compose.ui.platform.g1.o())).booleanValue()) {
                    w1VarA = w1.INSTANCE.a();
                } else {
                    w1VarA = null;
                }
                Modifier modifier110 = modifier4;
                int i21115 = i19;
                p006j0.g0 g0VarF16 = f(function0C16, lazyGridState, f1Var, r2VarE, z12, z7, eVar, mVar, p0Var16, v0Var16, w1VarA, composerD, ((i18 << 18) & 3670016) | (524272 & i19) | ((i19 >> 6) & 29360128), 0);
                r2 r2Var19 = r2VarE;
                if (z7) {
                    j1Var = p002c0.j1.Vertical;
                } else {
                    j1Var = p002c0.j1.Horizontal;
                }
                j1Var2 = j1Var;
                if (z8) {
                    composerD.v(27343139);
                    modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, d.a(lazyGridState, composerD, i20), lazyGridState.getBeyondBoundsInfo(), z12, j1Var2);
                    composerD.t();
                } else {
                    composerD.v(27639344);
                    composerD.t();
                    modifierB = Modifier.INSTANCE;
                }
                boolean z118 = z12;
                p002c0.w0 w0Var19 = w0VarA;
                p006j0.Function0.b(function0C16, w2.a(androidx.compose.foundation.lazy.layout.l.c(modifier110.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0C16, lazyLayoutSemanticStateA16, j1Var2, z8, z118, composerD, (i21114 & 57344) | ((i21115 << 3) & 458752)).then(modifierB).then(lazyGridState.getItemAnimator$foundation_release().getModifier()), lazyGridState, j1Var2, z8, z118, w0Var19, lazyGridState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyGridState.getPrefetchState(), g0VarF16, composerD, 0, 0);
                composerD = composerD;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                w0Var3 = w0Var19;
                z11 = z118;
                r2Var3 = r2Var19;
                modifier3 = modifier110;
            } else {
                composerD.r();
                r2Var3 = r2Var2;
                z11 = z9;
                modifier3 = modifier2;
                w0Var3 = w0Var2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: i0.g0
                    public final Object invoke(Object obj, Object obj2) {
                        return k0.c(modifier3, lazyGridState, f1Var, r2Var3, z11, z7, w0Var3, z8, overscrollEffect, mVar, eVar, function1, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 805306368;
        if ((i8 & 1024) != 0) {
            i16 = i7 | 6;
        } else if ((i7 & 6) == 0) {
            if (composerD.changed(eVar)) {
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
            i16 |= composerD.R(function1) ? 32 : 16;
        }
        i18 = i16;
        if ((i9 & 306783379) == 306783378) {
            z10 = true;
        } else {
            z10 = true;
        }
        if (composerD.g(z10, i9 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i22 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i23 != 0) {
                    r2VarE = o2.e(u3.h.h(0));
                } else {
                    r2VarE = r2Var2;
                }
                if (i10 == 0) {
                }
                if ((i8 & 64) != 0) {
                    w0VarA = s1.f10432a.a(composerD, 6);
                    i19 = i9 & (-3670017);
                } else {
                    i19 = i9;
                    w0VarA = w0Var2;
                }
            } else {
                if (i22 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i23 != 0) {
                    r2VarE = o2.e(u3.h.h(0));
                } else {
                    r2VarE = r2Var2;
                }
                if (i10 == 0) {
                }
                if ((i8 & 64) != 0) {
                    w0VarA = s1.f10432a.a(composerD, 6);
                    i19 = i9 & (-3670017);
                } else {
                    i19 = i9;
                    w0VarA = w0Var2;
                }
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(708740370, i19, i18, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:83)");
            }
            i20 = (i19 >> 3) & 14;
            Function0<x> function0C17 = c0.c(lazyGridState, function1, composerD, (i18 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | i20);
            int i21116 = i19 >> 9;
            LazyLayoutSemanticState lazyLayoutSemanticStateA17 = r1.a(lazyGridState, z12, composerD, (i21116 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | i20);
            objO = composerD.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                composerD.I(objO);
            }
            kotlinx.coroutines.p0 p0Var17 = (kotlinx.coroutines.p0) objO;
            androidx.compose.ui.graphics.v0 v0Var17 = (androidx.compose.ui.graphics.v0) composerD.p(androidx.compose.ui.platform.g1.i());
            if (((Boolean) composerD.p(androidx.compose.ui.platform.g1.o())).booleanValue()) {
                w1VarA = w1.INSTANCE.a();
            } else {
                w1VarA = null;
            }
            Modifier modifier111 = modifier4;
            int i21117 = i19;
            p006j0.g0 g0VarF17 = f(function0C17, lazyGridState, f1Var, r2VarE, z12, z7, eVar, mVar, p0Var17, v0Var17, w1VarA, composerD, ((i18 << 18) & 3670016) | (524272 & i19) | ((i19 >> 6) & 29360128), 0);
            r2 r2Var110 = r2VarE;
            if (z7) {
                j1Var = p002c0.j1.Vertical;
            } else {
                j1Var = p002c0.j1.Horizontal;
            }
            j1Var2 = j1Var;
            if (z8) {
                composerD.v(27343139);
                modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, d.a(lazyGridState, composerD, i20), lazyGridState.getBeyondBoundsInfo(), z12, j1Var2);
                composerD.t();
            } else {
                composerD.v(27639344);
                composerD.t();
                modifierB = Modifier.INSTANCE;
            }
            boolean z119 = z12;
            p002c0.w0 w0Var110 = w0VarA;
            p006j0.Function0.b(function0C17, w2.a(androidx.compose.foundation.lazy.layout.l.c(modifier111.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0C17, lazyLayoutSemanticStateA17, j1Var2, z8, z119, composerD, (i21116 & 57344) | ((i21117 << 3) & 458752)).then(modifierB).then(lazyGridState.getItemAnimator$foundation_release().getModifier()), lazyGridState, j1Var2, z8, z119, w0Var110, lazyGridState.getInternalInteractionSource(), false, overscrollEffect, (256 & 256) != 0 ? null : null), lazyGridState.getPrefetchState(), g0VarF17, composerD, 0, 0);
            composerD = composerD;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            w0Var3 = w0Var110;
            z11 = z119;
            r2Var3 = r2Var110;
            modifier3 = modifier111;
        } else {
            composerD.r();
            r2Var3 = r2Var2;
            z11 = z9;
            modifier3 = modifier2;
            w0Var3 = w0Var2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: i0.g0
                public final Object invoke(Object obj, Object obj2) {
                    return k0.c(modifier3, lazyGridState, f1Var, r2Var3, z11, z7, w0Var3, z8, overscrollEffect, mVar, eVar, function1, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(Modifier modifier, LazyGridState lazyGridState, f1 f1Var, r2 r2Var, boolean z6, boolean z7, p002c0.w0 w0Var, boolean z8, OverscrollEffect overscrollEffect, androidx.compose.foundation.layout.i.m mVar, androidx.compose.foundation.layout.i.e eVar, Function1 function1, int i6, int i7, int i8, Composer composer, int i9) {
        b(modifier, lazyGridState, f1Var, r2Var, z6, z7, w0Var, z8, overscrollEffect, mVar, eVar, function1, composer, k2.a(i6 | 1), k2.a(i7), i8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(androidx.compose.foundation.lazy.layout.a aVar, p002c0.j1 j1Var, List<t0> list, w0 w0Var) {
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
    private static final p006j0.g0 f(Function0<? extends x> function0, LazyGridState lazyGridState, f1 f1Var, r2 r2Var, boolean z6, boolean z7, androidx.compose.foundation.layout.i.e eVar, androidx.compose.foundation.layout.i.m mVar, kotlinx.coroutines.p0 p0Var, androidx.compose.ui.graphics.v0 v0Var, w1 w1Var, Composer composer, int i6, int i7) {
        boolean z8;
        boolean z9;
        boolean zChanged;
        Object objO;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1030995717, i6, i7, "androidx.compose.foundation.lazy.grid.rememberLazyGridMeasurePolicy (LazyGrid.kt:180)");
        }
        boolean z10 = ((((i6 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) > 32 && composer.changed(lazyGridState)) || (i6 & 48) == 32) | ((((i6 & 896) ^ 384) > 256 && composer.changed(f1Var)) || (i6 & 384) == 256) | ((((i6 & 7168) ^ 3072) > 2048 && composer.changed(r2Var)) || (i6 & 3072) == 2048) | ((((57344 & i6) ^ 24576) > 16384 && composer.w(z6)) || (i6 & 24576) == 16384);
        if (((458752 & i6) ^ 196608) > 131072) {
            z8 = z7;
            if (composer.w(z8)) {
                z9 = true;
            }
            zChanged = z10 | z9 | ((((3670016 & i6) ^ 1572864) <= 1048576 && composer.changed(eVar)) || (i6 & 1572864) == 1048576) | ((((29360128 & i6) ^ 12582912) <= 8388608 && composer.changed(mVar)) || (i6 & 12582912) == 8388608) | composer.changed(v0Var);
            objO = composer.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                a aVar = new a(lazyGridState, z8, r2Var, z6, function0, f1Var, mVar, eVar, p0Var, v0Var, w1Var);
                composer.I(aVar);
                objO = aVar;
            }
            p006j0.g0 g0Var = (p006j0.g0) objO;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            return g0Var;
        }
        z8 = z7;
        if ((196608 & i6) == 131072) {
            z9 = true;
        } else {
            z9 = false;
        }
        zChanged = z10 | z9 | ((((3670016 & i6) ^ 1572864) <= 1048576 && composer.changed(eVar)) || (i6 & 1572864) == 1048576) | ((((29360128 & i6) ^ 12582912) <= 8388608 && composer.changed(mVar)) || (i6 & 12582912) == 8388608) | composer.changed(v0Var);
        objO = composer.O();
        if (zChanged) {
            a aVar2 = new a(lazyGridState, z8, r2Var, z6, function0, f1Var, mVar, eVar, p0Var, v0Var, w1Var);
            composer.I(aVar2);
            objO = aVar2;
        } else {
            a aVar3 = new a(lazyGridState, z8, r2Var, z6, function0, f1Var, mVar, eVar, p0Var, v0Var, w1Var);
            composer.I(aVar3);
            objO = aVar3;
        }
        p006j0.g0 g0Var2 = (p006j0.g0) objO;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return g0Var2;
    }
}
