package kj0;

import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.x1;
import com.twobigears.audio360.AudioEngine;
import d3.d0;
import d3.f0;
import d3.u;
import e0.m;
import g1.af;
import g1.c7;
import g1.g0;
import g1.g7;
import g1.k7;
import g1.u7;
import i2.C0108v;
import k1.d3;
import k1.k2;
import k3.l;
import k3.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;
import pk0.a;
import pk0.k;
import r3.j;
import rk0.ChatFeedBranding;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u001a7\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a\u001d\u0010\r\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"", "isVisible", "", "unreadCount", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "onClick", "j", "(ZILandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "r", "(ILandroidx/compose/runtime/Composer;I)V", "o", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNotificationBadge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationBadge.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/NotificationBadgeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,116:1\n1282#2,6:117\n1282#2,6:123\n*S KotlinDebug\n*F\n+ 1 NotificationBadge.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/NotificationBadgeKt\n*L\n41#1:117,6\n58#1:123,6\n*E\n"})
public final class z2 {
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:43:0x0079  */
    /* JADX WARN: Code duplicated, block: B:46:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x0088  */
    /* JADX WARN: Code duplicated, block: B:50:0x009a  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:61:0x0101  */
    /* JADX WARN: Code duplicated, block: B:63:? A[RETURN, SYNTHETIC] */
    public static final void j(final boolean z, final int i, Modifier modifier, final Function0<Unit> function0, Composer composer, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        boolean z2;
        final Modifier modifier3;
        d3 d3VarF;
        Modifier modifier4;
        Object objO;
        int i5;
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Composer composerD = composer.D(1325553919);
        if ((i2 & 6) == 0) {
            i4 = (composerD.w(z) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerD.z(i) ? 32 : 16;
        }
        int i6 = i3 & 4;
        if (i6 == 0) {
            if ((i2 & 384) == 0) {
                modifier2 = modifier;
                i4 |= composerD.changed(modifier2) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
            }
            if ((i2 & 3072) == 0) {
                if (composerD.R(function0)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i4 |= i5;
            }
            if ((i4 & 1171) != 1170) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (composerD.g(z2, i4 & 1)) {
                if (i6 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (d.P()) {
                    d.Y(1325553919, i4, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.NotificationBadge (NotificationBadge.kt:35)");
                }
                if (z) {
                    composerD.v(1647654766);
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: yj0.q2
                            public final Object invoke(Object obj) {
                                return z2.k((f0) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    Modifier modifierE = u.e(modifier4, true, (Function1) objO);
                    a.c cVar = a.c.a;
                    g0.h(v.e(-1573117342, true, new Function3() { // from class: yj0.r2
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return z2.l(i, (androidx.compose.foundation.layout.u) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), o2.r(modifierE, cVar.b(), cVar.b(), cVar.b(), 0.0f, 8, (Object) null), v.e(-1100777696, true, new Function3() { // from class: yj0.s2
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return z2.m(function0, (androidx.compose.foundation.layout.u) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composerD, 390, 0);
                } else {
                    composerD.v(1646061955);
                }
                composerD.t();
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier4;
            } else {
                composerD.r();
                modifier3 = modifier2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: yj0.t2
                    public final Object invoke(Object obj, Object obj2) {
                        return z2.n(z, i, modifier3, function0, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 384;
        modifier2 = modifier;
        if ((i2 & 3072) == 0) {
            if (composerD.R(function0)) {
                i5 = 2048;
            } else {
                i5 = 1024;
            }
            i4 |= i5;
        }
        if ((i4 & 1171) != 1170) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (composerD.g(z2, i4 & 1)) {
            if (i6 != 0) {
                modifier4 = Modifier.a;
            } else {
                modifier4 = modifier2;
            }
            if (d.P()) {
                d.Y(1325553919, i4, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.NotificationBadge (NotificationBadge.kt:35)");
            }
            if (z) {
                composerD.v(1647654766);
                objO = composerD.O();
                if (objO == Composer.a.a()) {
                    objO = new Function1() { // from class: yj0.q2
                        public final Object invoke(Object obj) {
                            return z2.k((f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierE2 = u.e(modifier4, true, (Function1) objO);
                a.c cVar2 = a.c.a;
                g0.h(v.e(-1573117342, true, new Function3() { // from class: yj0.r2
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return z2.l(i, (androidx.compose.foundation.layout.u) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), o2.r(modifierE2, cVar2.b(), cVar2.b(), cVar2.b(), 0.0f, 8, (Object) null), v.e(-1100777696, true, new Function3() { // from class: yj0.s2
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return z2.m(function0, (androidx.compose.foundation.layout.u) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, 390, 0);
            } else {
                composerD.v(1646061955);
            }
            composerD.t();
            if (d.P()) {
                d.X();
            }
            modifier3 = modifier4;
        } else {
            composerD.r();
            modifier3 = modifier2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: yj0.t2
                public final Object invoke(Object obj, Object obj2) {
                    return z2.n(z, i, modifier3, function0, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d0.B0(f0Var, true);
        d0.C0(f0Var, 1.1f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(int i, androidx.compose.foundation.layout.u uVar, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(uVar, "$this$BadgedBox");
        if (composer.g((i2 & 17) != 16, i2 & 1)) {
            if (d.P()) {
                d.Y(-1573117342, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.NotificationBadge.<anonymous> (NotificationBadge.kt:44)");
            }
            r(i, composer, 0);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(Function0 function0, androidx.compose.foundation.layout.u uVar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(uVar, "$this$BadgedBox");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (d.P()) {
                d.Y(-1100777696, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.NotificationBadge.<anonymous> (NotificationBadge.kt:45)");
            }
            o(function0, composer, 0);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(boolean z, int i, Modifier modifier, Function0 function0, int i2, int i3, Composer composer, int i4) {
        j(z, i, modifier, function0, composer, k2.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    private static final void o(Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        final Function0<Unit> function1;
        Composer composerD = composer.D(-2130379682);
        if ((i & 6) == 0) {
            i2 = (composerD.R(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (d.P()) {
                d.Y(-2130379682, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ScrollToBottomButton (NotificationBadge.kt:66)");
            }
            final ChatFeedBranding chatFeed = k.j(u7.a, composerD, u7.b).getChatFeed();
            function1 = function0;
            g7.c(function1, (Modifier) null, false, (c7) null, (m) null, (x1) null, v.e(1407330300, true, new Function2() { // from class: yj0.x2
                public final Object invoke(Object obj, Object obj2) {
                    return z2.p(chatFeed, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), composerD, (i2 & 14) | 1572864, 62);
            if (d.P()) {
                d.X();
            }
        } else {
            function1 = function0;
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: yj0.y2
                public final Object invoke(Object obj, Object obj2) {
                    return z2.q(function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(ChatFeedBranding chatFeedBranding, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (d.P()) {
                d.Y(1407330300, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ScrollToBottomButton.<anonymous> (NotificationBadge.kt:71)");
            }
            Modifier modifierN = o2.n(h.d(androidx.compose.foundation.m.h(g3.r(Modifier.a, a.e.a.h()), a.f.a.a(), chatFeedBranding.getNotificationBadgeOutline(), n0.h.g()), chatFeedBranding.getNotificationBadgeBackground(), (x1) null, 2, (Object) null), a.c.a.a());
            u7 u7Var = u7.a;
            int i2 = u7.b;
            k7.d(k.k(u7Var, composer, i2).D(composer, 0), b3.h.a(h.P, composer, 0), modifierN, C0108v.b(chatFeedBranding.getNotificationBadgeIcon(), k.k(u7Var, composer, i2).D(composer, 0)), composer, 0, 0);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(Function0 function0, int i, Composer composer, int i2) {
        o(function0, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void r(final int i, Composer composer, final int i2) {
        int i3;
        final String strValueOf;
        Composer composerD = composer.D(1345989505);
        if ((i2 & 6) == 0) {
            i3 = (composerD.z(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (composerD.g((i3 & 3) != 2, i3 & 1)) {
            if (d.P()) {
                d.Y(1345989505, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.UnreadMessageBadge (NotificationBadge.kt:51)");
            }
            if (i > 0) {
                composerD.v(558754739);
                final String strA = b3.h.a(h.O, composerD, 0);
                if (i >= 10) {
                    composerD.v(710765526);
                    strValueOf = b3.h.a(h.o, composerD, 0);
                    composerD.t();
                } else {
                    composerD.v(710767375);
                    composerD.t();
                    strValueOf = String.valueOf(i);
                }
                Modifier.a aVar = Modifier.a;
                boolean zChanged = composerD.changed(strA) | composerD.changed(strValueOf);
                Object objO = composerD.O();
                if (zChanged || objO == Composer.a.a()) {
                    objO = new Function1() { // from class: yj0.u2
                        public final Object invoke(Object obj) {
                            return z2.s(strA, strValueOf, (f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierF = u.f(aVar, false, (Function1) objO, 1, (Object) null);
                u7 u7Var = u7.a;
                int i4 = u7.b;
                g0.f(modifierF, k.j(u7Var, composerD, i4).getChatFeed().getNotificationBadgeCounterBackground(), k.j(u7Var, composerD, i4).getChatFeed().getNotificationBadgeCounterText(), v.e(331202249, true, new Function3() { // from class: yj0.v2
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return z2.t(strValueOf, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, 3072, 0);
            } else {
                composerD.v(556625473);
            }
            composerD.t();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: yj0.w2
                public final Object invoke(Object obj, Object obj2) {
                    return z2.u(i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(String str, String str2, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d0.d0(f0Var, str + " " + str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(String str, e3 e3Var, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(e3Var, "$this$Badge");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (d.P()) {
                d.Y(331202249, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.UnreadMessageBadge.<anonymous> (NotificationBadge.kt:60)");
            }
            af.g(str, (Modifier) null, 0L, (i3) null, 0L, (y) null, (k3.d0) null, (l) null, 0L, (r3.k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, (g3.z2) null, composer, 0, 0, 262142);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(int i, int i2, Composer composer, int i3) {
        r(i, composer, k2.a(i2 | 1));
        return Unit.INSTANCE;
    }
}
