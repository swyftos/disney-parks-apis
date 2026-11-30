package vu;

import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.e0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.v2;
import b1.y5;
import d3.u;
import g3.i0;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.q3;
import k3.l;
import k3.y;
import k3.z;
import k3.z2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import r3.j;
import r3.k;
import r3.q;
import r3.s;
import u2.d0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lvu/e;", "model", "", "d", "(Landroidx/compose/ui/Modifier;Lvu/e;Landroidx/compose/runtime/Composer;II)V", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nErrorScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ErrorScreen.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/error/ErrorScreenKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,163:1\n113#2:164\n113#2:204\n113#2:248\n113#2:253\n113#2:254\n113#2:255\n113#2:256\n87#3,6:165\n87#3:211\n84#3,9:212\n94#3:252\n94#3:260\n80#4,6:171\n87#4,3:186\n90#4,2:195\n80#4,6:221\n87#4,3:236\n90#4,2:245\n94#4:251\n94#4:259\n391#5,9:177\n400#5:197\n391#5,9:227\n400#5:247\n401#5,2:249\n401#5,2:257\n4360#6,6:189\n4360#6,6:239\n1282#7,6:198\n1282#7,6:205\n1282#7,6:261\n1282#7,6:267\n*S KotlinDebug\n*F\n+ 1 ErrorScreen.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/error/ErrorScreenKt\n*L\n48#1:164\n64#1:204\n77#1:248\n95#1:253\n99#1:254\n102#1:255\n107#1:256\n43#1:165,6\n65#1:211\n65#1:212,9\n65#1:252\n43#1:260\n43#1:171,6\n43#1:186,3\n43#1:195,2\n65#1:221,6\n65#1:236,3\n65#1:245,2\n65#1:251\n43#1:259\n43#1:177,9\n43#1:197\n65#1:227,9\n65#1:247\n65#1:249,2\n43#1:257,2\n43#1:189,6\n65#1:239,6\n58#1:198,6\n67#1:205,6\n141#1:261,6\n159#1:267,6\n*E\n"})
public final class d {
    public static final void d(Modifier modifier, final ErrorScreenModel errorScreenModel, Composer composer, final int i, final int i2) {
        final Modifier modifier2;
        int i3;
        Composer composer2;
        Intrinsics.checkNotNullParameter(errorScreenModel, "model");
        Composer composerD = composer.D(-1713929559);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = i | (composerD.changed(modifier2) ? 4 : 2);
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.changed(errorScreenModel) ? 32 : 16;
        }
        if (composerD.g((i3 & 19) != 18, i3 & 1)) {
            Modifier modifier3 = i4 != 0 ? Modifier.a : modifier2;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1713929559, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.error.ErrorScreen (ErrorScreen.kt:41)");
            }
            float f = 16;
            Modifier modifierR = o2.r(g3.f(h.d(v2.a(modifier3, "error_screen_container"), errorScreenModel.getBackgroundColor(), (x1) null, 2, (Object) null), 0.0f, 1, (Object) null), u3.h.h(f), 0.0f, u3.h.h(f), 0.0f, 10, (Object) null);
            i iVar = i.a;
            i.f fVarE = iVar.e();
            y1.e.a aVar = y1.e.a;
            d0 d0VarA = b0.a(fVarE, aVar.g(), composerD, 54);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierR);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarA, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            f0 f0Var = f0.a;
            if (errorScreenModel.getCtaText() == null || !errorScreenModel.getCtaIsPrimary()) {
                composerD.v(-137025501);
            } else {
                composerD.v(-134868955);
                j3.a(e0.c(f0Var, Modifier.a, 1.0f, false, 2, (Object) null), composerD, 0);
            }
            composerD.t();
            Modifier.a aVar3 = Modifier.a;
            Modifier modifierA = v2.a(aVar3, "error_screen_icon");
            Object objO = composerD.O();
            Composer.a aVar4 = Composer.a;
            if (objO == aVar4.a()) {
                objO = new Function1() { // from class: vu.a
                    public final Object invoke(Object obj) {
                        return d.e((d3.f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierC = u.c(modifierA, (Function1) objO);
            int peptasiaCode = errorScreenModel.getPeptasiaCode();
            if (peptasiaCode < 0 || peptasiaCode > 65535) {
                throw new IllegalArgumentException("Invalid Char code: " + peptasiaCode);
            }
            Modifier modifier4 = modifier3;
            y5.l(String.valueOf((char) peptasiaCode), modifierC, errorScreenModel.getPeptasiaColor(), errorScreenModel.getPeptasiaSize(), (y) null, (k3.d0) null, (l) null, 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, z2.a(), composerD, 0, 1572864, 65520);
            j3.a(g3.r(aVar3, u3.h.h(f)), composerD, 6);
            y1.e.b bVarG = aVar.g();
            Object objO2 = composerD.O();
            if (objO2 == aVar4.a()) {
                objO2 = new Function1() { // from class: vu.b
                    public final Object invoke(Object obj) {
                        return d.f((d3.f0) obj);
                    }
                };
                composerD.I(objO2);
            }
            Modifier modifierE2 = u.e(aVar3, true, (Function1) objO2);
            d0 d0VarA2 = b0.a(iVar.k(), bVarG, composerD, 48);
            int iHashCode2 = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI2 = composerD.i();
            Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierE2);
            Function0 function0A2 = aVar2.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            Composer composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarA2, aVar2.e());
            q3.b(composerA2, c0VarI2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE3, aVar2.f());
            String title = errorScreenModel.getTitle();
            if (title == null) {
                composerD.v(-631201460);
                composerD.t();
                composer2 = composerD;
            } else {
                composerD.v(-631201459);
                composer2 = composerD;
                y5.l(title, o2.r(v2.a(aVar3, "error_screen_title"), 0.0f, 0.0f, 0.0f, u3.h.h(f), 7, (Object) null), errorScreenModel.getTitleColor(), 0L, (y) null, (k3.d0) null, (l) null, 0L, (k) null, j.h(j.b.a()), 0L, 0, false, 0, 0, (Function1) null, g3.z2.c(z2.d(), 0L, errorScreenModel.getTitleSize(), (k3.d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (k) null, (v1) null, (g2.g) null, 0, 0, 0L, (s) null, (i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777213, (Object) null), composer2, 48, 0, 65016);
                Unit unit = Unit.INSTANCE;
                composer2.t();
            }
            y5.l(errorScreenModel.getCopy(), v2.a(aVar3, "error_screen_copy"), errorScreenModel.getCopyColor(), 0L, (y) null, (k3.d0) null, (l) null, 0L, (k) null, j.h(j.b.a()), 0L, 0, false, 0, 0, (Function1) null, g3.z2.c(z2.f(), 0L, errorScreenModel.getCopySize(), (k3.d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (k) null, (v1) null, (g2.g) null, 0, 0, 0L, (s) null, (i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777213, (Object) null), composer2, 48, 0, 65016);
            composerD = composer2;
            composerD.l();
            if (errorScreenModel.getCtaText() == null || errorScreenModel.g() == null) {
                composerD.v(-137025501);
            } else {
                composerD.v(-133444257);
                if (errorScreenModel.getCtaIsPrimary()) {
                    composerD.v(-133421224);
                    j3.a(e0.c(f0Var, aVar3, 1.0f, false, 2, (Object) null), composerD, 0);
                    uu.h.c(g3.i(g3.h(v2.a(aVar3, "error_screen_cta_button"), 0.0f, 1, (Object) null), u3.h.h(44)), null, errorScreenModel.getCtaText(), 0L, errorScreenModel.g(), false, false, null, composerD, 6, 234);
                    composerD = composerD;
                    j3.a(g3.i(aVar3, u3.h.h(20)), composerD, 6);
                    composerD.t();
                } else {
                    composerD.v(-132950613);
                    j3.a(g3.k(aVar3, u3.h.h(24), 0.0f, 2, (Object) null), composerD, 6);
                    uu.k.c(g3.i(g3.h(v2.a(aVar3, "error_screen_cta_button"), 0.0f, 1, (Object) null), u3.h.h(44)), null, errorScreenModel.getCtaText(), 0L, errorScreenModel.g(), false, false, composerD, 6, 106);
                    composerD.t();
                }
            }
            composerD.t();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier2 = modifier4;
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: vu.c
                public final Object invoke(Object obj, Object obj2) {
                    return d.g(modifier2, errorScreenModel, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(Modifier modifier, ErrorScreenModel errorScreenModel, int i, int i2, Composer composer, int i3) {
        d(modifier, errorScreenModel, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
