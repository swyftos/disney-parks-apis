package ij0;

import bk0.ChatFeedBranding;
import i1.h7;
import i1.jg;
import i1.l7;
import i1.p7;
import i1.z7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l2.C0120v;
import n1.w3;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u001a7\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a\u001d\u0010\r\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"", "isVisible", "", "unreadCount", "Landroidx/compose/ui/e;", "modifier", "Lkotlin/Function0;", "", "onClick", "j", "(ZILandroidx/compose/ui/e;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "r", "(ILn1/m;I)V", "o", "(Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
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
    public static final void j(final boolean z, final int i, @Nullable androidx.compose.ui.e eVar, @NotNull final Function0<Unit> function0, @Nullable n1.m mVar, final int i2, final int i3) {
        int i4;
        androidx.compose.ui.e eVar2;
        boolean z2;
        final androidx.compose.ui.e eVar3;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        Object objN;
        int i5;
        Intrinsics.checkNotNullParameter(function0, "onClick");
        n1.m mVarA = mVar.A(1325553919);
        if ((i2 & 6) == 0) {
            i4 = (mVarA.t(z) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= mVarA.w(i) ? 32 : 16;
        }
        int i6 = i3 & 4;
        if (i6 == 0) {
            if ((i2 & KyberEngine.KyberPolyBytes) == 0) {
                eVar2 = eVar;
                i4 |= mVarA.changed(eVar2) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                if (mVarA.P(function0)) {
                    i5 = NewHope.SENDB_BYTES;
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
            if (mVarA.e(z2, i4 & 1)) {
                if (i6 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (n1.w.P()) {
                    n1.w.Y(1325553919, i4, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.NotificationBadge (NotificationBadge.kt:35)");
                }
                if (z) {
                    mVarA.s(1647654766);
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: ij0.q2
                            public final Object invoke(Object obj) {
                                return z2.k((g3.g0) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    androidx.compose.ui.e eVarE = g3.u.e(eVar4, true, (Function1) objN);
                    zj0.a.c cVar = zj0.a.c.a;
                    i1.e0.e(v1.v.e(-1573117342, true, new Function3() { // from class: ij0.r2
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return z2.l(i, (androidx.compose.foundation.layout.v) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), androidx.compose.foundation.layout.p2.r(eVarE, cVar.b(), cVar.b(), cVar.b(), 0.0f, 8, (Object) null), v1.v.e(-1100777696, true, new Function3() { // from class: ij0.s2
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return z2.m(function0, (androidx.compose.foundation.layout.v) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, 390, 0);
                } else {
                    mVarA.s(1646061955);
                }
                mVarA.q();
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar4;
            } else {
                mVarA.n();
                eVar3 = eVar2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: ij0.t2
                    public final Object invoke(Object obj, Object obj2) {
                        return z2.n(z, i, eVar3, function0, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= KyberEngine.KyberPolyBytes;
        eVar2 = eVar;
        if ((i2 & 3072) == 0) {
            if (mVarA.P(function0)) {
                i5 = NewHope.SENDB_BYTES;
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
        if (mVarA.e(z2, i4 & 1)) {
            if (i6 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (n1.w.P()) {
                n1.w.Y(1325553919, i4, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.NotificationBadge (NotificationBadge.kt:35)");
            }
            if (z) {
                mVarA.s(1647654766);
                objN = mVarA.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: ij0.q2
                        public final Object invoke(Object obj) {
                            return z2.k((g3.g0) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                androidx.compose.ui.e eVarE2 = g3.u.e(eVar4, true, (Function1) objN);
                zj0.a.c cVar2 = zj0.a.c.a;
                i1.e0.e(v1.v.e(-1573117342, true, new Function3() { // from class: ij0.r2
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return z2.l(i, (androidx.compose.foundation.layout.v) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), androidx.compose.foundation.layout.p2.r(eVarE2, cVar2.b(), cVar2.b(), cVar2.b(), 0.0f, 8, (Object) null), v1.v.e(-1100777696, true, new Function3() { // from class: ij0.s2
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return z2.m(function0, (androidx.compose.foundation.layout.v) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, 390, 0);
            } else {
                mVarA.s(1646061955);
            }
            mVarA.q();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar4;
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: ij0.t2
                public final Object invoke(Object obj, Object obj2) {
                    return z2.n(z, i, eVar3, function0, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.F0(g0Var, true);
        g3.d0.G0(g0Var, 1.1f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(int i, androidx.compose.foundation.layout.v vVar, n1.m mVar, int i2) {
        Intrinsics.checkNotNullParameter(vVar, "$this$BadgedBox");
        if (mVar.e((i2 & 17) != 16, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1573117342, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.NotificationBadge.<anonymous> (NotificationBadge.kt:44)");
            }
            r(i, mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(Function0 function0, androidx.compose.foundation.layout.v vVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(vVar, "$this$BadgedBox");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1100777696, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.NotificationBadge.<anonymous> (NotificationBadge.kt:45)");
            }
            o(function0, mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(boolean z, int i, androidx.compose.ui.e eVar, Function0 function0, int i2, int i3, n1.m mVar, int i4) {
        j(z, i, eVar, function0, mVar, n1.b3.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    private static final void o(Function0<Unit> function0, n1.m mVar, final int i) {
        int i2;
        final Function0<Unit> function1;
        n1.m mVarA = mVar.A(-2130379682);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2130379682, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ScrollToBottomButton (NotificationBadge.kt:66)");
            }
            final ChatFeedBranding chatFeed = zj0.k.j(z7.a, mVarA, z7.b).getChatFeed();
            function1 = function0;
            l7.c(function1, (androidx.compose.ui.e) null, false, (h7) null, (f0.m) null, (androidx.compose.ui.graphics.x1) null, v1.v.e(1407330300, true, new Function2() { // from class: ij0.x2
                public final Object invoke(Object obj, Object obj2) {
                    return z2.p(chatFeed, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, (i2 & 14) | 1572864, 62);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            function1 = function0;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: ij0.y2
                public final Object invoke(Object obj, Object obj2) {
                    return z2.q(function1, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(ChatFeedBranding chatFeedBranding, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1407330300, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ScrollToBottomButton.<anonymous> (NotificationBadge.kt:71)");
            }
            androidx.compose.ui.e eVarN = androidx.compose.foundation.layout.p2.n(androidx.compose.foundation.h.d(androidx.compose.foundation.m.h(androidx.compose.foundation.layout.i3.r(androidx.compose.ui.e.a, zj0.a.e.a.h()), zj0.a.f.a.a(), chatFeedBranding.getNotificationBadgeOutline(), o0.h.g()), chatFeedBranding.getNotificationBadgeBackground(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), zj0.a.c.a.a());
            z7 z7Var = z7.a;
            int i2 = z7.b;
            p7.d(zj0.k.k(z7Var, mVar, i2).D(mVar, 0), e3.h.a(ui0.h.P, mVar, 0), eVarN, C0120v.b(chatFeedBranding.getNotificationBadgeIcon(), zj0.k.k(z7Var, mVar, i2).D(mVar, 0)), mVar, 0, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(Function0 function0, int i, n1.m mVar, int i2) {
        o(function0, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void r(final int i, n1.m mVar, final int i2) {
        int i3;
        final String strValueOf;
        n1.m mVarA = mVar.A(1345989505);
        if ((i2 & 6) == 0) {
            i3 = (mVarA.w(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (mVarA.e((i3 & 3) != 2, i3 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1345989505, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.UnreadMessageBadge (NotificationBadge.kt:51)");
            }
            if (i > 0) {
                mVarA.s(558754739);
                final String strA = e3.h.a(ui0.h.O, mVarA, 0);
                if (i >= 10) {
                    mVarA.s(710765526);
                    strValueOf = e3.h.a(ui0.h.o, mVarA, 0);
                    mVarA.q();
                } else {
                    mVarA.s(710767375);
                    mVarA.q();
                    strValueOf = String.valueOf(i);
                }
                androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
                boolean zChanged = mVarA.changed(strA) | mVarA.changed(strValueOf);
                Object objN = mVarA.N();
                if (zChanged || objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: ij0.u2
                        public final Object invoke(Object obj) {
                            return z2.s(strA, strValueOf, (g3.g0) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                androidx.compose.ui.e eVarF = g3.u.f(aVar, false, (Function1) objN, 1, (Object) null);
                z7 z7Var = z7.a;
                int i4 = z7.b;
                i1.e0.c(eVarF, zj0.k.j(z7Var, mVarA, i4).getChatFeed().getNotificationBadgeCounterBackground(), zj0.k.j(z7Var, mVarA, i4).getChatFeed().getNotificationBadgeCounterText(), v1.v.e(331202249, true, new Function3() { // from class: ij0.v2
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return z2.t(strValueOf, (androidx.compose.foundation.layout.f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, 3072, 0);
            } else {
                mVarA.s(556625473);
            }
            mVarA.q();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: ij0.w2
                public final Object invoke(Object obj, Object obj2) {
                    return z2.u(i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(String str, String str2, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str + " " + str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(String str, androidx.compose.foundation.layout.f3 f3Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$Badge");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(331202249, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.UnreadMessageBadge.<anonymous> (NotificationBadge.kt:60)");
            }
            jg.j(str, (androidx.compose.ui.e) null, 0L, (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVar, 0, 0, 262142);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(int i, int i2, n1.m mVar, int i3) {
        r(i, mVar, n1.b3.a(i2 | 1));
        return Unit.INSTANCE;
    }
}
