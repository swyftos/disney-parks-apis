package kj0;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import bk0.ChatFeedBranding;
import com.salesforce.android.smi.network.data.domain.participant.Participant;
import i1.jg;
import i1.z7;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import n1.b3;
import n1.w3;
import n1.z4;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.jetbrains.annotations.Nullable;
import p003jj0.C0117h;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\u001a-\u0010\u0006\u001a\u00020\u00052\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u000e\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b\u000e\u0010\r\u001a\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u000f\u0010\n¨\u0006\u0010"}, d2 = {"Lui0/a$d;", "progressIndicatorModel", "queuePosition", "", "useProgressIndicatorForAgent", "", "q", "(Lui0/a$d;Lui0/a$d;ZLn1/m;II)V", "entry", "i", "(Lui0/a$d;Ln1/m;I)V", "progressIndicator", "s", "(Lui0/a$d;Lui0/a$d;Ln1/m;I)V", "l", "k", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProgressIndicatorEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProgressIndicatorEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/ProgressIndicatorEntryKt\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,180:1\n99#2:181\n96#2,9:182\n106#2:221\n99#2:267\n95#2,10:268\n106#2:309\n99#2,6:320\n106#2:356\n80#3,6:191\n87#3,3:206\n90#3,2:215\n94#3:220\n80#3,6:240\n87#3,3:255\n90#3,2:264\n80#3,6:278\n87#3,3:293\n90#3,2:302\n94#3:308\n94#3:312\n80#3,6:326\n87#3,3:341\n90#3,2:350\n94#3:355\n391#4,9:197\n400#4,3:217\n391#4,9:246\n400#4:266\n391#4,9:284\n400#4:304\n401#4,2:306\n401#4,2:310\n391#4,9:332\n400#4,3:352\n4360#5,6:209\n4360#5,6:258\n4360#5,6:296\n4360#5,6:344\n1878#6,3:222\n774#6:357\n865#6,2:358\n1563#6:360\n1634#6,3:361\n1282#7,6:225\n1282#7,6:314\n87#8:231\n85#8,8:232\n94#8:313\n1#9:305\n*S KotlinDebug\n*F\n+ 1 ProgressIndicatorEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/ProgressIndicatorEntryKt\n*L\n47#1:181\n47#1:182,9\n47#1:221\n104#1:267\n104#1:268,10\n104#1:309\n138#1:320,6\n138#1:356\n47#1:191,6\n47#1:206,3\n47#1:215,2\n47#1:220\n87#1:240,6\n87#1:255,3\n87#1:264,2\n104#1:278,6\n104#1:293,3\n104#1:302,2\n104#1:308\n87#1:312\n138#1:326,6\n138#1:341,3\n138#1:350,2\n138#1:355\n47#1:197,9\n47#1:217,3\n87#1:246,9\n87#1:266\n104#1:284,9\n104#1:304\n104#1:306,2\n87#1:310,2\n138#1:332,9\n138#1:352,3\n47#1:209,6\n87#1:258,6\n104#1:296,6\n138#1:344,6\n61#1:222,3\n173#1:357\n173#1:358,2\n174#1:360\n174#1:361,3\n89#1:225,6\n141#1:314,6\n87#1:231\n87#1:232,8\n87#1:313\n*E\n"})
public final class o1 {
    private static final void i(final ui0.a.d dVar, n1.m mVar, final int i) {
        int i2;
        Iterator it;
        int i3;
        int i4;
        n1.m mVarA = mVar.A(-463153669);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(dVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i5 = 0;
        int i6 = 1;
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-463153669, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.EllipsesTypingIndicator (ProgressIndicatorEntry.kt:59)");
            }
            mVarA.s(1585926505);
            Iterator it2 = CollectionsKt.take(dVar.a(), 4).iterator();
            int i7 = 0;
            while (it2.hasNext()) {
                Object next = it2.next();
                int i8 = i7 + 1;
                if (i7 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Participant participant = (Participant) next;
                if (i7 < 0 || i7 >= 3) {
                    it = it2;
                    i3 = i5;
                    i4 = i6;
                    if (i7 == 3) {
                        mVarA.s(-1725406146);
                        p004xi0.q1.G(0.0f, mVarA, i3, i4);
                        mVarA.q();
                    } else {
                        mVarA.s(-1725404757);
                        mVarA.q();
                    }
                } else {
                    mVarA.s(-1725408946);
                    it = it2;
                    i4 = i6;
                    i3 = i5;
                    p004xi0.q1.D(participant.getDisplayName(), participant.getRoleType(), false, 0.0f, null, 0L, 0L, false, mVarA, 0, 252);
                    mVarA.q();
                }
                i6 = i4;
                i5 = i3;
                i7 = i8;
                it2 = it;
            }
            mVarA.q();
            p003jj0.y0.h(androidx.compose.foundation.layout.p2.r(androidx.compose.ui.e.a, zj0.a.c.a.e(), 0.0f, 0.0f, 0.0f, 14, (Object) null), false, dVar.getEntryId(), null, null, null, zj0.a.a.a(), false, null, y.a.b(), mVarA, 806879286, 440);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: kj0.l1
                public final Object invoke(Object obj, Object obj2) {
                    return o1.j(dVar, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(ui0.a.d dVar, int i, n1.m mVar, int i2) {
        i(dVar, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void k(final ui0.a.d dVar, n1.m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        n1.m mVar2;
        float fA;
        n1.m mVarA = mVar.A(908419708);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(dVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(908419708, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.ProgressIndicator (ProgressIndicatorEntry.kt:133)");
            }
            ChatFeedBranding chatFeed = zj0.k.j(z7.a, mVarA, z7.b).getChatFeed();
            int i3 = i2 & 14;
            final String strA = l2.b.a(dVar, mVarA, i3);
            if (strA == null) {
                strA = l2.k.a(StringCompanionObject.INSTANCE);
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            boolean zChanged = mVarA.changed(strA);
            Object objN = mVarA.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: kj0.m1
                    public final Object invoke(Object obj) {
                        return o1.o(strA, (g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarC = g3.u.c(aVar, (Function1) objN);
            boolean isActive = dVar.getIsActive();
            if (isActive) {
                fA = zj0.a.c.a.e();
            } else {
                if (isActive) {
                    throw new NoWhenBranchMatchedException();
                }
                fA = zj0.a.f.a.a();
            }
            androidx.compose.ui.e eVarH = i3.h(androidx.compose.foundation.layout.p2.p(eVarC, 0.0f, fA, 1, (Object) null), 0.0f, 1, (Object) null);
            x2.d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.r(zj0.a.c.a.f()), b2.e.a.i(), mVarA, 54);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarH);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarB, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            g3 g3Var = g3.a;
            C0117h.d(0, mVarA, 0, 1);
            mVar2 = mVarA;
            jg.j(l2.b.d(dVar, mVarA, i3), (androidx.compose.ui.e) null, chatFeed.getProgressIndicatorText(), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, j3.g3.d.a(), mVar2, 0, 12582912, 131066);
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: kj0.n1
                public final Object invoke(Object obj, Object obj2) {
                    return o1.p(dVar, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void l(final ui0.a.d dVar, final ui0.a.d dVar2, n1.m mVar, final int i) {
        int i2;
        n1.m mVarA = mVar.A(868581081);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(dVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(dVar2) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(868581081, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.ProgressIndicator (ProgressIndicatorEntry.kt:119)");
            }
            boolean z = (dVar != null && dVar.getIsActive()) || (dVar2 != null && dVar2.getIsActive());
            wi0.e eVar = wi0.e.a;
            z.d.g(z, (androidx.compose.ui.e) null, wi0.e.h(eVar, 500, 0, r1, null), wi0.e.n(eVar, 500, 0, 2, null), (String) null, v1.v.e(345161137, true, new Function3() { // from class: kj0.h1
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return o1.m(dVar, dVar2, (z.e) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, 196608, 18);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: kj0.i1
                public final Object invoke(Object obj, Object obj2) {
                    return o1.n(dVar, dVar2, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit m(ui0.a.d dVar, ui0.a.d dVar2, z.e eVar, n1.m mVar, int i) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(eVar, "$this$AnimatedVisibility");
        if (n1.w.P()) {
            n1.w.Y(345161137, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.ProgressIndicator.<anonymous> (ProgressIndicatorEntry.kt:125)");
        }
        if (dVar == null || !dVar.getIsActive()) {
            if (dVar2 == null || !dVar2.getIsActive()) {
                mVar.s(538240977);
            } else {
                mVar.s(987375761);
                k(dVar2, mVar, 0);
            }
            mVar.q();
        } else {
            mVar.s(987373077);
            k(dVar, mVar, 0);
            mVar.q();
        }
        if (n1.w.P()) {
            n1.w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(ui0.a.d dVar, ui0.a.d dVar2, int i, n1.m mVar, int i2) {
        l(dVar, dVar2, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        g3.d0.l0(g0Var, g3.g.b.a());
        g3.d0.v0(g0Var, str);
        g3.d0.f0(g0Var, str);
        g3.d0.G0(g0Var, Float.MAX_VALUE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit p(ui0.a.d dVar, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        k(dVar, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void q(@Nullable final ui0.a.d dVar, @Nullable final ui0.a.d dVar2, boolean z, @Nullable n1.m mVar, final int i, final int i2) throws NoWhenBranchMatchedException {
        int i3;
        n1.m mVarA = mVar.A(-1616443489);
        if ((i & 6) == 0) {
            i3 = (mVarA.P(dVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(dVar2) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= KyberEngine.KyberPolyBytes;
        } else if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= mVarA.t(z) ? 256 : 128;
        }
        boolean z2 = false;
        if (mVarA.e((i3 & 147) != 146, i3 & 1)) {
            if (i4 != 0) {
                z = true;
            }
            if (n1.w.P()) {
                n1.w.Y(-1616443489, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.ProgressIndicatorEntry (ProgressIndicatorEntry.kt:45)");
            }
            androidx.compose.ui.e eVarH = i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
            x2.d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.l(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarH);
            z2.g.a aVar = z2.g.k0;
            Function0 function0A = aVar.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarB, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar.f());
            g3 g3Var = g3.a;
            if (!z && dVar != null && l2.b.c(dVar) && dVar.c()) {
                z2 = true;
            }
            if (z2) {
                mVarA.s(1414303697);
                s(dVar, dVar2, mVarA, i3 & 126);
                mVarA.q();
            } else {
                if (z2) {
                    mVarA.s(1414297244);
                    mVarA.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVarA.s(1414306131);
                l(dVar, dVar2, mVarA, i3 & 126);
                mVarA.q();
            }
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        final boolean z3 = z;
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: kj0.g1
                public final Object invoke(Object obj, Object obj2) {
                    return o1.r(dVar, dVar2, z3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit r(ui0.a.d dVar, ui0.a.d dVar2, boolean z, int i, int i2, n1.m mVar, int i3) throws NoWhenBranchMatchedException {
        q(dVar, dVar2, z, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void s(final ui0.a.d dVar, final ui0.a.d dVar2, n1.m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        final String strG;
        float fA;
        n1.m mVarA = mVar.A(146151631);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(dVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(dVar2) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(146151631, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.TypingIndicator (ProgressIndicatorEntry.kt:83)");
            }
            if (dVar == null) {
                mVarA.s(-1093408558);
                mVarA.q();
                strG = null;
            } else {
                mVarA.s(-1282197233);
                strG = l2.b.g(dVar, mVarA, i2 & 14);
                mVarA.q();
            }
            if (strG == null) {
                strG = l2.k.a(StringCompanionObject.INSTANCE);
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarH = i3.h(aVar, 0.0f, 1, (Object) null);
            boolean zChanged = mVarA.changed(strG);
            Object objN = mVarA.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: kj0.j1
                    public final Object invoke(Object obj) {
                        return o1.t(strG, (g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarC = g3.u.c(eVarH, (Function1) objN);
            boolean z = dVar != null && dVar.getIsActive();
            if (z) {
                fA = zj0.a.c.a.e();
            } else {
                if (z) {
                    throw new NoWhenBranchMatchedException();
                }
                fA = zj0.a.f.a.a();
            }
            androidx.compose.ui.e eVarP = androidx.compose.foundation.layout.p2.p(eVarC, 0.0f, fA, 1, (Object) null);
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            zj0.a.c cVar = zj0.a.c.a;
            androidx.compose.foundation.layout.j.f fVarR = jVar.r(cVar.f());
            b2.e.a aVar2 = b2.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(fVarR, aVar2.k(), mVarA, 6);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarP);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            x2.d0 d0VarB = c3.b(jVar.r(cVar.e()), aVar2.a(), mVarA, 54);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, aVar);
            Function0 function0A2 = aVar3.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            n1.m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarB, aVar3.e());
            z4.b(mVarA3, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar3.f());
            g3 g3Var = g3.a;
            if (dVar == null) {
                mVarA.s(-1958336474);
            } else {
                mVarA.s(-1958336473);
                i(dVar, mVarA, i2 & 14);
            }
            mVarA.q();
            mVarA.i();
            if (dVar2 == null || !dVar2.getIsActive()) {
                mVarA.s(-1308913859);
            } else {
                mVarA.s(-1303873755);
                k(dVar2, mVarA, (i2 >> 3) & 14);
            }
            mVarA.q();
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: kj0.k1
                public final Object invoke(Object obj, Object obj2) {
                    return o1.u(dVar, dVar2, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        g3.d0.l0(g0Var, g3.g.b.a());
        g3.d0.v0(g0Var, str);
        g3.d0.f0(g0Var, str);
        g3.d0.G0(g0Var, Float.MAX_VALUE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit u(ui0.a.d dVar, ui0.a.d dVar2, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        s(dVar, dVar2, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
