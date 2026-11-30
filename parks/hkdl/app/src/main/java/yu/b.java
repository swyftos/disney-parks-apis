package yu;

import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.x1;
import b1.f3;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import u2.d0;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/ui/graphics/i0;", "backgroundColor", "wheelColor", "", "b", "(JJLandroidx/compose/runtime/Composer;I)V", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFullScreenLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FullScreenLoader.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/loader/FullScreenLoaderKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,38:1\n87#2,6:39\n94#2:75\n80#3,6:45\n87#3,3:60\n90#3,2:69\n94#3:74\n391#4,9:51\n400#4,3:71\n4360#5,6:63\n*S KotlinDebug\n*F\n+ 1 FullScreenLoader.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/loader/FullScreenLoaderKt\n*L\n22#1:39,6\n22#1:75\n22#1:45,6\n22#1:60,3\n22#1:69,2\n22#1:74\n22#1:51,9\n22#1:71,3\n22#1:63,6\n*E\n"})
public final class b {
    public static final void b(final long j, final long j2, Composer composer, final int i) {
        int i2;
        Composer composerD = composer.D(-1609413386);
        if ((i & 6) == 0) {
            i2 = i | (composerD.A(j) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.A(j2) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (d.P()) {
                d.Y(-1609413386, i2, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.loader.FullScreenLoader (FullScreenLoader.kt:20)");
            }
            Modifier modifierF = g3.f(h.d(Modifier.a, j, (x1) null, 2, (Object) null), 0.0f, 1, (Object) null);
            d0 d0VarA = b0.a(i.a.e(), e.a.g(), composerD, 54);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = c.e(composerD, modifierF);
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
            q3.b(composerA, d0VarA, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2 function2B = aVar.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar.f());
            f0 f0Var = f0.a;
            f3.e((Modifier) null, j2, 0.0f, 0L, 0, composerD, i2 & 112, 29);
            composerD.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: yu.a
                public final Object invoke(Object obj, Object obj2) {
                    return b.c(j, j2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(long j, long j2, int i, Composer composer, int i2) {
        b(j, j2, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
