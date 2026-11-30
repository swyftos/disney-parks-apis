package com.disney.hkdluilib.view.optionpickerrevamp;

import androidx.compose.foundation.k1;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import b3.a;
import c2.e;
import com.disney.hkdluilib.view.optionpickerrevamp.CustomButtonKt;
import com.google.android.gms.vision.barcode.Barcode;
import d3.f0;
import d3.u;
import g1.af;
import g1.wa;
import g3.z2;
import j70.c;
import j70.f;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.q3;
import k3.d0;
import k3.k;
import k3.l;
import k3.m;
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
import r3.j;
import u3.h;
import u3.w;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a\u0087\u0001\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0011\u001a\u00020\u00002\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u000f\u0010\u0018\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "text", "buttonContentDescription", "Landroidx/compose/ui/graphics/i0;", "buttonColor", "Lu3/v;", "textSize", "lineHeight", "Lk3/d0;", "fontWeight", "Lk3/l;", "fontFamily", "Lr3/j;", "textAlign", "textModifier", "defaultPaddingModifier", "Lkotlin/Function0;", "", "onClick", "CustomButton-Aru_TVg", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/i0;JJLk3/d0;Lk3/l;ILandroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;III)V", "CustomButton", "CustomButtonP", "(Landroidx/compose/runtime/Composer;I)V", "hkdl-ui-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCustomButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomButton.kt\ncom/disney/hkdluilib/view/optionpickerrevamp/CustomButtonKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,84:1\n113#2:85\n113#2:86\n113#2:93\n1282#3,6:87\n1282#3,6:94\n1282#3,6:100\n1282#3,6:147\n70#4:106\n67#4,9:107\n77#4:146\n80#5,6:116\n87#5,3:131\n90#5,2:140\n94#5:145\n391#6,9:122\n400#6,3:142\n4360#7,6:134\n*S KotlinDebug\n*F\n+ 1 CustomButton.kt\ncom/disney/hkdluilib/view/optionpickerrevamp/CustomButtonKt\n*L\n41#1:85\n42#1:86\n50#1:93\n47#1:87,6\n53#1:94,6\n57#1:100,6\n83#1:147,6\n45#1:106\n45#1:107,9\n45#1:146\n45#1:116,6\n45#1:131,3\n45#1:140,2\n45#1:145\n45#1:122,9\n45#1:142,3\n45#1:134,6\n*E\n"})
public final class CustomButtonKt {
    /* JADX WARN: Code duplicated, block: B:100:0x012b  */
    /* JADX WARN: Code duplicated, block: B:108:0x0141  */
    /* JADX WARN: Code duplicated, block: B:111:0x0149  */
    /* JADX WARN: Code duplicated, block: B:113:0x014f  */
    /* JADX WARN: Code duplicated, block: B:114:0x0152  */
    /* JADX WARN: Code duplicated, block: B:122:0x016c  */
    /* JADX WARN: Code duplicated, block: B:125:0x0175  */
    /* JADX WARN: Code duplicated, block: B:143:0x01bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:144:0x01be  */
    /* JADX WARN: Code duplicated, block: B:145:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:147:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:148:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:150:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:152:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:155:0x01df  */
    /* JADX WARN: Code duplicated, block: B:156:0x0207  */
    /* JADX WARN: Code duplicated, block: B:159:0x020c  */
    /* JADX WARN: Code duplicated, block: B:160:0x0215  */
    /* JADX WARN: Code duplicated, block: B:163:0x021a  */
    /* JADX WARN: Code duplicated, block: B:164:0x023c  */
    /* JADX WARN: Code duplicated, block: B:167:0x0246  */
    /* JADX WARN: Code duplicated, block: B:169:0x026a  */
    /* JADX WARN: Code duplicated, block: B:172:0x0276  */
    /* JADX WARN: Code duplicated, block: B:175:0x0284  */
    /* JADX WARN: Code duplicated, block: B:176:0x0286  */
    /* JADX WARN: Code duplicated, block: B:181:0x0296  */
    /* JADX WARN: Code duplicated, block: B:184:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:185:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:188:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:191:0x0320  */
    /* JADX WARN: Code duplicated, block: B:192:0x0323  */
    /* JADX WARN: Code duplicated, block: B:197:0x0331  */
    /* JADX WARN: Code duplicated, block: B:200:0x0383  */
    /* JADX WARN: Code duplicated, block: B:203:0x038f  */
    /* JADX WARN: Code duplicated, block: B:204:0x0393  */
    /* JADX WARN: Code duplicated, block: B:209:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:212:0x042e  */
    /* JADX WARN: Code duplicated, block: B:214:0x043d  */
    /* JADX WARN: Code duplicated, block: B:217:0x0452  */
    /* JADX WARN: Code duplicated, block: B:219:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0079  */
    /* JADX WARN: Code duplicated, block: B:38:0x007e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0084  */
    /* JADX WARN: Code duplicated, block: B:42:0x008a  */
    /* JADX WARN: Code duplicated, block: B:43:0x008d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0097  */
    /* JADX WARN: Code duplicated, block: B:48:0x009c  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00df  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:82:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:83:0x0100  */
    /* JADX WARN: Code duplicated, block: B:86:0x0107  */
    /* JADX WARN: Code duplicated, block: B:89:0x010f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0125  */
    /* JADX INFO: renamed from: CustomButton-Aru_TVg, reason: not valid java name */
    public static final void m102CustomButtonAru_TVg(final Modifier modifier, final String str, final String str2, i0 i0Var, long j, long j2, d0 d0Var, l lVar, int i, Modifier modifier2, Modifier modifier3, final Function0<Unit> function0, Composer composer, final int i2, final int i3, final int i4) {
        int i5;
        int i6;
        long j3;
        int i7;
        int i8;
        long jF;
        int i9;
        int i10;
        final d0 d0VarB;
        int i11;
        l lVar2;
        int i12;
        int i13;
        boolean z;
        Composer composer2;
        final i0 i0Var2;
        final int i14;
        final long j4;
        final l lVar3;
        final long j5;
        final Modifier modifier4;
        final Modifier modifier5;
        d3 d3VarF;
        i0 i0Var3;
        long jF2;
        l lVarB;
        int iA;
        Modifier modifierH;
        Modifier modifierO;
        int i15;
        d0 d0Var2;
        long j6;
        i0 i0Var4;
        int i16;
        boolean z2;
        Object objO;
        long jZ;
        Object objO2;
        Composer.a aVar;
        boolean z3;
        Object objO3;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        int i17;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(str2, "buttonContentDescription");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Composer composerD = composer.D(-961278994);
        if ((i2 & 6) == 0) {
            i5 = (composerD.changed(modifier) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= composerD.changed(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= composerD.changed(str2) ? 256 : Barcode.ITF;
        }
        int i18 = i4 & 8;
        if (i18 == 0) {
            if ((i2 & 3072) == 0) {
                i5 |= composerD.changed(i0Var) ? Barcode.PDF417 : Barcode.UPC_E;
            }
            i6 = i4 & 16;
            if (i6 != 0) {
                i5 |= 24576;
                j3 = j;
            } else {
                j3 = j;
                if ((i2 & 24576) == 0) {
                    if (composerD.A(j3)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i5 |= i7;
                }
            }
            i8 = i4 & 32;
            if (i8 != 0) {
                i5 |= 196608;
                jF = j2;
            } else {
                jF = j2;
                if ((i2 & 196608) == 0) {
                    if (composerD.A(jF)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
            }
            i10 = i4 & 64;
            if (i10 != 0) {
                i5 |= 1572864;
                d0VarB = d0Var;
            } else {
                d0VarB = d0Var;
                if ((i2 & 1572864) == 0) {
                    if (composerD.changed(d0VarB)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i5 |= i11;
                }
            }
            if ((i2 & 12582912) == 0) {
                if ((i4 & Barcode.ITF) == 0) {
                    lVar2 = lVar;
                    int i19 = composerD.changed(lVar2) ? 8388608 : 4194304;
                    i5 |= i19;
                } else {
                    lVar2 = lVar;
                }
                i5 |= i19;
            } else {
                lVar2 = lVar;
            }
            if ((i2 & 100663296) == 0) {
                if ((i4 & 256) == 0) {
                    i12 = i;
                    int i20 = composerD.z(i12) ? 67108864 : 33554432;
                    i5 |= i20;
                } else {
                    i12 = i;
                }
                i5 |= i20;
            } else {
                i12 = i;
            }
            if ((i2 & 805306368) != 0) {
                i5 |= ((i4 & Barcode.UPC_A) == 0 || !composerD.changed(modifier2)) ? 268435456 : 536870912;
            }
            if ((i3 & 6) == 0) {
                i13 = i3 | (((i4 & Barcode.UPC_E) == 0 || !composerD.changed(modifier3)) ? 2 : 4);
            } else {
                i13 = i3;
            }
            if ((i3 & 48) == 0) {
                if (composerD.R(function0)) {
                    i17 = 32;
                } else {
                    i17 = 16;
                }
                i13 |= i17;
            }
            if ((i5 & 306783379) == 306783378 || (i13 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i5 & 1)) {
                composerD.S();
                if ((i2 & 1) != 0 || composerD.s()) {
                    if (i18 != 0) {
                        i0Var3 = null;
                    } else {
                        i0Var3 = i0Var;
                    }
                    if (i6 != 0) {
                        jF2 = w.f(12);
                    } else {
                        jF2 = j3;
                    }
                    if (i8 != 0) {
                        jF = w.f(18);
                    }
                    if (i10 != 0) {
                        d0VarB = d0.b.b();
                    }
                    if ((i4 & Barcode.ITF) != 0) {
                        lVarB = m.b(new k[]{s.b(f.twdc_font_medium, (d0) null, 0, 0, 14, (Object) null)});
                        i5 &= -29360129;
                    } else {
                        lVarB = lVar2;
                    }
                    if ((i4 & 256) != 0) {
                        iA = j.b.a();
                        i5 &= -234881025;
                    } else {
                        iA = i12;
                    }
                    if ((i4 & Barcode.UPC_A) != 0) {
                        modifierH = g3.h(o2.o(Modifier.a, h.h(8), h.h(2)), 0.0f, 1, (Object) null);
                        i5 &= -1879048193;
                    } else {
                        modifierH = modifier2;
                    }
                    if ((i4 & Barcode.UPC_E) != 0) {
                        modifierO = o2.o(Modifier.a, h.h(8), h.h(2));
                        i13 &= -15;
                    } else {
                        modifierO = modifier3;
                    }
                    i15 = iA;
                    d0Var2 = d0VarB;
                    j6 = jF;
                    i0Var4 = i0Var3;
                    i16 = i13;
                    lVar2 = lVarB;
                } else {
                    composerD.r();
                    if ((i4 & Barcode.ITF) != 0) {
                        i5 &= -29360129;
                    }
                    if ((i4 & 256) != 0) {
                        i5 &= -234881025;
                    }
                    if ((i4 & Barcode.UPC_A) != 0) {
                        i5 &= -1879048193;
                    }
                    if ((i4 & Barcode.UPC_E) != 0) {
                        i13 &= -15;
                    }
                    i0Var4 = i0Var;
                    modifierH = modifier2;
                    modifierO = modifier3;
                    i15 = i12;
                    jF2 = j3;
                    j6 = jF;
                    d0Var2 = d0VarB;
                    i16 = i13;
                }
                composerD.J();
                if (d.P()) {
                    d.Y(-961278994, i5, i16, "com.disney.hkdluilib.view.optionpickerrevamp.CustomButton (CustomButton.kt:43)");
                }
                if ((i5 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO = composerD.O();
                if (z2 || objO == Composer.a.a()) {
                    objO = new Function1() { // from class: dm.i
                        public final Object invoke(Object obj) {
                            return CustomButtonKt.CustomButton_Aru_TVg$lambda$0$0(str2, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierA = e.a(u.f(modifier, false, (Function1) objO, 1, (Object) null), n0.h.d(h.h(999)));
                if (i0Var4 == null) {
                    composerD.v(-371118666);
                    jZ = a.a(c.hyperion_blue_600, composerD, 0);
                    composerD.t();
                } else {
                    composerD.v(-371119131);
                    composerD.t();
                    jZ = i0Var4.z();
                }
                Modifier modifierD = androidx.compose.foundation.h.d(modifierA, jZ, (x1) null, 2, (Object) null);
                objO2 = composerD.O();
                aVar = Composer.a;
                if (objO2 == aVar.a()) {
                    objO2 = e0.l.a();
                    composerD.I(objO2);
                }
                e0.m mVar = (e0.m) objO2;
                k1 k1VarE = wa.e(false, 0.0f, a.a(c.dark_blue_icon_tapped, composerD, 0), 3, (Object) null);
                if ((i16 & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objO3 = composerD.O();
                if (z3 || objO3 == aVar.a()) {
                    objO3 = new Function0() { // from class: dm.j
                        public final Object invoke() {
                            return CustomButtonKt.CustomButton_Aru_TVg$lambda$2$0(function0);
                        }
                    };
                    composerD.I(objO3);
                }
                Modifier modifierThen = z.f(modifierD, mVar, k1VarE, false, (String) null, (d3.j) null, (Function0) objO3, 28, (Object) null).then(modifierO);
                u2.d0 d0VarI = p.i(y1.e.a.o(), false);
                iHashCode = Long.hashCode(g.b(composerD, 0));
                c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierThen);
                w2.g.a aVar2 = w2.g.y0;
                function0A = aVar2.a();
                if (composerD.E() == null) {
                    g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                Modifier modifier6 = modifierH;
                q3.b(composerA, d0VarI, aVar2.e());
                q3.b(composerA, c0VarI, aVar2.g());
                function2B = aVar2.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar2.f());
                v vVar = v.a;
                int i21 = i5 >> 24;
                composer2 = composerD;
                long j7 = jF2;
                l lVar4 = lVar2;
                Modifier modifier7 = modifierO;
                af.g(str, modifier6, a.a(c.white, composerD, 0), (i3) null, j7, (y) null, d0Var2, lVar4, 0L, (r3.k) null, j.h(i15), j6, 0, false, 0, 0, (Function1) null, (z2) null, composer2, ((i5 >> 3) & 14) | (i21 & 112) | (57344 & i5) | (3670016 & i5) | (29360128 & i5), (i21 & 14) | ((i5 >> 12) & 112), 258856);
                composer2.l();
                if (d.P()) {
                    d.X();
                }
                modifier5 = modifier7;
                modifier4 = modifier6;
                j5 = j7;
                d0VarB = d0Var2;
                lVar3 = lVar4;
                j4 = j6;
                i0Var2 = i0Var4;
                i14 = i15;
            } else {
                composer2 = composerD;
                composer2.r();
                i0Var2 = i0Var;
                i14 = i12;
                j4 = jF;
                lVar3 = lVar2;
                j5 = j3;
                modifier4 = modifier2;
                modifier5 = modifier3;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: dm.k
                    public final Object invoke(Object obj, Object obj2) {
                        return CustomButtonKt.CustomButton_Aru_TVg$lambda$4(modifier, str, str2, i0Var2, j5, j4, d0VarB, lVar3, i14, modifier4, modifier5, function0, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 3072;
        i6 = i4 & 16;
        if (i6 != 0) {
            i5 |= 24576;
            j3 = j;
        } else {
            j3 = j;
            if ((i2 & 24576) == 0) {
                if (composerD.A(j3)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i5 |= i7;
            }
        }
        i8 = i4 & 32;
        if (i8 != 0) {
            i5 |= 196608;
            jF = j2;
        } else {
            jF = j2;
            if ((i2 & 196608) == 0) {
                if (composerD.A(jF)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i5 |= i9;
            }
        }
        i10 = i4 & 64;
        if (i10 != 0) {
            i5 |= 1572864;
            d0VarB = d0Var;
        } else {
            d0VarB = d0Var;
            if ((i2 & 1572864) == 0) {
                if (composerD.changed(d0VarB)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i5 |= i11;
            }
        }
        if ((i2 & 12582912) == 0) {
            if ((i4 & Barcode.ITF) == 0) {
                lVar2 = lVar;
                if (composerD.changed(lVar2)) {
                }
                i5 |= i19;
            } else {
                lVar2 = lVar;
            }
            i5 |= i19;
        } else {
            lVar2 = lVar;
        }
        if ((i2 & 100663296) == 0) {
            if ((i4 & 256) == 0) {
                i12 = i;
                if (composerD.z(i12)) {
                }
                i5 |= i20;
            } else {
                i12 = i;
            }
            i5 |= i20;
        } else {
            i12 = i;
        }
        if ((i2 & 805306368) != 0) {
            i5 |= ((i4 & Barcode.UPC_A) == 0 || !composerD.changed(modifier2)) ? 268435456 : 536870912;
        }
        if ((i3 & 6) == 0) {
            i13 = i3 | (((i4 & Barcode.UPC_E) == 0 || !composerD.changed(modifier3)) ? 2 : 4);
        } else {
            i13 = i3;
        }
        if ((i3 & 48) == 0) {
            if (composerD.R(function0)) {
                i17 = 32;
            } else {
                i17 = 16;
            }
            i13 |= i17;
        }
        if ((i5 & 306783379) == 306783378) {
            z = true;
        } else {
            z = true;
        }
        if (composerD.g(z, i5 & 1)) {
            composerD.S();
            if ((i2 & 1) != 0) {
                if (i18 != 0) {
                    i0Var3 = null;
                } else {
                    i0Var3 = i0Var;
                }
                if (i6 != 0) {
                    jF2 = w.f(12);
                } else {
                    jF2 = j3;
                }
                if (i8 != 0) {
                    jF = w.f(18);
                }
                if (i10 != 0) {
                    d0VarB = d0.b.b();
                }
                if ((i4 & Barcode.ITF) != 0) {
                    lVarB = m.b(new k[]{s.b(f.twdc_font_medium, (d0) null, 0, 0, 14, (Object) null)});
                    i5 &= -29360129;
                } else {
                    lVarB = lVar2;
                }
                if ((i4 & 256) != 0) {
                    iA = j.b.a();
                    i5 &= -234881025;
                } else {
                    iA = i12;
                }
                if ((i4 & Barcode.UPC_A) != 0) {
                    modifierH = g3.h(o2.o(Modifier.a, h.h(8), h.h(2)), 0.0f, 1, (Object) null);
                    i5 &= -1879048193;
                } else {
                    modifierH = modifier2;
                }
                if ((i4 & Barcode.UPC_E) != 0) {
                    modifierO = o2.o(Modifier.a, h.h(8), h.h(2));
                    i13 &= -15;
                } else {
                    modifierO = modifier3;
                }
                i15 = iA;
                d0Var2 = d0VarB;
                j6 = jF;
                i0Var4 = i0Var3;
                i16 = i13;
                lVar2 = lVarB;
            } else {
                if (i18 != 0) {
                    i0Var3 = null;
                } else {
                    i0Var3 = i0Var;
                }
                if (i6 != 0) {
                    jF2 = w.f(12);
                } else {
                    jF2 = j3;
                }
                if (i8 != 0) {
                    jF = w.f(18);
                }
                if (i10 != 0) {
                    d0VarB = d0.b.b();
                }
                if ((i4 & Barcode.ITF) != 0) {
                    lVarB = m.b(new k[]{s.b(f.twdc_font_medium, (d0) null, 0, 0, 14, (Object) null)});
                    i5 &= -29360129;
                } else {
                    lVarB = lVar2;
                }
                if ((i4 & 256) != 0) {
                    iA = j.b.a();
                    i5 &= -234881025;
                } else {
                    iA = i12;
                }
                if ((i4 & Barcode.UPC_A) != 0) {
                    modifierH = g3.h(o2.o(Modifier.a, h.h(8), h.h(2)), 0.0f, 1, (Object) null);
                    i5 &= -1879048193;
                } else {
                    modifierH = modifier2;
                }
                if ((i4 & Barcode.UPC_E) != 0) {
                    modifierO = o2.o(Modifier.a, h.h(8), h.h(2));
                    i13 &= -15;
                } else {
                    modifierO = modifier3;
                }
                i15 = iA;
                d0Var2 = d0VarB;
                j6 = jF;
                i0Var4 = i0Var3;
                i16 = i13;
                lVar2 = lVarB;
            }
            composerD.J();
            if (d.P()) {
                d.Y(-961278994, i5, i16, "com.disney.hkdluilib.view.optionpickerrevamp.CustomButton (CustomButton.kt:43)");
            }
            if ((i5 & 896) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            objO = composerD.O();
            if (z2) {
                objO = new Function1() { // from class: dm.i
                    public final Object invoke(Object obj) {
                        return CustomButtonKt.CustomButton_Aru_TVg$lambda$0$0(str2, (d3.f0) obj);
                    }
                };
                composerD.I(objO);
            } else {
                objO = new Function1() { // from class: dm.i
                    public final Object invoke(Object obj) {
                        return CustomButtonKt.CustomButton_Aru_TVg$lambda$0$0(str2, (d3.f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierA2 = e.a(u.f(modifier, false, (Function1) objO, 1, (Object) null), n0.h.d(h.h(999)));
            if (i0Var4 == null) {
                composerD.v(-371118666);
                jZ = a.a(c.hyperion_blue_600, composerD, 0);
                composerD.t();
            } else {
                composerD.v(-371119131);
                composerD.t();
                jZ = i0Var4.z();
            }
            Modifier modifierD2 = androidx.compose.foundation.h.d(modifierA2, jZ, (x1) null, 2, (Object) null);
            objO2 = composerD.O();
            aVar = Composer.a;
            if (objO2 == aVar.a()) {
                objO2 = e0.l.a();
                composerD.I(objO2);
            }
            e0.m mVar2 = (e0.m) objO2;
            k1 k1VarE2 = wa.e(false, 0.0f, a.a(c.dark_blue_icon_tapped, composerD, 0), 3, (Object) null);
            if ((i16 & 112) == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            objO3 = composerD.O();
            if (z3) {
                objO3 = new Function0() { // from class: dm.j
                    public final Object invoke() {
                        return CustomButtonKt.CustomButton_Aru_TVg$lambda$2$0(function0);
                    }
                };
                composerD.I(objO3);
            } else {
                objO3 = new Function0() { // from class: dm.j
                    public final Object invoke() {
                        return CustomButtonKt.CustomButton_Aru_TVg$lambda$2$0(function0);
                    }
                };
                composerD.I(objO3);
            }
            Modifier modifierThen2 = z.f(modifierD2, mVar2, k1VarE2, false, (String) null, (d3.j) null, (Function0) objO3, 28, (Object) null).then(modifierO);
            u2.d0 d0VarI2 = p.i(y1.e.a.o(), false);
            iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierThen2);
            w2.g.a aVar3 = w2.g.y0;
            function0A = aVar3.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            Modifier modifier8 = modifierH;
            q3.b(composerA, d0VarI2, aVar3.e());
            q3.b(composerA, c0VarI2, aVar3.g());
            function2B = aVar3.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE2, aVar3.f());
            v vVar2 = v.a;
            int i22 = i5 >> 24;
            composer2 = composerD;
            long j8 = jF2;
            l lVar5 = lVar2;
            Modifier modifier9 = modifierO;
            af.g(str, modifier8, a.a(c.white, composerD, 0), (i3) null, j8, (y) null, d0Var2, lVar5, 0L, (r3.k) null, j.h(i15), j6, 0, false, 0, 0, (Function1) null, (z2) null, composer2, ((i5 >> 3) & 14) | (i22 & 112) | (57344 & i5) | (3670016 & i5) | (29360128 & i5), (i22 & 14) | ((i5 >> 12) & 112), 258856);
            composer2.l();
            if (d.P()) {
                d.X();
            }
            modifier5 = modifier9;
            modifier4 = modifier8;
            j5 = j8;
            d0VarB = d0Var2;
            lVar3 = lVar5;
            j4 = j6;
            i0Var2 = i0Var4;
            i14 = i15;
        } else {
            composer2 = composerD;
            composer2.r();
            i0Var2 = i0Var;
            i14 = i12;
            j4 = jF;
            lVar3 = lVar2;
            j5 = j3;
            modifier4 = modifier2;
            modifier5 = modifier3;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: dm.k
                public final Object invoke(Object obj, Object obj2) {
                    return CustomButtonKt.CustomButton_Aru_TVg$lambda$4(modifier, str, str2, i0Var2, j5, j4, d0VarB, lVar3, i14, modifier4, modifier5, function0, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void CustomButtonP(Composer composer, final int i) {
        Composer composer2;
        Composer composerD = composer.D(322587918);
        if (composerD.g(i != 0, i & 1)) {
            if (d.P()) {
                d.Y(322587918, i, -1, "com.disney.hkdluilib.view.optionpickerrevamp.CustomButtonP (CustomButton.kt:77)");
            }
            Modifier modifierH = g3.h(Modifier.a, 0.0f, 1, (Object) null);
            Object objO = composerD.O();
            if (objO == Composer.a.a()) {
                objO = new Function0() { // from class: dm.g
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerD.I(objO);
            }
            composer2 = composerD;
            m102CustomButtonAru_TVg(modifierH, "Preview", "", null, 0L, 0L, null, null, 0, null, null, (Function0) objO, composer2, 438, 48, 2040);
            if (d.P()) {
                d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: dm.h
                public final Object invoke(Object obj, Object obj2) {
                    return CustomButtonKt.CustomButtonP$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CustomButtonP$lambda$1(int i, Composer composer, int i2) {
        CustomButtonP(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CustomButton_Aru_TVg$lambda$0$0(String str, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CustomButton_Aru_TVg$lambda$2$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CustomButton_Aru_TVg$lambda$4(Modifier modifier, String str, String str2, i0 i0Var, long j, long j2, d0 d0Var, l lVar, int i, Modifier modifier2, Modifier modifier3, Function0 function0, int i2, int i3, int i4, Composer composer, int i5) {
        m102CustomButtonAru_TVg(modifier, str, str2, i0Var, j, j2, d0Var, lVar, i, modifier2, modifier3, function0, composer, k2.a(i2 | 1), k2.a(i3), i4);
        return Unit.INSTANCE;
    }
}
