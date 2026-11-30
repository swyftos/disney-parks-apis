package lj0;

import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.u;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import i1.jg;
import i1.z7;
import j3.g3;
import j3.o0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg0.p;
import n1.b3;
import n1.h0;
import n1.i0;
import n1.m;
import n1.w;
import n1.w3;
import n1.x2;
import n1.z4;
import n3.a0;
import n3.e0;
import n3.z;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p004xi0.w2;
import u3.s;
import ui0.l;
import v1.v;
import x2.d0;
import z2.g;
import zj0.k;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a;\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "", "content", "Lkotlin/Function0;", "", "onDismiss", "Llj0/a;", "colors", "d", "(Landroidx/compose/ui/e;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Llj0/a;Ln1/m;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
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
    public static final void d(@Nullable androidx.compose.ui.e eVar, @Nullable final String str, @NotNull final Function0<Unit> function0, @Nullable FallbackMessageColors fallbackMessageColors, @Nullable m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        FallbackMessageColors fallbackMessageColors2;
        final androidx.compose.ui.e eVar3;
        final FallbackMessageColors fallbackMessageColors3;
        androidx.compose.ui.e eVar4;
        final FallbackMessageColors fallbackMessageColorsA;
        l lVar;
        Unit unit;
        int iHashCode;
        Function0 function0A;
        m mVarA;
        Function2 function2B;
        int iHashCode2;
        Function0 function0A2;
        m mVarA2;
        Function2 function2B2;
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        m mVarA3 = mVar.A(-821104207);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA3.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA3.changed(str) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= mVarA3.P(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                fallbackMessageColors2 = fallbackMessageColors;
                int i5 = mVarA3.changed(fallbackMessageColors2) ? NewHope.SENDB_BYTES : 1024;
                i3 |= i5;
            } else {
                fallbackMessageColors2 = fallbackMessageColors;
            }
            i3 |= i5;
        } else {
            fallbackMessageColors2 = fallbackMessageColors;
        }
        if (mVarA3.e((i3 & 1171) != 1170, i3 & 1)) {
            mVarA3.Q();
            if ((i & 1) == 0 || mVarA3.p()) {
                androidx.compose.ui.e eVar5 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    eVar4 = eVar5;
                    fallbackMessageColorsA = b.a.a(mVarA3, 6);
                } else {
                    eVar4 = eVar5;
                }
                mVarA3.H();
                if (w.P()) {
                    w.Y(-821104207, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.fallbackmessage.FallbackMessageDialog (FallbackMessageDialog.kt:35)");
                }
                lVar = (l) mVarA3.l(w2.c());
                unit = null;
                if (str == null) {
                    mVarA3.s(-1676378262);
                    mVarA3.q();
                } else {
                    mVarA3.s(-1676378261);
                    androidx.compose.ui.e eVarF = i3.f(p2.n(h.d(eVar4, fallbackMessageColorsA.getContainerColor(), (x1) null, 2, (Object) null), zj0.a.c.a.b()), 0.0f, 1, (Object) null);
                    b2.e.a aVar = b2.e.a;
                    d0 d0VarA = c0.a(j.a.k(), aVar.g(), mVarA3, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                    i0 i0VarF = mVarA3.f();
                    androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA3, eVarF);
                    g.a aVar2 = g.k0;
                    function0A = aVar2.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    z4.b(mVarA, d0VarA, aVar2.e());
                    z4.b(mVarA, i0VarF, aVar2.g());
                    function2B = aVar2.b();
                    if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE, aVar2.f());
                    androidx.compose.ui.e eVarA = g0.a.a(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), 1.0f, true);
                    d0 d0VarI = q.i(aVar.e(), false);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                    i0 i0VarF2 = mVarA3.f();
                    androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA3, eVarA);
                    function0A2 = aVar2.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = z4.a(mVarA3);
                    z4.b(mVarA2, d0VarI, aVar2.e());
                    z4.b(mVarA2, i0VarF2, aVar2.g());
                    function2B2 = aVar2.b();
                    if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE2, aVar2.f());
                    androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
                    lVar.b(str, v.e(-131744656, true, new Function2() { // from class: lj0.c
                        public final Object invoke(Object obj, Object obj2) {
                            return f.e(fallbackMessageColorsA, str, (m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA3, 54), mVarA3, ((i3 >> 3) & 14) | 48);
                    mVarA3.i();
                    p004xi0.d.d(null, e3.h.a(ui0.h.I, mVarA3, 0), false, fallbackMessageColorsA.getLeaveButtonColors(), b.a.b(mVarA3, 6), null, u.a(zj0.a.f.a.a(), k.j(z7.a, mVarA3, z7.b).getCommon().getButtonBorder()), false, null, function0, mVarA3, (i3 << 21) & 1879048192, 421);
                    mVarA3.i();
                    mVarA3.q();
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    function0.invoke();
                }
                if (w.P()) {
                    w.X();
                }
                fallbackMessageColors3 = fallbackMessageColorsA;
                eVar3 = eVar4;
            } else {
                mVarA3.n();
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
                eVar4 = eVar2;
            }
            fallbackMessageColorsA = fallbackMessageColors2;
            mVarA3.H();
            if (w.P()) {
                w.Y(-821104207, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.fallbackmessage.FallbackMessageDialog (FallbackMessageDialog.kt:35)");
            }
            lVar = (l) mVarA3.l(w2.c());
            unit = null;
            if (str == null) {
                mVarA3.s(-1676378262);
                mVarA3.q();
            } else {
                mVarA3.s(-1676378261);
                androidx.compose.ui.e eVarF2 = i3.f(p2.n(h.d(eVar4, fallbackMessageColorsA.getContainerColor(), (x1) null, 2, (Object) null), zj0.a.c.a.b()), 0.0f, 1, (Object) null);
                b2.e.a aVar3 = b2.e.a;
                d0 d0VarA2 = c0.a(j.a.k(), aVar3.g(), mVarA3, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                i0 i0VarF3 = mVarA3.f();
                androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA3, eVarF2);
                g.a aVar4 = g.k0;
                function0A = aVar4.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                z4.b(mVarA, d0VarA2, aVar4.e());
                z4.b(mVarA, i0VarF3, aVar4.g());
                function2B = aVar4.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE3, aVar4.f());
                androidx.compose.ui.e eVarA2 = g0.a.a(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), 1.0f, true);
                d0 d0VarI2 = q.i(aVar3.e(), false);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                i0 i0VarF4 = mVarA3.f();
                androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA3, eVarA2);
                function0A2 = aVar4.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A2);
                } else {
                    mVarA3.g();
                }
                mVarA2 = z4.a(mVarA3);
                z4.b(mVarA2, d0VarI2, aVar4.e());
                z4.b(mVarA2, i0VarF4, aVar4.g());
                function2B2 = aVar4.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE4, aVar4.f());
                androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.a;
                lVar.b(str, v.e(-131744656, true, new Function2() { // from class: lj0.c
                    public final Object invoke(Object obj, Object obj2) {
                        return f.e(fallbackMessageColorsA, str, (m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA3, 54), mVarA3, ((i3 >> 3) & 14) | 48);
                mVarA3.i();
                p004xi0.d.d(null, e3.h.a(ui0.h.I, mVarA3, 0), false, fallbackMessageColorsA.getLeaveButtonColors(), b.a.b(mVarA3, 6), null, u.a(zj0.a.f.a.a(), k.j(z7.a, mVarA3, z7.b).getCommon().getButtonBorder()), false, null, function0, mVarA3, (i3 << 21) & 1879048192, 421);
                mVarA3.i();
                mVarA3.q();
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                function0.invoke();
            }
            if (w.P()) {
                w.X();
            }
            fallbackMessageColors3 = fallbackMessageColorsA;
            eVar3 = eVar4;
        } else {
            mVarA3.n();
            eVar3 = eVar2;
            fallbackMessageColors3 = fallbackMessageColors2;
        }
        w3 w3VarC = mVarA3.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: lj0.d
                public final Object invoke(Object obj, Object obj2) {
                    return f.g(eVar3, str, function0, fallbackMessageColors3, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(FallbackMessageColors fallbackMessageColors, final String str, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-131744656, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.fallbackmessage.FallbackMessageDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FallbackMessageDialog.kt:55)");
            }
            h0.c(jg.q().d(g3.c(b.a.b(mVar, 6), fallbackMessageColors.getContentColor(), 0L, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, u3.j.b.a(), 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16744446, (Object) null)), v.e(1957908784, true, new Function2() { // from class: lj0.e
                public final Object invoke(Object obj, Object obj2) {
                    return f.f(str, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, x2.i | 48);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(String str, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(1957908784, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.fallbackmessage.FallbackMessageDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FallbackMessageDialog.kt:63)");
            }
            p.e(null, str, null, null, null, null, mVar, 0, 61);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(androidx.compose.ui.e eVar, String str, Function0 function0, FallbackMessageColors fallbackMessageColors, int i, int i2, m mVar, int i3) {
        d(eVar, str, function0, fallbackMessageColors, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
