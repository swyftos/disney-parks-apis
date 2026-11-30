package pl;

import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdluilib.view.icontitle.IconTitleKt;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import jl.ServeMethodDisplayModel;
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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ljl/s;", "serveMethodDisplayModel", C4Constants.LogDomain.DEFAULT, "c", "(Landroidx/compose/ui/Modifier;Ljl/s;Landroidx/compose/runtime/Composer;I)V", "hkdl-fulfillment_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nServeMethod.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServeMethod.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencedetail/ServeMethodKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,41:1\n1282#2,6:42\n87#3,6:48\n94#3:85\n80#4,6:54\n87#4,3:69\n90#4,2:78\n94#4:84\n391#5,9:60\n400#5:80\n401#5,2:82\n4360#6,6:72\n113#7:81\n*S KotlinDebug\n*F\n+ 1 ServeMethod.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencedetail/ServeMethodKt\n*L\n25#1:42,6\n23#1:48,6\n23#1:85\n23#1:54,6\n23#1:69,3\n23#1:78,2\n23#1:84\n23#1:60,9\n23#1:80\n23#1:82,2\n23#1:72,6\n35#1:81\n*E\n"})
public final class h2 {
    public static final void c(final Modifier modifier, final ServeMethodDisplayModel serveMethodDisplayModel, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(serveMethodDisplayModel, "serveMethodDisplayModel");
        Composer composerD = composer.D(290648952);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.changed(serveMethodDisplayModel) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(290648952, i2, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.ServeMethod (ServeMethod.kt:21)");
            }
            Modifier modifierH = g3.h(modifier, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
            boolean z = (i2 & 112) == 32;
            Object objO = composerD.O();
            if (z || objO == Composer.a.a()) {
                objO = new Function1() { // from class: pl.f2
                    public final Object invoke(Object obj) {
                        return h2.d(serveMethodDisplayModel, (d3.f0) obj);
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
            IconTitleKt.IconTitle(g3.h(aVar2, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), serveMethodDisplayModel.getIconTitleDisplayModel(), composerD, 6);
            j3.a(g3.i(aVar2, u3.h.h(16)), composerD, 6);
            ln0.x0.i(g3.h(aVar2, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), serveMethodDisplayModel.getSectionDisplayModel(), composerD, 6);
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: pl.g2
                public final Object invoke(Object obj, Object obj2) {
                    return h2.e(modifier, serveMethodDisplayModel, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(ServeMethodDisplayModel serveMethodDisplayModel, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        String containerContentDescription = serveMethodDisplayModel.getContainerContentDescription();
        if (containerContentDescription == null) {
            containerContentDescription = C4Constants.LogDomain.DEFAULT;
        }
        d3.d0.d0(f0Var, containerContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(Modifier modifier, ServeMethodDisplayModel serveMethodDisplayModel, int i, Composer composer, int i2) {
        c(modifier, serveMethodDisplayModel, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
