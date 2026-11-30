package pl;

import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.couchbase.lite.internal.core.C4Constants;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import g1.af;
import g3.z2;
import jl.NotificationDisplayModel;
import k1.d3;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a-\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ljl/e;", "notificationDisplayModel", "Lkotlin/Function0;", C4Constants.LogDomain.DEFAULT, "onClickButton", "g", "(Landroidx/compose/ui/Modifier;Ljl/e;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "hkdl-fulfillment_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nNotificationSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationSection.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencedetail/NotificationSectionKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,123:1\n1282#2,6:124\n1282#2,6:238\n1282#2,6:247\n1282#2,6:253\n1282#2,6:259\n1282#2,6:313\n1282#2,6:327\n87#3:130\n84#3,9:131\n87#3:201\n84#3,9:202\n94#3:310\n94#3:326\n80#4,6:140\n87#4,3:155\n90#4,2:164\n80#4,6:174\n87#4,3:189\n90#4,2:198\n80#4,6:211\n87#4,3:226\n90#4,2:235\n80#4,6:275\n87#4,3:290\n90#4,2:299\n94#4:305\n94#4:309\n94#4:321\n94#4:325\n391#5,9:146\n400#5:166\n391#5,9:180\n400#5:200\n391#5,9:217\n400#5:237\n391#5,9:281\n400#5:301\n401#5,2:303\n401#5,2:307\n401#5,2:319\n401#5,2:323\n4360#6,6:158\n4360#6,6:192\n4360#6,6:229\n4360#6,6:293\n113#7:167\n113#7:244\n113#7:245\n113#7:246\n113#7:302\n113#7:311\n113#7:312\n99#8,6:168\n106#8:322\n70#9:265\n67#9,9:266\n77#9:306\n*S KotlinDebug\n*F\n+ 1 NotificationSection.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencedetail/NotificationSectionKt\n*L\n45#1:124,6\n59#1:238,6\n80#1:247,6\n81#1:253,6\n83#1:259,6\n101#1:313,6\n121#1:327,6\n42#1:130\n42#1:131,9\n56#1:201\n56#1:202,9\n56#1:310\n42#1:326\n42#1:140,6\n42#1:155,3\n42#1:164,2\n49#1:174,6\n49#1:189,3\n49#1:198,2\n56#1:211,6\n56#1:226,3\n56#1:235,2\n71#1:275,6\n71#1:290,3\n71#1:299,2\n71#1:305\n56#1:309\n49#1:321\n42#1:325\n42#1:146,9\n42#1:166\n49#1:180,9\n49#1:200\n56#1:217,9\n56#1:237\n71#1:281,9\n71#1:301\n71#1:303,2\n56#1:307,2\n49#1:319,2\n42#1:323,2\n42#1:158,6\n49#1:192,6\n56#1:229,6\n71#1:293,6\n52#1:167\n70#1:244\n74#1:245\n76#1:246\n88#1:302\n98#1:311\n100#1:312\n49#1:168,6\n49#1:322\n71#1:265\n71#1:266,9\n71#1:306\n*E\n"})
public final class a1 {
    public static final void g(Modifier modifier, final NotificationDisplayModel notificationDisplayModel, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        final Modifier modifier2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(notificationDisplayModel, "notificationDisplayModel");
        Intrinsics.checkNotNullParameter(function0, "onClickButton");
        Composer composerD = composer.D(-1037158435);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.changed(notificationDisplayModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(function0) ? 256 : 128;
        }
        int i3 = i2;
        if (composerD.g((i3 & 147) != 146, i3 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1037158435, i3, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.NotificationSection (NotificationSection.kt:40)");
            }
            Modifier modifierD = androidx.compose.foundation.h.d(modifier, b3.a.a(j70.c.hyperion_blue_800, composerD, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
            Object objO = composerD.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = new Function1() { // from class: pl.u0
                    public final Object invoke(Object obj) {
                        return a1.h((d3.f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierF = d3.u.f(modifierD, false, (Function1) objO, 1, (Object) null);
            androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
            androidx.compose.foundation.layout.i.m mVarK = iVar.k();
            y1.e.a aVar2 = y1.e.a;
            u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(mVarK, aVar2.k(), composerD, 0);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierF);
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
            q3.b(composerA, d0VarA, aVar3.e());
            q3.b(composerA, c0VarI, aVar3.g());
            Function2 function2B = aVar3.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar3.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            float f = 16;
            Modifier modifierO = o2.o(g3.h(modifier, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(f), u3.h.h(24));
            u2.d0 d0VarB = b3.b(iVar.e(), aVar2.i(), composerD, 54);
            int iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierO);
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
            q3.b(composerA2, d0VarB, aVar3.e());
            q3.b(composerA2, c0VarI2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar3.f());
            modifier2 = modifier;
            Modifier modifierC = e3.c(f3.a, modifier2, 1.0f, false, 2, (Object) null);
            u2.d0 d0VarA2 = androidx.compose.foundation.layout.b0.a(iVar.k(), aVar2.k(), composerD, 0);
            int iHashCode3 = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI3 = composerD.i();
            Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierC);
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
            Modifier.a aVar4 = Modifier.a;
            Object objO2 = composerD.O();
            if (objO2 == aVar.a()) {
                objO2 = new Function1() { // from class: pl.v0
                    public final Object invoke(Object obj) {
                        return a1.i((d3.f0) obj);
                    }
                };
                composerD.I(objO2);
            }
            Modifier modifierF2 = d3.u.f(aVar4, false, (Function1) objO2, 1, (Object) null);
            int iF = r3.j.b.f();
            String title = notificationDisplayModel.getTitle();
            long jA = b3.a.a(j70.c.white, composerD, 0);
            k3.l lVarB = k3.m.b(new k3.k[]{k3.s.b(j70.f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)});
            long jF = u3.w.f(18);
            long jF2 = u3.w.f(27);
            k3.d0.a aVar5 = k3.d0.b;
            af.g(title, modifierF2, jA, (i3) null, jF, (k3.y) null, aVar5.b(), lVarB, 0L, (r3.k) null, r3.j.h(iF), jF2, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1597440, 48, 258856);
            j3.a(g3.r(aVar4, u3.h.h(f)), composerD, 6);
            Modifier modifierH = androidx.compose.foundation.m.h(aVar4, u3.h.h(2), b3.a.a(j70.c.white, composerD, 0), n0.h.d(u3.h.h(22)));
            Object objO3 = composerD.O();
            if (objO3 == aVar.a()) {
                objO3 = e0.l.a();
                composerD.I(objO3);
            }
            e0.m mVar = (e0.m) objO3;
            boolean z = (i3 & 896) == 256;
            Object objO4 = composerD.O();
            if (z || objO4 == aVar.a()) {
                objO4 = new Function0() { // from class: pl.w0
                    public final Object invoke() {
                        return a1.j(function0);
                    }
                };
                composerD.I(objO4);
            }
            Modifier modifierF3 = androidx.compose.foundation.z.f(modifierH, mVar, (androidx.compose.foundation.e1) null, false, (String) null, (d3.j) null, (Function0) objO4, 28, (Object) null);
            Object objO5 = composerD.O();
            if (objO5 == aVar.a()) {
                objO5 = new Function1() { // from class: pl.x0
                    public final Object invoke(Object obj) {
                        return a1.k((d3.f0) obj);
                    }
                };
                composerD.I(objO5);
            }
            Modifier modifierF4 = d3.u.f(modifierF3, false, (Function1) objO5, 1, (Object) null);
            u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(aVar2.o(), false);
            int iHashCode4 = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI4 = composerD.i();
            Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierF4);
            Function0 function0A4 = aVar3.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A4);
            } else {
                composerD.j();
            }
            Composer composerA4 = q3.a(composerD);
            q3.b(composerA4, d0VarI, aVar3.e());
            q3.b(composerA4, c0VarI4, aVar3.g());
            Function2 function2B4 = aVar3.b();
            if (composerA4.C() || !Intrinsics.areEqual(composerA4.O(), Integer.valueOf(iHashCode4))) {
                composerA4.I(Integer.valueOf(iHashCode4));
                composerA4.e(Integer.valueOf(iHashCode4), function2B4);
            }
            q3.b(composerA4, modifierE4, aVar3.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
            af.g(notificationDisplayModel.getButtonLabel(), o2.o(aVar4, u3.h.h(15), u3.h.h(9)), b3.a.a(j70.c.white, composerD, 0), (i3) null, u3.w.f(14), (k3.y) null, aVar5.b(), k3.m.b(new k3.k[]{k3.s.b(j70.f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, (r3.j) null, u3.w.f(14), 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1597488, 48, 259880);
            composerD.l();
            composerD.l();
            j3.a(g3.r(aVar4, u3.h.h(8)), composerD, 6);
            Modifier modifierR = g3.r(aVar4, u3.h.h(100));
            Object objO6 = composerD.O();
            if (objO6 == aVar.a()) {
                objO6 = new Function1() { // from class: pl.y0
                    public final Object invoke(Object obj) {
                        return a1.l((d3.f0) obj);
                    }
                };
                composerD.I(objO6);
            }
            androidx.compose.foundation.d1.c(b3.d.c(notificationDisplayModel.getImageRes(), composerD, 0), bl.a.MY_EXP_ICON_NOTIFICATION.getValue(), d3.u.f(modifierR, false, (Function1) objO6, 1, (Object) null), (y1.e) null, (u2.h) null, BitmapDescriptorFactory.HUE_RED, (androidx.compose.ui.graphics.j0) null, composerD, 48, 120);
            composer2 = composerD;
            composer2.l();
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            modifier2 = modifier;
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: pl.z0
                public final Object invoke(Object obj, Object obj2) {
                    return a1.m(modifier2, notificationDisplayModel, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, bl.a.MY_EXP_CONTAINER_NOTIFICATION.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, bl.a.MY_EXP_TEXT_NOTIFICATION.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, bl.a.MY_EXP_BUTTON_NOTIFICATION.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, bl.a.MY_EXP_ICON_NOTIFICATION.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(Modifier modifier, NotificationDisplayModel notificationDisplayModel, Function0 function0, int i, Composer composer, int i2) {
        g(modifier, notificationDisplayModel, function0, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
