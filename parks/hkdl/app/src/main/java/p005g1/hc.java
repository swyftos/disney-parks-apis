package p005g1;

import androidx.compose.foundation.layout.e0;
import androidx.compose.foundation.layout.p;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.platform.g1;
import com.baidu.location.LocationConst;
import e2.e;
import h1.a2;
import h1.b2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p002c0.j1;
import p008k1.c0;
import p008k1.d3;
import p008k1.g;
import p008k1.k2;
import p008k1.q3;
import s1.v;
import u1.z;
import u2.d0;
import u3.h;
import u3.y;
import z.g0;
import z.k;
import z.l;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0004\u001a\u00020\u0002*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001aB\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00020\nH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001aW\u0010\u001c\u001a\u00020\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00130\n2\b\b\u0002\u0010\u0017\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00132\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001c\u0010\u001d\"\u0014\u0010 \u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\"\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Landroidx/compose/foundation/layout/e0;", "Lkotlin/Function0;", "", "content", "g", "(Landroidx/compose/foundation/layout/e0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Lg1/mc;", "sheetState", "Lc0/j1;", "orientation", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "velocity", "onFling", "Lp2/a;", "f", "(Lg1/mc;Lc0/j1;Lkotlin/jvm/functions/Function1;)Lp2/a;", "", "skipPartiallyExpanded", "Lg1/oc;", "confirmValueChange", "initialValue", "skipHiddenState", "Lu3/h;", "positionalThreshold", "velocityThreshold", "k", "(ZLkotlin/jvm/functions/Function1;Lg1/oc;ZFFLandroidx/compose/runtime/Composer;II)Lg1/mc;", "a", "F", "DragHandleVerticalPadding", "Lz/k;", "b", "Lz/k;", "BottomSheetAnimationSpec", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSheetDefaults.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SheetDefaults.kt\nandroidx/compose/material3/SheetDefaultsKt\n+ 2 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,548:1\n189#2:549\n70#3:550\n67#3,9:551\n77#3:590\n79#4,6:560\n86#4,3:575\n89#4,2:584\n93#4:589\n347#5,9:566\n356#5,3:586\n4206#6,6:578\n1282#7,6:591\n1282#7,6:598\n1282#7,6:604\n1282#7,6:610\n75#8:597\n1#9:616\n113#10:617\n*S KotlinDebug\n*F\n+ 1 SheetDefaults.kt\nandroidx/compose/material3/SheetDefaultsKt\n*L\n434#1:549\n436#1:550\n436#1:551,9\n436#1:590\n436#1:560,6\n436#1:575,3\n436#1:584,2\n436#1:589\n436#1:566,9\n436#1:586,3\n436#1:578,6\n510#1:591,6\n517#1:598,6\n518#1:604,6\n531#1:610,6\n516#1:597\n543#1:617\n*E\n"})
public final class hc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f13474a = h.h(22);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final k<Float> f13475b = l.l(300, 0, g0.d(), 2, null);

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0002*\u00020\u0006H\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00020\u0002*\u00020\u0003H\u0003¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\r\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"g1/hc$a", "Lp2/a;", "", "Le2/e;", "b", "(F)J", "Lu3/y;", "c", "(J)F", "a", "available", "Lp2/e;", "source", "Q1", "(JI)J", "consumed", "g0", "(JJI)J", "F0", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "K", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSheetDefaults.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SheetDefaults.kt\nandroidx/compose/material3/SheetDefaultsKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,548:1\n30#2:549\n53#3,3:550\n60#3:554\n70#3:557\n65#4:553\n69#4:556\n22#5:555\n*S KotlinDebug\n*F\n+ 1 SheetDefaults.kt\nandroidx/compose/material3/SheetDefaultsKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1\n*L\n494#1:549\n494#1:550,3\n503#1:554\n503#1:557\n503#1:553\n503#1:556\n503#1:555\n*E\n"})
    public static final class a implements p2.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ mc f13476a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Float, Unit> f13477b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ j1 f13478c;

        /* JADX WARN: Multi-variable type inference failed */
        a(mc mcVar, Function1<? super Float, Unit> function1, j1 j1Var) {
            this.f13476a = mcVar;
            this.f13477b = function1;
            this.f13478c = j1Var;
        }

        @JvmName(name = "offsetToFloat")
        private final float a(long j6) {
            return Float.intBitsToFloat((int) (this.f13478c == j1.Horizontal ? j6 >> 32 : j6 & 4294967295L));
        }

        private final long b(float f6) {
            j1 j1Var = this.f13478c;
            float f7 = j1Var == j1.Horizontal ? f6 : 0.0f;
            if (j1Var != j1.Vertical) {
                f6 = 0.0f;
            }
            return e.e((((long) Float.floatToRawIntBits(f6)) & 4294967295L) | (((long) Float.floatToRawIntBits(f7)) << 32));
        }

        @JvmName(name = "velocityToFloat")
        private final float c(long j6) {
            return this.f13478c == j1.Horizontal ? y.h(j6) : y.i(j6);
        }

        @Override // p2.a
        public Object F0(long j6, Continuation<? super y> continuation) {
            float fC = c(j6);
            float fR = this.f13476a.r();
            float fE = this.f13476a.h().p().e();
            if (fC >= 0.0f || fR <= fE) {
                j6 = y.INSTANCE.a();
            } else {
                this.f13477b.invoke(Boxing.boxFloat(fC));
            }
            return y.b(j6);
        }

        @Override // p2.a
        public Object K(long j6, long j7, Continuation<? super y> continuation) {
            this.f13477b.invoke(Boxing.boxFloat(c(j7)));
            return y.b(j7);
        }

        @Override // p2.a
        public long Q1(long available, int source) {
            float fA = a(available);
            return (fA >= 0.0f || !p2.e.d(source, p2.e.INSTANCE.b())) ? e.INSTANCE.c() : b(this.f13476a.h().o(fA));
        }

        @Override // p2.a
        public long g0(long consumed, long available, int source) {
            return p2.e.d(source, p2.e.INSTANCE.b()) ? b(this.f13476a.h().o(a(available))) : e.INSTANCE.c();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function3<mh, Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f13479a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function2<Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f13480a;

            a(String str) {
                this.f13480a = str;
            }

            public final void a(Composer composer, int i6) {
                if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                    composer.r();
                    return;
                }
                if (d.P()) {
                    d.Y(-999924215, i6, -1, "androidx.compose.material3.DragHandleWithTooltip.<anonymous>.<anonymous>.<anonymous> (SheetDefaults.kt:439)");
                }
                af.g(this.f13480a, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
                if (d.P()) {
                    d.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        b(String str) {
            this.f13479a = str;
        }

        public final void a(mh mhVar, Composer composer, int i6) {
            int i7;
            if ((i6 & 6) == 0) {
                i7 = i6 | ((i6 & 8) == 0 ? composer.changed(mhVar) : composer.R(mhVar) ? 4 : 2);
            } else {
                i7 = i6;
            }
            if (!composer.g((i7 & 19) != 18, i7 & 1)) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(2059851063, i7, -1, "androidx.compose.material3.DragHandleWithTooltip.<anonymous>.<anonymous> (SheetDefaults.kt:439)");
            }
            jh.g(mhVar, null, null, 0.0f, null, 0L, 0L, 0.0f, 0.0f, v.e(-999924215, true, new a(this.f13479a), composer, 54), composer, (i7 & 14) | 805306368, 255);
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((mh) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final p2.a f(mc mcVar, j1 j1Var, Function1<? super Float, Unit> function1) {
        return new a(mcVar, function1, j1Var);
    }

    public static final void g(final e0 e0Var, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(1033612924);
        if ((i6 & 6) == 0) {
            i7 = (composerD.changed(e0Var) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.R(function2) ? 32 : 16;
        }
        int i8 = i7;
        if (composerD.g((i8 & 19) != 18, i8 & 1)) {
            if (d.P()) {
                d.Y(1033612924, i8, -1, "androidx.compose.material3.DragHandleWithTooltip (SheetDefaults.kt:432)");
            }
            a2.Companion companion = a2.INSTANCE;
            String strB = b2.b(a2.a(ra.f14689c), composerD, 0);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            y1.e.Companion companion3 = y1.e.INSTANCE;
            Modifier modifierB = e0Var.b(companion2, companion3.g());
            d0 d0VarI = p.i(companion3.o(), false);
            int iA = g.a(composerD, 0);
            c0 c0VarI = composerD.i();
            Modifier modifierE = c.e(composerD, modifierB);
            w2.g.Companion companion4 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion4.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarI, companion4.e());
            q3.b(composerA, c0VarI, companion4.g());
            Function2<w2.g, Integer, Unit> function2B = companion4.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion4.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.f3649a;
            jh.j(ch.f12918a.e(ah.INSTANCE.a(), 0.0f, composerD, 390, 2), v.e(2059851063, true, new b(strB), composerD, 54), jh.v(false, false, null, composerD, 0, 7), null, null, false, false, false, function2, composerD, ((i8 << 21) & 234881024) | 48, 248);
            composerD = composerD;
            composerD.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.gc
                public final Object invoke(Object obj, Object obj2) {
                    return hc.h(e0Var, function2, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(e0 e0Var, Function2 function2, int i6, Composer composer, int i7) {
        g(e0Var, function2, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    public static final mc k(boolean z6, Function1<? super oc, Boolean> function1, oc ocVar, boolean z7, float f6, float f7, Composer composer, int i6, int i7) {
        final Function1<? super oc, Boolean> function2;
        final boolean z8 = (i7 & 1) != 0 ? false : z6;
        if ((i7 & 2) != 0) {
            Object objO = composer.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: g1.cc
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(hc.m((oc) obj));
                    }
                };
                composer.I(objO);
            }
            function2 = (Function1) objO;
        } else {
            function2 = function1;
        }
        final oc ocVar2 = (i7 & 4) != 0 ? oc.Hidden : ocVar;
        final boolean z9 = (i7 & 8) != 0 ? false : z7;
        final float fI = (i7 & 16) != 0 ? n0.f14093a.i() : f6;
        final float fL = (i7 & 32) != 0 ? n0.f14093a.l() : f7;
        if (d.P()) {
            d.Y(-20307384, i6, -1, "androidx.compose.material3.rememberSheetState (SheetDefaults.kt:514)");
        }
        final u3.d dVar = (u3.d) composer.p(g1.f());
        boolean z10 = true;
        boolean zChanged = composer.changed(dVar) | ((((57344 & i6) ^ 24576) > 16384 && composer.x(fI)) || (i6 & 24576) == 16384);
        Object objO2 = composer.O();
        if (zChanged || objO2 == Composer.INSTANCE.a()) {
            objO2 = new Function0() { // from class: g1.dc
                public final Object invoke() {
                    return Float.valueOf(hc.n(dVar, fI));
                }
            };
            composer.I(objO2);
        }
        final Function0<Float> function0 = (Function0) objO2;
        boolean zChanged2 = composer.changed(dVar) | ((((458752 & i6) ^ 196608) > 131072 && composer.x(fL)) || (i6 & 196608) == 131072);
        Object objO3 = composer.O();
        if (zChanged2 || objO3 == Composer.INSTANCE.a()) {
            objO3 = new Function0() { // from class: g1.ec
                public final Object invoke() {
                    return Float.valueOf(hc.o(dVar, fL));
                }
            };
            composer.I(objO3);
        }
        final Function0<Float> function3 = (Function0) objO3;
        Object[] objArr = {Boolean.valueOf(z8), function2, Boolean.valueOf(z9)};
        z<mc, oc> zVarC = mc.INSTANCE.c(z8, function0, function3, function2, z9);
        boolean zChanged3 = ((((i6 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) > 32 && composer.changed(function2)) || (i6 & 48) == 32) | ((((i6 & 14) ^ 6) > 4 && composer.w(z8)) || (i6 & 6) == 4) | composer.changed(function0) | composer.changed(function3) | ((((i6 & 896) ^ 384) > 256 && composer.z(ocVar2.ordinal())) || (i6 & 384) == 256);
        if ((((i6 & 7168) ^ 3072) <= 2048 || !composer.w(z9)) && (i6 & 3072) != 2048) {
            z10 = false;
        }
        boolean z11 = zChanged3 | z10;
        Object objO4 = composer.O();
        if (z11 || objO4 == Composer.INSTANCE.a()) {
            objO4 = new Function0() { // from class: g1.fc
                public final Object invoke() {
                    return hc.l(z8, function0, function3, ocVar2, function2, z9);
                }
            };
            composer.I(objO4);
        }
        mc mcVar = (mc) u1.h.i(objArr, zVarC, (Function0) objO4, composer, 0);
        if (d.P()) {
            d.X();
        }
        return mcVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final mc l(boolean z6, Function0 function0, Function0 function1, oc ocVar, Function1 function2, boolean z7) {
        return new mc(z6, function0, function1, ocVar, function2, z7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(oc ocVar) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float n(u3.d dVar, float f6) {
        return dVar.V1(f6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float o(u3.d dVar, float f6) {
        return dVar.V1(f6);
    }
}
