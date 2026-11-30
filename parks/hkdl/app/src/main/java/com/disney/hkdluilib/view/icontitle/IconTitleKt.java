package com.disney.hkdluilib.view.icontitle;

import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.j3;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import b3.a;
import com.disney.hkdluilib.view.icontitle.IconTitleKt;
import d3.f0;
import d3.u;
import g1.af;
import g1.k7;
import g3.z2;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.q3;
import k3.k;
import k3.m;
import k3.s;
import k3.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;
import r3.j;
import u2.d0;
import u3.h;
import u3.w;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"IconTitle", "", "modifier", "Landroidx/compose/ui/Modifier;", "iconTitleDisplayModel", "Lcom/disney/hkdluilib/view/icontitle/IconTitleDisplayModel;", "(Landroidx/compose/ui/Modifier;Lcom/disney/hkdluilib/view/icontitle/IconTitleDisplayModel;Landroidx/compose/runtime/Composer;I)V", "hkdl-ui-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIconTitle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IconTitle.kt\ncom/disney/hkdluilib/view/icontitle/IconTitleKt\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,59:1\n99#2:60\n96#2,9:61\n106#2:114\n80#3,6:70\n87#3,3:85\n90#3,2:94\n94#3:113\n391#4,9:76\n400#4:96\n401#4,2:111\n4360#5,6:88\n113#6:97\n113#6:104\n1282#7,6:98\n1282#7,6:105\n*S KotlinDebug\n*F\n+ 1 IconTitle.kt\ncom/disney/hkdluilib/view/icontitle/IconTitleKt\n*L\n29#1:60\n29#1:61,9\n29#1:114\n29#1:70,6\n29#1:85,3\n29#1:94,2\n29#1:113\n29#1:76,9\n29#1:96\n29#1:111,2\n29#1:88,6\n38#1:97\n44#1:104\n39#1:98,6\n47#1:105,6\n*E\n"})
public final class IconTitleKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    public static final void IconTitle(final Modifier modifier, final IconTitleDisplayModel iconTitleDisplayModel, Composer composer, final int i) {
        int i2;
        ?? r3;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(iconTitleDisplayModel, "iconTitleDisplayModel");
        Composer composerD = composer.D(1934596442);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.changed(iconTitleDisplayModel) ? 32 : 16;
        }
        int i3 = i2;
        if (composerD.g((i3 & 19) != 18, i3 & 1)) {
            if (d.P()) {
                d.Y(1934596442, i3, -1, "com.disney.hkdluilib.view.icontitle.IconTitle (IconTitle.kt:27)");
            }
            d0 d0VarB = b3.b(i.a.j(), e.a.i(), composerD, 48);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = c.e(composerD, modifier);
            w2.g.a aVar = w2.g.y0;
            Function0 function0A = aVar.a();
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
            q3.b(composerA, d0VarB, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2 function2B = aVar.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar.f());
            f3 f3Var = f3.a;
            if (iconTitleDisplayModel.getIconResId() == null) {
                composerD.v(318728997);
                composerD.t();
                r3 = 0;
            } else {
                composerD.v(318728998);
                i2.d dVarC = b3.d.c(iconTitleDisplayModel.getIconResId().intValue(), composerD, 0);
                long jA = a.a(iconTitleDisplayModel.getIconColorResId(), composerD, 0);
                Modifier modifierR = g3.r(Modifier.a, h.h(24));
                boolean z = (i3 & 112) == 32;
                Object objO = composerD.O();
                if (z || objO == Composer.a.a()) {
                    objO = new Function1() { // from class: bm.a
                        public final Object invoke(Object obj) {
                            return IconTitleKt.IconTitle$lambda$0$0$0$0(iconTitleDisplayModel, (f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                r3 = 0;
                k7.d(dVarC, (String) null, u.f(modifierR, false, (Function1) objO, 1, (Object) null), jA, composerD, 48, 0);
                composerD.t();
            }
            Modifier.a aVar2 = Modifier.a;
            j3.a(g3.w(aVar2, h.h(16)), composerD, 6);
            ?? r6 = (i3 & 112) == 32 ? 1 : r3;
            Object objO2 = composerD.O();
            if (r6 != 0 || objO2 == Composer.a.a()) {
                objO2 = new Function1() { // from class: bm.b
                    public final Object invoke(Object obj) {
                        return IconTitleKt.IconTitle$lambda$0$1$0(iconTitleDisplayModel, (f0) obj);
                    }
                };
                composerD.I(objO2);
            }
            Modifier modifierF = u.f(aVar2, (boolean) r3, (Function1) objO2, 1, (Object) null);
            String title = iconTitleDisplayModel.getTitle();
            int iF = j.b.f();
            long jA2 = a.a(iconTitleDisplayModel.getTitleColorRes(), composerD, (int) r3);
            k[] kVarArr = new k[1];
            kVarArr[r3] = s.b(iconTitleDisplayModel.getTitleFontFamily(), (k3.d0) null, 0, 0, 14, (Object) null);
            af.g(title, modifierF, jA2, (i3) null, w.f(20), (y) null, k3.d0.b.c(), m.b(kVarArr), 0L, (r3.k) null, j.h(iF), w.f(30), 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1597440, 48, 258856);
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
            d3VarF.a(new Function2() { // from class: bm.c
                public final Object invoke(Object obj, Object obj2) {
                    return IconTitleKt.IconTitle$lambda$1(modifier, iconTitleDisplayModel, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconTitle$lambda$0$0$0$0(IconTitleDisplayModel iconTitleDisplayModel, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        String iconContentDescription = iconTitleDisplayModel.getIconContentDescription();
        if (iconContentDescription == null) {
            iconContentDescription = "";
        }
        d3.d0.d0(f0Var, iconContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconTitle$lambda$0$1$0(IconTitleDisplayModel iconTitleDisplayModel, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        String titleContentDescription = iconTitleDisplayModel.getTitleContentDescription();
        if (titleContentDescription == null) {
            titleContentDescription = "";
        }
        d3.d0.d0(f0Var, titleContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconTitle$lambda$1(Modifier modifier, IconTitleDisplayModel iconTitleDisplayModel, int i, Composer composer, int i2) {
        IconTitle(modifier, iconTitleDisplayModel, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
