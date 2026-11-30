package nj0;

import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import i1.z7;
import ij0.p2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import n1.b3;
import n1.i0;
import n1.w;
import n1.w3;
import n1.z4;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.jetbrains.annotations.Nullable;
import p003jj0.y0;
import v1.v;
import x2.d0;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a-\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u000f\u0010\b\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\n\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"", "isOutboundEntry", "Lx3/h;", "width", "height", "", "h", "(ZFFLn1/m;II)V", "f", "(Ln1/m;I)V", "l", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposedEntryPlaceholder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposedEntryPlaceholder.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/loading/ComposedEntryPlaceholderKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,108:1\n87#2:109\n83#2,10:110\n94#2:150\n80#3,6:120\n87#3,3:135\n90#3,2:144\n94#3:149\n80#3,6:158\n87#3,3:173\n90#3,2:182\n94#3:187\n391#4,9:126\n400#4,3:146\n391#4,9:164\n400#4,3:184\n4360#5,6:138\n4360#5,6:176\n49#6:151\n99#7,6:152\n106#7:188\n*S KotlinDebug\n*F\n+ 1 ComposedEntryPlaceholder.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/loading/ComposedEntryPlaceholderKt\n*L\n33#1:109\n33#1:110,10\n33#1:150\n33#1:120,6\n33#1:135,3\n33#1:144,2\n33#1:149\n55#1:158,6\n55#1:173,3\n55#1:182,2\n55#1:187\n33#1:126,9\n33#1:146,3\n55#1:164,9\n55#1:184,3\n33#1:138,6\n55#1:176,6\n59#1:151\n55#1:152,6\n55#1:188\n*E\n"})
public final class m {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1040250480);
        if (mVarA.e(i != 0, i & 1)) {
            if (w.P()) {
                w.Y(1040250480, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.loading.AvatarPlaceholder (ComposedEntryPlaceholder.kt:71)");
            }
            l3.a(wi0.b.c(i3.r(androidx.compose.ui.e.a, zj0.a.b.a.c()), zj0.k.j(z7.a, mVarA, z7.b).getLoading().getAvatar(), o0.h.g(), null, null, 0, 0.0f, 0, 124, null), mVarA, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: nj0.l
                public final Object invoke(Object obj, Object obj2) {
                    return m.g(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(int i, n1.m mVar, int i2) {
        f(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:56:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00db  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:68:0x0118  */
    /* JADX WARN: Code duplicated, block: B:71:0x0163  */
    public static final void h(boolean z, final float f, float f2, @Nullable n1.m mVar, final int i, final int i2) throws NoWhenBranchMatchedException {
        int i3;
        final boolean z2;
        final float f3;
        final float fG;
        final boolean z3;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        n1.m mVarA2 = mVar.A(-1473880235);
        if ((i & 6) == 0) {
            i3 = (((i2 & 1) == 0 && mVarA2.t(z)) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= mVarA2.u(f) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= KyberEngine.KyberPolyBytes;
        } else if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= mVarA2.u(f2) ? 256 : 128;
        }
        if (mVarA2.e((i3 & 147) != 146, i3 & 1)) {
            mVarA2.Q();
            if ((i & 1) == 0 || mVarA2.p()) {
                if ((i2 & 1) != 0) {
                    z = Random.Default.nextBoolean();
                    i3 &= -15;
                }
                if (i4 != 0) {
                    f = zj0.a.e.a.e();
                }
                if (i5 != 0) {
                    fG = zj0.a.e.a.g();
                    z3 = z;
                }
                mVarA2.H();
                if (w.P()) {
                    w.Y(-1473880235, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.loading.ComposedEntryPlaceholder (ComposedEntryPlaceholder.kt:31)");
                }
                androidx.compose.foundation.layout.j.f fVarR = androidx.compose.foundation.layout.j.a.r(zj0.a.c.a.e());
                androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
                d0 d0VarA = c0.a(fVarR, b2.e.a.k(), mVarA2, 6);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                i0 i0VarF = mVarA2.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, aVar);
                z2.g.a aVar2 = z2.g.k0;
                function0A = aVar2.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarA, aVar2.e());
                z4.b(mVarA, i0VarF, aVar2.g());
                function2B = aVar2.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar2.f());
                g0 g0Var = g0.a;
                p2.M(null, z3, d.a.d(), v.e(-1808815005, true, new Function2() { // from class: nj0.h
                    public final Object invoke(Object obj, Object obj2) {
                        return m.i(z3, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA2, 54), v.e(-1558713726, true, new Function2() { // from class: nj0.i
                    public final Object invoke(Object obj, Object obj2) {
                        return m.j(z3, f, fG, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA2, 54), mVarA2, ((i3 << 3) & 112) | 28032, 1);
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                f3 = fG;
                z2 = z3;
            } else {
                mVarA2.n();
                if ((i2 & 1) != 0) {
                    i3 &= -15;
                }
            }
            z3 = z;
            fG = f2;
            mVarA2.H();
            if (w.P()) {
                w.Y(-1473880235, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.loading.ComposedEntryPlaceholder (ComposedEntryPlaceholder.kt:31)");
            }
            androidx.compose.foundation.layout.j.f fVarR2 = androidx.compose.foundation.layout.j.a.r(zj0.a.c.a.e());
            androidx.compose.ui.e.a aVar3 = androidx.compose.ui.e.a;
            d0 d0VarA2 = c0.a(fVarR2, b2.e.a.k(), mVarA2, 6);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            i0 i0VarF2 = mVarA2.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, aVar3);
            z2.g.a aVar4 = z2.g.k0;
            function0A = aVar4.a();
            if (mVarA2.B() == null) {
                n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.z()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0VarA2, aVar4.e());
            z4.b(mVarA, i0VarF2, aVar4.g());
            function2B = aVar4.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE2, aVar4.f());
            g0 g0Var2 = g0.a;
            p2.M(null, z3, d.a.d(), v.e(-1808815005, true, new Function2() { // from class: nj0.h
                public final Object invoke(Object obj, Object obj2) {
                    return m.i(z3, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA2, 54), v.e(-1558713726, true, new Function2() { // from class: nj0.i
                public final Object invoke(Object obj, Object obj2) {
                    return m.j(z3, f, fG, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA2, 54), mVarA2, ((i3 << 3) & 112) | 28032, 1);
            mVarA2.i();
            if (w.P()) {
                w.X();
            }
            f3 = fG;
            z2 = z3;
        } else {
            mVarA2.n();
            z2 = z;
            f3 = f2;
        }
        final float f4 = f;
        w3 w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: nj0.j
                public final Object invoke(Object obj, Object obj2) {
                    return m.k(z2, f4, f3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit i(boolean z, n1.m mVar, int i) throws NoWhenBranchMatchedException {
        b2.e.b bVarK;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-1808815005, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.loading.ComposedEntryPlaceholder.<anonymous>.<anonymous> (ComposedEntryPlaceholder.kt:48)");
            }
            if (z) {
                bVarK = b2.e.a.j();
            } else {
                if (z) {
                    throw new NoWhenBranchMatchedException();
                }
                bVarK = b2.e.a.k();
            }
            androidx.compose.ui.e eVarH = i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
            float fC = zj0.a.b.a.c();
            zj0.a.c cVar = zj0.a.c.a;
            androidx.compose.ui.e eVarR = androidx.compose.foundation.layout.p2.r(eVarH, x3.h.h(fC + cVar.f()), cVar.e(), 0.0f, 0.0f, 12, (Object) null);
            d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.s(cVar.e(), bVarK), b2.e.a.i(), mVar, 48);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarR);
            z2.g.a aVar = z2.g.k0;
            Function0 function0A = aVar.a();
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
            z4.b(mVarA, d0VarB, aVar.e());
            z4.b(mVarA, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar.f());
            g3 g3Var = g3.a;
            l(mVar, 0);
            l(mVar, 0);
            mVar.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit j(boolean z, float f, float f2, n1.m mVar, int i) throws NoWhenBranchMatchedException {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-1558713726, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.loading.ComposedEntryPlaceholder.<anonymous>.<anonymous> (ComposedEntryPlaceholder.kt:38)");
            }
            y0.i(z, f, f2, mVar, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit k(boolean z, float f, float f2, int i, int i2, n1.m mVar, int i3) throws NoWhenBranchMatchedException {
        h(z, f, f2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void l(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1244056242);
        if (mVarA.e(i != 0, i & 1)) {
            if (w.P()) {
                w.Y(1244056242, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.loading.FooterPlaceholder (ComposedEntryPlaceholder.kt:81)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            zj0.a.e eVar = zj0.a.e.a;
            l3.a(wi0.b.c(i3.t(aVar, eVar.g(), eVar.a()), zj0.k.j(z7.a, mVarA, z7.b).getLoading().getTextPlaceholder(), o0.h.d(zj0.a.d.a.a()), null, null, 0, 0.0f, 0, 124, null), mVarA, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: nj0.k
                public final Object invoke(Object obj, Object obj2) {
                    return m.m(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(int i, n1.m mVar, int i2) {
        l(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
