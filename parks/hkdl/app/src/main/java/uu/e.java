package uu;

import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.t;
import androidx.compose.foundation.u;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.platform.g1;
import b1.b0;
import b1.w;
import b1.x;
import b1.y;
import b1.y5;
import com.disney.id.android.OneIDSCALPController;
import com.google.android.gms.vision.barcode.Barcode;
import e0.l;
import e0.m;
import e0.p;
import g3.z2;
import java.util.Map;
import k1.d3;
import k1.k2;
import k1.n3;
import k3.d0;
import k3.z;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import r3.q;
import r3.s;
import u3.v;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a©\u0001\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\r2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\r2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u0012\u001a\u00020\b2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0019²\u0006\f\u0010\u0017\u001a\u00020\b8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0018\u001a\u00020\b8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/layout/r2;", "contentPadding", "", "text", "Lu3/v;", "textSize", "", "enabled", "Lkotlin/Function0;", "", "onClick", "", "Landroidx/compose/ui/graphics/i0;", "mapColorBackground", "mapColorBorder", "mapColorText", "hapticFeedbackEnabled", "Lg3/z2;", "buttonTextStyle", "e", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/r2;Ljava/lang/String;JZLkotlin/jvm/functions/Function0;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;ZLg3/z2;Landroidx/compose/runtime/Composer;III)V", "isPressed", "isHover", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFnbBaseButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FnbBaseButton.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/button/FnbBaseButtonKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,113:1\n1282#2,6:114\n1282#2,6:120\n1282#2,6:129\n75#3:126\n113#4:127\n113#4:128\n113#4:137\n113#4:138\n85#5:135\n85#5:136\n*S KotlinDebug\n*F\n+ 1 FnbBaseButton.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/button/FnbBaseButtonKt\n*L\n41#1:114,6\n48#1:120,6\n75#1:129,6\n54#1:126\n88#1:127\n91#1:128\n99#1:137\n100#1:138\n49#1:135\n50#1:136\n*E\n"})
public final class e {
    /* JADX WARN: Code duplicated, block: B:101:0x011e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0125  */
    /* JADX WARN: Code duplicated, block: B:105:0x0129  */
    /* JADX WARN: Code duplicated, block: B:107:0x0133  */
    /* JADX WARN: Code duplicated, block: B:108:0x0136  */
    /* JADX WARN: Code duplicated, block: B:112:0x013e  */
    /* JADX WARN: Code duplicated, block: B:113:0x0147  */
    /* JADX WARN: Code duplicated, block: B:115:0x014b  */
    /* JADX WARN: Code duplicated, block: B:117:0x0155  */
    /* JADX WARN: Code duplicated, block: B:118:0x0158  */
    /* JADX WARN: Code duplicated, block: B:120:0x015f  */
    /* JADX WARN: Code duplicated, block: B:123:0x0171  */
    /* JADX WARN: Code duplicated, block: B:127:0x0179  */
    /* JADX WARN: Code duplicated, block: B:130:0x0182  */
    /* JADX WARN: Code duplicated, block: B:132:0x0189  */
    /* JADX WARN: Code duplicated, block: B:139:0x01ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:141:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:144:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:145:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:147:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:148:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:150:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:151:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:153:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:154:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:156:0x01da  */
    /* JADX WARN: Code duplicated, block: B:158:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:160:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:162:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:163:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:165:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:166:0x0203  */
    /* JADX WARN: Code duplicated, block: B:168:0x0207  */
    /* JADX WARN: Code duplicated, block: B:169:0x020c  */
    /* JADX WARN: Code duplicated, block: B:171:0x0210  */
    /* JADX WARN: Code duplicated, block: B:172:0x0213  */
    /* JADX WARN: Code duplicated, block: B:174:0x0217  */
    /* JADX WARN: Code duplicated, block: B:176:0x021d  */
    /* JADX WARN: Code duplicated, block: B:179:0x022b  */
    /* JADX WARN: Code duplicated, block: B:180:0x0236  */
    /* JADX WARN: Code duplicated, block: B:183:0x0244  */
    /* JADX WARN: Code duplicated, block: B:186:0x0285  */
    /* JADX WARN: Code duplicated, block: B:187:0x029c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:188:0x029e  */
    /* JADX WARN: Code duplicated, block: B:189:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:191:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:194:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:196:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:199:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:200:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:203:0x0314  */
    /* JADX WARN: Code duplicated, block: B:205:0x031d  */
    /* JADX WARN: Code duplicated, block: B:208:0x0346  */
    /* JADX WARN: Code duplicated, block: B:209:0x0348  */
    /* JADX WARN: Code duplicated, block: B:212:0x0358  */
    /* JADX WARN: Code duplicated, block: B:213:0x035b  */
    /* JADX WARN: Code duplicated, block: B:216:0x0365  */
    /* JADX WARN: Code duplicated, block: B:218:0x036b  */
    /* JADX WARN: Code duplicated, block: B:221:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:223:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:226:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:228:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009e  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00af  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:79:0x00da  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:92:0x0103  */
    /* JADX WARN: Code duplicated, block: B:94:0x0107  */
    /* JADX WARN: Code duplicated, block: B:96:0x0111  */
    /* JADX WARN: Code duplicated, block: B:97:0x0114  */
    public static final void e(Modifier modifier, r2 r2Var, String str, long j, boolean z, Function0<Unit> function0, Map<String, i0> map, Map<String, i0> map2, Map<String, i0> map3, boolean z2, z2 z2Var, Composer composer, final int i, final int i2, final int i3) {
        Modifier modifier2;
        int i4;
        r2 r2Var2;
        String str2;
        int i5;
        long j2;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean z3;
        final boolean z4;
        final Map<String, i0> map4;
        final Map<String, i0> map5;
        Modifier modifier3;
        final r2 r2Var3;
        final String str3;
        final long j3;
        final Function0<Unit> function1;
        final Map<String, i0> map6;
        final boolean z5;
        final z2 z2Var2;
        d3 d3VarF;
        Modifier modifier4;
        r2 r2VarC;
        String str4;
        long jA;
        boolean z6;
        final Function0<Unit> function2;
        Map<String, i0> mapEmptyMap;
        Map<String, i0> mapEmptyMap2;
        Map<String, i0> mapEmptyMap3;
        boolean z7;
        z2 z2Var3;
        int i22;
        final boolean z8;
        Object objO;
        Object objO2;
        Composer.a aVar;
        n3 n3VarA;
        n3 n3VarA2;
        i0 i0Var;
        final Ref.ObjectRef objectRef;
        int i23;
        i0 i0Var2;
        final l2.a aVar2;
        long jC;
        i0 i0Var3;
        i0 i0Var4;
        long j4;
        long jC2;
        boolean z9;
        boolean z10;
        boolean z11;
        Object objO3;
        Composer composerD = composer.D(448908247);
        int i24 = i3 & 1;
        if (i24 != 0) {
            i4 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i4 = (composerD.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i4 = i;
        }
        if ((i & 48) == 0) {
            if ((i3 & 2) == 0) {
                r2Var2 = r2Var;
                int i25 = composerD.changed(r2Var2) ? 32 : 16;
                i4 |= i25;
            } else {
                r2Var2 = r2Var;
            }
            i4 |= i25;
        } else {
            r2Var2 = r2Var;
        }
        int i26 = i3 & 4;
        if (i26 == 0) {
            if ((i & 384) == 0) {
                str2 = str;
                i4 |= composerD.changed(str2) ? 256 : Barcode.ITF;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i & 3072) == 0) {
                    j2 = j;
                    if (composerD.A(j2)) {
                        i6 = Barcode.PDF417;
                    } else {
                        i6 = Barcode.UPC_E;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 16;
                if (i7 != 0) {
                    if ((i & 24576) == 0) {
                        if (composerD.w(z)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i4 |= i8;
                    }
                    i9 = i3 & 32;
                    if (i9 != 0) {
                        i4 |= 196608;
                    } else if ((i & 196608) == 0) {
                        if (composerD.R(function0)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i4 |= i10;
                    }
                    i11 = i3 & 64;
                    if (i11 != 0) {
                        i4 |= 1572864;
                    } else if ((i & 1572864) == 0) {
                        if (composerD.R(map)) {
                            i12 = 1048576;
                        } else {
                            i12 = 524288;
                        }
                        i4 |= i12;
                    }
                    i13 = i3 & Barcode.ITF;
                    if (i13 != 0) {
                        if ((i & 12582912) == 0) {
                            if (composerD.R(map2)) {
                                i14 = 8388608;
                            } else {
                                i14 = 4194304;
                            }
                            i4 |= i14;
                        }
                        i15 = i3 & 256;
                        if (i15 != 0) {
                            if ((i & 100663296) == 0) {
                                if (composerD.R(map3)) {
                                    i16 = 67108864;
                                } else {
                                    i16 = 33554432;
                                }
                                i4 |= i16;
                            }
                            i17 = i3 & Barcode.UPC_A;
                            if (i17 != 0) {
                                if ((i & 805306368) == 0) {
                                    if (composerD.w(z2)) {
                                        i18 = 536870912;
                                    } else {
                                        i18 = 268435456;
                                    }
                                    i4 |= i18;
                                }
                                i19 = i3 & Barcode.UPC_E;
                                if (i19 != 0) {
                                    i20 = i2 | 6;
                                } else if ((i2 & 6) == 0) {
                                    if (composerD.changed(z2Var)) {
                                        i21 = 4;
                                    } else {
                                        i21 = 2;
                                    }
                                    i20 = i2 | i21;
                                } else {
                                    i20 = i2;
                                }
                                if ((i4 & 306783379) == 306783378 || (i20 & 3) != 2) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (composerD.g(z3, i4 & 1)) {
                                    composerD.S();
                                    if ((i & 1) != 0 || composerD.s()) {
                                        if (i24 != 0) {
                                            modifier4 = Modifier.a;
                                        } else {
                                            modifier4 = modifier2;
                                        }
                                        if ((i3 & 2) != 0) {
                                            r2VarC = x.a.c();
                                            i4 &= -113;
                                        } else {
                                            r2VarC = r2Var2;
                                        }
                                        if (i26 != 0) {
                                            str4 = "";
                                        } else {
                                            str4 = str2;
                                        }
                                        if (i5 != 0) {
                                            jA = v.b.a();
                                        } else {
                                            jA = j2;
                                        }
                                        if (i7 != 0) {
                                            z6 = true;
                                        } else {
                                            z6 = z;
                                        }
                                        if (i9 != 0) {
                                            objO = composerD.O();
                                            if (objO == Composer.a.a()) {
                                                objO = new Function0() { // from class: uu.a
                                                    public final Object invoke() {
                                                        return e.f();
                                                    }
                                                };
                                                composerD.I(objO);
                                            }
                                            function2 = (Function0) objO;
                                        } else {
                                            function2 = function0;
                                        }
                                        if (i11 != 0) {
                                            mapEmptyMap = MapsKt.emptyMap();
                                        } else {
                                            mapEmptyMap = map;
                                        }
                                        if (i13 != 0) {
                                            mapEmptyMap2 = MapsKt.emptyMap();
                                        } else {
                                            mapEmptyMap2 = map2;
                                        }
                                        if (i15 != 0) {
                                            mapEmptyMap3 = MapsKt.emptyMap();
                                        } else {
                                            mapEmptyMap3 = map3;
                                        }
                                        if (i17 != 0) {
                                            z7 = false;
                                        } else {
                                            z7 = z2;
                                        }
                                        if (i19 != 0) {
                                            z2Var3 = null;
                                        } else {
                                            z2Var3 = z2Var;
                                        }
                                        i22 = i4;
                                        z8 = z7;
                                    } else {
                                        composerD.r();
                                        if ((i3 & 2) != 0) {
                                            i4 &= -113;
                                        }
                                        function2 = function0;
                                        mapEmptyMap3 = map3;
                                        z2Var3 = z2Var;
                                        modifier4 = modifier2;
                                        i22 = i4;
                                        r2VarC = r2Var2;
                                        str4 = str2;
                                        jA = j2;
                                        z6 = z;
                                        mapEmptyMap = map;
                                        mapEmptyMap2 = map2;
                                        z8 = z2;
                                    }
                                    composerD.J();
                                    r2 r2Var4 = r2VarC;
                                    if (androidx.compose.runtime.d.P()) {
                                        androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                                    }
                                    objO2 = composerD.O();
                                    aVar = Composer.a;
                                    if (objO2 == aVar.a()) {
                                        objO2 = l.a();
                                        composerD.I(objO2);
                                    }
                                    m mVar = (m) objO2;
                                    n3VarA = p.a(mVar, composerD, 6);
                                    n3VarA2 = e0.i.a(mVar, composerD, 6);
                                    i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                                    objectRef = new Ref.ObjectRef();
                                    i23 = i22;
                                    objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                                    i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                                    aVar2 = (l2.a) composerD.p(g1.j());
                                    if (g(n3VarA)) {
                                        i0Var = mapEmptyMap.get("active");
                                        objectRef.element = mapEmptyMap3.get("active");
                                        i0Var2 = mapEmptyMap2.get("active");
                                    } else if (!z6) {
                                        i0Var = mapEmptyMap.get("disabled");
                                        objectRef.element = mapEmptyMap3.get("disabled");
                                        i0Var2 = mapEmptyMap2.get("disabled");
                                    } else if (h(n3VarA2)) {
                                        i0Var = mapEmptyMap.get("hover");
                                        objectRef.element = mapEmptyMap3.get("hover");
                                        i0Var2 = mapEmptyMap2.get("hover");
                                    }
                                    x xVar = x.a;
                                    if (i0Var != null) {
                                        jC = i0Var.z();
                                    } else {
                                        jC = k3.a.c();
                                    }
                                    i0Var3 = i0Var2;
                                    i0Var4 = (i0) objectRef.element;
                                    if (i0Var4 != null) {
                                        j4 = i0Var4.z();
                                    } else {
                                        j4 = i0.b.j();
                                    }
                                    w wVarH = xVar.h(jC, j4, 0L, composerD, x.l << 9, 4);
                                    float fH = u3.h.h(2);
                                    if (i0Var3 != null) {
                                        jC2 = i0Var3.z();
                                    } else {
                                        jC2 = k3.a.c();
                                    }
                                    final long j5 = jA;
                                    t tVarA = u.a(fH, jC2);
                                    n0.g gVarA = n0.h.a(50);
                                    float f = 0;
                                    Modifier modifierO = o2.o(modifier4, u3.h.h(f), u3.h.h(f));
                                    if ((i23 & 1879048192) == 536870912) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    boolean zR = z9 | composerD.R(aVar2);
                                    if ((i23 & 458752) == 131072) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    z11 = zR | z10;
                                    objO3 = composerD.O();
                                    if (z11 || objO3 == aVar.a()) {
                                        objO3 = new Function0() { // from class: uu.b
                                            public final Object invoke() {
                                                return e.i(z8, aVar2, function2);
                                            }
                                        };
                                        composerD.I(objO3);
                                    }
                                    final String str5 = str4;
                                    final z2 z2Var4 = z2Var3;
                                    modifier3 = modifier4;
                                    b0.g((Function0) objO3, modifierO, z6, mVar, (y) null, gVarA, tVarA, wVarH, r2Var4, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                                            return e.j(z2Var4, objectRef, str5, j5, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                        }
                                    }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                                    if (androidx.compose.runtime.d.P()) {
                                        androidx.compose.runtime.d.X();
                                    }
                                    r2Var3 = r2Var4;
                                    function1 = function2;
                                    map4 = mapEmptyMap;
                                    map5 = mapEmptyMap3;
                                    str3 = str5;
                                    j3 = j5;
                                    z5 = z8;
                                    z4 = z6;
                                    map6 = mapEmptyMap2;
                                    z2Var2 = z2Var3;
                                } else {
                                    composerD.r();
                                    z4 = z;
                                    map4 = map;
                                    map5 = map3;
                                    modifier3 = modifier2;
                                    r2Var3 = r2Var2;
                                    str3 = str2;
                                    j3 = j2;
                                    function1 = function0;
                                    map6 = map2;
                                    z5 = z2;
                                    z2Var2 = z2Var;
                                }
                                d3VarF = composerD.F();
                                if (d3VarF != null) {
                                    final Modifier modifier5 = modifier3;
                                    d3VarF.a(new Function2() { // from class: uu.d
                                        public final Object invoke(Object obj, Object obj2) {
                                            return e.k(modifier5, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                }
                            }
                            i4 |= 805306368;
                            i19 = i3 & Barcode.UPC_E;
                            if (i19 != 0) {
                                i20 = i2 | 6;
                            } else if ((i2 & 6) == 0) {
                                if (composerD.changed(z2Var)) {
                                    i21 = 4;
                                } else {
                                    i21 = 2;
                                }
                                i20 = i2 | i21;
                            } else {
                                i20 = i2;
                            }
                            if ((i4 & 306783379) == 306783378) {
                                z3 = true;
                            } else {
                                z3 = true;
                            }
                            if (composerD.g(z3, i4 & 1)) {
                                composerD.S();
                                if ((i & 1) != 0) {
                                    if (i24 != 0) {
                                        modifier4 = Modifier.a;
                                    } else {
                                        modifier4 = modifier2;
                                    }
                                    if ((i3 & 2) != 0) {
                                        r2VarC = x.a.c();
                                        i4 &= -113;
                                    } else {
                                        r2VarC = r2Var2;
                                    }
                                    if (i26 != 0) {
                                        str4 = "";
                                    } else {
                                        str4 = str2;
                                    }
                                    if (i5 != 0) {
                                        jA = v.b.a();
                                    } else {
                                        jA = j2;
                                    }
                                    if (i7 != 0) {
                                        z6 = true;
                                    } else {
                                        z6 = z;
                                    }
                                    if (i9 != 0) {
                                        objO = composerD.O();
                                        if (objO == Composer.a.a()) {
                                            objO = new Function0() { // from class: uu.a
                                                public final Object invoke() {
                                                    return e.f();
                                                }
                                            };
                                            composerD.I(objO);
                                        }
                                        function2 = (Function0) objO;
                                    } else {
                                        function2 = function0;
                                    }
                                    if (i11 != 0) {
                                        mapEmptyMap = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap = map;
                                    }
                                    if (i13 != 0) {
                                        mapEmptyMap2 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap2 = map2;
                                    }
                                    if (i15 != 0) {
                                        mapEmptyMap3 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap3 = map3;
                                    }
                                    if (i17 != 0) {
                                        z7 = false;
                                    } else {
                                        z7 = z2;
                                    }
                                    if (i19 != 0) {
                                        z2Var3 = null;
                                    } else {
                                        z2Var3 = z2Var;
                                    }
                                    i22 = i4;
                                    z8 = z7;
                                } else {
                                    if (i24 != 0) {
                                        modifier4 = Modifier.a;
                                    } else {
                                        modifier4 = modifier2;
                                    }
                                    if ((i3 & 2) != 0) {
                                        r2VarC = x.a.c();
                                        i4 &= -113;
                                    } else {
                                        r2VarC = r2Var2;
                                    }
                                    if (i26 != 0) {
                                        str4 = "";
                                    } else {
                                        str4 = str2;
                                    }
                                    if (i5 != 0) {
                                        jA = v.b.a();
                                    } else {
                                        jA = j2;
                                    }
                                    if (i7 != 0) {
                                        z6 = true;
                                    } else {
                                        z6 = z;
                                    }
                                    if (i9 != 0) {
                                        objO = composerD.O();
                                        if (objO == Composer.a.a()) {
                                            objO = new Function0() { // from class: uu.a
                                                public final Object invoke() {
                                                    return e.f();
                                                }
                                            };
                                            composerD.I(objO);
                                        }
                                        function2 = (Function0) objO;
                                    } else {
                                        function2 = function0;
                                    }
                                    if (i11 != 0) {
                                        mapEmptyMap = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap = map;
                                    }
                                    if (i13 != 0) {
                                        mapEmptyMap2 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap2 = map2;
                                    }
                                    if (i15 != 0) {
                                        mapEmptyMap3 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap3 = map3;
                                    }
                                    if (i17 != 0) {
                                        z7 = false;
                                    } else {
                                        z7 = z2;
                                    }
                                    if (i19 != 0) {
                                        z2Var3 = null;
                                    } else {
                                        z2Var3 = z2Var;
                                    }
                                    i22 = i4;
                                    z8 = z7;
                                }
                                composerD.J();
                                r2 r2Var5 = r2VarC;
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                                }
                                objO2 = composerD.O();
                                aVar = Composer.a;
                                if (objO2 == aVar.a()) {
                                    objO2 = l.a();
                                    composerD.I(objO2);
                                }
                                m mVar2 = (m) objO2;
                                n3VarA = p.a(mVar2, composerD, 6);
                                n3VarA2 = e0.i.a(mVar2, composerD, 6);
                                i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                                objectRef = new Ref.ObjectRef();
                                i23 = i22;
                                objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                                i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                                aVar2 = (l2.a) composerD.p(g1.j());
                                if (g(n3VarA)) {
                                    i0Var = mapEmptyMap.get("active");
                                    objectRef.element = mapEmptyMap3.get("active");
                                    i0Var2 = mapEmptyMap2.get("active");
                                } else if (!z6) {
                                    i0Var = mapEmptyMap.get("disabled");
                                    objectRef.element = mapEmptyMap3.get("disabled");
                                    i0Var2 = mapEmptyMap2.get("disabled");
                                } else if (h(n3VarA2)) {
                                    i0Var = mapEmptyMap.get("hover");
                                    objectRef.element = mapEmptyMap3.get("hover");
                                    i0Var2 = mapEmptyMap2.get("hover");
                                }
                                x xVar2 = x.a;
                                if (i0Var != null) {
                                    jC = i0Var.z();
                                } else {
                                    jC = k3.a.c();
                                }
                                i0Var3 = i0Var2;
                                i0Var4 = (i0) objectRef.element;
                                if (i0Var4 != null) {
                                    j4 = i0Var4.z();
                                } else {
                                    j4 = i0.b.j();
                                }
                                w wVarH2 = xVar2.h(jC, j4, 0L, composerD, x.l << 9, 4);
                                float fH2 = u3.h.h(2);
                                if (i0Var3 != null) {
                                    jC2 = i0Var3.z();
                                } else {
                                    jC2 = k3.a.c();
                                }
                                final long j6 = jA;
                                t tVarA2 = u.a(fH2, jC2);
                                n0.g gVarA2 = n0.h.a(50);
                                float f2 = 0;
                                Modifier modifierO2 = o2.o(modifier4, u3.h.h(f2), u3.h.h(f2));
                                if ((i23 & 1879048192) == 536870912) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                boolean zR2 = z9 | composerD.R(aVar2);
                                if ((i23 & 458752) == 131072) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                z11 = zR2 | z10;
                                objO3 = composerD.O();
                                if (z11) {
                                    objO3 = new Function0() { // from class: uu.b
                                        public final Object invoke() {
                                            return e.i(z8, aVar2, function2);
                                        }
                                    };
                                    composerD.I(objO3);
                                } else {
                                    objO3 = new Function0() { // from class: uu.b
                                        public final Object invoke() {
                                            return e.i(z8, aVar2, function2);
                                        }
                                    };
                                    composerD.I(objO3);
                                }
                                final String str6 = str4;
                                final z2 z2Var5 = z2Var3;
                                modifier3 = modifier4;
                                b0.g((Function0) objO3, modifierO2, z6, mVar2, (y) null, gVarA2, tVarA2, wVarH2, r2Var5, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return e.j(z2Var5, objectRef, str6, j6, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                    }
                                }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.X();
                                }
                                r2Var3 = r2Var5;
                                function1 = function2;
                                map4 = mapEmptyMap;
                                map5 = mapEmptyMap3;
                                str3 = str6;
                                j3 = j6;
                                z5 = z8;
                                z4 = z6;
                                map6 = mapEmptyMap2;
                                z2Var2 = z2Var3;
                            } else {
                                composerD.r();
                                z4 = z;
                                map4 = map;
                                map5 = map3;
                                modifier3 = modifier2;
                                r2Var3 = r2Var2;
                                str3 = str2;
                                j3 = j2;
                                function1 = function0;
                                map6 = map2;
                                z5 = z2;
                                z2Var2 = z2Var;
                            }
                            d3VarF = composerD.F();
                            if (d3VarF != null) {
                                final Modifier modifier6 = modifier3;
                                d3VarF.a(new Function2() { // from class: uu.d
                                    public final Object invoke(Object obj, Object obj2) {
                                        return e.k(modifier6, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i4 |= 100663296;
                        i17 = i3 & Barcode.UPC_A;
                        if (i17 != 0) {
                            if ((i & 805306368) == 0) {
                                if (composerD.w(z2)) {
                                    i18 = 536870912;
                                } else {
                                    i18 = 268435456;
                                }
                                i4 |= i18;
                            }
                            i19 = i3 & Barcode.UPC_E;
                            if (i19 != 0) {
                                i20 = i2 | 6;
                            } else if ((i2 & 6) == 0) {
                                if (composerD.changed(z2Var)) {
                                    i21 = 4;
                                } else {
                                    i21 = 2;
                                }
                                i20 = i2 | i21;
                            } else {
                                i20 = i2;
                            }
                            if ((i4 & 306783379) == 306783378) {
                                z3 = true;
                            } else {
                                z3 = true;
                            }
                            if (composerD.g(z3, i4 & 1)) {
                                composerD.S();
                                if ((i & 1) != 0) {
                                    if (i24 != 0) {
                                        modifier4 = Modifier.a;
                                    } else {
                                        modifier4 = modifier2;
                                    }
                                    if ((i3 & 2) != 0) {
                                        r2VarC = x.a.c();
                                        i4 &= -113;
                                    } else {
                                        r2VarC = r2Var2;
                                    }
                                    if (i26 != 0) {
                                        str4 = "";
                                    } else {
                                        str4 = str2;
                                    }
                                    if (i5 != 0) {
                                        jA = v.b.a();
                                    } else {
                                        jA = j2;
                                    }
                                    if (i7 != 0) {
                                        z6 = true;
                                    } else {
                                        z6 = z;
                                    }
                                    if (i9 != 0) {
                                        objO = composerD.O();
                                        if (objO == Composer.a.a()) {
                                            objO = new Function0() { // from class: uu.a
                                                public final Object invoke() {
                                                    return e.f();
                                                }
                                            };
                                            composerD.I(objO);
                                        }
                                        function2 = (Function0) objO;
                                    } else {
                                        function2 = function0;
                                    }
                                    if (i11 != 0) {
                                        mapEmptyMap = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap = map;
                                    }
                                    if (i13 != 0) {
                                        mapEmptyMap2 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap2 = map2;
                                    }
                                    if (i15 != 0) {
                                        mapEmptyMap3 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap3 = map3;
                                    }
                                    if (i17 != 0) {
                                        z7 = false;
                                    } else {
                                        z7 = z2;
                                    }
                                    if (i19 != 0) {
                                        z2Var3 = null;
                                    } else {
                                        z2Var3 = z2Var;
                                    }
                                    i22 = i4;
                                    z8 = z7;
                                } else {
                                    if (i24 != 0) {
                                        modifier4 = Modifier.a;
                                    } else {
                                        modifier4 = modifier2;
                                    }
                                    if ((i3 & 2) != 0) {
                                        r2VarC = x.a.c();
                                        i4 &= -113;
                                    } else {
                                        r2VarC = r2Var2;
                                    }
                                    if (i26 != 0) {
                                        str4 = "";
                                    } else {
                                        str4 = str2;
                                    }
                                    if (i5 != 0) {
                                        jA = v.b.a();
                                    } else {
                                        jA = j2;
                                    }
                                    if (i7 != 0) {
                                        z6 = true;
                                    } else {
                                        z6 = z;
                                    }
                                    if (i9 != 0) {
                                        objO = composerD.O();
                                        if (objO == Composer.a.a()) {
                                            objO = new Function0() { // from class: uu.a
                                                public final Object invoke() {
                                                    return e.f();
                                                }
                                            };
                                            composerD.I(objO);
                                        }
                                        function2 = (Function0) objO;
                                    } else {
                                        function2 = function0;
                                    }
                                    if (i11 != 0) {
                                        mapEmptyMap = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap = map;
                                    }
                                    if (i13 != 0) {
                                        mapEmptyMap2 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap2 = map2;
                                    }
                                    if (i15 != 0) {
                                        mapEmptyMap3 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap3 = map3;
                                    }
                                    if (i17 != 0) {
                                        z7 = false;
                                    } else {
                                        z7 = z2;
                                    }
                                    if (i19 != 0) {
                                        z2Var3 = null;
                                    } else {
                                        z2Var3 = z2Var;
                                    }
                                    i22 = i4;
                                    z8 = z7;
                                }
                                composerD.J();
                                r2 r2Var6 = r2VarC;
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                                }
                                objO2 = composerD.O();
                                aVar = Composer.a;
                                if (objO2 == aVar.a()) {
                                    objO2 = l.a();
                                    composerD.I(objO2);
                                }
                                m mVar3 = (m) objO2;
                                n3VarA = p.a(mVar3, composerD, 6);
                                n3VarA2 = e0.i.a(mVar3, composerD, 6);
                                i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                                objectRef = new Ref.ObjectRef();
                                i23 = i22;
                                objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                                i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                                aVar2 = (l2.a) composerD.p(g1.j());
                                if (g(n3VarA)) {
                                    i0Var = mapEmptyMap.get("active");
                                    objectRef.element = mapEmptyMap3.get("active");
                                    i0Var2 = mapEmptyMap2.get("active");
                                } else if (!z6) {
                                    i0Var = mapEmptyMap.get("disabled");
                                    objectRef.element = mapEmptyMap3.get("disabled");
                                    i0Var2 = mapEmptyMap2.get("disabled");
                                } else if (h(n3VarA2)) {
                                    i0Var = mapEmptyMap.get("hover");
                                    objectRef.element = mapEmptyMap3.get("hover");
                                    i0Var2 = mapEmptyMap2.get("hover");
                                }
                                x xVar3 = x.a;
                                if (i0Var != null) {
                                    jC = i0Var.z();
                                } else {
                                    jC = k3.a.c();
                                }
                                i0Var3 = i0Var2;
                                i0Var4 = (i0) objectRef.element;
                                if (i0Var4 != null) {
                                    j4 = i0Var4.z();
                                } else {
                                    j4 = i0.b.j();
                                }
                                w wVarH3 = xVar3.h(jC, j4, 0L, composerD, x.l << 9, 4);
                                float fH3 = u3.h.h(2);
                                if (i0Var3 != null) {
                                    jC2 = i0Var3.z();
                                } else {
                                    jC2 = k3.a.c();
                                }
                                final long j7 = jA;
                                t tVarA3 = u.a(fH3, jC2);
                                n0.g gVarA3 = n0.h.a(50);
                                float f3 = 0;
                                Modifier modifierO3 = o2.o(modifier4, u3.h.h(f3), u3.h.h(f3));
                                if ((i23 & 1879048192) == 536870912) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                boolean zR3 = z9 | composerD.R(aVar2);
                                if ((i23 & 458752) == 131072) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                z11 = zR3 | z10;
                                objO3 = composerD.O();
                                if (z11) {
                                    objO3 = new Function0() { // from class: uu.b
                                        public final Object invoke() {
                                            return e.i(z8, aVar2, function2);
                                        }
                                    };
                                    composerD.I(objO3);
                                } else {
                                    objO3 = new Function0() { // from class: uu.b
                                        public final Object invoke() {
                                            return e.i(z8, aVar2, function2);
                                        }
                                    };
                                    composerD.I(objO3);
                                }
                                final String str7 = str4;
                                final z2 z2Var6 = z2Var3;
                                modifier3 = modifier4;
                                b0.g((Function0) objO3, modifierO3, z6, mVar3, (y) null, gVarA3, tVarA3, wVarH3, r2Var6, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return e.j(z2Var6, objectRef, str7, j7, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                    }
                                }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.X();
                                }
                                r2Var3 = r2Var6;
                                function1 = function2;
                                map4 = mapEmptyMap;
                                map5 = mapEmptyMap3;
                                str3 = str7;
                                j3 = j7;
                                z5 = z8;
                                z4 = z6;
                                map6 = mapEmptyMap2;
                                z2Var2 = z2Var3;
                            } else {
                                composerD.r();
                                z4 = z;
                                map4 = map;
                                map5 = map3;
                                modifier3 = modifier2;
                                r2Var3 = r2Var2;
                                str3 = str2;
                                j3 = j2;
                                function1 = function0;
                                map6 = map2;
                                z5 = z2;
                                z2Var2 = z2Var;
                            }
                            d3VarF = composerD.F();
                            if (d3VarF != null) {
                                final Modifier modifier7 = modifier3;
                                d3VarF.a(new Function2() { // from class: uu.d
                                    public final Object invoke(Object obj, Object obj2) {
                                        return e.k(modifier7, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i4 |= 805306368;
                        i19 = i3 & Barcode.UPC_E;
                        if (i19 != 0) {
                            i20 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (composerD.changed(z2Var)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i2 | i21;
                        } else {
                            i20 = i2;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (composerD.g(z3, i4 & 1)) {
                            composerD.S();
                            if ((i & 1) != 0) {
                                if (i24 != 0) {
                                    modifier4 = Modifier.a;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i3 & 2) != 0) {
                                    r2VarC = x.a.c();
                                    i4 &= -113;
                                } else {
                                    r2VarC = r2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.a.a()) {
                                        objO = new Function0() { // from class: uu.a
                                            public final Object invoke() {
                                                return e.f();
                                            }
                                        };
                                        composerD.I(objO);
                                    }
                                    function2 = (Function0) objO;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    z2Var3 = null;
                                } else {
                                    z2Var3 = z2Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            } else {
                                if (i24 != 0) {
                                    modifier4 = Modifier.a;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i3 & 2) != 0) {
                                    r2VarC = x.a.c();
                                    i4 &= -113;
                                } else {
                                    r2VarC = r2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.a.a()) {
                                        objO = new Function0() { // from class: uu.a
                                            public final Object invoke() {
                                                return e.f();
                                            }
                                        };
                                        composerD.I(objO);
                                    }
                                    function2 = (Function0) objO;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    z2Var3 = null;
                                } else {
                                    z2Var3 = z2Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            }
                            composerD.J();
                            r2 r2Var7 = r2VarC;
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                            }
                            objO2 = composerD.O();
                            aVar = Composer.a;
                            if (objO2 == aVar.a()) {
                                objO2 = l.a();
                                composerD.I(objO2);
                            }
                            m mVar4 = (m) objO2;
                            n3VarA = p.a(mVar4, composerD, 6);
                            n3VarA2 = e0.i.a(mVar4, composerD, 6);
                            i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            objectRef = new Ref.ObjectRef();
                            i23 = i22;
                            objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            aVar2 = (l2.a) composerD.p(g1.j());
                            if (g(n3VarA)) {
                                i0Var = mapEmptyMap.get("active");
                                objectRef.element = mapEmptyMap3.get("active");
                                i0Var2 = mapEmptyMap2.get("active");
                            } else if (!z6) {
                                i0Var = mapEmptyMap.get("disabled");
                                objectRef.element = mapEmptyMap3.get("disabled");
                                i0Var2 = mapEmptyMap2.get("disabled");
                            } else if (h(n3VarA2)) {
                                i0Var = mapEmptyMap.get("hover");
                                objectRef.element = mapEmptyMap3.get("hover");
                                i0Var2 = mapEmptyMap2.get("hover");
                            }
                            x xVar4 = x.a;
                            if (i0Var != null) {
                                jC = i0Var.z();
                            } else {
                                jC = k3.a.c();
                            }
                            i0Var3 = i0Var2;
                            i0Var4 = (i0) objectRef.element;
                            if (i0Var4 != null) {
                                j4 = i0Var4.z();
                            } else {
                                j4 = i0.b.j();
                            }
                            w wVarH4 = xVar4.h(jC, j4, 0L, composerD, x.l << 9, 4);
                            float fH4 = u3.h.h(2);
                            if (i0Var3 != null) {
                                jC2 = i0Var3.z();
                            } else {
                                jC2 = k3.a.c();
                            }
                            final long j8 = jA;
                            t tVarA4 = u.a(fH4, jC2);
                            n0.g gVarA4 = n0.h.a(50);
                            float f4 = 0;
                            Modifier modifierO4 = o2.o(modifier4, u3.h.h(f4), u3.h.h(f4));
                            if ((i23 & 1879048192) == 536870912) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            boolean zR4 = z9 | composerD.R(aVar2);
                            if ((i23 & 458752) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = zR4 | z10;
                            objO3 = composerD.O();
                            if (z11) {
                                objO3 = new Function0() { // from class: uu.b
                                    public final Object invoke() {
                                        return e.i(z8, aVar2, function2);
                                    }
                                };
                                composerD.I(objO3);
                            } else {
                                objO3 = new Function0() { // from class: uu.b
                                    public final Object invoke() {
                                        return e.i(z8, aVar2, function2);
                                    }
                                };
                                composerD.I(objO3);
                            }
                            final String str8 = str4;
                            final z2 z2Var7 = z2Var3;
                            modifier3 = modifier4;
                            b0.g((Function0) objO3, modifierO4, z6, mVar4, (y) null, gVarA4, tVarA4, wVarH4, r2Var7, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return e.j(z2Var7, objectRef, str8, j8, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            r2Var3 = r2Var7;
                            function1 = function2;
                            map4 = mapEmptyMap;
                            map5 = mapEmptyMap3;
                            str3 = str8;
                            j3 = j8;
                            z5 = z8;
                            z4 = z6;
                            map6 = mapEmptyMap2;
                            z2Var2 = z2Var3;
                        } else {
                            composerD.r();
                            z4 = z;
                            map4 = map;
                            map5 = map3;
                            modifier3 = modifier2;
                            r2Var3 = r2Var2;
                            str3 = str2;
                            j3 = j2;
                            function1 = function0;
                            map6 = map2;
                            z5 = z2;
                            z2Var2 = z2Var;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            final Modifier modifier8 = modifier3;
                            d3VarF.a(new Function2() { // from class: uu.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return e.k(modifier8, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 12582912;
                    i15 = i3 & 256;
                    if (i15 != 0) {
                        if ((i & 100663296) == 0) {
                            if (composerD.R(map3)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i4 |= i16;
                        }
                        i17 = i3 & Barcode.UPC_A;
                        if (i17 != 0) {
                            if ((i & 805306368) == 0) {
                                if (composerD.w(z2)) {
                                    i18 = 536870912;
                                } else {
                                    i18 = 268435456;
                                }
                                i4 |= i18;
                            }
                            i19 = i3 & Barcode.UPC_E;
                            if (i19 != 0) {
                                i20 = i2 | 6;
                            } else if ((i2 & 6) == 0) {
                                if (composerD.changed(z2Var)) {
                                    i21 = 4;
                                } else {
                                    i21 = 2;
                                }
                                i20 = i2 | i21;
                            } else {
                                i20 = i2;
                            }
                            if ((i4 & 306783379) == 306783378) {
                                z3 = true;
                            } else {
                                z3 = true;
                            }
                            if (composerD.g(z3, i4 & 1)) {
                                composerD.S();
                                if ((i & 1) != 0) {
                                    if (i24 != 0) {
                                        modifier4 = Modifier.a;
                                    } else {
                                        modifier4 = modifier2;
                                    }
                                    if ((i3 & 2) != 0) {
                                        r2VarC = x.a.c();
                                        i4 &= -113;
                                    } else {
                                        r2VarC = r2Var2;
                                    }
                                    if (i26 != 0) {
                                        str4 = "";
                                    } else {
                                        str4 = str2;
                                    }
                                    if (i5 != 0) {
                                        jA = v.b.a();
                                    } else {
                                        jA = j2;
                                    }
                                    if (i7 != 0) {
                                        z6 = true;
                                    } else {
                                        z6 = z;
                                    }
                                    if (i9 != 0) {
                                        objO = composerD.O();
                                        if (objO == Composer.a.a()) {
                                            objO = new Function0() { // from class: uu.a
                                                public final Object invoke() {
                                                    return e.f();
                                                }
                                            };
                                            composerD.I(objO);
                                        }
                                        function2 = (Function0) objO;
                                    } else {
                                        function2 = function0;
                                    }
                                    if (i11 != 0) {
                                        mapEmptyMap = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap = map;
                                    }
                                    if (i13 != 0) {
                                        mapEmptyMap2 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap2 = map2;
                                    }
                                    if (i15 != 0) {
                                        mapEmptyMap3 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap3 = map3;
                                    }
                                    if (i17 != 0) {
                                        z7 = false;
                                    } else {
                                        z7 = z2;
                                    }
                                    if (i19 != 0) {
                                        z2Var3 = null;
                                    } else {
                                        z2Var3 = z2Var;
                                    }
                                    i22 = i4;
                                    z8 = z7;
                                } else {
                                    if (i24 != 0) {
                                        modifier4 = Modifier.a;
                                    } else {
                                        modifier4 = modifier2;
                                    }
                                    if ((i3 & 2) != 0) {
                                        r2VarC = x.a.c();
                                        i4 &= -113;
                                    } else {
                                        r2VarC = r2Var2;
                                    }
                                    if (i26 != 0) {
                                        str4 = "";
                                    } else {
                                        str4 = str2;
                                    }
                                    if (i5 != 0) {
                                        jA = v.b.a();
                                    } else {
                                        jA = j2;
                                    }
                                    if (i7 != 0) {
                                        z6 = true;
                                    } else {
                                        z6 = z;
                                    }
                                    if (i9 != 0) {
                                        objO = composerD.O();
                                        if (objO == Composer.a.a()) {
                                            objO = new Function0() { // from class: uu.a
                                                public final Object invoke() {
                                                    return e.f();
                                                }
                                            };
                                            composerD.I(objO);
                                        }
                                        function2 = (Function0) objO;
                                    } else {
                                        function2 = function0;
                                    }
                                    if (i11 != 0) {
                                        mapEmptyMap = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap = map;
                                    }
                                    if (i13 != 0) {
                                        mapEmptyMap2 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap2 = map2;
                                    }
                                    if (i15 != 0) {
                                        mapEmptyMap3 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap3 = map3;
                                    }
                                    if (i17 != 0) {
                                        z7 = false;
                                    } else {
                                        z7 = z2;
                                    }
                                    if (i19 != 0) {
                                        z2Var3 = null;
                                    } else {
                                        z2Var3 = z2Var;
                                    }
                                    i22 = i4;
                                    z8 = z7;
                                }
                                composerD.J();
                                r2 r2Var8 = r2VarC;
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                                }
                                objO2 = composerD.O();
                                aVar = Composer.a;
                                if (objO2 == aVar.a()) {
                                    objO2 = l.a();
                                    composerD.I(objO2);
                                }
                                m mVar5 = (m) objO2;
                                n3VarA = p.a(mVar5, composerD, 6);
                                n3VarA2 = e0.i.a(mVar5, composerD, 6);
                                i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                                objectRef = new Ref.ObjectRef();
                                i23 = i22;
                                objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                                i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                                aVar2 = (l2.a) composerD.p(g1.j());
                                if (g(n3VarA)) {
                                    i0Var = mapEmptyMap.get("active");
                                    objectRef.element = mapEmptyMap3.get("active");
                                    i0Var2 = mapEmptyMap2.get("active");
                                } else if (!z6) {
                                    i0Var = mapEmptyMap.get("disabled");
                                    objectRef.element = mapEmptyMap3.get("disabled");
                                    i0Var2 = mapEmptyMap2.get("disabled");
                                } else if (h(n3VarA2)) {
                                    i0Var = mapEmptyMap.get("hover");
                                    objectRef.element = mapEmptyMap3.get("hover");
                                    i0Var2 = mapEmptyMap2.get("hover");
                                }
                                x xVar5 = x.a;
                                if (i0Var != null) {
                                    jC = i0Var.z();
                                } else {
                                    jC = k3.a.c();
                                }
                                i0Var3 = i0Var2;
                                i0Var4 = (i0) objectRef.element;
                                if (i0Var4 != null) {
                                    j4 = i0Var4.z();
                                } else {
                                    j4 = i0.b.j();
                                }
                                w wVarH5 = xVar5.h(jC, j4, 0L, composerD, x.l << 9, 4);
                                float fH5 = u3.h.h(2);
                                if (i0Var3 != null) {
                                    jC2 = i0Var3.z();
                                } else {
                                    jC2 = k3.a.c();
                                }
                                final long j9 = jA;
                                t tVarA5 = u.a(fH5, jC2);
                                n0.g gVarA5 = n0.h.a(50);
                                float f5 = 0;
                                Modifier modifierO5 = o2.o(modifier4, u3.h.h(f5), u3.h.h(f5));
                                if ((i23 & 1879048192) == 536870912) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                boolean zR5 = z9 | composerD.R(aVar2);
                                if ((i23 & 458752) == 131072) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                z11 = zR5 | z10;
                                objO3 = composerD.O();
                                if (z11) {
                                    objO3 = new Function0() { // from class: uu.b
                                        public final Object invoke() {
                                            return e.i(z8, aVar2, function2);
                                        }
                                    };
                                    composerD.I(objO3);
                                } else {
                                    objO3 = new Function0() { // from class: uu.b
                                        public final Object invoke() {
                                            return e.i(z8, aVar2, function2);
                                        }
                                    };
                                    composerD.I(objO3);
                                }
                                final String str9 = str4;
                                final z2 z2Var8 = z2Var3;
                                modifier3 = modifier4;
                                b0.g((Function0) objO3, modifierO5, z6, mVar5, (y) null, gVarA5, tVarA5, wVarH5, r2Var8, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return e.j(z2Var8, objectRef, str9, j9, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                    }
                                }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.X();
                                }
                                r2Var3 = r2Var8;
                                function1 = function2;
                                map4 = mapEmptyMap;
                                map5 = mapEmptyMap3;
                                str3 = str9;
                                j3 = j9;
                                z5 = z8;
                                z4 = z6;
                                map6 = mapEmptyMap2;
                                z2Var2 = z2Var3;
                            } else {
                                composerD.r();
                                z4 = z;
                                map4 = map;
                                map5 = map3;
                                modifier3 = modifier2;
                                r2Var3 = r2Var2;
                                str3 = str2;
                                j3 = j2;
                                function1 = function0;
                                map6 = map2;
                                z5 = z2;
                                z2Var2 = z2Var;
                            }
                            d3VarF = composerD.F();
                            if (d3VarF != null) {
                                final Modifier modifier9 = modifier3;
                                d3VarF.a(new Function2() { // from class: uu.d
                                    public final Object invoke(Object obj, Object obj2) {
                                        return e.k(modifier9, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i4 |= 805306368;
                        i19 = i3 & Barcode.UPC_E;
                        if (i19 != 0) {
                            i20 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (composerD.changed(z2Var)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i2 | i21;
                        } else {
                            i20 = i2;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (composerD.g(z3, i4 & 1)) {
                            composerD.S();
                            if ((i & 1) != 0) {
                                if (i24 != 0) {
                                    modifier4 = Modifier.a;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i3 & 2) != 0) {
                                    r2VarC = x.a.c();
                                    i4 &= -113;
                                } else {
                                    r2VarC = r2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.a.a()) {
                                        objO = new Function0() { // from class: uu.a
                                            public final Object invoke() {
                                                return e.f();
                                            }
                                        };
                                        composerD.I(objO);
                                    }
                                    function2 = (Function0) objO;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    z2Var3 = null;
                                } else {
                                    z2Var3 = z2Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            } else {
                                if (i24 != 0) {
                                    modifier4 = Modifier.a;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i3 & 2) != 0) {
                                    r2VarC = x.a.c();
                                    i4 &= -113;
                                } else {
                                    r2VarC = r2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.a.a()) {
                                        objO = new Function0() { // from class: uu.a
                                            public final Object invoke() {
                                                return e.f();
                                            }
                                        };
                                        composerD.I(objO);
                                    }
                                    function2 = (Function0) objO;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    z2Var3 = null;
                                } else {
                                    z2Var3 = z2Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            }
                            composerD.J();
                            r2 r2Var9 = r2VarC;
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                            }
                            objO2 = composerD.O();
                            aVar = Composer.a;
                            if (objO2 == aVar.a()) {
                                objO2 = l.a();
                                composerD.I(objO2);
                            }
                            m mVar6 = (m) objO2;
                            n3VarA = p.a(mVar6, composerD, 6);
                            n3VarA2 = e0.i.a(mVar6, composerD, 6);
                            i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            objectRef = new Ref.ObjectRef();
                            i23 = i22;
                            objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            aVar2 = (l2.a) composerD.p(g1.j());
                            if (g(n3VarA)) {
                                i0Var = mapEmptyMap.get("active");
                                objectRef.element = mapEmptyMap3.get("active");
                                i0Var2 = mapEmptyMap2.get("active");
                            } else if (!z6) {
                                i0Var = mapEmptyMap.get("disabled");
                                objectRef.element = mapEmptyMap3.get("disabled");
                                i0Var2 = mapEmptyMap2.get("disabled");
                            } else if (h(n3VarA2)) {
                                i0Var = mapEmptyMap.get("hover");
                                objectRef.element = mapEmptyMap3.get("hover");
                                i0Var2 = mapEmptyMap2.get("hover");
                            }
                            x xVar6 = x.a;
                            if (i0Var != null) {
                                jC = i0Var.z();
                            } else {
                                jC = k3.a.c();
                            }
                            i0Var3 = i0Var2;
                            i0Var4 = (i0) objectRef.element;
                            if (i0Var4 != null) {
                                j4 = i0Var4.z();
                            } else {
                                j4 = i0.b.j();
                            }
                            w wVarH6 = xVar6.h(jC, j4, 0L, composerD, x.l << 9, 4);
                            float fH6 = u3.h.h(2);
                            if (i0Var3 != null) {
                                jC2 = i0Var3.z();
                            } else {
                                jC2 = k3.a.c();
                            }
                            final long j10 = jA;
                            t tVarA6 = u.a(fH6, jC2);
                            n0.g gVarA6 = n0.h.a(50);
                            float f6 = 0;
                            Modifier modifierO6 = o2.o(modifier4, u3.h.h(f6), u3.h.h(f6));
                            if ((i23 & 1879048192) == 536870912) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            boolean zR6 = z9 | composerD.R(aVar2);
                            if ((i23 & 458752) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = zR6 | z10;
                            objO3 = composerD.O();
                            if (z11) {
                                objO3 = new Function0() { // from class: uu.b
                                    public final Object invoke() {
                                        return e.i(z8, aVar2, function2);
                                    }
                                };
                                composerD.I(objO3);
                            } else {
                                objO3 = new Function0() { // from class: uu.b
                                    public final Object invoke() {
                                        return e.i(z8, aVar2, function2);
                                    }
                                };
                                composerD.I(objO3);
                            }
                            final String str10 = str4;
                            final z2 z2Var9 = z2Var3;
                            modifier3 = modifier4;
                            b0.g((Function0) objO3, modifierO6, z6, mVar6, (y) null, gVarA6, tVarA6, wVarH6, r2Var9, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return e.j(z2Var9, objectRef, str10, j10, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            r2Var3 = r2Var9;
                            function1 = function2;
                            map4 = mapEmptyMap;
                            map5 = mapEmptyMap3;
                            str3 = str10;
                            j3 = j10;
                            z5 = z8;
                            z4 = z6;
                            map6 = mapEmptyMap2;
                            z2Var2 = z2Var3;
                        } else {
                            composerD.r();
                            z4 = z;
                            map4 = map;
                            map5 = map3;
                            modifier3 = modifier2;
                            r2Var3 = r2Var2;
                            str3 = str2;
                            j3 = j2;
                            function1 = function0;
                            map6 = map2;
                            z5 = z2;
                            z2Var2 = z2Var;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            final Modifier modifier10 = modifier3;
                            d3VarF.a(new Function2() { // from class: uu.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return e.k(modifier10, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 100663296;
                    i17 = i3 & Barcode.UPC_A;
                    if (i17 != 0) {
                        if ((i & 805306368) == 0) {
                            if (composerD.w(z2)) {
                                i18 = 536870912;
                            } else {
                                i18 = 268435456;
                            }
                            i4 |= i18;
                        }
                        i19 = i3 & Barcode.UPC_E;
                        if (i19 != 0) {
                            i20 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (composerD.changed(z2Var)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i2 | i21;
                        } else {
                            i20 = i2;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (composerD.g(z3, i4 & 1)) {
                            composerD.S();
                            if ((i & 1) != 0) {
                                if (i24 != 0) {
                                    modifier4 = Modifier.a;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i3 & 2) != 0) {
                                    r2VarC = x.a.c();
                                    i4 &= -113;
                                } else {
                                    r2VarC = r2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.a.a()) {
                                        objO = new Function0() { // from class: uu.a
                                            public final Object invoke() {
                                                return e.f();
                                            }
                                        };
                                        composerD.I(objO);
                                    }
                                    function2 = (Function0) objO;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    z2Var3 = null;
                                } else {
                                    z2Var3 = z2Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            } else {
                                if (i24 != 0) {
                                    modifier4 = Modifier.a;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i3 & 2) != 0) {
                                    r2VarC = x.a.c();
                                    i4 &= -113;
                                } else {
                                    r2VarC = r2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.a.a()) {
                                        objO = new Function0() { // from class: uu.a
                                            public final Object invoke() {
                                                return e.f();
                                            }
                                        };
                                        composerD.I(objO);
                                    }
                                    function2 = (Function0) objO;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    z2Var3 = null;
                                } else {
                                    z2Var3 = z2Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            }
                            composerD.J();
                            r2 r2Var10 = r2VarC;
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                            }
                            objO2 = composerD.O();
                            aVar = Composer.a;
                            if (objO2 == aVar.a()) {
                                objO2 = l.a();
                                composerD.I(objO2);
                            }
                            m mVar7 = (m) objO2;
                            n3VarA = p.a(mVar7, composerD, 6);
                            n3VarA2 = e0.i.a(mVar7, composerD, 6);
                            i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            objectRef = new Ref.ObjectRef();
                            i23 = i22;
                            objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            aVar2 = (l2.a) composerD.p(g1.j());
                            if (g(n3VarA)) {
                                i0Var = mapEmptyMap.get("active");
                                objectRef.element = mapEmptyMap3.get("active");
                                i0Var2 = mapEmptyMap2.get("active");
                            } else if (!z6) {
                                i0Var = mapEmptyMap.get("disabled");
                                objectRef.element = mapEmptyMap3.get("disabled");
                                i0Var2 = mapEmptyMap2.get("disabled");
                            } else if (h(n3VarA2)) {
                                i0Var = mapEmptyMap.get("hover");
                                objectRef.element = mapEmptyMap3.get("hover");
                                i0Var2 = mapEmptyMap2.get("hover");
                            }
                            x xVar7 = x.a;
                            if (i0Var != null) {
                                jC = i0Var.z();
                            } else {
                                jC = k3.a.c();
                            }
                            i0Var3 = i0Var2;
                            i0Var4 = (i0) objectRef.element;
                            if (i0Var4 != null) {
                                j4 = i0Var4.z();
                            } else {
                                j4 = i0.b.j();
                            }
                            w wVarH7 = xVar7.h(jC, j4, 0L, composerD, x.l << 9, 4);
                            float fH7 = u3.h.h(2);
                            if (i0Var3 != null) {
                                jC2 = i0Var3.z();
                            } else {
                                jC2 = k3.a.c();
                            }
                            final long j11 = jA;
                            t tVarA7 = u.a(fH7, jC2);
                            n0.g gVarA7 = n0.h.a(50);
                            float f7 = 0;
                            Modifier modifierO7 = o2.o(modifier4, u3.h.h(f7), u3.h.h(f7));
                            if ((i23 & 1879048192) == 536870912) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            boolean zR7 = z9 | composerD.R(aVar2);
                            if ((i23 & 458752) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = zR7 | z10;
                            objO3 = composerD.O();
                            if (z11) {
                                objO3 = new Function0() { // from class: uu.b
                                    public final Object invoke() {
                                        return e.i(z8, aVar2, function2);
                                    }
                                };
                                composerD.I(objO3);
                            } else {
                                objO3 = new Function0() { // from class: uu.b
                                    public final Object invoke() {
                                        return e.i(z8, aVar2, function2);
                                    }
                                };
                                composerD.I(objO3);
                            }
                            final String str11 = str4;
                            final z2 z2Var10 = z2Var3;
                            modifier3 = modifier4;
                            b0.g((Function0) objO3, modifierO7, z6, mVar7, (y) null, gVarA7, tVarA7, wVarH7, r2Var10, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return e.j(z2Var10, objectRef, str11, j11, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            r2Var3 = r2Var10;
                            function1 = function2;
                            map4 = mapEmptyMap;
                            map5 = mapEmptyMap3;
                            str3 = str11;
                            j3 = j11;
                            z5 = z8;
                            z4 = z6;
                            map6 = mapEmptyMap2;
                            z2Var2 = z2Var3;
                        } else {
                            composerD.r();
                            z4 = z;
                            map4 = map;
                            map5 = map3;
                            modifier3 = modifier2;
                            r2Var3 = r2Var2;
                            str3 = str2;
                            j3 = j2;
                            function1 = function0;
                            map6 = map2;
                            z5 = z2;
                            z2Var2 = z2Var;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            final Modifier modifier11 = modifier3;
                            d3VarF.a(new Function2() { // from class: uu.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return e.k(modifier11, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 805306368;
                    i19 = i3 & Barcode.UPC_E;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerD.changed(z2Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (composerD.g(z3, i4 & 1)) {
                        composerD.S();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        composerD.J();
                        r2 r2Var11 = r2VarC;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objO2 = composerD.O();
                        aVar = Composer.a;
                        if (objO2 == aVar.a()) {
                            objO2 = l.a();
                            composerD.I(objO2);
                        }
                        m mVar8 = (m) objO2;
                        n3VarA = p.a(mVar8, composerD, 6);
                        n3VarA2 = e0.i.a(mVar8, composerD, 6);
                        i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        aVar2 = (l2.a) composerD.p(g1.j());
                        if (g(n3VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(n3VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        x xVar8 = x.a;
                        if (i0Var != null) {
                            jC = i0Var.z();
                        } else {
                            jC = k3.a.c();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            j4 = i0Var4.z();
                        } else {
                            j4 = i0.b.j();
                        }
                        w wVarH8 = xVar8.h(jC, j4, 0L, composerD, x.l << 9, 4);
                        float fH8 = u3.h.h(2);
                        if (i0Var3 != null) {
                            jC2 = i0Var3.z();
                        } else {
                            jC2 = k3.a.c();
                        }
                        final long j12 = jA;
                        t tVarA8 = u.a(fH8, jC2);
                        n0.g gVarA8 = n0.h.a(50);
                        float f8 = 0;
                        Modifier modifierO8 = o2.o(modifier4, u3.h.h(f8), u3.h.h(f8));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zR8 = z9 | composerD.R(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zR8 | z10;
                        objO3 = composerD.O();
                        if (z11) {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        }
                        final String str12 = str4;
                        final z2 z2Var11 = z2Var3;
                        modifier3 = modifier4;
                        b0.g((Function0) objO3, modifierO8, z6, mVar8, (y) null, gVarA8, tVarA8, wVarH8, r2Var11, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return e.j(z2Var11, objectRef, str12, j12, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        r2Var3 = r2Var11;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str12;
                        j3 = j12;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        z2Var2 = z2Var3;
                    } else {
                        composerD.r();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        modifier3 = modifier2;
                        r2Var3 = r2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        z2Var2 = z2Var;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier12 = modifier3;
                        d3VarF.a(new Function2() { // from class: uu.d
                            public final Object invoke(Object obj, Object obj2) {
                                return e.k(modifier12, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 24576;
                i9 = i3 & 32;
                if (i9 != 0) {
                    i4 |= 196608;
                } else if ((i & 196608) == 0) {
                    if (composerD.R(function0)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i4 |= i10;
                }
                i11 = i3 & 64;
                if (i11 != 0) {
                    i4 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (composerD.R(map)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i4 |= i12;
                }
                i13 = i3 & Barcode.ITF;
                if (i13 != 0) {
                    if ((i & 12582912) == 0) {
                        if (composerD.R(map2)) {
                            i14 = 8388608;
                        } else {
                            i14 = 4194304;
                        }
                        i4 |= i14;
                    }
                    i15 = i3 & 256;
                    if (i15 != 0) {
                        if ((i & 100663296) == 0) {
                            if (composerD.R(map3)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i4 |= i16;
                        }
                        i17 = i3 & Barcode.UPC_A;
                        if (i17 != 0) {
                            if ((i & 805306368) == 0) {
                                if (composerD.w(z2)) {
                                    i18 = 536870912;
                                } else {
                                    i18 = 268435456;
                                }
                                i4 |= i18;
                            }
                            i19 = i3 & Barcode.UPC_E;
                            if (i19 != 0) {
                                i20 = i2 | 6;
                            } else if ((i2 & 6) == 0) {
                                if (composerD.changed(z2Var)) {
                                    i21 = 4;
                                } else {
                                    i21 = 2;
                                }
                                i20 = i2 | i21;
                            } else {
                                i20 = i2;
                            }
                            if ((i4 & 306783379) == 306783378) {
                                z3 = true;
                            } else {
                                z3 = true;
                            }
                            if (composerD.g(z3, i4 & 1)) {
                                composerD.S();
                                if ((i & 1) != 0) {
                                    if (i24 != 0) {
                                        modifier4 = Modifier.a;
                                    } else {
                                        modifier4 = modifier2;
                                    }
                                    if ((i3 & 2) != 0) {
                                        r2VarC = x.a.c();
                                        i4 &= -113;
                                    } else {
                                        r2VarC = r2Var2;
                                    }
                                    if (i26 != 0) {
                                        str4 = "";
                                    } else {
                                        str4 = str2;
                                    }
                                    if (i5 != 0) {
                                        jA = v.b.a();
                                    } else {
                                        jA = j2;
                                    }
                                    if (i7 != 0) {
                                        z6 = true;
                                    } else {
                                        z6 = z;
                                    }
                                    if (i9 != 0) {
                                        objO = composerD.O();
                                        if (objO == Composer.a.a()) {
                                            objO = new Function0() { // from class: uu.a
                                                public final Object invoke() {
                                                    return e.f();
                                                }
                                            };
                                            composerD.I(objO);
                                        }
                                        function2 = (Function0) objO;
                                    } else {
                                        function2 = function0;
                                    }
                                    if (i11 != 0) {
                                        mapEmptyMap = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap = map;
                                    }
                                    if (i13 != 0) {
                                        mapEmptyMap2 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap2 = map2;
                                    }
                                    if (i15 != 0) {
                                        mapEmptyMap3 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap3 = map3;
                                    }
                                    if (i17 != 0) {
                                        z7 = false;
                                    } else {
                                        z7 = z2;
                                    }
                                    if (i19 != 0) {
                                        z2Var3 = null;
                                    } else {
                                        z2Var3 = z2Var;
                                    }
                                    i22 = i4;
                                    z8 = z7;
                                } else {
                                    if (i24 != 0) {
                                        modifier4 = Modifier.a;
                                    } else {
                                        modifier4 = modifier2;
                                    }
                                    if ((i3 & 2) != 0) {
                                        r2VarC = x.a.c();
                                        i4 &= -113;
                                    } else {
                                        r2VarC = r2Var2;
                                    }
                                    if (i26 != 0) {
                                        str4 = "";
                                    } else {
                                        str4 = str2;
                                    }
                                    if (i5 != 0) {
                                        jA = v.b.a();
                                    } else {
                                        jA = j2;
                                    }
                                    if (i7 != 0) {
                                        z6 = true;
                                    } else {
                                        z6 = z;
                                    }
                                    if (i9 != 0) {
                                        objO = composerD.O();
                                        if (objO == Composer.a.a()) {
                                            objO = new Function0() { // from class: uu.a
                                                public final Object invoke() {
                                                    return e.f();
                                                }
                                            };
                                            composerD.I(objO);
                                        }
                                        function2 = (Function0) objO;
                                    } else {
                                        function2 = function0;
                                    }
                                    if (i11 != 0) {
                                        mapEmptyMap = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap = map;
                                    }
                                    if (i13 != 0) {
                                        mapEmptyMap2 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap2 = map2;
                                    }
                                    if (i15 != 0) {
                                        mapEmptyMap3 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap3 = map3;
                                    }
                                    if (i17 != 0) {
                                        z7 = false;
                                    } else {
                                        z7 = z2;
                                    }
                                    if (i19 != 0) {
                                        z2Var3 = null;
                                    } else {
                                        z2Var3 = z2Var;
                                    }
                                    i22 = i4;
                                    z8 = z7;
                                }
                                composerD.J();
                                r2 r2Var12 = r2VarC;
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                                }
                                objO2 = composerD.O();
                                aVar = Composer.a;
                                if (objO2 == aVar.a()) {
                                    objO2 = l.a();
                                    composerD.I(objO2);
                                }
                                m mVar9 = (m) objO2;
                                n3VarA = p.a(mVar9, composerD, 6);
                                n3VarA2 = e0.i.a(mVar9, composerD, 6);
                                i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                                objectRef = new Ref.ObjectRef();
                                i23 = i22;
                                objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                                i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                                aVar2 = (l2.a) composerD.p(g1.j());
                                if (g(n3VarA)) {
                                    i0Var = mapEmptyMap.get("active");
                                    objectRef.element = mapEmptyMap3.get("active");
                                    i0Var2 = mapEmptyMap2.get("active");
                                } else if (!z6) {
                                    i0Var = mapEmptyMap.get("disabled");
                                    objectRef.element = mapEmptyMap3.get("disabled");
                                    i0Var2 = mapEmptyMap2.get("disabled");
                                } else if (h(n3VarA2)) {
                                    i0Var = mapEmptyMap.get("hover");
                                    objectRef.element = mapEmptyMap3.get("hover");
                                    i0Var2 = mapEmptyMap2.get("hover");
                                }
                                x xVar9 = x.a;
                                if (i0Var != null) {
                                    jC = i0Var.z();
                                } else {
                                    jC = k3.a.c();
                                }
                                i0Var3 = i0Var2;
                                i0Var4 = (i0) objectRef.element;
                                if (i0Var4 != null) {
                                    j4 = i0Var4.z();
                                } else {
                                    j4 = i0.b.j();
                                }
                                w wVarH9 = xVar9.h(jC, j4, 0L, composerD, x.l << 9, 4);
                                float fH9 = u3.h.h(2);
                                if (i0Var3 != null) {
                                    jC2 = i0Var3.z();
                                } else {
                                    jC2 = k3.a.c();
                                }
                                final long j13 = jA;
                                t tVarA9 = u.a(fH9, jC2);
                                n0.g gVarA9 = n0.h.a(50);
                                float f9 = 0;
                                Modifier modifierO9 = o2.o(modifier4, u3.h.h(f9), u3.h.h(f9));
                                if ((i23 & 1879048192) == 536870912) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                boolean zR9 = z9 | composerD.R(aVar2);
                                if ((i23 & 458752) == 131072) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                z11 = zR9 | z10;
                                objO3 = composerD.O();
                                if (z11) {
                                    objO3 = new Function0() { // from class: uu.b
                                        public final Object invoke() {
                                            return e.i(z8, aVar2, function2);
                                        }
                                    };
                                    composerD.I(objO3);
                                } else {
                                    objO3 = new Function0() { // from class: uu.b
                                        public final Object invoke() {
                                            return e.i(z8, aVar2, function2);
                                        }
                                    };
                                    composerD.I(objO3);
                                }
                                final String str13 = str4;
                                final z2 z2Var12 = z2Var3;
                                modifier3 = modifier4;
                                b0.g((Function0) objO3, modifierO9, z6, mVar9, (y) null, gVarA9, tVarA9, wVarH9, r2Var12, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return e.j(z2Var12, objectRef, str13, j13, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                    }
                                }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.X();
                                }
                                r2Var3 = r2Var12;
                                function1 = function2;
                                map4 = mapEmptyMap;
                                map5 = mapEmptyMap3;
                                str3 = str13;
                                j3 = j13;
                                z5 = z8;
                                z4 = z6;
                                map6 = mapEmptyMap2;
                                z2Var2 = z2Var3;
                            } else {
                                composerD.r();
                                z4 = z;
                                map4 = map;
                                map5 = map3;
                                modifier3 = modifier2;
                                r2Var3 = r2Var2;
                                str3 = str2;
                                j3 = j2;
                                function1 = function0;
                                map6 = map2;
                                z5 = z2;
                                z2Var2 = z2Var;
                            }
                            d3VarF = composerD.F();
                            if (d3VarF != null) {
                                final Modifier modifier13 = modifier3;
                                d3VarF.a(new Function2() { // from class: uu.d
                                    public final Object invoke(Object obj, Object obj2) {
                                        return e.k(modifier13, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i4 |= 805306368;
                        i19 = i3 & Barcode.UPC_E;
                        if (i19 != 0) {
                            i20 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (composerD.changed(z2Var)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i2 | i21;
                        } else {
                            i20 = i2;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (composerD.g(z3, i4 & 1)) {
                            composerD.S();
                            if ((i & 1) != 0) {
                                if (i24 != 0) {
                                    modifier4 = Modifier.a;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i3 & 2) != 0) {
                                    r2VarC = x.a.c();
                                    i4 &= -113;
                                } else {
                                    r2VarC = r2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.a.a()) {
                                        objO = new Function0() { // from class: uu.a
                                            public final Object invoke() {
                                                return e.f();
                                            }
                                        };
                                        composerD.I(objO);
                                    }
                                    function2 = (Function0) objO;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    z2Var3 = null;
                                } else {
                                    z2Var3 = z2Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            } else {
                                if (i24 != 0) {
                                    modifier4 = Modifier.a;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i3 & 2) != 0) {
                                    r2VarC = x.a.c();
                                    i4 &= -113;
                                } else {
                                    r2VarC = r2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.a.a()) {
                                        objO = new Function0() { // from class: uu.a
                                            public final Object invoke() {
                                                return e.f();
                                            }
                                        };
                                        composerD.I(objO);
                                    }
                                    function2 = (Function0) objO;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    z2Var3 = null;
                                } else {
                                    z2Var3 = z2Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            }
                            composerD.J();
                            r2 r2Var13 = r2VarC;
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                            }
                            objO2 = composerD.O();
                            aVar = Composer.a;
                            if (objO2 == aVar.a()) {
                                objO2 = l.a();
                                composerD.I(objO2);
                            }
                            m mVar10 = (m) objO2;
                            n3VarA = p.a(mVar10, composerD, 6);
                            n3VarA2 = e0.i.a(mVar10, composerD, 6);
                            i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            objectRef = new Ref.ObjectRef();
                            i23 = i22;
                            objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            aVar2 = (l2.a) composerD.p(g1.j());
                            if (g(n3VarA)) {
                                i0Var = mapEmptyMap.get("active");
                                objectRef.element = mapEmptyMap3.get("active");
                                i0Var2 = mapEmptyMap2.get("active");
                            } else if (!z6) {
                                i0Var = mapEmptyMap.get("disabled");
                                objectRef.element = mapEmptyMap3.get("disabled");
                                i0Var2 = mapEmptyMap2.get("disabled");
                            } else if (h(n3VarA2)) {
                                i0Var = mapEmptyMap.get("hover");
                                objectRef.element = mapEmptyMap3.get("hover");
                                i0Var2 = mapEmptyMap2.get("hover");
                            }
                            x xVar10 = x.a;
                            if (i0Var != null) {
                                jC = i0Var.z();
                            } else {
                                jC = k3.a.c();
                            }
                            i0Var3 = i0Var2;
                            i0Var4 = (i0) objectRef.element;
                            if (i0Var4 != null) {
                                j4 = i0Var4.z();
                            } else {
                                j4 = i0.b.j();
                            }
                            w wVarH10 = xVar10.h(jC, j4, 0L, composerD, x.l << 9, 4);
                            float fH10 = u3.h.h(2);
                            if (i0Var3 != null) {
                                jC2 = i0Var3.z();
                            } else {
                                jC2 = k3.a.c();
                            }
                            final long j14 = jA;
                            t tVarA10 = u.a(fH10, jC2);
                            n0.g gVarA10 = n0.h.a(50);
                            float f10 = 0;
                            Modifier modifierO10 = o2.o(modifier4, u3.h.h(f10), u3.h.h(f10));
                            if ((i23 & 1879048192) == 536870912) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            boolean zR10 = z9 | composerD.R(aVar2);
                            if ((i23 & 458752) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = zR10 | z10;
                            objO3 = composerD.O();
                            if (z11) {
                                objO3 = new Function0() { // from class: uu.b
                                    public final Object invoke() {
                                        return e.i(z8, aVar2, function2);
                                    }
                                };
                                composerD.I(objO3);
                            } else {
                                objO3 = new Function0() { // from class: uu.b
                                    public final Object invoke() {
                                        return e.i(z8, aVar2, function2);
                                    }
                                };
                                composerD.I(objO3);
                            }
                            final String str14 = str4;
                            final z2 z2Var13 = z2Var3;
                            modifier3 = modifier4;
                            b0.g((Function0) objO3, modifierO10, z6, mVar10, (y) null, gVarA10, tVarA10, wVarH10, r2Var13, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return e.j(z2Var13, objectRef, str14, j14, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            r2Var3 = r2Var13;
                            function1 = function2;
                            map4 = mapEmptyMap;
                            map5 = mapEmptyMap3;
                            str3 = str14;
                            j3 = j14;
                            z5 = z8;
                            z4 = z6;
                            map6 = mapEmptyMap2;
                            z2Var2 = z2Var3;
                        } else {
                            composerD.r();
                            z4 = z;
                            map4 = map;
                            map5 = map3;
                            modifier3 = modifier2;
                            r2Var3 = r2Var2;
                            str3 = str2;
                            j3 = j2;
                            function1 = function0;
                            map6 = map2;
                            z5 = z2;
                            z2Var2 = z2Var;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            final Modifier modifier14 = modifier3;
                            d3VarF.a(new Function2() { // from class: uu.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return e.k(modifier14, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 100663296;
                    i17 = i3 & Barcode.UPC_A;
                    if (i17 != 0) {
                        if ((i & 805306368) == 0) {
                            if (composerD.w(z2)) {
                                i18 = 536870912;
                            } else {
                                i18 = 268435456;
                            }
                            i4 |= i18;
                        }
                        i19 = i3 & Barcode.UPC_E;
                        if (i19 != 0) {
                            i20 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (composerD.changed(z2Var)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i2 | i21;
                        } else {
                            i20 = i2;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (composerD.g(z3, i4 & 1)) {
                            composerD.S();
                            if ((i & 1) != 0) {
                                if (i24 != 0) {
                                    modifier4 = Modifier.a;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i3 & 2) != 0) {
                                    r2VarC = x.a.c();
                                    i4 &= -113;
                                } else {
                                    r2VarC = r2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.a.a()) {
                                        objO = new Function0() { // from class: uu.a
                                            public final Object invoke() {
                                                return e.f();
                                            }
                                        };
                                        composerD.I(objO);
                                    }
                                    function2 = (Function0) objO;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    z2Var3 = null;
                                } else {
                                    z2Var3 = z2Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            } else {
                                if (i24 != 0) {
                                    modifier4 = Modifier.a;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i3 & 2) != 0) {
                                    r2VarC = x.a.c();
                                    i4 &= -113;
                                } else {
                                    r2VarC = r2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.a.a()) {
                                        objO = new Function0() { // from class: uu.a
                                            public final Object invoke() {
                                                return e.f();
                                            }
                                        };
                                        composerD.I(objO);
                                    }
                                    function2 = (Function0) objO;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    z2Var3 = null;
                                } else {
                                    z2Var3 = z2Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            }
                            composerD.J();
                            r2 r2Var14 = r2VarC;
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                            }
                            objO2 = composerD.O();
                            aVar = Composer.a;
                            if (objO2 == aVar.a()) {
                                objO2 = l.a();
                                composerD.I(objO2);
                            }
                            m mVar11 = (m) objO2;
                            n3VarA = p.a(mVar11, composerD, 6);
                            n3VarA2 = e0.i.a(mVar11, composerD, 6);
                            i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            objectRef = new Ref.ObjectRef();
                            i23 = i22;
                            objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            aVar2 = (l2.a) composerD.p(g1.j());
                            if (g(n3VarA)) {
                                i0Var = mapEmptyMap.get("active");
                                objectRef.element = mapEmptyMap3.get("active");
                                i0Var2 = mapEmptyMap2.get("active");
                            } else if (!z6) {
                                i0Var = mapEmptyMap.get("disabled");
                                objectRef.element = mapEmptyMap3.get("disabled");
                                i0Var2 = mapEmptyMap2.get("disabled");
                            } else if (h(n3VarA2)) {
                                i0Var = mapEmptyMap.get("hover");
                                objectRef.element = mapEmptyMap3.get("hover");
                                i0Var2 = mapEmptyMap2.get("hover");
                            }
                            x xVar11 = x.a;
                            if (i0Var != null) {
                                jC = i0Var.z();
                            } else {
                                jC = k3.a.c();
                            }
                            i0Var3 = i0Var2;
                            i0Var4 = (i0) objectRef.element;
                            if (i0Var4 != null) {
                                j4 = i0Var4.z();
                            } else {
                                j4 = i0.b.j();
                            }
                            w wVarH11 = xVar11.h(jC, j4, 0L, composerD, x.l << 9, 4);
                            float fH11 = u3.h.h(2);
                            if (i0Var3 != null) {
                                jC2 = i0Var3.z();
                            } else {
                                jC2 = k3.a.c();
                            }
                            final long j15 = jA;
                            t tVarA11 = u.a(fH11, jC2);
                            n0.g gVarA11 = n0.h.a(50);
                            float f11 = 0;
                            Modifier modifierO11 = o2.o(modifier4, u3.h.h(f11), u3.h.h(f11));
                            if ((i23 & 1879048192) == 536870912) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            boolean zR11 = z9 | composerD.R(aVar2);
                            if ((i23 & 458752) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = zR11 | z10;
                            objO3 = composerD.O();
                            if (z11) {
                                objO3 = new Function0() { // from class: uu.b
                                    public final Object invoke() {
                                        return e.i(z8, aVar2, function2);
                                    }
                                };
                                composerD.I(objO3);
                            } else {
                                objO3 = new Function0() { // from class: uu.b
                                    public final Object invoke() {
                                        return e.i(z8, aVar2, function2);
                                    }
                                };
                                composerD.I(objO3);
                            }
                            final String str15 = str4;
                            final z2 z2Var14 = z2Var3;
                            modifier3 = modifier4;
                            b0.g((Function0) objO3, modifierO11, z6, mVar11, (y) null, gVarA11, tVarA11, wVarH11, r2Var14, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return e.j(z2Var14, objectRef, str15, j15, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            r2Var3 = r2Var14;
                            function1 = function2;
                            map4 = mapEmptyMap;
                            map5 = mapEmptyMap3;
                            str3 = str15;
                            j3 = j15;
                            z5 = z8;
                            z4 = z6;
                            map6 = mapEmptyMap2;
                            z2Var2 = z2Var3;
                        } else {
                            composerD.r();
                            z4 = z;
                            map4 = map;
                            map5 = map3;
                            modifier3 = modifier2;
                            r2Var3 = r2Var2;
                            str3 = str2;
                            j3 = j2;
                            function1 = function0;
                            map6 = map2;
                            z5 = z2;
                            z2Var2 = z2Var;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            final Modifier modifier15 = modifier3;
                            d3VarF.a(new Function2() { // from class: uu.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return e.k(modifier15, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 805306368;
                    i19 = i3 & Barcode.UPC_E;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerD.changed(z2Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (composerD.g(z3, i4 & 1)) {
                        composerD.S();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        composerD.J();
                        r2 r2Var15 = r2VarC;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objO2 = composerD.O();
                        aVar = Composer.a;
                        if (objO2 == aVar.a()) {
                            objO2 = l.a();
                            composerD.I(objO2);
                        }
                        m mVar12 = (m) objO2;
                        n3VarA = p.a(mVar12, composerD, 6);
                        n3VarA2 = e0.i.a(mVar12, composerD, 6);
                        i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        aVar2 = (l2.a) composerD.p(g1.j());
                        if (g(n3VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(n3VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        x xVar12 = x.a;
                        if (i0Var != null) {
                            jC = i0Var.z();
                        } else {
                            jC = k3.a.c();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            j4 = i0Var4.z();
                        } else {
                            j4 = i0.b.j();
                        }
                        w wVarH12 = xVar12.h(jC, j4, 0L, composerD, x.l << 9, 4);
                        float fH12 = u3.h.h(2);
                        if (i0Var3 != null) {
                            jC2 = i0Var3.z();
                        } else {
                            jC2 = k3.a.c();
                        }
                        final long j16 = jA;
                        t tVarA12 = u.a(fH12, jC2);
                        n0.g gVarA12 = n0.h.a(50);
                        float f12 = 0;
                        Modifier modifierO12 = o2.o(modifier4, u3.h.h(f12), u3.h.h(f12));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zR12 = z9 | composerD.R(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zR12 | z10;
                        objO3 = composerD.O();
                        if (z11) {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        }
                        final String str16 = str4;
                        final z2 z2Var15 = z2Var3;
                        modifier3 = modifier4;
                        b0.g((Function0) objO3, modifierO12, z6, mVar12, (y) null, gVarA12, tVarA12, wVarH12, r2Var15, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return e.j(z2Var15, objectRef, str16, j16, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        r2Var3 = r2Var15;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str16;
                        j3 = j16;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        z2Var2 = z2Var3;
                    } else {
                        composerD.r();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        modifier3 = modifier2;
                        r2Var3 = r2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        z2Var2 = z2Var;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier16 = modifier3;
                        d3VarF.a(new Function2() { // from class: uu.d
                            public final Object invoke(Object obj, Object obj2) {
                                return e.k(modifier16, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 12582912;
                i15 = i3 & 256;
                if (i15 != 0) {
                    if ((i & 100663296) == 0) {
                        if (composerD.R(map3)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i4 |= i16;
                    }
                    i17 = i3 & Barcode.UPC_A;
                    if (i17 != 0) {
                        if ((i & 805306368) == 0) {
                            if (composerD.w(z2)) {
                                i18 = 536870912;
                            } else {
                                i18 = 268435456;
                            }
                            i4 |= i18;
                        }
                        i19 = i3 & Barcode.UPC_E;
                        if (i19 != 0) {
                            i20 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (composerD.changed(z2Var)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i2 | i21;
                        } else {
                            i20 = i2;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (composerD.g(z3, i4 & 1)) {
                            composerD.S();
                            if ((i & 1) != 0) {
                                if (i24 != 0) {
                                    modifier4 = Modifier.a;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i3 & 2) != 0) {
                                    r2VarC = x.a.c();
                                    i4 &= -113;
                                } else {
                                    r2VarC = r2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.a.a()) {
                                        objO = new Function0() { // from class: uu.a
                                            public final Object invoke() {
                                                return e.f();
                                            }
                                        };
                                        composerD.I(objO);
                                    }
                                    function2 = (Function0) objO;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    z2Var3 = null;
                                } else {
                                    z2Var3 = z2Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            } else {
                                if (i24 != 0) {
                                    modifier4 = Modifier.a;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i3 & 2) != 0) {
                                    r2VarC = x.a.c();
                                    i4 &= -113;
                                } else {
                                    r2VarC = r2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.a.a()) {
                                        objO = new Function0() { // from class: uu.a
                                            public final Object invoke() {
                                                return e.f();
                                            }
                                        };
                                        composerD.I(objO);
                                    }
                                    function2 = (Function0) objO;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    z2Var3 = null;
                                } else {
                                    z2Var3 = z2Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            }
                            composerD.J();
                            r2 r2Var16 = r2VarC;
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                            }
                            objO2 = composerD.O();
                            aVar = Composer.a;
                            if (objO2 == aVar.a()) {
                                objO2 = l.a();
                                composerD.I(objO2);
                            }
                            m mVar13 = (m) objO2;
                            n3VarA = p.a(mVar13, composerD, 6);
                            n3VarA2 = e0.i.a(mVar13, composerD, 6);
                            i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            objectRef = new Ref.ObjectRef();
                            i23 = i22;
                            objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            aVar2 = (l2.a) composerD.p(g1.j());
                            if (g(n3VarA)) {
                                i0Var = mapEmptyMap.get("active");
                                objectRef.element = mapEmptyMap3.get("active");
                                i0Var2 = mapEmptyMap2.get("active");
                            } else if (!z6) {
                                i0Var = mapEmptyMap.get("disabled");
                                objectRef.element = mapEmptyMap3.get("disabled");
                                i0Var2 = mapEmptyMap2.get("disabled");
                            } else if (h(n3VarA2)) {
                                i0Var = mapEmptyMap.get("hover");
                                objectRef.element = mapEmptyMap3.get("hover");
                                i0Var2 = mapEmptyMap2.get("hover");
                            }
                            x xVar13 = x.a;
                            if (i0Var != null) {
                                jC = i0Var.z();
                            } else {
                                jC = k3.a.c();
                            }
                            i0Var3 = i0Var2;
                            i0Var4 = (i0) objectRef.element;
                            if (i0Var4 != null) {
                                j4 = i0Var4.z();
                            } else {
                                j4 = i0.b.j();
                            }
                            w wVarH13 = xVar13.h(jC, j4, 0L, composerD, x.l << 9, 4);
                            float fH13 = u3.h.h(2);
                            if (i0Var3 != null) {
                                jC2 = i0Var3.z();
                            } else {
                                jC2 = k3.a.c();
                            }
                            final long j17 = jA;
                            t tVarA13 = u.a(fH13, jC2);
                            n0.g gVarA13 = n0.h.a(50);
                            float f13 = 0;
                            Modifier modifierO13 = o2.o(modifier4, u3.h.h(f13), u3.h.h(f13));
                            if ((i23 & 1879048192) == 536870912) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            boolean zR13 = z9 | composerD.R(aVar2);
                            if ((i23 & 458752) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = zR13 | z10;
                            objO3 = composerD.O();
                            if (z11) {
                                objO3 = new Function0() { // from class: uu.b
                                    public final Object invoke() {
                                        return e.i(z8, aVar2, function2);
                                    }
                                };
                                composerD.I(objO3);
                            } else {
                                objO3 = new Function0() { // from class: uu.b
                                    public final Object invoke() {
                                        return e.i(z8, aVar2, function2);
                                    }
                                };
                                composerD.I(objO3);
                            }
                            final String str17 = str4;
                            final z2 z2Var16 = z2Var3;
                            modifier3 = modifier4;
                            b0.g((Function0) objO3, modifierO13, z6, mVar13, (y) null, gVarA13, tVarA13, wVarH13, r2Var16, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return e.j(z2Var16, objectRef, str17, j17, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            r2Var3 = r2Var16;
                            function1 = function2;
                            map4 = mapEmptyMap;
                            map5 = mapEmptyMap3;
                            str3 = str17;
                            j3 = j17;
                            z5 = z8;
                            z4 = z6;
                            map6 = mapEmptyMap2;
                            z2Var2 = z2Var3;
                        } else {
                            composerD.r();
                            z4 = z;
                            map4 = map;
                            map5 = map3;
                            modifier3 = modifier2;
                            r2Var3 = r2Var2;
                            str3 = str2;
                            j3 = j2;
                            function1 = function0;
                            map6 = map2;
                            z5 = z2;
                            z2Var2 = z2Var;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            final Modifier modifier17 = modifier3;
                            d3VarF.a(new Function2() { // from class: uu.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return e.k(modifier17, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 805306368;
                    i19 = i3 & Barcode.UPC_E;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerD.changed(z2Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (composerD.g(z3, i4 & 1)) {
                        composerD.S();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        composerD.J();
                        r2 r2Var17 = r2VarC;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objO2 = composerD.O();
                        aVar = Composer.a;
                        if (objO2 == aVar.a()) {
                            objO2 = l.a();
                            composerD.I(objO2);
                        }
                        m mVar14 = (m) objO2;
                        n3VarA = p.a(mVar14, composerD, 6);
                        n3VarA2 = e0.i.a(mVar14, composerD, 6);
                        i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        aVar2 = (l2.a) composerD.p(g1.j());
                        if (g(n3VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(n3VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        x xVar14 = x.a;
                        if (i0Var != null) {
                            jC = i0Var.z();
                        } else {
                            jC = k3.a.c();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            j4 = i0Var4.z();
                        } else {
                            j4 = i0.b.j();
                        }
                        w wVarH14 = xVar14.h(jC, j4, 0L, composerD, x.l << 9, 4);
                        float fH14 = u3.h.h(2);
                        if (i0Var3 != null) {
                            jC2 = i0Var3.z();
                        } else {
                            jC2 = k3.a.c();
                        }
                        final long j18 = jA;
                        t tVarA14 = u.a(fH14, jC2);
                        n0.g gVarA14 = n0.h.a(50);
                        float f14 = 0;
                        Modifier modifierO14 = o2.o(modifier4, u3.h.h(f14), u3.h.h(f14));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zR14 = z9 | composerD.R(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zR14 | z10;
                        objO3 = composerD.O();
                        if (z11) {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        }
                        final String str18 = str4;
                        final z2 z2Var17 = z2Var3;
                        modifier3 = modifier4;
                        b0.g((Function0) objO3, modifierO14, z6, mVar14, (y) null, gVarA14, tVarA14, wVarH14, r2Var17, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return e.j(z2Var17, objectRef, str18, j18, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        r2Var3 = r2Var17;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str18;
                        j3 = j18;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        z2Var2 = z2Var3;
                    } else {
                        composerD.r();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        modifier3 = modifier2;
                        r2Var3 = r2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        z2Var2 = z2Var;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier18 = modifier3;
                        d3VarF.a(new Function2() { // from class: uu.d
                            public final Object invoke(Object obj, Object obj2) {
                                return e.k(modifier18, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 100663296;
                i17 = i3 & Barcode.UPC_A;
                if (i17 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerD.w(z2)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i4 |= i18;
                    }
                    i19 = i3 & Barcode.UPC_E;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerD.changed(z2Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (composerD.g(z3, i4 & 1)) {
                        composerD.S();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        composerD.J();
                        r2 r2Var18 = r2VarC;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objO2 = composerD.O();
                        aVar = Composer.a;
                        if (objO2 == aVar.a()) {
                            objO2 = l.a();
                            composerD.I(objO2);
                        }
                        m mVar15 = (m) objO2;
                        n3VarA = p.a(mVar15, composerD, 6);
                        n3VarA2 = e0.i.a(mVar15, composerD, 6);
                        i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        aVar2 = (l2.a) composerD.p(g1.j());
                        if (g(n3VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(n3VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        x xVar15 = x.a;
                        if (i0Var != null) {
                            jC = i0Var.z();
                        } else {
                            jC = k3.a.c();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            j4 = i0Var4.z();
                        } else {
                            j4 = i0.b.j();
                        }
                        w wVarH15 = xVar15.h(jC, j4, 0L, composerD, x.l << 9, 4);
                        float fH15 = u3.h.h(2);
                        if (i0Var3 != null) {
                            jC2 = i0Var3.z();
                        } else {
                            jC2 = k3.a.c();
                        }
                        final long j19 = jA;
                        t tVarA15 = u.a(fH15, jC2);
                        n0.g gVarA15 = n0.h.a(50);
                        float f15 = 0;
                        Modifier modifierO15 = o2.o(modifier4, u3.h.h(f15), u3.h.h(f15));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zR15 = z9 | composerD.R(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zR15 | z10;
                        objO3 = composerD.O();
                        if (z11) {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        }
                        final String str19 = str4;
                        final z2 z2Var18 = z2Var3;
                        modifier3 = modifier4;
                        b0.g((Function0) objO3, modifierO15, z6, mVar15, (y) null, gVarA15, tVarA15, wVarH15, r2Var18, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return e.j(z2Var18, objectRef, str19, j19, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        r2Var3 = r2Var18;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str19;
                        j3 = j19;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        z2Var2 = z2Var3;
                    } else {
                        composerD.r();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        modifier3 = modifier2;
                        r2Var3 = r2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        z2Var2 = z2Var;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier19 = modifier3;
                        d3VarF.a(new Function2() { // from class: uu.d
                            public final Object invoke(Object obj, Object obj2) {
                                return e.k(modifier19, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                i19 = i3 & Barcode.UPC_E;
                if (i19 != 0) {
                    i20 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerD.changed(z2Var)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i2 | i21;
                } else {
                    i20 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (composerD.g(z3, i4 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0) {
                        if (i24 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i3 & 2) != 0) {
                            r2VarC = x.a.c();
                            i4 &= -113;
                        } else {
                            r2VarC = r2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: uu.a
                                    public final Object invoke() {
                                        return e.f();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function0) objO;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            z2Var3 = null;
                        } else {
                            z2Var3 = z2Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    } else {
                        if (i24 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i3 & 2) != 0) {
                            r2VarC = x.a.c();
                            i4 &= -113;
                        } else {
                            r2VarC = r2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: uu.a
                                    public final Object invoke() {
                                        return e.f();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function0) objO;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            z2Var3 = null;
                        } else {
                            z2Var3 = z2Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    }
                    composerD.J();
                    r2 r2Var19 = r2VarC;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                    }
                    objO2 = composerD.O();
                    aVar = Composer.a;
                    if (objO2 == aVar.a()) {
                        objO2 = l.a();
                        composerD.I(objO2);
                    }
                    m mVar16 = (m) objO2;
                    n3VarA = p.a(mVar16, composerD, 6);
                    n3VarA2 = e0.i.a(mVar16, composerD, 6);
                    i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    objectRef = new Ref.ObjectRef();
                    i23 = i22;
                    objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    aVar2 = (l2.a) composerD.p(g1.j());
                    if (g(n3VarA)) {
                        i0Var = mapEmptyMap.get("active");
                        objectRef.element = mapEmptyMap3.get("active");
                        i0Var2 = mapEmptyMap2.get("active");
                    } else if (!z6) {
                        i0Var = mapEmptyMap.get("disabled");
                        objectRef.element = mapEmptyMap3.get("disabled");
                        i0Var2 = mapEmptyMap2.get("disabled");
                    } else if (h(n3VarA2)) {
                        i0Var = mapEmptyMap.get("hover");
                        objectRef.element = mapEmptyMap3.get("hover");
                        i0Var2 = mapEmptyMap2.get("hover");
                    }
                    x xVar16 = x.a;
                    if (i0Var != null) {
                        jC = i0Var.z();
                    } else {
                        jC = k3.a.c();
                    }
                    i0Var3 = i0Var2;
                    i0Var4 = (i0) objectRef.element;
                    if (i0Var4 != null) {
                        j4 = i0Var4.z();
                    } else {
                        j4 = i0.b.j();
                    }
                    w wVarH16 = xVar16.h(jC, j4, 0L, composerD, x.l << 9, 4);
                    float fH16 = u3.h.h(2);
                    if (i0Var3 != null) {
                        jC2 = i0Var3.z();
                    } else {
                        jC2 = k3.a.c();
                    }
                    final long j110 = jA;
                    t tVarA16 = u.a(fH16, jC2);
                    n0.g gVarA16 = n0.h.a(50);
                    float f16 = 0;
                    Modifier modifierO16 = o2.o(modifier4, u3.h.h(f16), u3.h.h(f16));
                    if ((i23 & 1879048192) == 536870912) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean zR16 = z9 | composerD.R(aVar2);
                    if ((i23 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zR16 | z10;
                    objO3 = composerD.O();
                    if (z11) {
                        objO3 = new Function0() { // from class: uu.b
                            public final Object invoke() {
                                return e.i(z8, aVar2, function2);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function0() { // from class: uu.b
                            public final Object invoke() {
                                return e.i(z8, aVar2, function2);
                            }
                        };
                        composerD.I(objO3);
                    }
                    final String str110 = str4;
                    final z2 z2Var19 = z2Var3;
                    modifier3 = modifier4;
                    b0.g((Function0) objO3, modifierO16, z6, mVar16, (y) null, gVarA16, tVarA16, wVarH16, r2Var19, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return e.j(z2Var19, objectRef, str110, j110, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    r2Var3 = r2Var19;
                    function1 = function2;
                    map4 = mapEmptyMap;
                    map5 = mapEmptyMap3;
                    str3 = str110;
                    j3 = j110;
                    z5 = z8;
                    z4 = z6;
                    map6 = mapEmptyMap2;
                    z2Var2 = z2Var3;
                } else {
                    composerD.r();
                    z4 = z;
                    map4 = map;
                    map5 = map3;
                    modifier3 = modifier2;
                    r2Var3 = r2Var2;
                    str3 = str2;
                    j3 = j2;
                    function1 = function0;
                    map6 = map2;
                    z5 = z2;
                    z2Var2 = z2Var;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier110 = modifier3;
                    d3VarF.a(new Function2() { // from class: uu.d
                        public final Object invoke(Object obj, Object obj2) {
                            return e.k(modifier110, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 3072;
            j2 = j;
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i & 24576) == 0) {
                    if (composerD.w(z)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 32;
                if (i9 != 0) {
                    i4 |= 196608;
                } else if ((i & 196608) == 0) {
                    if (composerD.R(function0)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i4 |= i10;
                }
                i11 = i3 & 64;
                if (i11 != 0) {
                    i4 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (composerD.R(map)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i4 |= i12;
                }
                i13 = i3 & Barcode.ITF;
                if (i13 != 0) {
                    if ((i & 12582912) == 0) {
                        if (composerD.R(map2)) {
                            i14 = 8388608;
                        } else {
                            i14 = 4194304;
                        }
                        i4 |= i14;
                    }
                    i15 = i3 & 256;
                    if (i15 != 0) {
                        if ((i & 100663296) == 0) {
                            if (composerD.R(map3)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i4 |= i16;
                        }
                        i17 = i3 & Barcode.UPC_A;
                        if (i17 != 0) {
                            if ((i & 805306368) == 0) {
                                if (composerD.w(z2)) {
                                    i18 = 536870912;
                                } else {
                                    i18 = 268435456;
                                }
                                i4 |= i18;
                            }
                            i19 = i3 & Barcode.UPC_E;
                            if (i19 != 0) {
                                i20 = i2 | 6;
                            } else if ((i2 & 6) == 0) {
                                if (composerD.changed(z2Var)) {
                                    i21 = 4;
                                } else {
                                    i21 = 2;
                                }
                                i20 = i2 | i21;
                            } else {
                                i20 = i2;
                            }
                            if ((i4 & 306783379) == 306783378) {
                                z3 = true;
                            } else {
                                z3 = true;
                            }
                            if (composerD.g(z3, i4 & 1)) {
                                composerD.S();
                                if ((i & 1) != 0) {
                                    if (i24 != 0) {
                                        modifier4 = Modifier.a;
                                    } else {
                                        modifier4 = modifier2;
                                    }
                                    if ((i3 & 2) != 0) {
                                        r2VarC = x.a.c();
                                        i4 &= -113;
                                    } else {
                                        r2VarC = r2Var2;
                                    }
                                    if (i26 != 0) {
                                        str4 = "";
                                    } else {
                                        str4 = str2;
                                    }
                                    if (i5 != 0) {
                                        jA = v.b.a();
                                    } else {
                                        jA = j2;
                                    }
                                    if (i7 != 0) {
                                        z6 = true;
                                    } else {
                                        z6 = z;
                                    }
                                    if (i9 != 0) {
                                        objO = composerD.O();
                                        if (objO == Composer.a.a()) {
                                            objO = new Function0() { // from class: uu.a
                                                public final Object invoke() {
                                                    return e.f();
                                                }
                                            };
                                            composerD.I(objO);
                                        }
                                        function2 = (Function0) objO;
                                    } else {
                                        function2 = function0;
                                    }
                                    if (i11 != 0) {
                                        mapEmptyMap = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap = map;
                                    }
                                    if (i13 != 0) {
                                        mapEmptyMap2 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap2 = map2;
                                    }
                                    if (i15 != 0) {
                                        mapEmptyMap3 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap3 = map3;
                                    }
                                    if (i17 != 0) {
                                        z7 = false;
                                    } else {
                                        z7 = z2;
                                    }
                                    if (i19 != 0) {
                                        z2Var3 = null;
                                    } else {
                                        z2Var3 = z2Var;
                                    }
                                    i22 = i4;
                                    z8 = z7;
                                } else {
                                    if (i24 != 0) {
                                        modifier4 = Modifier.a;
                                    } else {
                                        modifier4 = modifier2;
                                    }
                                    if ((i3 & 2) != 0) {
                                        r2VarC = x.a.c();
                                        i4 &= -113;
                                    } else {
                                        r2VarC = r2Var2;
                                    }
                                    if (i26 != 0) {
                                        str4 = "";
                                    } else {
                                        str4 = str2;
                                    }
                                    if (i5 != 0) {
                                        jA = v.b.a();
                                    } else {
                                        jA = j2;
                                    }
                                    if (i7 != 0) {
                                        z6 = true;
                                    } else {
                                        z6 = z;
                                    }
                                    if (i9 != 0) {
                                        objO = composerD.O();
                                        if (objO == Composer.a.a()) {
                                            objO = new Function0() { // from class: uu.a
                                                public final Object invoke() {
                                                    return e.f();
                                                }
                                            };
                                            composerD.I(objO);
                                        }
                                        function2 = (Function0) objO;
                                    } else {
                                        function2 = function0;
                                    }
                                    if (i11 != 0) {
                                        mapEmptyMap = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap = map;
                                    }
                                    if (i13 != 0) {
                                        mapEmptyMap2 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap2 = map2;
                                    }
                                    if (i15 != 0) {
                                        mapEmptyMap3 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap3 = map3;
                                    }
                                    if (i17 != 0) {
                                        z7 = false;
                                    } else {
                                        z7 = z2;
                                    }
                                    if (i19 != 0) {
                                        z2Var3 = null;
                                    } else {
                                        z2Var3 = z2Var;
                                    }
                                    i22 = i4;
                                    z8 = z7;
                                }
                                composerD.J();
                                r2 r2Var110 = r2VarC;
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                                }
                                objO2 = composerD.O();
                                aVar = Composer.a;
                                if (objO2 == aVar.a()) {
                                    objO2 = l.a();
                                    composerD.I(objO2);
                                }
                                m mVar17 = (m) objO2;
                                n3VarA = p.a(mVar17, composerD, 6);
                                n3VarA2 = e0.i.a(mVar17, composerD, 6);
                                i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                                objectRef = new Ref.ObjectRef();
                                i23 = i22;
                                objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                                i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                                aVar2 = (l2.a) composerD.p(g1.j());
                                if (g(n3VarA)) {
                                    i0Var = mapEmptyMap.get("active");
                                    objectRef.element = mapEmptyMap3.get("active");
                                    i0Var2 = mapEmptyMap2.get("active");
                                } else if (!z6) {
                                    i0Var = mapEmptyMap.get("disabled");
                                    objectRef.element = mapEmptyMap3.get("disabled");
                                    i0Var2 = mapEmptyMap2.get("disabled");
                                } else if (h(n3VarA2)) {
                                    i0Var = mapEmptyMap.get("hover");
                                    objectRef.element = mapEmptyMap3.get("hover");
                                    i0Var2 = mapEmptyMap2.get("hover");
                                }
                                x xVar17 = x.a;
                                if (i0Var != null) {
                                    jC = i0Var.z();
                                } else {
                                    jC = k3.a.c();
                                }
                                i0Var3 = i0Var2;
                                i0Var4 = (i0) objectRef.element;
                                if (i0Var4 != null) {
                                    j4 = i0Var4.z();
                                } else {
                                    j4 = i0.b.j();
                                }
                                w wVarH17 = xVar17.h(jC, j4, 0L, composerD, x.l << 9, 4);
                                float fH17 = u3.h.h(2);
                                if (i0Var3 != null) {
                                    jC2 = i0Var3.z();
                                } else {
                                    jC2 = k3.a.c();
                                }
                                final long j111 = jA;
                                t tVarA17 = u.a(fH17, jC2);
                                n0.g gVarA17 = n0.h.a(50);
                                float f17 = 0;
                                Modifier modifierO17 = o2.o(modifier4, u3.h.h(f17), u3.h.h(f17));
                                if ((i23 & 1879048192) == 536870912) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                boolean zR17 = z9 | composerD.R(aVar2);
                                if ((i23 & 458752) == 131072) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                z11 = zR17 | z10;
                                objO3 = composerD.O();
                                if (z11) {
                                    objO3 = new Function0() { // from class: uu.b
                                        public final Object invoke() {
                                            return e.i(z8, aVar2, function2);
                                        }
                                    };
                                    composerD.I(objO3);
                                } else {
                                    objO3 = new Function0() { // from class: uu.b
                                        public final Object invoke() {
                                            return e.i(z8, aVar2, function2);
                                        }
                                    };
                                    composerD.I(objO3);
                                }
                                final String str111 = str4;
                                final z2 z2Var110 = z2Var3;
                                modifier3 = modifier4;
                                b0.g((Function0) objO3, modifierO17, z6, mVar17, (y) null, gVarA17, tVarA17, wVarH17, r2Var110, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return e.j(z2Var110, objectRef, str111, j111, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                    }
                                }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.X();
                                }
                                r2Var3 = r2Var110;
                                function1 = function2;
                                map4 = mapEmptyMap;
                                map5 = mapEmptyMap3;
                                str3 = str111;
                                j3 = j111;
                                z5 = z8;
                                z4 = z6;
                                map6 = mapEmptyMap2;
                                z2Var2 = z2Var3;
                            } else {
                                composerD.r();
                                z4 = z;
                                map4 = map;
                                map5 = map3;
                                modifier3 = modifier2;
                                r2Var3 = r2Var2;
                                str3 = str2;
                                j3 = j2;
                                function1 = function0;
                                map6 = map2;
                                z5 = z2;
                                z2Var2 = z2Var;
                            }
                            d3VarF = composerD.F();
                            if (d3VarF != null) {
                                final Modifier modifier111 = modifier3;
                                d3VarF.a(new Function2() { // from class: uu.d
                                    public final Object invoke(Object obj, Object obj2) {
                                        return e.k(modifier111, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i4 |= 805306368;
                        i19 = i3 & Barcode.UPC_E;
                        if (i19 != 0) {
                            i20 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (composerD.changed(z2Var)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i2 | i21;
                        } else {
                            i20 = i2;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (composerD.g(z3, i4 & 1)) {
                            composerD.S();
                            if ((i & 1) != 0) {
                                if (i24 != 0) {
                                    modifier4 = Modifier.a;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i3 & 2) != 0) {
                                    r2VarC = x.a.c();
                                    i4 &= -113;
                                } else {
                                    r2VarC = r2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.a.a()) {
                                        objO = new Function0() { // from class: uu.a
                                            public final Object invoke() {
                                                return e.f();
                                            }
                                        };
                                        composerD.I(objO);
                                    }
                                    function2 = (Function0) objO;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    z2Var3 = null;
                                } else {
                                    z2Var3 = z2Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            } else {
                                if (i24 != 0) {
                                    modifier4 = Modifier.a;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i3 & 2) != 0) {
                                    r2VarC = x.a.c();
                                    i4 &= -113;
                                } else {
                                    r2VarC = r2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.a.a()) {
                                        objO = new Function0() { // from class: uu.a
                                            public final Object invoke() {
                                                return e.f();
                                            }
                                        };
                                        composerD.I(objO);
                                    }
                                    function2 = (Function0) objO;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    z2Var3 = null;
                                } else {
                                    z2Var3 = z2Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            }
                            composerD.J();
                            r2 r2Var111 = r2VarC;
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                            }
                            objO2 = composerD.O();
                            aVar = Composer.a;
                            if (objO2 == aVar.a()) {
                                objO2 = l.a();
                                composerD.I(objO2);
                            }
                            m mVar18 = (m) objO2;
                            n3VarA = p.a(mVar18, composerD, 6);
                            n3VarA2 = e0.i.a(mVar18, composerD, 6);
                            i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            objectRef = new Ref.ObjectRef();
                            i23 = i22;
                            objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            aVar2 = (l2.a) composerD.p(g1.j());
                            if (g(n3VarA)) {
                                i0Var = mapEmptyMap.get("active");
                                objectRef.element = mapEmptyMap3.get("active");
                                i0Var2 = mapEmptyMap2.get("active");
                            } else if (!z6) {
                                i0Var = mapEmptyMap.get("disabled");
                                objectRef.element = mapEmptyMap3.get("disabled");
                                i0Var2 = mapEmptyMap2.get("disabled");
                            } else if (h(n3VarA2)) {
                                i0Var = mapEmptyMap.get("hover");
                                objectRef.element = mapEmptyMap3.get("hover");
                                i0Var2 = mapEmptyMap2.get("hover");
                            }
                            x xVar18 = x.a;
                            if (i0Var != null) {
                                jC = i0Var.z();
                            } else {
                                jC = k3.a.c();
                            }
                            i0Var3 = i0Var2;
                            i0Var4 = (i0) objectRef.element;
                            if (i0Var4 != null) {
                                j4 = i0Var4.z();
                            } else {
                                j4 = i0.b.j();
                            }
                            w wVarH18 = xVar18.h(jC, j4, 0L, composerD, x.l << 9, 4);
                            float fH18 = u3.h.h(2);
                            if (i0Var3 != null) {
                                jC2 = i0Var3.z();
                            } else {
                                jC2 = k3.a.c();
                            }
                            final long j112 = jA;
                            t tVarA18 = u.a(fH18, jC2);
                            n0.g gVarA18 = n0.h.a(50);
                            float f18 = 0;
                            Modifier modifierO18 = o2.o(modifier4, u3.h.h(f18), u3.h.h(f18));
                            if ((i23 & 1879048192) == 536870912) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            boolean zR18 = z9 | composerD.R(aVar2);
                            if ((i23 & 458752) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = zR18 | z10;
                            objO3 = composerD.O();
                            if (z11) {
                                objO3 = new Function0() { // from class: uu.b
                                    public final Object invoke() {
                                        return e.i(z8, aVar2, function2);
                                    }
                                };
                                composerD.I(objO3);
                            } else {
                                objO3 = new Function0() { // from class: uu.b
                                    public final Object invoke() {
                                        return e.i(z8, aVar2, function2);
                                    }
                                };
                                composerD.I(objO3);
                            }
                            final String str112 = str4;
                            final z2 z2Var111 = z2Var3;
                            modifier3 = modifier4;
                            b0.g((Function0) objO3, modifierO18, z6, mVar18, (y) null, gVarA18, tVarA18, wVarH18, r2Var111, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return e.j(z2Var111, objectRef, str112, j112, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            r2Var3 = r2Var111;
                            function1 = function2;
                            map4 = mapEmptyMap;
                            map5 = mapEmptyMap3;
                            str3 = str112;
                            j3 = j112;
                            z5 = z8;
                            z4 = z6;
                            map6 = mapEmptyMap2;
                            z2Var2 = z2Var3;
                        } else {
                            composerD.r();
                            z4 = z;
                            map4 = map;
                            map5 = map3;
                            modifier3 = modifier2;
                            r2Var3 = r2Var2;
                            str3 = str2;
                            j3 = j2;
                            function1 = function0;
                            map6 = map2;
                            z5 = z2;
                            z2Var2 = z2Var;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            final Modifier modifier112 = modifier3;
                            d3VarF.a(new Function2() { // from class: uu.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return e.k(modifier112, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 100663296;
                    i17 = i3 & Barcode.UPC_A;
                    if (i17 != 0) {
                        if ((i & 805306368) == 0) {
                            if (composerD.w(z2)) {
                                i18 = 536870912;
                            } else {
                                i18 = 268435456;
                            }
                            i4 |= i18;
                        }
                        i19 = i3 & Barcode.UPC_E;
                        if (i19 != 0) {
                            i20 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (composerD.changed(z2Var)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i2 | i21;
                        } else {
                            i20 = i2;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (composerD.g(z3, i4 & 1)) {
                            composerD.S();
                            if ((i & 1) != 0) {
                                if (i24 != 0) {
                                    modifier4 = Modifier.a;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i3 & 2) != 0) {
                                    r2VarC = x.a.c();
                                    i4 &= -113;
                                } else {
                                    r2VarC = r2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.a.a()) {
                                        objO = new Function0() { // from class: uu.a
                                            public final Object invoke() {
                                                return e.f();
                                            }
                                        };
                                        composerD.I(objO);
                                    }
                                    function2 = (Function0) objO;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    z2Var3 = null;
                                } else {
                                    z2Var3 = z2Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            } else {
                                if (i24 != 0) {
                                    modifier4 = Modifier.a;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i3 & 2) != 0) {
                                    r2VarC = x.a.c();
                                    i4 &= -113;
                                } else {
                                    r2VarC = r2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.a.a()) {
                                        objO = new Function0() { // from class: uu.a
                                            public final Object invoke() {
                                                return e.f();
                                            }
                                        };
                                        composerD.I(objO);
                                    }
                                    function2 = (Function0) objO;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    z2Var3 = null;
                                } else {
                                    z2Var3 = z2Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            }
                            composerD.J();
                            r2 r2Var112 = r2VarC;
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                            }
                            objO2 = composerD.O();
                            aVar = Composer.a;
                            if (objO2 == aVar.a()) {
                                objO2 = l.a();
                                composerD.I(objO2);
                            }
                            m mVar19 = (m) objO2;
                            n3VarA = p.a(mVar19, composerD, 6);
                            n3VarA2 = e0.i.a(mVar19, composerD, 6);
                            i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            objectRef = new Ref.ObjectRef();
                            i23 = i22;
                            objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            aVar2 = (l2.a) composerD.p(g1.j());
                            if (g(n3VarA)) {
                                i0Var = mapEmptyMap.get("active");
                                objectRef.element = mapEmptyMap3.get("active");
                                i0Var2 = mapEmptyMap2.get("active");
                            } else if (!z6) {
                                i0Var = mapEmptyMap.get("disabled");
                                objectRef.element = mapEmptyMap3.get("disabled");
                                i0Var2 = mapEmptyMap2.get("disabled");
                            } else if (h(n3VarA2)) {
                                i0Var = mapEmptyMap.get("hover");
                                objectRef.element = mapEmptyMap3.get("hover");
                                i0Var2 = mapEmptyMap2.get("hover");
                            }
                            x xVar19 = x.a;
                            if (i0Var != null) {
                                jC = i0Var.z();
                            } else {
                                jC = k3.a.c();
                            }
                            i0Var3 = i0Var2;
                            i0Var4 = (i0) objectRef.element;
                            if (i0Var4 != null) {
                                j4 = i0Var4.z();
                            } else {
                                j4 = i0.b.j();
                            }
                            w wVarH19 = xVar19.h(jC, j4, 0L, composerD, x.l << 9, 4);
                            float fH19 = u3.h.h(2);
                            if (i0Var3 != null) {
                                jC2 = i0Var3.z();
                            } else {
                                jC2 = k3.a.c();
                            }
                            final long j113 = jA;
                            t tVarA19 = u.a(fH19, jC2);
                            n0.g gVarA19 = n0.h.a(50);
                            float f19 = 0;
                            Modifier modifierO19 = o2.o(modifier4, u3.h.h(f19), u3.h.h(f19));
                            if ((i23 & 1879048192) == 536870912) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            boolean zR19 = z9 | composerD.R(aVar2);
                            if ((i23 & 458752) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = zR19 | z10;
                            objO3 = composerD.O();
                            if (z11) {
                                objO3 = new Function0() { // from class: uu.b
                                    public final Object invoke() {
                                        return e.i(z8, aVar2, function2);
                                    }
                                };
                                composerD.I(objO3);
                            } else {
                                objO3 = new Function0() { // from class: uu.b
                                    public final Object invoke() {
                                        return e.i(z8, aVar2, function2);
                                    }
                                };
                                composerD.I(objO3);
                            }
                            final String str113 = str4;
                            final z2 z2Var112 = z2Var3;
                            modifier3 = modifier4;
                            b0.g((Function0) objO3, modifierO19, z6, mVar19, (y) null, gVarA19, tVarA19, wVarH19, r2Var112, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return e.j(z2Var112, objectRef, str113, j113, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            r2Var3 = r2Var112;
                            function1 = function2;
                            map4 = mapEmptyMap;
                            map5 = mapEmptyMap3;
                            str3 = str113;
                            j3 = j113;
                            z5 = z8;
                            z4 = z6;
                            map6 = mapEmptyMap2;
                            z2Var2 = z2Var3;
                        } else {
                            composerD.r();
                            z4 = z;
                            map4 = map;
                            map5 = map3;
                            modifier3 = modifier2;
                            r2Var3 = r2Var2;
                            str3 = str2;
                            j3 = j2;
                            function1 = function0;
                            map6 = map2;
                            z5 = z2;
                            z2Var2 = z2Var;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            final Modifier modifier113 = modifier3;
                            d3VarF.a(new Function2() { // from class: uu.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return e.k(modifier113, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 805306368;
                    i19 = i3 & Barcode.UPC_E;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerD.changed(z2Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (composerD.g(z3, i4 & 1)) {
                        composerD.S();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        composerD.J();
                        r2 r2Var113 = r2VarC;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objO2 = composerD.O();
                        aVar = Composer.a;
                        if (objO2 == aVar.a()) {
                            objO2 = l.a();
                            composerD.I(objO2);
                        }
                        m mVar110 = (m) objO2;
                        n3VarA = p.a(mVar110, composerD, 6);
                        n3VarA2 = e0.i.a(mVar110, composerD, 6);
                        i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        aVar2 = (l2.a) composerD.p(g1.j());
                        if (g(n3VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(n3VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        x xVar110 = x.a;
                        if (i0Var != null) {
                            jC = i0Var.z();
                        } else {
                            jC = k3.a.c();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            j4 = i0Var4.z();
                        } else {
                            j4 = i0.b.j();
                        }
                        w wVarH110 = xVar110.h(jC, j4, 0L, composerD, x.l << 9, 4);
                        float fH110 = u3.h.h(2);
                        if (i0Var3 != null) {
                            jC2 = i0Var3.z();
                        } else {
                            jC2 = k3.a.c();
                        }
                        final long j114 = jA;
                        t tVarA110 = u.a(fH110, jC2);
                        n0.g gVarA110 = n0.h.a(50);
                        float f110 = 0;
                        Modifier modifierO110 = o2.o(modifier4, u3.h.h(f110), u3.h.h(f110));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zR110 = z9 | composerD.R(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zR110 | z10;
                        objO3 = composerD.O();
                        if (z11) {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        }
                        final String str114 = str4;
                        final z2 z2Var113 = z2Var3;
                        modifier3 = modifier4;
                        b0.g((Function0) objO3, modifierO110, z6, mVar110, (y) null, gVarA110, tVarA110, wVarH110, r2Var113, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return e.j(z2Var113, objectRef, str114, j114, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        r2Var3 = r2Var113;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str114;
                        j3 = j114;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        z2Var2 = z2Var3;
                    } else {
                        composerD.r();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        modifier3 = modifier2;
                        r2Var3 = r2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        z2Var2 = z2Var;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier114 = modifier3;
                        d3VarF.a(new Function2() { // from class: uu.d
                            public final Object invoke(Object obj, Object obj2) {
                                return e.k(modifier114, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 12582912;
                i15 = i3 & 256;
                if (i15 != 0) {
                    if ((i & 100663296) == 0) {
                        if (composerD.R(map3)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i4 |= i16;
                    }
                    i17 = i3 & Barcode.UPC_A;
                    if (i17 != 0) {
                        if ((i & 805306368) == 0) {
                            if (composerD.w(z2)) {
                                i18 = 536870912;
                            } else {
                                i18 = 268435456;
                            }
                            i4 |= i18;
                        }
                        i19 = i3 & Barcode.UPC_E;
                        if (i19 != 0) {
                            i20 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (composerD.changed(z2Var)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i2 | i21;
                        } else {
                            i20 = i2;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (composerD.g(z3, i4 & 1)) {
                            composerD.S();
                            if ((i & 1) != 0) {
                                if (i24 != 0) {
                                    modifier4 = Modifier.a;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i3 & 2) != 0) {
                                    r2VarC = x.a.c();
                                    i4 &= -113;
                                } else {
                                    r2VarC = r2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.a.a()) {
                                        objO = new Function0() { // from class: uu.a
                                            public final Object invoke() {
                                                return e.f();
                                            }
                                        };
                                        composerD.I(objO);
                                    }
                                    function2 = (Function0) objO;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    z2Var3 = null;
                                } else {
                                    z2Var3 = z2Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            } else {
                                if (i24 != 0) {
                                    modifier4 = Modifier.a;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i3 & 2) != 0) {
                                    r2VarC = x.a.c();
                                    i4 &= -113;
                                } else {
                                    r2VarC = r2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.a.a()) {
                                        objO = new Function0() { // from class: uu.a
                                            public final Object invoke() {
                                                return e.f();
                                            }
                                        };
                                        composerD.I(objO);
                                    }
                                    function2 = (Function0) objO;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    z2Var3 = null;
                                } else {
                                    z2Var3 = z2Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            }
                            composerD.J();
                            r2 r2Var114 = r2VarC;
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                            }
                            objO2 = composerD.O();
                            aVar = Composer.a;
                            if (objO2 == aVar.a()) {
                                objO2 = l.a();
                                composerD.I(objO2);
                            }
                            m mVar111 = (m) objO2;
                            n3VarA = p.a(mVar111, composerD, 6);
                            n3VarA2 = e0.i.a(mVar111, composerD, 6);
                            i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            objectRef = new Ref.ObjectRef();
                            i23 = i22;
                            objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            aVar2 = (l2.a) composerD.p(g1.j());
                            if (g(n3VarA)) {
                                i0Var = mapEmptyMap.get("active");
                                objectRef.element = mapEmptyMap3.get("active");
                                i0Var2 = mapEmptyMap2.get("active");
                            } else if (!z6) {
                                i0Var = mapEmptyMap.get("disabled");
                                objectRef.element = mapEmptyMap3.get("disabled");
                                i0Var2 = mapEmptyMap2.get("disabled");
                            } else if (h(n3VarA2)) {
                                i0Var = mapEmptyMap.get("hover");
                                objectRef.element = mapEmptyMap3.get("hover");
                                i0Var2 = mapEmptyMap2.get("hover");
                            }
                            x xVar111 = x.a;
                            if (i0Var != null) {
                                jC = i0Var.z();
                            } else {
                                jC = k3.a.c();
                            }
                            i0Var3 = i0Var2;
                            i0Var4 = (i0) objectRef.element;
                            if (i0Var4 != null) {
                                j4 = i0Var4.z();
                            } else {
                                j4 = i0.b.j();
                            }
                            w wVarH111 = xVar111.h(jC, j4, 0L, composerD, x.l << 9, 4);
                            float fH111 = u3.h.h(2);
                            if (i0Var3 != null) {
                                jC2 = i0Var3.z();
                            } else {
                                jC2 = k3.a.c();
                            }
                            final long j115 = jA;
                            t tVarA111 = u.a(fH111, jC2);
                            n0.g gVarA111 = n0.h.a(50);
                            float f111 = 0;
                            Modifier modifierO111 = o2.o(modifier4, u3.h.h(f111), u3.h.h(f111));
                            if ((i23 & 1879048192) == 536870912) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            boolean zR111 = z9 | composerD.R(aVar2);
                            if ((i23 & 458752) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = zR111 | z10;
                            objO3 = composerD.O();
                            if (z11) {
                                objO3 = new Function0() { // from class: uu.b
                                    public final Object invoke() {
                                        return e.i(z8, aVar2, function2);
                                    }
                                };
                                composerD.I(objO3);
                            } else {
                                objO3 = new Function0() { // from class: uu.b
                                    public final Object invoke() {
                                        return e.i(z8, aVar2, function2);
                                    }
                                };
                                composerD.I(objO3);
                            }
                            final String str115 = str4;
                            final z2 z2Var114 = z2Var3;
                            modifier3 = modifier4;
                            b0.g((Function0) objO3, modifierO111, z6, mVar111, (y) null, gVarA111, tVarA111, wVarH111, r2Var114, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return e.j(z2Var114, objectRef, str115, j115, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            r2Var3 = r2Var114;
                            function1 = function2;
                            map4 = mapEmptyMap;
                            map5 = mapEmptyMap3;
                            str3 = str115;
                            j3 = j115;
                            z5 = z8;
                            z4 = z6;
                            map6 = mapEmptyMap2;
                            z2Var2 = z2Var3;
                        } else {
                            composerD.r();
                            z4 = z;
                            map4 = map;
                            map5 = map3;
                            modifier3 = modifier2;
                            r2Var3 = r2Var2;
                            str3 = str2;
                            j3 = j2;
                            function1 = function0;
                            map6 = map2;
                            z5 = z2;
                            z2Var2 = z2Var;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            final Modifier modifier115 = modifier3;
                            d3VarF.a(new Function2() { // from class: uu.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return e.k(modifier115, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 805306368;
                    i19 = i3 & Barcode.UPC_E;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerD.changed(z2Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (composerD.g(z3, i4 & 1)) {
                        composerD.S();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        composerD.J();
                        r2 r2Var115 = r2VarC;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objO2 = composerD.O();
                        aVar = Composer.a;
                        if (objO2 == aVar.a()) {
                            objO2 = l.a();
                            composerD.I(objO2);
                        }
                        m mVar112 = (m) objO2;
                        n3VarA = p.a(mVar112, composerD, 6);
                        n3VarA2 = e0.i.a(mVar112, composerD, 6);
                        i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        aVar2 = (l2.a) composerD.p(g1.j());
                        if (g(n3VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(n3VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        x xVar112 = x.a;
                        if (i0Var != null) {
                            jC = i0Var.z();
                        } else {
                            jC = k3.a.c();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            j4 = i0Var4.z();
                        } else {
                            j4 = i0.b.j();
                        }
                        w wVarH112 = xVar112.h(jC, j4, 0L, composerD, x.l << 9, 4);
                        float fH112 = u3.h.h(2);
                        if (i0Var3 != null) {
                            jC2 = i0Var3.z();
                        } else {
                            jC2 = k3.a.c();
                        }
                        final long j116 = jA;
                        t tVarA112 = u.a(fH112, jC2);
                        n0.g gVarA112 = n0.h.a(50);
                        float f112 = 0;
                        Modifier modifierO112 = o2.o(modifier4, u3.h.h(f112), u3.h.h(f112));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zR112 = z9 | composerD.R(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zR112 | z10;
                        objO3 = composerD.O();
                        if (z11) {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        }
                        final String str116 = str4;
                        final z2 z2Var115 = z2Var3;
                        modifier3 = modifier4;
                        b0.g((Function0) objO3, modifierO112, z6, mVar112, (y) null, gVarA112, tVarA112, wVarH112, r2Var115, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return e.j(z2Var115, objectRef, str116, j116, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        r2Var3 = r2Var115;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str116;
                        j3 = j116;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        z2Var2 = z2Var3;
                    } else {
                        composerD.r();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        modifier3 = modifier2;
                        r2Var3 = r2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        z2Var2 = z2Var;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier116 = modifier3;
                        d3VarF.a(new Function2() { // from class: uu.d
                            public final Object invoke(Object obj, Object obj2) {
                                return e.k(modifier116, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 100663296;
                i17 = i3 & Barcode.UPC_A;
                if (i17 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerD.w(z2)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i4 |= i18;
                    }
                    i19 = i3 & Barcode.UPC_E;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerD.changed(z2Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (composerD.g(z3, i4 & 1)) {
                        composerD.S();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        composerD.J();
                        r2 r2Var116 = r2VarC;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objO2 = composerD.O();
                        aVar = Composer.a;
                        if (objO2 == aVar.a()) {
                            objO2 = l.a();
                            composerD.I(objO2);
                        }
                        m mVar113 = (m) objO2;
                        n3VarA = p.a(mVar113, composerD, 6);
                        n3VarA2 = e0.i.a(mVar113, composerD, 6);
                        i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        aVar2 = (l2.a) composerD.p(g1.j());
                        if (g(n3VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(n3VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        x xVar113 = x.a;
                        if (i0Var != null) {
                            jC = i0Var.z();
                        } else {
                            jC = k3.a.c();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            j4 = i0Var4.z();
                        } else {
                            j4 = i0.b.j();
                        }
                        w wVarH113 = xVar113.h(jC, j4, 0L, composerD, x.l << 9, 4);
                        float fH113 = u3.h.h(2);
                        if (i0Var3 != null) {
                            jC2 = i0Var3.z();
                        } else {
                            jC2 = k3.a.c();
                        }
                        final long j117 = jA;
                        t tVarA113 = u.a(fH113, jC2);
                        n0.g gVarA113 = n0.h.a(50);
                        float f113 = 0;
                        Modifier modifierO113 = o2.o(modifier4, u3.h.h(f113), u3.h.h(f113));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zR113 = z9 | composerD.R(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zR113 | z10;
                        objO3 = composerD.O();
                        if (z11) {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        }
                        final String str117 = str4;
                        final z2 z2Var116 = z2Var3;
                        modifier3 = modifier4;
                        b0.g((Function0) objO3, modifierO113, z6, mVar113, (y) null, gVarA113, tVarA113, wVarH113, r2Var116, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return e.j(z2Var116, objectRef, str117, j117, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        r2Var3 = r2Var116;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str117;
                        j3 = j117;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        z2Var2 = z2Var3;
                    } else {
                        composerD.r();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        modifier3 = modifier2;
                        r2Var3 = r2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        z2Var2 = z2Var;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier117 = modifier3;
                        d3VarF.a(new Function2() { // from class: uu.d
                            public final Object invoke(Object obj, Object obj2) {
                                return e.k(modifier117, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                i19 = i3 & Barcode.UPC_E;
                if (i19 != 0) {
                    i20 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerD.changed(z2Var)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i2 | i21;
                } else {
                    i20 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (composerD.g(z3, i4 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0) {
                        if (i24 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i3 & 2) != 0) {
                            r2VarC = x.a.c();
                            i4 &= -113;
                        } else {
                            r2VarC = r2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: uu.a
                                    public final Object invoke() {
                                        return e.f();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function0) objO;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            z2Var3 = null;
                        } else {
                            z2Var3 = z2Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    } else {
                        if (i24 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i3 & 2) != 0) {
                            r2VarC = x.a.c();
                            i4 &= -113;
                        } else {
                            r2VarC = r2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: uu.a
                                    public final Object invoke() {
                                        return e.f();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function0) objO;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            z2Var3 = null;
                        } else {
                            z2Var3 = z2Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    }
                    composerD.J();
                    r2 r2Var117 = r2VarC;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                    }
                    objO2 = composerD.O();
                    aVar = Composer.a;
                    if (objO2 == aVar.a()) {
                        objO2 = l.a();
                        composerD.I(objO2);
                    }
                    m mVar114 = (m) objO2;
                    n3VarA = p.a(mVar114, composerD, 6);
                    n3VarA2 = e0.i.a(mVar114, composerD, 6);
                    i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    objectRef = new Ref.ObjectRef();
                    i23 = i22;
                    objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    aVar2 = (l2.a) composerD.p(g1.j());
                    if (g(n3VarA)) {
                        i0Var = mapEmptyMap.get("active");
                        objectRef.element = mapEmptyMap3.get("active");
                        i0Var2 = mapEmptyMap2.get("active");
                    } else if (!z6) {
                        i0Var = mapEmptyMap.get("disabled");
                        objectRef.element = mapEmptyMap3.get("disabled");
                        i0Var2 = mapEmptyMap2.get("disabled");
                    } else if (h(n3VarA2)) {
                        i0Var = mapEmptyMap.get("hover");
                        objectRef.element = mapEmptyMap3.get("hover");
                        i0Var2 = mapEmptyMap2.get("hover");
                    }
                    x xVar114 = x.a;
                    if (i0Var != null) {
                        jC = i0Var.z();
                    } else {
                        jC = k3.a.c();
                    }
                    i0Var3 = i0Var2;
                    i0Var4 = (i0) objectRef.element;
                    if (i0Var4 != null) {
                        j4 = i0Var4.z();
                    } else {
                        j4 = i0.b.j();
                    }
                    w wVarH114 = xVar114.h(jC, j4, 0L, composerD, x.l << 9, 4);
                    float fH114 = u3.h.h(2);
                    if (i0Var3 != null) {
                        jC2 = i0Var3.z();
                    } else {
                        jC2 = k3.a.c();
                    }
                    final long j118 = jA;
                    t tVarA114 = u.a(fH114, jC2);
                    n0.g gVarA114 = n0.h.a(50);
                    float f114 = 0;
                    Modifier modifierO114 = o2.o(modifier4, u3.h.h(f114), u3.h.h(f114));
                    if ((i23 & 1879048192) == 536870912) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean zR114 = z9 | composerD.R(aVar2);
                    if ((i23 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zR114 | z10;
                    objO3 = composerD.O();
                    if (z11) {
                        objO3 = new Function0() { // from class: uu.b
                            public final Object invoke() {
                                return e.i(z8, aVar2, function2);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function0() { // from class: uu.b
                            public final Object invoke() {
                                return e.i(z8, aVar2, function2);
                            }
                        };
                        composerD.I(objO3);
                    }
                    final String str118 = str4;
                    final z2 z2Var117 = z2Var3;
                    modifier3 = modifier4;
                    b0.g((Function0) objO3, modifierO114, z6, mVar114, (y) null, gVarA114, tVarA114, wVarH114, r2Var117, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return e.j(z2Var117, objectRef, str118, j118, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    r2Var3 = r2Var117;
                    function1 = function2;
                    map4 = mapEmptyMap;
                    map5 = mapEmptyMap3;
                    str3 = str118;
                    j3 = j118;
                    z5 = z8;
                    z4 = z6;
                    map6 = mapEmptyMap2;
                    z2Var2 = z2Var3;
                } else {
                    composerD.r();
                    z4 = z;
                    map4 = map;
                    map5 = map3;
                    modifier3 = modifier2;
                    r2Var3 = r2Var2;
                    str3 = str2;
                    j3 = j2;
                    function1 = function0;
                    map6 = map2;
                    z5 = z2;
                    z2Var2 = z2Var;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier118 = modifier3;
                    d3VarF.a(new Function2() { // from class: uu.d
                        public final Object invoke(Object obj, Object obj2) {
                            return e.k(modifier118, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 24576;
            i9 = i3 & 32;
            if (i9 != 0) {
                i4 |= 196608;
            } else if ((i & 196608) == 0) {
                if (composerD.R(function0)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i4 |= i10;
            }
            i11 = i3 & 64;
            if (i11 != 0) {
                i4 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (composerD.R(map)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i4 |= i12;
            }
            i13 = i3 & Barcode.ITF;
            if (i13 != 0) {
                if ((i & 12582912) == 0) {
                    if (composerD.R(map2)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i4 |= i14;
                }
                i15 = i3 & 256;
                if (i15 != 0) {
                    if ((i & 100663296) == 0) {
                        if (composerD.R(map3)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i4 |= i16;
                    }
                    i17 = i3 & Barcode.UPC_A;
                    if (i17 != 0) {
                        if ((i & 805306368) == 0) {
                            if (composerD.w(z2)) {
                                i18 = 536870912;
                            } else {
                                i18 = 268435456;
                            }
                            i4 |= i18;
                        }
                        i19 = i3 & Barcode.UPC_E;
                        if (i19 != 0) {
                            i20 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (composerD.changed(z2Var)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i2 | i21;
                        } else {
                            i20 = i2;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (composerD.g(z3, i4 & 1)) {
                            composerD.S();
                            if ((i & 1) != 0) {
                                if (i24 != 0) {
                                    modifier4 = Modifier.a;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i3 & 2) != 0) {
                                    r2VarC = x.a.c();
                                    i4 &= -113;
                                } else {
                                    r2VarC = r2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.a.a()) {
                                        objO = new Function0() { // from class: uu.a
                                            public final Object invoke() {
                                                return e.f();
                                            }
                                        };
                                        composerD.I(objO);
                                    }
                                    function2 = (Function0) objO;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    z2Var3 = null;
                                } else {
                                    z2Var3 = z2Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            } else {
                                if (i24 != 0) {
                                    modifier4 = Modifier.a;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i3 & 2) != 0) {
                                    r2VarC = x.a.c();
                                    i4 &= -113;
                                } else {
                                    r2VarC = r2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.a.a()) {
                                        objO = new Function0() { // from class: uu.a
                                            public final Object invoke() {
                                                return e.f();
                                            }
                                        };
                                        composerD.I(objO);
                                    }
                                    function2 = (Function0) objO;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    z2Var3 = null;
                                } else {
                                    z2Var3 = z2Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            }
                            composerD.J();
                            r2 r2Var118 = r2VarC;
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                            }
                            objO2 = composerD.O();
                            aVar = Composer.a;
                            if (objO2 == aVar.a()) {
                                objO2 = l.a();
                                composerD.I(objO2);
                            }
                            m mVar115 = (m) objO2;
                            n3VarA = p.a(mVar115, composerD, 6);
                            n3VarA2 = e0.i.a(mVar115, composerD, 6);
                            i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            objectRef = new Ref.ObjectRef();
                            i23 = i22;
                            objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            aVar2 = (l2.a) composerD.p(g1.j());
                            if (g(n3VarA)) {
                                i0Var = mapEmptyMap.get("active");
                                objectRef.element = mapEmptyMap3.get("active");
                                i0Var2 = mapEmptyMap2.get("active");
                            } else if (!z6) {
                                i0Var = mapEmptyMap.get("disabled");
                                objectRef.element = mapEmptyMap3.get("disabled");
                                i0Var2 = mapEmptyMap2.get("disabled");
                            } else if (h(n3VarA2)) {
                                i0Var = mapEmptyMap.get("hover");
                                objectRef.element = mapEmptyMap3.get("hover");
                                i0Var2 = mapEmptyMap2.get("hover");
                            }
                            x xVar115 = x.a;
                            if (i0Var != null) {
                                jC = i0Var.z();
                            } else {
                                jC = k3.a.c();
                            }
                            i0Var3 = i0Var2;
                            i0Var4 = (i0) objectRef.element;
                            if (i0Var4 != null) {
                                j4 = i0Var4.z();
                            } else {
                                j4 = i0.b.j();
                            }
                            w wVarH115 = xVar115.h(jC, j4, 0L, composerD, x.l << 9, 4);
                            float fH115 = u3.h.h(2);
                            if (i0Var3 != null) {
                                jC2 = i0Var3.z();
                            } else {
                                jC2 = k3.a.c();
                            }
                            final long j119 = jA;
                            t tVarA115 = u.a(fH115, jC2);
                            n0.g gVarA115 = n0.h.a(50);
                            float f115 = 0;
                            Modifier modifierO115 = o2.o(modifier4, u3.h.h(f115), u3.h.h(f115));
                            if ((i23 & 1879048192) == 536870912) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            boolean zR115 = z9 | composerD.R(aVar2);
                            if ((i23 & 458752) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = zR115 | z10;
                            objO3 = composerD.O();
                            if (z11) {
                                objO3 = new Function0() { // from class: uu.b
                                    public final Object invoke() {
                                        return e.i(z8, aVar2, function2);
                                    }
                                };
                                composerD.I(objO3);
                            } else {
                                objO3 = new Function0() { // from class: uu.b
                                    public final Object invoke() {
                                        return e.i(z8, aVar2, function2);
                                    }
                                };
                                composerD.I(objO3);
                            }
                            final String str119 = str4;
                            final z2 z2Var118 = z2Var3;
                            modifier3 = modifier4;
                            b0.g((Function0) objO3, modifierO115, z6, mVar115, (y) null, gVarA115, tVarA115, wVarH115, r2Var118, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return e.j(z2Var118, objectRef, str119, j119, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            r2Var3 = r2Var118;
                            function1 = function2;
                            map4 = mapEmptyMap;
                            map5 = mapEmptyMap3;
                            str3 = str119;
                            j3 = j119;
                            z5 = z8;
                            z4 = z6;
                            map6 = mapEmptyMap2;
                            z2Var2 = z2Var3;
                        } else {
                            composerD.r();
                            z4 = z;
                            map4 = map;
                            map5 = map3;
                            modifier3 = modifier2;
                            r2Var3 = r2Var2;
                            str3 = str2;
                            j3 = j2;
                            function1 = function0;
                            map6 = map2;
                            z5 = z2;
                            z2Var2 = z2Var;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            final Modifier modifier119 = modifier3;
                            d3VarF.a(new Function2() { // from class: uu.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return e.k(modifier119, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 805306368;
                    i19 = i3 & Barcode.UPC_E;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerD.changed(z2Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (composerD.g(z3, i4 & 1)) {
                        composerD.S();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        composerD.J();
                        r2 r2Var119 = r2VarC;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objO2 = composerD.O();
                        aVar = Composer.a;
                        if (objO2 == aVar.a()) {
                            objO2 = l.a();
                            composerD.I(objO2);
                        }
                        m mVar116 = (m) objO2;
                        n3VarA = p.a(mVar116, composerD, 6);
                        n3VarA2 = e0.i.a(mVar116, composerD, 6);
                        i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        aVar2 = (l2.a) composerD.p(g1.j());
                        if (g(n3VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(n3VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        x xVar116 = x.a;
                        if (i0Var != null) {
                            jC = i0Var.z();
                        } else {
                            jC = k3.a.c();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            j4 = i0Var4.z();
                        } else {
                            j4 = i0.b.j();
                        }
                        w wVarH116 = xVar116.h(jC, j4, 0L, composerD, x.l << 9, 4);
                        float fH116 = u3.h.h(2);
                        if (i0Var3 != null) {
                            jC2 = i0Var3.z();
                        } else {
                            jC2 = k3.a.c();
                        }
                        final long j1110 = jA;
                        t tVarA116 = u.a(fH116, jC2);
                        n0.g gVarA116 = n0.h.a(50);
                        float f116 = 0;
                        Modifier modifierO116 = o2.o(modifier4, u3.h.h(f116), u3.h.h(f116));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zR116 = z9 | composerD.R(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zR116 | z10;
                        objO3 = composerD.O();
                        if (z11) {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        }
                        final String str1110 = str4;
                        final z2 z2Var119 = z2Var3;
                        modifier3 = modifier4;
                        b0.g((Function0) objO3, modifierO116, z6, mVar116, (y) null, gVarA116, tVarA116, wVarH116, r2Var119, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return e.j(z2Var119, objectRef, str1110, j1110, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        r2Var3 = r2Var119;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str1110;
                        j3 = j1110;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        z2Var2 = z2Var3;
                    } else {
                        composerD.r();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        modifier3 = modifier2;
                        r2Var3 = r2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        z2Var2 = z2Var;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier1110 = modifier3;
                        d3VarF.a(new Function2() { // from class: uu.d
                            public final Object invoke(Object obj, Object obj2) {
                                return e.k(modifier1110, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 100663296;
                i17 = i3 & Barcode.UPC_A;
                if (i17 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerD.w(z2)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i4 |= i18;
                    }
                    i19 = i3 & Barcode.UPC_E;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerD.changed(z2Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (composerD.g(z3, i4 & 1)) {
                        composerD.S();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        composerD.J();
                        r2 r2Var1110 = r2VarC;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objO2 = composerD.O();
                        aVar = Composer.a;
                        if (objO2 == aVar.a()) {
                            objO2 = l.a();
                            composerD.I(objO2);
                        }
                        m mVar117 = (m) objO2;
                        n3VarA = p.a(mVar117, composerD, 6);
                        n3VarA2 = e0.i.a(mVar117, composerD, 6);
                        i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        aVar2 = (l2.a) composerD.p(g1.j());
                        if (g(n3VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(n3VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        x xVar117 = x.a;
                        if (i0Var != null) {
                            jC = i0Var.z();
                        } else {
                            jC = k3.a.c();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            j4 = i0Var4.z();
                        } else {
                            j4 = i0.b.j();
                        }
                        w wVarH117 = xVar117.h(jC, j4, 0L, composerD, x.l << 9, 4);
                        float fH117 = u3.h.h(2);
                        if (i0Var3 != null) {
                            jC2 = i0Var3.z();
                        } else {
                            jC2 = k3.a.c();
                        }
                        final long j1111 = jA;
                        t tVarA117 = u.a(fH117, jC2);
                        n0.g gVarA117 = n0.h.a(50);
                        float f117 = 0;
                        Modifier modifierO117 = o2.o(modifier4, u3.h.h(f117), u3.h.h(f117));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zR117 = z9 | composerD.R(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zR117 | z10;
                        objO3 = composerD.O();
                        if (z11) {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        }
                        final String str1111 = str4;
                        final z2 z2Var1110 = z2Var3;
                        modifier3 = modifier4;
                        b0.g((Function0) objO3, modifierO117, z6, mVar117, (y) null, gVarA117, tVarA117, wVarH117, r2Var1110, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return e.j(z2Var1110, objectRef, str1111, j1111, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        r2Var3 = r2Var1110;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str1111;
                        j3 = j1111;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        z2Var2 = z2Var3;
                    } else {
                        composerD.r();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        modifier3 = modifier2;
                        r2Var3 = r2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        z2Var2 = z2Var;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier1111 = modifier3;
                        d3VarF.a(new Function2() { // from class: uu.d
                            public final Object invoke(Object obj, Object obj2) {
                                return e.k(modifier1111, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                i19 = i3 & Barcode.UPC_E;
                if (i19 != 0) {
                    i20 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerD.changed(z2Var)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i2 | i21;
                } else {
                    i20 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (composerD.g(z3, i4 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0) {
                        if (i24 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i3 & 2) != 0) {
                            r2VarC = x.a.c();
                            i4 &= -113;
                        } else {
                            r2VarC = r2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: uu.a
                                    public final Object invoke() {
                                        return e.f();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function0) objO;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            z2Var3 = null;
                        } else {
                            z2Var3 = z2Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    } else {
                        if (i24 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i3 & 2) != 0) {
                            r2VarC = x.a.c();
                            i4 &= -113;
                        } else {
                            r2VarC = r2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: uu.a
                                    public final Object invoke() {
                                        return e.f();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function0) objO;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            z2Var3 = null;
                        } else {
                            z2Var3 = z2Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    }
                    composerD.J();
                    r2 r2Var1111 = r2VarC;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                    }
                    objO2 = composerD.O();
                    aVar = Composer.a;
                    if (objO2 == aVar.a()) {
                        objO2 = l.a();
                        composerD.I(objO2);
                    }
                    m mVar118 = (m) objO2;
                    n3VarA = p.a(mVar118, composerD, 6);
                    n3VarA2 = e0.i.a(mVar118, composerD, 6);
                    i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    objectRef = new Ref.ObjectRef();
                    i23 = i22;
                    objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    aVar2 = (l2.a) composerD.p(g1.j());
                    if (g(n3VarA)) {
                        i0Var = mapEmptyMap.get("active");
                        objectRef.element = mapEmptyMap3.get("active");
                        i0Var2 = mapEmptyMap2.get("active");
                    } else if (!z6) {
                        i0Var = mapEmptyMap.get("disabled");
                        objectRef.element = mapEmptyMap3.get("disabled");
                        i0Var2 = mapEmptyMap2.get("disabled");
                    } else if (h(n3VarA2)) {
                        i0Var = mapEmptyMap.get("hover");
                        objectRef.element = mapEmptyMap3.get("hover");
                        i0Var2 = mapEmptyMap2.get("hover");
                    }
                    x xVar118 = x.a;
                    if (i0Var != null) {
                        jC = i0Var.z();
                    } else {
                        jC = k3.a.c();
                    }
                    i0Var3 = i0Var2;
                    i0Var4 = (i0) objectRef.element;
                    if (i0Var4 != null) {
                        j4 = i0Var4.z();
                    } else {
                        j4 = i0.b.j();
                    }
                    w wVarH118 = xVar118.h(jC, j4, 0L, composerD, x.l << 9, 4);
                    float fH118 = u3.h.h(2);
                    if (i0Var3 != null) {
                        jC2 = i0Var3.z();
                    } else {
                        jC2 = k3.a.c();
                    }
                    final long j1112 = jA;
                    t tVarA118 = u.a(fH118, jC2);
                    n0.g gVarA118 = n0.h.a(50);
                    float f118 = 0;
                    Modifier modifierO118 = o2.o(modifier4, u3.h.h(f118), u3.h.h(f118));
                    if ((i23 & 1879048192) == 536870912) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean zR118 = z9 | composerD.R(aVar2);
                    if ((i23 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zR118 | z10;
                    objO3 = composerD.O();
                    if (z11) {
                        objO3 = new Function0() { // from class: uu.b
                            public final Object invoke() {
                                return e.i(z8, aVar2, function2);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function0() { // from class: uu.b
                            public final Object invoke() {
                                return e.i(z8, aVar2, function2);
                            }
                        };
                        composerD.I(objO3);
                    }
                    final String str1112 = str4;
                    final z2 z2Var1111 = z2Var3;
                    modifier3 = modifier4;
                    b0.g((Function0) objO3, modifierO118, z6, mVar118, (y) null, gVarA118, tVarA118, wVarH118, r2Var1111, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return e.j(z2Var1111, objectRef, str1112, j1112, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    r2Var3 = r2Var1111;
                    function1 = function2;
                    map4 = mapEmptyMap;
                    map5 = mapEmptyMap3;
                    str3 = str1112;
                    j3 = j1112;
                    z5 = z8;
                    z4 = z6;
                    map6 = mapEmptyMap2;
                    z2Var2 = z2Var3;
                } else {
                    composerD.r();
                    z4 = z;
                    map4 = map;
                    map5 = map3;
                    modifier3 = modifier2;
                    r2Var3 = r2Var2;
                    str3 = str2;
                    j3 = j2;
                    function1 = function0;
                    map6 = map2;
                    z5 = z2;
                    z2Var2 = z2Var;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier1112 = modifier3;
                    d3VarF.a(new Function2() { // from class: uu.d
                        public final Object invoke(Object obj, Object obj2) {
                            return e.k(modifier1112, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 12582912;
            i15 = i3 & 256;
            if (i15 != 0) {
                if ((i & 100663296) == 0) {
                    if (composerD.R(map3)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i4 |= i16;
                }
                i17 = i3 & Barcode.UPC_A;
                if (i17 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerD.w(z2)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i4 |= i18;
                    }
                    i19 = i3 & Barcode.UPC_E;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerD.changed(z2Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (composerD.g(z3, i4 & 1)) {
                        composerD.S();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        composerD.J();
                        r2 r2Var1112 = r2VarC;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objO2 = composerD.O();
                        aVar = Composer.a;
                        if (objO2 == aVar.a()) {
                            objO2 = l.a();
                            composerD.I(objO2);
                        }
                        m mVar119 = (m) objO2;
                        n3VarA = p.a(mVar119, composerD, 6);
                        n3VarA2 = e0.i.a(mVar119, composerD, 6);
                        i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        aVar2 = (l2.a) composerD.p(g1.j());
                        if (g(n3VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(n3VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        x xVar119 = x.a;
                        if (i0Var != null) {
                            jC = i0Var.z();
                        } else {
                            jC = k3.a.c();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            j4 = i0Var4.z();
                        } else {
                            j4 = i0.b.j();
                        }
                        w wVarH119 = xVar119.h(jC, j4, 0L, composerD, x.l << 9, 4);
                        float fH119 = u3.h.h(2);
                        if (i0Var3 != null) {
                            jC2 = i0Var3.z();
                        } else {
                            jC2 = k3.a.c();
                        }
                        final long j1113 = jA;
                        t tVarA119 = u.a(fH119, jC2);
                        n0.g gVarA119 = n0.h.a(50);
                        float f119 = 0;
                        Modifier modifierO119 = o2.o(modifier4, u3.h.h(f119), u3.h.h(f119));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zR119 = z9 | composerD.R(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zR119 | z10;
                        objO3 = composerD.O();
                        if (z11) {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        }
                        final String str1113 = str4;
                        final z2 z2Var1112 = z2Var3;
                        modifier3 = modifier4;
                        b0.g((Function0) objO3, modifierO119, z6, mVar119, (y) null, gVarA119, tVarA119, wVarH119, r2Var1112, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return e.j(z2Var1112, objectRef, str1113, j1113, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        r2Var3 = r2Var1112;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str1113;
                        j3 = j1113;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        z2Var2 = z2Var3;
                    } else {
                        composerD.r();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        modifier3 = modifier2;
                        r2Var3 = r2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        z2Var2 = z2Var;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier1113 = modifier3;
                        d3VarF.a(new Function2() { // from class: uu.d
                            public final Object invoke(Object obj, Object obj2) {
                                return e.k(modifier1113, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                i19 = i3 & Barcode.UPC_E;
                if (i19 != 0) {
                    i20 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerD.changed(z2Var)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i2 | i21;
                } else {
                    i20 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (composerD.g(z3, i4 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0) {
                        if (i24 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i3 & 2) != 0) {
                            r2VarC = x.a.c();
                            i4 &= -113;
                        } else {
                            r2VarC = r2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: uu.a
                                    public final Object invoke() {
                                        return e.f();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function0) objO;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            z2Var3 = null;
                        } else {
                            z2Var3 = z2Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    } else {
                        if (i24 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i3 & 2) != 0) {
                            r2VarC = x.a.c();
                            i4 &= -113;
                        } else {
                            r2VarC = r2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: uu.a
                                    public final Object invoke() {
                                        return e.f();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function0) objO;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            z2Var3 = null;
                        } else {
                            z2Var3 = z2Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    }
                    composerD.J();
                    r2 r2Var1113 = r2VarC;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                    }
                    objO2 = composerD.O();
                    aVar = Composer.a;
                    if (objO2 == aVar.a()) {
                        objO2 = l.a();
                        composerD.I(objO2);
                    }
                    m mVar1110 = (m) objO2;
                    n3VarA = p.a(mVar1110, composerD, 6);
                    n3VarA2 = e0.i.a(mVar1110, composerD, 6);
                    i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    objectRef = new Ref.ObjectRef();
                    i23 = i22;
                    objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    aVar2 = (l2.a) composerD.p(g1.j());
                    if (g(n3VarA)) {
                        i0Var = mapEmptyMap.get("active");
                        objectRef.element = mapEmptyMap3.get("active");
                        i0Var2 = mapEmptyMap2.get("active");
                    } else if (!z6) {
                        i0Var = mapEmptyMap.get("disabled");
                        objectRef.element = mapEmptyMap3.get("disabled");
                        i0Var2 = mapEmptyMap2.get("disabled");
                    } else if (h(n3VarA2)) {
                        i0Var = mapEmptyMap.get("hover");
                        objectRef.element = mapEmptyMap3.get("hover");
                        i0Var2 = mapEmptyMap2.get("hover");
                    }
                    x xVar1110 = x.a;
                    if (i0Var != null) {
                        jC = i0Var.z();
                    } else {
                        jC = k3.a.c();
                    }
                    i0Var3 = i0Var2;
                    i0Var4 = (i0) objectRef.element;
                    if (i0Var4 != null) {
                        j4 = i0Var4.z();
                    } else {
                        j4 = i0.b.j();
                    }
                    w wVarH1110 = xVar1110.h(jC, j4, 0L, composerD, x.l << 9, 4);
                    float fH1110 = u3.h.h(2);
                    if (i0Var3 != null) {
                        jC2 = i0Var3.z();
                    } else {
                        jC2 = k3.a.c();
                    }
                    final long j1114 = jA;
                    t tVarA1110 = u.a(fH1110, jC2);
                    n0.g gVarA1110 = n0.h.a(50);
                    float f1110 = 0;
                    Modifier modifierO1110 = o2.o(modifier4, u3.h.h(f1110), u3.h.h(f1110));
                    if ((i23 & 1879048192) == 536870912) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean zR1110 = z9 | composerD.R(aVar2);
                    if ((i23 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zR1110 | z10;
                    objO3 = composerD.O();
                    if (z11) {
                        objO3 = new Function0() { // from class: uu.b
                            public final Object invoke() {
                                return e.i(z8, aVar2, function2);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function0() { // from class: uu.b
                            public final Object invoke() {
                                return e.i(z8, aVar2, function2);
                            }
                        };
                        composerD.I(objO3);
                    }
                    final String str1114 = str4;
                    final z2 z2Var1113 = z2Var3;
                    modifier3 = modifier4;
                    b0.g((Function0) objO3, modifierO1110, z6, mVar1110, (y) null, gVarA1110, tVarA1110, wVarH1110, r2Var1113, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return e.j(z2Var1113, objectRef, str1114, j1114, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    r2Var3 = r2Var1113;
                    function1 = function2;
                    map4 = mapEmptyMap;
                    map5 = mapEmptyMap3;
                    str3 = str1114;
                    j3 = j1114;
                    z5 = z8;
                    z4 = z6;
                    map6 = mapEmptyMap2;
                    z2Var2 = z2Var3;
                } else {
                    composerD.r();
                    z4 = z;
                    map4 = map;
                    map5 = map3;
                    modifier3 = modifier2;
                    r2Var3 = r2Var2;
                    str3 = str2;
                    j3 = j2;
                    function1 = function0;
                    map6 = map2;
                    z5 = z2;
                    z2Var2 = z2Var;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier1114 = modifier3;
                    d3VarF.a(new Function2() { // from class: uu.d
                        public final Object invoke(Object obj, Object obj2) {
                            return e.k(modifier1114, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 100663296;
            i17 = i3 & Barcode.UPC_A;
            if (i17 != 0) {
                if ((i & 805306368) == 0) {
                    if (composerD.w(z2)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i4 |= i18;
                }
                i19 = i3 & Barcode.UPC_E;
                if (i19 != 0) {
                    i20 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerD.changed(z2Var)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i2 | i21;
                } else {
                    i20 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (composerD.g(z3, i4 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0) {
                        if (i24 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i3 & 2) != 0) {
                            r2VarC = x.a.c();
                            i4 &= -113;
                        } else {
                            r2VarC = r2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: uu.a
                                    public final Object invoke() {
                                        return e.f();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function0) objO;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            z2Var3 = null;
                        } else {
                            z2Var3 = z2Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    } else {
                        if (i24 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i3 & 2) != 0) {
                            r2VarC = x.a.c();
                            i4 &= -113;
                        } else {
                            r2VarC = r2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: uu.a
                                    public final Object invoke() {
                                        return e.f();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function0) objO;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            z2Var3 = null;
                        } else {
                            z2Var3 = z2Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    }
                    composerD.J();
                    r2 r2Var1114 = r2VarC;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                    }
                    objO2 = composerD.O();
                    aVar = Composer.a;
                    if (objO2 == aVar.a()) {
                        objO2 = l.a();
                        composerD.I(objO2);
                    }
                    m mVar1111 = (m) objO2;
                    n3VarA = p.a(mVar1111, composerD, 6);
                    n3VarA2 = e0.i.a(mVar1111, composerD, 6);
                    i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    objectRef = new Ref.ObjectRef();
                    i23 = i22;
                    objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    aVar2 = (l2.a) composerD.p(g1.j());
                    if (g(n3VarA)) {
                        i0Var = mapEmptyMap.get("active");
                        objectRef.element = mapEmptyMap3.get("active");
                        i0Var2 = mapEmptyMap2.get("active");
                    } else if (!z6) {
                        i0Var = mapEmptyMap.get("disabled");
                        objectRef.element = mapEmptyMap3.get("disabled");
                        i0Var2 = mapEmptyMap2.get("disabled");
                    } else if (h(n3VarA2)) {
                        i0Var = mapEmptyMap.get("hover");
                        objectRef.element = mapEmptyMap3.get("hover");
                        i0Var2 = mapEmptyMap2.get("hover");
                    }
                    x xVar1111 = x.a;
                    if (i0Var != null) {
                        jC = i0Var.z();
                    } else {
                        jC = k3.a.c();
                    }
                    i0Var3 = i0Var2;
                    i0Var4 = (i0) objectRef.element;
                    if (i0Var4 != null) {
                        j4 = i0Var4.z();
                    } else {
                        j4 = i0.b.j();
                    }
                    w wVarH1111 = xVar1111.h(jC, j4, 0L, composerD, x.l << 9, 4);
                    float fH1111 = u3.h.h(2);
                    if (i0Var3 != null) {
                        jC2 = i0Var3.z();
                    } else {
                        jC2 = k3.a.c();
                    }
                    final long j1115 = jA;
                    t tVarA1111 = u.a(fH1111, jC2);
                    n0.g gVarA1111 = n0.h.a(50);
                    float f1111 = 0;
                    Modifier modifierO1111 = o2.o(modifier4, u3.h.h(f1111), u3.h.h(f1111));
                    if ((i23 & 1879048192) == 536870912) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean zR1111 = z9 | composerD.R(aVar2);
                    if ((i23 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zR1111 | z10;
                    objO3 = composerD.O();
                    if (z11) {
                        objO3 = new Function0() { // from class: uu.b
                            public final Object invoke() {
                                return e.i(z8, aVar2, function2);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function0() { // from class: uu.b
                            public final Object invoke() {
                                return e.i(z8, aVar2, function2);
                            }
                        };
                        composerD.I(objO3);
                    }
                    final String str1115 = str4;
                    final z2 z2Var1114 = z2Var3;
                    modifier3 = modifier4;
                    b0.g((Function0) objO3, modifierO1111, z6, mVar1111, (y) null, gVarA1111, tVarA1111, wVarH1111, r2Var1114, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return e.j(z2Var1114, objectRef, str1115, j1115, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    r2Var3 = r2Var1114;
                    function1 = function2;
                    map4 = mapEmptyMap;
                    map5 = mapEmptyMap3;
                    str3 = str1115;
                    j3 = j1115;
                    z5 = z8;
                    z4 = z6;
                    map6 = mapEmptyMap2;
                    z2Var2 = z2Var3;
                } else {
                    composerD.r();
                    z4 = z;
                    map4 = map;
                    map5 = map3;
                    modifier3 = modifier2;
                    r2Var3 = r2Var2;
                    str3 = str2;
                    j3 = j2;
                    function1 = function0;
                    map6 = map2;
                    z5 = z2;
                    z2Var2 = z2Var;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier1115 = modifier3;
                    d3VarF.a(new Function2() { // from class: uu.d
                        public final Object invoke(Object obj, Object obj2) {
                            return e.k(modifier1115, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 805306368;
            i19 = i3 & Barcode.UPC_E;
            if (i19 != 0) {
                i20 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerD.changed(z2Var)) {
                    i21 = 4;
                } else {
                    i21 = 2;
                }
                i20 = i2 | i21;
            } else {
                i20 = i2;
            }
            if ((i4 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (composerD.g(z3, i4 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i24 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i3 & 2) != 0) {
                        r2VarC = x.a.c();
                        i4 &= -113;
                    } else {
                        r2VarC = r2Var2;
                    }
                    if (i26 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i5 != 0) {
                        jA = v.b.a();
                    } else {
                        jA = j2;
                    }
                    if (i7 != 0) {
                        z6 = true;
                    } else {
                        z6 = z;
                    }
                    if (i9 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function0() { // from class: uu.a
                                public final Object invoke() {
                                    return e.f();
                                }
                            };
                            composerD.I(objO);
                        }
                        function2 = (Function0) objO;
                    } else {
                        function2 = function0;
                    }
                    if (i11 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i13 != 0) {
                        mapEmptyMap2 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap2 = map2;
                    }
                    if (i15 != 0) {
                        mapEmptyMap3 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap3 = map3;
                    }
                    if (i17 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    if (i19 != 0) {
                        z2Var3 = null;
                    } else {
                        z2Var3 = z2Var;
                    }
                    i22 = i4;
                    z8 = z7;
                } else {
                    if (i24 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i3 & 2) != 0) {
                        r2VarC = x.a.c();
                        i4 &= -113;
                    } else {
                        r2VarC = r2Var2;
                    }
                    if (i26 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i5 != 0) {
                        jA = v.b.a();
                    } else {
                        jA = j2;
                    }
                    if (i7 != 0) {
                        z6 = true;
                    } else {
                        z6 = z;
                    }
                    if (i9 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function0() { // from class: uu.a
                                public final Object invoke() {
                                    return e.f();
                                }
                            };
                            composerD.I(objO);
                        }
                        function2 = (Function0) objO;
                    } else {
                        function2 = function0;
                    }
                    if (i11 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i13 != 0) {
                        mapEmptyMap2 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap2 = map2;
                    }
                    if (i15 != 0) {
                        mapEmptyMap3 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap3 = map3;
                    }
                    if (i17 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    if (i19 != 0) {
                        z2Var3 = null;
                    } else {
                        z2Var3 = z2Var;
                    }
                    i22 = i4;
                    z8 = z7;
                }
                composerD.J();
                r2 r2Var1115 = r2VarC;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                }
                objO2 = composerD.O();
                aVar = Composer.a;
                if (objO2 == aVar.a()) {
                    objO2 = l.a();
                    composerD.I(objO2);
                }
                m mVar1112 = (m) objO2;
                n3VarA = p.a(mVar1112, composerD, 6);
                n3VarA2 = e0.i.a(mVar1112, composerD, 6);
                i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                objectRef = new Ref.ObjectRef();
                i23 = i22;
                objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                aVar2 = (l2.a) composerD.p(g1.j());
                if (g(n3VarA)) {
                    i0Var = mapEmptyMap.get("active");
                    objectRef.element = mapEmptyMap3.get("active");
                    i0Var2 = mapEmptyMap2.get("active");
                } else if (!z6) {
                    i0Var = mapEmptyMap.get("disabled");
                    objectRef.element = mapEmptyMap3.get("disabled");
                    i0Var2 = mapEmptyMap2.get("disabled");
                } else if (h(n3VarA2)) {
                    i0Var = mapEmptyMap.get("hover");
                    objectRef.element = mapEmptyMap3.get("hover");
                    i0Var2 = mapEmptyMap2.get("hover");
                }
                x xVar1112 = x.a;
                if (i0Var != null) {
                    jC = i0Var.z();
                } else {
                    jC = k3.a.c();
                }
                i0Var3 = i0Var2;
                i0Var4 = (i0) objectRef.element;
                if (i0Var4 != null) {
                    j4 = i0Var4.z();
                } else {
                    j4 = i0.b.j();
                }
                w wVarH1112 = xVar1112.h(jC, j4, 0L, composerD, x.l << 9, 4);
                float fH1112 = u3.h.h(2);
                if (i0Var3 != null) {
                    jC2 = i0Var3.z();
                } else {
                    jC2 = k3.a.c();
                }
                final long j1116 = jA;
                t tVarA1112 = u.a(fH1112, jC2);
                n0.g gVarA1112 = n0.h.a(50);
                float f1112 = 0;
                Modifier modifierO1112 = o2.o(modifier4, u3.h.h(f1112), u3.h.h(f1112));
                if ((i23 & 1879048192) == 536870912) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean zR1112 = z9 | composerD.R(aVar2);
                if ((i23 & 458752) == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = zR1112 | z10;
                objO3 = composerD.O();
                if (z11) {
                    objO3 = new Function0() { // from class: uu.b
                        public final Object invoke() {
                            return e.i(z8, aVar2, function2);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function0() { // from class: uu.b
                        public final Object invoke() {
                            return e.i(z8, aVar2, function2);
                        }
                    };
                    composerD.I(objO3);
                }
                final String str1116 = str4;
                final z2 z2Var1115 = z2Var3;
                modifier3 = modifier4;
                b0.g((Function0) objO3, modifierO1112, z6, mVar1112, (y) null, gVarA1112, tVarA1112, wVarH1112, r2Var1115, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return e.j(z2Var1115, objectRef, str1116, j1116, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                r2Var3 = r2Var1115;
                function1 = function2;
                map4 = mapEmptyMap;
                map5 = mapEmptyMap3;
                str3 = str1116;
                j3 = j1116;
                z5 = z8;
                z4 = z6;
                map6 = mapEmptyMap2;
                z2Var2 = z2Var3;
            } else {
                composerD.r();
                z4 = z;
                map4 = map;
                map5 = map3;
                modifier3 = modifier2;
                r2Var3 = r2Var2;
                str3 = str2;
                j3 = j2;
                function1 = function0;
                map6 = map2;
                z5 = z2;
                z2Var2 = z2Var;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier1116 = modifier3;
                d3VarF.a(new Function2() { // from class: uu.d
                    public final Object invoke(Object obj, Object obj2) {
                        return e.k(modifier1116, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 384;
        str2 = str;
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i & 3072) == 0) {
                j2 = j;
                if (composerD.A(j2)) {
                    i6 = Barcode.PDF417;
                } else {
                    i6 = Barcode.UPC_E;
                }
                i4 |= i6;
            }
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i & 24576) == 0) {
                    if (composerD.w(z)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 32;
                if (i9 != 0) {
                    i4 |= 196608;
                } else if ((i & 196608) == 0) {
                    if (composerD.R(function0)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i4 |= i10;
                }
                i11 = i3 & 64;
                if (i11 != 0) {
                    i4 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (composerD.R(map)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i4 |= i12;
                }
                i13 = i3 & Barcode.ITF;
                if (i13 != 0) {
                    if ((i & 12582912) == 0) {
                        if (composerD.R(map2)) {
                            i14 = 8388608;
                        } else {
                            i14 = 4194304;
                        }
                        i4 |= i14;
                    }
                    i15 = i3 & 256;
                    if (i15 != 0) {
                        if ((i & 100663296) == 0) {
                            if (composerD.R(map3)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i4 |= i16;
                        }
                        i17 = i3 & Barcode.UPC_A;
                        if (i17 != 0) {
                            if ((i & 805306368) == 0) {
                                if (composerD.w(z2)) {
                                    i18 = 536870912;
                                } else {
                                    i18 = 268435456;
                                }
                                i4 |= i18;
                            }
                            i19 = i3 & Barcode.UPC_E;
                            if (i19 != 0) {
                                i20 = i2 | 6;
                            } else if ((i2 & 6) == 0) {
                                if (composerD.changed(z2Var)) {
                                    i21 = 4;
                                } else {
                                    i21 = 2;
                                }
                                i20 = i2 | i21;
                            } else {
                                i20 = i2;
                            }
                            if ((i4 & 306783379) == 306783378) {
                                z3 = true;
                            } else {
                                z3 = true;
                            }
                            if (composerD.g(z3, i4 & 1)) {
                                composerD.S();
                                if ((i & 1) != 0) {
                                    if (i24 != 0) {
                                        modifier4 = Modifier.a;
                                    } else {
                                        modifier4 = modifier2;
                                    }
                                    if ((i3 & 2) != 0) {
                                        r2VarC = x.a.c();
                                        i4 &= -113;
                                    } else {
                                        r2VarC = r2Var2;
                                    }
                                    if (i26 != 0) {
                                        str4 = "";
                                    } else {
                                        str4 = str2;
                                    }
                                    if (i5 != 0) {
                                        jA = v.b.a();
                                    } else {
                                        jA = j2;
                                    }
                                    if (i7 != 0) {
                                        z6 = true;
                                    } else {
                                        z6 = z;
                                    }
                                    if (i9 != 0) {
                                        objO = composerD.O();
                                        if (objO == Composer.a.a()) {
                                            objO = new Function0() { // from class: uu.a
                                                public final Object invoke() {
                                                    return e.f();
                                                }
                                            };
                                            composerD.I(objO);
                                        }
                                        function2 = (Function0) objO;
                                    } else {
                                        function2 = function0;
                                    }
                                    if (i11 != 0) {
                                        mapEmptyMap = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap = map;
                                    }
                                    if (i13 != 0) {
                                        mapEmptyMap2 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap2 = map2;
                                    }
                                    if (i15 != 0) {
                                        mapEmptyMap3 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap3 = map3;
                                    }
                                    if (i17 != 0) {
                                        z7 = false;
                                    } else {
                                        z7 = z2;
                                    }
                                    if (i19 != 0) {
                                        z2Var3 = null;
                                    } else {
                                        z2Var3 = z2Var;
                                    }
                                    i22 = i4;
                                    z8 = z7;
                                } else {
                                    if (i24 != 0) {
                                        modifier4 = Modifier.a;
                                    } else {
                                        modifier4 = modifier2;
                                    }
                                    if ((i3 & 2) != 0) {
                                        r2VarC = x.a.c();
                                        i4 &= -113;
                                    } else {
                                        r2VarC = r2Var2;
                                    }
                                    if (i26 != 0) {
                                        str4 = "";
                                    } else {
                                        str4 = str2;
                                    }
                                    if (i5 != 0) {
                                        jA = v.b.a();
                                    } else {
                                        jA = j2;
                                    }
                                    if (i7 != 0) {
                                        z6 = true;
                                    } else {
                                        z6 = z;
                                    }
                                    if (i9 != 0) {
                                        objO = composerD.O();
                                        if (objO == Composer.a.a()) {
                                            objO = new Function0() { // from class: uu.a
                                                public final Object invoke() {
                                                    return e.f();
                                                }
                                            };
                                            composerD.I(objO);
                                        }
                                        function2 = (Function0) objO;
                                    } else {
                                        function2 = function0;
                                    }
                                    if (i11 != 0) {
                                        mapEmptyMap = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap = map;
                                    }
                                    if (i13 != 0) {
                                        mapEmptyMap2 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap2 = map2;
                                    }
                                    if (i15 != 0) {
                                        mapEmptyMap3 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap3 = map3;
                                    }
                                    if (i17 != 0) {
                                        z7 = false;
                                    } else {
                                        z7 = z2;
                                    }
                                    if (i19 != 0) {
                                        z2Var3 = null;
                                    } else {
                                        z2Var3 = z2Var;
                                    }
                                    i22 = i4;
                                    z8 = z7;
                                }
                                composerD.J();
                                r2 r2Var1116 = r2VarC;
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                                }
                                objO2 = composerD.O();
                                aVar = Composer.a;
                                if (objO2 == aVar.a()) {
                                    objO2 = l.a();
                                    composerD.I(objO2);
                                }
                                m mVar1113 = (m) objO2;
                                n3VarA = p.a(mVar1113, composerD, 6);
                                n3VarA2 = e0.i.a(mVar1113, composerD, 6);
                                i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                                objectRef = new Ref.ObjectRef();
                                i23 = i22;
                                objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                                i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                                aVar2 = (l2.a) composerD.p(g1.j());
                                if (g(n3VarA)) {
                                    i0Var = mapEmptyMap.get("active");
                                    objectRef.element = mapEmptyMap3.get("active");
                                    i0Var2 = mapEmptyMap2.get("active");
                                } else if (!z6) {
                                    i0Var = mapEmptyMap.get("disabled");
                                    objectRef.element = mapEmptyMap3.get("disabled");
                                    i0Var2 = mapEmptyMap2.get("disabled");
                                } else if (h(n3VarA2)) {
                                    i0Var = mapEmptyMap.get("hover");
                                    objectRef.element = mapEmptyMap3.get("hover");
                                    i0Var2 = mapEmptyMap2.get("hover");
                                }
                                x xVar1113 = x.a;
                                if (i0Var != null) {
                                    jC = i0Var.z();
                                } else {
                                    jC = k3.a.c();
                                }
                                i0Var3 = i0Var2;
                                i0Var4 = (i0) objectRef.element;
                                if (i0Var4 != null) {
                                    j4 = i0Var4.z();
                                } else {
                                    j4 = i0.b.j();
                                }
                                w wVarH1113 = xVar1113.h(jC, j4, 0L, composerD, x.l << 9, 4);
                                float fH1113 = u3.h.h(2);
                                if (i0Var3 != null) {
                                    jC2 = i0Var3.z();
                                } else {
                                    jC2 = k3.a.c();
                                }
                                final long j1117 = jA;
                                t tVarA1113 = u.a(fH1113, jC2);
                                n0.g gVarA1113 = n0.h.a(50);
                                float f1113 = 0;
                                Modifier modifierO1113 = o2.o(modifier4, u3.h.h(f1113), u3.h.h(f1113));
                                if ((i23 & 1879048192) == 536870912) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                boolean zR1113 = z9 | composerD.R(aVar2);
                                if ((i23 & 458752) == 131072) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                z11 = zR1113 | z10;
                                objO3 = composerD.O();
                                if (z11) {
                                    objO3 = new Function0() { // from class: uu.b
                                        public final Object invoke() {
                                            return e.i(z8, aVar2, function2);
                                        }
                                    };
                                    composerD.I(objO3);
                                } else {
                                    objO3 = new Function0() { // from class: uu.b
                                        public final Object invoke() {
                                            return e.i(z8, aVar2, function2);
                                        }
                                    };
                                    composerD.I(objO3);
                                }
                                final String str1117 = str4;
                                final z2 z2Var1116 = z2Var3;
                                modifier3 = modifier4;
                                b0.g((Function0) objO3, modifierO1113, z6, mVar1113, (y) null, gVarA1113, tVarA1113, wVarH1113, r2Var1116, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return e.j(z2Var1116, objectRef, str1117, j1117, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                    }
                                }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.X();
                                }
                                r2Var3 = r2Var1116;
                                function1 = function2;
                                map4 = mapEmptyMap;
                                map5 = mapEmptyMap3;
                                str3 = str1117;
                                j3 = j1117;
                                z5 = z8;
                                z4 = z6;
                                map6 = mapEmptyMap2;
                                z2Var2 = z2Var3;
                            } else {
                                composerD.r();
                                z4 = z;
                                map4 = map;
                                map5 = map3;
                                modifier3 = modifier2;
                                r2Var3 = r2Var2;
                                str3 = str2;
                                j3 = j2;
                                function1 = function0;
                                map6 = map2;
                                z5 = z2;
                                z2Var2 = z2Var;
                            }
                            d3VarF = composerD.F();
                            if (d3VarF != null) {
                                final Modifier modifier1117 = modifier3;
                                d3VarF.a(new Function2() { // from class: uu.d
                                    public final Object invoke(Object obj, Object obj2) {
                                        return e.k(modifier1117, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i4 |= 805306368;
                        i19 = i3 & Barcode.UPC_E;
                        if (i19 != 0) {
                            i20 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (composerD.changed(z2Var)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i2 | i21;
                        } else {
                            i20 = i2;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (composerD.g(z3, i4 & 1)) {
                            composerD.S();
                            if ((i & 1) != 0) {
                                if (i24 != 0) {
                                    modifier4 = Modifier.a;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i3 & 2) != 0) {
                                    r2VarC = x.a.c();
                                    i4 &= -113;
                                } else {
                                    r2VarC = r2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.a.a()) {
                                        objO = new Function0() { // from class: uu.a
                                            public final Object invoke() {
                                                return e.f();
                                            }
                                        };
                                        composerD.I(objO);
                                    }
                                    function2 = (Function0) objO;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    z2Var3 = null;
                                } else {
                                    z2Var3 = z2Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            } else {
                                if (i24 != 0) {
                                    modifier4 = Modifier.a;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i3 & 2) != 0) {
                                    r2VarC = x.a.c();
                                    i4 &= -113;
                                } else {
                                    r2VarC = r2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.a.a()) {
                                        objO = new Function0() { // from class: uu.a
                                            public final Object invoke() {
                                                return e.f();
                                            }
                                        };
                                        composerD.I(objO);
                                    }
                                    function2 = (Function0) objO;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    z2Var3 = null;
                                } else {
                                    z2Var3 = z2Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            }
                            composerD.J();
                            r2 r2Var1117 = r2VarC;
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                            }
                            objO2 = composerD.O();
                            aVar = Composer.a;
                            if (objO2 == aVar.a()) {
                                objO2 = l.a();
                                composerD.I(objO2);
                            }
                            m mVar1114 = (m) objO2;
                            n3VarA = p.a(mVar1114, composerD, 6);
                            n3VarA2 = e0.i.a(mVar1114, composerD, 6);
                            i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            objectRef = new Ref.ObjectRef();
                            i23 = i22;
                            objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            aVar2 = (l2.a) composerD.p(g1.j());
                            if (g(n3VarA)) {
                                i0Var = mapEmptyMap.get("active");
                                objectRef.element = mapEmptyMap3.get("active");
                                i0Var2 = mapEmptyMap2.get("active");
                            } else if (!z6) {
                                i0Var = mapEmptyMap.get("disabled");
                                objectRef.element = mapEmptyMap3.get("disabled");
                                i0Var2 = mapEmptyMap2.get("disabled");
                            } else if (h(n3VarA2)) {
                                i0Var = mapEmptyMap.get("hover");
                                objectRef.element = mapEmptyMap3.get("hover");
                                i0Var2 = mapEmptyMap2.get("hover");
                            }
                            x xVar1114 = x.a;
                            if (i0Var != null) {
                                jC = i0Var.z();
                            } else {
                                jC = k3.a.c();
                            }
                            i0Var3 = i0Var2;
                            i0Var4 = (i0) objectRef.element;
                            if (i0Var4 != null) {
                                j4 = i0Var4.z();
                            } else {
                                j4 = i0.b.j();
                            }
                            w wVarH1114 = xVar1114.h(jC, j4, 0L, composerD, x.l << 9, 4);
                            float fH1114 = u3.h.h(2);
                            if (i0Var3 != null) {
                                jC2 = i0Var3.z();
                            } else {
                                jC2 = k3.a.c();
                            }
                            final long j1118 = jA;
                            t tVarA1114 = u.a(fH1114, jC2);
                            n0.g gVarA1114 = n0.h.a(50);
                            float f1114 = 0;
                            Modifier modifierO1114 = o2.o(modifier4, u3.h.h(f1114), u3.h.h(f1114));
                            if ((i23 & 1879048192) == 536870912) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            boolean zR1114 = z9 | composerD.R(aVar2);
                            if ((i23 & 458752) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = zR1114 | z10;
                            objO3 = composerD.O();
                            if (z11) {
                                objO3 = new Function0() { // from class: uu.b
                                    public final Object invoke() {
                                        return e.i(z8, aVar2, function2);
                                    }
                                };
                                composerD.I(objO3);
                            } else {
                                objO3 = new Function0() { // from class: uu.b
                                    public final Object invoke() {
                                        return e.i(z8, aVar2, function2);
                                    }
                                };
                                composerD.I(objO3);
                            }
                            final String str1118 = str4;
                            final z2 z2Var1117 = z2Var3;
                            modifier3 = modifier4;
                            b0.g((Function0) objO3, modifierO1114, z6, mVar1114, (y) null, gVarA1114, tVarA1114, wVarH1114, r2Var1117, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return e.j(z2Var1117, objectRef, str1118, j1118, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            r2Var3 = r2Var1117;
                            function1 = function2;
                            map4 = mapEmptyMap;
                            map5 = mapEmptyMap3;
                            str3 = str1118;
                            j3 = j1118;
                            z5 = z8;
                            z4 = z6;
                            map6 = mapEmptyMap2;
                            z2Var2 = z2Var3;
                        } else {
                            composerD.r();
                            z4 = z;
                            map4 = map;
                            map5 = map3;
                            modifier3 = modifier2;
                            r2Var3 = r2Var2;
                            str3 = str2;
                            j3 = j2;
                            function1 = function0;
                            map6 = map2;
                            z5 = z2;
                            z2Var2 = z2Var;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            final Modifier modifier1118 = modifier3;
                            d3VarF.a(new Function2() { // from class: uu.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return e.k(modifier1118, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 100663296;
                    i17 = i3 & Barcode.UPC_A;
                    if (i17 != 0) {
                        if ((i & 805306368) == 0) {
                            if (composerD.w(z2)) {
                                i18 = 536870912;
                            } else {
                                i18 = 268435456;
                            }
                            i4 |= i18;
                        }
                        i19 = i3 & Barcode.UPC_E;
                        if (i19 != 0) {
                            i20 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (composerD.changed(z2Var)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i2 | i21;
                        } else {
                            i20 = i2;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (composerD.g(z3, i4 & 1)) {
                            composerD.S();
                            if ((i & 1) != 0) {
                                if (i24 != 0) {
                                    modifier4 = Modifier.a;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i3 & 2) != 0) {
                                    r2VarC = x.a.c();
                                    i4 &= -113;
                                } else {
                                    r2VarC = r2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.a.a()) {
                                        objO = new Function0() { // from class: uu.a
                                            public final Object invoke() {
                                                return e.f();
                                            }
                                        };
                                        composerD.I(objO);
                                    }
                                    function2 = (Function0) objO;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    z2Var3 = null;
                                } else {
                                    z2Var3 = z2Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            } else {
                                if (i24 != 0) {
                                    modifier4 = Modifier.a;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i3 & 2) != 0) {
                                    r2VarC = x.a.c();
                                    i4 &= -113;
                                } else {
                                    r2VarC = r2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.a.a()) {
                                        objO = new Function0() { // from class: uu.a
                                            public final Object invoke() {
                                                return e.f();
                                            }
                                        };
                                        composerD.I(objO);
                                    }
                                    function2 = (Function0) objO;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    z2Var3 = null;
                                } else {
                                    z2Var3 = z2Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            }
                            composerD.J();
                            r2 r2Var1118 = r2VarC;
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                            }
                            objO2 = composerD.O();
                            aVar = Composer.a;
                            if (objO2 == aVar.a()) {
                                objO2 = l.a();
                                composerD.I(objO2);
                            }
                            m mVar1115 = (m) objO2;
                            n3VarA = p.a(mVar1115, composerD, 6);
                            n3VarA2 = e0.i.a(mVar1115, composerD, 6);
                            i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            objectRef = new Ref.ObjectRef();
                            i23 = i22;
                            objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            aVar2 = (l2.a) composerD.p(g1.j());
                            if (g(n3VarA)) {
                                i0Var = mapEmptyMap.get("active");
                                objectRef.element = mapEmptyMap3.get("active");
                                i0Var2 = mapEmptyMap2.get("active");
                            } else if (!z6) {
                                i0Var = mapEmptyMap.get("disabled");
                                objectRef.element = mapEmptyMap3.get("disabled");
                                i0Var2 = mapEmptyMap2.get("disabled");
                            } else if (h(n3VarA2)) {
                                i0Var = mapEmptyMap.get("hover");
                                objectRef.element = mapEmptyMap3.get("hover");
                                i0Var2 = mapEmptyMap2.get("hover");
                            }
                            x xVar1115 = x.a;
                            if (i0Var != null) {
                                jC = i0Var.z();
                            } else {
                                jC = k3.a.c();
                            }
                            i0Var3 = i0Var2;
                            i0Var4 = (i0) objectRef.element;
                            if (i0Var4 != null) {
                                j4 = i0Var4.z();
                            } else {
                                j4 = i0.b.j();
                            }
                            w wVarH1115 = xVar1115.h(jC, j4, 0L, composerD, x.l << 9, 4);
                            float fH1115 = u3.h.h(2);
                            if (i0Var3 != null) {
                                jC2 = i0Var3.z();
                            } else {
                                jC2 = k3.a.c();
                            }
                            final long j1119 = jA;
                            t tVarA1115 = u.a(fH1115, jC2);
                            n0.g gVarA1115 = n0.h.a(50);
                            float f1115 = 0;
                            Modifier modifierO1115 = o2.o(modifier4, u3.h.h(f1115), u3.h.h(f1115));
                            if ((i23 & 1879048192) == 536870912) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            boolean zR1115 = z9 | composerD.R(aVar2);
                            if ((i23 & 458752) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = zR1115 | z10;
                            objO3 = composerD.O();
                            if (z11) {
                                objO3 = new Function0() { // from class: uu.b
                                    public final Object invoke() {
                                        return e.i(z8, aVar2, function2);
                                    }
                                };
                                composerD.I(objO3);
                            } else {
                                objO3 = new Function0() { // from class: uu.b
                                    public final Object invoke() {
                                        return e.i(z8, aVar2, function2);
                                    }
                                };
                                composerD.I(objO3);
                            }
                            final String str1119 = str4;
                            final z2 z2Var1118 = z2Var3;
                            modifier3 = modifier4;
                            b0.g((Function0) objO3, modifierO1115, z6, mVar1115, (y) null, gVarA1115, tVarA1115, wVarH1115, r2Var1118, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return e.j(z2Var1118, objectRef, str1119, j1119, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            r2Var3 = r2Var1118;
                            function1 = function2;
                            map4 = mapEmptyMap;
                            map5 = mapEmptyMap3;
                            str3 = str1119;
                            j3 = j1119;
                            z5 = z8;
                            z4 = z6;
                            map6 = mapEmptyMap2;
                            z2Var2 = z2Var3;
                        } else {
                            composerD.r();
                            z4 = z;
                            map4 = map;
                            map5 = map3;
                            modifier3 = modifier2;
                            r2Var3 = r2Var2;
                            str3 = str2;
                            j3 = j2;
                            function1 = function0;
                            map6 = map2;
                            z5 = z2;
                            z2Var2 = z2Var;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            final Modifier modifier1119 = modifier3;
                            d3VarF.a(new Function2() { // from class: uu.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return e.k(modifier1119, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 805306368;
                    i19 = i3 & Barcode.UPC_E;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerD.changed(z2Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (composerD.g(z3, i4 & 1)) {
                        composerD.S();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        composerD.J();
                        r2 r2Var1119 = r2VarC;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objO2 = composerD.O();
                        aVar = Composer.a;
                        if (objO2 == aVar.a()) {
                            objO2 = l.a();
                            composerD.I(objO2);
                        }
                        m mVar1116 = (m) objO2;
                        n3VarA = p.a(mVar1116, composerD, 6);
                        n3VarA2 = e0.i.a(mVar1116, composerD, 6);
                        i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        aVar2 = (l2.a) composerD.p(g1.j());
                        if (g(n3VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(n3VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        x xVar1116 = x.a;
                        if (i0Var != null) {
                            jC = i0Var.z();
                        } else {
                            jC = k3.a.c();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            j4 = i0Var4.z();
                        } else {
                            j4 = i0.b.j();
                        }
                        w wVarH1116 = xVar1116.h(jC, j4, 0L, composerD, x.l << 9, 4);
                        float fH1116 = u3.h.h(2);
                        if (i0Var3 != null) {
                            jC2 = i0Var3.z();
                        } else {
                            jC2 = k3.a.c();
                        }
                        final long j11110 = jA;
                        t tVarA1116 = u.a(fH1116, jC2);
                        n0.g gVarA1116 = n0.h.a(50);
                        float f1116 = 0;
                        Modifier modifierO1116 = o2.o(modifier4, u3.h.h(f1116), u3.h.h(f1116));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zR1116 = z9 | composerD.R(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zR1116 | z10;
                        objO3 = composerD.O();
                        if (z11) {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        }
                        final String str11110 = str4;
                        final z2 z2Var1119 = z2Var3;
                        modifier3 = modifier4;
                        b0.g((Function0) objO3, modifierO1116, z6, mVar1116, (y) null, gVarA1116, tVarA1116, wVarH1116, r2Var1119, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return e.j(z2Var1119, objectRef, str11110, j11110, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        r2Var3 = r2Var1119;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str11110;
                        j3 = j11110;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        z2Var2 = z2Var3;
                    } else {
                        composerD.r();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        modifier3 = modifier2;
                        r2Var3 = r2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        z2Var2 = z2Var;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier11110 = modifier3;
                        d3VarF.a(new Function2() { // from class: uu.d
                            public final Object invoke(Object obj, Object obj2) {
                                return e.k(modifier11110, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 12582912;
                i15 = i3 & 256;
                if (i15 != 0) {
                    if ((i & 100663296) == 0) {
                        if (composerD.R(map3)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i4 |= i16;
                    }
                    i17 = i3 & Barcode.UPC_A;
                    if (i17 != 0) {
                        if ((i & 805306368) == 0) {
                            if (composerD.w(z2)) {
                                i18 = 536870912;
                            } else {
                                i18 = 268435456;
                            }
                            i4 |= i18;
                        }
                        i19 = i3 & Barcode.UPC_E;
                        if (i19 != 0) {
                            i20 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (composerD.changed(z2Var)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i2 | i21;
                        } else {
                            i20 = i2;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (composerD.g(z3, i4 & 1)) {
                            composerD.S();
                            if ((i & 1) != 0) {
                                if (i24 != 0) {
                                    modifier4 = Modifier.a;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i3 & 2) != 0) {
                                    r2VarC = x.a.c();
                                    i4 &= -113;
                                } else {
                                    r2VarC = r2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.a.a()) {
                                        objO = new Function0() { // from class: uu.a
                                            public final Object invoke() {
                                                return e.f();
                                            }
                                        };
                                        composerD.I(objO);
                                    }
                                    function2 = (Function0) objO;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    z2Var3 = null;
                                } else {
                                    z2Var3 = z2Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            } else {
                                if (i24 != 0) {
                                    modifier4 = Modifier.a;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i3 & 2) != 0) {
                                    r2VarC = x.a.c();
                                    i4 &= -113;
                                } else {
                                    r2VarC = r2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.a.a()) {
                                        objO = new Function0() { // from class: uu.a
                                            public final Object invoke() {
                                                return e.f();
                                            }
                                        };
                                        composerD.I(objO);
                                    }
                                    function2 = (Function0) objO;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    z2Var3 = null;
                                } else {
                                    z2Var3 = z2Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            }
                            composerD.J();
                            r2 r2Var11110 = r2VarC;
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                            }
                            objO2 = composerD.O();
                            aVar = Composer.a;
                            if (objO2 == aVar.a()) {
                                objO2 = l.a();
                                composerD.I(objO2);
                            }
                            m mVar1117 = (m) objO2;
                            n3VarA = p.a(mVar1117, composerD, 6);
                            n3VarA2 = e0.i.a(mVar1117, composerD, 6);
                            i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            objectRef = new Ref.ObjectRef();
                            i23 = i22;
                            objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            aVar2 = (l2.a) composerD.p(g1.j());
                            if (g(n3VarA)) {
                                i0Var = mapEmptyMap.get("active");
                                objectRef.element = mapEmptyMap3.get("active");
                                i0Var2 = mapEmptyMap2.get("active");
                            } else if (!z6) {
                                i0Var = mapEmptyMap.get("disabled");
                                objectRef.element = mapEmptyMap3.get("disabled");
                                i0Var2 = mapEmptyMap2.get("disabled");
                            } else if (h(n3VarA2)) {
                                i0Var = mapEmptyMap.get("hover");
                                objectRef.element = mapEmptyMap3.get("hover");
                                i0Var2 = mapEmptyMap2.get("hover");
                            }
                            x xVar1117 = x.a;
                            if (i0Var != null) {
                                jC = i0Var.z();
                            } else {
                                jC = k3.a.c();
                            }
                            i0Var3 = i0Var2;
                            i0Var4 = (i0) objectRef.element;
                            if (i0Var4 != null) {
                                j4 = i0Var4.z();
                            } else {
                                j4 = i0.b.j();
                            }
                            w wVarH1117 = xVar1117.h(jC, j4, 0L, composerD, x.l << 9, 4);
                            float fH1117 = u3.h.h(2);
                            if (i0Var3 != null) {
                                jC2 = i0Var3.z();
                            } else {
                                jC2 = k3.a.c();
                            }
                            final long j11111 = jA;
                            t tVarA1117 = u.a(fH1117, jC2);
                            n0.g gVarA1117 = n0.h.a(50);
                            float f1117 = 0;
                            Modifier modifierO1117 = o2.o(modifier4, u3.h.h(f1117), u3.h.h(f1117));
                            if ((i23 & 1879048192) == 536870912) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            boolean zR1117 = z9 | composerD.R(aVar2);
                            if ((i23 & 458752) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = zR1117 | z10;
                            objO3 = composerD.O();
                            if (z11) {
                                objO3 = new Function0() { // from class: uu.b
                                    public final Object invoke() {
                                        return e.i(z8, aVar2, function2);
                                    }
                                };
                                composerD.I(objO3);
                            } else {
                                objO3 = new Function0() { // from class: uu.b
                                    public final Object invoke() {
                                        return e.i(z8, aVar2, function2);
                                    }
                                };
                                composerD.I(objO3);
                            }
                            final String str11111 = str4;
                            final z2 z2Var11110 = z2Var3;
                            modifier3 = modifier4;
                            b0.g((Function0) objO3, modifierO1117, z6, mVar1117, (y) null, gVarA1117, tVarA1117, wVarH1117, r2Var11110, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return e.j(z2Var11110, objectRef, str11111, j11111, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            r2Var3 = r2Var11110;
                            function1 = function2;
                            map4 = mapEmptyMap;
                            map5 = mapEmptyMap3;
                            str3 = str11111;
                            j3 = j11111;
                            z5 = z8;
                            z4 = z6;
                            map6 = mapEmptyMap2;
                            z2Var2 = z2Var3;
                        } else {
                            composerD.r();
                            z4 = z;
                            map4 = map;
                            map5 = map3;
                            modifier3 = modifier2;
                            r2Var3 = r2Var2;
                            str3 = str2;
                            j3 = j2;
                            function1 = function0;
                            map6 = map2;
                            z5 = z2;
                            z2Var2 = z2Var;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            final Modifier modifier11111 = modifier3;
                            d3VarF.a(new Function2() { // from class: uu.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return e.k(modifier11111, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 805306368;
                    i19 = i3 & Barcode.UPC_E;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerD.changed(z2Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (composerD.g(z3, i4 & 1)) {
                        composerD.S();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        composerD.J();
                        r2 r2Var11111 = r2VarC;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objO2 = composerD.O();
                        aVar = Composer.a;
                        if (objO2 == aVar.a()) {
                            objO2 = l.a();
                            composerD.I(objO2);
                        }
                        m mVar1118 = (m) objO2;
                        n3VarA = p.a(mVar1118, composerD, 6);
                        n3VarA2 = e0.i.a(mVar1118, composerD, 6);
                        i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        aVar2 = (l2.a) composerD.p(g1.j());
                        if (g(n3VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(n3VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        x xVar1118 = x.a;
                        if (i0Var != null) {
                            jC = i0Var.z();
                        } else {
                            jC = k3.a.c();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            j4 = i0Var4.z();
                        } else {
                            j4 = i0.b.j();
                        }
                        w wVarH1118 = xVar1118.h(jC, j4, 0L, composerD, x.l << 9, 4);
                        float fH1118 = u3.h.h(2);
                        if (i0Var3 != null) {
                            jC2 = i0Var3.z();
                        } else {
                            jC2 = k3.a.c();
                        }
                        final long j11112 = jA;
                        t tVarA1118 = u.a(fH1118, jC2);
                        n0.g gVarA1118 = n0.h.a(50);
                        float f1118 = 0;
                        Modifier modifierO1118 = o2.o(modifier4, u3.h.h(f1118), u3.h.h(f1118));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zR1118 = z9 | composerD.R(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zR1118 | z10;
                        objO3 = composerD.O();
                        if (z11) {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        }
                        final String str11112 = str4;
                        final z2 z2Var11111 = z2Var3;
                        modifier3 = modifier4;
                        b0.g((Function0) objO3, modifierO1118, z6, mVar1118, (y) null, gVarA1118, tVarA1118, wVarH1118, r2Var11111, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return e.j(z2Var11111, objectRef, str11112, j11112, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        r2Var3 = r2Var11111;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str11112;
                        j3 = j11112;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        z2Var2 = z2Var3;
                    } else {
                        composerD.r();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        modifier3 = modifier2;
                        r2Var3 = r2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        z2Var2 = z2Var;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier11112 = modifier3;
                        d3VarF.a(new Function2() { // from class: uu.d
                            public final Object invoke(Object obj, Object obj2) {
                                return e.k(modifier11112, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 100663296;
                i17 = i3 & Barcode.UPC_A;
                if (i17 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerD.w(z2)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i4 |= i18;
                    }
                    i19 = i3 & Barcode.UPC_E;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerD.changed(z2Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (composerD.g(z3, i4 & 1)) {
                        composerD.S();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        composerD.J();
                        r2 r2Var11112 = r2VarC;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objO2 = composerD.O();
                        aVar = Composer.a;
                        if (objO2 == aVar.a()) {
                            objO2 = l.a();
                            composerD.I(objO2);
                        }
                        m mVar1119 = (m) objO2;
                        n3VarA = p.a(mVar1119, composerD, 6);
                        n3VarA2 = e0.i.a(mVar1119, composerD, 6);
                        i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        aVar2 = (l2.a) composerD.p(g1.j());
                        if (g(n3VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(n3VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        x xVar1119 = x.a;
                        if (i0Var != null) {
                            jC = i0Var.z();
                        } else {
                            jC = k3.a.c();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            j4 = i0Var4.z();
                        } else {
                            j4 = i0.b.j();
                        }
                        w wVarH1119 = xVar1119.h(jC, j4, 0L, composerD, x.l << 9, 4);
                        float fH1119 = u3.h.h(2);
                        if (i0Var3 != null) {
                            jC2 = i0Var3.z();
                        } else {
                            jC2 = k3.a.c();
                        }
                        final long j11113 = jA;
                        t tVarA1119 = u.a(fH1119, jC2);
                        n0.g gVarA1119 = n0.h.a(50);
                        float f1119 = 0;
                        Modifier modifierO1119 = o2.o(modifier4, u3.h.h(f1119), u3.h.h(f1119));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zR1119 = z9 | composerD.R(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zR1119 | z10;
                        objO3 = composerD.O();
                        if (z11) {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        }
                        final String str11113 = str4;
                        final z2 z2Var11112 = z2Var3;
                        modifier3 = modifier4;
                        b0.g((Function0) objO3, modifierO1119, z6, mVar1119, (y) null, gVarA1119, tVarA1119, wVarH1119, r2Var11112, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return e.j(z2Var11112, objectRef, str11113, j11113, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        r2Var3 = r2Var11112;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str11113;
                        j3 = j11113;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        z2Var2 = z2Var3;
                    } else {
                        composerD.r();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        modifier3 = modifier2;
                        r2Var3 = r2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        z2Var2 = z2Var;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier11113 = modifier3;
                        d3VarF.a(new Function2() { // from class: uu.d
                            public final Object invoke(Object obj, Object obj2) {
                                return e.k(modifier11113, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                i19 = i3 & Barcode.UPC_E;
                if (i19 != 0) {
                    i20 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerD.changed(z2Var)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i2 | i21;
                } else {
                    i20 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (composerD.g(z3, i4 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0) {
                        if (i24 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i3 & 2) != 0) {
                            r2VarC = x.a.c();
                            i4 &= -113;
                        } else {
                            r2VarC = r2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: uu.a
                                    public final Object invoke() {
                                        return e.f();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function0) objO;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            z2Var3 = null;
                        } else {
                            z2Var3 = z2Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    } else {
                        if (i24 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i3 & 2) != 0) {
                            r2VarC = x.a.c();
                            i4 &= -113;
                        } else {
                            r2VarC = r2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: uu.a
                                    public final Object invoke() {
                                        return e.f();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function0) objO;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            z2Var3 = null;
                        } else {
                            z2Var3 = z2Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    }
                    composerD.J();
                    r2 r2Var11113 = r2VarC;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                    }
                    objO2 = composerD.O();
                    aVar = Composer.a;
                    if (objO2 == aVar.a()) {
                        objO2 = l.a();
                        composerD.I(objO2);
                    }
                    m mVar11110 = (m) objO2;
                    n3VarA = p.a(mVar11110, composerD, 6);
                    n3VarA2 = e0.i.a(mVar11110, composerD, 6);
                    i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    objectRef = new Ref.ObjectRef();
                    i23 = i22;
                    objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    aVar2 = (l2.a) composerD.p(g1.j());
                    if (g(n3VarA)) {
                        i0Var = mapEmptyMap.get("active");
                        objectRef.element = mapEmptyMap3.get("active");
                        i0Var2 = mapEmptyMap2.get("active");
                    } else if (!z6) {
                        i0Var = mapEmptyMap.get("disabled");
                        objectRef.element = mapEmptyMap3.get("disabled");
                        i0Var2 = mapEmptyMap2.get("disabled");
                    } else if (h(n3VarA2)) {
                        i0Var = mapEmptyMap.get("hover");
                        objectRef.element = mapEmptyMap3.get("hover");
                        i0Var2 = mapEmptyMap2.get("hover");
                    }
                    x xVar11110 = x.a;
                    if (i0Var != null) {
                        jC = i0Var.z();
                    } else {
                        jC = k3.a.c();
                    }
                    i0Var3 = i0Var2;
                    i0Var4 = (i0) objectRef.element;
                    if (i0Var4 != null) {
                        j4 = i0Var4.z();
                    } else {
                        j4 = i0.b.j();
                    }
                    w wVarH11110 = xVar11110.h(jC, j4, 0L, composerD, x.l << 9, 4);
                    float fH11110 = u3.h.h(2);
                    if (i0Var3 != null) {
                        jC2 = i0Var3.z();
                    } else {
                        jC2 = k3.a.c();
                    }
                    final long j11114 = jA;
                    t tVarA11110 = u.a(fH11110, jC2);
                    n0.g gVarA11110 = n0.h.a(50);
                    float f11110 = 0;
                    Modifier modifierO11110 = o2.o(modifier4, u3.h.h(f11110), u3.h.h(f11110));
                    if ((i23 & 1879048192) == 536870912) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean zR11110 = z9 | composerD.R(aVar2);
                    if ((i23 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zR11110 | z10;
                    objO3 = composerD.O();
                    if (z11) {
                        objO3 = new Function0() { // from class: uu.b
                            public final Object invoke() {
                                return e.i(z8, aVar2, function2);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function0() { // from class: uu.b
                            public final Object invoke() {
                                return e.i(z8, aVar2, function2);
                            }
                        };
                        composerD.I(objO3);
                    }
                    final String str11114 = str4;
                    final z2 z2Var11113 = z2Var3;
                    modifier3 = modifier4;
                    b0.g((Function0) objO3, modifierO11110, z6, mVar11110, (y) null, gVarA11110, tVarA11110, wVarH11110, r2Var11113, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return e.j(z2Var11113, objectRef, str11114, j11114, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    r2Var3 = r2Var11113;
                    function1 = function2;
                    map4 = mapEmptyMap;
                    map5 = mapEmptyMap3;
                    str3 = str11114;
                    j3 = j11114;
                    z5 = z8;
                    z4 = z6;
                    map6 = mapEmptyMap2;
                    z2Var2 = z2Var3;
                } else {
                    composerD.r();
                    z4 = z;
                    map4 = map;
                    map5 = map3;
                    modifier3 = modifier2;
                    r2Var3 = r2Var2;
                    str3 = str2;
                    j3 = j2;
                    function1 = function0;
                    map6 = map2;
                    z5 = z2;
                    z2Var2 = z2Var;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier11114 = modifier3;
                    d3VarF.a(new Function2() { // from class: uu.d
                        public final Object invoke(Object obj, Object obj2) {
                            return e.k(modifier11114, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 24576;
            i9 = i3 & 32;
            if (i9 != 0) {
                i4 |= 196608;
            } else if ((i & 196608) == 0) {
                if (composerD.R(function0)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i4 |= i10;
            }
            i11 = i3 & 64;
            if (i11 != 0) {
                i4 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (composerD.R(map)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i4 |= i12;
            }
            i13 = i3 & Barcode.ITF;
            if (i13 != 0) {
                if ((i & 12582912) == 0) {
                    if (composerD.R(map2)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i4 |= i14;
                }
                i15 = i3 & 256;
                if (i15 != 0) {
                    if ((i & 100663296) == 0) {
                        if (composerD.R(map3)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i4 |= i16;
                    }
                    i17 = i3 & Barcode.UPC_A;
                    if (i17 != 0) {
                        if ((i & 805306368) == 0) {
                            if (composerD.w(z2)) {
                                i18 = 536870912;
                            } else {
                                i18 = 268435456;
                            }
                            i4 |= i18;
                        }
                        i19 = i3 & Barcode.UPC_E;
                        if (i19 != 0) {
                            i20 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (composerD.changed(z2Var)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i2 | i21;
                        } else {
                            i20 = i2;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (composerD.g(z3, i4 & 1)) {
                            composerD.S();
                            if ((i & 1) != 0) {
                                if (i24 != 0) {
                                    modifier4 = Modifier.a;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i3 & 2) != 0) {
                                    r2VarC = x.a.c();
                                    i4 &= -113;
                                } else {
                                    r2VarC = r2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.a.a()) {
                                        objO = new Function0() { // from class: uu.a
                                            public final Object invoke() {
                                                return e.f();
                                            }
                                        };
                                        composerD.I(objO);
                                    }
                                    function2 = (Function0) objO;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    z2Var3 = null;
                                } else {
                                    z2Var3 = z2Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            } else {
                                if (i24 != 0) {
                                    modifier4 = Modifier.a;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i3 & 2) != 0) {
                                    r2VarC = x.a.c();
                                    i4 &= -113;
                                } else {
                                    r2VarC = r2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.a.a()) {
                                        objO = new Function0() { // from class: uu.a
                                            public final Object invoke() {
                                                return e.f();
                                            }
                                        };
                                        composerD.I(objO);
                                    }
                                    function2 = (Function0) objO;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    z2Var3 = null;
                                } else {
                                    z2Var3 = z2Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            }
                            composerD.J();
                            r2 r2Var11114 = r2VarC;
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                            }
                            objO2 = composerD.O();
                            aVar = Composer.a;
                            if (objO2 == aVar.a()) {
                                objO2 = l.a();
                                composerD.I(objO2);
                            }
                            m mVar11111 = (m) objO2;
                            n3VarA = p.a(mVar11111, composerD, 6);
                            n3VarA2 = e0.i.a(mVar11111, composerD, 6);
                            i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            objectRef = new Ref.ObjectRef();
                            i23 = i22;
                            objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            aVar2 = (l2.a) composerD.p(g1.j());
                            if (g(n3VarA)) {
                                i0Var = mapEmptyMap.get("active");
                                objectRef.element = mapEmptyMap3.get("active");
                                i0Var2 = mapEmptyMap2.get("active");
                            } else if (!z6) {
                                i0Var = mapEmptyMap.get("disabled");
                                objectRef.element = mapEmptyMap3.get("disabled");
                                i0Var2 = mapEmptyMap2.get("disabled");
                            } else if (h(n3VarA2)) {
                                i0Var = mapEmptyMap.get("hover");
                                objectRef.element = mapEmptyMap3.get("hover");
                                i0Var2 = mapEmptyMap2.get("hover");
                            }
                            x xVar11111 = x.a;
                            if (i0Var != null) {
                                jC = i0Var.z();
                            } else {
                                jC = k3.a.c();
                            }
                            i0Var3 = i0Var2;
                            i0Var4 = (i0) objectRef.element;
                            if (i0Var4 != null) {
                                j4 = i0Var4.z();
                            } else {
                                j4 = i0.b.j();
                            }
                            w wVarH11111 = xVar11111.h(jC, j4, 0L, composerD, x.l << 9, 4);
                            float fH11111 = u3.h.h(2);
                            if (i0Var3 != null) {
                                jC2 = i0Var3.z();
                            } else {
                                jC2 = k3.a.c();
                            }
                            final long j11115 = jA;
                            t tVarA11111 = u.a(fH11111, jC2);
                            n0.g gVarA11111 = n0.h.a(50);
                            float f11111 = 0;
                            Modifier modifierO11111 = o2.o(modifier4, u3.h.h(f11111), u3.h.h(f11111));
                            if ((i23 & 1879048192) == 536870912) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            boolean zR11111 = z9 | composerD.R(aVar2);
                            if ((i23 & 458752) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = zR11111 | z10;
                            objO3 = composerD.O();
                            if (z11) {
                                objO3 = new Function0() { // from class: uu.b
                                    public final Object invoke() {
                                        return e.i(z8, aVar2, function2);
                                    }
                                };
                                composerD.I(objO3);
                            } else {
                                objO3 = new Function0() { // from class: uu.b
                                    public final Object invoke() {
                                        return e.i(z8, aVar2, function2);
                                    }
                                };
                                composerD.I(objO3);
                            }
                            final String str11115 = str4;
                            final z2 z2Var11114 = z2Var3;
                            modifier3 = modifier4;
                            b0.g((Function0) objO3, modifierO11111, z6, mVar11111, (y) null, gVarA11111, tVarA11111, wVarH11111, r2Var11114, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return e.j(z2Var11114, objectRef, str11115, j11115, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            r2Var3 = r2Var11114;
                            function1 = function2;
                            map4 = mapEmptyMap;
                            map5 = mapEmptyMap3;
                            str3 = str11115;
                            j3 = j11115;
                            z5 = z8;
                            z4 = z6;
                            map6 = mapEmptyMap2;
                            z2Var2 = z2Var3;
                        } else {
                            composerD.r();
                            z4 = z;
                            map4 = map;
                            map5 = map3;
                            modifier3 = modifier2;
                            r2Var3 = r2Var2;
                            str3 = str2;
                            j3 = j2;
                            function1 = function0;
                            map6 = map2;
                            z5 = z2;
                            z2Var2 = z2Var;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            final Modifier modifier11115 = modifier3;
                            d3VarF.a(new Function2() { // from class: uu.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return e.k(modifier11115, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 805306368;
                    i19 = i3 & Barcode.UPC_E;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerD.changed(z2Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (composerD.g(z3, i4 & 1)) {
                        composerD.S();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        composerD.J();
                        r2 r2Var11115 = r2VarC;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objO2 = composerD.O();
                        aVar = Composer.a;
                        if (objO2 == aVar.a()) {
                            objO2 = l.a();
                            composerD.I(objO2);
                        }
                        m mVar11112 = (m) objO2;
                        n3VarA = p.a(mVar11112, composerD, 6);
                        n3VarA2 = e0.i.a(mVar11112, composerD, 6);
                        i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        aVar2 = (l2.a) composerD.p(g1.j());
                        if (g(n3VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(n3VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        x xVar11112 = x.a;
                        if (i0Var != null) {
                            jC = i0Var.z();
                        } else {
                            jC = k3.a.c();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            j4 = i0Var4.z();
                        } else {
                            j4 = i0.b.j();
                        }
                        w wVarH11112 = xVar11112.h(jC, j4, 0L, composerD, x.l << 9, 4);
                        float fH11112 = u3.h.h(2);
                        if (i0Var3 != null) {
                            jC2 = i0Var3.z();
                        } else {
                            jC2 = k3.a.c();
                        }
                        final long j11116 = jA;
                        t tVarA11112 = u.a(fH11112, jC2);
                        n0.g gVarA11112 = n0.h.a(50);
                        float f11112 = 0;
                        Modifier modifierO11112 = o2.o(modifier4, u3.h.h(f11112), u3.h.h(f11112));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zR11112 = z9 | composerD.R(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zR11112 | z10;
                        objO3 = composerD.O();
                        if (z11) {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        }
                        final String str11116 = str4;
                        final z2 z2Var11115 = z2Var3;
                        modifier3 = modifier4;
                        b0.g((Function0) objO3, modifierO11112, z6, mVar11112, (y) null, gVarA11112, tVarA11112, wVarH11112, r2Var11115, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return e.j(z2Var11115, objectRef, str11116, j11116, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        r2Var3 = r2Var11115;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str11116;
                        j3 = j11116;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        z2Var2 = z2Var3;
                    } else {
                        composerD.r();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        modifier3 = modifier2;
                        r2Var3 = r2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        z2Var2 = z2Var;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier11116 = modifier3;
                        d3VarF.a(new Function2() { // from class: uu.d
                            public final Object invoke(Object obj, Object obj2) {
                                return e.k(modifier11116, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 100663296;
                i17 = i3 & Barcode.UPC_A;
                if (i17 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerD.w(z2)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i4 |= i18;
                    }
                    i19 = i3 & Barcode.UPC_E;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerD.changed(z2Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (composerD.g(z3, i4 & 1)) {
                        composerD.S();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        composerD.J();
                        r2 r2Var11116 = r2VarC;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objO2 = composerD.O();
                        aVar = Composer.a;
                        if (objO2 == aVar.a()) {
                            objO2 = l.a();
                            composerD.I(objO2);
                        }
                        m mVar11113 = (m) objO2;
                        n3VarA = p.a(mVar11113, composerD, 6);
                        n3VarA2 = e0.i.a(mVar11113, composerD, 6);
                        i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        aVar2 = (l2.a) composerD.p(g1.j());
                        if (g(n3VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(n3VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        x xVar11113 = x.a;
                        if (i0Var != null) {
                            jC = i0Var.z();
                        } else {
                            jC = k3.a.c();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            j4 = i0Var4.z();
                        } else {
                            j4 = i0.b.j();
                        }
                        w wVarH11113 = xVar11113.h(jC, j4, 0L, composerD, x.l << 9, 4);
                        float fH11113 = u3.h.h(2);
                        if (i0Var3 != null) {
                            jC2 = i0Var3.z();
                        } else {
                            jC2 = k3.a.c();
                        }
                        final long j11117 = jA;
                        t tVarA11113 = u.a(fH11113, jC2);
                        n0.g gVarA11113 = n0.h.a(50);
                        float f11113 = 0;
                        Modifier modifierO11113 = o2.o(modifier4, u3.h.h(f11113), u3.h.h(f11113));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zR11113 = z9 | composerD.R(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zR11113 | z10;
                        objO3 = composerD.O();
                        if (z11) {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        }
                        final String str11117 = str4;
                        final z2 z2Var11116 = z2Var3;
                        modifier3 = modifier4;
                        b0.g((Function0) objO3, modifierO11113, z6, mVar11113, (y) null, gVarA11113, tVarA11113, wVarH11113, r2Var11116, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return e.j(z2Var11116, objectRef, str11117, j11117, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        r2Var3 = r2Var11116;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str11117;
                        j3 = j11117;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        z2Var2 = z2Var3;
                    } else {
                        composerD.r();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        modifier3 = modifier2;
                        r2Var3 = r2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        z2Var2 = z2Var;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier11117 = modifier3;
                        d3VarF.a(new Function2() { // from class: uu.d
                            public final Object invoke(Object obj, Object obj2) {
                                return e.k(modifier11117, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                i19 = i3 & Barcode.UPC_E;
                if (i19 != 0) {
                    i20 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerD.changed(z2Var)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i2 | i21;
                } else {
                    i20 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (composerD.g(z3, i4 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0) {
                        if (i24 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i3 & 2) != 0) {
                            r2VarC = x.a.c();
                            i4 &= -113;
                        } else {
                            r2VarC = r2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: uu.a
                                    public final Object invoke() {
                                        return e.f();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function0) objO;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            z2Var3 = null;
                        } else {
                            z2Var3 = z2Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    } else {
                        if (i24 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i3 & 2) != 0) {
                            r2VarC = x.a.c();
                            i4 &= -113;
                        } else {
                            r2VarC = r2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: uu.a
                                    public final Object invoke() {
                                        return e.f();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function0) objO;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            z2Var3 = null;
                        } else {
                            z2Var3 = z2Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    }
                    composerD.J();
                    r2 r2Var11117 = r2VarC;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                    }
                    objO2 = composerD.O();
                    aVar = Composer.a;
                    if (objO2 == aVar.a()) {
                        objO2 = l.a();
                        composerD.I(objO2);
                    }
                    m mVar11114 = (m) objO2;
                    n3VarA = p.a(mVar11114, composerD, 6);
                    n3VarA2 = e0.i.a(mVar11114, composerD, 6);
                    i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    objectRef = new Ref.ObjectRef();
                    i23 = i22;
                    objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    aVar2 = (l2.a) composerD.p(g1.j());
                    if (g(n3VarA)) {
                        i0Var = mapEmptyMap.get("active");
                        objectRef.element = mapEmptyMap3.get("active");
                        i0Var2 = mapEmptyMap2.get("active");
                    } else if (!z6) {
                        i0Var = mapEmptyMap.get("disabled");
                        objectRef.element = mapEmptyMap3.get("disabled");
                        i0Var2 = mapEmptyMap2.get("disabled");
                    } else if (h(n3VarA2)) {
                        i0Var = mapEmptyMap.get("hover");
                        objectRef.element = mapEmptyMap3.get("hover");
                        i0Var2 = mapEmptyMap2.get("hover");
                    }
                    x xVar11114 = x.a;
                    if (i0Var != null) {
                        jC = i0Var.z();
                    } else {
                        jC = k3.a.c();
                    }
                    i0Var3 = i0Var2;
                    i0Var4 = (i0) objectRef.element;
                    if (i0Var4 != null) {
                        j4 = i0Var4.z();
                    } else {
                        j4 = i0.b.j();
                    }
                    w wVarH11114 = xVar11114.h(jC, j4, 0L, composerD, x.l << 9, 4);
                    float fH11114 = u3.h.h(2);
                    if (i0Var3 != null) {
                        jC2 = i0Var3.z();
                    } else {
                        jC2 = k3.a.c();
                    }
                    final long j11118 = jA;
                    t tVarA11114 = u.a(fH11114, jC2);
                    n0.g gVarA11114 = n0.h.a(50);
                    float f11114 = 0;
                    Modifier modifierO11114 = o2.o(modifier4, u3.h.h(f11114), u3.h.h(f11114));
                    if ((i23 & 1879048192) == 536870912) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean zR11114 = z9 | composerD.R(aVar2);
                    if ((i23 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zR11114 | z10;
                    objO3 = composerD.O();
                    if (z11) {
                        objO3 = new Function0() { // from class: uu.b
                            public final Object invoke() {
                                return e.i(z8, aVar2, function2);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function0() { // from class: uu.b
                            public final Object invoke() {
                                return e.i(z8, aVar2, function2);
                            }
                        };
                        composerD.I(objO3);
                    }
                    final String str11118 = str4;
                    final z2 z2Var11117 = z2Var3;
                    modifier3 = modifier4;
                    b0.g((Function0) objO3, modifierO11114, z6, mVar11114, (y) null, gVarA11114, tVarA11114, wVarH11114, r2Var11117, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return e.j(z2Var11117, objectRef, str11118, j11118, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    r2Var3 = r2Var11117;
                    function1 = function2;
                    map4 = mapEmptyMap;
                    map5 = mapEmptyMap3;
                    str3 = str11118;
                    j3 = j11118;
                    z5 = z8;
                    z4 = z6;
                    map6 = mapEmptyMap2;
                    z2Var2 = z2Var3;
                } else {
                    composerD.r();
                    z4 = z;
                    map4 = map;
                    map5 = map3;
                    modifier3 = modifier2;
                    r2Var3 = r2Var2;
                    str3 = str2;
                    j3 = j2;
                    function1 = function0;
                    map6 = map2;
                    z5 = z2;
                    z2Var2 = z2Var;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier11118 = modifier3;
                    d3VarF.a(new Function2() { // from class: uu.d
                        public final Object invoke(Object obj, Object obj2) {
                            return e.k(modifier11118, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 12582912;
            i15 = i3 & 256;
            if (i15 != 0) {
                if ((i & 100663296) == 0) {
                    if (composerD.R(map3)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i4 |= i16;
                }
                i17 = i3 & Barcode.UPC_A;
                if (i17 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerD.w(z2)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i4 |= i18;
                    }
                    i19 = i3 & Barcode.UPC_E;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerD.changed(z2Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (composerD.g(z3, i4 & 1)) {
                        composerD.S();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        composerD.J();
                        r2 r2Var11118 = r2VarC;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objO2 = composerD.O();
                        aVar = Composer.a;
                        if (objO2 == aVar.a()) {
                            objO2 = l.a();
                            composerD.I(objO2);
                        }
                        m mVar11115 = (m) objO2;
                        n3VarA = p.a(mVar11115, composerD, 6);
                        n3VarA2 = e0.i.a(mVar11115, composerD, 6);
                        i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        aVar2 = (l2.a) composerD.p(g1.j());
                        if (g(n3VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(n3VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        x xVar11115 = x.a;
                        if (i0Var != null) {
                            jC = i0Var.z();
                        } else {
                            jC = k3.a.c();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            j4 = i0Var4.z();
                        } else {
                            j4 = i0.b.j();
                        }
                        w wVarH11115 = xVar11115.h(jC, j4, 0L, composerD, x.l << 9, 4);
                        float fH11115 = u3.h.h(2);
                        if (i0Var3 != null) {
                            jC2 = i0Var3.z();
                        } else {
                            jC2 = k3.a.c();
                        }
                        final long j11119 = jA;
                        t tVarA11115 = u.a(fH11115, jC2);
                        n0.g gVarA11115 = n0.h.a(50);
                        float f11115 = 0;
                        Modifier modifierO11115 = o2.o(modifier4, u3.h.h(f11115), u3.h.h(f11115));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zR11115 = z9 | composerD.R(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zR11115 | z10;
                        objO3 = composerD.O();
                        if (z11) {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        }
                        final String str11119 = str4;
                        final z2 z2Var11118 = z2Var3;
                        modifier3 = modifier4;
                        b0.g((Function0) objO3, modifierO11115, z6, mVar11115, (y) null, gVarA11115, tVarA11115, wVarH11115, r2Var11118, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return e.j(z2Var11118, objectRef, str11119, j11119, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        r2Var3 = r2Var11118;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str11119;
                        j3 = j11119;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        z2Var2 = z2Var3;
                    } else {
                        composerD.r();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        modifier3 = modifier2;
                        r2Var3 = r2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        z2Var2 = z2Var;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier11119 = modifier3;
                        d3VarF.a(new Function2() { // from class: uu.d
                            public final Object invoke(Object obj, Object obj2) {
                                return e.k(modifier11119, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                i19 = i3 & Barcode.UPC_E;
                if (i19 != 0) {
                    i20 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerD.changed(z2Var)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i2 | i21;
                } else {
                    i20 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (composerD.g(z3, i4 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0) {
                        if (i24 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i3 & 2) != 0) {
                            r2VarC = x.a.c();
                            i4 &= -113;
                        } else {
                            r2VarC = r2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: uu.a
                                    public final Object invoke() {
                                        return e.f();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function0) objO;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            z2Var3 = null;
                        } else {
                            z2Var3 = z2Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    } else {
                        if (i24 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i3 & 2) != 0) {
                            r2VarC = x.a.c();
                            i4 &= -113;
                        } else {
                            r2VarC = r2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: uu.a
                                    public final Object invoke() {
                                        return e.f();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function0) objO;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            z2Var3 = null;
                        } else {
                            z2Var3 = z2Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    }
                    composerD.J();
                    r2 r2Var11119 = r2VarC;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                    }
                    objO2 = composerD.O();
                    aVar = Composer.a;
                    if (objO2 == aVar.a()) {
                        objO2 = l.a();
                        composerD.I(objO2);
                    }
                    m mVar11116 = (m) objO2;
                    n3VarA = p.a(mVar11116, composerD, 6);
                    n3VarA2 = e0.i.a(mVar11116, composerD, 6);
                    i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    objectRef = new Ref.ObjectRef();
                    i23 = i22;
                    objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    aVar2 = (l2.a) composerD.p(g1.j());
                    if (g(n3VarA)) {
                        i0Var = mapEmptyMap.get("active");
                        objectRef.element = mapEmptyMap3.get("active");
                        i0Var2 = mapEmptyMap2.get("active");
                    } else if (!z6) {
                        i0Var = mapEmptyMap.get("disabled");
                        objectRef.element = mapEmptyMap3.get("disabled");
                        i0Var2 = mapEmptyMap2.get("disabled");
                    } else if (h(n3VarA2)) {
                        i0Var = mapEmptyMap.get("hover");
                        objectRef.element = mapEmptyMap3.get("hover");
                        i0Var2 = mapEmptyMap2.get("hover");
                    }
                    x xVar11116 = x.a;
                    if (i0Var != null) {
                        jC = i0Var.z();
                    } else {
                        jC = k3.a.c();
                    }
                    i0Var3 = i0Var2;
                    i0Var4 = (i0) objectRef.element;
                    if (i0Var4 != null) {
                        j4 = i0Var4.z();
                    } else {
                        j4 = i0.b.j();
                    }
                    w wVarH11116 = xVar11116.h(jC, j4, 0L, composerD, x.l << 9, 4);
                    float fH11116 = u3.h.h(2);
                    if (i0Var3 != null) {
                        jC2 = i0Var3.z();
                    } else {
                        jC2 = k3.a.c();
                    }
                    final long j111110 = jA;
                    t tVarA11116 = u.a(fH11116, jC2);
                    n0.g gVarA11116 = n0.h.a(50);
                    float f11116 = 0;
                    Modifier modifierO11116 = o2.o(modifier4, u3.h.h(f11116), u3.h.h(f11116));
                    if ((i23 & 1879048192) == 536870912) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean zR11116 = z9 | composerD.R(aVar2);
                    if ((i23 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zR11116 | z10;
                    objO3 = composerD.O();
                    if (z11) {
                        objO3 = new Function0() { // from class: uu.b
                            public final Object invoke() {
                                return e.i(z8, aVar2, function2);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function0() { // from class: uu.b
                            public final Object invoke() {
                                return e.i(z8, aVar2, function2);
                            }
                        };
                        composerD.I(objO3);
                    }
                    final String str111110 = str4;
                    final z2 z2Var11119 = z2Var3;
                    modifier3 = modifier4;
                    b0.g((Function0) objO3, modifierO11116, z6, mVar11116, (y) null, gVarA11116, tVarA11116, wVarH11116, r2Var11119, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return e.j(z2Var11119, objectRef, str111110, j111110, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    r2Var3 = r2Var11119;
                    function1 = function2;
                    map4 = mapEmptyMap;
                    map5 = mapEmptyMap3;
                    str3 = str111110;
                    j3 = j111110;
                    z5 = z8;
                    z4 = z6;
                    map6 = mapEmptyMap2;
                    z2Var2 = z2Var3;
                } else {
                    composerD.r();
                    z4 = z;
                    map4 = map;
                    map5 = map3;
                    modifier3 = modifier2;
                    r2Var3 = r2Var2;
                    str3 = str2;
                    j3 = j2;
                    function1 = function0;
                    map6 = map2;
                    z5 = z2;
                    z2Var2 = z2Var;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier111110 = modifier3;
                    d3VarF.a(new Function2() { // from class: uu.d
                        public final Object invoke(Object obj, Object obj2) {
                            return e.k(modifier111110, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 100663296;
            i17 = i3 & Barcode.UPC_A;
            if (i17 != 0) {
                if ((i & 805306368) == 0) {
                    if (composerD.w(z2)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i4 |= i18;
                }
                i19 = i3 & Barcode.UPC_E;
                if (i19 != 0) {
                    i20 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerD.changed(z2Var)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i2 | i21;
                } else {
                    i20 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (composerD.g(z3, i4 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0) {
                        if (i24 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i3 & 2) != 0) {
                            r2VarC = x.a.c();
                            i4 &= -113;
                        } else {
                            r2VarC = r2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: uu.a
                                    public final Object invoke() {
                                        return e.f();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function0) objO;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            z2Var3 = null;
                        } else {
                            z2Var3 = z2Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    } else {
                        if (i24 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i3 & 2) != 0) {
                            r2VarC = x.a.c();
                            i4 &= -113;
                        } else {
                            r2VarC = r2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: uu.a
                                    public final Object invoke() {
                                        return e.f();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function0) objO;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            z2Var3 = null;
                        } else {
                            z2Var3 = z2Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    }
                    composerD.J();
                    r2 r2Var111110 = r2VarC;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                    }
                    objO2 = composerD.O();
                    aVar = Composer.a;
                    if (objO2 == aVar.a()) {
                        objO2 = l.a();
                        composerD.I(objO2);
                    }
                    m mVar11117 = (m) objO2;
                    n3VarA = p.a(mVar11117, composerD, 6);
                    n3VarA2 = e0.i.a(mVar11117, composerD, 6);
                    i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    objectRef = new Ref.ObjectRef();
                    i23 = i22;
                    objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    aVar2 = (l2.a) composerD.p(g1.j());
                    if (g(n3VarA)) {
                        i0Var = mapEmptyMap.get("active");
                        objectRef.element = mapEmptyMap3.get("active");
                        i0Var2 = mapEmptyMap2.get("active");
                    } else if (!z6) {
                        i0Var = mapEmptyMap.get("disabled");
                        objectRef.element = mapEmptyMap3.get("disabled");
                        i0Var2 = mapEmptyMap2.get("disabled");
                    } else if (h(n3VarA2)) {
                        i0Var = mapEmptyMap.get("hover");
                        objectRef.element = mapEmptyMap3.get("hover");
                        i0Var2 = mapEmptyMap2.get("hover");
                    }
                    x xVar11117 = x.a;
                    if (i0Var != null) {
                        jC = i0Var.z();
                    } else {
                        jC = k3.a.c();
                    }
                    i0Var3 = i0Var2;
                    i0Var4 = (i0) objectRef.element;
                    if (i0Var4 != null) {
                        j4 = i0Var4.z();
                    } else {
                        j4 = i0.b.j();
                    }
                    w wVarH11117 = xVar11117.h(jC, j4, 0L, composerD, x.l << 9, 4);
                    float fH11117 = u3.h.h(2);
                    if (i0Var3 != null) {
                        jC2 = i0Var3.z();
                    } else {
                        jC2 = k3.a.c();
                    }
                    final long j111111 = jA;
                    t tVarA11117 = u.a(fH11117, jC2);
                    n0.g gVarA11117 = n0.h.a(50);
                    float f11117 = 0;
                    Modifier modifierO11117 = o2.o(modifier4, u3.h.h(f11117), u3.h.h(f11117));
                    if ((i23 & 1879048192) == 536870912) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean zR11117 = z9 | composerD.R(aVar2);
                    if ((i23 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zR11117 | z10;
                    objO3 = composerD.O();
                    if (z11) {
                        objO3 = new Function0() { // from class: uu.b
                            public final Object invoke() {
                                return e.i(z8, aVar2, function2);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function0() { // from class: uu.b
                            public final Object invoke() {
                                return e.i(z8, aVar2, function2);
                            }
                        };
                        composerD.I(objO3);
                    }
                    final String str111111 = str4;
                    final z2 z2Var111110 = z2Var3;
                    modifier3 = modifier4;
                    b0.g((Function0) objO3, modifierO11117, z6, mVar11117, (y) null, gVarA11117, tVarA11117, wVarH11117, r2Var111110, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return e.j(z2Var111110, objectRef, str111111, j111111, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    r2Var3 = r2Var111110;
                    function1 = function2;
                    map4 = mapEmptyMap;
                    map5 = mapEmptyMap3;
                    str3 = str111111;
                    j3 = j111111;
                    z5 = z8;
                    z4 = z6;
                    map6 = mapEmptyMap2;
                    z2Var2 = z2Var3;
                } else {
                    composerD.r();
                    z4 = z;
                    map4 = map;
                    map5 = map3;
                    modifier3 = modifier2;
                    r2Var3 = r2Var2;
                    str3 = str2;
                    j3 = j2;
                    function1 = function0;
                    map6 = map2;
                    z5 = z2;
                    z2Var2 = z2Var;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier111111 = modifier3;
                    d3VarF.a(new Function2() { // from class: uu.d
                        public final Object invoke(Object obj, Object obj2) {
                            return e.k(modifier111111, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 805306368;
            i19 = i3 & Barcode.UPC_E;
            if (i19 != 0) {
                i20 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerD.changed(z2Var)) {
                    i21 = 4;
                } else {
                    i21 = 2;
                }
                i20 = i2 | i21;
            } else {
                i20 = i2;
            }
            if ((i4 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (composerD.g(z3, i4 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i24 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i3 & 2) != 0) {
                        r2VarC = x.a.c();
                        i4 &= -113;
                    } else {
                        r2VarC = r2Var2;
                    }
                    if (i26 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i5 != 0) {
                        jA = v.b.a();
                    } else {
                        jA = j2;
                    }
                    if (i7 != 0) {
                        z6 = true;
                    } else {
                        z6 = z;
                    }
                    if (i9 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function0() { // from class: uu.a
                                public final Object invoke() {
                                    return e.f();
                                }
                            };
                            composerD.I(objO);
                        }
                        function2 = (Function0) objO;
                    } else {
                        function2 = function0;
                    }
                    if (i11 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i13 != 0) {
                        mapEmptyMap2 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap2 = map2;
                    }
                    if (i15 != 0) {
                        mapEmptyMap3 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap3 = map3;
                    }
                    if (i17 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    if (i19 != 0) {
                        z2Var3 = null;
                    } else {
                        z2Var3 = z2Var;
                    }
                    i22 = i4;
                    z8 = z7;
                } else {
                    if (i24 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i3 & 2) != 0) {
                        r2VarC = x.a.c();
                        i4 &= -113;
                    } else {
                        r2VarC = r2Var2;
                    }
                    if (i26 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i5 != 0) {
                        jA = v.b.a();
                    } else {
                        jA = j2;
                    }
                    if (i7 != 0) {
                        z6 = true;
                    } else {
                        z6 = z;
                    }
                    if (i9 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function0() { // from class: uu.a
                                public final Object invoke() {
                                    return e.f();
                                }
                            };
                            composerD.I(objO);
                        }
                        function2 = (Function0) objO;
                    } else {
                        function2 = function0;
                    }
                    if (i11 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i13 != 0) {
                        mapEmptyMap2 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap2 = map2;
                    }
                    if (i15 != 0) {
                        mapEmptyMap3 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap3 = map3;
                    }
                    if (i17 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    if (i19 != 0) {
                        z2Var3 = null;
                    } else {
                        z2Var3 = z2Var;
                    }
                    i22 = i4;
                    z8 = z7;
                }
                composerD.J();
                r2 r2Var111111 = r2VarC;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                }
                objO2 = composerD.O();
                aVar = Composer.a;
                if (objO2 == aVar.a()) {
                    objO2 = l.a();
                    composerD.I(objO2);
                }
                m mVar11118 = (m) objO2;
                n3VarA = p.a(mVar11118, composerD, 6);
                n3VarA2 = e0.i.a(mVar11118, composerD, 6);
                i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                objectRef = new Ref.ObjectRef();
                i23 = i22;
                objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                aVar2 = (l2.a) composerD.p(g1.j());
                if (g(n3VarA)) {
                    i0Var = mapEmptyMap.get("active");
                    objectRef.element = mapEmptyMap3.get("active");
                    i0Var2 = mapEmptyMap2.get("active");
                } else if (!z6) {
                    i0Var = mapEmptyMap.get("disabled");
                    objectRef.element = mapEmptyMap3.get("disabled");
                    i0Var2 = mapEmptyMap2.get("disabled");
                } else if (h(n3VarA2)) {
                    i0Var = mapEmptyMap.get("hover");
                    objectRef.element = mapEmptyMap3.get("hover");
                    i0Var2 = mapEmptyMap2.get("hover");
                }
                x xVar11118 = x.a;
                if (i0Var != null) {
                    jC = i0Var.z();
                } else {
                    jC = k3.a.c();
                }
                i0Var3 = i0Var2;
                i0Var4 = (i0) objectRef.element;
                if (i0Var4 != null) {
                    j4 = i0Var4.z();
                } else {
                    j4 = i0.b.j();
                }
                w wVarH11118 = xVar11118.h(jC, j4, 0L, composerD, x.l << 9, 4);
                float fH11118 = u3.h.h(2);
                if (i0Var3 != null) {
                    jC2 = i0Var3.z();
                } else {
                    jC2 = k3.a.c();
                }
                final long j111112 = jA;
                t tVarA11118 = u.a(fH11118, jC2);
                n0.g gVarA11118 = n0.h.a(50);
                float f11118 = 0;
                Modifier modifierO11118 = o2.o(modifier4, u3.h.h(f11118), u3.h.h(f11118));
                if ((i23 & 1879048192) == 536870912) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean zR11118 = z9 | composerD.R(aVar2);
                if ((i23 & 458752) == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = zR11118 | z10;
                objO3 = composerD.O();
                if (z11) {
                    objO3 = new Function0() { // from class: uu.b
                        public final Object invoke() {
                            return e.i(z8, aVar2, function2);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function0() { // from class: uu.b
                        public final Object invoke() {
                            return e.i(z8, aVar2, function2);
                        }
                    };
                    composerD.I(objO3);
                }
                final String str111112 = str4;
                final z2 z2Var111111 = z2Var3;
                modifier3 = modifier4;
                b0.g((Function0) objO3, modifierO11118, z6, mVar11118, (y) null, gVarA11118, tVarA11118, wVarH11118, r2Var111111, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return e.j(z2Var111111, objectRef, str111112, j111112, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                r2Var3 = r2Var111111;
                function1 = function2;
                map4 = mapEmptyMap;
                map5 = mapEmptyMap3;
                str3 = str111112;
                j3 = j111112;
                z5 = z8;
                z4 = z6;
                map6 = mapEmptyMap2;
                z2Var2 = z2Var3;
            } else {
                composerD.r();
                z4 = z;
                map4 = map;
                map5 = map3;
                modifier3 = modifier2;
                r2Var3 = r2Var2;
                str3 = str2;
                j3 = j2;
                function1 = function0;
                map6 = map2;
                z5 = z2;
                z2Var2 = z2Var;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier111112 = modifier3;
                d3VarF.a(new Function2() { // from class: uu.d
                    public final Object invoke(Object obj, Object obj2) {
                        return e.k(modifier111112, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        j2 = j;
        i7 = i3 & 16;
        if (i7 != 0) {
            if ((i & 24576) == 0) {
                if (composerD.w(z)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            i9 = i3 & 32;
            if (i9 != 0) {
                i4 |= 196608;
            } else if ((i & 196608) == 0) {
                if (composerD.R(function0)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i4 |= i10;
            }
            i11 = i3 & 64;
            if (i11 != 0) {
                i4 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (composerD.R(map)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i4 |= i12;
            }
            i13 = i3 & Barcode.ITF;
            if (i13 != 0) {
                if ((i & 12582912) == 0) {
                    if (composerD.R(map2)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i4 |= i14;
                }
                i15 = i3 & 256;
                if (i15 != 0) {
                    if ((i & 100663296) == 0) {
                        if (composerD.R(map3)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i4 |= i16;
                    }
                    i17 = i3 & Barcode.UPC_A;
                    if (i17 != 0) {
                        if ((i & 805306368) == 0) {
                            if (composerD.w(z2)) {
                                i18 = 536870912;
                            } else {
                                i18 = 268435456;
                            }
                            i4 |= i18;
                        }
                        i19 = i3 & Barcode.UPC_E;
                        if (i19 != 0) {
                            i20 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (composerD.changed(z2Var)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i2 | i21;
                        } else {
                            i20 = i2;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (composerD.g(z3, i4 & 1)) {
                            composerD.S();
                            if ((i & 1) != 0) {
                                if (i24 != 0) {
                                    modifier4 = Modifier.a;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i3 & 2) != 0) {
                                    r2VarC = x.a.c();
                                    i4 &= -113;
                                } else {
                                    r2VarC = r2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.a.a()) {
                                        objO = new Function0() { // from class: uu.a
                                            public final Object invoke() {
                                                return e.f();
                                            }
                                        };
                                        composerD.I(objO);
                                    }
                                    function2 = (Function0) objO;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    z2Var3 = null;
                                } else {
                                    z2Var3 = z2Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            } else {
                                if (i24 != 0) {
                                    modifier4 = Modifier.a;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i3 & 2) != 0) {
                                    r2VarC = x.a.c();
                                    i4 &= -113;
                                } else {
                                    r2VarC = r2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.a.a()) {
                                        objO = new Function0() { // from class: uu.a
                                            public final Object invoke() {
                                                return e.f();
                                            }
                                        };
                                        composerD.I(objO);
                                    }
                                    function2 = (Function0) objO;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    z2Var3 = null;
                                } else {
                                    z2Var3 = z2Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            }
                            composerD.J();
                            r2 r2Var111112 = r2VarC;
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                            }
                            objO2 = composerD.O();
                            aVar = Composer.a;
                            if (objO2 == aVar.a()) {
                                objO2 = l.a();
                                composerD.I(objO2);
                            }
                            m mVar11119 = (m) objO2;
                            n3VarA = p.a(mVar11119, composerD, 6);
                            n3VarA2 = e0.i.a(mVar11119, composerD, 6);
                            i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            objectRef = new Ref.ObjectRef();
                            i23 = i22;
                            objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                            aVar2 = (l2.a) composerD.p(g1.j());
                            if (g(n3VarA)) {
                                i0Var = mapEmptyMap.get("active");
                                objectRef.element = mapEmptyMap3.get("active");
                                i0Var2 = mapEmptyMap2.get("active");
                            } else if (!z6) {
                                i0Var = mapEmptyMap.get("disabled");
                                objectRef.element = mapEmptyMap3.get("disabled");
                                i0Var2 = mapEmptyMap2.get("disabled");
                            } else if (h(n3VarA2)) {
                                i0Var = mapEmptyMap.get("hover");
                                objectRef.element = mapEmptyMap3.get("hover");
                                i0Var2 = mapEmptyMap2.get("hover");
                            }
                            x xVar11119 = x.a;
                            if (i0Var != null) {
                                jC = i0Var.z();
                            } else {
                                jC = k3.a.c();
                            }
                            i0Var3 = i0Var2;
                            i0Var4 = (i0) objectRef.element;
                            if (i0Var4 != null) {
                                j4 = i0Var4.z();
                            } else {
                                j4 = i0.b.j();
                            }
                            w wVarH11119 = xVar11119.h(jC, j4, 0L, composerD, x.l << 9, 4);
                            float fH11119 = u3.h.h(2);
                            if (i0Var3 != null) {
                                jC2 = i0Var3.z();
                            } else {
                                jC2 = k3.a.c();
                            }
                            final long j111113 = jA;
                            t tVarA11119 = u.a(fH11119, jC2);
                            n0.g gVarA11119 = n0.h.a(50);
                            float f11119 = 0;
                            Modifier modifierO11119 = o2.o(modifier4, u3.h.h(f11119), u3.h.h(f11119));
                            if ((i23 & 1879048192) == 536870912) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            boolean zR11119 = z9 | composerD.R(aVar2);
                            if ((i23 & 458752) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = zR11119 | z10;
                            objO3 = composerD.O();
                            if (z11) {
                                objO3 = new Function0() { // from class: uu.b
                                    public final Object invoke() {
                                        return e.i(z8, aVar2, function2);
                                    }
                                };
                                composerD.I(objO3);
                            } else {
                                objO3 = new Function0() { // from class: uu.b
                                    public final Object invoke() {
                                        return e.i(z8, aVar2, function2);
                                    }
                                };
                                composerD.I(objO3);
                            }
                            final String str111113 = str4;
                            final z2 z2Var111112 = z2Var3;
                            modifier3 = modifier4;
                            b0.g((Function0) objO3, modifierO11119, z6, mVar11119, (y) null, gVarA11119, tVarA11119, wVarH11119, r2Var111112, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return e.j(z2Var111112, objectRef, str111113, j111113, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            r2Var3 = r2Var111112;
                            function1 = function2;
                            map4 = mapEmptyMap;
                            map5 = mapEmptyMap3;
                            str3 = str111113;
                            j3 = j111113;
                            z5 = z8;
                            z4 = z6;
                            map6 = mapEmptyMap2;
                            z2Var2 = z2Var3;
                        } else {
                            composerD.r();
                            z4 = z;
                            map4 = map;
                            map5 = map3;
                            modifier3 = modifier2;
                            r2Var3 = r2Var2;
                            str3 = str2;
                            j3 = j2;
                            function1 = function0;
                            map6 = map2;
                            z5 = z2;
                            z2Var2 = z2Var;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            final Modifier modifier111113 = modifier3;
                            d3VarF.a(new Function2() { // from class: uu.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return e.k(modifier111113, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 805306368;
                    i19 = i3 & Barcode.UPC_E;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerD.changed(z2Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (composerD.g(z3, i4 & 1)) {
                        composerD.S();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        composerD.J();
                        r2 r2Var111113 = r2VarC;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objO2 = composerD.O();
                        aVar = Composer.a;
                        if (objO2 == aVar.a()) {
                            objO2 = l.a();
                            composerD.I(objO2);
                        }
                        m mVar111110 = (m) objO2;
                        n3VarA = p.a(mVar111110, composerD, 6);
                        n3VarA2 = e0.i.a(mVar111110, composerD, 6);
                        i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        aVar2 = (l2.a) composerD.p(g1.j());
                        if (g(n3VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(n3VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        x xVar111110 = x.a;
                        if (i0Var != null) {
                            jC = i0Var.z();
                        } else {
                            jC = k3.a.c();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            j4 = i0Var4.z();
                        } else {
                            j4 = i0.b.j();
                        }
                        w wVarH111110 = xVar111110.h(jC, j4, 0L, composerD, x.l << 9, 4);
                        float fH111110 = u3.h.h(2);
                        if (i0Var3 != null) {
                            jC2 = i0Var3.z();
                        } else {
                            jC2 = k3.a.c();
                        }
                        final long j111114 = jA;
                        t tVarA111110 = u.a(fH111110, jC2);
                        n0.g gVarA111110 = n0.h.a(50);
                        float f111110 = 0;
                        Modifier modifierO111110 = o2.o(modifier4, u3.h.h(f111110), u3.h.h(f111110));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zR111110 = z9 | composerD.R(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zR111110 | z10;
                        objO3 = composerD.O();
                        if (z11) {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        }
                        final String str111114 = str4;
                        final z2 z2Var111113 = z2Var3;
                        modifier3 = modifier4;
                        b0.g((Function0) objO3, modifierO111110, z6, mVar111110, (y) null, gVarA111110, tVarA111110, wVarH111110, r2Var111113, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return e.j(z2Var111113, objectRef, str111114, j111114, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        r2Var3 = r2Var111113;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str111114;
                        j3 = j111114;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        z2Var2 = z2Var3;
                    } else {
                        composerD.r();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        modifier3 = modifier2;
                        r2Var3 = r2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        z2Var2 = z2Var;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier111114 = modifier3;
                        d3VarF.a(new Function2() { // from class: uu.d
                            public final Object invoke(Object obj, Object obj2) {
                                return e.k(modifier111114, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 100663296;
                i17 = i3 & Barcode.UPC_A;
                if (i17 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerD.w(z2)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i4 |= i18;
                    }
                    i19 = i3 & Barcode.UPC_E;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerD.changed(z2Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (composerD.g(z3, i4 & 1)) {
                        composerD.S();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        composerD.J();
                        r2 r2Var111114 = r2VarC;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objO2 = composerD.O();
                        aVar = Composer.a;
                        if (objO2 == aVar.a()) {
                            objO2 = l.a();
                            composerD.I(objO2);
                        }
                        m mVar111111 = (m) objO2;
                        n3VarA = p.a(mVar111111, composerD, 6);
                        n3VarA2 = e0.i.a(mVar111111, composerD, 6);
                        i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        aVar2 = (l2.a) composerD.p(g1.j());
                        if (g(n3VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(n3VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        x xVar111111 = x.a;
                        if (i0Var != null) {
                            jC = i0Var.z();
                        } else {
                            jC = k3.a.c();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            j4 = i0Var4.z();
                        } else {
                            j4 = i0.b.j();
                        }
                        w wVarH111111 = xVar111111.h(jC, j4, 0L, composerD, x.l << 9, 4);
                        float fH111111 = u3.h.h(2);
                        if (i0Var3 != null) {
                            jC2 = i0Var3.z();
                        } else {
                            jC2 = k3.a.c();
                        }
                        final long j111115 = jA;
                        t tVarA111111 = u.a(fH111111, jC2);
                        n0.g gVarA111111 = n0.h.a(50);
                        float f111111 = 0;
                        Modifier modifierO111111 = o2.o(modifier4, u3.h.h(f111111), u3.h.h(f111111));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zR111111 = z9 | composerD.R(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zR111111 | z10;
                        objO3 = composerD.O();
                        if (z11) {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        }
                        final String str111115 = str4;
                        final z2 z2Var111114 = z2Var3;
                        modifier3 = modifier4;
                        b0.g((Function0) objO3, modifierO111111, z6, mVar111111, (y) null, gVarA111111, tVarA111111, wVarH111111, r2Var111114, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return e.j(z2Var111114, objectRef, str111115, j111115, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        r2Var3 = r2Var111114;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str111115;
                        j3 = j111115;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        z2Var2 = z2Var3;
                    } else {
                        composerD.r();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        modifier3 = modifier2;
                        r2Var3 = r2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        z2Var2 = z2Var;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier111115 = modifier3;
                        d3VarF.a(new Function2() { // from class: uu.d
                            public final Object invoke(Object obj, Object obj2) {
                                return e.k(modifier111115, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                i19 = i3 & Barcode.UPC_E;
                if (i19 != 0) {
                    i20 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerD.changed(z2Var)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i2 | i21;
                } else {
                    i20 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (composerD.g(z3, i4 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0) {
                        if (i24 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i3 & 2) != 0) {
                            r2VarC = x.a.c();
                            i4 &= -113;
                        } else {
                            r2VarC = r2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: uu.a
                                    public final Object invoke() {
                                        return e.f();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function0) objO;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            z2Var3 = null;
                        } else {
                            z2Var3 = z2Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    } else {
                        if (i24 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i3 & 2) != 0) {
                            r2VarC = x.a.c();
                            i4 &= -113;
                        } else {
                            r2VarC = r2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: uu.a
                                    public final Object invoke() {
                                        return e.f();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function0) objO;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            z2Var3 = null;
                        } else {
                            z2Var3 = z2Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    }
                    composerD.J();
                    r2 r2Var111115 = r2VarC;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                    }
                    objO2 = composerD.O();
                    aVar = Composer.a;
                    if (objO2 == aVar.a()) {
                        objO2 = l.a();
                        composerD.I(objO2);
                    }
                    m mVar111112 = (m) objO2;
                    n3VarA = p.a(mVar111112, composerD, 6);
                    n3VarA2 = e0.i.a(mVar111112, composerD, 6);
                    i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    objectRef = new Ref.ObjectRef();
                    i23 = i22;
                    objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    aVar2 = (l2.a) composerD.p(g1.j());
                    if (g(n3VarA)) {
                        i0Var = mapEmptyMap.get("active");
                        objectRef.element = mapEmptyMap3.get("active");
                        i0Var2 = mapEmptyMap2.get("active");
                    } else if (!z6) {
                        i0Var = mapEmptyMap.get("disabled");
                        objectRef.element = mapEmptyMap3.get("disabled");
                        i0Var2 = mapEmptyMap2.get("disabled");
                    } else if (h(n3VarA2)) {
                        i0Var = mapEmptyMap.get("hover");
                        objectRef.element = mapEmptyMap3.get("hover");
                        i0Var2 = mapEmptyMap2.get("hover");
                    }
                    x xVar111112 = x.a;
                    if (i0Var != null) {
                        jC = i0Var.z();
                    } else {
                        jC = k3.a.c();
                    }
                    i0Var3 = i0Var2;
                    i0Var4 = (i0) objectRef.element;
                    if (i0Var4 != null) {
                        j4 = i0Var4.z();
                    } else {
                        j4 = i0.b.j();
                    }
                    w wVarH111112 = xVar111112.h(jC, j4, 0L, composerD, x.l << 9, 4);
                    float fH111112 = u3.h.h(2);
                    if (i0Var3 != null) {
                        jC2 = i0Var3.z();
                    } else {
                        jC2 = k3.a.c();
                    }
                    final long j111116 = jA;
                    t tVarA111112 = u.a(fH111112, jC2);
                    n0.g gVarA111112 = n0.h.a(50);
                    float f111112 = 0;
                    Modifier modifierO111112 = o2.o(modifier4, u3.h.h(f111112), u3.h.h(f111112));
                    if ((i23 & 1879048192) == 536870912) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean zR111112 = z9 | composerD.R(aVar2);
                    if ((i23 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zR111112 | z10;
                    objO3 = composerD.O();
                    if (z11) {
                        objO3 = new Function0() { // from class: uu.b
                            public final Object invoke() {
                                return e.i(z8, aVar2, function2);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function0() { // from class: uu.b
                            public final Object invoke() {
                                return e.i(z8, aVar2, function2);
                            }
                        };
                        composerD.I(objO3);
                    }
                    final String str111116 = str4;
                    final z2 z2Var111115 = z2Var3;
                    modifier3 = modifier4;
                    b0.g((Function0) objO3, modifierO111112, z6, mVar111112, (y) null, gVarA111112, tVarA111112, wVarH111112, r2Var111115, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return e.j(z2Var111115, objectRef, str111116, j111116, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    r2Var3 = r2Var111115;
                    function1 = function2;
                    map4 = mapEmptyMap;
                    map5 = mapEmptyMap3;
                    str3 = str111116;
                    j3 = j111116;
                    z5 = z8;
                    z4 = z6;
                    map6 = mapEmptyMap2;
                    z2Var2 = z2Var3;
                } else {
                    composerD.r();
                    z4 = z;
                    map4 = map;
                    map5 = map3;
                    modifier3 = modifier2;
                    r2Var3 = r2Var2;
                    str3 = str2;
                    j3 = j2;
                    function1 = function0;
                    map6 = map2;
                    z5 = z2;
                    z2Var2 = z2Var;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier111116 = modifier3;
                    d3VarF.a(new Function2() { // from class: uu.d
                        public final Object invoke(Object obj, Object obj2) {
                            return e.k(modifier111116, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 12582912;
            i15 = i3 & 256;
            if (i15 != 0) {
                if ((i & 100663296) == 0) {
                    if (composerD.R(map3)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i4 |= i16;
                }
                i17 = i3 & Barcode.UPC_A;
                if (i17 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerD.w(z2)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i4 |= i18;
                    }
                    i19 = i3 & Barcode.UPC_E;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerD.changed(z2Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (composerD.g(z3, i4 & 1)) {
                        composerD.S();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        composerD.J();
                        r2 r2Var111116 = r2VarC;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objO2 = composerD.O();
                        aVar = Composer.a;
                        if (objO2 == aVar.a()) {
                            objO2 = l.a();
                            composerD.I(objO2);
                        }
                        m mVar111113 = (m) objO2;
                        n3VarA = p.a(mVar111113, composerD, 6);
                        n3VarA2 = e0.i.a(mVar111113, composerD, 6);
                        i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        aVar2 = (l2.a) composerD.p(g1.j());
                        if (g(n3VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(n3VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        x xVar111113 = x.a;
                        if (i0Var != null) {
                            jC = i0Var.z();
                        } else {
                            jC = k3.a.c();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            j4 = i0Var4.z();
                        } else {
                            j4 = i0.b.j();
                        }
                        w wVarH111113 = xVar111113.h(jC, j4, 0L, composerD, x.l << 9, 4);
                        float fH111113 = u3.h.h(2);
                        if (i0Var3 != null) {
                            jC2 = i0Var3.z();
                        } else {
                            jC2 = k3.a.c();
                        }
                        final long j111117 = jA;
                        t tVarA111113 = u.a(fH111113, jC2);
                        n0.g gVarA111113 = n0.h.a(50);
                        float f111113 = 0;
                        Modifier modifierO111113 = o2.o(modifier4, u3.h.h(f111113), u3.h.h(f111113));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zR111113 = z9 | composerD.R(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zR111113 | z10;
                        objO3 = composerD.O();
                        if (z11) {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        }
                        final String str111117 = str4;
                        final z2 z2Var111116 = z2Var3;
                        modifier3 = modifier4;
                        b0.g((Function0) objO3, modifierO111113, z6, mVar111113, (y) null, gVarA111113, tVarA111113, wVarH111113, r2Var111116, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return e.j(z2Var111116, objectRef, str111117, j111117, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        r2Var3 = r2Var111116;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str111117;
                        j3 = j111117;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        z2Var2 = z2Var3;
                    } else {
                        composerD.r();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        modifier3 = modifier2;
                        r2Var3 = r2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        z2Var2 = z2Var;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier111117 = modifier3;
                        d3VarF.a(new Function2() { // from class: uu.d
                            public final Object invoke(Object obj, Object obj2) {
                                return e.k(modifier111117, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                i19 = i3 & Barcode.UPC_E;
                if (i19 != 0) {
                    i20 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerD.changed(z2Var)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i2 | i21;
                } else {
                    i20 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (composerD.g(z3, i4 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0) {
                        if (i24 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i3 & 2) != 0) {
                            r2VarC = x.a.c();
                            i4 &= -113;
                        } else {
                            r2VarC = r2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: uu.a
                                    public final Object invoke() {
                                        return e.f();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function0) objO;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            z2Var3 = null;
                        } else {
                            z2Var3 = z2Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    } else {
                        if (i24 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i3 & 2) != 0) {
                            r2VarC = x.a.c();
                            i4 &= -113;
                        } else {
                            r2VarC = r2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: uu.a
                                    public final Object invoke() {
                                        return e.f();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function0) objO;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            z2Var3 = null;
                        } else {
                            z2Var3 = z2Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    }
                    composerD.J();
                    r2 r2Var111117 = r2VarC;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                    }
                    objO2 = composerD.O();
                    aVar = Composer.a;
                    if (objO2 == aVar.a()) {
                        objO2 = l.a();
                        composerD.I(objO2);
                    }
                    m mVar111114 = (m) objO2;
                    n3VarA = p.a(mVar111114, composerD, 6);
                    n3VarA2 = e0.i.a(mVar111114, composerD, 6);
                    i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    objectRef = new Ref.ObjectRef();
                    i23 = i22;
                    objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    aVar2 = (l2.a) composerD.p(g1.j());
                    if (g(n3VarA)) {
                        i0Var = mapEmptyMap.get("active");
                        objectRef.element = mapEmptyMap3.get("active");
                        i0Var2 = mapEmptyMap2.get("active");
                    } else if (!z6) {
                        i0Var = mapEmptyMap.get("disabled");
                        objectRef.element = mapEmptyMap3.get("disabled");
                        i0Var2 = mapEmptyMap2.get("disabled");
                    } else if (h(n3VarA2)) {
                        i0Var = mapEmptyMap.get("hover");
                        objectRef.element = mapEmptyMap3.get("hover");
                        i0Var2 = mapEmptyMap2.get("hover");
                    }
                    x xVar111114 = x.a;
                    if (i0Var != null) {
                        jC = i0Var.z();
                    } else {
                        jC = k3.a.c();
                    }
                    i0Var3 = i0Var2;
                    i0Var4 = (i0) objectRef.element;
                    if (i0Var4 != null) {
                        j4 = i0Var4.z();
                    } else {
                        j4 = i0.b.j();
                    }
                    w wVarH111114 = xVar111114.h(jC, j4, 0L, composerD, x.l << 9, 4);
                    float fH111114 = u3.h.h(2);
                    if (i0Var3 != null) {
                        jC2 = i0Var3.z();
                    } else {
                        jC2 = k3.a.c();
                    }
                    final long j111118 = jA;
                    t tVarA111114 = u.a(fH111114, jC2);
                    n0.g gVarA111114 = n0.h.a(50);
                    float f111114 = 0;
                    Modifier modifierO111114 = o2.o(modifier4, u3.h.h(f111114), u3.h.h(f111114));
                    if ((i23 & 1879048192) == 536870912) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean zR111114 = z9 | composerD.R(aVar2);
                    if ((i23 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zR111114 | z10;
                    objO3 = composerD.O();
                    if (z11) {
                        objO3 = new Function0() { // from class: uu.b
                            public final Object invoke() {
                                return e.i(z8, aVar2, function2);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function0() { // from class: uu.b
                            public final Object invoke() {
                                return e.i(z8, aVar2, function2);
                            }
                        };
                        composerD.I(objO3);
                    }
                    final String str111118 = str4;
                    final z2 z2Var111117 = z2Var3;
                    modifier3 = modifier4;
                    b0.g((Function0) objO3, modifierO111114, z6, mVar111114, (y) null, gVarA111114, tVarA111114, wVarH111114, r2Var111117, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return e.j(z2Var111117, objectRef, str111118, j111118, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    r2Var3 = r2Var111117;
                    function1 = function2;
                    map4 = mapEmptyMap;
                    map5 = mapEmptyMap3;
                    str3 = str111118;
                    j3 = j111118;
                    z5 = z8;
                    z4 = z6;
                    map6 = mapEmptyMap2;
                    z2Var2 = z2Var3;
                } else {
                    composerD.r();
                    z4 = z;
                    map4 = map;
                    map5 = map3;
                    modifier3 = modifier2;
                    r2Var3 = r2Var2;
                    str3 = str2;
                    j3 = j2;
                    function1 = function0;
                    map6 = map2;
                    z5 = z2;
                    z2Var2 = z2Var;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier111118 = modifier3;
                    d3VarF.a(new Function2() { // from class: uu.d
                        public final Object invoke(Object obj, Object obj2) {
                            return e.k(modifier111118, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 100663296;
            i17 = i3 & Barcode.UPC_A;
            if (i17 != 0) {
                if ((i & 805306368) == 0) {
                    if (composerD.w(z2)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i4 |= i18;
                }
                i19 = i3 & Barcode.UPC_E;
                if (i19 != 0) {
                    i20 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerD.changed(z2Var)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i2 | i21;
                } else {
                    i20 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (composerD.g(z3, i4 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0) {
                        if (i24 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i3 & 2) != 0) {
                            r2VarC = x.a.c();
                            i4 &= -113;
                        } else {
                            r2VarC = r2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: uu.a
                                    public final Object invoke() {
                                        return e.f();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function0) objO;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            z2Var3 = null;
                        } else {
                            z2Var3 = z2Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    } else {
                        if (i24 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i3 & 2) != 0) {
                            r2VarC = x.a.c();
                            i4 &= -113;
                        } else {
                            r2VarC = r2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: uu.a
                                    public final Object invoke() {
                                        return e.f();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function0) objO;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            z2Var3 = null;
                        } else {
                            z2Var3 = z2Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    }
                    composerD.J();
                    r2 r2Var111118 = r2VarC;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                    }
                    objO2 = composerD.O();
                    aVar = Composer.a;
                    if (objO2 == aVar.a()) {
                        objO2 = l.a();
                        composerD.I(objO2);
                    }
                    m mVar111115 = (m) objO2;
                    n3VarA = p.a(mVar111115, composerD, 6);
                    n3VarA2 = e0.i.a(mVar111115, composerD, 6);
                    i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    objectRef = new Ref.ObjectRef();
                    i23 = i22;
                    objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    aVar2 = (l2.a) composerD.p(g1.j());
                    if (g(n3VarA)) {
                        i0Var = mapEmptyMap.get("active");
                        objectRef.element = mapEmptyMap3.get("active");
                        i0Var2 = mapEmptyMap2.get("active");
                    } else if (!z6) {
                        i0Var = mapEmptyMap.get("disabled");
                        objectRef.element = mapEmptyMap3.get("disabled");
                        i0Var2 = mapEmptyMap2.get("disabled");
                    } else if (h(n3VarA2)) {
                        i0Var = mapEmptyMap.get("hover");
                        objectRef.element = mapEmptyMap3.get("hover");
                        i0Var2 = mapEmptyMap2.get("hover");
                    }
                    x xVar111115 = x.a;
                    if (i0Var != null) {
                        jC = i0Var.z();
                    } else {
                        jC = k3.a.c();
                    }
                    i0Var3 = i0Var2;
                    i0Var4 = (i0) objectRef.element;
                    if (i0Var4 != null) {
                        j4 = i0Var4.z();
                    } else {
                        j4 = i0.b.j();
                    }
                    w wVarH111115 = xVar111115.h(jC, j4, 0L, composerD, x.l << 9, 4);
                    float fH111115 = u3.h.h(2);
                    if (i0Var3 != null) {
                        jC2 = i0Var3.z();
                    } else {
                        jC2 = k3.a.c();
                    }
                    final long j111119 = jA;
                    t tVarA111115 = u.a(fH111115, jC2);
                    n0.g gVarA111115 = n0.h.a(50);
                    float f111115 = 0;
                    Modifier modifierO111115 = o2.o(modifier4, u3.h.h(f111115), u3.h.h(f111115));
                    if ((i23 & 1879048192) == 536870912) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean zR111115 = z9 | composerD.R(aVar2);
                    if ((i23 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zR111115 | z10;
                    objO3 = composerD.O();
                    if (z11) {
                        objO3 = new Function0() { // from class: uu.b
                            public final Object invoke() {
                                return e.i(z8, aVar2, function2);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function0() { // from class: uu.b
                            public final Object invoke() {
                                return e.i(z8, aVar2, function2);
                            }
                        };
                        composerD.I(objO3);
                    }
                    final String str111119 = str4;
                    final z2 z2Var111118 = z2Var3;
                    modifier3 = modifier4;
                    b0.g((Function0) objO3, modifierO111115, z6, mVar111115, (y) null, gVarA111115, tVarA111115, wVarH111115, r2Var111118, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return e.j(z2Var111118, objectRef, str111119, j111119, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    r2Var3 = r2Var111118;
                    function1 = function2;
                    map4 = mapEmptyMap;
                    map5 = mapEmptyMap3;
                    str3 = str111119;
                    j3 = j111119;
                    z5 = z8;
                    z4 = z6;
                    map6 = mapEmptyMap2;
                    z2Var2 = z2Var3;
                } else {
                    composerD.r();
                    z4 = z;
                    map4 = map;
                    map5 = map3;
                    modifier3 = modifier2;
                    r2Var3 = r2Var2;
                    str3 = str2;
                    j3 = j2;
                    function1 = function0;
                    map6 = map2;
                    z5 = z2;
                    z2Var2 = z2Var;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier111119 = modifier3;
                    d3VarF.a(new Function2() { // from class: uu.d
                        public final Object invoke(Object obj, Object obj2) {
                            return e.k(modifier111119, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 805306368;
            i19 = i3 & Barcode.UPC_E;
            if (i19 != 0) {
                i20 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerD.changed(z2Var)) {
                    i21 = 4;
                } else {
                    i21 = 2;
                }
                i20 = i2 | i21;
            } else {
                i20 = i2;
            }
            if ((i4 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (composerD.g(z3, i4 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i24 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i3 & 2) != 0) {
                        r2VarC = x.a.c();
                        i4 &= -113;
                    } else {
                        r2VarC = r2Var2;
                    }
                    if (i26 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i5 != 0) {
                        jA = v.b.a();
                    } else {
                        jA = j2;
                    }
                    if (i7 != 0) {
                        z6 = true;
                    } else {
                        z6 = z;
                    }
                    if (i9 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function0() { // from class: uu.a
                                public final Object invoke() {
                                    return e.f();
                                }
                            };
                            composerD.I(objO);
                        }
                        function2 = (Function0) objO;
                    } else {
                        function2 = function0;
                    }
                    if (i11 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i13 != 0) {
                        mapEmptyMap2 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap2 = map2;
                    }
                    if (i15 != 0) {
                        mapEmptyMap3 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap3 = map3;
                    }
                    if (i17 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    if (i19 != 0) {
                        z2Var3 = null;
                    } else {
                        z2Var3 = z2Var;
                    }
                    i22 = i4;
                    z8 = z7;
                } else {
                    if (i24 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i3 & 2) != 0) {
                        r2VarC = x.a.c();
                        i4 &= -113;
                    } else {
                        r2VarC = r2Var2;
                    }
                    if (i26 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i5 != 0) {
                        jA = v.b.a();
                    } else {
                        jA = j2;
                    }
                    if (i7 != 0) {
                        z6 = true;
                    } else {
                        z6 = z;
                    }
                    if (i9 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function0() { // from class: uu.a
                                public final Object invoke() {
                                    return e.f();
                                }
                            };
                            composerD.I(objO);
                        }
                        function2 = (Function0) objO;
                    } else {
                        function2 = function0;
                    }
                    if (i11 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i13 != 0) {
                        mapEmptyMap2 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap2 = map2;
                    }
                    if (i15 != 0) {
                        mapEmptyMap3 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap3 = map3;
                    }
                    if (i17 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    if (i19 != 0) {
                        z2Var3 = null;
                    } else {
                        z2Var3 = z2Var;
                    }
                    i22 = i4;
                    z8 = z7;
                }
                composerD.J();
                r2 r2Var111119 = r2VarC;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                }
                objO2 = composerD.O();
                aVar = Composer.a;
                if (objO2 == aVar.a()) {
                    objO2 = l.a();
                    composerD.I(objO2);
                }
                m mVar111116 = (m) objO2;
                n3VarA = p.a(mVar111116, composerD, 6);
                n3VarA2 = e0.i.a(mVar111116, composerD, 6);
                i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                objectRef = new Ref.ObjectRef();
                i23 = i22;
                objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                aVar2 = (l2.a) composerD.p(g1.j());
                if (g(n3VarA)) {
                    i0Var = mapEmptyMap.get("active");
                    objectRef.element = mapEmptyMap3.get("active");
                    i0Var2 = mapEmptyMap2.get("active");
                } else if (!z6) {
                    i0Var = mapEmptyMap.get("disabled");
                    objectRef.element = mapEmptyMap3.get("disabled");
                    i0Var2 = mapEmptyMap2.get("disabled");
                } else if (h(n3VarA2)) {
                    i0Var = mapEmptyMap.get("hover");
                    objectRef.element = mapEmptyMap3.get("hover");
                    i0Var2 = mapEmptyMap2.get("hover");
                }
                x xVar111116 = x.a;
                if (i0Var != null) {
                    jC = i0Var.z();
                } else {
                    jC = k3.a.c();
                }
                i0Var3 = i0Var2;
                i0Var4 = (i0) objectRef.element;
                if (i0Var4 != null) {
                    j4 = i0Var4.z();
                } else {
                    j4 = i0.b.j();
                }
                w wVarH111116 = xVar111116.h(jC, j4, 0L, composerD, x.l << 9, 4);
                float fH111116 = u3.h.h(2);
                if (i0Var3 != null) {
                    jC2 = i0Var3.z();
                } else {
                    jC2 = k3.a.c();
                }
                final long j1111110 = jA;
                t tVarA111116 = u.a(fH111116, jC2);
                n0.g gVarA111116 = n0.h.a(50);
                float f111116 = 0;
                Modifier modifierO111116 = o2.o(modifier4, u3.h.h(f111116), u3.h.h(f111116));
                if ((i23 & 1879048192) == 536870912) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean zR111116 = z9 | composerD.R(aVar2);
                if ((i23 & 458752) == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = zR111116 | z10;
                objO3 = composerD.O();
                if (z11) {
                    objO3 = new Function0() { // from class: uu.b
                        public final Object invoke() {
                            return e.i(z8, aVar2, function2);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function0() { // from class: uu.b
                        public final Object invoke() {
                            return e.i(z8, aVar2, function2);
                        }
                    };
                    composerD.I(objO3);
                }
                final String str1111110 = str4;
                final z2 z2Var111119 = z2Var3;
                modifier3 = modifier4;
                b0.g((Function0) objO3, modifierO111116, z6, mVar111116, (y) null, gVarA111116, tVarA111116, wVarH111116, r2Var111119, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return e.j(z2Var111119, objectRef, str1111110, j1111110, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                r2Var3 = r2Var111119;
                function1 = function2;
                map4 = mapEmptyMap;
                map5 = mapEmptyMap3;
                str3 = str1111110;
                j3 = j1111110;
                z5 = z8;
                z4 = z6;
                map6 = mapEmptyMap2;
                z2Var2 = z2Var3;
            } else {
                composerD.r();
                z4 = z;
                map4 = map;
                map5 = map3;
                modifier3 = modifier2;
                r2Var3 = r2Var2;
                str3 = str2;
                j3 = j2;
                function1 = function0;
                map6 = map2;
                z5 = z2;
                z2Var2 = z2Var;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier1111110 = modifier3;
                d3VarF.a(new Function2() { // from class: uu.d
                    public final Object invoke(Object obj, Object obj2) {
                        return e.k(modifier1111110, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 24576;
        i9 = i3 & 32;
        if (i9 != 0) {
            i4 |= 196608;
        } else if ((i & 196608) == 0) {
            if (composerD.R(function0)) {
                i10 = 131072;
            } else {
                i10 = 65536;
            }
            i4 |= i10;
        }
        i11 = i3 & 64;
        if (i11 != 0) {
            i4 |= 1572864;
        } else if ((i & 1572864) == 0) {
            if (composerD.R(map)) {
                i12 = 1048576;
            } else {
                i12 = 524288;
            }
            i4 |= i12;
        }
        i13 = i3 & Barcode.ITF;
        if (i13 != 0) {
            if ((i & 12582912) == 0) {
                if (composerD.R(map2)) {
                    i14 = 8388608;
                } else {
                    i14 = 4194304;
                }
                i4 |= i14;
            }
            i15 = i3 & 256;
            if (i15 != 0) {
                if ((i & 100663296) == 0) {
                    if (composerD.R(map3)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i4 |= i16;
                }
                i17 = i3 & Barcode.UPC_A;
                if (i17 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerD.w(z2)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i4 |= i18;
                    }
                    i19 = i3 & Barcode.UPC_E;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerD.changed(z2Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (composerD.g(z3, i4 & 1)) {
                        composerD.S();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i3 & 2) != 0) {
                                r2VarC = x.a.c();
                                i4 &= -113;
                            } else {
                                r2VarC = r2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.a
                                        public final Object invoke() {
                                            return e.f();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function0) objO;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        composerD.J();
                        r2 r2Var1111110 = r2VarC;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objO2 = composerD.O();
                        aVar = Composer.a;
                        if (objO2 == aVar.a()) {
                            objO2 = l.a();
                            composerD.I(objO2);
                        }
                        m mVar111117 = (m) objO2;
                        n3VarA = p.a(mVar111117, composerD, 6);
                        n3VarA2 = e0.i.a(mVar111117, composerD, 6);
                        i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                        aVar2 = (l2.a) composerD.p(g1.j());
                        if (g(n3VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(n3VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        x xVar111117 = x.a;
                        if (i0Var != null) {
                            jC = i0Var.z();
                        } else {
                            jC = k3.a.c();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            j4 = i0Var4.z();
                        } else {
                            j4 = i0.b.j();
                        }
                        w wVarH111117 = xVar111117.h(jC, j4, 0L, composerD, x.l << 9, 4);
                        float fH111117 = u3.h.h(2);
                        if (i0Var3 != null) {
                            jC2 = i0Var3.z();
                        } else {
                            jC2 = k3.a.c();
                        }
                        final long j1111111 = jA;
                        t tVarA111117 = u.a(fH111117, jC2);
                        n0.g gVarA111117 = n0.h.a(50);
                        float f111117 = 0;
                        Modifier modifierO111117 = o2.o(modifier4, u3.h.h(f111117), u3.h.h(f111117));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zR111117 = z9 | composerD.R(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zR111117 | z10;
                        objO3 = composerD.O();
                        if (z11) {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function0() { // from class: uu.b
                                public final Object invoke() {
                                    return e.i(z8, aVar2, function2);
                                }
                            };
                            composerD.I(objO3);
                        }
                        final String str1111111 = str4;
                        final z2 z2Var1111110 = z2Var3;
                        modifier3 = modifier4;
                        b0.g((Function0) objO3, modifierO111117, z6, mVar111117, (y) null, gVarA111117, tVarA111117, wVarH111117, r2Var1111110, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return e.j(z2Var1111110, objectRef, str1111111, j1111111, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        r2Var3 = r2Var1111110;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str1111111;
                        j3 = j1111111;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        z2Var2 = z2Var3;
                    } else {
                        composerD.r();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        modifier3 = modifier2;
                        r2Var3 = r2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        z2Var2 = z2Var;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier1111111 = modifier3;
                        d3VarF.a(new Function2() { // from class: uu.d
                            public final Object invoke(Object obj, Object obj2) {
                                return e.k(modifier1111111, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                i19 = i3 & Barcode.UPC_E;
                if (i19 != 0) {
                    i20 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerD.changed(z2Var)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i2 | i21;
                } else {
                    i20 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (composerD.g(z3, i4 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0) {
                        if (i24 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i3 & 2) != 0) {
                            r2VarC = x.a.c();
                            i4 &= -113;
                        } else {
                            r2VarC = r2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: uu.a
                                    public final Object invoke() {
                                        return e.f();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function0) objO;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            z2Var3 = null;
                        } else {
                            z2Var3 = z2Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    } else {
                        if (i24 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i3 & 2) != 0) {
                            r2VarC = x.a.c();
                            i4 &= -113;
                        } else {
                            r2VarC = r2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: uu.a
                                    public final Object invoke() {
                                        return e.f();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function0) objO;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            z2Var3 = null;
                        } else {
                            z2Var3 = z2Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    }
                    composerD.J();
                    r2 r2Var1111111 = r2VarC;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                    }
                    objO2 = composerD.O();
                    aVar = Composer.a;
                    if (objO2 == aVar.a()) {
                        objO2 = l.a();
                        composerD.I(objO2);
                    }
                    m mVar111118 = (m) objO2;
                    n3VarA = p.a(mVar111118, composerD, 6);
                    n3VarA2 = e0.i.a(mVar111118, composerD, 6);
                    i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    objectRef = new Ref.ObjectRef();
                    i23 = i22;
                    objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    aVar2 = (l2.a) composerD.p(g1.j());
                    if (g(n3VarA)) {
                        i0Var = mapEmptyMap.get("active");
                        objectRef.element = mapEmptyMap3.get("active");
                        i0Var2 = mapEmptyMap2.get("active");
                    } else if (!z6) {
                        i0Var = mapEmptyMap.get("disabled");
                        objectRef.element = mapEmptyMap3.get("disabled");
                        i0Var2 = mapEmptyMap2.get("disabled");
                    } else if (h(n3VarA2)) {
                        i0Var = mapEmptyMap.get("hover");
                        objectRef.element = mapEmptyMap3.get("hover");
                        i0Var2 = mapEmptyMap2.get("hover");
                    }
                    x xVar111118 = x.a;
                    if (i0Var != null) {
                        jC = i0Var.z();
                    } else {
                        jC = k3.a.c();
                    }
                    i0Var3 = i0Var2;
                    i0Var4 = (i0) objectRef.element;
                    if (i0Var4 != null) {
                        j4 = i0Var4.z();
                    } else {
                        j4 = i0.b.j();
                    }
                    w wVarH111118 = xVar111118.h(jC, j4, 0L, composerD, x.l << 9, 4);
                    float fH111118 = u3.h.h(2);
                    if (i0Var3 != null) {
                        jC2 = i0Var3.z();
                    } else {
                        jC2 = k3.a.c();
                    }
                    final long j1111112 = jA;
                    t tVarA111118 = u.a(fH111118, jC2);
                    n0.g gVarA111118 = n0.h.a(50);
                    float f111118 = 0;
                    Modifier modifierO111118 = o2.o(modifier4, u3.h.h(f111118), u3.h.h(f111118));
                    if ((i23 & 1879048192) == 536870912) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean zR111118 = z9 | composerD.R(aVar2);
                    if ((i23 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zR111118 | z10;
                    objO3 = composerD.O();
                    if (z11) {
                        objO3 = new Function0() { // from class: uu.b
                            public final Object invoke() {
                                return e.i(z8, aVar2, function2);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function0() { // from class: uu.b
                            public final Object invoke() {
                                return e.i(z8, aVar2, function2);
                            }
                        };
                        composerD.I(objO3);
                    }
                    final String str1111112 = str4;
                    final z2 z2Var1111111 = z2Var3;
                    modifier3 = modifier4;
                    b0.g((Function0) objO3, modifierO111118, z6, mVar111118, (y) null, gVarA111118, tVarA111118, wVarH111118, r2Var1111111, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return e.j(z2Var1111111, objectRef, str1111112, j1111112, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    r2Var3 = r2Var1111111;
                    function1 = function2;
                    map4 = mapEmptyMap;
                    map5 = mapEmptyMap3;
                    str3 = str1111112;
                    j3 = j1111112;
                    z5 = z8;
                    z4 = z6;
                    map6 = mapEmptyMap2;
                    z2Var2 = z2Var3;
                } else {
                    composerD.r();
                    z4 = z;
                    map4 = map;
                    map5 = map3;
                    modifier3 = modifier2;
                    r2Var3 = r2Var2;
                    str3 = str2;
                    j3 = j2;
                    function1 = function0;
                    map6 = map2;
                    z5 = z2;
                    z2Var2 = z2Var;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier1111112 = modifier3;
                    d3VarF.a(new Function2() { // from class: uu.d
                        public final Object invoke(Object obj, Object obj2) {
                            return e.k(modifier1111112, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 100663296;
            i17 = i3 & Barcode.UPC_A;
            if (i17 != 0) {
                if ((i & 805306368) == 0) {
                    if (composerD.w(z2)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i4 |= i18;
                }
                i19 = i3 & Barcode.UPC_E;
                if (i19 != 0) {
                    i20 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerD.changed(z2Var)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i2 | i21;
                } else {
                    i20 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (composerD.g(z3, i4 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0) {
                        if (i24 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i3 & 2) != 0) {
                            r2VarC = x.a.c();
                            i4 &= -113;
                        } else {
                            r2VarC = r2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: uu.a
                                    public final Object invoke() {
                                        return e.f();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function0) objO;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            z2Var3 = null;
                        } else {
                            z2Var3 = z2Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    } else {
                        if (i24 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i3 & 2) != 0) {
                            r2VarC = x.a.c();
                            i4 &= -113;
                        } else {
                            r2VarC = r2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: uu.a
                                    public final Object invoke() {
                                        return e.f();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function0) objO;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            z2Var3 = null;
                        } else {
                            z2Var3 = z2Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    }
                    composerD.J();
                    r2 r2Var1111112 = r2VarC;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                    }
                    objO2 = composerD.O();
                    aVar = Composer.a;
                    if (objO2 == aVar.a()) {
                        objO2 = l.a();
                        composerD.I(objO2);
                    }
                    m mVar111119 = (m) objO2;
                    n3VarA = p.a(mVar111119, composerD, 6);
                    n3VarA2 = e0.i.a(mVar111119, composerD, 6);
                    i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    objectRef = new Ref.ObjectRef();
                    i23 = i22;
                    objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    aVar2 = (l2.a) composerD.p(g1.j());
                    if (g(n3VarA)) {
                        i0Var = mapEmptyMap.get("active");
                        objectRef.element = mapEmptyMap3.get("active");
                        i0Var2 = mapEmptyMap2.get("active");
                    } else if (!z6) {
                        i0Var = mapEmptyMap.get("disabled");
                        objectRef.element = mapEmptyMap3.get("disabled");
                        i0Var2 = mapEmptyMap2.get("disabled");
                    } else if (h(n3VarA2)) {
                        i0Var = mapEmptyMap.get("hover");
                        objectRef.element = mapEmptyMap3.get("hover");
                        i0Var2 = mapEmptyMap2.get("hover");
                    }
                    x xVar111119 = x.a;
                    if (i0Var != null) {
                        jC = i0Var.z();
                    } else {
                        jC = k3.a.c();
                    }
                    i0Var3 = i0Var2;
                    i0Var4 = (i0) objectRef.element;
                    if (i0Var4 != null) {
                        j4 = i0Var4.z();
                    } else {
                        j4 = i0.b.j();
                    }
                    w wVarH111119 = xVar111119.h(jC, j4, 0L, composerD, x.l << 9, 4);
                    float fH111119 = u3.h.h(2);
                    if (i0Var3 != null) {
                        jC2 = i0Var3.z();
                    } else {
                        jC2 = k3.a.c();
                    }
                    final long j1111113 = jA;
                    t tVarA111119 = u.a(fH111119, jC2);
                    n0.g gVarA111119 = n0.h.a(50);
                    float f111119 = 0;
                    Modifier modifierO111119 = o2.o(modifier4, u3.h.h(f111119), u3.h.h(f111119));
                    if ((i23 & 1879048192) == 536870912) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean zR111119 = z9 | composerD.R(aVar2);
                    if ((i23 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zR111119 | z10;
                    objO3 = composerD.O();
                    if (z11) {
                        objO3 = new Function0() { // from class: uu.b
                            public final Object invoke() {
                                return e.i(z8, aVar2, function2);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function0() { // from class: uu.b
                            public final Object invoke() {
                                return e.i(z8, aVar2, function2);
                            }
                        };
                        composerD.I(objO3);
                    }
                    final String str1111113 = str4;
                    final z2 z2Var1111112 = z2Var3;
                    modifier3 = modifier4;
                    b0.g((Function0) objO3, modifierO111119, z6, mVar111119, (y) null, gVarA111119, tVarA111119, wVarH111119, r2Var1111112, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return e.j(z2Var1111112, objectRef, str1111113, j1111113, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    r2Var3 = r2Var1111112;
                    function1 = function2;
                    map4 = mapEmptyMap;
                    map5 = mapEmptyMap3;
                    str3 = str1111113;
                    j3 = j1111113;
                    z5 = z8;
                    z4 = z6;
                    map6 = mapEmptyMap2;
                    z2Var2 = z2Var3;
                } else {
                    composerD.r();
                    z4 = z;
                    map4 = map;
                    map5 = map3;
                    modifier3 = modifier2;
                    r2Var3 = r2Var2;
                    str3 = str2;
                    j3 = j2;
                    function1 = function0;
                    map6 = map2;
                    z5 = z2;
                    z2Var2 = z2Var;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier1111113 = modifier3;
                    d3VarF.a(new Function2() { // from class: uu.d
                        public final Object invoke(Object obj, Object obj2) {
                            return e.k(modifier1111113, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 805306368;
            i19 = i3 & Barcode.UPC_E;
            if (i19 != 0) {
                i20 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerD.changed(z2Var)) {
                    i21 = 4;
                } else {
                    i21 = 2;
                }
                i20 = i2 | i21;
            } else {
                i20 = i2;
            }
            if ((i4 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (composerD.g(z3, i4 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i24 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i3 & 2) != 0) {
                        r2VarC = x.a.c();
                        i4 &= -113;
                    } else {
                        r2VarC = r2Var2;
                    }
                    if (i26 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i5 != 0) {
                        jA = v.b.a();
                    } else {
                        jA = j2;
                    }
                    if (i7 != 0) {
                        z6 = true;
                    } else {
                        z6 = z;
                    }
                    if (i9 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function0() { // from class: uu.a
                                public final Object invoke() {
                                    return e.f();
                                }
                            };
                            composerD.I(objO);
                        }
                        function2 = (Function0) objO;
                    } else {
                        function2 = function0;
                    }
                    if (i11 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i13 != 0) {
                        mapEmptyMap2 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap2 = map2;
                    }
                    if (i15 != 0) {
                        mapEmptyMap3 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap3 = map3;
                    }
                    if (i17 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    if (i19 != 0) {
                        z2Var3 = null;
                    } else {
                        z2Var3 = z2Var;
                    }
                    i22 = i4;
                    z8 = z7;
                } else {
                    if (i24 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i3 & 2) != 0) {
                        r2VarC = x.a.c();
                        i4 &= -113;
                    } else {
                        r2VarC = r2Var2;
                    }
                    if (i26 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i5 != 0) {
                        jA = v.b.a();
                    } else {
                        jA = j2;
                    }
                    if (i7 != 0) {
                        z6 = true;
                    } else {
                        z6 = z;
                    }
                    if (i9 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function0() { // from class: uu.a
                                public final Object invoke() {
                                    return e.f();
                                }
                            };
                            composerD.I(objO);
                        }
                        function2 = (Function0) objO;
                    } else {
                        function2 = function0;
                    }
                    if (i11 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i13 != 0) {
                        mapEmptyMap2 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap2 = map2;
                    }
                    if (i15 != 0) {
                        mapEmptyMap3 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap3 = map3;
                    }
                    if (i17 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    if (i19 != 0) {
                        z2Var3 = null;
                    } else {
                        z2Var3 = z2Var;
                    }
                    i22 = i4;
                    z8 = z7;
                }
                composerD.J();
                r2 r2Var1111113 = r2VarC;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                }
                objO2 = composerD.O();
                aVar = Composer.a;
                if (objO2 == aVar.a()) {
                    objO2 = l.a();
                    composerD.I(objO2);
                }
                m mVar1111110 = (m) objO2;
                n3VarA = p.a(mVar1111110, composerD, 6);
                n3VarA2 = e0.i.a(mVar1111110, composerD, 6);
                i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                objectRef = new Ref.ObjectRef();
                i23 = i22;
                objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                aVar2 = (l2.a) composerD.p(g1.j());
                if (g(n3VarA)) {
                    i0Var = mapEmptyMap.get("active");
                    objectRef.element = mapEmptyMap3.get("active");
                    i0Var2 = mapEmptyMap2.get("active");
                } else if (!z6) {
                    i0Var = mapEmptyMap.get("disabled");
                    objectRef.element = mapEmptyMap3.get("disabled");
                    i0Var2 = mapEmptyMap2.get("disabled");
                } else if (h(n3VarA2)) {
                    i0Var = mapEmptyMap.get("hover");
                    objectRef.element = mapEmptyMap3.get("hover");
                    i0Var2 = mapEmptyMap2.get("hover");
                }
                x xVar1111110 = x.a;
                if (i0Var != null) {
                    jC = i0Var.z();
                } else {
                    jC = k3.a.c();
                }
                i0Var3 = i0Var2;
                i0Var4 = (i0) objectRef.element;
                if (i0Var4 != null) {
                    j4 = i0Var4.z();
                } else {
                    j4 = i0.b.j();
                }
                w wVarH1111110 = xVar1111110.h(jC, j4, 0L, composerD, x.l << 9, 4);
                float fH1111110 = u3.h.h(2);
                if (i0Var3 != null) {
                    jC2 = i0Var3.z();
                } else {
                    jC2 = k3.a.c();
                }
                final long j1111114 = jA;
                t tVarA1111110 = u.a(fH1111110, jC2);
                n0.g gVarA1111110 = n0.h.a(50);
                float f1111110 = 0;
                Modifier modifierO1111110 = o2.o(modifier4, u3.h.h(f1111110), u3.h.h(f1111110));
                if ((i23 & 1879048192) == 536870912) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean zR1111110 = z9 | composerD.R(aVar2);
                if ((i23 & 458752) == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = zR1111110 | z10;
                objO3 = composerD.O();
                if (z11) {
                    objO3 = new Function0() { // from class: uu.b
                        public final Object invoke() {
                            return e.i(z8, aVar2, function2);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function0() { // from class: uu.b
                        public final Object invoke() {
                            return e.i(z8, aVar2, function2);
                        }
                    };
                    composerD.I(objO3);
                }
                final String str1111114 = str4;
                final z2 z2Var1111113 = z2Var3;
                modifier3 = modifier4;
                b0.g((Function0) objO3, modifierO1111110, z6, mVar1111110, (y) null, gVarA1111110, tVarA1111110, wVarH1111110, r2Var1111113, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return e.j(z2Var1111113, objectRef, str1111114, j1111114, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                r2Var3 = r2Var1111113;
                function1 = function2;
                map4 = mapEmptyMap;
                map5 = mapEmptyMap3;
                str3 = str1111114;
                j3 = j1111114;
                z5 = z8;
                z4 = z6;
                map6 = mapEmptyMap2;
                z2Var2 = z2Var3;
            } else {
                composerD.r();
                z4 = z;
                map4 = map;
                map5 = map3;
                modifier3 = modifier2;
                r2Var3 = r2Var2;
                str3 = str2;
                j3 = j2;
                function1 = function0;
                map6 = map2;
                z5 = z2;
                z2Var2 = z2Var;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier1111114 = modifier3;
                d3VarF.a(new Function2() { // from class: uu.d
                    public final Object invoke(Object obj, Object obj2) {
                        return e.k(modifier1111114, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 12582912;
        i15 = i3 & 256;
        if (i15 != 0) {
            if ((i & 100663296) == 0) {
                if (composerD.R(map3)) {
                    i16 = 67108864;
                } else {
                    i16 = 33554432;
                }
                i4 |= i16;
            }
            i17 = i3 & Barcode.UPC_A;
            if (i17 != 0) {
                if ((i & 805306368) == 0) {
                    if (composerD.w(z2)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i4 |= i18;
                }
                i19 = i3 & Barcode.UPC_E;
                if (i19 != 0) {
                    i20 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerD.changed(z2Var)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i2 | i21;
                } else {
                    i20 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (composerD.g(z3, i4 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0) {
                        if (i24 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i3 & 2) != 0) {
                            r2VarC = x.a.c();
                            i4 &= -113;
                        } else {
                            r2VarC = r2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: uu.a
                                    public final Object invoke() {
                                        return e.f();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function0) objO;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            z2Var3 = null;
                        } else {
                            z2Var3 = z2Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    } else {
                        if (i24 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i3 & 2) != 0) {
                            r2VarC = x.a.c();
                            i4 &= -113;
                        } else {
                            r2VarC = r2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: uu.a
                                    public final Object invoke() {
                                        return e.f();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function0) objO;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            z2Var3 = null;
                        } else {
                            z2Var3 = z2Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    }
                    composerD.J();
                    r2 r2Var1111114 = r2VarC;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                    }
                    objO2 = composerD.O();
                    aVar = Composer.a;
                    if (objO2 == aVar.a()) {
                        objO2 = l.a();
                        composerD.I(objO2);
                    }
                    m mVar1111111 = (m) objO2;
                    n3VarA = p.a(mVar1111111, composerD, 6);
                    n3VarA2 = e0.i.a(mVar1111111, composerD, 6);
                    i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    objectRef = new Ref.ObjectRef();
                    i23 = i22;
                    objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                    aVar2 = (l2.a) composerD.p(g1.j());
                    if (g(n3VarA)) {
                        i0Var = mapEmptyMap.get("active");
                        objectRef.element = mapEmptyMap3.get("active");
                        i0Var2 = mapEmptyMap2.get("active");
                    } else if (!z6) {
                        i0Var = mapEmptyMap.get("disabled");
                        objectRef.element = mapEmptyMap3.get("disabled");
                        i0Var2 = mapEmptyMap2.get("disabled");
                    } else if (h(n3VarA2)) {
                        i0Var = mapEmptyMap.get("hover");
                        objectRef.element = mapEmptyMap3.get("hover");
                        i0Var2 = mapEmptyMap2.get("hover");
                    }
                    x xVar1111111 = x.a;
                    if (i0Var != null) {
                        jC = i0Var.z();
                    } else {
                        jC = k3.a.c();
                    }
                    i0Var3 = i0Var2;
                    i0Var4 = (i0) objectRef.element;
                    if (i0Var4 != null) {
                        j4 = i0Var4.z();
                    } else {
                        j4 = i0.b.j();
                    }
                    w wVarH1111111 = xVar1111111.h(jC, j4, 0L, composerD, x.l << 9, 4);
                    float fH1111111 = u3.h.h(2);
                    if (i0Var3 != null) {
                        jC2 = i0Var3.z();
                    } else {
                        jC2 = k3.a.c();
                    }
                    final long j1111115 = jA;
                    t tVarA1111111 = u.a(fH1111111, jC2);
                    n0.g gVarA1111111 = n0.h.a(50);
                    float f1111111 = 0;
                    Modifier modifierO1111111 = o2.o(modifier4, u3.h.h(f1111111), u3.h.h(f1111111));
                    if ((i23 & 1879048192) == 536870912) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean zR1111111 = z9 | composerD.R(aVar2);
                    if ((i23 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zR1111111 | z10;
                    objO3 = composerD.O();
                    if (z11) {
                        objO3 = new Function0() { // from class: uu.b
                            public final Object invoke() {
                                return e.i(z8, aVar2, function2);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function0() { // from class: uu.b
                            public final Object invoke() {
                                return e.i(z8, aVar2, function2);
                            }
                        };
                        composerD.I(objO3);
                    }
                    final String str1111115 = str4;
                    final z2 z2Var1111114 = z2Var3;
                    modifier3 = modifier4;
                    b0.g((Function0) objO3, modifierO1111111, z6, mVar1111111, (y) null, gVarA1111111, tVarA1111111, wVarH1111111, r2Var1111114, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return e.j(z2Var1111114, objectRef, str1111115, j1111115, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    r2Var3 = r2Var1111114;
                    function1 = function2;
                    map4 = mapEmptyMap;
                    map5 = mapEmptyMap3;
                    str3 = str1111115;
                    j3 = j1111115;
                    z5 = z8;
                    z4 = z6;
                    map6 = mapEmptyMap2;
                    z2Var2 = z2Var3;
                } else {
                    composerD.r();
                    z4 = z;
                    map4 = map;
                    map5 = map3;
                    modifier3 = modifier2;
                    r2Var3 = r2Var2;
                    str3 = str2;
                    j3 = j2;
                    function1 = function0;
                    map6 = map2;
                    z5 = z2;
                    z2Var2 = z2Var;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier1111115 = modifier3;
                    d3VarF.a(new Function2() { // from class: uu.d
                        public final Object invoke(Object obj, Object obj2) {
                            return e.k(modifier1111115, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 805306368;
            i19 = i3 & Barcode.UPC_E;
            if (i19 != 0) {
                i20 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerD.changed(z2Var)) {
                    i21 = 4;
                } else {
                    i21 = 2;
                }
                i20 = i2 | i21;
            } else {
                i20 = i2;
            }
            if ((i4 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (composerD.g(z3, i4 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i24 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i3 & 2) != 0) {
                        r2VarC = x.a.c();
                        i4 &= -113;
                    } else {
                        r2VarC = r2Var2;
                    }
                    if (i26 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i5 != 0) {
                        jA = v.b.a();
                    } else {
                        jA = j2;
                    }
                    if (i7 != 0) {
                        z6 = true;
                    } else {
                        z6 = z;
                    }
                    if (i9 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function0() { // from class: uu.a
                                public final Object invoke() {
                                    return e.f();
                                }
                            };
                            composerD.I(objO);
                        }
                        function2 = (Function0) objO;
                    } else {
                        function2 = function0;
                    }
                    if (i11 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i13 != 0) {
                        mapEmptyMap2 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap2 = map2;
                    }
                    if (i15 != 0) {
                        mapEmptyMap3 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap3 = map3;
                    }
                    if (i17 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    if (i19 != 0) {
                        z2Var3 = null;
                    } else {
                        z2Var3 = z2Var;
                    }
                    i22 = i4;
                    z8 = z7;
                } else {
                    if (i24 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i3 & 2) != 0) {
                        r2VarC = x.a.c();
                        i4 &= -113;
                    } else {
                        r2VarC = r2Var2;
                    }
                    if (i26 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i5 != 0) {
                        jA = v.b.a();
                    } else {
                        jA = j2;
                    }
                    if (i7 != 0) {
                        z6 = true;
                    } else {
                        z6 = z;
                    }
                    if (i9 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function0() { // from class: uu.a
                                public final Object invoke() {
                                    return e.f();
                                }
                            };
                            composerD.I(objO);
                        }
                        function2 = (Function0) objO;
                    } else {
                        function2 = function0;
                    }
                    if (i11 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i13 != 0) {
                        mapEmptyMap2 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap2 = map2;
                    }
                    if (i15 != 0) {
                        mapEmptyMap3 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap3 = map3;
                    }
                    if (i17 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    if (i19 != 0) {
                        z2Var3 = null;
                    } else {
                        z2Var3 = z2Var;
                    }
                    i22 = i4;
                    z8 = z7;
                }
                composerD.J();
                r2 r2Var1111115 = r2VarC;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                }
                objO2 = composerD.O();
                aVar = Composer.a;
                if (objO2 == aVar.a()) {
                    objO2 = l.a();
                    composerD.I(objO2);
                }
                m mVar1111112 = (m) objO2;
                n3VarA = p.a(mVar1111112, composerD, 6);
                n3VarA2 = e0.i.a(mVar1111112, composerD, 6);
                i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                objectRef = new Ref.ObjectRef();
                i23 = i22;
                objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                aVar2 = (l2.a) composerD.p(g1.j());
                if (g(n3VarA)) {
                    i0Var = mapEmptyMap.get("active");
                    objectRef.element = mapEmptyMap3.get("active");
                    i0Var2 = mapEmptyMap2.get("active");
                } else if (!z6) {
                    i0Var = mapEmptyMap.get("disabled");
                    objectRef.element = mapEmptyMap3.get("disabled");
                    i0Var2 = mapEmptyMap2.get("disabled");
                } else if (h(n3VarA2)) {
                    i0Var = mapEmptyMap.get("hover");
                    objectRef.element = mapEmptyMap3.get("hover");
                    i0Var2 = mapEmptyMap2.get("hover");
                }
                x xVar1111112 = x.a;
                if (i0Var != null) {
                    jC = i0Var.z();
                } else {
                    jC = k3.a.c();
                }
                i0Var3 = i0Var2;
                i0Var4 = (i0) objectRef.element;
                if (i0Var4 != null) {
                    j4 = i0Var4.z();
                } else {
                    j4 = i0.b.j();
                }
                w wVarH1111112 = xVar1111112.h(jC, j4, 0L, composerD, x.l << 9, 4);
                float fH1111112 = u3.h.h(2);
                if (i0Var3 != null) {
                    jC2 = i0Var3.z();
                } else {
                    jC2 = k3.a.c();
                }
                final long j1111116 = jA;
                t tVarA1111112 = u.a(fH1111112, jC2);
                n0.g gVarA1111112 = n0.h.a(50);
                float f1111112 = 0;
                Modifier modifierO1111112 = o2.o(modifier4, u3.h.h(f1111112), u3.h.h(f1111112));
                if ((i23 & 1879048192) == 536870912) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean zR1111112 = z9 | composerD.R(aVar2);
                if ((i23 & 458752) == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = zR1111112 | z10;
                objO3 = composerD.O();
                if (z11) {
                    objO3 = new Function0() { // from class: uu.b
                        public final Object invoke() {
                            return e.i(z8, aVar2, function2);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function0() { // from class: uu.b
                        public final Object invoke() {
                            return e.i(z8, aVar2, function2);
                        }
                    };
                    composerD.I(objO3);
                }
                final String str1111116 = str4;
                final z2 z2Var1111115 = z2Var3;
                modifier3 = modifier4;
                b0.g((Function0) objO3, modifierO1111112, z6, mVar1111112, (y) null, gVarA1111112, tVarA1111112, wVarH1111112, r2Var1111115, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return e.j(z2Var1111115, objectRef, str1111116, j1111116, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                r2Var3 = r2Var1111115;
                function1 = function2;
                map4 = mapEmptyMap;
                map5 = mapEmptyMap3;
                str3 = str1111116;
                j3 = j1111116;
                z5 = z8;
                z4 = z6;
                map6 = mapEmptyMap2;
                z2Var2 = z2Var3;
            } else {
                composerD.r();
                z4 = z;
                map4 = map;
                map5 = map3;
                modifier3 = modifier2;
                r2Var3 = r2Var2;
                str3 = str2;
                j3 = j2;
                function1 = function0;
                map6 = map2;
                z5 = z2;
                z2Var2 = z2Var;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier1111116 = modifier3;
                d3VarF.a(new Function2() { // from class: uu.d
                    public final Object invoke(Object obj, Object obj2) {
                        return e.k(modifier1111116, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 100663296;
        i17 = i3 & Barcode.UPC_A;
        if (i17 != 0) {
            if ((i & 805306368) == 0) {
                if (composerD.w(z2)) {
                    i18 = 536870912;
                } else {
                    i18 = 268435456;
                }
                i4 |= i18;
            }
            i19 = i3 & Barcode.UPC_E;
            if (i19 != 0) {
                i20 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerD.changed(z2Var)) {
                    i21 = 4;
                } else {
                    i21 = 2;
                }
                i20 = i2 | i21;
            } else {
                i20 = i2;
            }
            if ((i4 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (composerD.g(z3, i4 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i24 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i3 & 2) != 0) {
                        r2VarC = x.a.c();
                        i4 &= -113;
                    } else {
                        r2VarC = r2Var2;
                    }
                    if (i26 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i5 != 0) {
                        jA = v.b.a();
                    } else {
                        jA = j2;
                    }
                    if (i7 != 0) {
                        z6 = true;
                    } else {
                        z6 = z;
                    }
                    if (i9 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function0() { // from class: uu.a
                                public final Object invoke() {
                                    return e.f();
                                }
                            };
                            composerD.I(objO);
                        }
                        function2 = (Function0) objO;
                    } else {
                        function2 = function0;
                    }
                    if (i11 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i13 != 0) {
                        mapEmptyMap2 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap2 = map2;
                    }
                    if (i15 != 0) {
                        mapEmptyMap3 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap3 = map3;
                    }
                    if (i17 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    if (i19 != 0) {
                        z2Var3 = null;
                    } else {
                        z2Var3 = z2Var;
                    }
                    i22 = i4;
                    z8 = z7;
                } else {
                    if (i24 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i3 & 2) != 0) {
                        r2VarC = x.a.c();
                        i4 &= -113;
                    } else {
                        r2VarC = r2Var2;
                    }
                    if (i26 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i5 != 0) {
                        jA = v.b.a();
                    } else {
                        jA = j2;
                    }
                    if (i7 != 0) {
                        z6 = true;
                    } else {
                        z6 = z;
                    }
                    if (i9 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function0() { // from class: uu.a
                                public final Object invoke() {
                                    return e.f();
                                }
                            };
                            composerD.I(objO);
                        }
                        function2 = (Function0) objO;
                    } else {
                        function2 = function0;
                    }
                    if (i11 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i13 != 0) {
                        mapEmptyMap2 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap2 = map2;
                    }
                    if (i15 != 0) {
                        mapEmptyMap3 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap3 = map3;
                    }
                    if (i17 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    if (i19 != 0) {
                        z2Var3 = null;
                    } else {
                        z2Var3 = z2Var;
                    }
                    i22 = i4;
                    z8 = z7;
                }
                composerD.J();
                r2 r2Var1111116 = r2VarC;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                }
                objO2 = composerD.O();
                aVar = Composer.a;
                if (objO2 == aVar.a()) {
                    objO2 = l.a();
                    composerD.I(objO2);
                }
                m mVar1111113 = (m) objO2;
                n3VarA = p.a(mVar1111113, composerD, 6);
                n3VarA2 = e0.i.a(mVar1111113, composerD, 6);
                i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                objectRef = new Ref.ObjectRef();
                i23 = i22;
                objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
                aVar2 = (l2.a) composerD.p(g1.j());
                if (g(n3VarA)) {
                    i0Var = mapEmptyMap.get("active");
                    objectRef.element = mapEmptyMap3.get("active");
                    i0Var2 = mapEmptyMap2.get("active");
                } else if (!z6) {
                    i0Var = mapEmptyMap.get("disabled");
                    objectRef.element = mapEmptyMap3.get("disabled");
                    i0Var2 = mapEmptyMap2.get("disabled");
                } else if (h(n3VarA2)) {
                    i0Var = mapEmptyMap.get("hover");
                    objectRef.element = mapEmptyMap3.get("hover");
                    i0Var2 = mapEmptyMap2.get("hover");
                }
                x xVar1111113 = x.a;
                if (i0Var != null) {
                    jC = i0Var.z();
                } else {
                    jC = k3.a.c();
                }
                i0Var3 = i0Var2;
                i0Var4 = (i0) objectRef.element;
                if (i0Var4 != null) {
                    j4 = i0Var4.z();
                } else {
                    j4 = i0.b.j();
                }
                w wVarH1111113 = xVar1111113.h(jC, j4, 0L, composerD, x.l << 9, 4);
                float fH1111113 = u3.h.h(2);
                if (i0Var3 != null) {
                    jC2 = i0Var3.z();
                } else {
                    jC2 = k3.a.c();
                }
                final long j1111117 = jA;
                t tVarA1111113 = u.a(fH1111113, jC2);
                n0.g gVarA1111113 = n0.h.a(50);
                float f1111113 = 0;
                Modifier modifierO1111113 = o2.o(modifier4, u3.h.h(f1111113), u3.h.h(f1111113));
                if ((i23 & 1879048192) == 536870912) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean zR1111113 = z9 | composerD.R(aVar2);
                if ((i23 & 458752) == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = zR1111113 | z10;
                objO3 = composerD.O();
                if (z11) {
                    objO3 = new Function0() { // from class: uu.b
                        public final Object invoke() {
                            return e.i(z8, aVar2, function2);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function0() { // from class: uu.b
                        public final Object invoke() {
                            return e.i(z8, aVar2, function2);
                        }
                    };
                    composerD.I(objO3);
                }
                final String str1111117 = str4;
                final z2 z2Var1111116 = z2Var3;
                modifier3 = modifier4;
                b0.g((Function0) objO3, modifierO1111113, z6, mVar1111113, (y) null, gVarA1111113, tVarA1111113, wVarH1111113, r2Var1111116, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return e.j(z2Var1111116, objectRef, str1111117, j1111117, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                r2Var3 = r2Var1111116;
                function1 = function2;
                map4 = mapEmptyMap;
                map5 = mapEmptyMap3;
                str3 = str1111117;
                j3 = j1111117;
                z5 = z8;
                z4 = z6;
                map6 = mapEmptyMap2;
                z2Var2 = z2Var3;
            } else {
                composerD.r();
                z4 = z;
                map4 = map;
                map5 = map3;
                modifier3 = modifier2;
                r2Var3 = r2Var2;
                str3 = str2;
                j3 = j2;
                function1 = function0;
                map6 = map2;
                z5 = z2;
                z2Var2 = z2Var;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier1111117 = modifier3;
                d3VarF.a(new Function2() { // from class: uu.d
                    public final Object invoke(Object obj, Object obj2) {
                        return e.k(modifier1111117, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 805306368;
        i19 = i3 & Barcode.UPC_E;
        if (i19 != 0) {
            i20 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            if (composerD.changed(z2Var)) {
                i21 = 4;
            } else {
                i21 = 2;
            }
            i20 = i2 | i21;
        } else {
            i20 = i2;
        }
        if ((i4 & 306783379) == 306783378) {
            z3 = true;
        } else {
            z3 = true;
        }
        if (composerD.g(z3, i4 & 1)) {
            composerD.S();
            if ((i & 1) != 0) {
                if (i24 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if ((i3 & 2) != 0) {
                    r2VarC = x.a.c();
                    i4 &= -113;
                } else {
                    r2VarC = r2Var2;
                }
                if (i26 != 0) {
                    str4 = "";
                } else {
                    str4 = str2;
                }
                if (i5 != 0) {
                    jA = v.b.a();
                } else {
                    jA = j2;
                }
                if (i7 != 0) {
                    z6 = true;
                } else {
                    z6 = z;
                }
                if (i9 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function0() { // from class: uu.a
                            public final Object invoke() {
                                return e.f();
                            }
                        };
                        composerD.I(objO);
                    }
                    function2 = (Function0) objO;
                } else {
                    function2 = function0;
                }
                if (i11 != 0) {
                    mapEmptyMap = MapsKt.emptyMap();
                } else {
                    mapEmptyMap = map;
                }
                if (i13 != 0) {
                    mapEmptyMap2 = MapsKt.emptyMap();
                } else {
                    mapEmptyMap2 = map2;
                }
                if (i15 != 0) {
                    mapEmptyMap3 = MapsKt.emptyMap();
                } else {
                    mapEmptyMap3 = map3;
                }
                if (i17 != 0) {
                    z7 = false;
                } else {
                    z7 = z2;
                }
                if (i19 != 0) {
                    z2Var3 = null;
                } else {
                    z2Var3 = z2Var;
                }
                i22 = i4;
                z8 = z7;
            } else {
                if (i24 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if ((i3 & 2) != 0) {
                    r2VarC = x.a.c();
                    i4 &= -113;
                } else {
                    r2VarC = r2Var2;
                }
                if (i26 != 0) {
                    str4 = "";
                } else {
                    str4 = str2;
                }
                if (i5 != 0) {
                    jA = v.b.a();
                } else {
                    jA = j2;
                }
                if (i7 != 0) {
                    z6 = true;
                } else {
                    z6 = z;
                }
                if (i9 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function0() { // from class: uu.a
                            public final Object invoke() {
                                return e.f();
                            }
                        };
                        composerD.I(objO);
                    }
                    function2 = (Function0) objO;
                } else {
                    function2 = function0;
                }
                if (i11 != 0) {
                    mapEmptyMap = MapsKt.emptyMap();
                } else {
                    mapEmptyMap = map;
                }
                if (i13 != 0) {
                    mapEmptyMap2 = MapsKt.emptyMap();
                } else {
                    mapEmptyMap2 = map2;
                }
                if (i15 != 0) {
                    mapEmptyMap3 = MapsKt.emptyMap();
                } else {
                    mapEmptyMap3 = map3;
                }
                if (i17 != 0) {
                    z7 = false;
                } else {
                    z7 = z2;
                }
                if (i19 != 0) {
                    z2Var3 = null;
                } else {
                    z2Var3 = z2Var;
                }
                i22 = i4;
                z8 = z7;
            }
            composerD.J();
            r2 r2Var1111117 = r2VarC;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
            }
            objO2 = composerD.O();
            aVar = Composer.a;
            if (objO2 == aVar.a()) {
                objO2 = l.a();
                composerD.I(objO2);
            }
            m mVar1111114 = (m) objO2;
            n3VarA = p.a(mVar1111114, composerD, 6);
            n3VarA2 = e0.i.a(mVar1111114, composerD, 6);
            i0Var = mapEmptyMap.get(OneIDSCALPController.USE_VERSION_DEFAULT);
            objectRef = new Ref.ObjectRef();
            i23 = i22;
            objectRef.element = mapEmptyMap3.get(OneIDSCALPController.USE_VERSION_DEFAULT);
            i0Var2 = mapEmptyMap2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
            aVar2 = (l2.a) composerD.p(g1.j());
            if (g(n3VarA)) {
                i0Var = mapEmptyMap.get("active");
                objectRef.element = mapEmptyMap3.get("active");
                i0Var2 = mapEmptyMap2.get("active");
            } else if (!z6) {
                i0Var = mapEmptyMap.get("disabled");
                objectRef.element = mapEmptyMap3.get("disabled");
                i0Var2 = mapEmptyMap2.get("disabled");
            } else if (h(n3VarA2)) {
                i0Var = mapEmptyMap.get("hover");
                objectRef.element = mapEmptyMap3.get("hover");
                i0Var2 = mapEmptyMap2.get("hover");
            }
            x xVar1111114 = x.a;
            if (i0Var != null) {
                jC = i0Var.z();
            } else {
                jC = k3.a.c();
            }
            i0Var3 = i0Var2;
            i0Var4 = (i0) objectRef.element;
            if (i0Var4 != null) {
                j4 = i0Var4.z();
            } else {
                j4 = i0.b.j();
            }
            w wVarH1111114 = xVar1111114.h(jC, j4, 0L, composerD, x.l << 9, 4);
            float fH1111114 = u3.h.h(2);
            if (i0Var3 != null) {
                jC2 = i0Var3.z();
            } else {
                jC2 = k3.a.c();
            }
            final long j1111118 = jA;
            t tVarA1111114 = u.a(fH1111114, jC2);
            n0.g gVarA1111114 = n0.h.a(50);
            float f1111114 = 0;
            Modifier modifierO1111114 = o2.o(modifier4, u3.h.h(f1111114), u3.h.h(f1111114));
            if ((i23 & 1879048192) == 536870912) {
                z9 = true;
            } else {
                z9 = false;
            }
            boolean zR1111114 = z9 | composerD.R(aVar2);
            if ((i23 & 458752) == 131072) {
                z10 = true;
            } else {
                z10 = false;
            }
            z11 = zR1111114 | z10;
            objO3 = composerD.O();
            if (z11) {
                objO3 = new Function0() { // from class: uu.b
                    public final Object invoke() {
                        return e.i(z8, aVar2, function2);
                    }
                };
                composerD.I(objO3);
            } else {
                objO3 = new Function0() { // from class: uu.b
                    public final Object invoke() {
                        return e.i(z8, aVar2, function2);
                    }
                };
                composerD.I(objO3);
            }
            final String str1111118 = str4;
            final z2 z2Var1111117 = z2Var3;
            modifier3 = modifier4;
            b0.g((Function0) objO3, modifierO1111114, z6, mVar1111114, (y) null, gVarA1111114, tVarA1111114, wVarH1111114, r2Var1111117, s1.v.e(1358231881, true, new Function3() { // from class: uu.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return e.j(z2Var1111117, objectRef, str1111118, j1111118, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), composerD, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            r2Var3 = r2Var1111117;
            function1 = function2;
            map4 = mapEmptyMap;
            map5 = mapEmptyMap3;
            str3 = str1111118;
            j3 = j1111118;
            z5 = z8;
            z4 = z6;
            map6 = mapEmptyMap2;
            z2Var2 = z2Var3;
        } else {
            composerD.r();
            z4 = z;
            map4 = map;
            map5 = map3;
            modifier3 = modifier2;
            r2Var3 = r2Var2;
            str3 = str2;
            j3 = j2;
            function1 = function0;
            map6 = map2;
            z5 = z2;
            z2Var2 = z2Var;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            final Modifier modifier1111118 = modifier3;
            d3VarF.a(new Function2() { // from class: uu.d
                public final Object invoke(Object obj, Object obj2) {
                    return e.k(modifier1111118, r2Var3, str3, j3, z4, function1, map4, map6, map5, z5, z2Var2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f() {
        return Unit.INSTANCE;
    }

    private static final boolean g(n3<Boolean> n3Var) {
        return ((Boolean) n3Var.getValue()).booleanValue();
    }

    private static final boolean h(n3<Boolean> n3Var) {
        return ((Boolean) n3Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(boolean z, l2.a aVar, Function0 function0) {
        if (z) {
            aVar.a(l2.b.a.f());
        }
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(z2 z2Var, Ref.ObjectRef objectRef, String str, long j, e3 e3Var, Composer composer, int i) {
        z2 z2VarC;
        Intrinsics.checkNotNullParameter(e3Var, "$this$OutlinedButton");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1358231881, i, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton.<anonymous> (FnbBaseButton.kt:94)");
            }
            float f = 1;
            Modifier modifierA = g3.a(o2.n(Modifier.a, u3.h.h(0)), u3.h.h(f), u3.h.h(f));
            if (z2Var == null) {
                z2 z2VarC2 = k3.z2.c();
                i0 i0Var = (i0) objectRef.element;
                z2VarC = z2.c(z2VarC2, i0Var != null ? i0Var.z() : i0.b.j(), 0L, (d0) null, (k3.y) null, (z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777214, (Object) null);
            } else {
                z2VarC = z2Var;
            }
            y5.l(str, modifierA, 0L, j, (k3.y) null, (d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, z2VarC, composer, 0, 0, 65524);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(Modifier modifier, r2 r2Var, String str, long j, boolean z, Function0 function0, Map map, Map map2, Map map3, boolean z2, z2 z2Var, int i, int i2, int i3, Composer composer, int i4) {
        e(modifier, r2Var, str, j, z, function0, map, map2, map3, z2, z2Var, composer, k2.a(i | 1), k2.a(i2), i3);
        return Unit.INSTANCE;
    }
}
