package pl;

import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.couchbase.lite.internal.core.C4Constants;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import g1.af;
import g3.z2;
import jl.RedemptionExpiredSectionDisplayModel;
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
import kotlin.text.StringsKt;
import o0.i3;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ljl/p;", "model", C4Constants.LogDomain.DEFAULT, "c", "(Landroidx/compose/ui/Modifier;Ljl/p;Landroidx/compose/runtime/Composer;II)V", "hkdl-fulfillment_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nRedemptionExpiredSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RedemptionExpiredSection.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencedetail/RedemptionExpiredSectionKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,75:1\n70#2:76\n67#2,9:77\n77#2:155\n80#3,6:86\n87#3,3:101\n90#3,2:110\n80#3,6:121\n87#3,3:136\n90#3,2:145\n94#3:150\n94#3:154\n391#4,9:92\n400#4:112\n391#4,9:127\n400#4,3:147\n401#4,2:152\n4360#5,6:104\n4360#5,6:139\n113#6:113\n113#6:114\n87#7,6:115\n94#7:151\n*S KotlinDebug\n*F\n+ 1 RedemptionExpiredSection.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencedetail/RedemptionExpiredSectionKt\n*L\n30#1:76\n30#1:77,9\n30#1:155\n30#1:86,6\n30#1:101,3\n30#1:110,2\n34#1:121,6\n34#1:136,3\n34#1:145,2\n34#1:150\n30#1:154\n30#1:92,9\n30#1:112\n34#1:127,9\n34#1:147,3\n30#1:152,2\n30#1:104,6\n34#1:139,6\n37#1:113\n39#1:114\n34#1:115,6\n34#1:151\n*E\n"})
public final class x1 {
    public static final void c(Modifier modifier, final RedemptionExpiredSectionDisplayModel redemptionExpiredSectionDisplayModel, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        final RedemptionExpiredSectionDisplayModel redemptionExpiredSectionDisplayModel2;
        final Modifier modifier3;
        Function2 function2;
        d3 d3VarF;
        int i4;
        Intrinsics.checkNotNullParameter(redemptionExpiredSectionDisplayModel, "model");
        Composer composerD = composer.D(840473483);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerD.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.changed(redemptionExpiredSectionDisplayModel) ? 32 : 16;
        }
        if (composerD.g((i3 & 19) != 18, i3 & 1)) {
            Modifier modifier4 = i5 != 0 ? Modifier.a : modifier2;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(840473483, i3, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.RedemptionExpiredSection (RedemptionExpiredSection.kt:25)");
            }
            if ((redemptionExpiredSectionDisplayModel.getTitle() == null || StringsKt.isBlank(redemptionExpiredSectionDisplayModel.getTitle())) && (redemptionExpiredSectionDisplayModel.getDescription() == null || StringsKt.isBlank(redemptionExpiredSectionDisplayModel.getDescription()))) {
                final Modifier modifier5 = modifier4;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                d3VarF = composerD.F();
                if (d3VarF == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: pl.v1
                        public final Object invoke(Object obj, Object obj2) {
                            return x1.d(modifier5, redemptionExpiredSectionDisplayModel, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                }
            } else {
                Modifier modifierD = androidx.compose.foundation.h.d(modifier4, b3.a.a(j70.c.hyperion_cool_gray_000, composerD, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                Modifier modifier6 = modifier4;
                y1.e.a aVar = y1.e.a;
                u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(aVar.o(), false);
                int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierD);
                w2.g.a aVar2 = w2.g.y0;
                Function0 function0A = aVar2.a();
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
                q3.b(composerA, d0VarI, aVar2.e());
                q3.b(composerA, c0VarI, aVar2.g());
                Function2 function2B = aVar2.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar2.f());
                androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
                Modifier modifierO = o2.o(g3.h(modifier6, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(16), u3.h.h(80));
                u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.r(u3.h.h(8)), aVar.g(), composerD, 54);
                int iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierO);
                Function0 function0A2 = aVar2.a();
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
                q3.b(composerA2, d0VarA, aVar2.e());
                q3.b(composerA2, c0VarI2, aVar2.g());
                Function2 function2B2 = aVar2.b();
                if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE2, aVar2.f());
                androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
                String title = redemptionExpiredSectionDisplayModel.getTitle();
                if (title == null || !(!StringsKt.isBlank(title))) {
                    modifier3 = modifier6;
                    i4 = -769381381;
                    composerD.v(-769381381);
                } else {
                    composerD.v(-767712217);
                    i4 = -769381381;
                    modifier3 = modifier6;
                    af.g(redemptionExpiredSectionDisplayModel.getTitle(), (Modifier) null, b3.a.a(j70.c.hyperion_cool_gray_700, composerD, 0), (i3) null, u3.w.f(24), (k3.y) null, k3.d0.b.c(), k3.m.b(new k3.k[]{k3.s.b(j70.f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, (r3.j) null, u3.w.f(32), 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1597440, 48, 259882);
                    composerD = composerD;
                }
                composerD.t();
                String description = redemptionExpiredSectionDisplayModel.getDescription();
                if (description == null || !(!StringsKt.isBlank(description))) {
                    composerD.v(i4);
                } else {
                    composerD.v(-767221084);
                    Composer composer2 = composerD;
                    af.g(redemptionExpiredSectionDisplayModel.getDescription(), (Modifier) null, b3.a.a(j70.c.hyperion_cool_gray_700, composerD, 0), (i3) null, u3.w.f(14), (k3.y) null, k3.d0.b.f(), k3.m.b(new k3.k[]{k3.s.b(j70.f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, (r3.j) null, u3.w.f(21), 0, false, 0, 0, (Function1) null, (z2) null, composer2, 1597440, 48, 259882);
                    composerD = composer2;
                }
                composerD.t();
                composerD.l();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                redemptionExpiredSectionDisplayModel2 = redemptionExpiredSectionDisplayModel;
            }
            d3VarF.a(function2);
        }
        redemptionExpiredSectionDisplayModel2 = redemptionExpiredSectionDisplayModel;
        composerD.r();
        modifier3 = modifier2;
        d3VarF = composerD.F();
        if (d3VarF != null) {
            function2 = new Function2() { // from class: pl.w1
                public final Object invoke(Object obj, Object obj2) {
                    return x1.e(modifier3, redemptionExpiredSectionDisplayModel2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            d3VarF.a(function2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(Modifier modifier, RedemptionExpiredSectionDisplayModel redemptionExpiredSectionDisplayModel, int i, int i2, Composer composer, int i3) {
        c(modifier, redemptionExpiredSectionDisplayModel, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(Modifier modifier, RedemptionExpiredSectionDisplayModel redemptionExpiredSectionDisplayModel, int i, int i2, Composer composer, int i3) {
        c(modifier, redemptionExpiredSectionDisplayModel, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
