package ak0;

import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import g1.af;
import g1.k7;
import g1.u7;
import g3.z2;
import i2.C0108v;
import k1.d3;
import k1.q3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"", "isLocal", "", "d", "(ZLandroidx/compose/runtime/Composer;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUnknownEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UnknownEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/UnknownEntryKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,83:1\n70#2:84\n68#2,8:85\n77#2:123\n80#3,6:93\n87#3,3:108\n90#3,2:117\n94#3:122\n80#3,6:135\n87#3,3:150\n90#3,2:159\n94#3:164\n391#4,9:99\n400#4,3:119\n391#4,9:141\n400#4,3:161\n4360#5,6:111\n4360#5,6:153\n99#6:124\n95#6,10:125\n106#6:165\n*S KotlinDebug\n*F\n+ 1 UnknownEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/UnknownEntryKt\n*L\n33#1:84\n33#1:85,8\n33#1:123\n33#1:93,6\n33#1:108,3\n33#1:117,2\n33#1:122\n49#1:135,6\n49#1:150,3\n49#1:159,2\n49#1:164\n33#1:99,9\n33#1:119,3\n49#1:141,9\n49#1:161,3\n33#1:111,6\n49#1:153,6\n49#1:124\n49#1:125,10\n49#1:165\n*E\n"})
public final class x2 {
    public static final void d(final boolean z, Composer composer, final int i) {
        int i2;
        Composer composerD = composer.D(-1485935873);
        if ((i & 6) == 0) {
            i2 = (composerD.w(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1485935873, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.UnknownEntry (UnknownEntry.kt:26)");
            }
            final String strA = b3.h.a(kj0.h.J1, composerD, 0);
            p003zj0.y0.h(null, z, "UNKNOWN_ENTRY", null, s1.v.e(-1621751877, true, new Function2() { // from class: ak0.u2
                public final Object invoke(Object obj, Object obj2) {
                    return x2.e(strA, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), null, 0.0f, false, null, s1.v.e(-1088905088, true, new Function2() { // from class: ak0.v2
                public final Object invoke(Object obj, Object obj2) {
                    return x2.f(z, strA, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), composerD, ((i2 << 3) & 112) | 805331328, 489);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ak0.w2
                public final Object invoke(Object obj, Object obj2) {
                    return x2.g(z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(String str, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1621751877, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.UnknownEntry.<anonymous> (UnknownEntry.kt:32)");
            }
            Modifier.a aVar = Modifier.a;
            u7 u7Var = u7.a;
            int i2 = u7.b;
            Modifier modifierD = g3.d(androidx.compose.foundation.h.d(aVar, pk0.k.j(u7Var, composer, i2).getChatFeed().getUnknownEntryErrorIconBackground(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), 0.0f, 1, (Object) null);
            u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(y1.e.a.e(), false);
            int iHashCode = Long.hashCode(k1.g.b(composer, 0));
            k1.c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierD);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
            if (composer.E() == null) {
                k1.g.d();
            }
            composer.n();
            if (composer.C()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarI, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
            k7.d(pk0.k.k(u7Var, composer, i2).m(composer, 0), str, androidx.compose.foundation.layout.o2.n(aVar, pk0.a.c.a.a()), C0108v.b(pk0.k.j(u7Var, composer, i2).getCommon().getIconError(), pk0.k.k(u7Var, composer, i2).m(composer, 0)), composer, 384, 0);
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit f(boolean z, String str, Composer composer, int i) throws NoWhenBranchMatchedException {
        long receivedBubbleText;
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1088905088, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.UnknownEntry.<anonymous> (UnknownEntry.kt:48)");
            }
            androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
            float f = pk0.a.c.a.f();
            y1.e.a aVar = y1.e.a;
            androidx.compose.foundation.layout.i.e eVarS = iVar.s(f, aVar.k());
            y1.e.c cVarI = aVar.i();
            Modifier.a aVar2 = Modifier.a;
            u2.d0 d0VarB = b3.b(eVarS, cVarI, composer, 54);
            int iHashCode = Long.hashCode(k1.g.b(composer, 0));
            k1.c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, aVar2);
            w2.g.a aVar3 = w2.g.y0;
            Function0 function0A = aVar3.a();
            if (composer.E() == null) {
                k1.g.d();
            }
            composer.n();
            if (composer.C()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarB, aVar3.e());
            q3.b(composerA, c0VarI, aVar3.g());
            Function2 function2B = aVar3.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar3.f());
            f3 f3Var = f3.a;
            if (z) {
                composer.v(278484562);
                receivedBubbleText = pk0.k.j(u7.a, composer, u7.b).getChatFeed().getSentBubbleText();
                composer.t();
            } else {
                if (z) {
                    composer.v(278482157);
                    composer.t();
                    throw new NoWhenBranchMatchedException();
                }
                composer.v(278487126);
                receivedBubbleText = pk0.k.j(u7.a, composer, u7.b).getChatFeed().getReceivedBubbleText();
                composer.t();
            }
            af.g(str, (Modifier) null, receivedBubbleText, (i3) null, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composer, 0, 0, 262138);
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(boolean z, int i, Composer composer, int i2) {
        d(z, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
