package kj0;

import androidx.compose.foundation.layout.i3;
import i1.jg;
import i1.z7;
import j3.g3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.bouncycastle.i18n.TextBundle;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a7\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"", TextBundle.TEXT_ENTRY, "Landroidx/compose/ui/e;", "modifier", "secondaryText", "Landroidx/compose/foundation/layout/s2;", "contentPadding", "", "d", "(Ljava/lang/String;Landroidx/compose/ui/e;Ljava/lang/String;Landroidx/compose/foundation/layout/s2;Ln1/m;II)V", "f", "(Ljava/lang/String;Ln1/m;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSystemMessageTextEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SystemMessageTextEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/SystemMessageTextEntryKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,67:1\n87#2:68\n84#2,9:69\n87#2,6:105\n94#2:142\n94#2:146\n80#3,6:78\n87#3,3:93\n90#3,2:102\n80#3,6:111\n87#3,3:126\n90#3,2:135\n94#3:141\n94#3:145\n391#4,9:84\n400#4:104\n391#4,9:117\n400#4:137\n401#4,2:139\n401#4,2:143\n4360#5,6:96\n4360#5,6:129\n1#6:138\n*S KotlinDebug\n*F\n+ 1 SystemMessageTextEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/SystemMessageTextEntryKt\n*L\n30#1:68\n30#1:69,9\n31#1:105,6\n31#1:142\n30#1:146\n30#1:78,6\n30#1:93,3\n30#1:102,2\n31#1:111,6\n31#1:126,3\n31#1:135,2\n31#1:141\n30#1:145\n30#1:84,9\n30#1:104\n31#1:117,9\n31#1:137\n31#1:139,2\n30#1:143,2\n30#1:96,6\n31#1:129,6\n*E\n"})
public final class k2 {
    /* JADX WARN: Code duplicated, block: B:100:0x020e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0213  */
    /* JADX WARN: Code duplicated, block: B:105:0x021e  */
    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x0046  */
    /* JADX WARN: Code duplicated, block: B:27:0x004a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0052  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0060  */
    /* JADX WARN: Code duplicated, block: B:38:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x006b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0071  */
    /* JADX WARN: Code duplicated, block: B:45:0x007b  */
    /* JADX WARN: Code duplicated, block: B:46:0x007d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0086  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:74:0x010a  */
    /* JADX WARN: Code duplicated, block: B:75:0x010e  */
    /* JADX WARN: Code duplicated, block: B:78:0x012d  */
    /* JADX WARN: Code duplicated, block: B:80:0x013b  */
    /* JADX WARN: Code duplicated, block: B:83:0x0191  */
    /* JADX WARN: Code duplicated, block: B:86:0x019d  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:97:0x01f4  */
    public static final void d(@NotNull final String str, @Nullable androidx.compose.ui.e eVar, @Nullable String str2, @Nullable androidx.compose.foundation.layout.s2 s2Var, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        int i4;
        String str3;
        int i5;
        androidx.compose.foundation.layout.s2 s2VarF;
        boolean z;
        androidx.compose.ui.e eVar3;
        final String str4;
        w3 w3VarC;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        int iHashCode2;
        Function0 function0A2;
        n1.m mVarA2;
        Function2 function2B2;
        Intrinsics.checkNotNullParameter(str, TextBundle.TEXT_ENTRY);
        n1.m mVarA3 = mVar.A(-432452573);
        if ((i & 6) == 0) {
            i3 = (mVarA3.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                eVar2 = eVar;
                i3 |= mVarA3.changed(eVar2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & KyberEngine.KyberPolyBytes) == 0) {
                    str3 = str2;
                    if (mVarA3.changed(str3)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i & 3072) == 0) {
                    if ((i2 & 8) == 0) {
                        s2VarF = s2Var;
                        int i7 = mVarA3.changed(s2VarF) ? NewHope.SENDB_BYTES : 1024;
                        i3 |= i7;
                    } else {
                        s2VarF = s2Var;
                    }
                    i3 |= i7;
                } else {
                    s2VarF = s2Var;
                }
                if ((i3 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA3.e(z, i3 & 1)) {
                    mVarA3.Q();
                    if ((i & 1) != 0 || mVarA3.p()) {
                        if (i6 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i4 != 0) {
                            str3 = null;
                        }
                        if ((i2 & 8) != 0) {
                            zj0.a.c cVar = zj0.a.c.a;
                            i3 &= -7169;
                            s2VarF = androidx.compose.foundation.layout.p2.f(cVar.d(), cVar.f());
                        }
                    } else {
                        mVarA3.n();
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                        }
                        eVar3 = eVar2;
                    }
                    mVarA3.H();
                    if (n1.w.P()) {
                        n1.w.Y(-432452573, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.SystemMessageTextEntry (SystemMessageTextEntry.kt:28)");
                    }
                    androidx.compose.ui.e eVarH = i3.h(eVar3, 0.0f, 1, (Object) null);
                    androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
                    androidx.compose.foundation.layout.j.m mVarK = jVar.k();
                    b2.e.a aVar = b2.e.a;
                    x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(mVarK, aVar.k(), mVarA3, 0);
                    iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF = mVarA3.f();
                    androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA3, eVarH);
                    z2.g.a aVar2 = z2.g.k0;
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
                    androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                    androidx.compose.ui.e eVarL = androidx.compose.foundation.layout.p2.l(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), s2VarF);
                    x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(jVar.t(zj0.a.c.a.f(), aVar.i()), aVar.g(), mVarA3, 54);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF2 = mVarA3.f();
                    androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA3, eVarL);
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
                    z4.b(mVarA2, d0VarA2, aVar2.e());
                    z4.b(mVarA2, i0VarF2, aVar2.g());
                    function2B2 = aVar2.b();
                    if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE2, aVar2.f());
                    f(str, mVarA3, i3 & 14);
                    if (str3 == null) {
                        mVarA3.s(1743060817);
                    } else {
                        mVarA3.s(1743060818);
                        f(str3, mVarA3, (i3 >> 6) & 14);
                    }
                    mVarA3.q();
                    mVarA3.i();
                    mVarA3.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                } else {
                    mVarA3.n();
                    eVar3 = eVar2;
                }
                str4 = str3;
                w3VarC = mVarA3.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar4 = eVar3;
                    final androidx.compose.foundation.layout.s2 s2Var2 = s2VarF;
                    w3VarC.a(new Function2() { // from class: kj0.h2
                        public final Object invoke(Object obj, Object obj2) {
                            return k2.e(str, eVar4, str4, s2Var2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= KyberEngine.KyberPolyBytes;
            str3 = str2;
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    s2VarF = s2Var;
                    if (mVarA3.changed(s2VarF)) {
                    }
                    i3 |= i7;
                } else {
                    s2VarF = s2Var;
                }
                i3 |= i7;
            } else {
                s2VarF = s2Var;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA3.e(z, i3 & 1)) {
                mVarA3.Q();
                if ((i & 1) != 0) {
                    if (i6 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i4 != 0) {
                        str3 = null;
                    }
                    if ((i2 & 8) != 0) {
                        zj0.a.c cVar2 = zj0.a.c.a;
                        i3 &= -7169;
                        s2VarF = androidx.compose.foundation.layout.p2.f(cVar2.d(), cVar2.f());
                    }
                } else {
                    if (i6 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i4 != 0) {
                        str3 = null;
                    }
                    if ((i2 & 8) != 0) {
                        zj0.a.c cVar3 = zj0.a.c.a;
                        i3 &= -7169;
                        s2VarF = androidx.compose.foundation.layout.p2.f(cVar3.d(), cVar3.f());
                    }
                }
                mVarA3.H();
                if (n1.w.P()) {
                    n1.w.Y(-432452573, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.SystemMessageTextEntry (SystemMessageTextEntry.kt:28)");
                }
                androidx.compose.ui.e eVarH2 = i3.h(eVar3, 0.0f, 1, (Object) null);
                androidx.compose.foundation.layout.j jVar2 = androidx.compose.foundation.layout.j.a;
                androidx.compose.foundation.layout.j.m mVarK2 = jVar2.k();
                b2.e.a aVar3 = b2.e.a;
                x2.d0 d0VarA3 = androidx.compose.foundation.layout.c0.a(mVarK2, aVar3.k(), mVarA3, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF3 = mVarA3.f();
                androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA3, eVarH2);
                z2.g.a aVar4 = z2.g.k0;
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
                z4.b(mVarA, d0VarA3, aVar4.e());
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
                androidx.compose.foundation.layout.g0 g0Var2 = androidx.compose.foundation.layout.g0.a;
                androidx.compose.ui.e eVarL2 = androidx.compose.foundation.layout.p2.l(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), s2VarF);
                x2.d0 d0VarA4 = androidx.compose.foundation.layout.c0.a(jVar2.t(zj0.a.c.a.f(), aVar3.i()), aVar3.g(), mVarA3, 54);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF4 = mVarA3.f();
                androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA3, eVarL2);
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
                z4.b(mVarA2, d0VarA4, aVar4.e());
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
                f(str, mVarA3, i3 & 14);
                if (str3 == null) {
                    mVarA3.s(1743060817);
                } else {
                    mVarA3.s(1743060818);
                    f(str3, mVarA3, (i3 >> 6) & 14);
                }
                mVarA3.q();
                mVarA3.i();
                mVarA3.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
            } else {
                mVarA3.n();
                eVar3 = eVar2;
            }
            str4 = str3;
            w3VarC = mVarA3.C();
            if (w3VarC != null) {
                final androidx.compose.ui.e eVar5 = eVar3;
                final androidx.compose.foundation.layout.s2 s2Var3 = s2VarF;
                w3VarC.a(new Function2() { // from class: kj0.h2
                    public final Object invoke(Object obj, Object obj2) {
                        return k2.e(str, eVar5, str4, s2Var3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        eVar2 = eVar;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & KyberEngine.KyberPolyBytes) == 0) {
                str3 = str2;
                if (mVarA3.changed(str3)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    s2VarF = s2Var;
                    if (mVarA3.changed(s2VarF)) {
                    }
                    i3 |= i7;
                } else {
                    s2VarF = s2Var;
                }
                i3 |= i7;
            } else {
                s2VarF = s2Var;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA3.e(z, i3 & 1)) {
                mVarA3.Q();
                if ((i & 1) != 0) {
                    if (i6 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i4 != 0) {
                        str3 = null;
                    }
                    if ((i2 & 8) != 0) {
                        zj0.a.c cVar4 = zj0.a.c.a;
                        i3 &= -7169;
                        s2VarF = androidx.compose.foundation.layout.p2.f(cVar4.d(), cVar4.f());
                    }
                } else {
                    if (i6 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i4 != 0) {
                        str3 = null;
                    }
                    if ((i2 & 8) != 0) {
                        zj0.a.c cVar5 = zj0.a.c.a;
                        i3 &= -7169;
                        s2VarF = androidx.compose.foundation.layout.p2.f(cVar5.d(), cVar5.f());
                    }
                }
                mVarA3.H();
                if (n1.w.P()) {
                    n1.w.Y(-432452573, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.SystemMessageTextEntry (SystemMessageTextEntry.kt:28)");
                }
                androidx.compose.ui.e eVarH3 = i3.h(eVar3, 0.0f, 1, (Object) null);
                androidx.compose.foundation.layout.j jVar3 = androidx.compose.foundation.layout.j.a;
                androidx.compose.foundation.layout.j.m mVarK3 = jVar3.k();
                b2.e.a aVar5 = b2.e.a;
                x2.d0 d0VarA5 = androidx.compose.foundation.layout.c0.a(mVarK3, aVar5.k(), mVarA3, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF5 = mVarA3.f();
                androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA3, eVarH3);
                z2.g.a aVar6 = z2.g.k0;
                function0A = aVar6.a();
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
                z4.b(mVarA, d0VarA5, aVar6.e());
                z4.b(mVarA, i0VarF5, aVar6.g());
                function2B = aVar6.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE5, aVar6.f());
                androidx.compose.foundation.layout.g0 g0Var3 = androidx.compose.foundation.layout.g0.a;
                androidx.compose.ui.e eVarL3 = androidx.compose.foundation.layout.p2.l(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), s2VarF);
                x2.d0 d0VarA6 = androidx.compose.foundation.layout.c0.a(jVar3.t(zj0.a.c.a.f(), aVar5.i()), aVar5.g(), mVarA3, 54);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF6 = mVarA3.f();
                androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA3, eVarL3);
                function0A2 = aVar6.a();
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
                z4.b(mVarA2, d0VarA6, aVar6.e());
                z4.b(mVarA2, i0VarF6, aVar6.g());
                function2B2 = aVar6.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE6, aVar6.f());
                f(str, mVarA3, i3 & 14);
                if (str3 == null) {
                    mVarA3.s(1743060817);
                } else {
                    mVarA3.s(1743060818);
                    f(str3, mVarA3, (i3 >> 6) & 14);
                }
                mVarA3.q();
                mVarA3.i();
                mVarA3.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
            } else {
                mVarA3.n();
                eVar3 = eVar2;
            }
            str4 = str3;
            w3VarC = mVarA3.C();
            if (w3VarC != null) {
                final androidx.compose.ui.e eVar6 = eVar3;
                final androidx.compose.foundation.layout.s2 s2Var4 = s2VarF;
                w3VarC.a(new Function2() { // from class: kj0.h2
                    public final Object invoke(Object obj, Object obj2) {
                        return k2.e(str, eVar6, str4, s2Var4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= KyberEngine.KyberPolyBytes;
        str3 = str2;
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                s2VarF = s2Var;
                if (mVarA3.changed(s2VarF)) {
                }
                i3 |= i7;
            } else {
                s2VarF = s2Var;
            }
            i3 |= i7;
        } else {
            s2VarF = s2Var;
        }
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA3.e(z, i3 & 1)) {
            mVarA3.Q();
            if ((i & 1) != 0) {
                if (i6 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i4 != 0) {
                    str3 = null;
                }
                if ((i2 & 8) != 0) {
                    zj0.a.c cVar6 = zj0.a.c.a;
                    i3 &= -7169;
                    s2VarF = androidx.compose.foundation.layout.p2.f(cVar6.d(), cVar6.f());
                }
            } else {
                if (i6 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i4 != 0) {
                    str3 = null;
                }
                if ((i2 & 8) != 0) {
                    zj0.a.c cVar7 = zj0.a.c.a;
                    i3 &= -7169;
                    s2VarF = androidx.compose.foundation.layout.p2.f(cVar7.d(), cVar7.f());
                }
            }
            mVarA3.H();
            if (n1.w.P()) {
                n1.w.Y(-432452573, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.SystemMessageTextEntry (SystemMessageTextEntry.kt:28)");
            }
            androidx.compose.ui.e eVarH4 = i3.h(eVar3, 0.0f, 1, (Object) null);
            androidx.compose.foundation.layout.j jVar4 = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.m mVarK4 = jVar4.k();
            b2.e.a aVar7 = b2.e.a;
            x2.d0 d0VarA7 = androidx.compose.foundation.layout.c0.a(mVarK4, aVar7.k(), mVarA3, 0);
            iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
            n1.i0 i0VarF7 = mVarA3.f();
            androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA3, eVarH4);
            z2.g.a aVar8 = z2.g.k0;
            function0A = aVar8.a();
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
            z4.b(mVarA, d0VarA7, aVar8.e());
            z4.b(mVarA, i0VarF7, aVar8.g());
            function2B = aVar8.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE7, aVar8.f());
            androidx.compose.foundation.layout.g0 g0Var4 = androidx.compose.foundation.layout.g0.a;
            androidx.compose.ui.e eVarL4 = androidx.compose.foundation.layout.p2.l(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), s2VarF);
            x2.d0 d0VarA8 = androidx.compose.foundation.layout.c0.a(jVar4.t(zj0.a.c.a.f(), aVar7.i()), aVar7.g(), mVarA3, 54);
            iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
            n1.i0 i0VarF8 = mVarA3.f();
            androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVarA3, eVarL4);
            function0A2 = aVar8.a();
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
            z4.b(mVarA2, d0VarA8, aVar8.e());
            z4.b(mVarA2, i0VarF8, aVar8.g());
            function2B2 = aVar8.b();
            if (mVarA2.z()) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            } else {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE8, aVar8.f());
            f(str, mVarA3, i3 & 14);
            if (str3 == null) {
                mVarA3.s(1743060817);
            } else {
                mVarA3.s(1743060818);
                f(str3, mVarA3, (i3 >> 6) & 14);
            }
            mVarA3.q();
            mVarA3.i();
            mVarA3.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA3.n();
            eVar3 = eVar2;
        }
        str4 = str3;
        w3VarC = mVarA3.C();
        if (w3VarC != null) {
            final androidx.compose.ui.e eVar7 = eVar3;
            final androidx.compose.foundation.layout.s2 s2Var5 = s2VarF;
            w3VarC.a(new Function2() { // from class: kj0.h2
                public final Object invoke(Object obj, Object obj2) {
                    return k2.e(str, eVar7, str4, s2Var5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(String str, androidx.compose.ui.e eVar, String str2, androidx.compose.foundation.layout.s2 s2Var, int i, int i2, n1.m mVar, int i3) {
        d(str, eVar, str2, s2Var, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void f(final String str, n1.m mVar, final int i) {
        int i2;
        n1.m mVarA = mVar.A(-2111305997);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2111305997, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.SystemText (SystemMessageTextEntry.kt:45)");
            }
            z7 z7Var = z7.a;
            int i3 = z7.b;
            n1.h0.c(jg.q().d(g3.c(z7Var.e(mVarA, i3).g(), androidx.compose.ui.graphics.i0.q(zj0.k.j(z7Var, mVarA, i3).getChatFeed().getChatSeparator(), 1.0f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, u3.j.b.a(), 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16744446, (Object) null)), v1.v.e(466607027, true, new Function2() { // from class: kj0.i2
                public final Object invoke(Object obj, Object obj2) {
                    return k2.g(str, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, n1.x2.i | 48);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: kj0.j2
                public final Object invoke(Object obj, Object obj2) {
                    return k2.h(str, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(String str, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(466607027, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.SystemText.<anonymous> (SystemMessageTextEntry.kt:52)");
            }
            lg0.p.e(null, str, null, null, null, null, mVar, 0, 61);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(String str, int i, n1.m mVar, int i2) {
        f(str, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
