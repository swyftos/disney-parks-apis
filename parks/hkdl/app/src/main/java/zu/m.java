package zu;

import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import b1.y5;
import g3.z2;
import k1.d3;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lzu/n;", "model", "", "f", "(Lzu/n;Landroidx/compose/runtime/Composer;I)V", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLocationBanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocationBanner.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationBannerKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,161:1\n70#2:162\n66#2,10:163\n77#2:313\n80#3,6:173\n87#3,3:188\n90#3,2:197\n80#3,6:210\n87#3,3:225\n90#3,2:234\n80#3,6:248\n87#3,3:263\n90#3,2:272\n94#3:296\n94#3:301\n94#3:312\n391#4,9:179\n400#4:199\n391#4,9:216\n400#4:236\n391#4,9:254\n400#4:274\n401#4,2:294\n401#4,2:299\n401#4,2:310\n4360#5,6:191\n4360#5,6:228\n4360#5,6:266\n87#6:200\n84#6,9:201\n87#6:238\n84#6,9:239\n94#6:297\n94#6:302\n113#7:237\n113#7:281\n113#7:298\n113#7:303\n1282#8,6:275\n1282#8,6:282\n1282#8,6:288\n1282#8,6:304\n*S KotlinDebug\n*F\n+ 1 LocationBanner.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationBannerKt\n*L\n61#1:162\n61#1:163,10\n61#1:313\n61#1:173,6\n61#1:188,3\n61#1:197,2\n62#1:210,6\n62#1:225,3\n62#1:234,2\n67#1:248,6\n67#1:263,3\n67#1:272,2\n67#1:296\n62#1:301\n61#1:312\n61#1:179,9\n61#1:199\n62#1:216,9\n62#1:236\n67#1:254,9\n67#1:274\n67#1:294,2\n62#1:299,2\n61#1:310,2\n61#1:191,6\n62#1:228,6\n67#1:266,6\n62#1:200\n62#1:201,9\n67#1:238\n67#1:239,9\n67#1:297\n62#1:302\n78#1:237\n92#1:281\n117#1:298\n125#1:303\n82#1:275,6\n94#1:282,6\n105#1:288,6\n126#1:304,6\n*E\n"})
public final class m {
    public static final void f(final LocationBannerModel locationBannerModel, Composer composer, final int i) {
        int i2;
        final LocationBannerModel locationBannerModel2;
        final LocationBannerModel locationBannerModel3;
        int i3;
        Intrinsics.checkNotNullParameter(locationBannerModel, "model");
        Composer composerD = composer.D(-20106718);
        if ((i & 6) == 0) {
            i2 = i | (composerD.changed(locationBannerModel) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-20106718, i2, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationBanner (LocationBanner.kt:59)");
            }
            Modifier.a aVar = Modifier.a;
            y1.e.a aVar2 = y1.e.a;
            u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(aVar2.o(), false);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, aVar);
            w2.g.a aVar3 = w2.g.y0;
            Function0 function0A = aVar3.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarI, aVar3.e());
            q3.b(composerA, c0VarI, aVar3.g());
            Function2 function2B = aVar3.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar3.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
            Modifier modifierK = vVar.k(aVar, aVar2.m());
            androidx.compose.ui.graphics.i0.a aVar4 = androidx.compose.ui.graphics.i0.b;
            Modifier modifierD = androidx.compose.foundation.h.d(modifierK, aVar4.j(), (x1) null, 2, (Object) null);
            androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
            u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(iVar.k(), aVar2.k(), composerD, 0);
            int iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierD);
            Function0 function0A2 = aVar3.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            Composer composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarA, aVar3.e());
            q3.b(composerA2, c0VarI2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar3.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            Modifier modifierO = o2.o(g3.h(androidx.compose.foundation.h.b(aVar, androidx.compose.ui.graphics.a0.a.b(androidx.compose.ui.graphics.a0.b, CollectionsKt.listOf(new androidx.compose.ui.graphics.i0[]{androidx.compose.ui.graphics.i0.l(k3.a.n()), androidx.compose.ui.graphics.i0.l(k3.a.o())}), 0.0f, 0.0f, 0, 14, (Object) null), (x1) null, 0.0f, 6, (Object) null), 0.0f, 1, (Object) null), u3.h.h(16), u3.h.h(28));
            u2.d0 d0VarA2 = androidx.compose.foundation.layout.b0.a(iVar.k(), aVar2.g(), composerD, 48);
            int iHashCode3 = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI3 = composerD.i();
            Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierO);
            Function0 function0A3 = aVar3.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A3);
            } else {
                composerD.j();
            }
            Composer composerA3 = q3.a(composerD);
            q3.b(composerA3, d0VarA2, aVar3.e());
            q3.b(composerA3, c0VarI3, aVar3.g());
            Function2 function2B3 = aVar3.b();
            if (composerA3.C() || !Intrinsics.areEqual(composerA3.O(), Integer.valueOf(iHashCode3))) {
                composerA3.I(Integer.valueOf(iHashCode3));
                composerA3.e(Integer.valueOf(iHashCode3), function2B3);
            }
            q3.b(composerA3, modifierE3, aVar3.f());
            int i4 = i2 & 14;
            boolean z = i4 == 4;
            Object objO = composerD.O();
            if (z || objO == Composer.a.a()) {
                objO = new Function1() { // from class: zu.h
                    public final Object invoke(Object obj) {
                        return m.g(locationBannerModel, (d3.f0) obj);
                    }
                };
                composerD.I(objO);
            }
            y5.l(locationBannerModel.getTitle(), d3.u.c(aVar, (Function1) objO), 0L, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, new z2(aVar4.j(), u3.w.f(20), (k3.d0) null, (k3.y) null, (k3.z) null, k3.l.c(), (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777180, (DefaultConstructorMarker) null), composerD, 0, 0, 65532);
            j3.a(g3.i(aVar, u3.h.h(4)), composerD, 6);
            boolean z2 = i4 == 4;
            Object objO2 = composerD.O();
            if (z2 || objO2 == Composer.a.a()) {
                locationBannerModel3 = locationBannerModel;
                objO2 = new Function1() { // from class: zu.i
                    public final Object invoke(Object obj) {
                        return m.h(locationBannerModel3, (d3.f0) obj);
                    }
                };
                composerD.I(objO2);
            } else {
                locationBannerModel3 = locationBannerModel;
            }
            y5.l(locationBannerModel3.getSubtitle(), d3.u.c(aVar, (Function1) objO2), 0L, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, new z2(aVar4.j(), u3.w.f(12), (k3.d0) null, (k3.y) null, (k3.z) null, k3.l.e(), (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777180, (DefaultConstructorMarker) null), composerD, 0, 0, 65532);
            composerD = composerD;
            String mealPeriodName = locationBannerModel.getMealPeriodName();
            if (mealPeriodName == null) {
                composerD.v(654760564);
                composerD.t();
                locationBannerModel2 = locationBannerModel;
            } else {
                composerD.v(654760565);
                boolean z3 = i4 == 4;
                Object objO3 = composerD.O();
                if (z3 || objO3 == Composer.a.a()) {
                    locationBannerModel2 = locationBannerModel;
                    objO3 = new Function1() { // from class: zu.j
                        public final Object invoke(Object obj) {
                            return m.i(locationBannerModel2, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    locationBannerModel2 = locationBannerModel;
                }
                y5.l(mealPeriodName, d3.u.c(aVar, (Function1) objO3), 0L, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, new z2(aVar4.j(), u3.w.f(12), (k3.d0) null, (k3.y) null, (k3.z) null, k3.l.e(), (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777180, (DefaultConstructorMarker) null), composerD, 0, 0, 65532);
                composerD = composerD;
                Unit unit = Unit.INSTANCE;
                composerD.t();
            }
            composerD.l();
            if (locationBannerModel2.getWithClockIcon()) {
                composerD.v(1620076819);
                i3 = 20;
                j3.a(g3.i(aVar, u3.h.h(20)), composerD, 6);
            } else {
                i3 = 20;
                composerD.v(1615488540);
            }
            composerD.t();
            composerD.l();
            if (locationBannerModel2.getWithClockIcon()) {
                composerD.v(-451047286);
                Modifier modifierN = o2.n(androidx.compose.foundation.h.c(vVar.k(aVar, aVar2.b()), aVar4.j(), n0.h.g()), u3.h.h(8));
                Object objO4 = composerD.O();
                if (objO4 == Composer.a.a()) {
                    objO4 = new Function1() { // from class: zu.k
                        public final Object invoke(Object obj) {
                            return m.j((d3.f0) obj);
                        }
                    };
                    composerD.I(objO4);
                }
                Composer composer2 = composerD;
                y5.l(b3.h.a(pu.f.icon_time, composerD, 0), d3.u.c(modifierN, (Function1) objO4), 0L, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, z2.c(k3.z2.a(), k3.a.m(), u3.w.f(i3), (k3.d0) null, (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777212, (Object) null), composer2, 0, 0, 65532);
                composerD = composer2;
            } else {
                composerD.v(-455777018);
            }
            composerD.t();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            locationBannerModel2 = locationBannerModel;
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: zu.l
                public final Object invoke(Object obj, Object obj2) {
                    return m.k(locationBannerModel2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(LocationBannerModel locationBannerModel, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$clearAndSetSemantics");
        String title = locationBannerModel.getAccessibility().getTitle();
        if (title == null) {
            title = locationBannerModel.getTitle();
        }
        d3.d0.d0(f0Var, title);
        d3.d0.s(f0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(LocationBannerModel locationBannerModel, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$clearAndSetSemantics");
        String subtitle = locationBannerModel.getAccessibility().getSubtitle();
        if (subtitle == null) {
            subtitle = locationBannerModel.getSubtitle();
        }
        d3.d0.d0(f0Var, subtitle);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(LocationBannerModel locationBannerModel, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$clearAndSetSemantics");
        String mealPeriodName = locationBannerModel.getAccessibility().getMealPeriodName();
        if (mealPeriodName == null) {
            mealPeriodName = locationBannerModel.getMealPeriodName();
        }
        d3.d0.d0(f0Var, mealPeriodName);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(LocationBannerModel locationBannerModel, int i, Composer composer, int i2) {
        f(locationBannerModel, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
