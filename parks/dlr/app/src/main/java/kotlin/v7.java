package kotlin;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.z;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p002g3.d0;
import p002g3.g0;
import p002g3.u;
import p008n1.b3;
import p008n1.h;
import p008n1.h0;
import p008n1.i0;
import p008n1.m;
import p008n1.w;
import p008n1.w3;
import p008n1.x2;
import p008n1.z4;
import t2.j0;
import t2.t0;
import v1.v;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a[\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u007f\u0010\u0015\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a5\u0010\u0018\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a)\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\tH\u0003¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/ui/graphics/i0;", "color", "contentColor", "Landroidx/compose/foundation/t;", "border", "Lx3/h;", "elevation", "Lkotlin/Function0;", "", "content", "c", "(Landroidx/compose/ui/e;Landroidx/compose/ui/graphics/x1;JJLandroidx/compose/foundation/t;FLkotlin/jvm/functions/Function2;Ln1/m;II)V", "onClick", "", "enabled", "Lf0/m;", "interactionSource", "d", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;ZLandroidx/compose/ui/graphics/x1;JJLandroidx/compose/foundation/t;FLf0/m;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "backgroundColor", "i", "(Landroidx/compose/ui/e;Landroidx/compose/ui/graphics/x1;JLandroidx/compose/foundation/t;F)Landroidx/compose/ui/e;", "Lc1/k2;", "elevationOverlay", "absoluteElevation", "j", "(JLc1/k2;FLn1/m;I)J", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSurface.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Surface.kt\nandroidx/compose/material/SurfaceKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,487:1\n113#2:488\n113#2:491\n113#2:494\n113#2:497\n75#3:489\n75#3:492\n75#3:495\n75#3:498\n49#4:490\n49#4:493\n49#4:496\n49#4:499\n*S KotlinDebug\n*F\n+ 1 Surface.kt\nandroidx/compose/material/SurfaceKt\n*L\n100#1:488\n205#1:491\n315#1:494\n426#1:497\n103#1:489\n209#1:492\n319#1:495\n430#1:498\n103#1:490\n209#1:493\n319#1:496\n430#1:499\n*E\n"})
public final class v7 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSurface.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Surface.kt\nandroidx/compose/material/SurfaceKt$Surface$1\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,487:1\n75#2:488\n1282#3,6:489\n1282#3,6:495\n70#4:501\n67#4,9:502\n77#4:541\n79#5,6:511\n86#5,3:526\n89#5,2:535\n93#5:540\n347#6,9:517\n356#6,3:537\n4206#7,6:529\n*S KotlinDebug\n*F\n+ 1 Surface.kt\nandroidx/compose/material/SurfaceKt$Surface$1\n*L\n116#1:488\n122#1:489,6\n126#1:495,6\n108#1:501\n108#1:502,9\n108#1:541\n108#1:511,6\n108#1:526,3\n108#1:535,2\n108#1:540\n108#1:517,9\n108#1:537,3\n108#1:529,6\n*E\n"})
    static final class a implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f9995a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x1 f9996b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f9997c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f9998d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ BorderStroke f9999e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f10000f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f10001g;

        /* JADX INFO: renamed from: c1.v7$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0130a implements PointerInputEventHandler {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0130a f10002a = new C0130a();

            C0130a() {
            }

            @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
            public final Object invoke(j0 j0Var, Continuation<? super Unit> continuation) {
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(e eVar, x1 x1Var, long j6, float f6, BorderStroke borderStroke, float f7, Function2<? super m, ? super Integer, Unit> function2) {
            this.f9995a = eVar;
            this.f9996b = x1Var;
            this.f9997c = j6;
            this.f9998d = f6;
            this.f9999e = borderStroke;
            this.f10000f = f7;
            this.f10001g = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(g0 g0Var) {
            d0.d0(g0Var, true);
            return Unit.INSTANCE;
        }

        public final void b(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-2004281689, i6, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:107)");
            }
            e eVarI = v7.i(this.f9995a, this.f9996b, v7.j(this.f9997c, (k2) mVar.l(n2.h()), this.f9998d, mVar, 0), this.f9999e, this.f10000f);
            Object objN = mVar.N();
            m.Companion companion = m.INSTANCE;
            if (objN == companion.a()) {
                objN = new Function1() { // from class: c1.u7
                    public final Object invoke(Object obj) {
                        return v7.a.c((g0) obj);
                    }
                };
                mVar.G(objN);
            }
            e eVarE = u.e(eVarI, false, (Function1) objN);
            Unit unit = Unit.INSTANCE;
            Object objN2 = mVar.N();
            if (objN2 == companion.a()) {
                objN2 = C0130a.f10002a;
                mVar.G(objN2);
            }
            e eVarC = t0.c(eVarE, unit, (PointerInputEventHandler) objN2);
            Function2<m, Integer, Unit> function2 = this.f10001g;
            x2.d0 d0VarI = q.i(b2.e.INSTANCE.o(), true);
            int iA = h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            e eVarE2 = c.e(mVar, eVarC);
            g.Companion companion2 = g.INSTANCE;
            Function0<g> function0A = companion2.a();
            if (mVar.B() == null) {
                h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, companion2.e());
            z4.b(mVarA, i0VarF, companion2.g());
            Function2<g, Integer, Unit> function2B = companion2.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE2, companion2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
            function2.invoke(mVar, 0);
            mVar.i();
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSurface.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Surface.kt\nandroidx/compose/material/SurfaceKt$Surface$3\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,487:1\n75#2:488\n70#3:489\n67#3,9:490\n77#3:529\n79#4,6:499\n86#4,3:514\n89#4,2:523\n93#4:528\n347#5,9:505\n356#5,3:525\n4206#6,6:517\n*S KotlinDebug\n*F\n+ 1 Surface.kt\nandroidx/compose/material/SurfaceKt$Surface$3\n*L\n223#1:488\n214#1:489\n214#1:490,9\n214#1:529\n214#1:499,6\n214#1:514,3\n214#1:523,2\n214#1:528\n214#1:505,9\n214#1:525,3\n214#1:517,6\n*E\n"})
    static final class b implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f10003a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x1 f10004b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f10005c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f10006d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ BorderStroke f10007e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f10008f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ f0.m f10009g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f10010h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f10011i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f10012j;

        /* JADX WARN: Multi-variable type inference failed */
        b(e eVar, x1 x1Var, long j6, float f6, BorderStroke borderStroke, float f7, f0.m mVar, boolean z5, Function0<Unit> function0, Function2<? super m, ? super Integer, Unit> function2) {
            this.f10003a = eVar;
            this.f10004b = x1Var;
            this.f10005c = j6;
            this.f10006d = f6;
            this.f10007e = borderStroke;
            this.f10008f = f7;
            this.f10009g = mVar;
            this.f10010h = z5;
            this.f10011i = function0;
            this.f10012j = function2;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1766606150, i6, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:213)");
            }
            e eVarF = z.f(v7.i(w3.e(this.f10003a), this.f10004b, v7.j(this.f10005c, (k2) mVar.l(n2.h()), this.f10006d, mVar, 0), this.f10007e, this.f10008f), this.f10009g, g6.h(false, 0.0f, 0L, 7, null), this.f10010h, null, null, this.f10011i, 24, null);
            Function2<m, Integer, Unit> function2 = this.f10012j;
            x2.d0 d0VarI = q.i(b2.e.INSTANCE.o(), true);
            int iA = h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            e eVarE = c.e(mVar, eVarF);
            g.Companion companion = g.INSTANCE;
            Function0<g> function0A = companion.a();
            if (mVar.B() == null) {
                h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, companion.e());
            z4.b(mVarA, i0VarF, companion.g());
            Function2<g, Integer, Unit> function2B = companion.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
            function2.invoke(mVar, 0);
            mVar.i();
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0116  */
    /* JADX WARN: Code duplicated, block: B:103:0x011f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0130  */
    /* JADX WARN: Code duplicated, block: B:108:0x013d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0141  */
    /* JADX WARN: Code duplicated, block: B:111:0x0152  */
    /* JADX WARN: Code duplicated, block: B:114:0x015e  */
    /* JADX WARN: Code duplicated, block: B:117:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:120:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:123:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:44:0x0076  */
    /* JADX WARN: Code duplicated, block: B:47:0x007c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x0085  */
    /* JADX WARN: Code duplicated, block: B:53:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0090  */
    /* JADX WARN: Code duplicated, block: B:58:0x0099  */
    /* JADX WARN: Code duplicated, block: B:60:0x009d  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:79:0x00da  */
    /* JADX WARN: Code duplicated, block: B:80:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:96:0x010d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x010f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0112  */
    public static final void c(@Nullable e eVar, @Nullable x1 x1Var, long j6, long j7, @Nullable BorderStroke borderStroke, float f6, @NotNull final Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, final int i6, final int i7) {
        int i8;
        x1 x1VarA;
        long jN;
        long jD;
        int i9;
        BorderStroke borderStroke2;
        int i10;
        int i11;
        float f7;
        int i12;
        int i13;
        boolean z5;
        e eVar2;
        final x1 x1Var2;
        final long j8;
        final BorderStroke borderStroke3;
        final float f8;
        final long j9;
        w3 w3VarC;
        e eVar3;
        float fH;
        x1 x1Var3;
        long j10;
        BorderStroke borderStroke4;
        int i14;
        m mVarA = mVar.A(174096871);
        int i15 = i7 & 1;
        if (i15 != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.changed(eVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i16 = i7 & 2;
        if (i16 == 0) {
            if ((i6 & 48) == 0) {
                x1VarA = x1Var;
                i8 |= mVarA.changed(x1VarA) ? 32 : 16;
            }
            if ((i6 & 384) == 0) {
                if ((i7 & 4) == 0) {
                    jN = j6;
                    int i17 = mVarA.x(jN) ? 256 : 128;
                    i8 |= i17;
                } else {
                    jN = j6;
                }
                i8 |= i17;
            } else {
                jN = j6;
            }
            if ((i6 & 3072) == 0) {
                jD = j7;
                if ((i7 & 8) == 0 || !mVarA.x(jD)) {
                    i14 = 1024;
                } else {
                    i14 = 2048;
                }
                i8 |= i14;
            } else {
                jD = j7;
            }
            i9 = i7 & 16;
            if (i9 != 0) {
                if ((i6 & 24576) == 0) {
                    borderStroke2 = borderStroke;
                    if (mVarA.changed(borderStroke2)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 32;
                if (i11 != 0) {
                    if ((196608 & i6) == 0) {
                        f7 = f6;
                        if (mVarA.u(f7)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i8 |= i12;
                    }
                    if ((i7 & 64) != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (mVarA.P(function2)) {
                            i13 = 1048576;
                        } else {
                            i13 = 524288;
                        }
                        i8 |= i13;
                    }
                    if ((i8 & 599187) != 599186) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i8 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0 || mVarA.p()) {
                            if (i15 != 0) {
                                eVar3 = e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i16 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 4) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i8 &= -897;
                            }
                            if ((i7 & 8) != 0) {
                                jD = n0.d(jN, mVarA, (i8 >> 6) & 14);
                                i8 &= -7169;
                            }
                            if (i9 != 0) {
                                borderStroke2 = null;
                            }
                            if (i11 != 0) {
                                eVar2 = eVar3;
                                fH = x3.h.h(0);
                                x1Var3 = x1VarA;
                                j10 = jN;
                                borderStroke4 = borderStroke2;
                            } else {
                                eVar2 = eVar3;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(174096871, i8, -1, "androidx.compose.material.Surface (Surface.kt:101)");
                            }
                            float fH2 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + fH);
                            h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(jD)), n2.g().d(x3.h.e(fH2))}, v.e(-2004281689, true, new a(eVar2, x1Var3, j10, fH2, borderStroke4, fH, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                            if (w.P()) {
                                w.X();
                            }
                            x1Var2 = x1Var3;
                            j8 = j10;
                            borderStroke3 = borderStroke4;
                            f8 = fH;
                        } else {
                            mVarA.n();
                            if ((i7 & 4) != 0) {
                                i8 &= -897;
                            }
                            if ((i7 & 8) != 0) {
                                i8 &= -7169;
                            }
                            eVar2 = eVar;
                        }
                        x1Var3 = x1VarA;
                        j10 = jN;
                        borderStroke4 = borderStroke2;
                        fH = f7;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(174096871, i8, -1, "androidx.compose.material.Surface (Surface.kt:101)");
                        }
                        float fH3 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + fH);
                        h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(jD)), n2.g().d(x3.h.e(fH3))}, v.e(-2004281689, true, new a(eVar2, x1Var3, j10, fH3, borderStroke4, fH, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                        if (w.P()) {
                            w.X();
                        }
                        x1Var2 = x1Var3;
                        j8 = j10;
                        borderStroke3 = borderStroke4;
                        f8 = fH;
                    } else {
                        mVarA.n();
                        eVar2 = eVar;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        borderStroke3 = borderStroke2;
                        f8 = f7;
                    }
                    j9 = jD;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        final e eVar4 = eVar2;
                        w3VarC.a(new Function2() { // from class: c1.s7
                            public final Object invoke(Object obj, Object obj2) {
                                return v7.e(eVar4, x1Var2, j8, j9, borderStroke3, f8, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                f7 = f6;
                if ((i7 & 64) != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA.P(function2)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i8 |= i13;
                }
                if ((i8 & 599187) != 599186) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            eVar3 = e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i16 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 4) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i8 &= -897;
                        }
                        if ((i7 & 8) != 0) {
                            jD = n0.d(jN, mVarA, (i8 >> 6) & 14);
                            i8 &= -7169;
                        }
                        if (i9 != 0) {
                            borderStroke2 = null;
                        }
                        if (i11 != 0) {
                            eVar2 = eVar3;
                            fH = x3.h.h(0);
                            x1Var3 = x1VarA;
                            j10 = jN;
                            borderStroke4 = borderStroke2;
                        } else {
                            eVar2 = eVar3;
                            x1Var3 = x1VarA;
                            j10 = jN;
                            borderStroke4 = borderStroke2;
                            fH = f7;
                        }
                    } else {
                        if (i15 != 0) {
                            eVar3 = e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i16 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 4) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i8 &= -897;
                        }
                        if ((i7 & 8) != 0) {
                            jD = n0.d(jN, mVarA, (i8 >> 6) & 14);
                            i8 &= -7169;
                        }
                        if (i9 != 0) {
                            borderStroke2 = null;
                        }
                        if (i11 != 0) {
                            eVar2 = eVar3;
                            fH = x3.h.h(0);
                            x1Var3 = x1VarA;
                            j10 = jN;
                            borderStroke4 = borderStroke2;
                        } else {
                            eVar2 = eVar3;
                            x1Var3 = x1VarA;
                            j10 = jN;
                            borderStroke4 = borderStroke2;
                            fH = f7;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(174096871, i8, -1, "androidx.compose.material.Surface (Surface.kt:101)");
                    }
                    float fH4 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + fH);
                    h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(jD)), n2.g().d(x3.h.e(fH4))}, v.e(-2004281689, true, new a(eVar2, x1Var3, j10, fH4, borderStroke4, fH, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                    if (w.P()) {
                        w.X();
                    }
                    x1Var2 = x1Var3;
                    j8 = j10;
                    borderStroke3 = borderStroke4;
                    f8 = fH;
                } else {
                    mVarA.n();
                    eVar2 = eVar;
                    x1Var2 = x1VarA;
                    j8 = jN;
                    borderStroke3 = borderStroke2;
                    f8 = f7;
                }
                j9 = jD;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final e eVar5 = eVar2;
                    w3VarC.a(new Function2() { // from class: c1.s7
                        public final Object invoke(Object obj, Object obj2) {
                            return v7.e(eVar5, x1Var2, j8, j9, borderStroke3, f8, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            borderStroke2 = borderStroke;
            i11 = i7 & 32;
            if (i11 != 0) {
                if ((196608 & i6) == 0) {
                    f7 = f6;
                    if (mVarA.u(f7)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i8 |= i12;
                }
                if ((i7 & 64) != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA.P(function2)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i8 |= i13;
                }
                if ((i8 & 599187) != 599186) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            eVar3 = e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i16 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 4) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i8 &= -897;
                        }
                        if ((i7 & 8) != 0) {
                            jD = n0.d(jN, mVarA, (i8 >> 6) & 14);
                            i8 &= -7169;
                        }
                        if (i9 != 0) {
                            borderStroke2 = null;
                        }
                        if (i11 != 0) {
                            eVar2 = eVar3;
                            fH = x3.h.h(0);
                            x1Var3 = x1VarA;
                            j10 = jN;
                            borderStroke4 = borderStroke2;
                        } else {
                            eVar2 = eVar3;
                            x1Var3 = x1VarA;
                            j10 = jN;
                            borderStroke4 = borderStroke2;
                            fH = f7;
                        }
                    } else {
                        if (i15 != 0) {
                            eVar3 = e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i16 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 4) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i8 &= -897;
                        }
                        if ((i7 & 8) != 0) {
                            jD = n0.d(jN, mVarA, (i8 >> 6) & 14);
                            i8 &= -7169;
                        }
                        if (i9 != 0) {
                            borderStroke2 = null;
                        }
                        if (i11 != 0) {
                            eVar2 = eVar3;
                            fH = x3.h.h(0);
                            x1Var3 = x1VarA;
                            j10 = jN;
                            borderStroke4 = borderStroke2;
                        } else {
                            eVar2 = eVar3;
                            x1Var3 = x1VarA;
                            j10 = jN;
                            borderStroke4 = borderStroke2;
                            fH = f7;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(174096871, i8, -1, "androidx.compose.material.Surface (Surface.kt:101)");
                    }
                    float fH5 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + fH);
                    h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(jD)), n2.g().d(x3.h.e(fH5))}, v.e(-2004281689, true, new a(eVar2, x1Var3, j10, fH5, borderStroke4, fH, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                    if (w.P()) {
                        w.X();
                    }
                    x1Var2 = x1Var3;
                    j8 = j10;
                    borderStroke3 = borderStroke4;
                    f8 = fH;
                } else {
                    mVarA.n();
                    eVar2 = eVar;
                    x1Var2 = x1VarA;
                    j8 = jN;
                    borderStroke3 = borderStroke2;
                    f8 = f7;
                }
                j9 = jD;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final e eVar6 = eVar2;
                    w3VarC.a(new Function2() { // from class: c1.s7
                        public final Object invoke(Object obj, Object obj2) {
                            return v7.e(eVar6, x1Var2, j8, j9, borderStroke3, f8, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            f7 = f6;
            if ((i7 & 64) != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (mVarA.P(function2)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i8 |= i13;
            }
            if ((i8 & 599187) != 599186) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i15 != 0) {
                        eVar3 = e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i16 != 0) {
                        x1VarA = q1.a();
                    }
                    if ((i7 & 4) != 0) {
                        jN = z3.f10204a.a(mVarA, 6).n();
                        i8 &= -897;
                    }
                    if ((i7 & 8) != 0) {
                        jD = n0.d(jN, mVarA, (i8 >> 6) & 14);
                        i8 &= -7169;
                    }
                    if (i9 != 0) {
                        borderStroke2 = null;
                    }
                    if (i11 != 0) {
                        eVar2 = eVar3;
                        fH = x3.h.h(0);
                        x1Var3 = x1VarA;
                        j10 = jN;
                        borderStroke4 = borderStroke2;
                    } else {
                        eVar2 = eVar3;
                        x1Var3 = x1VarA;
                        j10 = jN;
                        borderStroke4 = borderStroke2;
                        fH = f7;
                    }
                } else {
                    if (i15 != 0) {
                        eVar3 = e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i16 != 0) {
                        x1VarA = q1.a();
                    }
                    if ((i7 & 4) != 0) {
                        jN = z3.f10204a.a(mVarA, 6).n();
                        i8 &= -897;
                    }
                    if ((i7 & 8) != 0) {
                        jD = n0.d(jN, mVarA, (i8 >> 6) & 14);
                        i8 &= -7169;
                    }
                    if (i9 != 0) {
                        borderStroke2 = null;
                    }
                    if (i11 != 0) {
                        eVar2 = eVar3;
                        fH = x3.h.h(0);
                        x1Var3 = x1VarA;
                        j10 = jN;
                        borderStroke4 = borderStroke2;
                    } else {
                        eVar2 = eVar3;
                        x1Var3 = x1VarA;
                        j10 = jN;
                        borderStroke4 = borderStroke2;
                        fH = f7;
                    }
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(174096871, i8, -1, "androidx.compose.material.Surface (Surface.kt:101)");
                }
                float fH6 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + fH);
                h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(jD)), n2.g().d(x3.h.e(fH6))}, v.e(-2004281689, true, new a(eVar2, x1Var3, j10, fH6, borderStroke4, fH, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                if (w.P()) {
                    w.X();
                }
                x1Var2 = x1Var3;
                j8 = j10;
                borderStroke3 = borderStroke4;
                f8 = fH;
            } else {
                mVarA.n();
                eVar2 = eVar;
                x1Var2 = x1VarA;
                j8 = jN;
                borderStroke3 = borderStroke2;
                f8 = f7;
            }
            j9 = jD;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                final e eVar7 = eVar2;
                w3VarC.a(new Function2() { // from class: c1.s7
                    public final Object invoke(Object obj, Object obj2) {
                        return v7.e(eVar7, x1Var2, j8, j9, borderStroke3, f8, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        x1VarA = x1Var;
        if ((i6 & 384) == 0) {
            if ((i7 & 4) == 0) {
                jN = j6;
                if (mVarA.x(jN)) {
                }
                i8 |= i17;
            } else {
                jN = j6;
            }
            i8 |= i17;
        } else {
            jN = j6;
        }
        if ((i6 & 3072) == 0) {
            jD = j7;
            if ((i7 & 8) == 0) {
                i14 = 1024;
            } else {
                i14 = 1024;
            }
            i8 |= i14;
        } else {
            jD = j7;
        }
        i9 = i7 & 16;
        if (i9 != 0) {
            if ((i6 & 24576) == 0) {
                borderStroke2 = borderStroke;
                if (mVarA.changed(borderStroke2)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i8 |= i10;
            }
            i11 = i7 & 32;
            if (i11 != 0) {
                if ((196608 & i6) == 0) {
                    f7 = f6;
                    if (mVarA.u(f7)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i8 |= i12;
                }
                if ((i7 & 64) != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA.P(function2)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i8 |= i13;
                }
                if ((i8 & 599187) != 599186) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            eVar3 = e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i16 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 4) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i8 &= -897;
                        }
                        if ((i7 & 8) != 0) {
                            jD = n0.d(jN, mVarA, (i8 >> 6) & 14);
                            i8 &= -7169;
                        }
                        if (i9 != 0) {
                            borderStroke2 = null;
                        }
                        if (i11 != 0) {
                            eVar2 = eVar3;
                            fH = x3.h.h(0);
                            x1Var3 = x1VarA;
                            j10 = jN;
                            borderStroke4 = borderStroke2;
                        } else {
                            eVar2 = eVar3;
                            x1Var3 = x1VarA;
                            j10 = jN;
                            borderStroke4 = borderStroke2;
                            fH = f7;
                        }
                    } else {
                        if (i15 != 0) {
                            eVar3 = e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i16 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 4) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i8 &= -897;
                        }
                        if ((i7 & 8) != 0) {
                            jD = n0.d(jN, mVarA, (i8 >> 6) & 14);
                            i8 &= -7169;
                        }
                        if (i9 != 0) {
                            borderStroke2 = null;
                        }
                        if (i11 != 0) {
                            eVar2 = eVar3;
                            fH = x3.h.h(0);
                            x1Var3 = x1VarA;
                            j10 = jN;
                            borderStroke4 = borderStroke2;
                        } else {
                            eVar2 = eVar3;
                            x1Var3 = x1VarA;
                            j10 = jN;
                            borderStroke4 = borderStroke2;
                            fH = f7;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(174096871, i8, -1, "androidx.compose.material.Surface (Surface.kt:101)");
                    }
                    float fH7 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + fH);
                    h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(jD)), n2.g().d(x3.h.e(fH7))}, v.e(-2004281689, true, new a(eVar2, x1Var3, j10, fH7, borderStroke4, fH, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                    if (w.P()) {
                        w.X();
                    }
                    x1Var2 = x1Var3;
                    j8 = j10;
                    borderStroke3 = borderStroke4;
                    f8 = fH;
                } else {
                    mVarA.n();
                    eVar2 = eVar;
                    x1Var2 = x1VarA;
                    j8 = jN;
                    borderStroke3 = borderStroke2;
                    f8 = f7;
                }
                j9 = jD;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final e eVar8 = eVar2;
                    w3VarC.a(new Function2() { // from class: c1.s7
                        public final Object invoke(Object obj, Object obj2) {
                            return v7.e(eVar8, x1Var2, j8, j9, borderStroke3, f8, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            f7 = f6;
            if ((i7 & 64) != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (mVarA.P(function2)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i8 |= i13;
            }
            if ((i8 & 599187) != 599186) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i15 != 0) {
                        eVar3 = e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i16 != 0) {
                        x1VarA = q1.a();
                    }
                    if ((i7 & 4) != 0) {
                        jN = z3.f10204a.a(mVarA, 6).n();
                        i8 &= -897;
                    }
                    if ((i7 & 8) != 0) {
                        jD = n0.d(jN, mVarA, (i8 >> 6) & 14);
                        i8 &= -7169;
                    }
                    if (i9 != 0) {
                        borderStroke2 = null;
                    }
                    if (i11 != 0) {
                        eVar2 = eVar3;
                        fH = x3.h.h(0);
                        x1Var3 = x1VarA;
                        j10 = jN;
                        borderStroke4 = borderStroke2;
                    } else {
                        eVar2 = eVar3;
                        x1Var3 = x1VarA;
                        j10 = jN;
                        borderStroke4 = borderStroke2;
                        fH = f7;
                    }
                } else {
                    if (i15 != 0) {
                        eVar3 = e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i16 != 0) {
                        x1VarA = q1.a();
                    }
                    if ((i7 & 4) != 0) {
                        jN = z3.f10204a.a(mVarA, 6).n();
                        i8 &= -897;
                    }
                    if ((i7 & 8) != 0) {
                        jD = n0.d(jN, mVarA, (i8 >> 6) & 14);
                        i8 &= -7169;
                    }
                    if (i9 != 0) {
                        borderStroke2 = null;
                    }
                    if (i11 != 0) {
                        eVar2 = eVar3;
                        fH = x3.h.h(0);
                        x1Var3 = x1VarA;
                        j10 = jN;
                        borderStroke4 = borderStroke2;
                    } else {
                        eVar2 = eVar3;
                        x1Var3 = x1VarA;
                        j10 = jN;
                        borderStroke4 = borderStroke2;
                        fH = f7;
                    }
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(174096871, i8, -1, "androidx.compose.material.Surface (Surface.kt:101)");
                }
                float fH8 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + fH);
                h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(jD)), n2.g().d(x3.h.e(fH8))}, v.e(-2004281689, true, new a(eVar2, x1Var3, j10, fH8, borderStroke4, fH, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                if (w.P()) {
                    w.X();
                }
                x1Var2 = x1Var3;
                j8 = j10;
                borderStroke3 = borderStroke4;
                f8 = fH;
            } else {
                mVarA.n();
                eVar2 = eVar;
                x1Var2 = x1VarA;
                j8 = jN;
                borderStroke3 = borderStroke2;
                f8 = f7;
            }
            j9 = jD;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                final e eVar9 = eVar2;
                w3VarC.a(new Function2() { // from class: c1.s7
                    public final Object invoke(Object obj, Object obj2) {
                        return v7.e(eVar9, x1Var2, j8, j9, borderStroke3, f8, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        borderStroke2 = borderStroke;
        i11 = i7 & 32;
        if (i11 != 0) {
            if ((196608 & i6) == 0) {
                f7 = f6;
                if (mVarA.u(f7)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i8 |= i12;
            }
            if ((i7 & 64) != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (mVarA.P(function2)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i8 |= i13;
            }
            if ((i8 & 599187) != 599186) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i15 != 0) {
                        eVar3 = e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i16 != 0) {
                        x1VarA = q1.a();
                    }
                    if ((i7 & 4) != 0) {
                        jN = z3.f10204a.a(mVarA, 6).n();
                        i8 &= -897;
                    }
                    if ((i7 & 8) != 0) {
                        jD = n0.d(jN, mVarA, (i8 >> 6) & 14);
                        i8 &= -7169;
                    }
                    if (i9 != 0) {
                        borderStroke2 = null;
                    }
                    if (i11 != 0) {
                        eVar2 = eVar3;
                        fH = x3.h.h(0);
                        x1Var3 = x1VarA;
                        j10 = jN;
                        borderStroke4 = borderStroke2;
                    } else {
                        eVar2 = eVar3;
                        x1Var3 = x1VarA;
                        j10 = jN;
                        borderStroke4 = borderStroke2;
                        fH = f7;
                    }
                } else {
                    if (i15 != 0) {
                        eVar3 = e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i16 != 0) {
                        x1VarA = q1.a();
                    }
                    if ((i7 & 4) != 0) {
                        jN = z3.f10204a.a(mVarA, 6).n();
                        i8 &= -897;
                    }
                    if ((i7 & 8) != 0) {
                        jD = n0.d(jN, mVarA, (i8 >> 6) & 14);
                        i8 &= -7169;
                    }
                    if (i9 != 0) {
                        borderStroke2 = null;
                    }
                    if (i11 != 0) {
                        eVar2 = eVar3;
                        fH = x3.h.h(0);
                        x1Var3 = x1VarA;
                        j10 = jN;
                        borderStroke4 = borderStroke2;
                    } else {
                        eVar2 = eVar3;
                        x1Var3 = x1VarA;
                        j10 = jN;
                        borderStroke4 = borderStroke2;
                        fH = f7;
                    }
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(174096871, i8, -1, "androidx.compose.material.Surface (Surface.kt:101)");
                }
                float fH9 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + fH);
                h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(jD)), n2.g().d(x3.h.e(fH9))}, v.e(-2004281689, true, new a(eVar2, x1Var3, j10, fH9, borderStroke4, fH, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                if (w.P()) {
                    w.X();
                }
                x1Var2 = x1Var3;
                j8 = j10;
                borderStroke3 = borderStroke4;
                f8 = fH;
            } else {
                mVarA.n();
                eVar2 = eVar;
                x1Var2 = x1VarA;
                j8 = jN;
                borderStroke3 = borderStroke2;
                f8 = f7;
            }
            j9 = jD;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                final e eVar10 = eVar2;
                w3VarC.a(new Function2() { // from class: c1.s7
                    public final Object invoke(Object obj, Object obj2) {
                        return v7.e(eVar10, x1Var2, j8, j9, borderStroke3, f8, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 196608;
        f7 = f6;
        if ((i7 & 64) != 0) {
            i8 |= 1572864;
        } else if ((i6 & 1572864) == 0) {
            if (mVarA.P(function2)) {
                i13 = 1048576;
            } else {
                i13 = 524288;
            }
            i8 |= i13;
        }
        if ((i8 & 599187) != 599186) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA.e(z5, i8 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i15 != 0) {
                    eVar3 = e.INSTANCE;
                } else {
                    eVar3 = eVar;
                }
                if (i16 != 0) {
                    x1VarA = q1.a();
                }
                if ((i7 & 4) != 0) {
                    jN = z3.f10204a.a(mVarA, 6).n();
                    i8 &= -897;
                }
                if ((i7 & 8) != 0) {
                    jD = n0.d(jN, mVarA, (i8 >> 6) & 14);
                    i8 &= -7169;
                }
                if (i9 != 0) {
                    borderStroke2 = null;
                }
                if (i11 != 0) {
                    eVar2 = eVar3;
                    fH = x3.h.h(0);
                    x1Var3 = x1VarA;
                    j10 = jN;
                    borderStroke4 = borderStroke2;
                } else {
                    eVar2 = eVar3;
                    x1Var3 = x1VarA;
                    j10 = jN;
                    borderStroke4 = borderStroke2;
                    fH = f7;
                }
            } else {
                if (i15 != 0) {
                    eVar3 = e.INSTANCE;
                } else {
                    eVar3 = eVar;
                }
                if (i16 != 0) {
                    x1VarA = q1.a();
                }
                if ((i7 & 4) != 0) {
                    jN = z3.f10204a.a(mVarA, 6).n();
                    i8 &= -897;
                }
                if ((i7 & 8) != 0) {
                    jD = n0.d(jN, mVarA, (i8 >> 6) & 14);
                    i8 &= -7169;
                }
                if (i9 != 0) {
                    borderStroke2 = null;
                }
                if (i11 != 0) {
                    eVar2 = eVar3;
                    fH = x3.h.h(0);
                    x1Var3 = x1VarA;
                    j10 = jN;
                    borderStroke4 = borderStroke2;
                } else {
                    eVar2 = eVar3;
                    x1Var3 = x1VarA;
                    j10 = jN;
                    borderStroke4 = borderStroke2;
                    fH = f7;
                }
            }
            mVarA.H();
            if (w.P()) {
                w.Y(174096871, i8, -1, "androidx.compose.material.Surface (Surface.kt:101)");
            }
            float fH10 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + fH);
            h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(jD)), n2.g().d(x3.h.e(fH10))}, v.e(-2004281689, true, new a(eVar2, x1Var3, j10, fH10, borderStroke4, fH, function2), mVarA, 54), mVarA, x2.f19849i | 48);
            if (w.P()) {
                w.X();
            }
            x1Var2 = x1Var3;
            j8 = j10;
            borderStroke3 = borderStroke4;
            f8 = fH;
        } else {
            mVarA.n();
            eVar2 = eVar;
            x1Var2 = x1VarA;
            j8 = jN;
            borderStroke3 = borderStroke2;
            f8 = f7;
        }
        j9 = jD;
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            final e eVar11 = eVar2;
            w3VarC.a(new Function2() { // from class: c1.s7
                public final Object invoke(Object obj, Object obj2) {
                    return v7.e(eVar11, x1Var2, j8, j9, borderStroke3, f8, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0120  */
    /* JADX WARN: Code duplicated, block: B:103:0x0125  */
    /* JADX WARN: Code duplicated, block: B:105:0x0129  */
    /* JADX WARN: Code duplicated, block: B:107:0x0131  */
    /* JADX WARN: Code duplicated, block: B:108:0x0134  */
    /* JADX WARN: Code duplicated, block: B:112:0x0143  */
    /* JADX WARN: Code duplicated, block: B:113:0x0145  */
    /* JADX WARN: Code duplicated, block: B:116:0x014e  */
    /* JADX WARN: Code duplicated, block: B:118:0x015b  */
    /* JADX WARN: Code duplicated, block: B:128:0x0180 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x0182  */
    /* JADX WARN: Code duplicated, block: B:131:0x0187  */
    /* JADX WARN: Code duplicated, block: B:133:0x018a  */
    /* JADX WARN: Code duplicated, block: B:136:0x0193  */
    /* JADX WARN: Code duplicated, block: B:139:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:140:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:143:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:144:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:146:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:147:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:149:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:151:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:154:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:157:0x023b  */
    /* JADX WARN: Code duplicated, block: B:159:0x024e  */
    /* JADX WARN: Code duplicated, block: B:162:0x0263  */
    /* JADX WARN: Code duplicated, block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0095  */
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00be  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:92:0x0105  */
    /* JADX WARN: Code duplicated, block: B:94:0x0109  */
    /* JADX WARN: Code duplicated, block: B:96:0x0113  */
    /* JADX WARN: Code duplicated, block: B:97:0x0116  */
    public static final void d(@NotNull final Function0<Unit> function0, @Nullable e eVar, boolean z5, @Nullable x1 x1Var, long j6, long j7, @Nullable BorderStroke borderStroke, float f6, @Nullable f0.m mVar, @NotNull final Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar2, final int i6, final int i7) {
        int i8;
        e eVar2;
        int i9;
        boolean z6;
        int i10;
        int i11;
        x1 x1VarA;
        int i12;
        long jN;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        boolean z7;
        final e eVar3;
        final boolean z8;
        final x1 x1Var2;
        final long j8;
        final long j9;
        final BorderStroke borderStroke2;
        final float f7;
        final f0.m mVar3;
        w3 w3VarC;
        long jD;
        BorderStroke borderStroke3;
        float fH;
        f0.m mVar4;
        BorderStroke borderStroke4;
        float f8;
        boolean z9;
        x1 x1Var3;
        long j10;
        long j11;
        int i21;
        m mVarA = mVar2.A(2141308794);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.P(function0) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i22 = i7 & 2;
        if (i22 == 0) {
            if ((i6 & 48) == 0) {
                eVar2 = eVar;
                i8 |= mVarA.changed(eVar2) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    z6 = z5;
                    if (mVarA.t(z6)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 8;
                if (i11 != 0) {
                    if ((i6 & 3072) == 0) {
                        x1VarA = x1Var;
                        if (mVarA.changed(x1VarA)) {
                            i12 = 2048;
                        } else {
                            i12 = 1024;
                        }
                        i8 |= i12;
                    }
                    if ((i6 & 24576) == 0) {
                        if ((i7 & 16) == 0) {
                            jN = j6;
                            int i23 = mVarA.x(jN) ? 16384 : 8192;
                            i8 |= i23;
                        } else {
                            jN = j6;
                        }
                        i8 |= i23;
                    } else {
                        jN = j6;
                    }
                    if ((196608 & i6) == 0) {
                        int i24 = i8;
                        if ((i7 & 32) == 0 || !mVarA.x(j7)) {
                            i21 = 65536;
                        } else {
                            i21 = 131072;
                        }
                        i13 = i24 | i21;
                    } else {
                        i13 = i8;
                    }
                    i14 = i7 & 64;
                    if (i14 != 0) {
                        i13 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (mVarA.changed(borderStroke)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i13 |= i15;
                    }
                    i16 = i7 & 128;
                    if (i16 != 0) {
                        if ((i6 & 12582912) == 0) {
                            if (mVarA.u(f6)) {
                                i17 = 8388608;
                            } else {
                                i17 = 4194304;
                            }
                            i13 |= i17;
                        }
                        i18 = i7 & 256;
                        if (i18 != 0) {
                            if ((i6 & 100663296) == 0) {
                                if (mVarA.changed(mVar)) {
                                    i19 = 67108864;
                                } else {
                                    i19 = 33554432;
                                }
                                i13 |= i19;
                            }
                            if ((i7 & 512) != 0) {
                                if ((i6 & 805306368) == 0) {
                                    if (mVarA.P(function2)) {
                                        i20 = 536870912;
                                    } else {
                                        i20 = 268435456;
                                    }
                                    i13 |= i20;
                                }
                                if ((i13 & 306783379) != 306783378) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                if (mVarA.e(z7, i13 & 1)) {
                                    mVarA.Q();
                                    if ((i6 & 1) != 0 || mVarA.p()) {
                                        if (i22 != 0) {
                                            eVar2 = e.INSTANCE;
                                        }
                                        if (i9 != 0) {
                                            z6 = true;
                                        }
                                        if (i11 != 0) {
                                            x1VarA = q1.a();
                                        }
                                        if ((i7 & 16) != 0) {
                                            jN = z3.f10204a.a(mVarA, 6).n();
                                            i13 &= -57345;
                                        }
                                        if ((i7 & 32) != 0) {
                                            jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                            i13 &= -458753;
                                        } else {
                                            jD = j7;
                                        }
                                        if (i14 != 0) {
                                            borderStroke3 = null;
                                        } else {
                                            borderStroke3 = borderStroke;
                                        }
                                        if (i16 != 0) {
                                            fH = x3.h.h(0);
                                        } else {
                                            fH = f6;
                                        }
                                        if (i18 != 0) {
                                            mVar4 = null;
                                        } else {
                                            mVar4 = mVar;
                                        }
                                        borderStroke4 = borderStroke3;
                                        f8 = fH;
                                        z9 = z6;
                                        x1Var3 = x1VarA;
                                        j10 = jD;
                                        j11 = jN;
                                    } else {
                                        mVarA.n();
                                        if ((i7 & 16) != 0) {
                                            i13 &= -57345;
                                        }
                                        if ((i7 & 32) != 0) {
                                            i13 &= -458753;
                                        }
                                        borderStroke4 = borderStroke;
                                        f8 = f6;
                                        mVar4 = mVar;
                                        z9 = z6;
                                        x1Var3 = x1VarA;
                                        j11 = jN;
                                        j10 = j7;
                                    }
                                    mVarA.H();
                                    if (w.P()) {
                                        w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                                    }
                                    float fH2 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                                    e eVar4 = eVar2;
                                    h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH2))}, v.e(-1766606150, true, new b(eVar4, x1Var3, j11, fH2, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                                    if (w.P()) {
                                        w.X();
                                    }
                                    j9 = j10;
                                    eVar3 = eVar4;
                                    x1Var2 = x1Var3;
                                    j8 = j11;
                                    borderStroke2 = borderStroke4;
                                    f7 = f8;
                                    mVar3 = mVar4;
                                    z8 = z9;
                                } else {
                                    mVarA.n();
                                    eVar3 = eVar2;
                                    z8 = z6;
                                    x1Var2 = x1VarA;
                                    j8 = jN;
                                    j9 = j7;
                                    borderStroke2 = borderStroke;
                                    f7 = f6;
                                    mVar3 = mVar;
                                }
                                w3VarC = mVarA.C();
                                if (w3VarC != null) {
                                    w3VarC.a(new Function2() { // from class: c1.t7
                                        public final Object invoke(Object obj, Object obj2) {
                                            return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                }
                            }
                            i13 |= 805306368;
                            if ((i13 & 306783379) != 306783378) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (mVarA.e(z7, i13 & 1)) {
                                mVarA.Q();
                                if ((i6 & 1) != 0) {
                                    if (i22 != 0) {
                                        eVar2 = e.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        z6 = true;
                                    }
                                    if (i11 != 0) {
                                        x1VarA = q1.a();
                                    }
                                    if ((i7 & 16) != 0) {
                                        jN = z3.f10204a.a(mVarA, 6).n();
                                        i13 &= -57345;
                                    }
                                    if ((i7 & 32) != 0) {
                                        jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                        i13 &= -458753;
                                    } else {
                                        jD = j7;
                                    }
                                    if (i14 != 0) {
                                        borderStroke3 = null;
                                    } else {
                                        borderStroke3 = borderStroke;
                                    }
                                    if (i16 != 0) {
                                        fH = x3.h.h(0);
                                    } else {
                                        fH = f6;
                                    }
                                    if (i18 != 0) {
                                        mVar4 = null;
                                    } else {
                                        mVar4 = mVar;
                                    }
                                    borderStroke4 = borderStroke3;
                                    f8 = fH;
                                    z9 = z6;
                                    x1Var3 = x1VarA;
                                    j10 = jD;
                                    j11 = jN;
                                } else {
                                    if (i22 != 0) {
                                        eVar2 = e.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        z6 = true;
                                    }
                                    if (i11 != 0) {
                                        x1VarA = q1.a();
                                    }
                                    if ((i7 & 16) != 0) {
                                        jN = z3.f10204a.a(mVarA, 6).n();
                                        i13 &= -57345;
                                    }
                                    if ((i7 & 32) != 0) {
                                        jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                        i13 &= -458753;
                                    } else {
                                        jD = j7;
                                    }
                                    if (i14 != 0) {
                                        borderStroke3 = null;
                                    } else {
                                        borderStroke3 = borderStroke;
                                    }
                                    if (i16 != 0) {
                                        fH = x3.h.h(0);
                                    } else {
                                        fH = f6;
                                    }
                                    if (i18 != 0) {
                                        mVar4 = null;
                                    } else {
                                        mVar4 = mVar;
                                    }
                                    borderStroke4 = borderStroke3;
                                    f8 = fH;
                                    z9 = z6;
                                    x1Var3 = x1VarA;
                                    j10 = jD;
                                    j11 = jN;
                                }
                                mVarA.H();
                                if (w.P()) {
                                    w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                                }
                                float fH3 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                                e eVar5 = eVar2;
                                h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH3))}, v.e(-1766606150, true, new b(eVar5, x1Var3, j11, fH3, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                                if (w.P()) {
                                    w.X();
                                }
                                j9 = j10;
                                eVar3 = eVar5;
                                x1Var2 = x1Var3;
                                j8 = j11;
                                borderStroke2 = borderStroke4;
                                f7 = f8;
                                mVar3 = mVar4;
                                z8 = z9;
                            } else {
                                mVarA.n();
                                eVar3 = eVar2;
                                z8 = z6;
                                x1Var2 = x1VarA;
                                j8 = jN;
                                j9 = j7;
                                borderStroke2 = borderStroke;
                                f7 = f6;
                                mVar3 = mVar;
                            }
                            w3VarC = mVarA.C();
                            if (w3VarC != null) {
                                w3VarC.a(new Function2() { // from class: c1.t7
                                    public final Object invoke(Object obj, Object obj2) {
                                        return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i13 |= 100663296;
                        if ((i7 & 512) != 0) {
                            if ((i6 & 805306368) == 0) {
                                if (mVarA.P(function2)) {
                                    i20 = 536870912;
                                } else {
                                    i20 = 268435456;
                                }
                                i13 |= i20;
                            }
                            if ((i13 & 306783379) != 306783378) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (mVarA.e(z7, i13 & 1)) {
                                mVarA.Q();
                                if ((i6 & 1) != 0) {
                                    if (i22 != 0) {
                                        eVar2 = e.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        z6 = true;
                                    }
                                    if (i11 != 0) {
                                        x1VarA = q1.a();
                                    }
                                    if ((i7 & 16) != 0) {
                                        jN = z3.f10204a.a(mVarA, 6).n();
                                        i13 &= -57345;
                                    }
                                    if ((i7 & 32) != 0) {
                                        jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                        i13 &= -458753;
                                    } else {
                                        jD = j7;
                                    }
                                    if (i14 != 0) {
                                        borderStroke3 = null;
                                    } else {
                                        borderStroke3 = borderStroke;
                                    }
                                    if (i16 != 0) {
                                        fH = x3.h.h(0);
                                    } else {
                                        fH = f6;
                                    }
                                    if (i18 != 0) {
                                        mVar4 = null;
                                    } else {
                                        mVar4 = mVar;
                                    }
                                    borderStroke4 = borderStroke3;
                                    f8 = fH;
                                    z9 = z6;
                                    x1Var3 = x1VarA;
                                    j10 = jD;
                                    j11 = jN;
                                } else {
                                    if (i22 != 0) {
                                        eVar2 = e.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        z6 = true;
                                    }
                                    if (i11 != 0) {
                                        x1VarA = q1.a();
                                    }
                                    if ((i7 & 16) != 0) {
                                        jN = z3.f10204a.a(mVarA, 6).n();
                                        i13 &= -57345;
                                    }
                                    if ((i7 & 32) != 0) {
                                        jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                        i13 &= -458753;
                                    } else {
                                        jD = j7;
                                    }
                                    if (i14 != 0) {
                                        borderStroke3 = null;
                                    } else {
                                        borderStroke3 = borderStroke;
                                    }
                                    if (i16 != 0) {
                                        fH = x3.h.h(0);
                                    } else {
                                        fH = f6;
                                    }
                                    if (i18 != 0) {
                                        mVar4 = null;
                                    } else {
                                        mVar4 = mVar;
                                    }
                                    borderStroke4 = borderStroke3;
                                    f8 = fH;
                                    z9 = z6;
                                    x1Var3 = x1VarA;
                                    j10 = jD;
                                    j11 = jN;
                                }
                                mVarA.H();
                                if (w.P()) {
                                    w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                                }
                                float fH4 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                                e eVar6 = eVar2;
                                h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH4))}, v.e(-1766606150, true, new b(eVar6, x1Var3, j11, fH4, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                                if (w.P()) {
                                    w.X();
                                }
                                j9 = j10;
                                eVar3 = eVar6;
                                x1Var2 = x1Var3;
                                j8 = j11;
                                borderStroke2 = borderStroke4;
                                f7 = f8;
                                mVar3 = mVar4;
                                z8 = z9;
                            } else {
                                mVarA.n();
                                eVar3 = eVar2;
                                z8 = z6;
                                x1Var2 = x1VarA;
                                j8 = jN;
                                j9 = j7;
                                borderStroke2 = borderStroke;
                                f7 = f6;
                                mVar3 = mVar;
                            }
                            w3VarC = mVarA.C();
                            if (w3VarC != null) {
                                w3VarC.a(new Function2() { // from class: c1.t7
                                    public final Object invoke(Object obj, Object obj2) {
                                        return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i13 |= 805306368;
                        if ((i13 & 306783379) != 306783378) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i13 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i22 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = z3.f10204a.a(mVarA, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = x3.h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar4 = null;
                                } else {
                                    mVar4 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z9 = z6;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            } else {
                                if (i22 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = z3.f10204a.a(mVarA, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = x3.h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar4 = null;
                                } else {
                                    mVar4 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z9 = z6;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                            }
                            float fH5 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                            e eVar7 = eVar2;
                            h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH5))}, v.e(-1766606150, true, new b(eVar7, x1Var3, j11, fH5, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                            if (w.P()) {
                                w.X();
                            }
                            j9 = j10;
                            eVar3 = eVar7;
                            x1Var2 = x1Var3;
                            j8 = j11;
                            borderStroke2 = borderStroke4;
                            f7 = f8;
                            mVar3 = mVar4;
                            z8 = z9;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                            z8 = z6;
                            x1Var2 = x1VarA;
                            j8 = jN;
                            j9 = j7;
                            borderStroke2 = borderStroke;
                            f7 = f6;
                            mVar3 = mVar;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: c1.t7
                                public final Object invoke(Object obj, Object obj2) {
                                    return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i13 |= 12582912;
                    i18 = i7 & 256;
                    if (i18 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (mVarA.changed(mVar)) {
                                i19 = 67108864;
                            } else {
                                i19 = 33554432;
                            }
                            i13 |= i19;
                        }
                        if ((i7 & 512) != 0) {
                            if ((i6 & 805306368) == 0) {
                                if (mVarA.P(function2)) {
                                    i20 = 536870912;
                                } else {
                                    i20 = 268435456;
                                }
                                i13 |= i20;
                            }
                            if ((i13 & 306783379) != 306783378) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (mVarA.e(z7, i13 & 1)) {
                                mVarA.Q();
                                if ((i6 & 1) != 0) {
                                    if (i22 != 0) {
                                        eVar2 = e.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        z6 = true;
                                    }
                                    if (i11 != 0) {
                                        x1VarA = q1.a();
                                    }
                                    if ((i7 & 16) != 0) {
                                        jN = z3.f10204a.a(mVarA, 6).n();
                                        i13 &= -57345;
                                    }
                                    if ((i7 & 32) != 0) {
                                        jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                        i13 &= -458753;
                                    } else {
                                        jD = j7;
                                    }
                                    if (i14 != 0) {
                                        borderStroke3 = null;
                                    } else {
                                        borderStroke3 = borderStroke;
                                    }
                                    if (i16 != 0) {
                                        fH = x3.h.h(0);
                                    } else {
                                        fH = f6;
                                    }
                                    if (i18 != 0) {
                                        mVar4 = null;
                                    } else {
                                        mVar4 = mVar;
                                    }
                                    borderStroke4 = borderStroke3;
                                    f8 = fH;
                                    z9 = z6;
                                    x1Var3 = x1VarA;
                                    j10 = jD;
                                    j11 = jN;
                                } else {
                                    if (i22 != 0) {
                                        eVar2 = e.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        z6 = true;
                                    }
                                    if (i11 != 0) {
                                        x1VarA = q1.a();
                                    }
                                    if ((i7 & 16) != 0) {
                                        jN = z3.f10204a.a(mVarA, 6).n();
                                        i13 &= -57345;
                                    }
                                    if ((i7 & 32) != 0) {
                                        jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                        i13 &= -458753;
                                    } else {
                                        jD = j7;
                                    }
                                    if (i14 != 0) {
                                        borderStroke3 = null;
                                    } else {
                                        borderStroke3 = borderStroke;
                                    }
                                    if (i16 != 0) {
                                        fH = x3.h.h(0);
                                    } else {
                                        fH = f6;
                                    }
                                    if (i18 != 0) {
                                        mVar4 = null;
                                    } else {
                                        mVar4 = mVar;
                                    }
                                    borderStroke4 = borderStroke3;
                                    f8 = fH;
                                    z9 = z6;
                                    x1Var3 = x1VarA;
                                    j10 = jD;
                                    j11 = jN;
                                }
                                mVarA.H();
                                if (w.P()) {
                                    w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                                }
                                float fH6 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                                e eVar8 = eVar2;
                                h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH6))}, v.e(-1766606150, true, new b(eVar8, x1Var3, j11, fH6, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                                if (w.P()) {
                                    w.X();
                                }
                                j9 = j10;
                                eVar3 = eVar8;
                                x1Var2 = x1Var3;
                                j8 = j11;
                                borderStroke2 = borderStroke4;
                                f7 = f8;
                                mVar3 = mVar4;
                                z8 = z9;
                            } else {
                                mVarA.n();
                                eVar3 = eVar2;
                                z8 = z6;
                                x1Var2 = x1VarA;
                                j8 = jN;
                                j9 = j7;
                                borderStroke2 = borderStroke;
                                f7 = f6;
                                mVar3 = mVar;
                            }
                            w3VarC = mVarA.C();
                            if (w3VarC != null) {
                                w3VarC.a(new Function2() { // from class: c1.t7
                                    public final Object invoke(Object obj, Object obj2) {
                                        return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i13 |= 805306368;
                        if ((i13 & 306783379) != 306783378) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i13 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i22 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = z3.f10204a.a(mVarA, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = x3.h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar4 = null;
                                } else {
                                    mVar4 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z9 = z6;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            } else {
                                if (i22 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = z3.f10204a.a(mVarA, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = x3.h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar4 = null;
                                } else {
                                    mVar4 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z9 = z6;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                            }
                            float fH7 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                            e eVar9 = eVar2;
                            h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH7))}, v.e(-1766606150, true, new b(eVar9, x1Var3, j11, fH7, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                            if (w.P()) {
                                w.X();
                            }
                            j9 = j10;
                            eVar3 = eVar9;
                            x1Var2 = x1Var3;
                            j8 = j11;
                            borderStroke2 = borderStroke4;
                            f7 = f8;
                            mVar3 = mVar4;
                            z8 = z9;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                            z8 = z6;
                            x1Var2 = x1VarA;
                            j8 = jN;
                            j9 = j7;
                            borderStroke2 = borderStroke;
                            f7 = f6;
                            mVar3 = mVar;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: c1.t7
                                public final Object invoke(Object obj, Object obj2) {
                                    return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i13 |= 100663296;
                    if ((i7 & 512) != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (mVarA.P(function2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i13 |= i20;
                        }
                        if ((i13 & 306783379) != 306783378) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i13 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i22 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = z3.f10204a.a(mVarA, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = x3.h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar4 = null;
                                } else {
                                    mVar4 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z9 = z6;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            } else {
                                if (i22 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = z3.f10204a.a(mVarA, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = x3.h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar4 = null;
                                } else {
                                    mVar4 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z9 = z6;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                            }
                            float fH8 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                            e eVar10 = eVar2;
                            h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH8))}, v.e(-1766606150, true, new b(eVar10, x1Var3, j11, fH8, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                            if (w.P()) {
                                w.X();
                            }
                            j9 = j10;
                            eVar3 = eVar10;
                            x1Var2 = x1Var3;
                            j8 = j11;
                            borderStroke2 = borderStroke4;
                            f7 = f8;
                            mVar3 = mVar4;
                            z8 = z9;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                            z8 = z6;
                            x1Var2 = x1VarA;
                            j8 = jN;
                            j9 = j7;
                            borderStroke2 = borderStroke;
                            f7 = f6;
                            mVar3 = mVar;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: c1.t7
                                public final Object invoke(Object obj, Object obj2) {
                                    return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i13 |= 805306368;
                    if ((i13 & 306783379) != 306783378) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i13 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH9 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                        e eVar11 = eVar2;
                        h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH9))}, v.e(-1766606150, true, new b(eVar11, x1Var3, j11, fH9, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                        if (w.P()) {
                            w.X();
                        }
                        j9 = j10;
                        eVar3 = eVar11;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar3 = mVar4;
                        z8 = z9;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        z8 = z6;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar3 = mVar;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.t7
                            public final Object invoke(Object obj, Object obj2) {
                                return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 3072;
                x1VarA = x1Var;
                if ((i6 & 24576) == 0) {
                    if ((i7 & 16) == 0) {
                        jN = j6;
                        if (mVarA.x(jN)) {
                        }
                        i8 |= i23;
                    } else {
                        jN = j6;
                    }
                    i8 |= i23;
                } else {
                    jN = j6;
                }
                if ((196608 & i6) == 0) {
                    int i25 = i8;
                    if ((i7 & 32) == 0) {
                        i21 = 65536;
                    } else {
                        i21 = 65536;
                    }
                    i13 = i25 | i21;
                } else {
                    i13 = i8;
                }
                i14 = i7 & 64;
                if (i14 != 0) {
                    i13 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA.changed(borderStroke)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i13 |= i15;
                }
                i16 = i7 & 128;
                if (i16 != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (mVarA.u(f6)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i13 |= i17;
                    }
                    i18 = i7 & 256;
                    if (i18 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (mVarA.changed(mVar)) {
                                i19 = 67108864;
                            } else {
                                i19 = 33554432;
                            }
                            i13 |= i19;
                        }
                        if ((i7 & 512) != 0) {
                            if ((i6 & 805306368) == 0) {
                                if (mVarA.P(function2)) {
                                    i20 = 536870912;
                                } else {
                                    i20 = 268435456;
                                }
                                i13 |= i20;
                            }
                            if ((i13 & 306783379) != 306783378) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (mVarA.e(z7, i13 & 1)) {
                                mVarA.Q();
                                if ((i6 & 1) != 0) {
                                    if (i22 != 0) {
                                        eVar2 = e.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        z6 = true;
                                    }
                                    if (i11 != 0) {
                                        x1VarA = q1.a();
                                    }
                                    if ((i7 & 16) != 0) {
                                        jN = z3.f10204a.a(mVarA, 6).n();
                                        i13 &= -57345;
                                    }
                                    if ((i7 & 32) != 0) {
                                        jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                        i13 &= -458753;
                                    } else {
                                        jD = j7;
                                    }
                                    if (i14 != 0) {
                                        borderStroke3 = null;
                                    } else {
                                        borderStroke3 = borderStroke;
                                    }
                                    if (i16 != 0) {
                                        fH = x3.h.h(0);
                                    } else {
                                        fH = f6;
                                    }
                                    if (i18 != 0) {
                                        mVar4 = null;
                                    } else {
                                        mVar4 = mVar;
                                    }
                                    borderStroke4 = borderStroke3;
                                    f8 = fH;
                                    z9 = z6;
                                    x1Var3 = x1VarA;
                                    j10 = jD;
                                    j11 = jN;
                                } else {
                                    if (i22 != 0) {
                                        eVar2 = e.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        z6 = true;
                                    }
                                    if (i11 != 0) {
                                        x1VarA = q1.a();
                                    }
                                    if ((i7 & 16) != 0) {
                                        jN = z3.f10204a.a(mVarA, 6).n();
                                        i13 &= -57345;
                                    }
                                    if ((i7 & 32) != 0) {
                                        jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                        i13 &= -458753;
                                    } else {
                                        jD = j7;
                                    }
                                    if (i14 != 0) {
                                        borderStroke3 = null;
                                    } else {
                                        borderStroke3 = borderStroke;
                                    }
                                    if (i16 != 0) {
                                        fH = x3.h.h(0);
                                    } else {
                                        fH = f6;
                                    }
                                    if (i18 != 0) {
                                        mVar4 = null;
                                    } else {
                                        mVar4 = mVar;
                                    }
                                    borderStroke4 = borderStroke3;
                                    f8 = fH;
                                    z9 = z6;
                                    x1Var3 = x1VarA;
                                    j10 = jD;
                                    j11 = jN;
                                }
                                mVarA.H();
                                if (w.P()) {
                                    w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                                }
                                float fH10 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                                e eVar12 = eVar2;
                                h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH10))}, v.e(-1766606150, true, new b(eVar12, x1Var3, j11, fH10, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                                if (w.P()) {
                                    w.X();
                                }
                                j9 = j10;
                                eVar3 = eVar12;
                                x1Var2 = x1Var3;
                                j8 = j11;
                                borderStroke2 = borderStroke4;
                                f7 = f8;
                                mVar3 = mVar4;
                                z8 = z9;
                            } else {
                                mVarA.n();
                                eVar3 = eVar2;
                                z8 = z6;
                                x1Var2 = x1VarA;
                                j8 = jN;
                                j9 = j7;
                                borderStroke2 = borderStroke;
                                f7 = f6;
                                mVar3 = mVar;
                            }
                            w3VarC = mVarA.C();
                            if (w3VarC != null) {
                                w3VarC.a(new Function2() { // from class: c1.t7
                                    public final Object invoke(Object obj, Object obj2) {
                                        return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i13 |= 805306368;
                        if ((i13 & 306783379) != 306783378) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i13 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i22 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = z3.f10204a.a(mVarA, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = x3.h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar4 = null;
                                } else {
                                    mVar4 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z9 = z6;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            } else {
                                if (i22 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = z3.f10204a.a(mVarA, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = x3.h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar4 = null;
                                } else {
                                    mVar4 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z9 = z6;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                            }
                            float fH11 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                            e eVar13 = eVar2;
                            h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH11))}, v.e(-1766606150, true, new b(eVar13, x1Var3, j11, fH11, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                            if (w.P()) {
                                w.X();
                            }
                            j9 = j10;
                            eVar3 = eVar13;
                            x1Var2 = x1Var3;
                            j8 = j11;
                            borderStroke2 = borderStroke4;
                            f7 = f8;
                            mVar3 = mVar4;
                            z8 = z9;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                            z8 = z6;
                            x1Var2 = x1VarA;
                            j8 = jN;
                            j9 = j7;
                            borderStroke2 = borderStroke;
                            f7 = f6;
                            mVar3 = mVar;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: c1.t7
                                public final Object invoke(Object obj, Object obj2) {
                                    return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i13 |= 100663296;
                    if ((i7 & 512) != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (mVarA.P(function2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i13 |= i20;
                        }
                        if ((i13 & 306783379) != 306783378) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i13 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i22 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = z3.f10204a.a(mVarA, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = x3.h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar4 = null;
                                } else {
                                    mVar4 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z9 = z6;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            } else {
                                if (i22 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = z3.f10204a.a(mVarA, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = x3.h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar4 = null;
                                } else {
                                    mVar4 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z9 = z6;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                            }
                            float fH12 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                            e eVar14 = eVar2;
                            h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH12))}, v.e(-1766606150, true, new b(eVar14, x1Var3, j11, fH12, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                            if (w.P()) {
                                w.X();
                            }
                            j9 = j10;
                            eVar3 = eVar14;
                            x1Var2 = x1Var3;
                            j8 = j11;
                            borderStroke2 = borderStroke4;
                            f7 = f8;
                            mVar3 = mVar4;
                            z8 = z9;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                            z8 = z6;
                            x1Var2 = x1VarA;
                            j8 = jN;
                            j9 = j7;
                            borderStroke2 = borderStroke;
                            f7 = f6;
                            mVar3 = mVar;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: c1.t7
                                public final Object invoke(Object obj, Object obj2) {
                                    return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i13 |= 805306368;
                    if ((i13 & 306783379) != 306783378) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i13 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH13 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                        e eVar15 = eVar2;
                        h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH13))}, v.e(-1766606150, true, new b(eVar15, x1Var3, j11, fH13, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                        if (w.P()) {
                            w.X();
                        }
                        j9 = j10;
                        eVar3 = eVar15;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar3 = mVar4;
                        z8 = z9;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        z8 = z6;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar3 = mVar;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.t7
                            public final Object invoke(Object obj, Object obj2) {
                                return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 12582912;
                i18 = i7 & 256;
                if (i18 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (mVarA.changed(mVar)) {
                            i19 = 67108864;
                        } else {
                            i19 = 33554432;
                        }
                        i13 |= i19;
                    }
                    if ((i7 & 512) != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (mVarA.P(function2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i13 |= i20;
                        }
                        if ((i13 & 306783379) != 306783378) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i13 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i22 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = z3.f10204a.a(mVarA, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = x3.h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar4 = null;
                                } else {
                                    mVar4 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z9 = z6;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            } else {
                                if (i22 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = z3.f10204a.a(mVarA, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = x3.h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar4 = null;
                                } else {
                                    mVar4 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z9 = z6;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                            }
                            float fH14 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                            e eVar16 = eVar2;
                            h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH14))}, v.e(-1766606150, true, new b(eVar16, x1Var3, j11, fH14, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                            if (w.P()) {
                                w.X();
                            }
                            j9 = j10;
                            eVar3 = eVar16;
                            x1Var2 = x1Var3;
                            j8 = j11;
                            borderStroke2 = borderStroke4;
                            f7 = f8;
                            mVar3 = mVar4;
                            z8 = z9;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                            z8 = z6;
                            x1Var2 = x1VarA;
                            j8 = jN;
                            j9 = j7;
                            borderStroke2 = borderStroke;
                            f7 = f6;
                            mVar3 = mVar;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: c1.t7
                                public final Object invoke(Object obj, Object obj2) {
                                    return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i13 |= 805306368;
                    if ((i13 & 306783379) != 306783378) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i13 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH15 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                        e eVar17 = eVar2;
                        h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH15))}, v.e(-1766606150, true, new b(eVar17, x1Var3, j11, fH15, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                        if (w.P()) {
                            w.X();
                        }
                        j9 = j10;
                        eVar3 = eVar17;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar3 = mVar4;
                        z8 = z9;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        z8 = z6;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar3 = mVar;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.t7
                            public final Object invoke(Object obj, Object obj2) {
                                return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 100663296;
                if ((i7 & 512) != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (mVarA.P(function2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i13 |= i20;
                    }
                    if ((i13 & 306783379) != 306783378) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i13 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH16 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                        e eVar18 = eVar2;
                        h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH16))}, v.e(-1766606150, true, new b(eVar18, x1Var3, j11, fH16, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                        if (w.P()) {
                            w.X();
                        }
                        j9 = j10;
                        eVar3 = eVar18;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar3 = mVar4;
                        z8 = z9;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        z8 = z6;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar3 = mVar;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.t7
                            public final Object invoke(Object obj, Object obj2) {
                                return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 805306368;
                if ((i13 & 306783379) != 306783378) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i13 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z9 = z6;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    } else {
                        if (i22 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z9 = z6;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                    }
                    float fH17 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                    e eVar19 = eVar2;
                    h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH17))}, v.e(-1766606150, true, new b(eVar19, x1Var3, j11, fH17, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                    if (w.P()) {
                        w.X();
                    }
                    j9 = j10;
                    eVar3 = eVar19;
                    x1Var2 = x1Var3;
                    j8 = j11;
                    borderStroke2 = borderStroke4;
                    f7 = f8;
                    mVar3 = mVar4;
                    z8 = z9;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    z8 = z6;
                    x1Var2 = x1VarA;
                    j8 = jN;
                    j9 = j7;
                    borderStroke2 = borderStroke;
                    f7 = f6;
                    mVar3 = mVar;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.t7
                        public final Object invoke(Object obj, Object obj2) {
                            return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 384;
            z6 = z5;
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    x1VarA = x1Var;
                    if (mVarA.changed(x1VarA)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                if ((i6 & 24576) == 0) {
                    if ((i7 & 16) == 0) {
                        jN = j6;
                        if (mVarA.x(jN)) {
                        }
                        i8 |= i23;
                    } else {
                        jN = j6;
                    }
                    i8 |= i23;
                } else {
                    jN = j6;
                }
                if ((196608 & i6) == 0) {
                    int i26 = i8;
                    if ((i7 & 32) == 0) {
                        i21 = 65536;
                    } else {
                        i21 = 65536;
                    }
                    i13 = i26 | i21;
                } else {
                    i13 = i8;
                }
                i14 = i7 & 64;
                if (i14 != 0) {
                    i13 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA.changed(borderStroke)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i13 |= i15;
                }
                i16 = i7 & 128;
                if (i16 != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (mVarA.u(f6)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i13 |= i17;
                    }
                    i18 = i7 & 256;
                    if (i18 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (mVarA.changed(mVar)) {
                                i19 = 67108864;
                            } else {
                                i19 = 33554432;
                            }
                            i13 |= i19;
                        }
                        if ((i7 & 512) != 0) {
                            if ((i6 & 805306368) == 0) {
                                if (mVarA.P(function2)) {
                                    i20 = 536870912;
                                } else {
                                    i20 = 268435456;
                                }
                                i13 |= i20;
                            }
                            if ((i13 & 306783379) != 306783378) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (mVarA.e(z7, i13 & 1)) {
                                mVarA.Q();
                                if ((i6 & 1) != 0) {
                                    if (i22 != 0) {
                                        eVar2 = e.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        z6 = true;
                                    }
                                    if (i11 != 0) {
                                        x1VarA = q1.a();
                                    }
                                    if ((i7 & 16) != 0) {
                                        jN = z3.f10204a.a(mVarA, 6).n();
                                        i13 &= -57345;
                                    }
                                    if ((i7 & 32) != 0) {
                                        jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                        i13 &= -458753;
                                    } else {
                                        jD = j7;
                                    }
                                    if (i14 != 0) {
                                        borderStroke3 = null;
                                    } else {
                                        borderStroke3 = borderStroke;
                                    }
                                    if (i16 != 0) {
                                        fH = x3.h.h(0);
                                    } else {
                                        fH = f6;
                                    }
                                    if (i18 != 0) {
                                        mVar4 = null;
                                    } else {
                                        mVar4 = mVar;
                                    }
                                    borderStroke4 = borderStroke3;
                                    f8 = fH;
                                    z9 = z6;
                                    x1Var3 = x1VarA;
                                    j10 = jD;
                                    j11 = jN;
                                } else {
                                    if (i22 != 0) {
                                        eVar2 = e.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        z6 = true;
                                    }
                                    if (i11 != 0) {
                                        x1VarA = q1.a();
                                    }
                                    if ((i7 & 16) != 0) {
                                        jN = z3.f10204a.a(mVarA, 6).n();
                                        i13 &= -57345;
                                    }
                                    if ((i7 & 32) != 0) {
                                        jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                        i13 &= -458753;
                                    } else {
                                        jD = j7;
                                    }
                                    if (i14 != 0) {
                                        borderStroke3 = null;
                                    } else {
                                        borderStroke3 = borderStroke;
                                    }
                                    if (i16 != 0) {
                                        fH = x3.h.h(0);
                                    } else {
                                        fH = f6;
                                    }
                                    if (i18 != 0) {
                                        mVar4 = null;
                                    } else {
                                        mVar4 = mVar;
                                    }
                                    borderStroke4 = borderStroke3;
                                    f8 = fH;
                                    z9 = z6;
                                    x1Var3 = x1VarA;
                                    j10 = jD;
                                    j11 = jN;
                                }
                                mVarA.H();
                                if (w.P()) {
                                    w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                                }
                                float fH18 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                                e eVar110 = eVar2;
                                h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH18))}, v.e(-1766606150, true, new b(eVar110, x1Var3, j11, fH18, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                                if (w.P()) {
                                    w.X();
                                }
                                j9 = j10;
                                eVar3 = eVar110;
                                x1Var2 = x1Var3;
                                j8 = j11;
                                borderStroke2 = borderStroke4;
                                f7 = f8;
                                mVar3 = mVar4;
                                z8 = z9;
                            } else {
                                mVarA.n();
                                eVar3 = eVar2;
                                z8 = z6;
                                x1Var2 = x1VarA;
                                j8 = jN;
                                j9 = j7;
                                borderStroke2 = borderStroke;
                                f7 = f6;
                                mVar3 = mVar;
                            }
                            w3VarC = mVarA.C();
                            if (w3VarC != null) {
                                w3VarC.a(new Function2() { // from class: c1.t7
                                    public final Object invoke(Object obj, Object obj2) {
                                        return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i13 |= 805306368;
                        if ((i13 & 306783379) != 306783378) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i13 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i22 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = z3.f10204a.a(mVarA, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = x3.h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar4 = null;
                                } else {
                                    mVar4 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z9 = z6;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            } else {
                                if (i22 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = z3.f10204a.a(mVarA, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = x3.h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar4 = null;
                                } else {
                                    mVar4 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z9 = z6;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                            }
                            float fH19 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                            e eVar111 = eVar2;
                            h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH19))}, v.e(-1766606150, true, new b(eVar111, x1Var3, j11, fH19, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                            if (w.P()) {
                                w.X();
                            }
                            j9 = j10;
                            eVar3 = eVar111;
                            x1Var2 = x1Var3;
                            j8 = j11;
                            borderStroke2 = borderStroke4;
                            f7 = f8;
                            mVar3 = mVar4;
                            z8 = z9;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                            z8 = z6;
                            x1Var2 = x1VarA;
                            j8 = jN;
                            j9 = j7;
                            borderStroke2 = borderStroke;
                            f7 = f6;
                            mVar3 = mVar;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: c1.t7
                                public final Object invoke(Object obj, Object obj2) {
                                    return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i13 |= 100663296;
                    if ((i7 & 512) != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (mVarA.P(function2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i13 |= i20;
                        }
                        if ((i13 & 306783379) != 306783378) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i13 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i22 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = z3.f10204a.a(mVarA, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = x3.h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar4 = null;
                                } else {
                                    mVar4 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z9 = z6;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            } else {
                                if (i22 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = z3.f10204a.a(mVarA, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = x3.h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar4 = null;
                                } else {
                                    mVar4 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z9 = z6;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                            }
                            float fH110 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                            e eVar112 = eVar2;
                            h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH110))}, v.e(-1766606150, true, new b(eVar112, x1Var3, j11, fH110, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                            if (w.P()) {
                                w.X();
                            }
                            j9 = j10;
                            eVar3 = eVar112;
                            x1Var2 = x1Var3;
                            j8 = j11;
                            borderStroke2 = borderStroke4;
                            f7 = f8;
                            mVar3 = mVar4;
                            z8 = z9;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                            z8 = z6;
                            x1Var2 = x1VarA;
                            j8 = jN;
                            j9 = j7;
                            borderStroke2 = borderStroke;
                            f7 = f6;
                            mVar3 = mVar;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: c1.t7
                                public final Object invoke(Object obj, Object obj2) {
                                    return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i13 |= 805306368;
                    if ((i13 & 306783379) != 306783378) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i13 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH111 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                        e eVar113 = eVar2;
                        h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH111))}, v.e(-1766606150, true, new b(eVar113, x1Var3, j11, fH111, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                        if (w.P()) {
                            w.X();
                        }
                        j9 = j10;
                        eVar3 = eVar113;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar3 = mVar4;
                        z8 = z9;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        z8 = z6;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar3 = mVar;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.t7
                            public final Object invoke(Object obj, Object obj2) {
                                return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 12582912;
                i18 = i7 & 256;
                if (i18 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (mVarA.changed(mVar)) {
                            i19 = 67108864;
                        } else {
                            i19 = 33554432;
                        }
                        i13 |= i19;
                    }
                    if ((i7 & 512) != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (mVarA.P(function2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i13 |= i20;
                        }
                        if ((i13 & 306783379) != 306783378) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i13 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i22 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = z3.f10204a.a(mVarA, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = x3.h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar4 = null;
                                } else {
                                    mVar4 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z9 = z6;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            } else {
                                if (i22 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = z3.f10204a.a(mVarA, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = x3.h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar4 = null;
                                } else {
                                    mVar4 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z9 = z6;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                            }
                            float fH112 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                            e eVar114 = eVar2;
                            h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH112))}, v.e(-1766606150, true, new b(eVar114, x1Var3, j11, fH112, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                            if (w.P()) {
                                w.X();
                            }
                            j9 = j10;
                            eVar3 = eVar114;
                            x1Var2 = x1Var3;
                            j8 = j11;
                            borderStroke2 = borderStroke4;
                            f7 = f8;
                            mVar3 = mVar4;
                            z8 = z9;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                            z8 = z6;
                            x1Var2 = x1VarA;
                            j8 = jN;
                            j9 = j7;
                            borderStroke2 = borderStroke;
                            f7 = f6;
                            mVar3 = mVar;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: c1.t7
                                public final Object invoke(Object obj, Object obj2) {
                                    return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i13 |= 805306368;
                    if ((i13 & 306783379) != 306783378) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i13 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH113 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                        e eVar115 = eVar2;
                        h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH113))}, v.e(-1766606150, true, new b(eVar115, x1Var3, j11, fH113, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                        if (w.P()) {
                            w.X();
                        }
                        j9 = j10;
                        eVar3 = eVar115;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar3 = mVar4;
                        z8 = z9;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        z8 = z6;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar3 = mVar;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.t7
                            public final Object invoke(Object obj, Object obj2) {
                                return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 100663296;
                if ((i7 & 512) != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (mVarA.P(function2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i13 |= i20;
                    }
                    if ((i13 & 306783379) != 306783378) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i13 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH114 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                        e eVar116 = eVar2;
                        h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH114))}, v.e(-1766606150, true, new b(eVar116, x1Var3, j11, fH114, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                        if (w.P()) {
                            w.X();
                        }
                        j9 = j10;
                        eVar3 = eVar116;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar3 = mVar4;
                        z8 = z9;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        z8 = z6;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar3 = mVar;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.t7
                            public final Object invoke(Object obj, Object obj2) {
                                return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 805306368;
                if ((i13 & 306783379) != 306783378) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i13 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z9 = z6;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    } else {
                        if (i22 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z9 = z6;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                    }
                    float fH115 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                    e eVar117 = eVar2;
                    h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH115))}, v.e(-1766606150, true, new b(eVar117, x1Var3, j11, fH115, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                    if (w.P()) {
                        w.X();
                    }
                    j9 = j10;
                    eVar3 = eVar117;
                    x1Var2 = x1Var3;
                    j8 = j11;
                    borderStroke2 = borderStroke4;
                    f7 = f8;
                    mVar3 = mVar4;
                    z8 = z9;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    z8 = z6;
                    x1Var2 = x1VarA;
                    j8 = jN;
                    j9 = j7;
                    borderStroke2 = borderStroke;
                    f7 = f6;
                    mVar3 = mVar;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.t7
                        public final Object invoke(Object obj, Object obj2) {
                            return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            x1VarA = x1Var;
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    jN = j6;
                    if (mVarA.x(jN)) {
                    }
                    i8 |= i23;
                } else {
                    jN = j6;
                }
                i8 |= i23;
            } else {
                jN = j6;
            }
            if ((196608 & i6) == 0) {
                int i27 = i8;
                if ((i7 & 32) == 0) {
                    i21 = 65536;
                } else {
                    i21 = 65536;
                }
                i13 = i27 | i21;
            } else {
                i13 = i8;
            }
            i14 = i7 & 64;
            if (i14 != 0) {
                i13 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (mVarA.changed(borderStroke)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i13 |= i15;
            }
            i16 = i7 & 128;
            if (i16 != 0) {
                if ((i6 & 12582912) == 0) {
                    if (mVarA.u(f6)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i13 |= i17;
                }
                i18 = i7 & 256;
                if (i18 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (mVarA.changed(mVar)) {
                            i19 = 67108864;
                        } else {
                            i19 = 33554432;
                        }
                        i13 |= i19;
                    }
                    if ((i7 & 512) != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (mVarA.P(function2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i13 |= i20;
                        }
                        if ((i13 & 306783379) != 306783378) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i13 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i22 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = z3.f10204a.a(mVarA, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = x3.h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar4 = null;
                                } else {
                                    mVar4 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z9 = z6;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            } else {
                                if (i22 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = z3.f10204a.a(mVarA, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = x3.h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar4 = null;
                                } else {
                                    mVar4 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z9 = z6;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                            }
                            float fH116 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                            e eVar118 = eVar2;
                            h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH116))}, v.e(-1766606150, true, new b(eVar118, x1Var3, j11, fH116, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                            if (w.P()) {
                                w.X();
                            }
                            j9 = j10;
                            eVar3 = eVar118;
                            x1Var2 = x1Var3;
                            j8 = j11;
                            borderStroke2 = borderStroke4;
                            f7 = f8;
                            mVar3 = mVar4;
                            z8 = z9;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                            z8 = z6;
                            x1Var2 = x1VarA;
                            j8 = jN;
                            j9 = j7;
                            borderStroke2 = borderStroke;
                            f7 = f6;
                            mVar3 = mVar;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: c1.t7
                                public final Object invoke(Object obj, Object obj2) {
                                    return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i13 |= 805306368;
                    if ((i13 & 306783379) != 306783378) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i13 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH117 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                        e eVar119 = eVar2;
                        h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH117))}, v.e(-1766606150, true, new b(eVar119, x1Var3, j11, fH117, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                        if (w.P()) {
                            w.X();
                        }
                        j9 = j10;
                        eVar3 = eVar119;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar3 = mVar4;
                        z8 = z9;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        z8 = z6;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar3 = mVar;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.t7
                            public final Object invoke(Object obj, Object obj2) {
                                return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 100663296;
                if ((i7 & 512) != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (mVarA.P(function2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i13 |= i20;
                    }
                    if ((i13 & 306783379) != 306783378) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i13 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH118 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                        e eVar1110 = eVar2;
                        h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH118))}, v.e(-1766606150, true, new b(eVar1110, x1Var3, j11, fH118, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                        if (w.P()) {
                            w.X();
                        }
                        j9 = j10;
                        eVar3 = eVar1110;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar3 = mVar4;
                        z8 = z9;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        z8 = z6;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar3 = mVar;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.t7
                            public final Object invoke(Object obj, Object obj2) {
                                return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 805306368;
                if ((i13 & 306783379) != 306783378) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i13 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z9 = z6;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    } else {
                        if (i22 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z9 = z6;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                    }
                    float fH119 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                    e eVar1111 = eVar2;
                    h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH119))}, v.e(-1766606150, true, new b(eVar1111, x1Var3, j11, fH119, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                    if (w.P()) {
                        w.X();
                    }
                    j9 = j10;
                    eVar3 = eVar1111;
                    x1Var2 = x1Var3;
                    j8 = j11;
                    borderStroke2 = borderStroke4;
                    f7 = f8;
                    mVar3 = mVar4;
                    z8 = z9;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    z8 = z6;
                    x1Var2 = x1VarA;
                    j8 = jN;
                    j9 = j7;
                    borderStroke2 = borderStroke;
                    f7 = f6;
                    mVar3 = mVar;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.t7
                        public final Object invoke(Object obj, Object obj2) {
                            return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 12582912;
            i18 = i7 & 256;
            if (i18 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (mVarA.changed(mVar)) {
                        i19 = 67108864;
                    } else {
                        i19 = 33554432;
                    }
                    i13 |= i19;
                }
                if ((i7 & 512) != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (mVarA.P(function2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i13 |= i20;
                    }
                    if ((i13 & 306783379) != 306783378) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i13 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH1110 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                        e eVar1112 = eVar2;
                        h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH1110))}, v.e(-1766606150, true, new b(eVar1112, x1Var3, j11, fH1110, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                        if (w.P()) {
                            w.X();
                        }
                        j9 = j10;
                        eVar3 = eVar1112;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar3 = mVar4;
                        z8 = z9;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        z8 = z6;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar3 = mVar;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.t7
                            public final Object invoke(Object obj, Object obj2) {
                                return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 805306368;
                if ((i13 & 306783379) != 306783378) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i13 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z9 = z6;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    } else {
                        if (i22 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z9 = z6;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                    }
                    float fH1111 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                    e eVar1113 = eVar2;
                    h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH1111))}, v.e(-1766606150, true, new b(eVar1113, x1Var3, j11, fH1111, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                    if (w.P()) {
                        w.X();
                    }
                    j9 = j10;
                    eVar3 = eVar1113;
                    x1Var2 = x1Var3;
                    j8 = j11;
                    borderStroke2 = borderStroke4;
                    f7 = f8;
                    mVar3 = mVar4;
                    z8 = z9;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    z8 = z6;
                    x1Var2 = x1VarA;
                    j8 = jN;
                    j9 = j7;
                    borderStroke2 = borderStroke;
                    f7 = f6;
                    mVar3 = mVar;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.t7
                        public final Object invoke(Object obj, Object obj2) {
                            return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 100663296;
            if ((i7 & 512) != 0) {
                if ((i6 & 805306368) == 0) {
                    if (mVarA.P(function2)) {
                        i20 = 536870912;
                    } else {
                        i20 = 268435456;
                    }
                    i13 |= i20;
                }
                if ((i13 & 306783379) != 306783378) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i13 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z9 = z6;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    } else {
                        if (i22 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z9 = z6;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                    }
                    float fH1112 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                    e eVar1114 = eVar2;
                    h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH1112))}, v.e(-1766606150, true, new b(eVar1114, x1Var3, j11, fH1112, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                    if (w.P()) {
                        w.X();
                    }
                    j9 = j10;
                    eVar3 = eVar1114;
                    x1Var2 = x1Var3;
                    j8 = j11;
                    borderStroke2 = borderStroke4;
                    f7 = f8;
                    mVar3 = mVar4;
                    z8 = z9;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    z8 = z6;
                    x1Var2 = x1VarA;
                    j8 = jN;
                    j9 = j7;
                    borderStroke2 = borderStroke;
                    f7 = f6;
                    mVar3 = mVar;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.t7
                        public final Object invoke(Object obj, Object obj2) {
                            return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 805306368;
            if ((i13 & 306783379) != 306783378) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i13 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i22 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if (i11 != 0) {
                        x1VarA = q1.a();
                    }
                    if ((i7 & 16) != 0) {
                        jN = z3.f10204a.a(mVarA, 6).n();
                        i13 &= -57345;
                    }
                    if ((i7 & 32) != 0) {
                        jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                        i13 &= -458753;
                    } else {
                        jD = j7;
                    }
                    if (i14 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if (i16 != 0) {
                        fH = x3.h.h(0);
                    } else {
                        fH = f6;
                    }
                    if (i18 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar;
                    }
                    borderStroke4 = borderStroke3;
                    f8 = fH;
                    z9 = z6;
                    x1Var3 = x1VarA;
                    j10 = jD;
                    j11 = jN;
                } else {
                    if (i22 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if (i11 != 0) {
                        x1VarA = q1.a();
                    }
                    if ((i7 & 16) != 0) {
                        jN = z3.f10204a.a(mVarA, 6).n();
                        i13 &= -57345;
                    }
                    if ((i7 & 32) != 0) {
                        jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                        i13 &= -458753;
                    } else {
                        jD = j7;
                    }
                    if (i14 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if (i16 != 0) {
                        fH = x3.h.h(0);
                    } else {
                        fH = f6;
                    }
                    if (i18 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar;
                    }
                    borderStroke4 = borderStroke3;
                    f8 = fH;
                    z9 = z6;
                    x1Var3 = x1VarA;
                    j10 = jD;
                    j11 = jN;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                }
                float fH1113 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                e eVar1115 = eVar2;
                h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH1113))}, v.e(-1766606150, true, new b(eVar1115, x1Var3, j11, fH1113, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                if (w.P()) {
                    w.X();
                }
                j9 = j10;
                eVar3 = eVar1115;
                x1Var2 = x1Var3;
                j8 = j11;
                borderStroke2 = borderStroke4;
                f7 = f8;
                mVar3 = mVar4;
                z8 = z9;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                z8 = z6;
                x1Var2 = x1VarA;
                j8 = jN;
                j9 = j7;
                borderStroke2 = borderStroke;
                f7 = f6;
                mVar3 = mVar;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.t7
                    public final Object invoke(Object obj, Object obj2) {
                        return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        eVar2 = eVar;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                z6 = z5;
                if (mVarA.t(z6)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    x1VarA = x1Var;
                    if (mVarA.changed(x1VarA)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                if ((i6 & 24576) == 0) {
                    if ((i7 & 16) == 0) {
                        jN = j6;
                        if (mVarA.x(jN)) {
                        }
                        i8 |= i23;
                    } else {
                        jN = j6;
                    }
                    i8 |= i23;
                } else {
                    jN = j6;
                }
                if ((196608 & i6) == 0) {
                    int i28 = i8;
                    if ((i7 & 32) == 0) {
                        i21 = 65536;
                    } else {
                        i21 = 65536;
                    }
                    i13 = i28 | i21;
                } else {
                    i13 = i8;
                }
                i14 = i7 & 64;
                if (i14 != 0) {
                    i13 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA.changed(borderStroke)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i13 |= i15;
                }
                i16 = i7 & 128;
                if (i16 != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (mVarA.u(f6)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i13 |= i17;
                    }
                    i18 = i7 & 256;
                    if (i18 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (mVarA.changed(mVar)) {
                                i19 = 67108864;
                            } else {
                                i19 = 33554432;
                            }
                            i13 |= i19;
                        }
                        if ((i7 & 512) != 0) {
                            if ((i6 & 805306368) == 0) {
                                if (mVarA.P(function2)) {
                                    i20 = 536870912;
                                } else {
                                    i20 = 268435456;
                                }
                                i13 |= i20;
                            }
                            if ((i13 & 306783379) != 306783378) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (mVarA.e(z7, i13 & 1)) {
                                mVarA.Q();
                                if ((i6 & 1) != 0) {
                                    if (i22 != 0) {
                                        eVar2 = e.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        z6 = true;
                                    }
                                    if (i11 != 0) {
                                        x1VarA = q1.a();
                                    }
                                    if ((i7 & 16) != 0) {
                                        jN = z3.f10204a.a(mVarA, 6).n();
                                        i13 &= -57345;
                                    }
                                    if ((i7 & 32) != 0) {
                                        jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                        i13 &= -458753;
                                    } else {
                                        jD = j7;
                                    }
                                    if (i14 != 0) {
                                        borderStroke3 = null;
                                    } else {
                                        borderStroke3 = borderStroke;
                                    }
                                    if (i16 != 0) {
                                        fH = x3.h.h(0);
                                    } else {
                                        fH = f6;
                                    }
                                    if (i18 != 0) {
                                        mVar4 = null;
                                    } else {
                                        mVar4 = mVar;
                                    }
                                    borderStroke4 = borderStroke3;
                                    f8 = fH;
                                    z9 = z6;
                                    x1Var3 = x1VarA;
                                    j10 = jD;
                                    j11 = jN;
                                } else {
                                    if (i22 != 0) {
                                        eVar2 = e.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        z6 = true;
                                    }
                                    if (i11 != 0) {
                                        x1VarA = q1.a();
                                    }
                                    if ((i7 & 16) != 0) {
                                        jN = z3.f10204a.a(mVarA, 6).n();
                                        i13 &= -57345;
                                    }
                                    if ((i7 & 32) != 0) {
                                        jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                        i13 &= -458753;
                                    } else {
                                        jD = j7;
                                    }
                                    if (i14 != 0) {
                                        borderStroke3 = null;
                                    } else {
                                        borderStroke3 = borderStroke;
                                    }
                                    if (i16 != 0) {
                                        fH = x3.h.h(0);
                                    } else {
                                        fH = f6;
                                    }
                                    if (i18 != 0) {
                                        mVar4 = null;
                                    } else {
                                        mVar4 = mVar;
                                    }
                                    borderStroke4 = borderStroke3;
                                    f8 = fH;
                                    z9 = z6;
                                    x1Var3 = x1VarA;
                                    j10 = jD;
                                    j11 = jN;
                                }
                                mVarA.H();
                                if (w.P()) {
                                    w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                                }
                                float fH1114 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                                e eVar1116 = eVar2;
                                h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH1114))}, v.e(-1766606150, true, new b(eVar1116, x1Var3, j11, fH1114, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                                if (w.P()) {
                                    w.X();
                                }
                                j9 = j10;
                                eVar3 = eVar1116;
                                x1Var2 = x1Var3;
                                j8 = j11;
                                borderStroke2 = borderStroke4;
                                f7 = f8;
                                mVar3 = mVar4;
                                z8 = z9;
                            } else {
                                mVarA.n();
                                eVar3 = eVar2;
                                z8 = z6;
                                x1Var2 = x1VarA;
                                j8 = jN;
                                j9 = j7;
                                borderStroke2 = borderStroke;
                                f7 = f6;
                                mVar3 = mVar;
                            }
                            w3VarC = mVarA.C();
                            if (w3VarC != null) {
                                w3VarC.a(new Function2() { // from class: c1.t7
                                    public final Object invoke(Object obj, Object obj2) {
                                        return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i13 |= 805306368;
                        if ((i13 & 306783379) != 306783378) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i13 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i22 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = z3.f10204a.a(mVarA, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = x3.h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar4 = null;
                                } else {
                                    mVar4 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z9 = z6;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            } else {
                                if (i22 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = z3.f10204a.a(mVarA, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = x3.h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar4 = null;
                                } else {
                                    mVar4 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z9 = z6;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                            }
                            float fH1115 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                            e eVar1117 = eVar2;
                            h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH1115))}, v.e(-1766606150, true, new b(eVar1117, x1Var3, j11, fH1115, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                            if (w.P()) {
                                w.X();
                            }
                            j9 = j10;
                            eVar3 = eVar1117;
                            x1Var2 = x1Var3;
                            j8 = j11;
                            borderStroke2 = borderStroke4;
                            f7 = f8;
                            mVar3 = mVar4;
                            z8 = z9;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                            z8 = z6;
                            x1Var2 = x1VarA;
                            j8 = jN;
                            j9 = j7;
                            borderStroke2 = borderStroke;
                            f7 = f6;
                            mVar3 = mVar;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: c1.t7
                                public final Object invoke(Object obj, Object obj2) {
                                    return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i13 |= 100663296;
                    if ((i7 & 512) != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (mVarA.P(function2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i13 |= i20;
                        }
                        if ((i13 & 306783379) != 306783378) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i13 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i22 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = z3.f10204a.a(mVarA, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = x3.h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar4 = null;
                                } else {
                                    mVar4 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z9 = z6;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            } else {
                                if (i22 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = z3.f10204a.a(mVarA, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = x3.h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar4 = null;
                                } else {
                                    mVar4 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z9 = z6;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                            }
                            float fH1116 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                            e eVar1118 = eVar2;
                            h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH1116))}, v.e(-1766606150, true, new b(eVar1118, x1Var3, j11, fH1116, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                            if (w.P()) {
                                w.X();
                            }
                            j9 = j10;
                            eVar3 = eVar1118;
                            x1Var2 = x1Var3;
                            j8 = j11;
                            borderStroke2 = borderStroke4;
                            f7 = f8;
                            mVar3 = mVar4;
                            z8 = z9;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                            z8 = z6;
                            x1Var2 = x1VarA;
                            j8 = jN;
                            j9 = j7;
                            borderStroke2 = borderStroke;
                            f7 = f6;
                            mVar3 = mVar;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: c1.t7
                                public final Object invoke(Object obj, Object obj2) {
                                    return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i13 |= 805306368;
                    if ((i13 & 306783379) != 306783378) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i13 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH1117 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                        e eVar1119 = eVar2;
                        h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH1117))}, v.e(-1766606150, true, new b(eVar1119, x1Var3, j11, fH1117, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                        if (w.P()) {
                            w.X();
                        }
                        j9 = j10;
                        eVar3 = eVar1119;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar3 = mVar4;
                        z8 = z9;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        z8 = z6;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar3 = mVar;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.t7
                            public final Object invoke(Object obj, Object obj2) {
                                return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 12582912;
                i18 = i7 & 256;
                if (i18 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (mVarA.changed(mVar)) {
                            i19 = 67108864;
                        } else {
                            i19 = 33554432;
                        }
                        i13 |= i19;
                    }
                    if ((i7 & 512) != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (mVarA.P(function2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i13 |= i20;
                        }
                        if ((i13 & 306783379) != 306783378) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i13 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i22 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = z3.f10204a.a(mVarA, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = x3.h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar4 = null;
                                } else {
                                    mVar4 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z9 = z6;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            } else {
                                if (i22 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = z3.f10204a.a(mVarA, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = x3.h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar4 = null;
                                } else {
                                    mVar4 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z9 = z6;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                            }
                            float fH1118 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                            e eVar11110 = eVar2;
                            h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH1118))}, v.e(-1766606150, true, new b(eVar11110, x1Var3, j11, fH1118, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                            if (w.P()) {
                                w.X();
                            }
                            j9 = j10;
                            eVar3 = eVar11110;
                            x1Var2 = x1Var3;
                            j8 = j11;
                            borderStroke2 = borderStroke4;
                            f7 = f8;
                            mVar3 = mVar4;
                            z8 = z9;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                            z8 = z6;
                            x1Var2 = x1VarA;
                            j8 = jN;
                            j9 = j7;
                            borderStroke2 = borderStroke;
                            f7 = f6;
                            mVar3 = mVar;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: c1.t7
                                public final Object invoke(Object obj, Object obj2) {
                                    return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i13 |= 805306368;
                    if ((i13 & 306783379) != 306783378) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i13 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH1119 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                        e eVar11111 = eVar2;
                        h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH1119))}, v.e(-1766606150, true, new b(eVar11111, x1Var3, j11, fH1119, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                        if (w.P()) {
                            w.X();
                        }
                        j9 = j10;
                        eVar3 = eVar11111;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar3 = mVar4;
                        z8 = z9;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        z8 = z6;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar3 = mVar;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.t7
                            public final Object invoke(Object obj, Object obj2) {
                                return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 100663296;
                if ((i7 & 512) != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (mVarA.P(function2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i13 |= i20;
                    }
                    if ((i13 & 306783379) != 306783378) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i13 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH11110 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                        e eVar11112 = eVar2;
                        h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH11110))}, v.e(-1766606150, true, new b(eVar11112, x1Var3, j11, fH11110, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                        if (w.P()) {
                            w.X();
                        }
                        j9 = j10;
                        eVar3 = eVar11112;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar3 = mVar4;
                        z8 = z9;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        z8 = z6;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar3 = mVar;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.t7
                            public final Object invoke(Object obj, Object obj2) {
                                return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 805306368;
                if ((i13 & 306783379) != 306783378) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i13 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z9 = z6;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    } else {
                        if (i22 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z9 = z6;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                    }
                    float fH11111 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                    e eVar11113 = eVar2;
                    h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH11111))}, v.e(-1766606150, true, new b(eVar11113, x1Var3, j11, fH11111, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                    if (w.P()) {
                        w.X();
                    }
                    j9 = j10;
                    eVar3 = eVar11113;
                    x1Var2 = x1Var3;
                    j8 = j11;
                    borderStroke2 = borderStroke4;
                    f7 = f8;
                    mVar3 = mVar4;
                    z8 = z9;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    z8 = z6;
                    x1Var2 = x1VarA;
                    j8 = jN;
                    j9 = j7;
                    borderStroke2 = borderStroke;
                    f7 = f6;
                    mVar3 = mVar;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.t7
                        public final Object invoke(Object obj, Object obj2) {
                            return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            x1VarA = x1Var;
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    jN = j6;
                    if (mVarA.x(jN)) {
                    }
                    i8 |= i23;
                } else {
                    jN = j6;
                }
                i8 |= i23;
            } else {
                jN = j6;
            }
            if ((196608 & i6) == 0) {
                int i29 = i8;
                if ((i7 & 32) == 0) {
                    i21 = 65536;
                } else {
                    i21 = 65536;
                }
                i13 = i29 | i21;
            } else {
                i13 = i8;
            }
            i14 = i7 & 64;
            if (i14 != 0) {
                i13 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (mVarA.changed(borderStroke)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i13 |= i15;
            }
            i16 = i7 & 128;
            if (i16 != 0) {
                if ((i6 & 12582912) == 0) {
                    if (mVarA.u(f6)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i13 |= i17;
                }
                i18 = i7 & 256;
                if (i18 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (mVarA.changed(mVar)) {
                            i19 = 67108864;
                        } else {
                            i19 = 33554432;
                        }
                        i13 |= i19;
                    }
                    if ((i7 & 512) != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (mVarA.P(function2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i13 |= i20;
                        }
                        if ((i13 & 306783379) != 306783378) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i13 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i22 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = z3.f10204a.a(mVarA, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = x3.h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar4 = null;
                                } else {
                                    mVar4 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z9 = z6;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            } else {
                                if (i22 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = z3.f10204a.a(mVarA, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = x3.h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar4 = null;
                                } else {
                                    mVar4 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z9 = z6;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                            }
                            float fH11112 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                            e eVar11114 = eVar2;
                            h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH11112))}, v.e(-1766606150, true, new b(eVar11114, x1Var3, j11, fH11112, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                            if (w.P()) {
                                w.X();
                            }
                            j9 = j10;
                            eVar3 = eVar11114;
                            x1Var2 = x1Var3;
                            j8 = j11;
                            borderStroke2 = borderStroke4;
                            f7 = f8;
                            mVar3 = mVar4;
                            z8 = z9;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                            z8 = z6;
                            x1Var2 = x1VarA;
                            j8 = jN;
                            j9 = j7;
                            borderStroke2 = borderStroke;
                            f7 = f6;
                            mVar3 = mVar;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: c1.t7
                                public final Object invoke(Object obj, Object obj2) {
                                    return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i13 |= 805306368;
                    if ((i13 & 306783379) != 306783378) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i13 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH11113 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                        e eVar11115 = eVar2;
                        h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH11113))}, v.e(-1766606150, true, new b(eVar11115, x1Var3, j11, fH11113, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                        if (w.P()) {
                            w.X();
                        }
                        j9 = j10;
                        eVar3 = eVar11115;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar3 = mVar4;
                        z8 = z9;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        z8 = z6;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar3 = mVar;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.t7
                            public final Object invoke(Object obj, Object obj2) {
                                return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 100663296;
                if ((i7 & 512) != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (mVarA.P(function2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i13 |= i20;
                    }
                    if ((i13 & 306783379) != 306783378) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i13 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH11114 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                        e eVar11116 = eVar2;
                        h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH11114))}, v.e(-1766606150, true, new b(eVar11116, x1Var3, j11, fH11114, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                        if (w.P()) {
                            w.X();
                        }
                        j9 = j10;
                        eVar3 = eVar11116;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar3 = mVar4;
                        z8 = z9;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        z8 = z6;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar3 = mVar;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.t7
                            public final Object invoke(Object obj, Object obj2) {
                                return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 805306368;
                if ((i13 & 306783379) != 306783378) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i13 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z9 = z6;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    } else {
                        if (i22 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z9 = z6;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                    }
                    float fH11115 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                    e eVar11117 = eVar2;
                    h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH11115))}, v.e(-1766606150, true, new b(eVar11117, x1Var3, j11, fH11115, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                    if (w.P()) {
                        w.X();
                    }
                    j9 = j10;
                    eVar3 = eVar11117;
                    x1Var2 = x1Var3;
                    j8 = j11;
                    borderStroke2 = borderStroke4;
                    f7 = f8;
                    mVar3 = mVar4;
                    z8 = z9;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    z8 = z6;
                    x1Var2 = x1VarA;
                    j8 = jN;
                    j9 = j7;
                    borderStroke2 = borderStroke;
                    f7 = f6;
                    mVar3 = mVar;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.t7
                        public final Object invoke(Object obj, Object obj2) {
                            return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 12582912;
            i18 = i7 & 256;
            if (i18 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (mVarA.changed(mVar)) {
                        i19 = 67108864;
                    } else {
                        i19 = 33554432;
                    }
                    i13 |= i19;
                }
                if ((i7 & 512) != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (mVarA.P(function2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i13 |= i20;
                    }
                    if ((i13 & 306783379) != 306783378) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i13 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH11116 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                        e eVar11118 = eVar2;
                        h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH11116))}, v.e(-1766606150, true, new b(eVar11118, x1Var3, j11, fH11116, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                        if (w.P()) {
                            w.X();
                        }
                        j9 = j10;
                        eVar3 = eVar11118;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar3 = mVar4;
                        z8 = z9;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        z8 = z6;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar3 = mVar;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.t7
                            public final Object invoke(Object obj, Object obj2) {
                                return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 805306368;
                if ((i13 & 306783379) != 306783378) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i13 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z9 = z6;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    } else {
                        if (i22 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z9 = z6;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                    }
                    float fH11117 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                    e eVar11119 = eVar2;
                    h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH11117))}, v.e(-1766606150, true, new b(eVar11119, x1Var3, j11, fH11117, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                    if (w.P()) {
                        w.X();
                    }
                    j9 = j10;
                    eVar3 = eVar11119;
                    x1Var2 = x1Var3;
                    j8 = j11;
                    borderStroke2 = borderStroke4;
                    f7 = f8;
                    mVar3 = mVar4;
                    z8 = z9;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    z8 = z6;
                    x1Var2 = x1VarA;
                    j8 = jN;
                    j9 = j7;
                    borderStroke2 = borderStroke;
                    f7 = f6;
                    mVar3 = mVar;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.t7
                        public final Object invoke(Object obj, Object obj2) {
                            return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 100663296;
            if ((i7 & 512) != 0) {
                if ((i6 & 805306368) == 0) {
                    if (mVarA.P(function2)) {
                        i20 = 536870912;
                    } else {
                        i20 = 268435456;
                    }
                    i13 |= i20;
                }
                if ((i13 & 306783379) != 306783378) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i13 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z9 = z6;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    } else {
                        if (i22 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z9 = z6;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                    }
                    float fH11118 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                    e eVar111110 = eVar2;
                    h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH11118))}, v.e(-1766606150, true, new b(eVar111110, x1Var3, j11, fH11118, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                    if (w.P()) {
                        w.X();
                    }
                    j9 = j10;
                    eVar3 = eVar111110;
                    x1Var2 = x1Var3;
                    j8 = j11;
                    borderStroke2 = borderStroke4;
                    f7 = f8;
                    mVar3 = mVar4;
                    z8 = z9;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    z8 = z6;
                    x1Var2 = x1VarA;
                    j8 = jN;
                    j9 = j7;
                    borderStroke2 = borderStroke;
                    f7 = f6;
                    mVar3 = mVar;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.t7
                        public final Object invoke(Object obj, Object obj2) {
                            return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 805306368;
            if ((i13 & 306783379) != 306783378) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i13 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i22 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if (i11 != 0) {
                        x1VarA = q1.a();
                    }
                    if ((i7 & 16) != 0) {
                        jN = z3.f10204a.a(mVarA, 6).n();
                        i13 &= -57345;
                    }
                    if ((i7 & 32) != 0) {
                        jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                        i13 &= -458753;
                    } else {
                        jD = j7;
                    }
                    if (i14 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if (i16 != 0) {
                        fH = x3.h.h(0);
                    } else {
                        fH = f6;
                    }
                    if (i18 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar;
                    }
                    borderStroke4 = borderStroke3;
                    f8 = fH;
                    z9 = z6;
                    x1Var3 = x1VarA;
                    j10 = jD;
                    j11 = jN;
                } else {
                    if (i22 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if (i11 != 0) {
                        x1VarA = q1.a();
                    }
                    if ((i7 & 16) != 0) {
                        jN = z3.f10204a.a(mVarA, 6).n();
                        i13 &= -57345;
                    }
                    if ((i7 & 32) != 0) {
                        jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                        i13 &= -458753;
                    } else {
                        jD = j7;
                    }
                    if (i14 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if (i16 != 0) {
                        fH = x3.h.h(0);
                    } else {
                        fH = f6;
                    }
                    if (i18 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar;
                    }
                    borderStroke4 = borderStroke3;
                    f8 = fH;
                    z9 = z6;
                    x1Var3 = x1VarA;
                    j10 = jD;
                    j11 = jN;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                }
                float fH11119 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                e eVar111111 = eVar2;
                h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH11119))}, v.e(-1766606150, true, new b(eVar111111, x1Var3, j11, fH11119, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                if (w.P()) {
                    w.X();
                }
                j9 = j10;
                eVar3 = eVar111111;
                x1Var2 = x1Var3;
                j8 = j11;
                borderStroke2 = borderStroke4;
                f7 = f8;
                mVar3 = mVar4;
                z8 = z9;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                z8 = z6;
                x1Var2 = x1VarA;
                j8 = jN;
                j9 = j7;
                borderStroke2 = borderStroke;
                f7 = f6;
                mVar3 = mVar;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.t7
                    public final Object invoke(Object obj, Object obj2) {
                        return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        z6 = z5;
        i11 = i7 & 8;
        if (i11 != 0) {
            if ((i6 & 3072) == 0) {
                x1VarA = x1Var;
                if (mVarA.changed(x1VarA)) {
                    i12 = 2048;
                } else {
                    i12 = 1024;
                }
                i8 |= i12;
            }
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    jN = j6;
                    if (mVarA.x(jN)) {
                    }
                    i8 |= i23;
                } else {
                    jN = j6;
                }
                i8 |= i23;
            } else {
                jN = j6;
            }
            if ((196608 & i6) == 0) {
                int i210 = i8;
                if ((i7 & 32) == 0) {
                    i21 = 65536;
                } else {
                    i21 = 65536;
                }
                i13 = i210 | i21;
            } else {
                i13 = i8;
            }
            i14 = i7 & 64;
            if (i14 != 0) {
                i13 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (mVarA.changed(borderStroke)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i13 |= i15;
            }
            i16 = i7 & 128;
            if (i16 != 0) {
                if ((i6 & 12582912) == 0) {
                    if (mVarA.u(f6)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i13 |= i17;
                }
                i18 = i7 & 256;
                if (i18 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (mVarA.changed(mVar)) {
                            i19 = 67108864;
                        } else {
                            i19 = 33554432;
                        }
                        i13 |= i19;
                    }
                    if ((i7 & 512) != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (mVarA.P(function2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i13 |= i20;
                        }
                        if ((i13 & 306783379) != 306783378) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i13 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i22 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = z3.f10204a.a(mVarA, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = x3.h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar4 = null;
                                } else {
                                    mVar4 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z9 = z6;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            } else {
                                if (i22 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if (i11 != 0) {
                                    x1VarA = q1.a();
                                }
                                if ((i7 & 16) != 0) {
                                    jN = z3.f10204a.a(mVarA, 6).n();
                                    i13 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                    i13 &= -458753;
                                } else {
                                    jD = j7;
                                }
                                if (i14 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if (i16 != 0) {
                                    fH = x3.h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (i18 != 0) {
                                    mVar4 = null;
                                } else {
                                    mVar4 = mVar;
                                }
                                borderStroke4 = borderStroke3;
                                f8 = fH;
                                z9 = z6;
                                x1Var3 = x1VarA;
                                j10 = jD;
                                j11 = jN;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                            }
                            float fH111110 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                            e eVar111112 = eVar2;
                            h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH111110))}, v.e(-1766606150, true, new b(eVar111112, x1Var3, j11, fH111110, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                            if (w.P()) {
                                w.X();
                            }
                            j9 = j10;
                            eVar3 = eVar111112;
                            x1Var2 = x1Var3;
                            j8 = j11;
                            borderStroke2 = borderStroke4;
                            f7 = f8;
                            mVar3 = mVar4;
                            z8 = z9;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                            z8 = z6;
                            x1Var2 = x1VarA;
                            j8 = jN;
                            j9 = j7;
                            borderStroke2 = borderStroke;
                            f7 = f6;
                            mVar3 = mVar;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: c1.t7
                                public final Object invoke(Object obj, Object obj2) {
                                    return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i13 |= 805306368;
                    if ((i13 & 306783379) != 306783378) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i13 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH111111 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                        e eVar111113 = eVar2;
                        h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH111111))}, v.e(-1766606150, true, new b(eVar111113, x1Var3, j11, fH111111, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                        if (w.P()) {
                            w.X();
                        }
                        j9 = j10;
                        eVar3 = eVar111113;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar3 = mVar4;
                        z8 = z9;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        z8 = z6;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar3 = mVar;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.t7
                            public final Object invoke(Object obj, Object obj2) {
                                return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 100663296;
                if ((i7 & 512) != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (mVarA.P(function2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i13 |= i20;
                    }
                    if ((i13 & 306783379) != 306783378) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i13 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH111112 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                        e eVar111114 = eVar2;
                        h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH111112))}, v.e(-1766606150, true, new b(eVar111114, x1Var3, j11, fH111112, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                        if (w.P()) {
                            w.X();
                        }
                        j9 = j10;
                        eVar3 = eVar111114;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar3 = mVar4;
                        z8 = z9;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        z8 = z6;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar3 = mVar;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.t7
                            public final Object invoke(Object obj, Object obj2) {
                                return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 805306368;
                if ((i13 & 306783379) != 306783378) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i13 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z9 = z6;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    } else {
                        if (i22 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z9 = z6;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                    }
                    float fH111113 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                    e eVar111115 = eVar2;
                    h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH111113))}, v.e(-1766606150, true, new b(eVar111115, x1Var3, j11, fH111113, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                    if (w.P()) {
                        w.X();
                    }
                    j9 = j10;
                    eVar3 = eVar111115;
                    x1Var2 = x1Var3;
                    j8 = j11;
                    borderStroke2 = borderStroke4;
                    f7 = f8;
                    mVar3 = mVar4;
                    z8 = z9;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    z8 = z6;
                    x1Var2 = x1VarA;
                    j8 = jN;
                    j9 = j7;
                    borderStroke2 = borderStroke;
                    f7 = f6;
                    mVar3 = mVar;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.t7
                        public final Object invoke(Object obj, Object obj2) {
                            return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 12582912;
            i18 = i7 & 256;
            if (i18 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (mVarA.changed(mVar)) {
                        i19 = 67108864;
                    } else {
                        i19 = 33554432;
                    }
                    i13 |= i19;
                }
                if ((i7 & 512) != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (mVarA.P(function2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i13 |= i20;
                    }
                    if ((i13 & 306783379) != 306783378) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i13 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH111114 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                        e eVar111116 = eVar2;
                        h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH111114))}, v.e(-1766606150, true, new b(eVar111116, x1Var3, j11, fH111114, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                        if (w.P()) {
                            w.X();
                        }
                        j9 = j10;
                        eVar3 = eVar111116;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar3 = mVar4;
                        z8 = z9;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        z8 = z6;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar3 = mVar;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.t7
                            public final Object invoke(Object obj, Object obj2) {
                                return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 805306368;
                if ((i13 & 306783379) != 306783378) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i13 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z9 = z6;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    } else {
                        if (i22 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z9 = z6;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                    }
                    float fH111115 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                    e eVar111117 = eVar2;
                    h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH111115))}, v.e(-1766606150, true, new b(eVar111117, x1Var3, j11, fH111115, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                    if (w.P()) {
                        w.X();
                    }
                    j9 = j10;
                    eVar3 = eVar111117;
                    x1Var2 = x1Var3;
                    j8 = j11;
                    borderStroke2 = borderStroke4;
                    f7 = f8;
                    mVar3 = mVar4;
                    z8 = z9;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    z8 = z6;
                    x1Var2 = x1VarA;
                    j8 = jN;
                    j9 = j7;
                    borderStroke2 = borderStroke;
                    f7 = f6;
                    mVar3 = mVar;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.t7
                        public final Object invoke(Object obj, Object obj2) {
                            return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 100663296;
            if ((i7 & 512) != 0) {
                if ((i6 & 805306368) == 0) {
                    if (mVarA.P(function2)) {
                        i20 = 536870912;
                    } else {
                        i20 = 268435456;
                    }
                    i13 |= i20;
                }
                if ((i13 & 306783379) != 306783378) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i13 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z9 = z6;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    } else {
                        if (i22 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z9 = z6;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                    }
                    float fH111116 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                    e eVar111118 = eVar2;
                    h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH111116))}, v.e(-1766606150, true, new b(eVar111118, x1Var3, j11, fH111116, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                    if (w.P()) {
                        w.X();
                    }
                    j9 = j10;
                    eVar3 = eVar111118;
                    x1Var2 = x1Var3;
                    j8 = j11;
                    borderStroke2 = borderStroke4;
                    f7 = f8;
                    mVar3 = mVar4;
                    z8 = z9;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    z8 = z6;
                    x1Var2 = x1VarA;
                    j8 = jN;
                    j9 = j7;
                    borderStroke2 = borderStroke;
                    f7 = f6;
                    mVar3 = mVar;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.t7
                        public final Object invoke(Object obj, Object obj2) {
                            return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 805306368;
            if ((i13 & 306783379) != 306783378) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i13 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i22 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if (i11 != 0) {
                        x1VarA = q1.a();
                    }
                    if ((i7 & 16) != 0) {
                        jN = z3.f10204a.a(mVarA, 6).n();
                        i13 &= -57345;
                    }
                    if ((i7 & 32) != 0) {
                        jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                        i13 &= -458753;
                    } else {
                        jD = j7;
                    }
                    if (i14 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if (i16 != 0) {
                        fH = x3.h.h(0);
                    } else {
                        fH = f6;
                    }
                    if (i18 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar;
                    }
                    borderStroke4 = borderStroke3;
                    f8 = fH;
                    z9 = z6;
                    x1Var3 = x1VarA;
                    j10 = jD;
                    j11 = jN;
                } else {
                    if (i22 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if (i11 != 0) {
                        x1VarA = q1.a();
                    }
                    if ((i7 & 16) != 0) {
                        jN = z3.f10204a.a(mVarA, 6).n();
                        i13 &= -57345;
                    }
                    if ((i7 & 32) != 0) {
                        jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                        i13 &= -458753;
                    } else {
                        jD = j7;
                    }
                    if (i14 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if (i16 != 0) {
                        fH = x3.h.h(0);
                    } else {
                        fH = f6;
                    }
                    if (i18 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar;
                    }
                    borderStroke4 = borderStroke3;
                    f8 = fH;
                    z9 = z6;
                    x1Var3 = x1VarA;
                    j10 = jD;
                    j11 = jN;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                }
                float fH111117 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                e eVar111119 = eVar2;
                h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH111117))}, v.e(-1766606150, true, new b(eVar111119, x1Var3, j11, fH111117, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                if (w.P()) {
                    w.X();
                }
                j9 = j10;
                eVar3 = eVar111119;
                x1Var2 = x1Var3;
                j8 = j11;
                borderStroke2 = borderStroke4;
                f7 = f8;
                mVar3 = mVar4;
                z8 = z9;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                z8 = z6;
                x1Var2 = x1VarA;
                j8 = jN;
                j9 = j7;
                borderStroke2 = borderStroke;
                f7 = f6;
                mVar3 = mVar;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.t7
                    public final Object invoke(Object obj, Object obj2) {
                        return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        x1VarA = x1Var;
        if ((i6 & 24576) == 0) {
            if ((i7 & 16) == 0) {
                jN = j6;
                if (mVarA.x(jN)) {
                }
                i8 |= i23;
            } else {
                jN = j6;
            }
            i8 |= i23;
        } else {
            jN = j6;
        }
        if ((196608 & i6) == 0) {
            int i211 = i8;
            if ((i7 & 32) == 0) {
                i21 = 65536;
            } else {
                i21 = 65536;
            }
            i13 = i211 | i21;
        } else {
            i13 = i8;
        }
        i14 = i7 & 64;
        if (i14 != 0) {
            i13 |= 1572864;
        } else if ((i6 & 1572864) == 0) {
            if (mVarA.changed(borderStroke)) {
                i15 = 1048576;
            } else {
                i15 = 524288;
            }
            i13 |= i15;
        }
        i16 = i7 & 128;
        if (i16 != 0) {
            if ((i6 & 12582912) == 0) {
                if (mVarA.u(f6)) {
                    i17 = 8388608;
                } else {
                    i17 = 4194304;
                }
                i13 |= i17;
            }
            i18 = i7 & 256;
            if (i18 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (mVarA.changed(mVar)) {
                        i19 = 67108864;
                    } else {
                        i19 = 33554432;
                    }
                    i13 |= i19;
                }
                if ((i7 & 512) != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (mVarA.P(function2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i13 |= i20;
                    }
                    if ((i13 & 306783379) != 306783378) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i13 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        } else {
                            if (i22 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                x1VarA = q1.a();
                            }
                            if ((i7 & 16) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i13 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                                i13 &= -458753;
                            } else {
                                jD = j7;
                            }
                            if (i14 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if (i16 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (i18 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            borderStroke4 = borderStroke3;
                            f8 = fH;
                            z9 = z6;
                            x1Var3 = x1VarA;
                            j10 = jD;
                            j11 = jN;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                        }
                        float fH111118 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                        e eVar1111110 = eVar2;
                        h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH111118))}, v.e(-1766606150, true, new b(eVar1111110, x1Var3, j11, fH111118, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                        if (w.P()) {
                            w.X();
                        }
                        j9 = j10;
                        eVar3 = eVar1111110;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        borderStroke2 = borderStroke4;
                        f7 = f8;
                        mVar3 = mVar4;
                        z8 = z9;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        z8 = z6;
                        x1Var2 = x1VarA;
                        j8 = jN;
                        j9 = j7;
                        borderStroke2 = borderStroke;
                        f7 = f6;
                        mVar3 = mVar;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.t7
                            public final Object invoke(Object obj, Object obj2) {
                                return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 805306368;
                if ((i13 & 306783379) != 306783378) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i13 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z9 = z6;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    } else {
                        if (i22 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z9 = z6;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                    }
                    float fH111119 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                    e eVar1111111 = eVar2;
                    h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH111119))}, v.e(-1766606150, true, new b(eVar1111111, x1Var3, j11, fH111119, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                    if (w.P()) {
                        w.X();
                    }
                    j9 = j10;
                    eVar3 = eVar1111111;
                    x1Var2 = x1Var3;
                    j8 = j11;
                    borderStroke2 = borderStroke4;
                    f7 = f8;
                    mVar3 = mVar4;
                    z8 = z9;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    z8 = z6;
                    x1Var2 = x1VarA;
                    j8 = jN;
                    j9 = j7;
                    borderStroke2 = borderStroke;
                    f7 = f6;
                    mVar3 = mVar;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.t7
                        public final Object invoke(Object obj, Object obj2) {
                            return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 100663296;
            if ((i7 & 512) != 0) {
                if ((i6 & 805306368) == 0) {
                    if (mVarA.P(function2)) {
                        i20 = 536870912;
                    } else {
                        i20 = 268435456;
                    }
                    i13 |= i20;
                }
                if ((i13 & 306783379) != 306783378) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i13 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z9 = z6;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    } else {
                        if (i22 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z9 = z6;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                    }
                    float fH1111110 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                    e eVar1111112 = eVar2;
                    h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH1111110))}, v.e(-1766606150, true, new b(eVar1111112, x1Var3, j11, fH1111110, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                    if (w.P()) {
                        w.X();
                    }
                    j9 = j10;
                    eVar3 = eVar1111112;
                    x1Var2 = x1Var3;
                    j8 = j11;
                    borderStroke2 = borderStroke4;
                    f7 = f8;
                    mVar3 = mVar4;
                    z8 = z9;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    z8 = z6;
                    x1Var2 = x1VarA;
                    j8 = jN;
                    j9 = j7;
                    borderStroke2 = borderStroke;
                    f7 = f6;
                    mVar3 = mVar;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.t7
                        public final Object invoke(Object obj, Object obj2) {
                            return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 805306368;
            if ((i13 & 306783379) != 306783378) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i13 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i22 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if (i11 != 0) {
                        x1VarA = q1.a();
                    }
                    if ((i7 & 16) != 0) {
                        jN = z3.f10204a.a(mVarA, 6).n();
                        i13 &= -57345;
                    }
                    if ((i7 & 32) != 0) {
                        jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                        i13 &= -458753;
                    } else {
                        jD = j7;
                    }
                    if (i14 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if (i16 != 0) {
                        fH = x3.h.h(0);
                    } else {
                        fH = f6;
                    }
                    if (i18 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar;
                    }
                    borderStroke4 = borderStroke3;
                    f8 = fH;
                    z9 = z6;
                    x1Var3 = x1VarA;
                    j10 = jD;
                    j11 = jN;
                } else {
                    if (i22 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if (i11 != 0) {
                        x1VarA = q1.a();
                    }
                    if ((i7 & 16) != 0) {
                        jN = z3.f10204a.a(mVarA, 6).n();
                        i13 &= -57345;
                    }
                    if ((i7 & 32) != 0) {
                        jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                        i13 &= -458753;
                    } else {
                        jD = j7;
                    }
                    if (i14 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if (i16 != 0) {
                        fH = x3.h.h(0);
                    } else {
                        fH = f6;
                    }
                    if (i18 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar;
                    }
                    borderStroke4 = borderStroke3;
                    f8 = fH;
                    z9 = z6;
                    x1Var3 = x1VarA;
                    j10 = jD;
                    j11 = jN;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                }
                float fH1111111 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                e eVar1111113 = eVar2;
                h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH1111111))}, v.e(-1766606150, true, new b(eVar1111113, x1Var3, j11, fH1111111, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                if (w.P()) {
                    w.X();
                }
                j9 = j10;
                eVar3 = eVar1111113;
                x1Var2 = x1Var3;
                j8 = j11;
                borderStroke2 = borderStroke4;
                f7 = f8;
                mVar3 = mVar4;
                z8 = z9;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                z8 = z6;
                x1Var2 = x1VarA;
                j8 = jN;
                j9 = j7;
                borderStroke2 = borderStroke;
                f7 = f6;
                mVar3 = mVar;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.t7
                    public final Object invoke(Object obj, Object obj2) {
                        return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 12582912;
        i18 = i7 & 256;
        if (i18 != 0) {
            if ((i6 & 100663296) == 0) {
                if (mVarA.changed(mVar)) {
                    i19 = 67108864;
                } else {
                    i19 = 33554432;
                }
                i13 |= i19;
            }
            if ((i7 & 512) != 0) {
                if ((i6 & 805306368) == 0) {
                    if (mVarA.P(function2)) {
                        i20 = 536870912;
                    } else {
                        i20 = 268435456;
                    }
                    i13 |= i20;
                }
                if ((i13 & 306783379) != 306783378) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i13 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i22 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z9 = z6;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    } else {
                        if (i22 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if (i11 != 0) {
                            x1VarA = q1.a();
                        }
                        if ((i7 & 16) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i13 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                            i13 &= -458753;
                        } else {
                            jD = j7;
                        }
                        if (i14 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i16 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (i18 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        borderStroke4 = borderStroke3;
                        f8 = fH;
                        z9 = z6;
                        x1Var3 = x1VarA;
                        j10 = jD;
                        j11 = jN;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                    }
                    float fH1111112 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                    e eVar1111114 = eVar2;
                    h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH1111112))}, v.e(-1766606150, true, new b(eVar1111114, x1Var3, j11, fH1111112, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                    if (w.P()) {
                        w.X();
                    }
                    j9 = j10;
                    eVar3 = eVar1111114;
                    x1Var2 = x1Var3;
                    j8 = j11;
                    borderStroke2 = borderStroke4;
                    f7 = f8;
                    mVar3 = mVar4;
                    z8 = z9;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    z8 = z6;
                    x1Var2 = x1VarA;
                    j8 = jN;
                    j9 = j7;
                    borderStroke2 = borderStroke;
                    f7 = f6;
                    mVar3 = mVar;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.t7
                        public final Object invoke(Object obj, Object obj2) {
                            return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 805306368;
            if ((i13 & 306783379) != 306783378) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i13 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i22 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if (i11 != 0) {
                        x1VarA = q1.a();
                    }
                    if ((i7 & 16) != 0) {
                        jN = z3.f10204a.a(mVarA, 6).n();
                        i13 &= -57345;
                    }
                    if ((i7 & 32) != 0) {
                        jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                        i13 &= -458753;
                    } else {
                        jD = j7;
                    }
                    if (i14 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if (i16 != 0) {
                        fH = x3.h.h(0);
                    } else {
                        fH = f6;
                    }
                    if (i18 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar;
                    }
                    borderStroke4 = borderStroke3;
                    f8 = fH;
                    z9 = z6;
                    x1Var3 = x1VarA;
                    j10 = jD;
                    j11 = jN;
                } else {
                    if (i22 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if (i11 != 0) {
                        x1VarA = q1.a();
                    }
                    if ((i7 & 16) != 0) {
                        jN = z3.f10204a.a(mVarA, 6).n();
                        i13 &= -57345;
                    }
                    if ((i7 & 32) != 0) {
                        jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                        i13 &= -458753;
                    } else {
                        jD = j7;
                    }
                    if (i14 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if (i16 != 0) {
                        fH = x3.h.h(0);
                    } else {
                        fH = f6;
                    }
                    if (i18 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar;
                    }
                    borderStroke4 = borderStroke3;
                    f8 = fH;
                    z9 = z6;
                    x1Var3 = x1VarA;
                    j10 = jD;
                    j11 = jN;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                }
                float fH1111113 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                e eVar1111115 = eVar2;
                h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH1111113))}, v.e(-1766606150, true, new b(eVar1111115, x1Var3, j11, fH1111113, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                if (w.P()) {
                    w.X();
                }
                j9 = j10;
                eVar3 = eVar1111115;
                x1Var2 = x1Var3;
                j8 = j11;
                borderStroke2 = borderStroke4;
                f7 = f8;
                mVar3 = mVar4;
                z8 = z9;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                z8 = z6;
                x1Var2 = x1VarA;
                j8 = jN;
                j9 = j7;
                borderStroke2 = borderStroke;
                f7 = f6;
                mVar3 = mVar;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.t7
                    public final Object invoke(Object obj, Object obj2) {
                        return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 100663296;
        if ((i7 & 512) != 0) {
            if ((i6 & 805306368) == 0) {
                if (mVarA.P(function2)) {
                    i20 = 536870912;
                } else {
                    i20 = 268435456;
                }
                i13 |= i20;
            }
            if ((i13 & 306783379) != 306783378) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i13 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i22 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if (i11 != 0) {
                        x1VarA = q1.a();
                    }
                    if ((i7 & 16) != 0) {
                        jN = z3.f10204a.a(mVarA, 6).n();
                        i13 &= -57345;
                    }
                    if ((i7 & 32) != 0) {
                        jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                        i13 &= -458753;
                    } else {
                        jD = j7;
                    }
                    if (i14 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if (i16 != 0) {
                        fH = x3.h.h(0);
                    } else {
                        fH = f6;
                    }
                    if (i18 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar;
                    }
                    borderStroke4 = borderStroke3;
                    f8 = fH;
                    z9 = z6;
                    x1Var3 = x1VarA;
                    j10 = jD;
                    j11 = jN;
                } else {
                    if (i22 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if (i11 != 0) {
                        x1VarA = q1.a();
                    }
                    if ((i7 & 16) != 0) {
                        jN = z3.f10204a.a(mVarA, 6).n();
                        i13 &= -57345;
                    }
                    if ((i7 & 32) != 0) {
                        jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                        i13 &= -458753;
                    } else {
                        jD = j7;
                    }
                    if (i14 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if (i16 != 0) {
                        fH = x3.h.h(0);
                    } else {
                        fH = f6;
                    }
                    if (i18 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar;
                    }
                    borderStroke4 = borderStroke3;
                    f8 = fH;
                    z9 = z6;
                    x1Var3 = x1VarA;
                    j10 = jD;
                    j11 = jN;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
                }
                float fH1111114 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
                e eVar1111116 = eVar2;
                h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH1111114))}, v.e(-1766606150, true, new b(eVar1111116, x1Var3, j11, fH1111114, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
                if (w.P()) {
                    w.X();
                }
                j9 = j10;
                eVar3 = eVar1111116;
                x1Var2 = x1Var3;
                j8 = j11;
                borderStroke2 = borderStroke4;
                f7 = f8;
                mVar3 = mVar4;
                z8 = z9;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                z8 = z6;
                x1Var2 = x1VarA;
                j8 = jN;
                j9 = j7;
                borderStroke2 = borderStroke;
                f7 = f6;
                mVar3 = mVar;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.t7
                    public final Object invoke(Object obj, Object obj2) {
                        return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 805306368;
        if ((i13 & 306783379) != 306783378) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (mVarA.e(z7, i13 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i22 != 0) {
                    eVar2 = e.INSTANCE;
                }
                if (i9 != 0) {
                    z6 = true;
                }
                if (i11 != 0) {
                    x1VarA = q1.a();
                }
                if ((i7 & 16) != 0) {
                    jN = z3.f10204a.a(mVarA, 6).n();
                    i13 &= -57345;
                }
                if ((i7 & 32) != 0) {
                    jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                    i13 &= -458753;
                } else {
                    jD = j7;
                }
                if (i14 != 0) {
                    borderStroke3 = null;
                } else {
                    borderStroke3 = borderStroke;
                }
                if (i16 != 0) {
                    fH = x3.h.h(0);
                } else {
                    fH = f6;
                }
                if (i18 != 0) {
                    mVar4 = null;
                } else {
                    mVar4 = mVar;
                }
                borderStroke4 = borderStroke3;
                f8 = fH;
                z9 = z6;
                x1Var3 = x1VarA;
                j10 = jD;
                j11 = jN;
            } else {
                if (i22 != 0) {
                    eVar2 = e.INSTANCE;
                }
                if (i9 != 0) {
                    z6 = true;
                }
                if (i11 != 0) {
                    x1VarA = q1.a();
                }
                if ((i7 & 16) != 0) {
                    jN = z3.f10204a.a(mVarA, 6).n();
                    i13 &= -57345;
                }
                if ((i7 & 32) != 0) {
                    jD = n0.d(jN, mVarA, (i13 >> 12) & 14);
                    i13 &= -458753;
                } else {
                    jD = j7;
                }
                if (i14 != 0) {
                    borderStroke3 = null;
                } else {
                    borderStroke3 = borderStroke;
                }
                if (i16 != 0) {
                    fH = x3.h.h(0);
                } else {
                    fH = f6;
                }
                if (i18 != 0) {
                    mVar4 = null;
                } else {
                    mVar4 = mVar;
                }
                borderStroke4 = borderStroke3;
                f8 = fH;
                z9 = z6;
                x1Var3 = x1VarA;
                j10 = jD;
                j11 = jN;
            }
            mVarA.H();
            if (w.P()) {
                w.Y(2141308794, i13, -1, "androidx.compose.material.Surface (Surface.kt:207)");
            }
            float fH1111115 = x3.h.h(((x3.h) mVarA.l(n2.g())).getValue() + f8);
            e eVar1111117 = eVar2;
            h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(j10)), n2.g().d(x3.h.e(fH1111115))}, v.e(-1766606150, true, new b(eVar1111117, x1Var3, j11, fH1111115, borderStroke4, f8, mVar4, z9, function0, function2), mVarA, 54), mVarA, x2.f19849i | 48);
            if (w.P()) {
                w.X();
            }
            j9 = j10;
            eVar3 = eVar1111117;
            x1Var2 = x1Var3;
            j8 = j11;
            borderStroke2 = borderStroke4;
            f7 = f8;
            mVar3 = mVar4;
            z8 = z9;
        } else {
            mVarA.n();
            eVar3 = eVar2;
            z8 = z6;
            x1Var2 = x1VarA;
            j8 = jN;
            j9 = j7;
            borderStroke2 = borderStroke;
            f7 = f6;
            mVar3 = mVar;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: c1.t7
                public final Object invoke(Object obj, Object obj2) {
                    return v7.f(function0, eVar3, z8, x1Var2, j8, j9, borderStroke2, f7, mVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(e eVar, x1 x1Var, long j6, long j7, BorderStroke borderStroke, float f6, Function2 function2, int i6, int i7, m mVar, int i8) {
        c(eVar, x1Var, j6, j7, borderStroke, f6, function2, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(Function0 function0, e eVar, boolean z5, x1 x1Var, long j6, long j7, BorderStroke borderStroke, float f6, f0.m mVar, Function2 function2, int i6, int i7, m mVar2, int i8) {
        d(function0, eVar, z5, x1Var, j6, j7, borderStroke, f6, mVar, function2, mVar2, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e i(e eVar, x1 x1Var, long j6, BorderStroke borderStroke, float f6) {
        e eVarB = f2.m.b(eVar, f6, x1Var, false, 0L, 0L, 24, null);
        e eVarG = e.INSTANCE;
        if (borderStroke != null) {
            eVarG = androidx.compose.foundation.m.g(eVarG, borderStroke, x1Var);
        }
        return f2.e.a(androidx.compose.foundation.h.c(eVarB.then(eVarG), j6, x1Var), x1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long j(long j6, k2 k2Var, float f6, m mVar, int i6) {
        long jA;
        if (w.P()) {
            w.Y(1561611256, i6, -1, "androidx.compose.material.surfaceColorAtElevation (Surface.kt:479)");
        }
        if (!androidx.compose.ui.graphics.i0.s(j6, z3.f10204a.a(mVar, 6).n()) || k2Var == null) {
            mVar.s(-1124526507);
            mVar.q();
            jA = j6;
        } else {
            mVar.s(-1124594614);
            jA = k2Var.a(j6, f6, mVar, (i6 & 14) | ((i6 >> 3) & 112) | ((i6 << 3) & 896));
            mVar.q();
        }
        if (w.P()) {
            w.X();
        }
        return jA;
    }
}
