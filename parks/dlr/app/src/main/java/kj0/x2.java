package kj0;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import i1.jg;
import i1.p7;
import i1.z7;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l2.C0120v;
import n1.b3;
import n1.w3;
import n1.z4;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"", "isLocal", "", "d", "(ZLn1/m;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUnknownEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UnknownEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/UnknownEntryKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,83:1\n70#2:84\n68#2,8:85\n77#2:123\n80#3,6:93\n87#3,3:108\n90#3,2:117\n94#3:122\n80#3,6:135\n87#3,3:150\n90#3,2:159\n94#3:164\n391#4,9:99\n400#4,3:119\n391#4,9:141\n400#4,3:161\n4360#5,6:111\n4360#5,6:153\n99#6:124\n95#6,10:125\n106#6:165\n*S KotlinDebug\n*F\n+ 1 UnknownEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/UnknownEntryKt\n*L\n33#1:84\n33#1:85,8\n33#1:123\n33#1:93,6\n33#1:108,3\n33#1:117,2\n33#1:122\n49#1:135,6\n49#1:150,3\n49#1:159,2\n49#1:164\n33#1:99,9\n33#1:119,3\n49#1:141,9\n49#1:161,3\n33#1:111,6\n49#1:153,6\n49#1:124\n49#1:125,10\n49#1:165\n*E\n"})
public final class x2 {
    public static final void d(final boolean z, @Nullable n1.m mVar, final int i) {
        int i2;
        n1.m mVarA = mVar.A(-1485935873);
        if ((i & 6) == 0) {
            i2 = (mVarA.t(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1485935873, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.UnknownEntry (UnknownEntry.kt:26)");
            }
            final String strA = e3.h.a(ui0.h.J1, mVarA, 0);
            p003jj0.y0.h(null, z, "UNKNOWN_ENTRY", null, v1.v.e(-1621751877, true, new Function2() { // from class: kj0.u2
                public final Object invoke(Object obj, Object obj2) {
                    return x2.e(strA, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), null, 0.0f, false, null, v1.v.e(-1088905088, true, new Function2() { // from class: kj0.v2
                public final Object invoke(Object obj, Object obj2) {
                    return x2.f(z, strA, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, ((i2 << 3) & 112) | 805331328, 489);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: kj0.w2
                public final Object invoke(Object obj, Object obj2) {
                    return x2.g(z, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(String str, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1621751877, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.UnknownEntry.<anonymous> (UnknownEntry.kt:32)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            z7 z7Var = z7.a;
            int i2 = z7.b;
            androidx.compose.ui.e eVarD = i3.d(androidx.compose.foundation.h.d(aVar, zj0.k.j(z7Var, mVar, i2).getChatFeed().getUnknownEntryErrorIconBackground(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), 0.0f, 1, (Object) null);
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.e(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarD);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, aVar2.e());
            z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            p7.d(zj0.k.k(z7Var, mVar, i2).m(mVar, 0), str, androidx.compose.foundation.layout.p2.n(aVar, zj0.a.c.a.a()), C0120v.b(zj0.k.j(z7Var, mVar, i2).getCommon().getIconError(), zj0.k.k(z7Var, mVar, i2).m(mVar, 0)), mVar, KyberEngine.KyberPolyBytes, 0);
            mVar.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit f(boolean z, String str, n1.m mVar, int i) throws NoWhenBranchMatchedException {
        long receivedBubbleText;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1088905088, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.UnknownEntry.<anonymous> (UnknownEntry.kt:48)");
            }
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            float f = zj0.a.c.a.f();
            b2.e.a aVar = b2.e.a;
            androidx.compose.foundation.layout.j.e eVarS = jVar.s(f, aVar.k());
            b2.e.c cVarI = aVar.i();
            androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
            x2.d0 d0VarB = c3.b(eVarS, cVarI, mVar, 54);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, aVar2);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarB, aVar3.e());
            z4.b(mVarA, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar3.f());
            g3 g3Var = g3.a;
            if (z) {
                mVar.s(278484562);
                receivedBubbleText = zj0.k.j(z7.a, mVar, z7.b).getChatFeed().getSentBubbleText();
                mVar.q();
            } else {
                if (z) {
                    mVar.s(278482157);
                    mVar.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVar.s(278487126);
                receivedBubbleText = zj0.k.j(z7.a, mVar, z7.b).getChatFeed().getReceivedBubbleText();
                mVar.q();
            }
            jg.j(str, (androidx.compose.ui.e) null, receivedBubbleText, (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVar, 0, 0, 262138);
            mVar.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(boolean z, int i, n1.m mVar, int i2) {
        d(z, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
