package pl;

import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdluilib.view.icontitle.IconTitleKt;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import jl.PickupLocationDisplayModel;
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

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ljl/m;", "pickupLocationDisplayModel", C4Constants.LogDomain.DEFAULT, "c", "(Landroidx/compose/ui/Modifier;Ljl/m;Landroidx/compose/runtime/Composer;I)V", "hkdl-fulfillment_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nPickUpLocation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickUpLocation.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencedetail/PickUpLocationKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,43:1\n1282#2,6:44\n87#3,6:50\n94#3:87\n80#4,6:56\n87#4,3:71\n90#4,2:80\n94#4:86\n391#5,9:62\n400#5:82\n401#5,2:84\n4360#6,6:74\n113#7:83\n*S KotlinDebug\n*F\n+ 1 PickUpLocation.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencedetail/PickUpLocationKt\n*L\n26#1:44,6\n24#1:50,6\n24#1:87\n24#1:56,6\n24#1:71,3\n24#1:80,2\n24#1:86\n24#1:62,9\n24#1:82\n24#1:84,2\n24#1:74,6\n36#1:83\n*E\n"})
public final class i1 {
    public static final void c(final Modifier modifier, final PickupLocationDisplayModel pickupLocationDisplayModel, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(pickupLocationDisplayModel, "pickupLocationDisplayModel");
        Composer composerD = composer.D(-220508679);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.changed(pickupLocationDisplayModel) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-220508679, i2, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.PickUpLocation (PickUpLocation.kt:22)");
            }
            Modifier modifierH = g3.h(modifier, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
            Object objO = composerD.O();
            if (objO == Composer.a.a()) {
                objO = new Function1() { // from class: pl.g1
                    public final Object invoke(Object obj) {
                        return i1.d((d3.f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierF = d3.u.f(modifierH, false, (Function1) objO, 1, (Object) null);
            u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.e(), y1.e.a.g(), composerD, 54);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierF);
            w2.g.a aVar = w2.g.y0;
            Function0 function0A = aVar.a();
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
            q3.b(composerA, d0VarA, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2 function2B = aVar.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            Modifier.a aVar2 = Modifier.a;
            IconTitleKt.IconTitle(g3.h(aVar2, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), pickupLocationDisplayModel.getIconTitleDisplayModel(), composerD, 6);
            j3.a(g3.i(aVar2, u3.h.h(16)), composerD, 6);
            ln0.x0.i(g3.h(aVar2, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), pickupLocationDisplayModel.getSectionDisplayModel(), composerD, 6);
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: pl.h1
                public final Object invoke(Object obj, Object obj2) {
                    return i1.e(modifier, pickupLocationDisplayModel, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, bl.a.MY_EXP_CONTAINER_PICKUP_LOCATION.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(Modifier modifier, PickupLocationDisplayModel pickupLocationDisplayModel, int i, Composer composer, int i2) {
        c(modifier, pickupLocationDisplayModel, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
