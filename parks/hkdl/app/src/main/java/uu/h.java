package uu;

import androidx.compose.foundation.layout.r2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import b1.x;
import com.disney.id.android.OneIDSCALPController;
import com.google.android.gms.vision.barcode.Barcode;
import g3.z2;
import java.util.Map;
import k1.d3;
import k1.k2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import u3.v;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ag\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/layout/r2;", "contentPadding", "", "text", "Lu3/v;", "textSize", "Lkotlin/Function0;", "", "onClick", "", "enabled", "hapticFeedbackEnabled", "Lg3/z2;", "buttonTextStyle", "c", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/r2;Ljava/lang/String;JLkotlin/jvm/functions/Function0;ZZLg3/z2;Landroidx/compose/runtime/Composer;II)V", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPrimaryButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrimaryButton.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/button/PrimaryButtonKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,55:1\n1282#2,6:56\n*S KotlinDebug\n*F\n+ 1 PrimaryButton.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/button/PrimaryButtonKt\n*L\n24#1:56,6\n*E\n"})
public final class h {
    /* JADX WARN: Code duplicated, block: B:102:0x013a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x013c  */
    /* JADX WARN: Code duplicated, block: B:104:0x013f  */
    /* JADX WARN: Code duplicated, block: B:107:0x0144  */
    /* JADX WARN: Code duplicated, block: B:109:0x014f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0154  */
    /* JADX WARN: Code duplicated, block: B:113:0x015d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0169  */
    /* JADX WARN: Code duplicated, block: B:119:0x0177  */
    /* JADX WARN: Code duplicated, block: B:122:0x017c  */
    /* JADX WARN: Code duplicated, block: B:124:0x0180  */
    /* JADX WARN: Code duplicated, block: B:126:0x0191  */
    /* JADX WARN: Code duplicated, block: B:129:0x019d  */
    /* JADX WARN: Code duplicated, block: B:132:0x0288  */
    /* JADX WARN: Code duplicated, block: B:134:0x0298  */
    /* JADX WARN: Code duplicated, block: B:137:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:43:0x0079  */
    /* JADX WARN: Code duplicated, block: B:47:0x0080  */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    /* JADX WARN: Code duplicated, block: B:51:0x0089  */
    /* JADX WARN: Code duplicated, block: B:53:0x0091  */
    /* JADX WARN: Code duplicated, block: B:54:0x0094  */
    /* JADX WARN: Code duplicated, block: B:58:0x009d  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:89:0x0105  */
    /* JADX WARN: Code duplicated, block: B:90:0x0108  */
    /* JADX WARN: Code duplicated, block: B:93:0x0112  */
    /* JADX WARN: Code duplicated, block: B:95:0x0119  */
    public static final void c(Modifier modifier, r2 r2Var, String str, long j, Function0<Unit> function0, boolean z, boolean z2, z2 z2Var, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        r2 r2VarC;
        String str2;
        int i4;
        long jA;
        int i5;
        int i6;
        Function0<Unit> function1;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z3;
        Composer composer2;
        final boolean z4;
        final z2 z2Var2;
        final Modifier modifier3;
        final r2 r2Var2;
        final String str3;
        final long j2;
        final Function0<Unit> function2;
        final boolean z5;
        d3 d3VarF;
        Modifier modifier4;
        z2 z2Var3;
        long j3;
        Function0<Unit> function3;
        boolean z6;
        boolean z7;
        Modifier modifier5;
        r2 r2Var3;
        String str4;
        int i14;
        Object objO;
        Composer composerD = composer.D(-1953157593);
        int i15 = i2 & 1;
        if (i15 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerD.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                r2VarC = r2Var;
                int i16 = composerD.changed(r2VarC) ? 32 : 16;
                i3 |= i16;
            } else {
                r2VarC = r2Var;
            }
            i3 |= i16;
        } else {
            r2VarC = r2Var;
        }
        int i17 = i2 & 4;
        if (i17 == 0) {
            if ((i & 384) == 0) {
                str2 = str;
                i3 |= composerD.changed(str2) ? 256 : Barcode.ITF;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                i3 |= 3072;
                jA = j;
            } else {
                jA = j;
                if ((i & 3072) == 0) {
                    if (composerD.A(jA)) {
                        i5 = Barcode.PDF417;
                    } else {
                        i5 = Barcode.UPC_E;
                    }
                    i3 |= i5;
                }
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    function1 = function0;
                    if (composerD.R(function1)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    i3 |= 196608;
                } else if ((i & 196608) == 0) {
                    if (composerD.w(z)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 64;
                if (i10 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (composerD.w(z2)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i3 |= i11;
                }
                i12 = i2 & Barcode.ITF;
                if (i12 != 0) {
                    if ((i & 12582912) == 0) {
                        if (composerD.changed(z2Var)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i3 |= i13;
                    }
                    if ((i3 & 4793491) != 4793490) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (composerD.g(z3, i3 & 1)) {
                        composerD.S();
                        if ((i & 1) != 0 || composerD.s()) {
                            if (i15 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i2 & 2) != 0) {
                                i3 &= -113;
                                r2VarC = x.a.c();
                            }
                            if (i17 != 0) {
                                str2 = "Primary Button";
                            }
                            if (i4 != 0) {
                                jA = v.b.a();
                            }
                            if (i6 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function0() { // from class: uu.f
                                        public final Object invoke() {
                                            return h.d();
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function1 = (Function0) objO;
                            }
                            boolean z8 = i8 == 0 ? z : true;
                            boolean z9 = i10 == 0 ? z2 : false;
                            if (i12 != 0) {
                                z2Var3 = null;
                            } else {
                                z2Var3 = z2Var;
                            }
                            j3 = jA;
                            function3 = function1;
                            z6 = z9;
                            z7 = z8;
                            modifier5 = modifier4;
                            r2Var3 = r2VarC;
                            str4 = str2;
                            i14 = -1953157593;
                        } else {
                            composerD.r();
                            if ((i2 & 2) != 0) {
                                i3 &= -113;
                            }
                            z7 = z;
                            z6 = z2;
                            z2Var3 = z2Var;
                            j3 = jA;
                            function3 = function1;
                            i14 = -1953157593;
                            modifier5 = modifier2;
                            r2Var3 = r2VarC;
                            str4 = str2;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(i14, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.PrimaryButton (PrimaryButton.kt:27)");
                        }
                        Map mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to(OneIDSCALPController.USE_VERSION_DEFAULT, i0.l(k3.a.c())), TuplesKt.to("active", i0.l(k3.a.e())), TuplesKt.to("hover", i0.l(k3.a.d())), TuplesKt.to("disabled", i0.l(k3.a.a()))});
                        i0.a aVar = i0.b;
                        composer2 = composerD;
                        e.e(modifier5, r2Var3, str4, j3, z7, function3, mapMapOf, MapsKt.mapOf(new Pair[]{TuplesKt.to(OneIDSCALPController.USE_VERSION_DEFAULT, i0.l(k3.a.c())), TuplesKt.to("active", i0.l(k3.a.e())), TuplesKt.to("hover", i0.l(k3.a.d())), TuplesKt.to("disabled", i0.l(k3.a.a()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to(OneIDSCALPController.USE_VERSION_DEFAULT, i0.l(aVar.j())), TuplesKt.to("active", i0.l(aVar.j())), TuplesKt.to("hover", i0.l(aVar.j())), TuplesKt.to("disabled", i0.l(aVar.j()))}), z6, z2Var3, composer2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | ((i3 >> 3) & 57344) | (458752 & (i3 << 3)) | ((i3 << 9) & 1879048192), (i3 >> 21) & 14, 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier5;
                        r2Var2 = r2Var3;
                        str3 = str4;
                        j2 = j3;
                        z5 = z7;
                        function2 = function3;
                        z4 = z6;
                        z2Var2 = z2Var3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        z4 = z2;
                        z2Var2 = z2Var;
                        modifier3 = modifier2;
                        r2Var2 = r2VarC;
                        str3 = str2;
                        j2 = jA;
                        function2 = function1;
                        z5 = z;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: uu.g
                            public final Object invoke(Object obj, Object obj2) {
                                return h.e(modifier3, r2Var2, str3, j2, function2, z5, z4, z2Var2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 12582912;
                if ((i3 & 4793491) != 4793490) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerD.g(z3, i3 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                            r2VarC = x.a.c();
                        }
                        if (i17 != 0) {
                            str2 = "Primary Button";
                        }
                        if (i4 != 0) {
                            jA = v.b.a();
                        }
                        if (i6 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: uu.f
                                    public final Object invoke() {
                                        return h.d();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function1 = (Function0) objO;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            z2Var3 = null;
                        } else {
                            z2Var3 = z2Var;
                        }
                        j3 = jA;
                        function3 = function1;
                        z6 = z9;
                        z7 = z8;
                        modifier5 = modifier4;
                        r2Var3 = r2VarC;
                        str4 = str2;
                        i14 = -1953157593;
                    } else {
                        if (i15 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                            r2VarC = x.a.c();
                        }
                        if (i17 != 0) {
                            str2 = "Primary Button";
                        }
                        if (i4 != 0) {
                            jA = v.b.a();
                        }
                        if (i6 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: uu.f
                                    public final Object invoke() {
                                        return h.d();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function1 = (Function0) objO;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            z2Var3 = null;
                        } else {
                            z2Var3 = z2Var;
                        }
                        j3 = jA;
                        function3 = function1;
                        z6 = z9;
                        z7 = z8;
                        modifier5 = modifier4;
                        r2Var3 = r2VarC;
                        str4 = str2;
                        i14 = -1953157593;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(i14, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.PrimaryButton (PrimaryButton.kt:27)");
                    }
                    Map mapMapOf2 = MapsKt.mapOf(new Pair[]{TuplesKt.to(OneIDSCALPController.USE_VERSION_DEFAULT, i0.l(k3.a.c())), TuplesKt.to("active", i0.l(k3.a.e())), TuplesKt.to("hover", i0.l(k3.a.d())), TuplesKt.to("disabled", i0.l(k3.a.a()))});
                    i0.a aVar2 = i0.b;
                    composer2 = composerD;
                    e.e(modifier5, r2Var3, str4, j3, z7, function3, mapMapOf2, MapsKt.mapOf(new Pair[]{TuplesKt.to(OneIDSCALPController.USE_VERSION_DEFAULT, i0.l(k3.a.c())), TuplesKt.to("active", i0.l(k3.a.e())), TuplesKt.to("hover", i0.l(k3.a.d())), TuplesKt.to("disabled", i0.l(k3.a.a()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to(OneIDSCALPController.USE_VERSION_DEFAULT, i0.l(aVar2.j())), TuplesKt.to("active", i0.l(aVar2.j())), TuplesKt.to("hover", i0.l(aVar2.j())), TuplesKt.to("disabled", i0.l(aVar2.j()))}), z6, z2Var3, composer2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | ((i3 >> 3) & 57344) | (458752 & (i3 << 3)) | ((i3 << 9) & 1879048192), (i3 >> 21) & 14, 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier5;
                    r2Var2 = r2Var3;
                    str3 = str4;
                    j2 = j3;
                    z5 = z7;
                    function2 = function3;
                    z4 = z6;
                    z2Var2 = z2Var3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    z4 = z2;
                    z2Var2 = z2Var;
                    modifier3 = modifier2;
                    r2Var2 = r2VarC;
                    str3 = str2;
                    j2 = jA;
                    function2 = function1;
                    z5 = z;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: uu.g
                        public final Object invoke(Object obj, Object obj2) {
                            return h.e(modifier3, r2Var2, str3, j2, function2, z5, z4, z2Var2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function1 = function0;
            i8 = i2 & 32;
            if (i8 != 0) {
                i3 |= 196608;
            } else if ((i & 196608) == 0) {
                if (composerD.w(z)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i3 |= i9;
            }
            i10 = i2 & 64;
            if (i10 != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (composerD.w(z2)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i3 |= i11;
            }
            i12 = i2 & Barcode.ITF;
            if (i12 != 0) {
                if ((i & 12582912) == 0) {
                    if (composerD.changed(z2Var)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i3 |= i13;
                }
                if ((i3 & 4793491) != 4793490) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerD.g(z3, i3 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                            r2VarC = x.a.c();
                        }
                        if (i17 != 0) {
                            str2 = "Primary Button";
                        }
                        if (i4 != 0) {
                            jA = v.b.a();
                        }
                        if (i6 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: uu.f
                                    public final Object invoke() {
                                        return h.d();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function1 = (Function0) objO;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            z2Var3 = null;
                        } else {
                            z2Var3 = z2Var;
                        }
                        j3 = jA;
                        function3 = function1;
                        z6 = z9;
                        z7 = z8;
                        modifier5 = modifier4;
                        r2Var3 = r2VarC;
                        str4 = str2;
                        i14 = -1953157593;
                    } else {
                        if (i15 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                            r2VarC = x.a.c();
                        }
                        if (i17 != 0) {
                            str2 = "Primary Button";
                        }
                        if (i4 != 0) {
                            jA = v.b.a();
                        }
                        if (i6 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: uu.f
                                    public final Object invoke() {
                                        return h.d();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function1 = (Function0) objO;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            z2Var3 = null;
                        } else {
                            z2Var3 = z2Var;
                        }
                        j3 = jA;
                        function3 = function1;
                        z6 = z9;
                        z7 = z8;
                        modifier5 = modifier4;
                        r2Var3 = r2VarC;
                        str4 = str2;
                        i14 = -1953157593;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(i14, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.PrimaryButton (PrimaryButton.kt:27)");
                    }
                    Map mapMapOf3 = MapsKt.mapOf(new Pair[]{TuplesKt.to(OneIDSCALPController.USE_VERSION_DEFAULT, i0.l(k3.a.c())), TuplesKt.to("active", i0.l(k3.a.e())), TuplesKt.to("hover", i0.l(k3.a.d())), TuplesKt.to("disabled", i0.l(k3.a.a()))});
                    i0.a aVar3 = i0.b;
                    composer2 = composerD;
                    e.e(modifier5, r2Var3, str4, j3, z7, function3, mapMapOf3, MapsKt.mapOf(new Pair[]{TuplesKt.to(OneIDSCALPController.USE_VERSION_DEFAULT, i0.l(k3.a.c())), TuplesKt.to("active", i0.l(k3.a.e())), TuplesKt.to("hover", i0.l(k3.a.d())), TuplesKt.to("disabled", i0.l(k3.a.a()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to(OneIDSCALPController.USE_VERSION_DEFAULT, i0.l(aVar3.j())), TuplesKt.to("active", i0.l(aVar3.j())), TuplesKt.to("hover", i0.l(aVar3.j())), TuplesKt.to("disabled", i0.l(aVar3.j()))}), z6, z2Var3, composer2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | ((i3 >> 3) & 57344) | (458752 & (i3 << 3)) | ((i3 << 9) & 1879048192), (i3 >> 21) & 14, 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier5;
                    r2Var2 = r2Var3;
                    str3 = str4;
                    j2 = j3;
                    z5 = z7;
                    function2 = function3;
                    z4 = z6;
                    z2Var2 = z2Var3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    z4 = z2;
                    z2Var2 = z2Var;
                    modifier3 = modifier2;
                    r2Var2 = r2VarC;
                    str3 = str2;
                    j2 = jA;
                    function2 = function1;
                    z5 = z;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: uu.g
                        public final Object invoke(Object obj, Object obj2) {
                            return h.e(modifier3, r2Var2, str3, j2, function2, z5, z4, z2Var2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 12582912;
            if ((i3 & 4793491) != 4793490) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerD.g(z3, i3 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i15 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                        r2VarC = x.a.c();
                    }
                    if (i17 != 0) {
                        str2 = "Primary Button";
                    }
                    if (i4 != 0) {
                        jA = v.b.a();
                    }
                    if (i6 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function0() { // from class: uu.f
                                public final Object invoke() {
                                    return h.d();
                                }
                            };
                            composerD.I(objO);
                        }
                        function1 = (Function0) objO;
                    }
                    if (i8 == 0) {
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        z2Var3 = null;
                    } else {
                        z2Var3 = z2Var;
                    }
                    j3 = jA;
                    function3 = function1;
                    z6 = z9;
                    z7 = z8;
                    modifier5 = modifier4;
                    r2Var3 = r2VarC;
                    str4 = str2;
                    i14 = -1953157593;
                } else {
                    if (i15 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                        r2VarC = x.a.c();
                    }
                    if (i17 != 0) {
                        str2 = "Primary Button";
                    }
                    if (i4 != 0) {
                        jA = v.b.a();
                    }
                    if (i6 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function0() { // from class: uu.f
                                public final Object invoke() {
                                    return h.d();
                                }
                            };
                            composerD.I(objO);
                        }
                        function1 = (Function0) objO;
                    }
                    if (i8 == 0) {
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        z2Var3 = null;
                    } else {
                        z2Var3 = z2Var;
                    }
                    j3 = jA;
                    function3 = function1;
                    z6 = z9;
                    z7 = z8;
                    modifier5 = modifier4;
                    r2Var3 = r2VarC;
                    str4 = str2;
                    i14 = -1953157593;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(i14, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.PrimaryButton (PrimaryButton.kt:27)");
                }
                Map mapMapOf4 = MapsKt.mapOf(new Pair[]{TuplesKt.to(OneIDSCALPController.USE_VERSION_DEFAULT, i0.l(k3.a.c())), TuplesKt.to("active", i0.l(k3.a.e())), TuplesKt.to("hover", i0.l(k3.a.d())), TuplesKt.to("disabled", i0.l(k3.a.a()))});
                i0.a aVar4 = i0.b;
                composer2 = composerD;
                e.e(modifier5, r2Var3, str4, j3, z7, function3, mapMapOf4, MapsKt.mapOf(new Pair[]{TuplesKt.to(OneIDSCALPController.USE_VERSION_DEFAULT, i0.l(k3.a.c())), TuplesKt.to("active", i0.l(k3.a.e())), TuplesKt.to("hover", i0.l(k3.a.d())), TuplesKt.to("disabled", i0.l(k3.a.a()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to(OneIDSCALPController.USE_VERSION_DEFAULT, i0.l(aVar4.j())), TuplesKt.to("active", i0.l(aVar4.j())), TuplesKt.to("hover", i0.l(aVar4.j())), TuplesKt.to("disabled", i0.l(aVar4.j()))}), z6, z2Var3, composer2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | ((i3 >> 3) & 57344) | (458752 & (i3 << 3)) | ((i3 << 9) & 1879048192), (i3 >> 21) & 14, 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier5;
                r2Var2 = r2Var3;
                str3 = str4;
                j2 = j3;
                z5 = z7;
                function2 = function3;
                z4 = z6;
                z2Var2 = z2Var3;
            } else {
                composer2 = composerD;
                composer2.r();
                z4 = z2;
                z2Var2 = z2Var;
                modifier3 = modifier2;
                r2Var2 = r2VarC;
                str3 = str2;
                j2 = jA;
                function2 = function1;
                z5 = z;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: uu.g
                    public final Object invoke(Object obj, Object obj2) {
                        return h.e(modifier3, r2Var2, str3, j2, function2, z5, z4, z2Var2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        str2 = str;
        i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
            jA = j;
        } else {
            jA = j;
            if ((i & 3072) == 0) {
                if (composerD.A(jA)) {
                    i5 = Barcode.PDF417;
                } else {
                    i5 = Barcode.UPC_E;
                }
                i3 |= i5;
            }
        }
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & 24576) == 0) {
                function1 = function0;
                if (composerD.R(function1)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            i8 = i2 & 32;
            if (i8 != 0) {
                i3 |= 196608;
            } else if ((i & 196608) == 0) {
                if (composerD.w(z)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i3 |= i9;
            }
            i10 = i2 & 64;
            if (i10 != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (composerD.w(z2)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i3 |= i11;
            }
            i12 = i2 & Barcode.ITF;
            if (i12 != 0) {
                if ((i & 12582912) == 0) {
                    if (composerD.changed(z2Var)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i3 |= i13;
                }
                if ((i3 & 4793491) != 4793490) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerD.g(z3, i3 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                            r2VarC = x.a.c();
                        }
                        if (i17 != 0) {
                            str2 = "Primary Button";
                        }
                        if (i4 != 0) {
                            jA = v.b.a();
                        }
                        if (i6 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: uu.f
                                    public final Object invoke() {
                                        return h.d();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function1 = (Function0) objO;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            z2Var3 = null;
                        } else {
                            z2Var3 = z2Var;
                        }
                        j3 = jA;
                        function3 = function1;
                        z6 = z9;
                        z7 = z8;
                        modifier5 = modifier4;
                        r2Var3 = r2VarC;
                        str4 = str2;
                        i14 = -1953157593;
                    } else {
                        if (i15 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                            r2VarC = x.a.c();
                        }
                        if (i17 != 0) {
                            str2 = "Primary Button";
                        }
                        if (i4 != 0) {
                            jA = v.b.a();
                        }
                        if (i6 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: uu.f
                                    public final Object invoke() {
                                        return h.d();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function1 = (Function0) objO;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            z2Var3 = null;
                        } else {
                            z2Var3 = z2Var;
                        }
                        j3 = jA;
                        function3 = function1;
                        z6 = z9;
                        z7 = z8;
                        modifier5 = modifier4;
                        r2Var3 = r2VarC;
                        str4 = str2;
                        i14 = -1953157593;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(i14, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.PrimaryButton (PrimaryButton.kt:27)");
                    }
                    Map mapMapOf5 = MapsKt.mapOf(new Pair[]{TuplesKt.to(OneIDSCALPController.USE_VERSION_DEFAULT, i0.l(k3.a.c())), TuplesKt.to("active", i0.l(k3.a.e())), TuplesKt.to("hover", i0.l(k3.a.d())), TuplesKt.to("disabled", i0.l(k3.a.a()))});
                    i0.a aVar5 = i0.b;
                    composer2 = composerD;
                    e.e(modifier5, r2Var3, str4, j3, z7, function3, mapMapOf5, MapsKt.mapOf(new Pair[]{TuplesKt.to(OneIDSCALPController.USE_VERSION_DEFAULT, i0.l(k3.a.c())), TuplesKt.to("active", i0.l(k3.a.e())), TuplesKt.to("hover", i0.l(k3.a.d())), TuplesKt.to("disabled", i0.l(k3.a.a()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to(OneIDSCALPController.USE_VERSION_DEFAULT, i0.l(aVar5.j())), TuplesKt.to("active", i0.l(aVar5.j())), TuplesKt.to("hover", i0.l(aVar5.j())), TuplesKt.to("disabled", i0.l(aVar5.j()))}), z6, z2Var3, composer2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | ((i3 >> 3) & 57344) | (458752 & (i3 << 3)) | ((i3 << 9) & 1879048192), (i3 >> 21) & 14, 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier5;
                    r2Var2 = r2Var3;
                    str3 = str4;
                    j2 = j3;
                    z5 = z7;
                    function2 = function3;
                    z4 = z6;
                    z2Var2 = z2Var3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    z4 = z2;
                    z2Var2 = z2Var;
                    modifier3 = modifier2;
                    r2Var2 = r2VarC;
                    str3 = str2;
                    j2 = jA;
                    function2 = function1;
                    z5 = z;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: uu.g
                        public final Object invoke(Object obj, Object obj2) {
                            return h.e(modifier3, r2Var2, str3, j2, function2, z5, z4, z2Var2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 12582912;
            if ((i3 & 4793491) != 4793490) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerD.g(z3, i3 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i15 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                        r2VarC = x.a.c();
                    }
                    if (i17 != 0) {
                        str2 = "Primary Button";
                    }
                    if (i4 != 0) {
                        jA = v.b.a();
                    }
                    if (i6 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function0() { // from class: uu.f
                                public final Object invoke() {
                                    return h.d();
                                }
                            };
                            composerD.I(objO);
                        }
                        function1 = (Function0) objO;
                    }
                    if (i8 == 0) {
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        z2Var3 = null;
                    } else {
                        z2Var3 = z2Var;
                    }
                    j3 = jA;
                    function3 = function1;
                    z6 = z9;
                    z7 = z8;
                    modifier5 = modifier4;
                    r2Var3 = r2VarC;
                    str4 = str2;
                    i14 = -1953157593;
                } else {
                    if (i15 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                        r2VarC = x.a.c();
                    }
                    if (i17 != 0) {
                        str2 = "Primary Button";
                    }
                    if (i4 != 0) {
                        jA = v.b.a();
                    }
                    if (i6 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function0() { // from class: uu.f
                                public final Object invoke() {
                                    return h.d();
                                }
                            };
                            composerD.I(objO);
                        }
                        function1 = (Function0) objO;
                    }
                    if (i8 == 0) {
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        z2Var3 = null;
                    } else {
                        z2Var3 = z2Var;
                    }
                    j3 = jA;
                    function3 = function1;
                    z6 = z9;
                    z7 = z8;
                    modifier5 = modifier4;
                    r2Var3 = r2VarC;
                    str4 = str2;
                    i14 = -1953157593;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(i14, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.PrimaryButton (PrimaryButton.kt:27)");
                }
                Map mapMapOf6 = MapsKt.mapOf(new Pair[]{TuplesKt.to(OneIDSCALPController.USE_VERSION_DEFAULT, i0.l(k3.a.c())), TuplesKt.to("active", i0.l(k3.a.e())), TuplesKt.to("hover", i0.l(k3.a.d())), TuplesKt.to("disabled", i0.l(k3.a.a()))});
                i0.a aVar6 = i0.b;
                composer2 = composerD;
                e.e(modifier5, r2Var3, str4, j3, z7, function3, mapMapOf6, MapsKt.mapOf(new Pair[]{TuplesKt.to(OneIDSCALPController.USE_VERSION_DEFAULT, i0.l(k3.a.c())), TuplesKt.to("active", i0.l(k3.a.e())), TuplesKt.to("hover", i0.l(k3.a.d())), TuplesKt.to("disabled", i0.l(k3.a.a()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to(OneIDSCALPController.USE_VERSION_DEFAULT, i0.l(aVar6.j())), TuplesKt.to("active", i0.l(aVar6.j())), TuplesKt.to("hover", i0.l(aVar6.j())), TuplesKt.to("disabled", i0.l(aVar6.j()))}), z6, z2Var3, composer2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | ((i3 >> 3) & 57344) | (458752 & (i3 << 3)) | ((i3 << 9) & 1879048192), (i3 >> 21) & 14, 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier5;
                r2Var2 = r2Var3;
                str3 = str4;
                j2 = j3;
                z5 = z7;
                function2 = function3;
                z4 = z6;
                z2Var2 = z2Var3;
            } else {
                composer2 = composerD;
                composer2.r();
                z4 = z2;
                z2Var2 = z2Var;
                modifier3 = modifier2;
                r2Var2 = r2VarC;
                str3 = str2;
                j2 = jA;
                function2 = function1;
                z5 = z;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: uu.g
                    public final Object invoke(Object obj, Object obj2) {
                        return h.e(modifier3, r2Var2, str3, j2, function2, z5, z4, z2Var2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        function1 = function0;
        i8 = i2 & 32;
        if (i8 != 0) {
            i3 |= 196608;
        } else if ((i & 196608) == 0) {
            if (composerD.w(z)) {
                i9 = 131072;
            } else {
                i9 = 65536;
            }
            i3 |= i9;
        }
        i10 = i2 & 64;
        if (i10 != 0) {
            i3 |= 1572864;
        } else if ((i & 1572864) == 0) {
            if (composerD.w(z2)) {
                i11 = 1048576;
            } else {
                i11 = 524288;
            }
            i3 |= i11;
        }
        i12 = i2 & Barcode.ITF;
        if (i12 != 0) {
            if ((i & 12582912) == 0) {
                if (composerD.changed(z2Var)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i3 |= i13;
            }
            if ((i3 & 4793491) != 4793490) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerD.g(z3, i3 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i15 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                        r2VarC = x.a.c();
                    }
                    if (i17 != 0) {
                        str2 = "Primary Button";
                    }
                    if (i4 != 0) {
                        jA = v.b.a();
                    }
                    if (i6 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function0() { // from class: uu.f
                                public final Object invoke() {
                                    return h.d();
                                }
                            };
                            composerD.I(objO);
                        }
                        function1 = (Function0) objO;
                    }
                    if (i8 == 0) {
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        z2Var3 = null;
                    } else {
                        z2Var3 = z2Var;
                    }
                    j3 = jA;
                    function3 = function1;
                    z6 = z9;
                    z7 = z8;
                    modifier5 = modifier4;
                    r2Var3 = r2VarC;
                    str4 = str2;
                    i14 = -1953157593;
                } else {
                    if (i15 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                        r2VarC = x.a.c();
                    }
                    if (i17 != 0) {
                        str2 = "Primary Button";
                    }
                    if (i4 != 0) {
                        jA = v.b.a();
                    }
                    if (i6 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function0() { // from class: uu.f
                                public final Object invoke() {
                                    return h.d();
                                }
                            };
                            composerD.I(objO);
                        }
                        function1 = (Function0) objO;
                    }
                    if (i8 == 0) {
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        z2Var3 = null;
                    } else {
                        z2Var3 = z2Var;
                    }
                    j3 = jA;
                    function3 = function1;
                    z6 = z9;
                    z7 = z8;
                    modifier5 = modifier4;
                    r2Var3 = r2VarC;
                    str4 = str2;
                    i14 = -1953157593;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(i14, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.PrimaryButton (PrimaryButton.kt:27)");
                }
                Map mapMapOf7 = MapsKt.mapOf(new Pair[]{TuplesKt.to(OneIDSCALPController.USE_VERSION_DEFAULT, i0.l(k3.a.c())), TuplesKt.to("active", i0.l(k3.a.e())), TuplesKt.to("hover", i0.l(k3.a.d())), TuplesKt.to("disabled", i0.l(k3.a.a()))});
                i0.a aVar7 = i0.b;
                composer2 = composerD;
                e.e(modifier5, r2Var3, str4, j3, z7, function3, mapMapOf7, MapsKt.mapOf(new Pair[]{TuplesKt.to(OneIDSCALPController.USE_VERSION_DEFAULT, i0.l(k3.a.c())), TuplesKt.to("active", i0.l(k3.a.e())), TuplesKt.to("hover", i0.l(k3.a.d())), TuplesKt.to("disabled", i0.l(k3.a.a()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to(OneIDSCALPController.USE_VERSION_DEFAULT, i0.l(aVar7.j())), TuplesKt.to("active", i0.l(aVar7.j())), TuplesKt.to("hover", i0.l(aVar7.j())), TuplesKt.to("disabled", i0.l(aVar7.j()))}), z6, z2Var3, composer2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | ((i3 >> 3) & 57344) | (458752 & (i3 << 3)) | ((i3 << 9) & 1879048192), (i3 >> 21) & 14, 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier5;
                r2Var2 = r2Var3;
                str3 = str4;
                j2 = j3;
                z5 = z7;
                function2 = function3;
                z4 = z6;
                z2Var2 = z2Var3;
            } else {
                composer2 = composerD;
                composer2.r();
                z4 = z2;
                z2Var2 = z2Var;
                modifier3 = modifier2;
                r2Var2 = r2VarC;
                str3 = str2;
                j2 = jA;
                function2 = function1;
                z5 = z;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: uu.g
                    public final Object invoke(Object obj, Object obj2) {
                        return h.e(modifier3, r2Var2, str3, j2, function2, z5, z4, z2Var2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 12582912;
        if ((i3 & 4793491) != 4793490) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerD.g(z3, i3 & 1)) {
            composerD.S();
            if ((i & 1) != 0) {
                if (i15 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                    r2VarC = x.a.c();
                }
                if (i17 != 0) {
                    str2 = "Primary Button";
                }
                if (i4 != 0) {
                    jA = v.b.a();
                }
                if (i6 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function0() { // from class: uu.f
                            public final Object invoke() {
                                return h.d();
                            }
                        };
                        composerD.I(objO);
                    }
                    function1 = (Function0) objO;
                }
                if (i8 == 0) {
                }
                if (i10 == 0) {
                }
                if (i12 != 0) {
                    z2Var3 = null;
                } else {
                    z2Var3 = z2Var;
                }
                j3 = jA;
                function3 = function1;
                z6 = z9;
                z7 = z8;
                modifier5 = modifier4;
                r2Var3 = r2VarC;
                str4 = str2;
                i14 = -1953157593;
            } else {
                if (i15 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                    r2VarC = x.a.c();
                }
                if (i17 != 0) {
                    str2 = "Primary Button";
                }
                if (i4 != 0) {
                    jA = v.b.a();
                }
                if (i6 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function0() { // from class: uu.f
                            public final Object invoke() {
                                return h.d();
                            }
                        };
                        composerD.I(objO);
                    }
                    function1 = (Function0) objO;
                }
                if (i8 == 0) {
                }
                if (i10 == 0) {
                }
                if (i12 != 0) {
                    z2Var3 = null;
                } else {
                    z2Var3 = z2Var;
                }
                j3 = jA;
                function3 = function1;
                z6 = z9;
                z7 = z8;
                modifier5 = modifier4;
                r2Var3 = r2VarC;
                str4 = str2;
                i14 = -1953157593;
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(i14, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.PrimaryButton (PrimaryButton.kt:27)");
            }
            Map mapMapOf8 = MapsKt.mapOf(new Pair[]{TuplesKt.to(OneIDSCALPController.USE_VERSION_DEFAULT, i0.l(k3.a.c())), TuplesKt.to("active", i0.l(k3.a.e())), TuplesKt.to("hover", i0.l(k3.a.d())), TuplesKt.to("disabled", i0.l(k3.a.a()))});
            i0.a aVar8 = i0.b;
            composer2 = composerD;
            e.e(modifier5, r2Var3, str4, j3, z7, function3, mapMapOf8, MapsKt.mapOf(new Pair[]{TuplesKt.to(OneIDSCALPController.USE_VERSION_DEFAULT, i0.l(k3.a.c())), TuplesKt.to("active", i0.l(k3.a.e())), TuplesKt.to("hover", i0.l(k3.a.d())), TuplesKt.to("disabled", i0.l(k3.a.a()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to(OneIDSCALPController.USE_VERSION_DEFAULT, i0.l(aVar8.j())), TuplesKt.to("active", i0.l(aVar8.j())), TuplesKt.to("hover", i0.l(aVar8.j())), TuplesKt.to("disabled", i0.l(aVar8.j()))}), z6, z2Var3, composer2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | ((i3 >> 3) & 57344) | (458752 & (i3 << 3)) | ((i3 << 9) & 1879048192), (i3 >> 21) & 14, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier3 = modifier5;
            r2Var2 = r2Var3;
            str3 = str4;
            j2 = j3;
            z5 = z7;
            function2 = function3;
            z4 = z6;
            z2Var2 = z2Var3;
        } else {
            composer2 = composerD;
            composer2.r();
            z4 = z2;
            z2Var2 = z2Var;
            modifier3 = modifier2;
            r2Var2 = r2VarC;
            str3 = str2;
            j2 = jA;
            function2 = function1;
            z5 = z;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: uu.g
                public final Object invoke(Object obj, Object obj2) {
                    return h.e(modifier3, r2Var2, str3, j2, function2, z5, z4, z2Var2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(Modifier modifier, r2 r2Var, String str, long j, Function0 function0, boolean z, boolean z2, z2 z2Var, int i, int i2, Composer composer, int i3) {
        c(modifier, r2Var, str, j, function0, z, z2, z2Var, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
