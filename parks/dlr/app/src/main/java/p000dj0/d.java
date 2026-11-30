package p000dj0;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.v1;
import i1.f6;
import i1.jg;
import j2.g;
import j3.g3;
import j3.o0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mg0.h0;
import n1.b3;
import n1.i0;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import n3.a0;
import n3.e0;
import n3.z;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q3.e;
import ro0.a;
import u3.h;
import u3.k;
import u3.q;
import u3.s;
import u3.u;
import vo0.b;
import x2.d0;

/* JADX INFO: renamed from: dj0.c, reason: from Kotlin metadata */
/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a)\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Llg0/d;", "model", "", "c", "(Llg0/d;Ln1/m;I)V", "", "content", "Lro0/a;", "node", "", "isHeader", "e", "(Ljava/lang/String;Lro0/a;ZLn1/m;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInternalMarkdownTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalMarkdownTable.kt\ncom/salesforce/android/smi/ui/internal/common/markdown/components/InternalMarkdownTableKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,71:1\n1869#2,2:72\n1869#2,2:111\n75#3:74\n99#4:75\n97#4,8:76\n106#4:116\n80#5,6:84\n87#5,3:99\n90#5,2:108\n94#5:115\n391#6,9:90\n400#6:110\n401#6,2:113\n4360#7,6:102\n*S KotlinDebug\n*F\n+ 1 InternalMarkdownTable.kt\ncom/salesforce/android/smi/ui/internal/common/markdown/components/InternalMarkdownTableKt\n*L\n27#1:72,2\n47#1:111,2\n42#1:74\n46#1:75\n46#1:76,8\n46#1:116\n46#1:84,6\n46#1:99,3\n46#1:108,2\n46#1:115\n46#1:90,9\n46#1:110\n46#1:113,2\n46#1:102,6\n*E\n"})
public final class d {
    public static final void c(@NotNull final lg0.d dVar, @Nullable m mVar, final int i) {
        Intrinsics.checkNotNullParameter(dVar, "model");
        m mVarA = mVar.A(288025358);
        int i2 = (i & 6) == 0 ? (mVarA.changed(dVar) ? 4 : 2) | i : i;
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(288025358, i2, -1, "com.salesforce.android.smi.ui.internal.common.markdown.components.InternalMarkdownTable (InternalMarkdownTable.kt:25)");
            }
            for (a aVar : dVar.c().getChildren()) {
                qo0.a type = aVar.getType();
                if (Intrinsics.areEqual(type, b.HEADER)) {
                    mVarA.s(411578143);
                    e(dVar.a(), aVar, true, mVarA, KyberEngine.KyberPolyBytes, 0);
                    mVarA.q();
                } else if (Intrinsics.areEqual(type, b.ROW)) {
                    mVarA.s(411580441);
                    e(dVar.a(), aVar, false, mVarA, 0, 4);
                    mVarA.q();
                } else {
                    mVarA.s(411582047);
                    mVarA.q();
                }
            }
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: dj0.a
                public final Object invoke(Object obj, Object obj2) {
                    return d.d(dVar, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(lg0.d dVar, int i, m mVar, int i2) {
        c(dVar, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:35:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:40:0x006d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00de  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:52:0x0130  */
    /* JADX WARN: Code duplicated, block: B:55:0x013c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0140  */
    /* JADX WARN: Code duplicated, block: B:61:0x016d  */
    /* JADX WARN: Code duplicated, block: B:65:0x019a  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:68:0x020d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0226  */
    /* JADX WARN: Code duplicated, block: B:74:0x0239  */
    /* JADX WARN: Code duplicated, block: B:77:0x0243  */
    /* JADX WARN: Code duplicated, block: B:78:0x0247  */
    /* JADX WARN: Code duplicated, block: B:81:0x0251  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    private static final void e(final String str, a aVar, boolean z, m mVar, final int i, final int i2) {
        String str2;
        int i3;
        a aVar2;
        boolean z2;
        boolean z3;
        boolean z4;
        w3 w3VarC;
        g3 g3VarC;
        g3 g3Var;
        int iHashCode;
        Function0 function0A;
        m mVarA;
        Function2 function2B;
        f3 f3Var;
        m mVarA2 = mVar.A(-1960828822);
        if ((i & 6) == 0) {
            str2 = str;
            i3 = (mVarA2.changed(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i3 = i;
        }
        if ((i & 48) == 0) {
            aVar2 = aVar;
            i3 |= mVarA2.P(aVar2) ? 32 : 16;
        } else {
            aVar2 = aVar;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & KyberEngine.KyberPolyBytes) == 0) {
                z2 = z;
                i3 |= mVarA2.t(z2) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA2.e(z3, i3 & 1)) {
                if (i4 != 0) {
                    z4 = false;
                } else {
                    z4 = z2;
                }
                if (w.P()) {
                    w.Y(-1960828822, i3, -1, "com.salesforce.android.smi.ui.internal.common.markdown.components.TableRow (InternalMarkdownTable.kt:40)");
                }
                if (z4) {
                    mVarA2.s(1134149548);
                    g3VarC = g3.c((g3) mVarA2.l(jg.q()), 0L, 0L, e0.b.b(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                } else {
                    mVarA2.s(1134151281);
                    g3VarC = (g3) mVarA2.l(jg.q());
                }
                mVarA2.q();
                g3Var = g3VarC;
                if (z4) {
                    mVarA2.s(797168504);
                } else {
                    mVarA2.s(1134152189);
                    f6.c((androidx.compose.ui.e) null, 0.0f, 0L, mVarA2, 0, 7);
                }
                mVarA2.q();
                androidx.compose.ui.e eVarH = i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
                d0 d0VarB = c3.b(j.a.r(zj0.a.c.a.e()), b2.e.a.l(), mVarA2, 6);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                i0 i0VarF = mVarA2.f();
                androidx.compose.ui.e eVarE = c.e(mVarA2, eVarH);
                z2.g.a aVar3 = z2.g.k0;
                function0A = aVar3.a();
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
                z4.b(mVarA, d0VarB, aVar3.e());
                z4.b(mVarA, i0VarF, aVar3.g());
                function2B = aVar3.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar3.f());
                f3Var = androidx.compose.foundation.layout.g3.a;
                mVarA2.s(-1221451642);
                for (a aVar4 : aVar2.getChildren()) {
                    if (Intrinsics.areEqual(aVar4.getType(), vo0.e.CELL)) {
                        mVarA2.s(780341590);
                        m mVar2 = mVarA2;
                        h0.b(str2, aVar4, f3.d(f3Var, androidx.compose.ui.e.a, 1.0f, false, 2, (Object) null), g3.c(g3Var, 0L, 0L, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, u3.j.b.f(), 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16744447, (Object) null), (jg0.b) null, mVar2, i3 & 14, 16);
                        mVarA2 = mVar2;
                        mVarA2.q();
                    } else {
                        mVarA2.s(780349277);
                        mVarA2.q();
                    }
                    str2 = str;
                    f3Var = f3Var;
                }
                mVarA2.q();
                mVarA2.i();
                if (z4) {
                    mVarA2.s(1134170365);
                    f6.c((androidx.compose.ui.e) null, 0.0f, 0L, mVarA2, 0, 7);
                } else {
                    mVarA2.s(797168504);
                }
                mVarA2.q();
                if (w.P()) {
                    w.X();
                }
            } else {
                mVarA2.n();
                z4 = z2;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                final a aVar5 = aVar2;
                final boolean z5 = z4;
                w3VarC.a(new Function2() { // from class: dj0.b
                    public final Object invoke(Object obj, Object obj2) {
                        return d.f(str, aVar5, z5, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= KyberEngine.KyberPolyBytes;
        z2 = z;
        if ((i3 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (mVarA2.e(z3, i3 & 1)) {
            if (i4 != 0) {
                z4 = false;
            } else {
                z4 = z2;
            }
            if (w.P()) {
                w.Y(-1960828822, i3, -1, "com.salesforce.android.smi.ui.internal.common.markdown.components.TableRow (InternalMarkdownTable.kt:40)");
            }
            if (z4) {
                mVarA2.s(1134149548);
                g3VarC = g3.c((g3) mVarA2.l(jg.q()), 0L, 0L, e0.b.b(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
            } else {
                mVarA2.s(1134151281);
                g3VarC = (g3) mVarA2.l(jg.q());
            }
            mVarA2.q();
            g3Var = g3VarC;
            if (z4) {
                mVarA2.s(1134152189);
                f6.c((androidx.compose.ui.e) null, 0.0f, 0L, mVarA2, 0, 7);
            } else {
                mVarA2.s(797168504);
            }
            mVarA2.q();
            androidx.compose.ui.e eVarH2 = i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
            d0 d0VarB2 = c3.b(j.a.r(zj0.a.c.a.e()), b2.e.a.l(), mVarA2, 6);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            i0 i0VarF2 = mVarA2.f();
            androidx.compose.ui.e eVarE2 = c.e(mVarA2, eVarH2);
            z2.g.a aVar6 = z2.g.k0;
            function0A = aVar6.a();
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
            z4.b(mVarA, d0VarB2, aVar6.e());
            z4.b(mVarA, i0VarF2, aVar6.g());
            function2B = aVar6.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE2, aVar6.f());
            f3Var = androidx.compose.foundation.layout.g3.a;
            mVarA2.s(-1221451642);
            while (r13.hasNext()) {
                if (Intrinsics.areEqual(aVar4.getType(), vo0.e.CELL)) {
                    mVarA2.s(780341590);
                    m mVar3 = mVarA2;
                    h0.b(str2, aVar4, f3.d(f3Var, androidx.compose.ui.e.a, 1.0f, false, 2, (Object) null), g3.c(g3Var, 0L, 0L, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, u3.j.b.f(), 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16744447, (Object) null), (jg0.b) null, mVar3, i3 & 14, 16);
                    mVarA2 = mVar3;
                    mVarA2.q();
                } else {
                    mVarA2.s(780349277);
                    mVarA2.q();
                }
                str2 = str;
                f3Var = f3Var;
            }
            mVarA2.q();
            mVarA2.i();
            if (z4) {
                mVarA2.s(1134170365);
                f6.c((androidx.compose.ui.e) null, 0.0f, 0L, mVarA2, 0, 7);
            } else {
                mVarA2.s(797168504);
            }
            mVarA2.q();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA2.n();
            z4 = z2;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            final a aVar7 = aVar2;
            final boolean z6 = z4;
            w3VarC.a(new Function2() { // from class: dj0.b
                public final Object invoke(Object obj, Object obj2) {
                    return d.f(str, aVar7, z6, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(String str, a aVar, boolean z, int i, int i2, m mVar, int i3) {
        e(str, aVar, z, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
