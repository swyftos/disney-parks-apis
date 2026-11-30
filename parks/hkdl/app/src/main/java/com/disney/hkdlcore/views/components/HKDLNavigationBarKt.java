package com.disney.hkdlcore.views.components;

import androidx.compose.foundation.e1;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.R;
import com.disney.hkdlcore.models.ui.HKDLNavigationBarAccessibility;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import d3.f0;
import d3.u;
import g1.af;
import g1.k7;
import g1.n2;
import g3.z2;
import k1.c0;
import k1.d3;
import k1.k2;
import k1.q3;
import k3.s;
import k3.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;
import u2.d0;
import u3.w;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0089\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0002\u0010\u0011\u001a\r\u0010\u0012\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0013¨\u0006\u0014"}, d2 = {"HKDLNavigationBar", C4Constants.LogDomain.DEFAULT, "modifier", "Landroidx/compose/ui/Modifier;", "title", C4Constants.LogDomain.DEFAULT, "titleColorRes", C4Constants.LogDomain.DEFAULT, "leftIconRes", "leftIconColorRes", "onLeftIconClick", "Lkotlin/Function0;", "rightIconRes", "rightIconColorRes", "onRightIconClick", "accessibility", "Lcom/disney/hkdlcore/models/ui/HKDLNavigationBarAccessibility;", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;Lcom/disney/hkdlcore/models/ui/HKDLNavigationBarAccessibility;Landroidx/compose/runtime/Composer;II)V", "PreviewNavigationBar", "(Landroidx/compose/runtime/Composer;I)V", "hkdl-core-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nHKDLNavigationBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HKDLNavigationBar.kt\ncom/disney/hkdlcore/views/components/HKDLNavigationBarKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,149:1\n1282#2,6:150\n1282#2,6:229\n1282#2,6:236\n1282#2,6:284\n1282#2,6:290\n1282#2,6:297\n1282#2,6:354\n1282#2,6:360\n113#3:156\n113#3:194\n113#3:235\n113#3:296\n113#3:345\n70#4:157\n67#4,9:158\n70#4:242\n67#4,9:243\n77#4:283\n70#4:303\n67#4,9:304\n77#4:344\n77#4:353\n80#5,6:167\n87#5,3:182\n90#5,2:191\n80#5,6:201\n87#5,3:216\n90#5,2:225\n80#5,6:252\n87#5,3:267\n90#5,2:276\n94#5:282\n80#5,6:313\n87#5,3:328\n90#5,2:337\n94#5:343\n94#5:348\n94#5:352\n391#6,9:173\n400#6:193\n391#6,9:207\n400#6:227\n391#6,9:258\n400#6:278\n401#6,2:280\n391#6,9:319\n400#6:339\n401#6,2:341\n401#6,2:346\n401#6,2:350\n4360#7,6:185\n4360#7,6:219\n4360#7,6:270\n4360#7,6:331\n99#8,6:195\n106#8:349\n1#9:228\n75#10:279\n75#10:340\n*S KotlinDebug\n*F\n+ 1 HKDLNavigationBar.kt\ncom/disney/hkdlcore/views/components/HKDLNavigationBarKt\n*L\n51#1:150,6\n68#1:229,6\n75#1:236,6\n93#1:284,6\n108#1:290,6\n115#1:297,6\n143#1:354,6\n147#1:360,6\n55#1:156\n60#1:194\n71#1:235\n111#1:296\n126#1:345\n49#1:157\n49#1:158,9\n66#1:242\n66#1:243,9\n66#1:283\n106#1:303\n106#1:304,9\n106#1:344\n49#1:353\n49#1:167,6\n49#1:182,3\n49#1:191,2\n57#1:201,6\n57#1:216,3\n57#1:225,2\n66#1:252,6\n66#1:267,3\n66#1:276,2\n66#1:282\n106#1:313,6\n106#1:328,3\n106#1:337,2\n106#1:343\n57#1:348\n49#1:352\n49#1:173,9\n49#1:193\n57#1:207,9\n57#1:227\n66#1:258,9\n66#1:278\n66#1:280,2\n106#1:319,9\n106#1:339\n106#1:341,2\n57#1:346,2\n49#1:350,2\n49#1:185,6\n57#1:219,6\n66#1:270,6\n106#1:331,6\n57#1:195,6\n57#1:349\n82#1:279\n122#1:340\n*E\n"})
public final class HKDLNavigationBarKt {
    /* JADX WARN: Code duplicated, block: B:100:0x0121  */
    /* JADX WARN: Code duplicated, block: B:105:0x0137  */
    /* JADX WARN: Code duplicated, block: B:106:0x0139  */
    /* JADX WARN: Code duplicated, block: B:109:0x0142  */
    /* JADX WARN: Code duplicated, block: B:111:0x0150  */
    /* JADX WARN: Code duplicated, block: B:124:0x017d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x017f  */
    /* JADX WARN: Code duplicated, block: B:128:0x0184  */
    /* JADX WARN: Code duplicated, block: B:131:0x0191  */
    /* JADX WARN: Code duplicated, block: B:132:0x019a  */
    /* JADX WARN: Code duplicated, block: B:134:0x019e  */
    /* JADX WARN: Code duplicated, block: B:136:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:139:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:140:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:142:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:143:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:146:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:148:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:151:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:154:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:155:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:158:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:160:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:163:0x023b  */
    /* JADX WARN: Code duplicated, block: B:166:0x0247  */
    /* JADX WARN: Code duplicated, block: B:167:0x024b  */
    /* JADX WARN: Code duplicated, block: B:170:0x026a  */
    /* JADX WARN: Code duplicated, block: B:172:0x0278  */
    /* JADX WARN: Code duplicated, block: B:175:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:178:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:179:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:182:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:184:0x0309  */
    /* JADX WARN: Code duplicated, block: B:187:0x0324 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:222:0x0474  */
    /* JADX WARN: Code duplicated, block: B:224:0x0482  */
    /* JADX WARN: Code duplicated, block: B:225:0x048e  */
    /* JADX WARN: Code duplicated, block: B:227:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:228:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:231:0x04de  */
    /* JADX WARN: Code duplicated, block: B:232:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:235:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:237:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:240:0x0598 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:276:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:279:0x070f  */
    /* JADX WARN: Code duplicated, block: B:281:0x0724  */
    /* JADX WARN: Code duplicated, block: B:284:0x073a  */
    /* JADX WARN: Code duplicated, block: B:286:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x005a  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0066  */
    /* JADX WARN: Code duplicated, block: B:35:0x0069  */
    /* JADX WARN: Code duplicated, block: B:38:0x006f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:49:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x0092  */
    /* JADX WARN: Code duplicated, block: B:54:0x0096  */
    /* JADX WARN: Code duplicated, block: B:56:0x0099  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00be  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:78:0x00da A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:81:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:94:0x0109  */
    /* JADX WARN: Code duplicated, block: B:95:0x0112  */
    /* JADX WARN: Code duplicated, block: B:97:0x0118  */
    /* JADX WARN: Code duplicated, block: B:99:0x011e  */
    public static final void HKDLNavigationBar(final Modifier modifier, final String str, Integer num, Integer num2, Integer num3, Function0<Unit> function0, Integer num4, Integer num5, Function0<Unit> function1, HKDLNavigationBarAccessibility hKDLNavigationBarAccessibility, Composer composer, final int i, final int i2) {
        int i3;
        Integer num6;
        Integer numValueOf;
        int i4;
        Function0<Unit> function2;
        int i5;
        int i6;
        final Integer num7;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z;
        final Integer num8;
        final Function0<Unit> function3;
        Composer composer2;
        final Integer num9;
        final Integer num10;
        final Function0<Unit> function4;
        final Integer num11;
        final HKDLNavigationBarAccessibility hKDLNavigationBarAccessibility2;
        d3 d3VarF;
        Integer numValueOf2;
        Integer numValueOf3;
        Function0<Unit> function5;
        Integer num12;
        Function0<Unit> function6;
        Integer num13;
        Integer num14;
        Integer num15;
        final HKDLNavigationBarAccessibility hKDLNavigationBarAccessibility3;
        int i14;
        Integer num16;
        int i15;
        boolean z2;
        Object objO;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        Modifier.a aVar;
        int iHashCode2;
        Function0 function0A2;
        Composer composerA2;
        Function2 function2B2;
        int i16;
        i0 i0VarL;
        long jZ;
        boolean z3;
        Object objO2;
        HKDLNavigationBarAccessibility hKDLNavigationBarAccessibility4;
        final HKDLNavigationBarAccessibility hKDLNavigationBarAccessibility5;
        i0 i0VarL2;
        long jZ2;
        i0 i0VarL3;
        long jZ3;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(str, "title");
        Composer composerD = composer.D(588970960);
        if ((i & 6) == 0) {
            i3 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.changed(str) ? 32 : 16;
        }
        int i17 = i2 & 4;
        if (i17 == 0) {
            if ((i & 384) == 0) {
                num6 = num;
                i3 |= composerD.changed(num6) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    numValueOf = num2;
                    int i18 = composerD.changed(numValueOf) ? 2048 : 1024;
                    i3 |= i18;
                } else {
                    numValueOf = num2;
                }
                i3 |= i18;
            } else {
                numValueOf = num2;
            }
            if ((i & 24576) != 0) {
                i3 |= ((i2 & 16) == 0 || !composerD.changed(num3)) ? 8192 : 16384;
            }
            i4 = i2 & 32;
            if (i4 != 0) {
                if ((196608 & i) == 0) {
                    function2 = function0;
                    if (composerD.R(function2)) {
                        i5 = 131072;
                    } else {
                        i5 = 65536;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 64;
                if (i6 != 0) {
                    i3 |= 1572864;
                    num7 = num4;
                } else {
                    num7 = num4;
                    if ((i & 1572864) == 0) {
                        if (composerD.changed(num7)) {
                            i7 = 1048576;
                        } else {
                            i7 = 524288;
                        }
                        i3 |= i7;
                    }
                }
                if ((i & 12582912) != 0) {
                    i3 |= ((i2 & 128) == 0 || !composerD.changed(num5)) ? 4194304 : 8388608;
                }
                i8 = i2 & 256;
                if (i8 != 0) {
                    i3 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerD.R(function1)) {
                        i9 = 67108864;
                    } else {
                        i9 = 33554432;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 512;
                i11 = i3;
                if (i10 != 0) {
                    i12 = i11 | 805306368;
                } else {
                    if ((i & 805306368) == 0) {
                        if (composerD.changed(hKDLNavigationBarAccessibility)) {
                            i13 = 536870912;
                        } else {
                            i13 = 268435456;
                        }
                        i11 |= i13;
                    }
                    i12 = i11;
                }
                if ((i12 & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerD.g(z, i12 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0 || composerD.s()) {
                        if (i17 != 0) {
                            num6 = null;
                        }
                        if ((i2 & 8) != 0) {
                            i12 &= -7169;
                            numValueOf = Integer.valueOf(R.drawable.ic_back);
                        }
                        if ((i2 & 16) != 0) {
                            numValueOf2 = Integer.valueOf(j70.c.hyperion_blue_700);
                            i12 &= -57345;
                        } else {
                            numValueOf2 = num3;
                        }
                        if (i4 != 0) {
                            function2 = null;
                        }
                        if (i6 != 0) {
                            num7 = null;
                        }
                        if ((i2 & 128) != 0) {
                            numValueOf3 = Integer.valueOf(j70.c.hyperion_blue_700);
                            i12 &= -29360129;
                        } else {
                            numValueOf3 = num5;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        } else {
                            function5 = function1;
                        }
                        num12 = numValueOf2;
                        function6 = function5;
                        num13 = num7;
                        num14 = numValueOf3;
                        num15 = numValueOf;
                        if (i10 != 0) {
                            hKDLNavigationBarAccessibility3 = null;
                        } else {
                            hKDLNavigationBarAccessibility3 = hKDLNavigationBarAccessibility;
                        }
                        i14 = i12;
                        num16 = num6;
                    } else {
                        composerD.r();
                        if ((i2 & 8) != 0) {
                            i12 &= -7169;
                        }
                        if ((i2 & 16) != 0) {
                            i12 &= -57345;
                        }
                        if ((i2 & 128) != 0) {
                            i12 &= -29360129;
                        }
                        num12 = num3;
                        num14 = num5;
                        function6 = function1;
                        hKDLNavigationBarAccessibility3 = hKDLNavigationBarAccessibility;
                        i14 = i12;
                        num13 = num7;
                        num16 = num6;
                        num15 = numValueOf;
                        function2 = function2;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(588970960, i14, -1, "com.disney.hkdlcore.views.components.HKDLNavigationBar (HKDLNavigationBar.kt:47)");
                    }
                    i15 = 1879048192 & i14;
                    if (i15 == 536870912) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objO = composerD.O();
                    if (z2 || objO == Composer.a.a()) {
                        objO = new Function1() { // from class: com.disney.hkdlcore.views.components.i
                            public final Object invoke(Object obj) {
                                return HKDLNavigationBarKt.HKDLNavigationBar$lambda$0$0(hKDLNavigationBarAccessibility3, (f0) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    Modifier modifierI = g3.i(g3.h(u.f(modifier, false, (Function1) objO, 1, (Object) null), BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(45));
                    y1.e.a aVar2 = y1.e.a;
                    d0 d0VarI = androidx.compose.foundation.layout.p.i(aVar2.o(), false);
                    iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI = composerD.i();
                    Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierI);
                    w2.g.a aVar3 = w2.g.y0;
                    function0A = aVar3.a();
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
                    q3.b(composerA, d0VarI, aVar3.e());
                    q3.b(composerA, c0VarI, aVar3.g());
                    function2B = aVar3.b();
                    if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE, aVar3.f());
                    v vVar = v.a;
                    aVar = Modifier.a;
                    Modifier modifierP = o2.p(g3.f(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(16), BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
                    d0 d0VarB = b3.b(androidx.compose.foundation.layout.i.a.h(), aVar2.i(), composerD, 54);
                    iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI2 = composerD.i();
                    Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierP);
                    function0A2 = aVar3.a();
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
                    q3.b(composerA2, d0VarB, aVar3.e());
                    q3.b(composerA2, c0VarI2, aVar3.g());
                    function2B2 = aVar3.b();
                    if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    }
                    q3.b(composerA2, modifierE2, aVar3.f());
                    f3 f3Var = f3.a;
                    if (num15 != null || function2 == null) {
                        composerD.v(286094172);
                    } else {
                        composerD.v(288667420);
                        if (num12 == null) {
                            composerD.v(288690173);
                            composerD.t();
                            i0VarL3 = null;
                        } else {
                            composerD.v(288690174);
                            long jA = b3.a.a(num12.intValue(), composerD, 0);
                            composerD.t();
                            i0VarL3 = i0.l(jA);
                        }
                        boolean z4 = i15 == 536870912;
                        Object objO3 = composerD.O();
                        if (z4 || objO3 == Composer.a.a()) {
                            objO3 = new Function1() { // from class: com.disney.hkdlcore.views.components.j
                                public final Object invoke(Object obj) {
                                    return HKDLNavigationBarKt.HKDLNavigationBar$lambda$1$0$1$0(hKDLNavigationBarAccessibility3, (f0) obj);
                                }
                            };
                            composerD.I(objO3);
                        }
                        Modifier modifierR = g3.r(u.f(aVar, false, (Function1) objO3, 1, (Object) null), u3.h.h(24));
                        Object objO4 = composerD.O();
                        if (objO4 == Composer.a.a()) {
                            objO4 = e0.l.a();
                            composerD.I(objO4);
                        }
                        Modifier modifierF = z.f(modifierR, (e0.m) objO4, (e1) null, false, (String) null, (d3.j) null, function2, 28, (Object) null);
                        d0 d0VarI2 = androidx.compose.foundation.layout.p.i(aVar2.o(), false);
                        int iHashCode3 = Long.hashCode(k1.g.b(composerD, 0));
                        c0 c0VarI3 = composerD.i();
                        Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierF);
                        Function0 function0A3 = aVar3.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A3);
                        } else {
                            composerD.j();
                        }
                        Composer composerA3 = q3.a(composerD);
                        q3.b(composerA3, d0VarI2, aVar3.e());
                        q3.b(composerA3, c0VarI3, aVar3.g());
                        Function2 function2B3 = aVar3.b();
                        if (composerA3.C() || !Intrinsics.areEqual(composerA3.O(), Integer.valueOf(iHashCode3))) {
                            composerA3.I(Integer.valueOf(iHashCode3));
                            composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                        }
                        q3.b(composerA3, modifierE3, aVar3.f());
                        Modifier modifierF2 = g3.f(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                        i2.d dVarC = b3.d.c(num15.intValue(), composerD, (i14 >> 9) & 14);
                        if (i0VarL3 == null) {
                            composerD.v(1570296396);
                            jZ3 = ((i0) composerD.p(n2.a())).z();
                            composerD.t();
                        } else {
                            composerD.v(1570295435);
                            composerD.t();
                            jZ3 = i0VarL3.z();
                        }
                        k7.d(dVarC, "Back", modifierF2, jZ3, composerD, 432, 0);
                        composerD.l();
                    }
                    composerD.t();
                    if (num16 == null) {
                        composerD.v(289636541);
                        composerD.t();
                        i0VarL = null;
                        i16 = 0;
                    } else {
                        composerD.v(289636542);
                        i16 = 0;
                        long jA2 = b3.a.a(num16.intValue(), composerD, 0);
                        composerD.t();
                        i0VarL = i0.l(jA2);
                    }
                    if (i0VarL == null) {
                        composerD.v(1949007400);
                        jZ = b3.a.a(R.color.hyperion_slate_900, composerD, i16);
                        composerD.t();
                    } else {
                        composerD.v(1949005385);
                        composerD.t();
                        jZ = i0VarL.z();
                    }
                    Modifier modifierC = e3.c(f3Var, aVar, 1.0f, false, 2, (Object) null);
                    if (i15 == 536870912) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objO2 = composerD.O();
                    if (z3 || objO2 == Composer.a.a()) {
                        objO2 = new Function1() { // from class: com.disney.hkdlcore.views.components.k
                            public final Object invoke(Object obj) {
                                return HKDLNavigationBarKt.HKDLNavigationBar$lambda$1$0$5$0(hKDLNavigationBarAccessibility3, (f0) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    Integer num17 = num16;
                    hKDLNavigationBarAccessibility4 = hKDLNavigationBarAccessibility3;
                    af.g(str, u.f(modifierC, false, (Function1) objO2, 1, (Object) null), jZ, (i3) null, w.f(16), (y) null, k3.d0.b.c(), k3.m.b(new k3.k[]{s.b(R.font.inspiretwdc_black, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(r3.j.b.a()), w.f((int) r10), 0, false, 0, 0, (Function1) null, (z2) null, composerD, ((i14 >> 3) & 14) | 1597440, 48, 258856);
                    if (num13 != null || function6 == null) {
                        hKDLNavigationBarAccessibility5 = hKDLNavigationBarAccessibility4;
                        composerD.v(291359801);
                        j3.a(g3.r(aVar, u3.h.h(24)), composerD, 6);
                        composerD.t();
                    } else {
                        composerD.v(290399390);
                        if (num14 == null) {
                            composerD.v(290422205);
                            composerD.t();
                            i0VarL2 = null;
                        } else {
                            composerD.v(290422206);
                            long jA3 = b3.a.a(num14.intValue(), composerD, 0);
                            composerD.t();
                            i0VarL2 = i0.l(jA3);
                        }
                        boolean z5 = i15 == 536870912;
                        Object objO5 = composerD.O();
                        if (z5 || objO5 == Composer.a.a()) {
                            hKDLNavigationBarAccessibility5 = hKDLNavigationBarAccessibility4;
                            objO5 = new Function1() { // from class: com.disney.hkdlcore.views.components.l
                                public final Object invoke(Object obj) {
                                    return HKDLNavigationBarKt.HKDLNavigationBar$lambda$1$0$7$0(hKDLNavigationBarAccessibility5, (f0) obj);
                                }
                            };
                            composerD.I(objO5);
                        } else {
                            hKDLNavigationBarAccessibility5 = hKDLNavigationBarAccessibility4;
                        }
                        Modifier modifierR2 = g3.r(u.f(aVar, false, (Function1) objO5, 1, (Object) null), u3.h.h(24));
                        Object objO6 = composerD.O();
                        if (objO6 == Composer.a.a()) {
                            objO6 = e0.l.a();
                            composerD.I(objO6);
                        }
                        Modifier modifierF3 = z.f(modifierR2, (e0.m) objO6, (e1) null, false, (String) null, (d3.j) null, function6, 28, (Object) null);
                        d0 d0VarI3 = androidx.compose.foundation.layout.p.i(aVar2.o(), false);
                        int iHashCode4 = Long.hashCode(k1.g.b(composerD, 0));
                        c0 c0VarI4 = composerD.i();
                        Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierF3);
                        Function0 function0A4 = aVar3.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A4);
                        } else {
                            composerD.j();
                        }
                        Composer composerA4 = q3.a(composerD);
                        q3.b(composerA4, d0VarI3, aVar3.e());
                        q3.b(composerA4, c0VarI4, aVar3.g());
                        Function2 function2B4 = aVar3.b();
                        if (composerA4.C() || !Intrinsics.areEqual(composerA4.O(), Integer.valueOf(iHashCode4))) {
                            composerA4.I(Integer.valueOf(iHashCode4));
                            composerA4.e(Integer.valueOf(iHashCode4), function2B4);
                        }
                        q3.b(composerA4, modifierE4, aVar3.f());
                        Modifier modifierF4 = g3.f(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                        i2.d dVarC2 = b3.d.c(R.drawable.ic_back, composerD, 0);
                        if (i0VarL2 == null) {
                            composerD.v(2034338069);
                            jZ2 = ((i0) composerD.p(n2.a())).z();
                            composerD.t();
                        } else {
                            composerD.v(2034337108);
                            composerD.t();
                            jZ2 = i0VarL2.z();
                        }
                        k7.d(dVarC2, "Back", modifierF4, jZ2, composerD, 432, 0);
                        composerD.l();
                        composerD.t();
                    }
                    composerD.l();
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    hKDLNavigationBarAccessibility2 = hKDLNavigationBarAccessibility5;
                    composer2 = composerD;
                    num10 = num15;
                    num11 = num12;
                    num7 = num13;
                    num8 = num14;
                    function3 = function6;
                    function4 = function2;
                    num9 = num17;
                } else {
                    composerD.r();
                    num8 = num5;
                    function3 = function1;
                    composer2 = composerD;
                    num9 = num6;
                    num10 = numValueOf;
                    function4 = function2;
                    num11 = num3;
                    hKDLNavigationBarAccessibility2 = hKDLNavigationBarAccessibility;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.components.m
                        public final Object invoke(Object obj, Object obj2) {
                            return HKDLNavigationBarKt.HKDLNavigationBar$lambda$2(modifier, str, num9, num10, num11, function4, num7, num8, function3, hKDLNavigationBarAccessibility2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 196608;
            function2 = function0;
            i6 = i2 & 64;
            if (i6 != 0) {
                i3 |= 1572864;
                num7 = num4;
            } else {
                num7 = num4;
                if ((i & 1572864) == 0) {
                    if (composerD.changed(num7)) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                    i3 |= i7;
                }
            }
            if ((i & 12582912) != 0) {
                i3 |= ((i2 & 128) == 0 || !composerD.changed(num5)) ? 4194304 : 8388608;
            }
            i8 = i2 & 256;
            if (i8 != 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerD.R(function1)) {
                    i9 = 67108864;
                } else {
                    i9 = 33554432;
                }
                i3 |= i9;
            }
            i10 = i2 & 512;
            i11 = i3;
            if (i10 != 0) {
                i12 = i11 | 805306368;
            } else {
                if ((i & 805306368) == 0) {
                    if (composerD.changed(hKDLNavigationBarAccessibility)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i11 |= i13;
                }
                i12 = i11;
            }
            if ((i12 & 306783379) != 306783378) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i12 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i17 != 0) {
                        num6 = null;
                    }
                    if ((i2 & 8) != 0) {
                        i12 &= -7169;
                        numValueOf = Integer.valueOf(R.drawable.ic_back);
                    }
                    if ((i2 & 16) != 0) {
                        numValueOf2 = Integer.valueOf(j70.c.hyperion_blue_700);
                        i12 &= -57345;
                    } else {
                        numValueOf2 = num3;
                    }
                    if (i4 != 0) {
                        function2 = null;
                    }
                    if (i6 != 0) {
                        num7 = null;
                    }
                    if ((i2 & 128) != 0) {
                        numValueOf3 = Integer.valueOf(j70.c.hyperion_blue_700);
                        i12 &= -29360129;
                    } else {
                        numValueOf3 = num5;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    } else {
                        function5 = function1;
                    }
                    num12 = numValueOf2;
                    function6 = function5;
                    num13 = num7;
                    num14 = numValueOf3;
                    num15 = numValueOf;
                    if (i10 != 0) {
                        hKDLNavigationBarAccessibility3 = null;
                    } else {
                        hKDLNavigationBarAccessibility3 = hKDLNavigationBarAccessibility;
                    }
                    i14 = i12;
                    num16 = num6;
                } else {
                    if (i17 != 0) {
                        num6 = null;
                    }
                    if ((i2 & 8) != 0) {
                        i12 &= -7169;
                        numValueOf = Integer.valueOf(R.drawable.ic_back);
                    }
                    if ((i2 & 16) != 0) {
                        numValueOf2 = Integer.valueOf(j70.c.hyperion_blue_700);
                        i12 &= -57345;
                    } else {
                        numValueOf2 = num3;
                    }
                    if (i4 != 0) {
                        function2 = null;
                    }
                    if (i6 != 0) {
                        num7 = null;
                    }
                    if ((i2 & 128) != 0) {
                        numValueOf3 = Integer.valueOf(j70.c.hyperion_blue_700);
                        i12 &= -29360129;
                    } else {
                        numValueOf3 = num5;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    } else {
                        function5 = function1;
                    }
                    num12 = numValueOf2;
                    function6 = function5;
                    num13 = num7;
                    num14 = numValueOf3;
                    num15 = numValueOf;
                    if (i10 != 0) {
                        hKDLNavigationBarAccessibility3 = null;
                    } else {
                        hKDLNavigationBarAccessibility3 = hKDLNavigationBarAccessibility;
                    }
                    i14 = i12;
                    num16 = num6;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(588970960, i14, -1, "com.disney.hkdlcore.views.components.HKDLNavigationBar (HKDLNavigationBar.kt:47)");
                }
                i15 = 1879048192 & i14;
                if (i15 == 536870912) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO = composerD.O();
                if (z2) {
                    objO = new Function1() { // from class: com.disney.hkdlcore.views.components.i
                        public final Object invoke(Object obj) {
                            return HKDLNavigationBarKt.HKDLNavigationBar$lambda$0$0(hKDLNavigationBarAccessibility3, (f0) obj);
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function1() { // from class: com.disney.hkdlcore.views.components.i
                        public final Object invoke(Object obj) {
                            return HKDLNavigationBarKt.HKDLNavigationBar$lambda$0$0(hKDLNavigationBarAccessibility3, (f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierI2 = g3.i(g3.h(u.f(modifier, false, (Function1) objO, 1, (Object) null), BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(45));
                y1.e.a aVar4 = y1.e.a;
                d0 d0VarI4 = androidx.compose.foundation.layout.p.i(aVar4.o(), false);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI5 = composerD.i();
                Modifier modifierE5 = androidx.compose.ui.c.e(composerD, modifierI2);
                w2.g.a aVar5 = w2.g.y0;
                function0A = aVar5.a();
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
                q3.b(composerA, d0VarI4, aVar5.e());
                q3.b(composerA, c0VarI5, aVar5.g());
                function2B = aVar5.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE5, aVar5.f());
                v vVar2 = v.a;
                aVar = Modifier.a;
                Modifier modifierP2 = o2.p(g3.f(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(16), BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
                d0 d0VarB2 = b3.b(androidx.compose.foundation.layout.i.a.h(), aVar4.i(), composerD, 54);
                iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI6 = composerD.i();
                Modifier modifierE6 = androidx.compose.ui.c.e(composerD, modifierP2);
                function0A2 = aVar5.a();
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
                q3.b(composerA2, d0VarB2, aVar5.e());
                q3.b(composerA2, c0VarI6, aVar5.g());
                function2B2 = aVar5.b();
                if (composerA2.C()) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE6, aVar5.f());
                f3 f3Var2 = f3.a;
                if (num15 != null) {
                    composerD.v(286094172);
                } else {
                    composerD.v(286094172);
                }
                composerD.t();
                if (num16 == null) {
                    composerD.v(289636541);
                    composerD.t();
                    i0VarL = null;
                    i16 = 0;
                } else {
                    composerD.v(289636542);
                    i16 = 0;
                    long jA4 = b3.a.a(num16.intValue(), composerD, 0);
                    composerD.t();
                    i0VarL = i0.l(jA4);
                }
                if (i0VarL == null) {
                    composerD.v(1949007400);
                    jZ = b3.a.a(R.color.hyperion_slate_900, composerD, i16);
                    composerD.t();
                } else {
                    composerD.v(1949005385);
                    composerD.t();
                    jZ = i0VarL.z();
                }
                Modifier modifierC2 = e3.c(f3Var2, aVar, 1.0f, false, 2, (Object) null);
                if (i15 == 536870912) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objO2 = composerD.O();
                if (z3) {
                    objO2 = new Function1() { // from class: com.disney.hkdlcore.views.components.k
                        public final Object invoke(Object obj) {
                            return HKDLNavigationBarKt.HKDLNavigationBar$lambda$1$0$5$0(hKDLNavigationBarAccessibility3, (f0) obj);
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: com.disney.hkdlcore.views.components.k
                        public final Object invoke(Object obj) {
                            return HKDLNavigationBarKt.HKDLNavigationBar$lambda$1$0$5$0(hKDLNavigationBarAccessibility3, (f0) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                Integer num18 = num16;
                hKDLNavigationBarAccessibility4 = hKDLNavigationBarAccessibility3;
                af.g(str, u.f(modifierC2, false, (Function1) objO2, 1, (Object) null), jZ, (i3) null, w.f(16), (y) null, k3.d0.b.c(), k3.m.b(new k3.k[]{s.b(R.font.inspiretwdc_black, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(r3.j.b.a()), w.f((int) r10), 0, false, 0, 0, (Function1) null, (z2) null, composerD, ((i14 >> 3) & 14) | 1597440, 48, 258856);
                if (num13 != null) {
                    hKDLNavigationBarAccessibility5 = hKDLNavigationBarAccessibility4;
                    composerD.v(291359801);
                    j3.a(g3.r(aVar, u3.h.h(24)), composerD, 6);
                    composerD.t();
                } else {
                    hKDLNavigationBarAccessibility5 = hKDLNavigationBarAccessibility4;
                    composerD.v(291359801);
                    j3.a(g3.r(aVar, u3.h.h(24)), composerD, 6);
                    composerD.t();
                }
                composerD.l();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                hKDLNavigationBarAccessibility2 = hKDLNavigationBarAccessibility5;
                composer2 = composerD;
                num10 = num15;
                num11 = num12;
                num7 = num13;
                num8 = num14;
                function3 = function6;
                function4 = function2;
                num9 = num18;
            } else {
                composerD.r();
                num8 = num5;
                function3 = function1;
                composer2 = composerD;
                num9 = num6;
                num10 = numValueOf;
                function4 = function2;
                num11 = num3;
                hKDLNavigationBarAccessibility2 = hKDLNavigationBarAccessibility;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.components.m
                    public final Object invoke(Object obj, Object obj2) {
                        return HKDLNavigationBarKt.HKDLNavigationBar$lambda$2(modifier, str, num9, num10, num11, function4, num7, num8, function3, hKDLNavigationBarAccessibility2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        num6 = num;
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                numValueOf = num2;
                if (composerD.changed(numValueOf)) {
                }
                i3 |= i18;
            } else {
                numValueOf = num2;
            }
            i3 |= i18;
        } else {
            numValueOf = num2;
        }
        if ((i & 24576) != 0) {
            i3 |= ((i2 & 16) == 0 || !composerD.changed(num3)) ? 8192 : 16384;
        }
        i4 = i2 & 32;
        if (i4 != 0) {
            if ((196608 & i) == 0) {
                function2 = function0;
                if (composerD.R(function2)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
                i3 |= i5;
            }
            i6 = i2 & 64;
            if (i6 != 0) {
                i3 |= 1572864;
                num7 = num4;
            } else {
                num7 = num4;
                if ((i & 1572864) == 0) {
                    if (composerD.changed(num7)) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                    i3 |= i7;
                }
            }
            if ((i & 12582912) != 0) {
                i3 |= ((i2 & 128) == 0 || !composerD.changed(num5)) ? 4194304 : 8388608;
            }
            i8 = i2 & 256;
            if (i8 != 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerD.R(function1)) {
                    i9 = 67108864;
                } else {
                    i9 = 33554432;
                }
                i3 |= i9;
            }
            i10 = i2 & 512;
            i11 = i3;
            if (i10 != 0) {
                i12 = i11 | 805306368;
            } else {
                if ((i & 805306368) == 0) {
                    if (composerD.changed(hKDLNavigationBarAccessibility)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i11 |= i13;
                }
                i12 = i11;
            }
            if ((i12 & 306783379) != 306783378) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i12 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i17 != 0) {
                        num6 = null;
                    }
                    if ((i2 & 8) != 0) {
                        i12 &= -7169;
                        numValueOf = Integer.valueOf(R.drawable.ic_back);
                    }
                    if ((i2 & 16) != 0) {
                        numValueOf2 = Integer.valueOf(j70.c.hyperion_blue_700);
                        i12 &= -57345;
                    } else {
                        numValueOf2 = num3;
                    }
                    if (i4 != 0) {
                        function2 = null;
                    }
                    if (i6 != 0) {
                        num7 = null;
                    }
                    if ((i2 & 128) != 0) {
                        numValueOf3 = Integer.valueOf(j70.c.hyperion_blue_700);
                        i12 &= -29360129;
                    } else {
                        numValueOf3 = num5;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    } else {
                        function5 = function1;
                    }
                    num12 = numValueOf2;
                    function6 = function5;
                    num13 = num7;
                    num14 = numValueOf3;
                    num15 = numValueOf;
                    if (i10 != 0) {
                        hKDLNavigationBarAccessibility3 = null;
                    } else {
                        hKDLNavigationBarAccessibility3 = hKDLNavigationBarAccessibility;
                    }
                    i14 = i12;
                    num16 = num6;
                } else {
                    if (i17 != 0) {
                        num6 = null;
                    }
                    if ((i2 & 8) != 0) {
                        i12 &= -7169;
                        numValueOf = Integer.valueOf(R.drawable.ic_back);
                    }
                    if ((i2 & 16) != 0) {
                        numValueOf2 = Integer.valueOf(j70.c.hyperion_blue_700);
                        i12 &= -57345;
                    } else {
                        numValueOf2 = num3;
                    }
                    if (i4 != 0) {
                        function2 = null;
                    }
                    if (i6 != 0) {
                        num7 = null;
                    }
                    if ((i2 & 128) != 0) {
                        numValueOf3 = Integer.valueOf(j70.c.hyperion_blue_700);
                        i12 &= -29360129;
                    } else {
                        numValueOf3 = num5;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    } else {
                        function5 = function1;
                    }
                    num12 = numValueOf2;
                    function6 = function5;
                    num13 = num7;
                    num14 = numValueOf3;
                    num15 = numValueOf;
                    if (i10 != 0) {
                        hKDLNavigationBarAccessibility3 = null;
                    } else {
                        hKDLNavigationBarAccessibility3 = hKDLNavigationBarAccessibility;
                    }
                    i14 = i12;
                    num16 = num6;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(588970960, i14, -1, "com.disney.hkdlcore.views.components.HKDLNavigationBar (HKDLNavigationBar.kt:47)");
                }
                i15 = 1879048192 & i14;
                if (i15 == 536870912) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO = composerD.O();
                if (z2) {
                    objO = new Function1() { // from class: com.disney.hkdlcore.views.components.i
                        public final Object invoke(Object obj) {
                            return HKDLNavigationBarKt.HKDLNavigationBar$lambda$0$0(hKDLNavigationBarAccessibility3, (f0) obj);
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function1() { // from class: com.disney.hkdlcore.views.components.i
                        public final Object invoke(Object obj) {
                            return HKDLNavigationBarKt.HKDLNavigationBar$lambda$0$0(hKDLNavigationBarAccessibility3, (f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierI3 = g3.i(g3.h(u.f(modifier, false, (Function1) objO, 1, (Object) null), BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(45));
                y1.e.a aVar6 = y1.e.a;
                d0 d0VarI5 = androidx.compose.foundation.layout.p.i(aVar6.o(), false);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI7 = composerD.i();
                Modifier modifierE7 = androidx.compose.ui.c.e(composerD, modifierI3);
                w2.g.a aVar7 = w2.g.y0;
                function0A = aVar7.a();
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
                q3.b(composerA, d0VarI5, aVar7.e());
                q3.b(composerA, c0VarI7, aVar7.g());
                function2B = aVar7.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE7, aVar7.f());
                v vVar3 = v.a;
                aVar = Modifier.a;
                Modifier modifierP3 = o2.p(g3.f(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(16), BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
                d0 d0VarB3 = b3.b(androidx.compose.foundation.layout.i.a.h(), aVar6.i(), composerD, 54);
                iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI8 = composerD.i();
                Modifier modifierE8 = androidx.compose.ui.c.e(composerD, modifierP3);
                function0A2 = aVar7.a();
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
                q3.b(composerA2, d0VarB3, aVar7.e());
                q3.b(composerA2, c0VarI8, aVar7.g());
                function2B2 = aVar7.b();
                if (composerA2.C()) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE8, aVar7.f());
                f3 f3Var3 = f3.a;
                if (num15 != null) {
                    composerD.v(286094172);
                } else {
                    composerD.v(286094172);
                }
                composerD.t();
                if (num16 == null) {
                    composerD.v(289636541);
                    composerD.t();
                    i0VarL = null;
                    i16 = 0;
                } else {
                    composerD.v(289636542);
                    i16 = 0;
                    long jA5 = b3.a.a(num16.intValue(), composerD, 0);
                    composerD.t();
                    i0VarL = i0.l(jA5);
                }
                if (i0VarL == null) {
                    composerD.v(1949007400);
                    jZ = b3.a.a(R.color.hyperion_slate_900, composerD, i16);
                    composerD.t();
                } else {
                    composerD.v(1949005385);
                    composerD.t();
                    jZ = i0VarL.z();
                }
                Modifier modifierC3 = e3.c(f3Var3, aVar, 1.0f, false, 2, (Object) null);
                if (i15 == 536870912) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objO2 = composerD.O();
                if (z3) {
                    objO2 = new Function1() { // from class: com.disney.hkdlcore.views.components.k
                        public final Object invoke(Object obj) {
                            return HKDLNavigationBarKt.HKDLNavigationBar$lambda$1$0$5$0(hKDLNavigationBarAccessibility3, (f0) obj);
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: com.disney.hkdlcore.views.components.k
                        public final Object invoke(Object obj) {
                            return HKDLNavigationBarKt.HKDLNavigationBar$lambda$1$0$5$0(hKDLNavigationBarAccessibility3, (f0) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                Integer num19 = num16;
                hKDLNavigationBarAccessibility4 = hKDLNavigationBarAccessibility3;
                af.g(str, u.f(modifierC3, false, (Function1) objO2, 1, (Object) null), jZ, (i3) null, w.f(16), (y) null, k3.d0.b.c(), k3.m.b(new k3.k[]{s.b(R.font.inspiretwdc_black, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(r3.j.b.a()), w.f((int) r10), 0, false, 0, 0, (Function1) null, (z2) null, composerD, ((i14 >> 3) & 14) | 1597440, 48, 258856);
                if (num13 != null) {
                    hKDLNavigationBarAccessibility5 = hKDLNavigationBarAccessibility4;
                    composerD.v(291359801);
                    j3.a(g3.r(aVar, u3.h.h(24)), composerD, 6);
                    composerD.t();
                } else {
                    hKDLNavigationBarAccessibility5 = hKDLNavigationBarAccessibility4;
                    composerD.v(291359801);
                    j3.a(g3.r(aVar, u3.h.h(24)), composerD, 6);
                    composerD.t();
                }
                composerD.l();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                hKDLNavigationBarAccessibility2 = hKDLNavigationBarAccessibility5;
                composer2 = composerD;
                num10 = num15;
                num11 = num12;
                num7 = num13;
                num8 = num14;
                function3 = function6;
                function4 = function2;
                num9 = num19;
            } else {
                composerD.r();
                num8 = num5;
                function3 = function1;
                composer2 = composerD;
                num9 = num6;
                num10 = numValueOf;
                function4 = function2;
                num11 = num3;
                hKDLNavigationBarAccessibility2 = hKDLNavigationBarAccessibility;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.components.m
                    public final Object invoke(Object obj, Object obj2) {
                        return HKDLNavigationBarKt.HKDLNavigationBar$lambda$2(modifier, str, num9, num10, num11, function4, num7, num8, function3, hKDLNavigationBarAccessibility2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 196608;
        function2 = function0;
        i6 = i2 & 64;
        if (i6 != 0) {
            i3 |= 1572864;
            num7 = num4;
        } else {
            num7 = num4;
            if ((i & 1572864) == 0) {
                if (composerD.changed(num7)) {
                    i7 = 1048576;
                } else {
                    i7 = 524288;
                }
                i3 |= i7;
            }
        }
        if ((i & 12582912) != 0) {
            i3 |= ((i2 & 128) == 0 || !composerD.changed(num5)) ? 4194304 : 8388608;
        }
        i8 = i2 & 256;
        if (i8 != 0) {
            i3 |= 100663296;
        } else if ((i & 100663296) == 0) {
            if (composerD.R(function1)) {
                i9 = 67108864;
            } else {
                i9 = 33554432;
            }
            i3 |= i9;
        }
        i10 = i2 & 512;
        i11 = i3;
        if (i10 != 0) {
            i12 = i11 | 805306368;
        } else {
            if ((i & 805306368) == 0) {
                if (composerD.changed(hKDLNavigationBarAccessibility)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i11 |= i13;
            }
            i12 = i11;
        }
        if ((i12 & 306783379) != 306783378) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i12 & 1)) {
            composerD.S();
            if ((i & 1) != 0) {
                if (i17 != 0) {
                    num6 = null;
                }
                if ((i2 & 8) != 0) {
                    i12 &= -7169;
                    numValueOf = Integer.valueOf(R.drawable.ic_back);
                }
                if ((i2 & 16) != 0) {
                    numValueOf2 = Integer.valueOf(j70.c.hyperion_blue_700);
                    i12 &= -57345;
                } else {
                    numValueOf2 = num3;
                }
                if (i4 != 0) {
                    function2 = null;
                }
                if (i6 != 0) {
                    num7 = null;
                }
                if ((i2 & 128) != 0) {
                    numValueOf3 = Integer.valueOf(j70.c.hyperion_blue_700);
                    i12 &= -29360129;
                } else {
                    numValueOf3 = num5;
                }
                if (i8 != 0) {
                    function5 = null;
                } else {
                    function5 = function1;
                }
                num12 = numValueOf2;
                function6 = function5;
                num13 = num7;
                num14 = numValueOf3;
                num15 = numValueOf;
                if (i10 != 0) {
                    hKDLNavigationBarAccessibility3 = null;
                } else {
                    hKDLNavigationBarAccessibility3 = hKDLNavigationBarAccessibility;
                }
                i14 = i12;
                num16 = num6;
            } else {
                if (i17 != 0) {
                    num6 = null;
                }
                if ((i2 & 8) != 0) {
                    i12 &= -7169;
                    numValueOf = Integer.valueOf(R.drawable.ic_back);
                }
                if ((i2 & 16) != 0) {
                    numValueOf2 = Integer.valueOf(j70.c.hyperion_blue_700);
                    i12 &= -57345;
                } else {
                    numValueOf2 = num3;
                }
                if (i4 != 0) {
                    function2 = null;
                }
                if (i6 != 0) {
                    num7 = null;
                }
                if ((i2 & 128) != 0) {
                    numValueOf3 = Integer.valueOf(j70.c.hyperion_blue_700);
                    i12 &= -29360129;
                } else {
                    numValueOf3 = num5;
                }
                if (i8 != 0) {
                    function5 = null;
                } else {
                    function5 = function1;
                }
                num12 = numValueOf2;
                function6 = function5;
                num13 = num7;
                num14 = numValueOf3;
                num15 = numValueOf;
                if (i10 != 0) {
                    hKDLNavigationBarAccessibility3 = null;
                } else {
                    hKDLNavigationBarAccessibility3 = hKDLNavigationBarAccessibility;
                }
                i14 = i12;
                num16 = num6;
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(588970960, i14, -1, "com.disney.hkdlcore.views.components.HKDLNavigationBar (HKDLNavigationBar.kt:47)");
            }
            i15 = 1879048192 & i14;
            if (i15 == 536870912) {
                z2 = true;
            } else {
                z2 = false;
            }
            objO = composerD.O();
            if (z2) {
                objO = new Function1() { // from class: com.disney.hkdlcore.views.components.i
                    public final Object invoke(Object obj) {
                        return HKDLNavigationBarKt.HKDLNavigationBar$lambda$0$0(hKDLNavigationBarAccessibility3, (f0) obj);
                    }
                };
                composerD.I(objO);
            } else {
                objO = new Function1() { // from class: com.disney.hkdlcore.views.components.i
                    public final Object invoke(Object obj) {
                        return HKDLNavigationBarKt.HKDLNavigationBar$lambda$0$0(hKDLNavigationBarAccessibility3, (f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierI4 = g3.i(g3.h(u.f(modifier, false, (Function1) objO, 1, (Object) null), BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(45));
            y1.e.a aVar8 = y1.e.a;
            d0 d0VarI6 = androidx.compose.foundation.layout.p.i(aVar8.o(), false);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI9 = composerD.i();
            Modifier modifierE9 = androidx.compose.ui.c.e(composerD, modifierI4);
            w2.g.a aVar9 = w2.g.y0;
            function0A = aVar9.a();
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
            q3.b(composerA, d0VarI6, aVar9.e());
            q3.b(composerA, c0VarI9, aVar9.g());
            function2B = aVar9.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE9, aVar9.f());
            v vVar4 = v.a;
            aVar = Modifier.a;
            Modifier modifierP4 = o2.p(g3.f(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(16), BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
            d0 d0VarB4 = b3.b(androidx.compose.foundation.layout.i.a.h(), aVar8.i(), composerD, 54);
            iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI10 = composerD.i();
            Modifier modifierE10 = androidx.compose.ui.c.e(composerD, modifierP4);
            function0A2 = aVar9.a();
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
            q3.b(composerA2, d0VarB4, aVar9.e());
            q3.b(composerA2, c0VarI10, aVar9.g());
            function2B2 = aVar9.b();
            if (composerA2.C()) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            } else {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE10, aVar9.f());
            f3 f3Var4 = f3.a;
            if (num15 != null) {
                composerD.v(286094172);
            } else {
                composerD.v(286094172);
            }
            composerD.t();
            if (num16 == null) {
                composerD.v(289636541);
                composerD.t();
                i0VarL = null;
                i16 = 0;
            } else {
                composerD.v(289636542);
                i16 = 0;
                long jA6 = b3.a.a(num16.intValue(), composerD, 0);
                composerD.t();
                i0VarL = i0.l(jA6);
            }
            if (i0VarL == null) {
                composerD.v(1949007400);
                jZ = b3.a.a(R.color.hyperion_slate_900, composerD, i16);
                composerD.t();
            } else {
                composerD.v(1949005385);
                composerD.t();
                jZ = i0VarL.z();
            }
            Modifier modifierC4 = e3.c(f3Var4, aVar, 1.0f, false, 2, (Object) null);
            if (i15 == 536870912) {
                z3 = true;
            } else {
                z3 = false;
            }
            objO2 = composerD.O();
            if (z3) {
                objO2 = new Function1() { // from class: com.disney.hkdlcore.views.components.k
                    public final Object invoke(Object obj) {
                        return HKDLNavigationBarKt.HKDLNavigationBar$lambda$1$0$5$0(hKDLNavigationBarAccessibility3, (f0) obj);
                    }
                };
                composerD.I(objO2);
            } else {
                objO2 = new Function1() { // from class: com.disney.hkdlcore.views.components.k
                    public final Object invoke(Object obj) {
                        return HKDLNavigationBarKt.HKDLNavigationBar$lambda$1$0$5$0(hKDLNavigationBarAccessibility3, (f0) obj);
                    }
                };
                composerD.I(objO2);
            }
            Integer num110 = num16;
            hKDLNavigationBarAccessibility4 = hKDLNavigationBarAccessibility3;
            af.g(str, u.f(modifierC4, false, (Function1) objO2, 1, (Object) null), jZ, (i3) null, w.f(16), (y) null, k3.d0.b.c(), k3.m.b(new k3.k[]{s.b(R.font.inspiretwdc_black, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(r3.j.b.a()), w.f((int) r10), 0, false, 0, 0, (Function1) null, (z2) null, composerD, ((i14 >> 3) & 14) | 1597440, 48, 258856);
            if (num13 != null) {
                hKDLNavigationBarAccessibility5 = hKDLNavigationBarAccessibility4;
                composerD.v(291359801);
                j3.a(g3.r(aVar, u3.h.h(24)), composerD, 6);
                composerD.t();
            } else {
                hKDLNavigationBarAccessibility5 = hKDLNavigationBarAccessibility4;
                composerD.v(291359801);
                j3.a(g3.r(aVar, u3.h.h(24)), composerD, 6);
                composerD.t();
            }
            composerD.l();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            hKDLNavigationBarAccessibility2 = hKDLNavigationBarAccessibility5;
            composer2 = composerD;
            num10 = num15;
            num11 = num12;
            num7 = num13;
            num8 = num14;
            function3 = function6;
            function4 = function2;
            num9 = num110;
        } else {
            composerD.r();
            num8 = num5;
            function3 = function1;
            composer2 = composerD;
            num9 = num6;
            num10 = numValueOf;
            function4 = function2;
            num11 = num3;
            hKDLNavigationBarAccessibility2 = hKDLNavigationBarAccessibility;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.components.m
                public final Object invoke(Object obj, Object obj2) {
                    return HKDLNavigationBarKt.HKDLNavigationBar$lambda$2(modifier, str, num9, num10, num11, function4, num7, num8, function3, hKDLNavigationBarAccessibility2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HKDLNavigationBar$lambda$0$0(HKDLNavigationBarAccessibility hKDLNavigationBarAccessibility, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        String navBarContentDescription = hKDLNavigationBarAccessibility != null ? hKDLNavigationBarAccessibility.getNavBarContentDescription() : null;
        if (navBarContentDescription == null) {
            navBarContentDescription = C4Constants.LogDomain.DEFAULT;
        }
        d3.d0.d0(f0Var, navBarContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HKDLNavigationBar$lambda$1$0$1$0(HKDLNavigationBarAccessibility hKDLNavigationBarAccessibility, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        String leftIconContentDescription = hKDLNavigationBarAccessibility != null ? hKDLNavigationBarAccessibility.getLeftIconContentDescription() : null;
        if (leftIconContentDescription == null) {
            leftIconContentDescription = C4Constants.LogDomain.DEFAULT;
        }
        d3.d0.d0(f0Var, leftIconContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HKDLNavigationBar$lambda$1$0$5$0(HKDLNavigationBarAccessibility hKDLNavigationBarAccessibility, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        String titleContentDescription = hKDLNavigationBarAccessibility != null ? hKDLNavigationBarAccessibility.getTitleContentDescription() : null;
        if (titleContentDescription == null) {
            titleContentDescription = C4Constants.LogDomain.DEFAULT;
        }
        d3.d0.d0(f0Var, titleContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HKDLNavigationBar$lambda$1$0$7$0(HKDLNavigationBarAccessibility hKDLNavigationBarAccessibility, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        String rightIconContentDescription = hKDLNavigationBarAccessibility != null ? hKDLNavigationBarAccessibility.getRightIconContentDescription() : null;
        if (rightIconContentDescription == null) {
            rightIconContentDescription = C4Constants.LogDomain.DEFAULT;
        }
        d3.d0.d0(f0Var, rightIconContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HKDLNavigationBar$lambda$2(Modifier modifier, String str, Integer num, Integer num2, Integer num3, Function0 function0, Integer num4, Integer num5, Function0 function1, HKDLNavigationBarAccessibility hKDLNavigationBarAccessibility, int i, int i2, Composer composer, int i3) {
        HKDLNavigationBar(modifier, str, num, num2, num3, function0, num4, num5, function1, hKDLNavigationBarAccessibility, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void PreviewNavigationBar(Composer composer, final int i) {
        Composer composerD = composer.D(1565401080);
        if (composerD.g(i != 0, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1565401080, i, -1, "com.disney.hkdlcore.views.components.PreviewNavigationBar (HKDLNavigationBar.kt:133)");
            }
            Modifier modifierD = androidx.compose.foundation.h.d(g3.h(Modifier.a, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), b3.a.a(R.color.color_EE5b6c, composerD, 0), (x1) null, 2, (Object) null);
            Integer numValueOf = Integer.valueOf(R.color.color_00233C);
            Integer numValueOf2 = Integer.valueOf(R.drawable.ic_back);
            Integer numValueOf3 = Integer.valueOf(R.color.color_00233C);
            Object objO = composerD.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = new Function0() { // from class: com.disney.hkdlcore.views.components.f
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerD.I(objO);
            }
            Function0 function0 = (Function0) objO;
            Integer numValueOf4 = Integer.valueOf(R.drawable.ic_back);
            Object objO2 = composerD.O();
            if (objO2 == aVar.a()) {
                objO2 = new Function0() { // from class: com.disney.hkdlcore.views.components.g
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerD.I(objO2);
            }
            HKDLNavigationBar(modifierD, "Test", numValueOf, numValueOf2, numValueOf3, function0, numValueOf4, null, (Function0) objO2, null, composerD, 100859952, 640);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.components.h
                public final Object invoke(Object obj, Object obj2) {
                    return HKDLNavigationBarKt.PreviewNavigationBar$lambda$2(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewNavigationBar$lambda$2(int i, Composer composer, int i2) {
        PreviewNavigationBar(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
