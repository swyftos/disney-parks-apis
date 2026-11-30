package ty;

import androidx.compose.foundation.e1;
import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.x1;
import b1.f3;
import d3.j;
import e0.l;
import e0.m;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.q3;
import kotlin.Function0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import u2.d0;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/graphics/i0;", "colorBackground", "", "c", "(JLandroidx/compose/runtime/Composer;II)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderLoadingScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderLoadingScreen.kt\ncom/disney/wdpro/opp/dine/mvvm/core/components/MobileOrderLoadingScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,49:1\n1282#2,6:50\n1282#2,6:56\n87#3,6:62\n94#3:99\n80#4,6:68\n87#4,3:83\n90#4,2:92\n94#4:98\n391#5,9:74\n400#5:94\n401#5,2:96\n4360#6,6:86\n113#7:95\n*S KotlinDebug\n*F\n+ 1 MobileOrderLoadingScreen.kt\ncom/disney/wdpro/opp/dine/mvvm/core/components/MobileOrderLoadingScreenKt\n*L\n36#1:50,6\n35#1:56,6\n30#1:62,6\n30#1:99\n30#1:68,6\n30#1:83,3\n30#1:92,2\n30#1:98\n30#1:74,9\n30#1:94\n30#1:96,2\n30#1:86,6\n45#1:95\n*E\n"})
public final class c {
    public static final void c(long j, Composer composer, final int i, final int i2) {
        long j2;
        int i3;
        final long jD;
        Composer composerD = composer.D(1780356642);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            j2 = j;
        } else if ((i & 6) == 0) {
            j2 = j;
            i3 = (composerD.A(j2) ? 4 : 2) | i;
        } else {
            j2 = j;
            i3 = i;
        }
        if (composerD.g((i3 & 3) != 2, i3 & 1)) {
            jD = i4 != 0 ? Function0.d() : j2;
            if (d.P()) {
                d.Y(1780356642, i3, -1, "com.disney.wdpro.opp.dine.mvvm.core.components.MobileOrderLoadingScreen (MobileOrderLoadingScreen.kt:28)");
            }
            Modifier modifierD = h.d(Modifier.a, jD, (x1) null, 2, (Object) null);
            Object objO = composerD.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = l.a();
                composerD.I(objO);
            }
            m mVar = (m) objO;
            Object objO2 = composerD.O();
            if (objO2 == aVar.a()) {
                objO2 = new kotlin.jvm.functions.Function0() { // from class: ty.a
                    public final Object invoke() {
                        return c.d();
                    }
                };
                composerD.I(objO2);
            }
            Modifier modifierD2 = g3.d(g3.h(z.f(modifierD, mVar, (e1) null, false, (String) null, (j) null, (kotlin.jvm.functions.Function0) objO2, 28, (Object) null), 0.0f, 1, (Object) null), 0.0f, 1, (Object) null);
            d0 d0VarA = b0.a(i.a.e(), e.a.g(), composerD, 54);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierD2);
            w2.g.a aVar2 = w2.g.y0;
            kotlin.jvm.functions.Function0 function0A = aVar2.a();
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
            f3.e((Modifier) null, b3.a.a(rx.b.blue_push_notification_popup, composerD, 0), u3.h.h(3), 0L, 0, composerD, 384, 25);
            composerD.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
            jD = j2;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ty.b
                public final Object invoke(Object obj, Object obj2) {
                    return c.e(jD, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(long j, int i, int i2, Composer composer, int i3) {
        c(j, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
