package ak0;

import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.twobigears.audio360.AudioEngine;
import g1.af;
import g1.k7;
import g1.u7;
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
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "entryId", "title", "", "isEnabled", "", "d", "(Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/runtime/Composer;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFormMessageEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FormMessageEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/FormMessageEntryKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,77:1\n70#2:78\n68#2,8:79\n77#2:117\n80#3,6:87\n87#3,3:102\n90#3,2:111\n94#3:116\n391#4,9:93\n400#4,3:113\n4360#5,6:105\n*S KotlinDebug\n*F\n+ 1 FormMessageEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/FormMessageEntryKt\n*L\n43#1:78\n43#1:79,8\n43#1:117\n43#1:87,6\n43#1:102,3\n43#1:111,2\n43#1:116\n43#1:93,9\n43#1:113,3\n43#1:105,6\n*E\n"})
public final class h0 {
    public static final void d(final String str, final String str2, final boolean z, Composer composer, final int i) {
        int i2;
        final long iconDisabled;
        final long formCellIconDisabled;
        Intrinsics.checkNotNullParameter(str, "entryId");
        Intrinsics.checkNotNullParameter(str2, "title");
        Composer composerD = composer.D(1314445951);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.w(z) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if (composerD.g((i2 & 147) != 146, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1314445951, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.FormMessageEntry (FormMessageEntry.kt:26)");
            }
            if (z) {
                composerD.v(462180013);
                iconDisabled = pk0.k.j(u7.a, composerD, u7.b).getCommon().getIconBackground();
                composerD.t();
            } else {
                if (z) {
                    composerD.v(462177948);
                    composerD.t();
                    throw new NoWhenBranchMatchedException();
                }
                composerD.v(462182123);
                iconDisabled = pk0.k.j(u7.a, composerD, u7.b).getCommon().getIconDisabled();
                composerD.t();
            }
            if (z) {
                composerD.v(462186125);
                formCellIconDisabled = pk0.k.j(u7.a, composerD, u7.b).getCommon().getIconForeground();
                composerD.t();
            } else {
                if (z) {
                    composerD.v(462184066);
                    composerD.t();
                    throw new NoWhenBranchMatchedException();
                }
                composerD.v(462188179);
                formCellIconDisabled = pk0.k.j(u7.a, composerD, u7.b).getForm().getFormCellIconDisabled();
                composerD.t();
            }
            p003zj0.y0.h(null, false, str, null, s1.v.e(80740923, true, new Function2() { // from class: ak0.e0
                public final Object invoke(Object obj, Object obj2) {
                    return h0.e(iconDisabled, formCellIconDisabled, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), null, 0.0f, false, null, s1.v.e(-1841592000, true, new Function2() { // from class: ak0.f0
                public final Object invoke(Object obj, Object obj2) {
                    return h0.f(str2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), composerD, ((i2 << 6) & 896) | 805330992, 489);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ak0.g0
                public final Object invoke(Object obj, Object obj2) {
                    return h0.g(str, str2, z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(long j, long j2, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(80740923, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.FormMessageEntry.<anonymous> (FormMessageEntry.kt:42)");
            }
            Modifier.a aVar = Modifier.a;
            Modifier modifierD = g3.d(androidx.compose.foundation.h.d(aVar, j, (androidx.compose.ui.graphics.x1) null, 2, (Object) null), 0.0f, 1, (Object) null);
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
            Modifier modifierN = androidx.compose.foundation.layout.o2.n(aVar, pk0.a.c.a.a());
            u7 u7Var = u7.a;
            int i2 = u7.b;
            k7.d(pk0.k.k(u7Var, composer, i2).w(composer, 0), (String) null, modifierN, C0108v.b(j2, pk0.k.k(u7Var, composer, i2).w(composer, 0)), composer, 432, 0);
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
    public static final Unit f(String str, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1841592000, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.FormMessageEntry.<anonymous> (FormMessageEntry.kt:60)");
            }
            af.g(str, (Modifier) null, 0L, (i3) null, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, u7.a.e(composer, u7.b).c(), composer, 0, 0, 131070);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(String str, String str2, boolean z, int i, Composer composer, int i2) {
        d(str, str2, z, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
