package p005g1;

import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.x3;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import g2.f;
import g3.TextStyle;
import h1.k1;
import j1.a0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p004d3.f0;
import p004d3.u;
import p008k1.c0;
import p008k1.d3;
import p008k1.g;
import p008k1.k2;
import p008k1.n3;
import p008k1.q3;
import p010y.t;
import q2.j0;
import q2.t0;
import s1.v;
import u2.d0;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0017¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\n²\u0006\f\u0010\t\u001a\u00020\b8\nX\u008a\u0084\u0002"}, d2 = {"Lg1/r5;", "Lg1/pc;", "<init>", "()V", "Lg1/qc;", "", "a", "(Lg1/qc;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/graphics/i0;", "targetColor", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/DefaultSingleRowTopAppBarOverride\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,3517:1\n97#2:3518\n166#2:3519\n139#3:3520\n1282#4,6:3521\n1282#4,6:3527\n1282#4,6:3533\n1282#4,6:3539\n1282#4,6:3545\n1282#4,6:3551\n1282#4,6:3594\n1282#4,6:3600\n70#5:3557\n67#5,9:3558\n77#5:3609\n79#6,6:3567\n86#6,3:3582\n89#6,2:3591\n93#6:3608\n347#7,9:3573\n356#7:3593\n357#7,2:3606\n4206#8,6:3585\n85#9:3610\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/DefaultSingleRowTopAppBarOverride\n*L\n2512#1:3518\n2512#1:3519\n2512#1:3520\n2521#1:3521,6\n2551#1:3527,6\n2554#1:3533,6\n2575#1:3539,6\n2581#1:3545,6\n2582#1:3551,6\n2590#1:3594,6\n2599#1:3600,6\n2571#1:3557\n2571#1:3558,9\n2571#1:3609\n2571#1:3567,6\n2571#1:3582,3\n2571#1:3591,2\n2571#1:3608\n2571#1:3573,9\n2571#1:3593\n2571#1:3606,2\n2571#1:3585,6\n2521#1:3610\n*E\n"})
public final class r5 implements pc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r5 f14644a = new r5();

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f14645a = new a();

        a() {
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(j0 j0Var, Continuation<? super Unit> continuation) {
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/DefaultSingleRowTopAppBarOverride$SingleRowTopAppBar$actionsRow$1\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,3517:1\n99#2:3518\n95#2,10:3519\n106#2:3559\n79#3,6:3529\n86#3,3:3544\n89#3,2:3553\n93#3:3558\n347#4,9:3535\n356#4,3:3555\n4206#5,6:3547\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/DefaultSingleRowTopAppBarOverride$SingleRowTopAppBar$actionsRow$1\n*L\n2538#1:3518\n2538#1:3519,10\n2538#1:3559\n2538#1:3529,6\n2538#1:3544,3\n2538#1:3553,2\n2538#1:3558\n2538#1:3535,9\n2538#1:3555,3\n2538#1:3547,6\n*E\n"})
    static final class b implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ qc f14646a;

        b(qc qcVar) {
            this.f14646a = qcVar;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(-1658896622, i6, -1, "androidx.compose.material3.DefaultSingleRowTopAppBarOverride.SingleRowTopAppBar.<anonymous> (AppBar.kt:2537)");
            }
            i.e eVarF = i.f3440a.f();
            e.c cVarI = e.INSTANCE.i();
            Function3<e3, Composer, Integer, Unit> function3A = this.f14646a.a();
            Modifier.Companion companion = Modifier.INSTANCE;
            d0 d0VarB = b3.b(eVarF, cVarI, composer, 54);
            int iA = g.a(composer, 0);
            c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, companion);
            w2.g.Companion companion2 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion2.a();
            if (composer.E() == null) {
                g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarB, companion2.e());
            q3.b(composerA, c0VarI, companion2.g());
            Function2<w2.g, Integer, Unit> function2B = companion2.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion2.f());
            function3A.invoke(f3.f3382a, composer, 6);
            composer.l();
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function0<i0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ qc f14647a;

        c(qc qcVar) {
            this.f14647a = qcVar;
        }

        public final long a() {
            this.f14647a.f();
            return this.f14647a.getColors().a(0.0f > 0.01f ? 1.0f : 0.0f);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            return i0.l(a());
        }
    }

    private r5() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float g(qc qcVar) {
        qcVar.f();
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float h() {
        return 1.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(r5 r5Var, qc qcVar, int i6, Composer composer, int i7) {
        r5Var.a(qcVar, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    private static final long j(n3<i0> n3Var) {
        return n3Var.getValue().getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(n3 n3Var, f fVar) {
        long value = ((i0) n3Var.getValue()).getValue();
        if (!i0.r(value, i0.INSTANCE.i())) {
            f.L1(fVar, value, 0L, 0L, 0.0f, null, null, 0, 126, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(f0 f0Var) {
        p004d3.d0.B0(f0Var, true);
        return Unit.INSTANCE;
    }

    @Override // p005g1.pc
    public void a(final qc qcVar, Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(2137486921);
        if ((i6 & 6) == 0) {
            i7 = (composerD.changed(qcVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if (composerD.g((i7 & 3) != 2, i7 & 1)) {
            if (d.P()) {
                d.Y(2137486921, i7, -1, "androidx.compose.material3.DefaultSingleRowTopAppBarOverride.SingleRowTopAppBar (AppBar.kt:2510)");
            }
            if (Float.isNaN(qcVar.getExpandedHeight()) || (Float.floatToRawIntBits(qcVar.getExpandedHeight()) & Integer.MAX_VALUE) >= 2139095040) {
                throw new IllegalArgumentException("The expandedHeight is expected to be specified and finite");
            }
            qh colors = qcVar.getColors();
            qcVar.f();
            boolean zChanged = composerD.changed(colors) | composerD.changed(null);
            Object objO = composerD.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = androidx.compose.runtime.d0.e(new c(qcVar));
                composerD.I(objO);
            }
            final n3<i0> n3VarB = t.b(j((n3) objO), n9.b(a0.DefaultEffects, composerD, 6), null, null, composerD, 0, 12);
            s1.b bVarE = v.e(-1658896622, true, new b(qcVar), composerD, 54);
            qcVar.f();
            composerD.v(690108113);
            composerD.t();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierThen = qcVar.getModifier().then(companion);
            boolean zChanged2 = composerD.changed(n3VarB);
            Object objO2 = composerD.O();
            if (zChanged2 || objO2 == Composer.INSTANCE.a()) {
                objO2 = new Function1() { // from class: g1.m5
                    public final Object invoke(Object obj) {
                        return r5.k(n3VarB, (f) obj);
                    }
                };
                composerD.I(objO2);
            }
            Modifier modifierB = androidx.compose.ui.draw.b.b(modifierThen, (Function1) objO2);
            Object objO3 = composerD.O();
            Composer.Companion companion2 = Composer.INSTANCE;
            if (objO3 == companion2.a()) {
                objO3 = new Function1() { // from class: g1.n5
                    public final Object invoke(Object obj) {
                        return r5.l((f0) obj);
                    }
                };
                composerD.I(objO3);
            }
            Modifier modifierF = u.f(modifierB, false, (Function1) objO3, 1, null);
            Unit unit = Unit.INSTANCE;
            Object objO4 = composerD.O();
            if (objO4 == companion2.a()) {
                objO4 = a.f14645a;
                composerD.I(objO4);
            }
            Modifier modifierC = t0.c(modifierF, unit, (PointerInputEventHandler) objO4);
            d0 d0VarI = p.i(e.INSTANCE.o(), false);
            int iA = g.a(composerD, 0);
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierC);
            w2.g.Companion companion3 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion3.a();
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
            q3.b(composerA, d0VarI, companion3.e());
            q3.b(composerA, c0VarI, companion3.g());
            Function2<w2.g, Integer, Unit> function2B = companion3.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion3.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.f3649a;
            Modifier modifierB2 = c2.e.b(x3.g(companion, qcVar.getWindowInsets()));
            qcVar.f();
            Modifier modifierZ = C0340z.z(modifierB2, null);
            boolean z6 = (i7 & 14) == 4;
            Object objO5 = composerD.O();
            if (z6 || objO5 == companion2.a()) {
                objO5 = new k1() { // from class: g1.o5
                    @Override // h1.k1
                    public final float invoke() {
                        return r5.g(qcVar);
                    }
                };
                composerD.I(objO5);
            }
            k1 k1Var = (k1) objO5;
            long navigationIconContentColor = qcVar.getColors().getNavigationIconContentColor();
            long titleContentColor = qcVar.getColors().getTitleContentColor();
            long actionIconContentColor = qcVar.getColors().getActionIconContentColor();
            long subtitleContentColor = qcVar.getColors().getSubtitleContentColor();
            Function2<Composer, Integer, Unit> function2I = qcVar.i();
            TextStyle titleTextStyle = qcVar.getTitleTextStyle();
            Function2<Composer, Integer, Unit> function2G = qcVar.g();
            TextStyle subtitleTextStyle = qcVar.getSubtitleTextStyle();
            i.f fVarE = i.f3440a.e();
            e.b titleHorizontalAlignment = qcVar.getTitleHorizontalAlignment();
            Function2<Composer, Integer, Unit> function2E = qcVar.e();
            float expandedHeight = qcVar.getExpandedHeight();
            Object objO6 = composerD.O();
            if (objO6 == companion2.a()) {
                objO6 = new Function0() { // from class: g1.p5
                    public final Object invoke() {
                        return Float.valueOf(r5.h());
                    }
                };
                composerD.I(objO6);
            }
            C0340z.p(modifierZ, k1Var, navigationIconContentColor, titleContentColor, subtitleContentColor, actionIconContentColor, function2I, titleTextStyle, function2G, subtitleTextStyle, (Function0) objO6, fVarE, titleHorizontalAlignment, 0, false, function2E, bVarE, expandedHeight, composerD, 0, 1600566);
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
            d3VarF.a(new Function2() { // from class: g1.q5
                public final Object invoke(Object obj, Object obj2) {
                    return r5.i(this.f14533a, qcVar, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
