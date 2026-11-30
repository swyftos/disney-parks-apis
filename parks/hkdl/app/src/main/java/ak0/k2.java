package ak0;

import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.twobigears.audio360.AudioEngine;
import g1.af;
import g1.u7;
import g3.z2;
import k1.d3;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a7\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"", "text", "Landroidx/compose/ui/Modifier;", "modifier", "secondaryText", "Landroidx/compose/foundation/layout/r2;", "contentPadding", "", "d", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/foundation/layout/r2;Landroidx/compose/runtime/Composer;II)V", "f", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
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
    public static final void d(final String str, Modifier modifier, String str2, androidx.compose.foundation.layout.r2 r2Var, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        String str3;
        int i5;
        androidx.compose.foundation.layout.r2 r2VarF;
        boolean z;
        Modifier modifier3;
        final String str4;
        d3 d3VarF;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        int iHashCode2;
        Function0 function0A2;
        Composer composerA2;
        Function2 function2B2;
        Intrinsics.checkNotNullParameter(str, "text");
        Composer composerD = composer.D(-432452573);
        if ((i & 6) == 0) {
            i3 = (composerD.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerD.changed(modifier2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    str3 = str2;
                    if (composerD.changed(str3)) {
                        i5 = AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i & 3072) == 0) {
                    if ((i2 & 8) == 0) {
                        r2VarF = r2Var;
                        int i7 = composerD.changed(r2VarF) ? 2048 : 1024;
                        i3 |= i7;
                    } else {
                        r2VarF = r2Var;
                    }
                    i3 |= i7;
                } else {
                    r2VarF = r2Var;
                }
                if ((i3 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerD.g(z, i3 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0 || composerD.s()) {
                        if (i6 != 0) {
                            modifier3 = Modifier.a;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i4 != 0) {
                            str3 = null;
                        }
                        if ((i2 & 8) != 0) {
                            pk0.a.c cVar = pk0.a.c.a;
                            i3 &= -7169;
                            r2VarF = androidx.compose.foundation.layout.o2.f(cVar.d(), cVar.f());
                        }
                    } else {
                        composerD.r();
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                        }
                        modifier3 = modifier2;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-432452573, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.SystemMessageTextEntry (SystemMessageTextEntry.kt:28)");
                    }
                    Modifier modifierH = g3.h(modifier3, 0.0f, 1, (Object) null);
                    androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
                    androidx.compose.foundation.layout.i.m mVarK = iVar.k();
                    y1.e.a aVar = y1.e.a;
                    u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(mVarK, aVar.k(), composerD, 0);
                    iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                    k1.c0 c0VarI = composerD.i();
                    Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierH);
                    w2.g.a aVar2 = w2.g.y0;
                    function0A = aVar2.a();
                    if (composerD.E() == null) {
                        k1.g.d();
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
                    androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
                    Modifier modifierL = androidx.compose.foundation.layout.o2.l(g3.h(Modifier.a, 0.0f, 1, (Object) null), r2VarF);
                    u2.d0 d0VarA2 = androidx.compose.foundation.layout.b0.a(iVar.t(pk0.a.c.a.f(), aVar.i()), aVar.g(), composerD, 54);
                    iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                    k1.c0 c0VarI2 = composerD.i();
                    Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierL);
                    function0A2 = aVar2.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A2);
                    } else {
                        composerD.j();
                    }
                    composerA2 = q3.a(composerD);
                    q3.b(composerA2, d0VarA2, aVar2.e());
                    q3.b(composerA2, c0VarI2, aVar2.g());
                    function2B2 = aVar2.b();
                    if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    }
                    q3.b(composerA2, modifierE2, aVar2.f());
                    f(str, composerD, i3 & 14);
                    if (str3 == null) {
                        composerD.v(1743060817);
                    } else {
                        composerD.v(1743060818);
                        f(str3, composerD, (i3 >> 6) & 14);
                    }
                    composerD.t();
                    composerD.l();
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                }
                str4 = str3;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier4 = modifier3;
                    final androidx.compose.foundation.layout.r2 r2Var2 = r2VarF;
                    d3VarF.a(new Function2() { // from class: ak0.h2
                        public final Object invoke(Object obj, Object obj2) {
                            return k2.e(str, modifier4, str4, r2Var2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            str3 = str2;
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    r2VarF = r2Var;
                    if (composerD.changed(r2VarF)) {
                    }
                    i3 |= i7;
                } else {
                    r2VarF = r2Var;
                }
                i3 |= i7;
            } else {
                r2VarF = r2Var;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i6 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i4 != 0) {
                        str3 = null;
                    }
                    if ((i2 & 8) != 0) {
                        pk0.a.c cVar2 = pk0.a.c.a;
                        i3 &= -7169;
                        r2VarF = androidx.compose.foundation.layout.o2.f(cVar2.d(), cVar2.f());
                    }
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i4 != 0) {
                        str3 = null;
                    }
                    if ((i2 & 8) != 0) {
                        pk0.a.c cVar3 = pk0.a.c.a;
                        i3 &= -7169;
                        r2VarF = androidx.compose.foundation.layout.o2.f(cVar3.d(), cVar3.f());
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-432452573, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.SystemMessageTextEntry (SystemMessageTextEntry.kt:28)");
                }
                Modifier modifierH2 = g3.h(modifier3, 0.0f, 1, (Object) null);
                androidx.compose.foundation.layout.i iVar2 = androidx.compose.foundation.layout.i.a;
                androidx.compose.foundation.layout.i.m mVarK2 = iVar2.k();
                y1.e.a aVar3 = y1.e.a;
                u2.d0 d0VarA3 = androidx.compose.foundation.layout.b0.a(mVarK2, aVar3.k(), composerD, 0);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI3 = composerD.i();
                Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierH2);
                w2.g.a aVar4 = w2.g.y0;
                function0A = aVar4.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarA3, aVar4.e());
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
                androidx.compose.foundation.layout.f0 f0Var2 = androidx.compose.foundation.layout.f0.a;
                Modifier modifierL2 = androidx.compose.foundation.layout.o2.l(g3.h(Modifier.a, 0.0f, 1, (Object) null), r2VarF);
                u2.d0 d0VarA4 = androidx.compose.foundation.layout.b0.a(iVar2.t(pk0.a.c.a.f(), aVar3.i()), aVar3.g(), composerD, 54);
                iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI4 = composerD.i();
                Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierL2);
                function0A2 = aVar4.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A2);
                } else {
                    composerD.j();
                }
                composerA2 = q3.a(composerD);
                q3.b(composerA2, d0VarA4, aVar4.e());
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
                f(str, composerD, i3 & 14);
                if (str3 == null) {
                    composerD.v(1743060817);
                } else {
                    composerD.v(1743060818);
                    f(str3, composerD, (i3 >> 6) & 14);
                }
                composerD.t();
                composerD.l();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
                modifier3 = modifier2;
            }
            str4 = str3;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier5 = modifier3;
                final androidx.compose.foundation.layout.r2 r2Var3 = r2VarF;
                d3VarF.a(new Function2() { // from class: ak0.h2
                    public final Object invoke(Object obj, Object obj2) {
                        return k2.e(str, modifier5, str4, r2Var3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                str3 = str2;
                if (composerD.changed(str3)) {
                    i5 = AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    r2VarF = r2Var;
                    if (composerD.changed(r2VarF)) {
                    }
                    i3 |= i7;
                } else {
                    r2VarF = r2Var;
                }
                i3 |= i7;
            } else {
                r2VarF = r2Var;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i6 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i4 != 0) {
                        str3 = null;
                    }
                    if ((i2 & 8) != 0) {
                        pk0.a.c cVar4 = pk0.a.c.a;
                        i3 &= -7169;
                        r2VarF = androidx.compose.foundation.layout.o2.f(cVar4.d(), cVar4.f());
                    }
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i4 != 0) {
                        str3 = null;
                    }
                    if ((i2 & 8) != 0) {
                        pk0.a.c cVar5 = pk0.a.c.a;
                        i3 &= -7169;
                        r2VarF = androidx.compose.foundation.layout.o2.f(cVar5.d(), cVar5.f());
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-432452573, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.SystemMessageTextEntry (SystemMessageTextEntry.kt:28)");
                }
                Modifier modifierH3 = g3.h(modifier3, 0.0f, 1, (Object) null);
                androidx.compose.foundation.layout.i iVar3 = androidx.compose.foundation.layout.i.a;
                androidx.compose.foundation.layout.i.m mVarK3 = iVar3.k();
                y1.e.a aVar5 = y1.e.a;
                u2.d0 d0VarA5 = androidx.compose.foundation.layout.b0.a(mVarK3, aVar5.k(), composerD, 0);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI5 = composerD.i();
                Modifier modifierE5 = androidx.compose.ui.c.e(composerD, modifierH3);
                w2.g.a aVar6 = w2.g.y0;
                function0A = aVar6.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarA5, aVar6.e());
                q3.b(composerA, c0VarI5, aVar6.g());
                function2B = aVar6.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE5, aVar6.f());
                androidx.compose.foundation.layout.f0 f0Var3 = androidx.compose.foundation.layout.f0.a;
                Modifier modifierL3 = androidx.compose.foundation.layout.o2.l(g3.h(Modifier.a, 0.0f, 1, (Object) null), r2VarF);
                u2.d0 d0VarA6 = androidx.compose.foundation.layout.b0.a(iVar3.t(pk0.a.c.a.f(), aVar5.i()), aVar5.g(), composerD, 54);
                iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI6 = composerD.i();
                Modifier modifierE6 = androidx.compose.ui.c.e(composerD, modifierL3);
                function0A2 = aVar6.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A2);
                } else {
                    composerD.j();
                }
                composerA2 = q3.a(composerD);
                q3.b(composerA2, d0VarA6, aVar6.e());
                q3.b(composerA2, c0VarI6, aVar6.g());
                function2B2 = aVar6.b();
                if (composerA2.C()) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE6, aVar6.f());
                f(str, composerD, i3 & 14);
                if (str3 == null) {
                    composerD.v(1743060817);
                } else {
                    composerD.v(1743060818);
                    f(str3, composerD, (i3 >> 6) & 14);
                }
                composerD.t();
                composerD.l();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
                modifier3 = modifier2;
            }
            str4 = str3;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier6 = modifier3;
                final androidx.compose.foundation.layout.r2 r2Var4 = r2VarF;
                d3VarF.a(new Function2() { // from class: ak0.h2
                    public final Object invoke(Object obj, Object obj2) {
                        return k2.e(str, modifier6, str4, r2Var4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        str3 = str2;
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                r2VarF = r2Var;
                if (composerD.changed(r2VarF)) {
                }
                i3 |= i7;
            } else {
                r2VarF = r2Var;
            }
            i3 |= i7;
        } else {
            r2VarF = r2Var;
        }
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            composerD.S();
            if ((i & 1) != 0) {
                if (i6 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if (i4 != 0) {
                    str3 = null;
                }
                if ((i2 & 8) != 0) {
                    pk0.a.c cVar6 = pk0.a.c.a;
                    i3 &= -7169;
                    r2VarF = androidx.compose.foundation.layout.o2.f(cVar6.d(), cVar6.f());
                }
            } else {
                if (i6 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if (i4 != 0) {
                    str3 = null;
                }
                if ((i2 & 8) != 0) {
                    pk0.a.c cVar7 = pk0.a.c.a;
                    i3 &= -7169;
                    r2VarF = androidx.compose.foundation.layout.o2.f(cVar7.d(), cVar7.f());
                }
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-432452573, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.SystemMessageTextEntry (SystemMessageTextEntry.kt:28)");
            }
            Modifier modifierH4 = g3.h(modifier3, 0.0f, 1, (Object) null);
            androidx.compose.foundation.layout.i iVar4 = androidx.compose.foundation.layout.i.a;
            androidx.compose.foundation.layout.i.m mVarK4 = iVar4.k();
            y1.e.a aVar7 = y1.e.a;
            u2.d0 d0VarA7 = androidx.compose.foundation.layout.b0.a(mVarK4, aVar7.k(), composerD, 0);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI7 = composerD.i();
            Modifier modifierE7 = androidx.compose.ui.c.e(composerD, modifierH4);
            w2.g.a aVar8 = w2.g.y0;
            function0A = aVar8.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarA7, aVar8.e());
            q3.b(composerA, c0VarI7, aVar8.g());
            function2B = aVar8.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE7, aVar8.f());
            androidx.compose.foundation.layout.f0 f0Var4 = androidx.compose.foundation.layout.f0.a;
            Modifier modifierL4 = androidx.compose.foundation.layout.o2.l(g3.h(Modifier.a, 0.0f, 1, (Object) null), r2VarF);
            u2.d0 d0VarA8 = androidx.compose.foundation.layout.b0.a(iVar4.t(pk0.a.c.a.f(), aVar7.i()), aVar7.g(), composerD, 54);
            iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI8 = composerD.i();
            Modifier modifierE8 = androidx.compose.ui.c.e(composerD, modifierL4);
            function0A2 = aVar8.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarA8, aVar8.e());
            q3.b(composerA2, c0VarI8, aVar8.g());
            function2B2 = aVar8.b();
            if (composerA2.C()) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            } else {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE8, aVar8.f());
            f(str, composerD, i3 & 14);
            if (str3 == null) {
                composerD.v(1743060817);
            } else {
                composerD.v(1743060818);
                f(str3, composerD, (i3 >> 6) & 14);
            }
            composerD.t();
            composerD.l();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
            modifier3 = modifier2;
        }
        str4 = str3;
        d3VarF = composerD.F();
        if (d3VarF != null) {
            final Modifier modifier7 = modifier3;
            final androidx.compose.foundation.layout.r2 r2Var5 = r2VarF;
            d3VarF.a(new Function2() { // from class: ak0.h2
                public final Object invoke(Object obj, Object obj2) {
                    return k2.e(str, modifier7, str4, r2Var5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(String str, Modifier modifier, String str2, androidx.compose.foundation.layout.r2 r2Var, int i, int i2, Composer composer, int i3) {
        d(str, modifier, str2, r2Var, composer, k1.k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void f(final String str, Composer composer, final int i) {
        int i2;
        Composer composerD = composer.D(-2111305997);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-2111305997, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.SystemText (SystemMessageTextEntry.kt:45)");
            }
            u7 u7Var = u7.a;
            int i3 = u7.b;
            k1.b0.c(af.i().d(z2.c(u7Var.e(composerD, i3).e(), androidx.compose.ui.graphics.i0.p(pk0.k.j(u7Var, composerD, i3).getChatFeed().getChatSeparator(), 1.0f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (k3.d0) null, (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, r3.j.b.a(), 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16744446, (Object) null)), s1.v.e(466607027, true, new Function2() { // from class: ak0.i2
                public final Object invoke(Object obj, Object obj2) {
                    return k2.g(str, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), composerD, k1.h2.i | 48);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ak0.j2
                public final Object invoke(Object obj, Object obj2) {
                    return k2.h(str, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(String str, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(466607027, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.SystemText.<anonymous> (SystemMessageTextEntry.kt:52)");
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
    public static final Unit h(String str, int i, Composer composer, int i2) {
        f(str, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
