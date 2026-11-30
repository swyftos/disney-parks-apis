package bk0;

import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.u;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import com.twobigears.audio360.AudioEngine;
import g1.af;
import g1.u7;
import g3.i0;
import g3.z2;
import k1.c0;
import k1.d3;
import k1.g;
import k1.g2;
import k1.h2;
import k1.k2;
import k1.q3;
import k3.y;
import k3.z;
import kj0.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import pk0.k;
import r3.j;
import r3.q;
import r3.s;
import u2.d0;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a;\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "content", "Lkotlin/Function0;", "", "onDismiss", "Lbk0/a;", "colors", "d", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lbk0/a;Landroidx/compose/runtime/Composer;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFallbackMessageDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FallbackMessageDialog.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/fallbackmessage/FallbackMessageDialogKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,111:1\n75#2:112\n87#3:113\n84#3,9:114\n94#3:193\n80#4,6:123\n87#4,3:138\n90#4,2:147\n80#4,6:159\n87#4,3:174\n90#4,2:183\n94#4:188\n94#4:192\n391#5,9:129\n400#5:149\n391#5,9:165\n400#5,3:185\n401#5,2:190\n4360#6,6:141\n4360#6,6:177\n70#7:150\n68#7,8:151\n77#7:189\n*S KotlinDebug\n*F\n+ 1 FallbackMessageDialog.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/fallbackmessage/FallbackMessageDialogKt\n*L\n37#1:112\n40#1:113\n40#1:114,9\n40#1:193\n40#1:123,6\n40#1:138,3\n40#1:147,2\n48#1:159,6\n48#1:174,3\n48#1:183,2\n48#1:188\n40#1:192\n40#1:129,9\n40#1:149\n48#1:165,9\n48#1:185,3\n40#1:190,2\n40#1:141,6\n48#1:177,6\n48#1:150\n48#1:151,8\n48#1:189\n*E\n"})
public final class f {
    /* JADX WARN: Code duplicated, block: B:63:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:67:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:69:0x0131  */
    /* JADX WARN: Code duplicated, block: B:72:0x013d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0141  */
    /* JADX WARN: Code duplicated, block: B:78:0x016e  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:84:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:93:0x026a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0273  */
    public static final void d(Modifier modifier, final String str, final Function0<Unit> function0, FallbackMessageColors fallbackMessageColors, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        FallbackMessageColors fallbackMessageColors2;
        final Modifier modifier3;
        final FallbackMessageColors fallbackMessageColors3;
        Modifier modifier4;
        final FallbackMessageColors fallbackMessageColorsA;
        l lVar;
        Unit unit;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        int iHashCode2;
        Function0 function0A2;
        Composer composerA2;
        Function2 function2B2;
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Composer composerD = composer.D(-821104207);
        int i4 = i2 & 1;
        if (i4 != 0) {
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
            i3 |= composerD.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(function0) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                fallbackMessageColors2 = fallbackMessageColors;
                int i5 = composerD.changed(fallbackMessageColors2) ? 2048 : 1024;
                i3 |= i5;
            } else {
                fallbackMessageColors2 = fallbackMessageColors;
            }
            i3 |= i5;
        } else {
            fallbackMessageColors2 = fallbackMessageColors;
        }
        if (composerD.g((i3 & 1171) != 1170, i3 & 1)) {
            composerD.S();
            if ((i & 1) == 0 || composerD.s()) {
                Modifier modifier5 = i4 != 0 ? Modifier.a : modifier2;
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    modifier4 = modifier5;
                    fallbackMessageColorsA = b.a.a(composerD, 6);
                } else {
                    modifier4 = modifier5;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-821104207, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.fallbackmessage.FallbackMessageDialog (FallbackMessageDialog.kt:35)");
                }
                lVar = (l) composerD.p(g2.c());
                unit = null;
                if (str == null) {
                    composerD.v(-1676378262);
                    composerD.t();
                } else {
                    composerD.v(-1676378261);
                    Modifier modifierF = g3.f(o2.n(h.d(modifier4, fallbackMessageColorsA.getContainerColor(), (x1) null, 2, (Object) null), pk0.a.c.a.b()), 0.0f, 1, (Object) null);
                    y1.e.a aVar = y1.e.a;
                    d0 d0VarA = b0.a(i.a.k(), aVar.g(), composerD, 48);
                    iHashCode = Long.hashCode(g.b(composerD, 0));
                    c0 c0VarI = composerD.i();
                    Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierF);
                    w2.g.a aVar2 = w2.g.y0;
                    function0A = aVar2.a();
                    if (composerD.E() == null) {
                        g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarA, aVar2.e());
                    q3.b(composerA, c0VarI, aVar2.g());
                    function2B = aVar2.b();
                    if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE, aVar2.f());
                    Modifier modifierA = f0.a.a(g3.h(Modifier.a, 0.0f, 1, (Object) null), 1.0f, true);
                    d0 d0VarI = p.i(aVar.e(), false);
                    iHashCode2 = Long.hashCode(g.b(composerD, 0));
                    c0 c0VarI2 = composerD.i();
                    Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierA);
                    function0A2 = aVar2.a();
                    if (composerD.E() == null) {
                        g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A2);
                    } else {
                        composerD.j();
                    }
                    composerA2 = q3.a(composerD);
                    q3.b(composerA2, d0VarI, aVar2.e());
                    q3.b(composerA2, c0VarI2, aVar2.g());
                    function2B2 = aVar2.b();
                    if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    }
                    q3.b(composerA2, modifierE2, aVar2.f());
                    v vVar = v.a;
                    lVar.d(str, s1.v.e(-131744656, true, new Function2() { // from class: bk0.c
                        public final Object invoke(Object obj, Object obj2) {
                            return f.e(fallbackMessageColorsA, str, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerD, 54), composerD, ((i3 >> 3) & 14) | 48);
                    composerD.l();
                    k1.d.d(null, b3.h.a(kj0.h.I, composerD, 0), false, fallbackMessageColorsA.getLeaveButtonColors(), b.a.b(composerD, 6), null, u.a(pk0.a.f.a.a(), k.j(u7.a, composerD, u7.b).getCommon().getButtonBorder()), false, null, function0, composerD, (i3 << 21) & 1879048192, 421);
                    composerD.l();
                    composerD.t();
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    function0.invoke();
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                fallbackMessageColors3 = fallbackMessageColorsA;
                modifier3 = modifier4;
            } else {
                composerD.r();
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
                modifier4 = modifier2;
            }
            fallbackMessageColorsA = fallbackMessageColors2;
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-821104207, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.fallbackmessage.FallbackMessageDialog (FallbackMessageDialog.kt:35)");
            }
            lVar = (l) composerD.p(g2.c());
            unit = null;
            if (str == null) {
                composerD.v(-1676378262);
                composerD.t();
            } else {
                composerD.v(-1676378261);
                Modifier modifierF2 = g3.f(o2.n(h.d(modifier4, fallbackMessageColorsA.getContainerColor(), (x1) null, 2, (Object) null), pk0.a.c.a.b()), 0.0f, 1, (Object) null);
                y1.e.a aVar3 = y1.e.a;
                d0 d0VarA2 = b0.a(i.a.k(), aVar3.g(), composerD, 48);
                iHashCode = Long.hashCode(g.b(composerD, 0));
                c0 c0VarI3 = composerD.i();
                Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierF2);
                w2.g.a aVar4 = w2.g.y0;
                function0A = aVar4.a();
                if (composerD.E() == null) {
                    g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarA2, aVar4.e());
                q3.b(composerA, c0VarI3, aVar4.g());
                function2B = aVar4.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE3, aVar4.f());
                Modifier modifierA2 = f0.a.a(g3.h(Modifier.a, 0.0f, 1, (Object) null), 1.0f, true);
                d0 d0VarI2 = p.i(aVar3.e(), false);
                iHashCode2 = Long.hashCode(g.b(composerD, 0));
                c0 c0VarI4 = composerD.i();
                Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierA2);
                function0A2 = aVar4.a();
                if (composerD.E() == null) {
                    g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A2);
                } else {
                    composerD.j();
                }
                composerA2 = q3.a(composerD);
                q3.b(composerA2, d0VarI2, aVar4.e());
                q3.b(composerA2, c0VarI4, aVar4.g());
                function2B2 = aVar4.b();
                if (composerA2.C()) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE4, aVar4.f());
                v vVar2 = v.a;
                lVar.d(str, s1.v.e(-131744656, true, new Function2() { // from class: bk0.c
                    public final Object invoke(Object obj, Object obj2) {
                        return f.e(fallbackMessageColorsA, str, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerD, 54), composerD, ((i3 >> 3) & 14) | 48);
                composerD.l();
                k1.d.d(null, b3.h.a(kj0.h.I, composerD, 0), false, fallbackMessageColorsA.getLeaveButtonColors(), b.a.b(composerD, 6), null, u.a(pk0.a.f.a.a(), k.j(u7.a, composerD, u7.b).getCommon().getButtonBorder()), false, null, function0, composerD, (i3 << 21) & 1879048192, 421);
                composerD.l();
                composerD.t();
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                function0.invoke();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            fallbackMessageColors3 = fallbackMessageColorsA;
            modifier3 = modifier4;
        } else {
            composerD.r();
            modifier3 = modifier2;
            fallbackMessageColors3 = fallbackMessageColors2;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: bk0.d
                public final Object invoke(Object obj, Object obj2) {
                    return f.g(modifier3, str, function0, fallbackMessageColors3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(FallbackMessageColors fallbackMessageColors, final String str, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-131744656, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.fallbackmessage.FallbackMessageDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FallbackMessageDialog.kt:55)");
            }
            k1.b0.c(af.i().d(z2.c(b.a.b(composer, 6), fallbackMessageColors.getContentColor(), 0L, (k3.d0) null, (y) null, (z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, j.b.a(), 0, 0L, (s) null, (i0) null, (r3.h) null, 0, 0, (r3.u) null, 16744446, (Object) null)), s1.v.e(1957908784, true, new Function2() { // from class: bk0.e
                public final Object invoke(Object obj, Object obj2) {
                    return f.f(str, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, h2.i | 48);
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
                androidx.compose.runtime.d.Y(1957908784, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.fallbackmessage.FallbackMessageDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FallbackMessageDialog.kt:63)");
            }
            fh0.p.e(null, str, null, null, null, null, composer, 0, 61);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(Modifier modifier, String str, Function0 function0, FallbackMessageColors fallbackMessageColors, int i, int i2, Composer composer, int i3) {
        d(modifier, str, function0, fallbackMessageColors, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
