package kj0;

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
import org.bouncycastle.i18n.MessageBundle;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "entryId", MessageBundle.TITLE_ENTRY, "", "isEnabled", "", "d", "(Ljava/lang/String;Ljava/lang/String;ZLn1/m;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFormMessageEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FormMessageEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/FormMessageEntryKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,77:1\n70#2:78\n68#2,8:79\n77#2:117\n80#3,6:87\n87#3,3:102\n90#3,2:111\n94#3:116\n391#4,9:93\n400#4,3:113\n4360#5,6:105\n*S KotlinDebug\n*F\n+ 1 FormMessageEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/FormMessageEntryKt\n*L\n43#1:78\n43#1:79,8\n43#1:117\n43#1:87,6\n43#1:102,3\n43#1:111,2\n43#1:116\n43#1:93,9\n43#1:113,3\n43#1:105,6\n*E\n"})
public final class h0 {
    public static final void d(@NotNull final String str, @NotNull final String str2, final boolean z, @Nullable n1.m mVar, final int i) {
        int i2;
        final long iconDisabled;
        final long formCellIconDisabled;
        Intrinsics.checkNotNullParameter(str, "entryId");
        Intrinsics.checkNotNullParameter(str2, MessageBundle.TITLE_ENTRY);
        n1.m mVarA = mVar.A(1314445951);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(str2) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= mVarA.t(z) ? 256 : 128;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1314445951, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.FormMessageEntry (FormMessageEntry.kt:26)");
            }
            if (z) {
                mVarA.s(462180013);
                iconDisabled = zj0.k.j(z7.a, mVarA, z7.b).getCommon().getIconBackground();
                mVarA.q();
            } else {
                if (z) {
                    mVarA.s(462177948);
                    mVarA.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVarA.s(462182123);
                iconDisabled = zj0.k.j(z7.a, mVarA, z7.b).getCommon().getIconDisabled();
                mVarA.q();
            }
            if (z) {
                mVarA.s(462186125);
                formCellIconDisabled = zj0.k.j(z7.a, mVarA, z7.b).getCommon().getIconForeground();
                mVarA.q();
            } else {
                if (z) {
                    mVarA.s(462184066);
                    mVarA.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVarA.s(462188179);
                formCellIconDisabled = zj0.k.j(z7.a, mVarA, z7.b).getForm().getFormCellIconDisabled();
                mVarA.q();
            }
            p003jj0.y0.h(null, false, str, null, v1.v.e(80740923, true, new Function2() { // from class: kj0.e0
                public final Object invoke(Object obj, Object obj2) {
                    return h0.e(iconDisabled, formCellIconDisabled, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), null, 0.0f, false, null, v1.v.e(-1841592000, true, new Function2() { // from class: kj0.f0
                public final Object invoke(Object obj, Object obj2) {
                    return h0.f(str2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, ((i2 << 6) & 896) | 805330992, 489);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: kj0.g0
                public final Object invoke(Object obj, Object obj2) {
                    return h0.g(str, str2, z, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(long j, long j2, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(80740923, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.FormMessageEntry.<anonymous> (FormMessageEntry.kt:42)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarD = i3.d(androidx.compose.foundation.h.d(aVar, j, (androidx.compose.ui.graphics.x1) null, 2, (Object) null), 0.0f, 1, (Object) null);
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
            androidx.compose.ui.e eVarN = androidx.compose.foundation.layout.p2.n(aVar, zj0.a.c.a.a());
            z7 z7Var = z7.a;
            int i2 = z7.b;
            p7.d(zj0.k.k(z7Var, mVar, i2).w(mVar, 0), (String) null, eVarN, C0120v.b(j2, zj0.k.k(z7Var, mVar, i2).w(mVar, 0)), mVar, 432, 0);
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
    public static final Unit f(String str, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1841592000, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.FormMessageEntry.<anonymous> (FormMessageEntry.kt:60)");
            }
            jg.j(str, (androidx.compose.ui.e) null, 0L, (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, z7.a.e(mVar, z7.b).e(), mVar, 0, 0, 131070);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(String str, String str2, boolean z, int i, n1.m mVar, int i2) {
        d(str, str2, z, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
