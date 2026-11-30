package p003zj0;

import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import pk0.a;
import u2.d0;
import y1.e;

/* JADX INFO: renamed from: zj0.f1, reason: from Kotlin metadata */
/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a(\u0010\u0005\u001a\u00020\u00022\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lkotlin/Function1;", "Landroidx/compose/foundation/layout/e3;", "", "Lkotlin/ExtensionFunctionType;", "content", "b", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPageBreak.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageBreak.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/PageBreakKt\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,39:1\n99#2,6:40\n106#2:76\n80#3,6:46\n87#3,3:61\n90#3,2:70\n94#3:75\n391#4,9:52\n400#4,3:72\n4360#5,6:64\n*S KotlinDebug\n*F\n+ 1 PageBreak.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/PageBreakKt\n*L\n19#1:40,6\n19#1:76\n19#1:46,6\n19#1:61,3\n19#1:70,2\n19#1:75\n19#1:52,9\n19#1:72,3\n19#1:64,6\n*E\n"})
public final class Function1 {
    public static final void b(final Function3<? super e3, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(function3, "content");
        Composer composerD = composer.D(1721255592);
        if ((i & 6) == 0) {
            i2 = (composerD.R(function3) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (d.P()) {
                d.Y(1721255592, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.PageBreak (PageBreak.kt:17)");
            }
            Modifier modifierH = g3.h(Modifier.a, 0.0f, 1, (Object) null);
            a.c cVar = a.c.a;
            Modifier modifierO = o2.o(modifierH, cVar.f(), cVar.f());
            i iVar = i.a;
            float fE = cVar.e();
            e.a aVar = e.a;
            int i3 = ((i2 << 9) & 7168) | 438;
            d0 d0VarB = b3.b(iVar.s(fE, aVar.g()), aVar.i(), composerD, 54);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = c.e(composerD, modifierO);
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
            q3.b(composerA, d0VarB, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            function3.invoke(f3.a, composerD, Integer.valueOf(((i3 >> 6) & 112) | 6));
            composerD.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: zj0.e1
                public final Object invoke(Object obj, Object obj2) {
                    return Function1.c(function3, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(Function3 function3, int i, Composer composer, int i2) {
        b(function3, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
