package p005g1;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.window.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p008k1.d3;
import p008k1.k2;

/* JADX INFO: renamed from: g1.k, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aÃ\u0001\u0010\u0015\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "confirmButton", "Landroidx/compose/ui/Modifier;", "modifier", "dismissButton", "icon", "title", "text", "Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/ui/graphics/i0;", "containerColor", "iconContentColor", "titleContentColor", "textContentColor", "Lu3/h;", "tonalElevation", "Landroidx/compose/ui/window/j;", "properties", "b", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/x1;JJJJFLandroidx/compose/ui/window/j;Landroidx/compose/runtime/Composer;III)V", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class C0337k {
    /* JADX WARN: Code duplicated, block: B:100:0x011a  */
    /* JADX WARN: Code duplicated, block: B:102:0x0120  */
    /* JADX WARN: Code duplicated, block: B:105:0x0129  */
    /* JADX WARN: Code duplicated, block: B:107:0x012d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0133  */
    /* JADX WARN: Code duplicated, block: B:112:0x0139  */
    /* JADX WARN: Code duplicated, block: B:115:0x0142  */
    /* JADX WARN: Code duplicated, block: B:117:0x0147  */
    /* JADX WARN: Code duplicated, block: B:120:0x014e  */
    /* JADX WARN: Code duplicated, block: B:122:0x0154  */
    /* JADX WARN: Code duplicated, block: B:125:0x015d  */
    /* JADX WARN: Code duplicated, block: B:127:0x0162  */
    /* JADX WARN: Code duplicated, block: B:130:0x0168  */
    /* JADX WARN: Code duplicated, block: B:132:0x016d  */
    /* JADX WARN: Code duplicated, block: B:134:0x0171  */
    /* JADX WARN: Code duplicated, block: B:136:0x0179  */
    /* JADX WARN: Code duplicated, block: B:137:0x017c  */
    /* JADX WARN: Code duplicated, block: B:141:0x0184  */
    /* JADX WARN: Code duplicated, block: B:143:0x018b  */
    /* JADX WARN: Code duplicated, block: B:145:0x0191  */
    /* JADX WARN: Code duplicated, block: B:147:0x0199  */
    /* JADX WARN: Code duplicated, block: B:151:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:155:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:158:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:160:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:179:0x0209 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:180:0x020b  */
    /* JADX WARN: Code duplicated, block: B:183:0x0211  */
    /* JADX WARN: Code duplicated, block: B:184:0x0213  */
    /* JADX WARN: Code duplicated, block: B:186:0x0217  */
    /* JADX WARN: Code duplicated, block: B:188:0x021a  */
    /* JADX WARN: Code duplicated, block: B:190:0x021d  */
    /* JADX WARN: Code duplicated, block: B:193:0x0225  */
    /* JADX WARN: Code duplicated, block: B:196:0x0232  */
    /* JADX WARN: Code duplicated, block: B:197:0x023b  */
    /* JADX WARN: Code duplicated, block: B:200:0x0241  */
    /* JADX WARN: Code duplicated, block: B:201:0x024d  */
    /* JADX WARN: Code duplicated, block: B:204:0x0253  */
    /* JADX WARN: Code duplicated, block: B:205:0x025c  */
    /* JADX WARN: Code duplicated, block: B:208:0x0262  */
    /* JADX WARN: Code duplicated, block: B:209:0x026c  */
    /* JADX WARN: Code duplicated, block: B:211:0x026f  */
    /* JADX WARN: Code duplicated, block: B:212:0x0276  */
    /* JADX WARN: Code duplicated, block: B:214:0x027a  */
    /* JADX WARN: Code duplicated, block: B:216:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:219:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:222:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:224:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:227:0x030d  */
    /* JADX WARN: Code duplicated, block: B:229:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0071  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:43:0x007d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x0088  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0091  */
    /* JADX WARN: Code duplicated, block: B:54:0x0099  */
    /* JADX WARN: Code duplicated, block: B:55:0x009c  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:90:0x0100  */
    /* JADX WARN: Code duplicated, block: B:92:0x0106  */
    /* JADX WARN: Code duplicated, block: B:95:0x010f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0113  */
    public static final void b(final Function0<Unit> function0, final Function2<? super Composer, ? super Integer, Unit> function2, Modifier modifier, Function2<? super Composer, ? super Integer, Unit> function3, Function2<? super Composer, ? super Integer, Unit> function4, Function2<? super Composer, ? super Integer, Unit> function5, Function2<? super Composer, ? super Integer, Unit> function6, x1 x1Var, long j6, long j7, long j8, long j9, float f6, j jVar, Composer composer, final int i6, final int i7, final int i8) {
        int i9;
        int i10;
        Modifier modifier2;
        int i11;
        int i12;
        int i13;
        int i14;
        Function2<? super Composer, ? super Integer, Unit> function7;
        int i15;
        int i16;
        Function2<? super Composer, ? super Integer, Unit> function8;
        int i17;
        int i18;
        Function2<? super Composer, ? super Integer, Unit> function9;
        int i19;
        x1 x1VarC;
        int i20;
        long j10;
        int i21;
        int i22;
        int i23;
        int i24;
        boolean z6;
        Composer composer2;
        final Function2<? super Composer, ? super Integer, Unit> function10;
        final float f7;
        final j jVar2;
        final x1 x1Var2;
        final Modifier modifier3;
        final long j11;
        final long j12;
        final Function2<? super Composer, ? super Integer, Unit> function11;
        final Function2<? super Composer, ? super Integer, Unit> function12;
        final Function2<? super Composer, ? super Integer, Unit> function13;
        final long j13;
        final long j14;
        d3 d3VarF;
        Function2<? super Composer, ? super Integer, Unit> function14;
        long jA;
        long jB;
        long jE;
        long jD;
        float f8;
        j jVar3;
        Function2<? super Composer, ? super Integer, Unit> function15;
        Function2<? super Composer, ? super Integer, Unit> function16;
        x1 x1Var3;
        Modifier modifier4;
        int i25;
        Function2<? super Composer, ? super Integer, Unit> function17;
        Function2<? super Composer, ? super Integer, Unit> function18;
        long j15;
        long j16;
        int i26;
        int i27;
        long j17;
        long j18;
        int i28;
        int i29;
        int i30;
        int i31;
        Composer composerD = composer.D(94478519);
        if ((i8 & 1) != 0) {
            i9 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i9 = (composerD.R(function0) ? 4 : 2) | i6;
        } else {
            i9 = i6;
        }
        if ((i8 & 2) == 0) {
            if ((i6 & 48) == 0) {
                i9 |= composerD.R(function2) ? 32 : 16;
            }
            i10 = i8 & 4;
            if (i10 != 0) {
                if ((i6 & 384) == 0) {
                    modifier2 = modifier;
                    if (composerD.changed(modifier2)) {
                        i11 = 256;
                    } else {
                        i11 = 128;
                    }
                    i9 |= i11;
                }
                i12 = i8 & 8;
                if (i12 != 0) {
                    if ((i6 & 3072) == 0) {
                        if (composerD.R(function3)) {
                            i13 = 2048;
                        } else {
                            i13 = 1024;
                        }
                        i9 |= i13;
                    }
                    i14 = i8 & 16;
                    if (i14 != 0) {
                        if ((i6 & 24576) == 0) {
                            function7 = function4;
                            if (composerD.R(function7)) {
                                i15 = 16384;
                            } else {
                                i15 = 8192;
                            }
                            i9 |= i15;
                        }
                        i16 = i8 & 32;
                        if (i16 != 0) {
                            i9 |= 196608;
                            function8 = function5;
                        } else {
                            function8 = function5;
                            if ((i6 & 196608) == 0) {
                                if (composerD.R(function8)) {
                                    i17 = 131072;
                                } else {
                                    i17 = 65536;
                                }
                                i9 |= i17;
                            }
                        }
                        i18 = i8 & 64;
                        if (i18 != 0) {
                            i9 |= 1572864;
                            function9 = function6;
                        } else {
                            function9 = function6;
                            if ((i6 & 1572864) == 0) {
                                if (composerD.R(function9)) {
                                    i19 = 1048576;
                                } else {
                                    i19 = 524288;
                                }
                                i9 |= i19;
                            }
                        }
                        if ((i6 & 12582912) == 0) {
                            if ((i8 & 128) == 0) {
                                x1VarC = x1Var;
                                int i32 = composerD.changed(x1VarC) ? 8388608 : 4194304;
                                i9 |= i32;
                            } else {
                                x1VarC = x1Var;
                            }
                            i9 |= i32;
                        } else {
                            x1VarC = x1Var;
                        }
                        if ((i6 & 100663296) != 0) {
                            if ((i8 & 256) == 0 || !composerD.A(j6)) {
                                i31 = 33554432;
                            } else {
                                i31 = 67108864;
                            }
                            i9 |= i31;
                        }
                        if ((805306368 & i6) != 0) {
                            if ((i8 & 512) == 0 || !composerD.A(j7)) {
                                i30 = 268435456;
                            } else {
                                i30 = 536870912;
                            }
                            i9 |= i30;
                        }
                        if ((i7 & 6) == 0) {
                            if ((i8 & 1024) == 0 || !composerD.A(j8)) {
                                i29 = 2;
                            } else {
                                i29 = 4;
                            }
                            i20 = i7 | i29;
                        } else {
                            i20 = i7;
                        }
                        if ((i7 & 48) == 0) {
                            j10 = j9;
                            if ((i8 & 2048) == 0 || !composerD.A(j10)) {
                                i28 = 16;
                            } else {
                                i28 = 32;
                            }
                            i20 |= i28;
                        } else {
                            j10 = j9;
                        }
                        i21 = i8 & 4096;
                        if (i21 != 0) {
                            if ((i7 & 384) == 0) {
                                if (composerD.x(f6)) {
                                    i22 = 256;
                                } else {
                                    i22 = 128;
                                }
                                i20 |= i22;
                            }
                            i23 = i8 & 8192;
                            if (i23 != 0) {
                                i24 = i23;
                                if ((i7 & 3072) == 0) {
                                    i20 |= composerD.changed(jVar) ? 2048 : 1024;
                                }
                                if ((i9 & 306783379) == 306783378 || (i20 & 1171) != 1170) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (composerD.g(z6, i9 & 1)) {
                                    composerD.S();
                                    if ((i6 & 1) != 0 || composerD.s()) {
                                        if (i10 != 0) {
                                            modifier2 = Modifier.INSTANCE;
                                        }
                                        if (i12 != 0) {
                                            function14 = null;
                                        } else {
                                            function14 = function3;
                                        }
                                        if (i14 != 0) {
                                            function7 = null;
                                        }
                                        if (i16 != 0) {
                                            function8 = null;
                                        }
                                        if (i18 != 0) {
                                            function9 = null;
                                        }
                                        if ((i8 & 128) != 0) {
                                            i9 &= -29360129;
                                            x1VarC = a.f12575a.c(composerD, 6);
                                        }
                                        if ((i8 & 256) != 0) {
                                            jA = a.f12575a.a(composerD, 6);
                                            i9 &= -234881025;
                                        } else {
                                            jA = j6;
                                        }
                                        if ((i8 & 512) != 0) {
                                            jB = a.f12575a.b(composerD, 6);
                                            i9 = (-1879048193) & i9;
                                        } else {
                                            jB = j7;
                                        }
                                        if ((i8 & 1024) != 0) {
                                            jE = a.f12575a.e(composerD, 6);
                                            i20 &= -15;
                                        } else {
                                            jE = j8;
                                        }
                                        if ((i8 & 2048) != 0) {
                                            jD = a.f12575a.d(composerD, 6);
                                            i20 &= -113;
                                        } else {
                                            jD = j10;
                                        }
                                        if (i21 != 0) {
                                            f8 = a.f12575a.f();
                                        } else {
                                            f8 = f6;
                                        }
                                        if (i24 != 0) {
                                            jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                        } else {
                                            jVar3 = jVar;
                                        }
                                        function15 = function8;
                                        function16 = function9;
                                        x1Var3 = x1VarC;
                                        modifier4 = modifier2;
                                        i25 = 94478519;
                                        int i33 = i9;
                                        function17 = function7;
                                        function18 = function14;
                                        j15 = jA;
                                        j16 = jE;
                                        long j19 = jD;
                                        i26 = i33;
                                        i27 = i20;
                                        j17 = jB;
                                        j18 = j19;
                                    } else {
                                        composerD.r();
                                        if ((i8 & 128) != 0) {
                                            i9 &= -29360129;
                                        }
                                        if ((i8 & 256) != 0) {
                                            i9 &= -234881025;
                                        }
                                        if ((i8 & 512) != 0) {
                                            i9 &= -1879048193;
                                        }
                                        if ((i8 & 1024) != 0) {
                                            i20 &= -15;
                                        }
                                        if ((i8 & 2048) != 0) {
                                            i20 &= -113;
                                        }
                                        j16 = j8;
                                        f8 = f6;
                                        jVar3 = jVar;
                                        j18 = j10;
                                        i26 = i9;
                                        function15 = function8;
                                        function16 = function9;
                                        x1Var3 = x1VarC;
                                        i27 = i20;
                                        modifier4 = modifier2;
                                        i25 = 94478519;
                                        j15 = j6;
                                        j17 = j7;
                                        function17 = function7;
                                        function18 = function3;
                                    }
                                    composerD.J();
                                    if (d.P()) {
                                        d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                                    }
                                    composer2 = composerD;
                                    C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                                    if (d.P()) {
                                        d.X();
                                    }
                                    modifier3 = modifier4;
                                    function10 = function18;
                                    function11 = function17;
                                    function12 = function15;
                                    function13 = function16;
                                    x1Var2 = x1Var3;
                                    j13 = j15;
                                    j14 = j17;
                                    j11 = j16;
                                    j12 = j18;
                                    f7 = f8;
                                    jVar2 = jVar3;
                                } else {
                                    composer2 = composerD;
                                    composer2.r();
                                    function10 = function3;
                                    f7 = f6;
                                    jVar2 = jVar;
                                    x1Var2 = x1VarC;
                                    modifier3 = modifier2;
                                    j11 = j8;
                                    j12 = j10;
                                    function11 = function7;
                                    function12 = function8;
                                    function13 = function9;
                                    j13 = j6;
                                    j14 = j7;
                                }
                                d3VarF = composer2.F();
                                if (d3VarF != null) {
                                    d3VarF.a(new Function2() { // from class: g1.j
                                        public final Object invoke(Object obj, Object obj2) {
                                            return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                }
                            }
                            i20 |= 3072;
                            i24 = i23;
                            if ((i9 & 306783379) == 306783378) {
                                z6 = true;
                            } else {
                                z6 = true;
                            }
                            if (composerD.g(z6, i9 & 1)) {
                                composerD.S();
                                if ((i6 & 1) != 0) {
                                    if (i10 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i12 != 0) {
                                        function14 = null;
                                    } else {
                                        function14 = function3;
                                    }
                                    if (i14 != 0) {
                                        function7 = null;
                                    }
                                    if (i16 != 0) {
                                        function8 = null;
                                    }
                                    if (i18 != 0) {
                                        function9 = null;
                                    }
                                    if ((i8 & 128) != 0) {
                                        i9 &= -29360129;
                                        x1VarC = a.f12575a.c(composerD, 6);
                                    }
                                    if ((i8 & 256) != 0) {
                                        jA = a.f12575a.a(composerD, 6);
                                        i9 &= -234881025;
                                    } else {
                                        jA = j6;
                                    }
                                    if ((i8 & 512) != 0) {
                                        jB = a.f12575a.b(composerD, 6);
                                        i9 = (-1879048193) & i9;
                                    } else {
                                        jB = j7;
                                    }
                                    if ((i8 & 1024) != 0) {
                                        jE = a.f12575a.e(composerD, 6);
                                        i20 &= -15;
                                    } else {
                                        jE = j8;
                                    }
                                    if ((i8 & 2048) != 0) {
                                        jD = a.f12575a.d(composerD, 6);
                                        i20 &= -113;
                                    } else {
                                        jD = j10;
                                    }
                                    if (i21 != 0) {
                                        f8 = a.f12575a.f();
                                    } else {
                                        f8 = f6;
                                    }
                                    if (i24 != 0) {
                                        jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                    } else {
                                        jVar3 = jVar;
                                    }
                                    function15 = function8;
                                    function16 = function9;
                                    x1Var3 = x1VarC;
                                    modifier4 = modifier2;
                                    i25 = 94478519;
                                    int i34 = i9;
                                    function17 = function7;
                                    function18 = function14;
                                    j15 = jA;
                                    j16 = jE;
                                    long j110 = jD;
                                    i26 = i34;
                                    i27 = i20;
                                    j17 = jB;
                                    j18 = j110;
                                } else {
                                    if (i10 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i12 != 0) {
                                        function14 = null;
                                    } else {
                                        function14 = function3;
                                    }
                                    if (i14 != 0) {
                                        function7 = null;
                                    }
                                    if (i16 != 0) {
                                        function8 = null;
                                    }
                                    if (i18 != 0) {
                                        function9 = null;
                                    }
                                    if ((i8 & 128) != 0) {
                                        i9 &= -29360129;
                                        x1VarC = a.f12575a.c(composerD, 6);
                                    }
                                    if ((i8 & 256) != 0) {
                                        jA = a.f12575a.a(composerD, 6);
                                        i9 &= -234881025;
                                    } else {
                                        jA = j6;
                                    }
                                    if ((i8 & 512) != 0) {
                                        jB = a.f12575a.b(composerD, 6);
                                        i9 = (-1879048193) & i9;
                                    } else {
                                        jB = j7;
                                    }
                                    if ((i8 & 1024) != 0) {
                                        jE = a.f12575a.e(composerD, 6);
                                        i20 &= -15;
                                    } else {
                                        jE = j8;
                                    }
                                    if ((i8 & 2048) != 0) {
                                        jD = a.f12575a.d(composerD, 6);
                                        i20 &= -113;
                                    } else {
                                        jD = j10;
                                    }
                                    if (i21 != 0) {
                                        f8 = a.f12575a.f();
                                    } else {
                                        f8 = f6;
                                    }
                                    if (i24 != 0) {
                                        jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                    } else {
                                        jVar3 = jVar;
                                    }
                                    function15 = function8;
                                    function16 = function9;
                                    x1Var3 = x1VarC;
                                    modifier4 = modifier2;
                                    i25 = 94478519;
                                    int i35 = i9;
                                    function17 = function7;
                                    function18 = function14;
                                    j15 = jA;
                                    j16 = jE;
                                    long j111 = jD;
                                    i26 = i35;
                                    i27 = i20;
                                    j17 = jB;
                                    j18 = j111;
                                }
                                composerD.J();
                                if (d.P()) {
                                    d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                                }
                                composer2 = composerD;
                                C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                                if (d.P()) {
                                    d.X();
                                }
                                modifier3 = modifier4;
                                function10 = function18;
                                function11 = function17;
                                function12 = function15;
                                function13 = function16;
                                x1Var2 = x1Var3;
                                j13 = j15;
                                j14 = j17;
                                j11 = j16;
                                j12 = j18;
                                f7 = f8;
                                jVar2 = jVar3;
                            } else {
                                composer2 = composerD;
                                composer2.r();
                                function10 = function3;
                                f7 = f6;
                                jVar2 = jVar;
                                x1Var2 = x1VarC;
                                modifier3 = modifier2;
                                j11 = j8;
                                j12 = j10;
                                function11 = function7;
                                function12 = function8;
                                function13 = function9;
                                j13 = j6;
                                j14 = j7;
                            }
                            d3VarF = composer2.F();
                            if (d3VarF != null) {
                                d3VarF.a(new Function2() { // from class: g1.j
                                    public final Object invoke(Object obj, Object obj2) {
                                        return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i20 |= 384;
                        i23 = i8 & 8192;
                        if (i23 != 0) {
                            i24 = i23;
                            if ((i7 & 3072) == 0) {
                                i20 |= composerD.changed(jVar) ? 2048 : 1024;
                            }
                            if ((i9 & 306783379) == 306783378) {
                                z6 = true;
                            } else {
                                z6 = true;
                            }
                            if (composerD.g(z6, i9 & 1)) {
                                composerD.S();
                                if ((i6 & 1) != 0) {
                                    if (i10 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i12 != 0) {
                                        function14 = null;
                                    } else {
                                        function14 = function3;
                                    }
                                    if (i14 != 0) {
                                        function7 = null;
                                    }
                                    if (i16 != 0) {
                                        function8 = null;
                                    }
                                    if (i18 != 0) {
                                        function9 = null;
                                    }
                                    if ((i8 & 128) != 0) {
                                        i9 &= -29360129;
                                        x1VarC = a.f12575a.c(composerD, 6);
                                    }
                                    if ((i8 & 256) != 0) {
                                        jA = a.f12575a.a(composerD, 6);
                                        i9 &= -234881025;
                                    } else {
                                        jA = j6;
                                    }
                                    if ((i8 & 512) != 0) {
                                        jB = a.f12575a.b(composerD, 6);
                                        i9 = (-1879048193) & i9;
                                    } else {
                                        jB = j7;
                                    }
                                    if ((i8 & 1024) != 0) {
                                        jE = a.f12575a.e(composerD, 6);
                                        i20 &= -15;
                                    } else {
                                        jE = j8;
                                    }
                                    if ((i8 & 2048) != 0) {
                                        jD = a.f12575a.d(composerD, 6);
                                        i20 &= -113;
                                    } else {
                                        jD = j10;
                                    }
                                    if (i21 != 0) {
                                        f8 = a.f12575a.f();
                                    } else {
                                        f8 = f6;
                                    }
                                    if (i24 != 0) {
                                        jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                    } else {
                                        jVar3 = jVar;
                                    }
                                    function15 = function8;
                                    function16 = function9;
                                    x1Var3 = x1VarC;
                                    modifier4 = modifier2;
                                    i25 = 94478519;
                                    int i36 = i9;
                                    function17 = function7;
                                    function18 = function14;
                                    j15 = jA;
                                    j16 = jE;
                                    long j112 = jD;
                                    i26 = i36;
                                    i27 = i20;
                                    j17 = jB;
                                    j18 = j112;
                                } else {
                                    if (i10 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i12 != 0) {
                                        function14 = null;
                                    } else {
                                        function14 = function3;
                                    }
                                    if (i14 != 0) {
                                        function7 = null;
                                    }
                                    if (i16 != 0) {
                                        function8 = null;
                                    }
                                    if (i18 != 0) {
                                        function9 = null;
                                    }
                                    if ((i8 & 128) != 0) {
                                        i9 &= -29360129;
                                        x1VarC = a.f12575a.c(composerD, 6);
                                    }
                                    if ((i8 & 256) != 0) {
                                        jA = a.f12575a.a(composerD, 6);
                                        i9 &= -234881025;
                                    } else {
                                        jA = j6;
                                    }
                                    if ((i8 & 512) != 0) {
                                        jB = a.f12575a.b(composerD, 6);
                                        i9 = (-1879048193) & i9;
                                    } else {
                                        jB = j7;
                                    }
                                    if ((i8 & 1024) != 0) {
                                        jE = a.f12575a.e(composerD, 6);
                                        i20 &= -15;
                                    } else {
                                        jE = j8;
                                    }
                                    if ((i8 & 2048) != 0) {
                                        jD = a.f12575a.d(composerD, 6);
                                        i20 &= -113;
                                    } else {
                                        jD = j10;
                                    }
                                    if (i21 != 0) {
                                        f8 = a.f12575a.f();
                                    } else {
                                        f8 = f6;
                                    }
                                    if (i24 != 0) {
                                        jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                    } else {
                                        jVar3 = jVar;
                                    }
                                    function15 = function8;
                                    function16 = function9;
                                    x1Var3 = x1VarC;
                                    modifier4 = modifier2;
                                    i25 = 94478519;
                                    int i37 = i9;
                                    function17 = function7;
                                    function18 = function14;
                                    j15 = jA;
                                    j16 = jE;
                                    long j113 = jD;
                                    i26 = i37;
                                    i27 = i20;
                                    j17 = jB;
                                    j18 = j113;
                                }
                                composerD.J();
                                if (d.P()) {
                                    d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                                }
                                composer2 = composerD;
                                C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                                if (d.P()) {
                                    d.X();
                                }
                                modifier3 = modifier4;
                                function10 = function18;
                                function11 = function17;
                                function12 = function15;
                                function13 = function16;
                                x1Var2 = x1Var3;
                                j13 = j15;
                                j14 = j17;
                                j11 = j16;
                                j12 = j18;
                                f7 = f8;
                                jVar2 = jVar3;
                            } else {
                                composer2 = composerD;
                                composer2.r();
                                function10 = function3;
                                f7 = f6;
                                jVar2 = jVar;
                                x1Var2 = x1VarC;
                                modifier3 = modifier2;
                                j11 = j8;
                                j12 = j10;
                                function11 = function7;
                                function12 = function8;
                                function13 = function9;
                                j13 = j6;
                                j14 = j7;
                            }
                            d3VarF = composer2.F();
                            if (d3VarF != null) {
                                d3VarF.a(new Function2() { // from class: g1.j
                                    public final Object invoke(Object obj, Object obj2) {
                                        return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i20 |= 3072;
                        i24 = i23;
                        if ((i9 & 306783379) == 306783378) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i12 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function3;
                                }
                                if (i14 != 0) {
                                    function7 = null;
                                }
                                if (i16 != 0) {
                                    function8 = null;
                                }
                                if (i18 != 0) {
                                    function9 = null;
                                }
                                if ((i8 & 128) != 0) {
                                    i9 &= -29360129;
                                    x1VarC = a.f12575a.c(composerD, 6);
                                }
                                if ((i8 & 256) != 0) {
                                    jA = a.f12575a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    jA = j6;
                                }
                                if ((i8 & 512) != 0) {
                                    jB = a.f12575a.b(composerD, 6);
                                    i9 = (-1879048193) & i9;
                                } else {
                                    jB = j7;
                                }
                                if ((i8 & 1024) != 0) {
                                    jE = a.f12575a.e(composerD, 6);
                                    i20 &= -15;
                                } else {
                                    jE = j8;
                                }
                                if ((i8 & 2048) != 0) {
                                    jD = a.f12575a.d(composerD, 6);
                                    i20 &= -113;
                                } else {
                                    jD = j10;
                                }
                                if (i21 != 0) {
                                    f8 = a.f12575a.f();
                                } else {
                                    f8 = f6;
                                }
                                if (i24 != 0) {
                                    jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    jVar3 = jVar;
                                }
                                function15 = function8;
                                function16 = function9;
                                x1Var3 = x1VarC;
                                modifier4 = modifier2;
                                i25 = 94478519;
                                int i38 = i9;
                                function17 = function7;
                                function18 = function14;
                                j15 = jA;
                                j16 = jE;
                                long j114 = jD;
                                i26 = i38;
                                i27 = i20;
                                j17 = jB;
                                j18 = j114;
                            } else {
                                if (i10 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i12 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function3;
                                }
                                if (i14 != 0) {
                                    function7 = null;
                                }
                                if (i16 != 0) {
                                    function8 = null;
                                }
                                if (i18 != 0) {
                                    function9 = null;
                                }
                                if ((i8 & 128) != 0) {
                                    i9 &= -29360129;
                                    x1VarC = a.f12575a.c(composerD, 6);
                                }
                                if ((i8 & 256) != 0) {
                                    jA = a.f12575a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    jA = j6;
                                }
                                if ((i8 & 512) != 0) {
                                    jB = a.f12575a.b(composerD, 6);
                                    i9 = (-1879048193) & i9;
                                } else {
                                    jB = j7;
                                }
                                if ((i8 & 1024) != 0) {
                                    jE = a.f12575a.e(composerD, 6);
                                    i20 &= -15;
                                } else {
                                    jE = j8;
                                }
                                if ((i8 & 2048) != 0) {
                                    jD = a.f12575a.d(composerD, 6);
                                    i20 &= -113;
                                } else {
                                    jD = j10;
                                }
                                if (i21 != 0) {
                                    f8 = a.f12575a.f();
                                } else {
                                    f8 = f6;
                                }
                                if (i24 != 0) {
                                    jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    jVar3 = jVar;
                                }
                                function15 = function8;
                                function16 = function9;
                                x1Var3 = x1VarC;
                                modifier4 = modifier2;
                                i25 = 94478519;
                                int i39 = i9;
                                function17 = function7;
                                function18 = function14;
                                j15 = jA;
                                j16 = jE;
                                long j115 = jD;
                                i26 = i39;
                                i27 = i20;
                                j17 = jB;
                                j18 = j115;
                            }
                            composerD.J();
                            if (d.P()) {
                                d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                            }
                            composer2 = composerD;
                            C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier4;
                            function10 = function18;
                            function11 = function17;
                            function12 = function15;
                            function13 = function16;
                            x1Var2 = x1Var3;
                            j13 = j15;
                            j14 = j17;
                            j11 = j16;
                            j12 = j18;
                            f7 = f8;
                            jVar2 = jVar3;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            function10 = function3;
                            f7 = f6;
                            jVar2 = jVar;
                            x1Var2 = x1VarC;
                            modifier3 = modifier2;
                            j11 = j8;
                            j12 = j10;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            j13 = j6;
                            j14 = j7;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.j
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 24576;
                    function7 = function4;
                    i16 = i8 & 32;
                    if (i16 != 0) {
                        i9 |= 196608;
                        function8 = function5;
                    } else {
                        function8 = function5;
                        if ((i6 & 196608) == 0) {
                            if (composerD.R(function8)) {
                                i17 = 131072;
                            } else {
                                i17 = 65536;
                            }
                            i9 |= i17;
                        }
                    }
                    i18 = i8 & 64;
                    if (i18 != 0) {
                        i9 |= 1572864;
                        function9 = function6;
                    } else {
                        function9 = function6;
                        if ((i6 & 1572864) == 0) {
                            if (composerD.R(function9)) {
                                i19 = 1048576;
                            } else {
                                i19 = 524288;
                            }
                            i9 |= i19;
                        }
                    }
                    if ((i6 & 12582912) == 0) {
                        if ((i8 & 128) == 0) {
                            x1VarC = x1Var;
                            if (composerD.changed(x1VarC)) {
                            }
                            i9 |= i32;
                        } else {
                            x1VarC = x1Var;
                        }
                        i9 |= i32;
                    } else {
                        x1VarC = x1Var;
                    }
                    if ((i6 & 100663296) != 0) {
                        if ((i8 & 256) == 0) {
                            i31 = 33554432;
                        } else {
                            i31 = 33554432;
                        }
                        i9 |= i31;
                    }
                    if ((805306368 & i6) != 0) {
                        if ((i8 & 512) == 0) {
                            i30 = 268435456;
                        } else {
                            i30 = 268435456;
                        }
                        i9 |= i30;
                    }
                    if ((i7 & 6) == 0) {
                        if ((i8 & 1024) == 0) {
                            i29 = 2;
                        } else {
                            i29 = 2;
                        }
                        i20 = i7 | i29;
                    } else {
                        i20 = i7;
                    }
                    if ((i7 & 48) == 0) {
                        j10 = j9;
                        if ((i8 & 2048) == 0) {
                            i28 = 16;
                        } else {
                            i28 = 16;
                        }
                        i20 |= i28;
                    } else {
                        j10 = j9;
                    }
                    i21 = i8 & 4096;
                    if (i21 != 0) {
                        if ((i7 & 384) == 0) {
                            if (composerD.x(f6)) {
                                i22 = 256;
                            } else {
                                i22 = 128;
                            }
                            i20 |= i22;
                        }
                        i23 = i8 & 8192;
                        if (i23 != 0) {
                            i24 = i23;
                            if ((i7 & 3072) == 0) {
                                i20 |= composerD.changed(jVar) ? 2048 : 1024;
                            }
                            if ((i9 & 306783379) == 306783378) {
                                z6 = true;
                            } else {
                                z6 = true;
                            }
                            if (composerD.g(z6, i9 & 1)) {
                                composerD.S();
                                if ((i6 & 1) != 0) {
                                    if (i10 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i12 != 0) {
                                        function14 = null;
                                    } else {
                                        function14 = function3;
                                    }
                                    if (i14 != 0) {
                                        function7 = null;
                                    }
                                    if (i16 != 0) {
                                        function8 = null;
                                    }
                                    if (i18 != 0) {
                                        function9 = null;
                                    }
                                    if ((i8 & 128) != 0) {
                                        i9 &= -29360129;
                                        x1VarC = a.f12575a.c(composerD, 6);
                                    }
                                    if ((i8 & 256) != 0) {
                                        jA = a.f12575a.a(composerD, 6);
                                        i9 &= -234881025;
                                    } else {
                                        jA = j6;
                                    }
                                    if ((i8 & 512) != 0) {
                                        jB = a.f12575a.b(composerD, 6);
                                        i9 = (-1879048193) & i9;
                                    } else {
                                        jB = j7;
                                    }
                                    if ((i8 & 1024) != 0) {
                                        jE = a.f12575a.e(composerD, 6);
                                        i20 &= -15;
                                    } else {
                                        jE = j8;
                                    }
                                    if ((i8 & 2048) != 0) {
                                        jD = a.f12575a.d(composerD, 6);
                                        i20 &= -113;
                                    } else {
                                        jD = j10;
                                    }
                                    if (i21 != 0) {
                                        f8 = a.f12575a.f();
                                    } else {
                                        f8 = f6;
                                    }
                                    if (i24 != 0) {
                                        jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                    } else {
                                        jVar3 = jVar;
                                    }
                                    function15 = function8;
                                    function16 = function9;
                                    x1Var3 = x1VarC;
                                    modifier4 = modifier2;
                                    i25 = 94478519;
                                    int i310 = i9;
                                    function17 = function7;
                                    function18 = function14;
                                    j15 = jA;
                                    j16 = jE;
                                    long j116 = jD;
                                    i26 = i310;
                                    i27 = i20;
                                    j17 = jB;
                                    j18 = j116;
                                } else {
                                    if (i10 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i12 != 0) {
                                        function14 = null;
                                    } else {
                                        function14 = function3;
                                    }
                                    if (i14 != 0) {
                                        function7 = null;
                                    }
                                    if (i16 != 0) {
                                        function8 = null;
                                    }
                                    if (i18 != 0) {
                                        function9 = null;
                                    }
                                    if ((i8 & 128) != 0) {
                                        i9 &= -29360129;
                                        x1VarC = a.f12575a.c(composerD, 6);
                                    }
                                    if ((i8 & 256) != 0) {
                                        jA = a.f12575a.a(composerD, 6);
                                        i9 &= -234881025;
                                    } else {
                                        jA = j6;
                                    }
                                    if ((i8 & 512) != 0) {
                                        jB = a.f12575a.b(composerD, 6);
                                        i9 = (-1879048193) & i9;
                                    } else {
                                        jB = j7;
                                    }
                                    if ((i8 & 1024) != 0) {
                                        jE = a.f12575a.e(composerD, 6);
                                        i20 &= -15;
                                    } else {
                                        jE = j8;
                                    }
                                    if ((i8 & 2048) != 0) {
                                        jD = a.f12575a.d(composerD, 6);
                                        i20 &= -113;
                                    } else {
                                        jD = j10;
                                    }
                                    if (i21 != 0) {
                                        f8 = a.f12575a.f();
                                    } else {
                                        f8 = f6;
                                    }
                                    if (i24 != 0) {
                                        jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                    } else {
                                        jVar3 = jVar;
                                    }
                                    function15 = function8;
                                    function16 = function9;
                                    x1Var3 = x1VarC;
                                    modifier4 = modifier2;
                                    i25 = 94478519;
                                    int i311 = i9;
                                    function17 = function7;
                                    function18 = function14;
                                    j15 = jA;
                                    j16 = jE;
                                    long j117 = jD;
                                    i26 = i311;
                                    i27 = i20;
                                    j17 = jB;
                                    j18 = j117;
                                }
                                composerD.J();
                                if (d.P()) {
                                    d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                                }
                                composer2 = composerD;
                                C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                                if (d.P()) {
                                    d.X();
                                }
                                modifier3 = modifier4;
                                function10 = function18;
                                function11 = function17;
                                function12 = function15;
                                function13 = function16;
                                x1Var2 = x1Var3;
                                j13 = j15;
                                j14 = j17;
                                j11 = j16;
                                j12 = j18;
                                f7 = f8;
                                jVar2 = jVar3;
                            } else {
                                composer2 = composerD;
                                composer2.r();
                                function10 = function3;
                                f7 = f6;
                                jVar2 = jVar;
                                x1Var2 = x1VarC;
                                modifier3 = modifier2;
                                j11 = j8;
                                j12 = j10;
                                function11 = function7;
                                function12 = function8;
                                function13 = function9;
                                j13 = j6;
                                j14 = j7;
                            }
                            d3VarF = composer2.F();
                            if (d3VarF != null) {
                                d3VarF.a(new Function2() { // from class: g1.j
                                    public final Object invoke(Object obj, Object obj2) {
                                        return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i20 |= 3072;
                        i24 = i23;
                        if ((i9 & 306783379) == 306783378) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i12 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function3;
                                }
                                if (i14 != 0) {
                                    function7 = null;
                                }
                                if (i16 != 0) {
                                    function8 = null;
                                }
                                if (i18 != 0) {
                                    function9 = null;
                                }
                                if ((i8 & 128) != 0) {
                                    i9 &= -29360129;
                                    x1VarC = a.f12575a.c(composerD, 6);
                                }
                                if ((i8 & 256) != 0) {
                                    jA = a.f12575a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    jA = j6;
                                }
                                if ((i8 & 512) != 0) {
                                    jB = a.f12575a.b(composerD, 6);
                                    i9 = (-1879048193) & i9;
                                } else {
                                    jB = j7;
                                }
                                if ((i8 & 1024) != 0) {
                                    jE = a.f12575a.e(composerD, 6);
                                    i20 &= -15;
                                } else {
                                    jE = j8;
                                }
                                if ((i8 & 2048) != 0) {
                                    jD = a.f12575a.d(composerD, 6);
                                    i20 &= -113;
                                } else {
                                    jD = j10;
                                }
                                if (i21 != 0) {
                                    f8 = a.f12575a.f();
                                } else {
                                    f8 = f6;
                                }
                                if (i24 != 0) {
                                    jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    jVar3 = jVar;
                                }
                                function15 = function8;
                                function16 = function9;
                                x1Var3 = x1VarC;
                                modifier4 = modifier2;
                                i25 = 94478519;
                                int i312 = i9;
                                function17 = function7;
                                function18 = function14;
                                j15 = jA;
                                j16 = jE;
                                long j118 = jD;
                                i26 = i312;
                                i27 = i20;
                                j17 = jB;
                                j18 = j118;
                            } else {
                                if (i10 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i12 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function3;
                                }
                                if (i14 != 0) {
                                    function7 = null;
                                }
                                if (i16 != 0) {
                                    function8 = null;
                                }
                                if (i18 != 0) {
                                    function9 = null;
                                }
                                if ((i8 & 128) != 0) {
                                    i9 &= -29360129;
                                    x1VarC = a.f12575a.c(composerD, 6);
                                }
                                if ((i8 & 256) != 0) {
                                    jA = a.f12575a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    jA = j6;
                                }
                                if ((i8 & 512) != 0) {
                                    jB = a.f12575a.b(composerD, 6);
                                    i9 = (-1879048193) & i9;
                                } else {
                                    jB = j7;
                                }
                                if ((i8 & 1024) != 0) {
                                    jE = a.f12575a.e(composerD, 6);
                                    i20 &= -15;
                                } else {
                                    jE = j8;
                                }
                                if ((i8 & 2048) != 0) {
                                    jD = a.f12575a.d(composerD, 6);
                                    i20 &= -113;
                                } else {
                                    jD = j10;
                                }
                                if (i21 != 0) {
                                    f8 = a.f12575a.f();
                                } else {
                                    f8 = f6;
                                }
                                if (i24 != 0) {
                                    jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    jVar3 = jVar;
                                }
                                function15 = function8;
                                function16 = function9;
                                x1Var3 = x1VarC;
                                modifier4 = modifier2;
                                i25 = 94478519;
                                int i313 = i9;
                                function17 = function7;
                                function18 = function14;
                                j15 = jA;
                                j16 = jE;
                                long j119 = jD;
                                i26 = i313;
                                i27 = i20;
                                j17 = jB;
                                j18 = j119;
                            }
                            composerD.J();
                            if (d.P()) {
                                d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                            }
                            composer2 = composerD;
                            C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier4;
                            function10 = function18;
                            function11 = function17;
                            function12 = function15;
                            function13 = function16;
                            x1Var2 = x1Var3;
                            j13 = j15;
                            j14 = j17;
                            j11 = j16;
                            j12 = j18;
                            f7 = f8;
                            jVar2 = jVar3;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            function10 = function3;
                            f7 = f6;
                            jVar2 = jVar;
                            x1Var2 = x1VarC;
                            modifier3 = modifier2;
                            j11 = j8;
                            j12 = j10;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            j13 = j6;
                            j14 = j7;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.j
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i20 |= 384;
                    i23 = i8 & 8192;
                    if (i23 != 0) {
                        i24 = i23;
                        if ((i7 & 3072) == 0) {
                            i20 |= composerD.changed(jVar) ? 2048 : 1024;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i12 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function3;
                                }
                                if (i14 != 0) {
                                    function7 = null;
                                }
                                if (i16 != 0) {
                                    function8 = null;
                                }
                                if (i18 != 0) {
                                    function9 = null;
                                }
                                if ((i8 & 128) != 0) {
                                    i9 &= -29360129;
                                    x1VarC = a.f12575a.c(composerD, 6);
                                }
                                if ((i8 & 256) != 0) {
                                    jA = a.f12575a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    jA = j6;
                                }
                                if ((i8 & 512) != 0) {
                                    jB = a.f12575a.b(composerD, 6);
                                    i9 = (-1879048193) & i9;
                                } else {
                                    jB = j7;
                                }
                                if ((i8 & 1024) != 0) {
                                    jE = a.f12575a.e(composerD, 6);
                                    i20 &= -15;
                                } else {
                                    jE = j8;
                                }
                                if ((i8 & 2048) != 0) {
                                    jD = a.f12575a.d(composerD, 6);
                                    i20 &= -113;
                                } else {
                                    jD = j10;
                                }
                                if (i21 != 0) {
                                    f8 = a.f12575a.f();
                                } else {
                                    f8 = f6;
                                }
                                if (i24 != 0) {
                                    jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    jVar3 = jVar;
                                }
                                function15 = function8;
                                function16 = function9;
                                x1Var3 = x1VarC;
                                modifier4 = modifier2;
                                i25 = 94478519;
                                int i314 = i9;
                                function17 = function7;
                                function18 = function14;
                                j15 = jA;
                                j16 = jE;
                                long j1110 = jD;
                                i26 = i314;
                                i27 = i20;
                                j17 = jB;
                                j18 = j1110;
                            } else {
                                if (i10 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i12 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function3;
                                }
                                if (i14 != 0) {
                                    function7 = null;
                                }
                                if (i16 != 0) {
                                    function8 = null;
                                }
                                if (i18 != 0) {
                                    function9 = null;
                                }
                                if ((i8 & 128) != 0) {
                                    i9 &= -29360129;
                                    x1VarC = a.f12575a.c(composerD, 6);
                                }
                                if ((i8 & 256) != 0) {
                                    jA = a.f12575a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    jA = j6;
                                }
                                if ((i8 & 512) != 0) {
                                    jB = a.f12575a.b(composerD, 6);
                                    i9 = (-1879048193) & i9;
                                } else {
                                    jB = j7;
                                }
                                if ((i8 & 1024) != 0) {
                                    jE = a.f12575a.e(composerD, 6);
                                    i20 &= -15;
                                } else {
                                    jE = j8;
                                }
                                if ((i8 & 2048) != 0) {
                                    jD = a.f12575a.d(composerD, 6);
                                    i20 &= -113;
                                } else {
                                    jD = j10;
                                }
                                if (i21 != 0) {
                                    f8 = a.f12575a.f();
                                } else {
                                    f8 = f6;
                                }
                                if (i24 != 0) {
                                    jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    jVar3 = jVar;
                                }
                                function15 = function8;
                                function16 = function9;
                                x1Var3 = x1VarC;
                                modifier4 = modifier2;
                                i25 = 94478519;
                                int i315 = i9;
                                function17 = function7;
                                function18 = function14;
                                j15 = jA;
                                j16 = jE;
                                long j1111 = jD;
                                i26 = i315;
                                i27 = i20;
                                j17 = jB;
                                j18 = j1111;
                            }
                            composerD.J();
                            if (d.P()) {
                                d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                            }
                            composer2 = composerD;
                            C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier4;
                            function10 = function18;
                            function11 = function17;
                            function12 = function15;
                            function13 = function16;
                            x1Var2 = x1Var3;
                            j13 = j15;
                            j14 = j17;
                            j11 = j16;
                            j12 = j18;
                            f7 = f8;
                            jVar2 = jVar3;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            function10 = function3;
                            f7 = f6;
                            jVar2 = jVar;
                            x1Var2 = x1VarC;
                            modifier3 = modifier2;
                            j11 = j8;
                            j12 = j10;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            j13 = j6;
                            j14 = j7;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.j
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i20 |= 3072;
                    i24 = i23;
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i316 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j1112 = jD;
                            i26 = i316;
                            i27 = i20;
                            j17 = jB;
                            j18 = j1112;
                        } else {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i317 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j1113 = jD;
                            i26 = i317;
                            i27 = i20;
                            j17 = jB;
                            j18 = j1113;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                        }
                        composer2 = composerD;
                        C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                        function10 = function18;
                        function11 = function17;
                        function12 = function15;
                        function13 = function16;
                        x1Var2 = x1Var3;
                        j13 = j15;
                        j14 = j17;
                        j11 = j16;
                        j12 = j18;
                        f7 = f8;
                        jVar2 = jVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        function10 = function3;
                        f7 = f6;
                        jVar2 = jVar;
                        x1Var2 = x1VarC;
                        modifier3 = modifier2;
                        j11 = j8;
                        j12 = j10;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        j13 = j6;
                        j14 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.j
                            public final Object invoke(Object obj, Object obj2) {
                                return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 3072;
                i14 = i8 & 16;
                if (i14 != 0) {
                    if ((i6 & 24576) == 0) {
                        function7 = function4;
                        if (composerD.R(function7)) {
                            i15 = 16384;
                        } else {
                            i15 = 8192;
                        }
                        i9 |= i15;
                    }
                    i16 = i8 & 32;
                    if (i16 != 0) {
                        i9 |= 196608;
                        function8 = function5;
                    } else {
                        function8 = function5;
                        if ((i6 & 196608) == 0) {
                            if (composerD.R(function8)) {
                                i17 = 131072;
                            } else {
                                i17 = 65536;
                            }
                            i9 |= i17;
                        }
                    }
                    i18 = i8 & 64;
                    if (i18 != 0) {
                        i9 |= 1572864;
                        function9 = function6;
                    } else {
                        function9 = function6;
                        if ((i6 & 1572864) == 0) {
                            if (composerD.R(function9)) {
                                i19 = 1048576;
                            } else {
                                i19 = 524288;
                            }
                            i9 |= i19;
                        }
                    }
                    if ((i6 & 12582912) == 0) {
                        if ((i8 & 128) == 0) {
                            x1VarC = x1Var;
                            if (composerD.changed(x1VarC)) {
                            }
                            i9 |= i32;
                        } else {
                            x1VarC = x1Var;
                        }
                        i9 |= i32;
                    } else {
                        x1VarC = x1Var;
                    }
                    if ((i6 & 100663296) != 0) {
                        if ((i8 & 256) == 0) {
                            i31 = 33554432;
                        } else {
                            i31 = 33554432;
                        }
                        i9 |= i31;
                    }
                    if ((805306368 & i6) != 0) {
                        if ((i8 & 512) == 0) {
                            i30 = 268435456;
                        } else {
                            i30 = 268435456;
                        }
                        i9 |= i30;
                    }
                    if ((i7 & 6) == 0) {
                        if ((i8 & 1024) == 0) {
                            i29 = 2;
                        } else {
                            i29 = 2;
                        }
                        i20 = i7 | i29;
                    } else {
                        i20 = i7;
                    }
                    if ((i7 & 48) == 0) {
                        j10 = j9;
                        if ((i8 & 2048) == 0) {
                            i28 = 16;
                        } else {
                            i28 = 16;
                        }
                        i20 |= i28;
                    } else {
                        j10 = j9;
                    }
                    i21 = i8 & 4096;
                    if (i21 != 0) {
                        if ((i7 & 384) == 0) {
                            if (composerD.x(f6)) {
                                i22 = 256;
                            } else {
                                i22 = 128;
                            }
                            i20 |= i22;
                        }
                        i23 = i8 & 8192;
                        if (i23 != 0) {
                            i24 = i23;
                            if ((i7 & 3072) == 0) {
                                i20 |= composerD.changed(jVar) ? 2048 : 1024;
                            }
                            if ((i9 & 306783379) == 306783378) {
                                z6 = true;
                            } else {
                                z6 = true;
                            }
                            if (composerD.g(z6, i9 & 1)) {
                                composerD.S();
                                if ((i6 & 1) != 0) {
                                    if (i10 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i12 != 0) {
                                        function14 = null;
                                    } else {
                                        function14 = function3;
                                    }
                                    if (i14 != 0) {
                                        function7 = null;
                                    }
                                    if (i16 != 0) {
                                        function8 = null;
                                    }
                                    if (i18 != 0) {
                                        function9 = null;
                                    }
                                    if ((i8 & 128) != 0) {
                                        i9 &= -29360129;
                                        x1VarC = a.f12575a.c(composerD, 6);
                                    }
                                    if ((i8 & 256) != 0) {
                                        jA = a.f12575a.a(composerD, 6);
                                        i9 &= -234881025;
                                    } else {
                                        jA = j6;
                                    }
                                    if ((i8 & 512) != 0) {
                                        jB = a.f12575a.b(composerD, 6);
                                        i9 = (-1879048193) & i9;
                                    } else {
                                        jB = j7;
                                    }
                                    if ((i8 & 1024) != 0) {
                                        jE = a.f12575a.e(composerD, 6);
                                        i20 &= -15;
                                    } else {
                                        jE = j8;
                                    }
                                    if ((i8 & 2048) != 0) {
                                        jD = a.f12575a.d(composerD, 6);
                                        i20 &= -113;
                                    } else {
                                        jD = j10;
                                    }
                                    if (i21 != 0) {
                                        f8 = a.f12575a.f();
                                    } else {
                                        f8 = f6;
                                    }
                                    if (i24 != 0) {
                                        jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                    } else {
                                        jVar3 = jVar;
                                    }
                                    function15 = function8;
                                    function16 = function9;
                                    x1Var3 = x1VarC;
                                    modifier4 = modifier2;
                                    i25 = 94478519;
                                    int i318 = i9;
                                    function17 = function7;
                                    function18 = function14;
                                    j15 = jA;
                                    j16 = jE;
                                    long j1114 = jD;
                                    i26 = i318;
                                    i27 = i20;
                                    j17 = jB;
                                    j18 = j1114;
                                } else {
                                    if (i10 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i12 != 0) {
                                        function14 = null;
                                    } else {
                                        function14 = function3;
                                    }
                                    if (i14 != 0) {
                                        function7 = null;
                                    }
                                    if (i16 != 0) {
                                        function8 = null;
                                    }
                                    if (i18 != 0) {
                                        function9 = null;
                                    }
                                    if ((i8 & 128) != 0) {
                                        i9 &= -29360129;
                                        x1VarC = a.f12575a.c(composerD, 6);
                                    }
                                    if ((i8 & 256) != 0) {
                                        jA = a.f12575a.a(composerD, 6);
                                        i9 &= -234881025;
                                    } else {
                                        jA = j6;
                                    }
                                    if ((i8 & 512) != 0) {
                                        jB = a.f12575a.b(composerD, 6);
                                        i9 = (-1879048193) & i9;
                                    } else {
                                        jB = j7;
                                    }
                                    if ((i8 & 1024) != 0) {
                                        jE = a.f12575a.e(composerD, 6);
                                        i20 &= -15;
                                    } else {
                                        jE = j8;
                                    }
                                    if ((i8 & 2048) != 0) {
                                        jD = a.f12575a.d(composerD, 6);
                                        i20 &= -113;
                                    } else {
                                        jD = j10;
                                    }
                                    if (i21 != 0) {
                                        f8 = a.f12575a.f();
                                    } else {
                                        f8 = f6;
                                    }
                                    if (i24 != 0) {
                                        jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                    } else {
                                        jVar3 = jVar;
                                    }
                                    function15 = function8;
                                    function16 = function9;
                                    x1Var3 = x1VarC;
                                    modifier4 = modifier2;
                                    i25 = 94478519;
                                    int i319 = i9;
                                    function17 = function7;
                                    function18 = function14;
                                    j15 = jA;
                                    j16 = jE;
                                    long j1115 = jD;
                                    i26 = i319;
                                    i27 = i20;
                                    j17 = jB;
                                    j18 = j1115;
                                }
                                composerD.J();
                                if (d.P()) {
                                    d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                                }
                                composer2 = composerD;
                                C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                                if (d.P()) {
                                    d.X();
                                }
                                modifier3 = modifier4;
                                function10 = function18;
                                function11 = function17;
                                function12 = function15;
                                function13 = function16;
                                x1Var2 = x1Var3;
                                j13 = j15;
                                j14 = j17;
                                j11 = j16;
                                j12 = j18;
                                f7 = f8;
                                jVar2 = jVar3;
                            } else {
                                composer2 = composerD;
                                composer2.r();
                                function10 = function3;
                                f7 = f6;
                                jVar2 = jVar;
                                x1Var2 = x1VarC;
                                modifier3 = modifier2;
                                j11 = j8;
                                j12 = j10;
                                function11 = function7;
                                function12 = function8;
                                function13 = function9;
                                j13 = j6;
                                j14 = j7;
                            }
                            d3VarF = composer2.F();
                            if (d3VarF != null) {
                                d3VarF.a(new Function2() { // from class: g1.j
                                    public final Object invoke(Object obj, Object obj2) {
                                        return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i20 |= 3072;
                        i24 = i23;
                        if ((i9 & 306783379) == 306783378) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i12 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function3;
                                }
                                if (i14 != 0) {
                                    function7 = null;
                                }
                                if (i16 != 0) {
                                    function8 = null;
                                }
                                if (i18 != 0) {
                                    function9 = null;
                                }
                                if ((i8 & 128) != 0) {
                                    i9 &= -29360129;
                                    x1VarC = a.f12575a.c(composerD, 6);
                                }
                                if ((i8 & 256) != 0) {
                                    jA = a.f12575a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    jA = j6;
                                }
                                if ((i8 & 512) != 0) {
                                    jB = a.f12575a.b(composerD, 6);
                                    i9 = (-1879048193) & i9;
                                } else {
                                    jB = j7;
                                }
                                if ((i8 & 1024) != 0) {
                                    jE = a.f12575a.e(composerD, 6);
                                    i20 &= -15;
                                } else {
                                    jE = j8;
                                }
                                if ((i8 & 2048) != 0) {
                                    jD = a.f12575a.d(composerD, 6);
                                    i20 &= -113;
                                } else {
                                    jD = j10;
                                }
                                if (i21 != 0) {
                                    f8 = a.f12575a.f();
                                } else {
                                    f8 = f6;
                                }
                                if (i24 != 0) {
                                    jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    jVar3 = jVar;
                                }
                                function15 = function8;
                                function16 = function9;
                                x1Var3 = x1VarC;
                                modifier4 = modifier2;
                                i25 = 94478519;
                                int i3110 = i9;
                                function17 = function7;
                                function18 = function14;
                                j15 = jA;
                                j16 = jE;
                                long j1116 = jD;
                                i26 = i3110;
                                i27 = i20;
                                j17 = jB;
                                j18 = j1116;
                            } else {
                                if (i10 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i12 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function3;
                                }
                                if (i14 != 0) {
                                    function7 = null;
                                }
                                if (i16 != 0) {
                                    function8 = null;
                                }
                                if (i18 != 0) {
                                    function9 = null;
                                }
                                if ((i8 & 128) != 0) {
                                    i9 &= -29360129;
                                    x1VarC = a.f12575a.c(composerD, 6);
                                }
                                if ((i8 & 256) != 0) {
                                    jA = a.f12575a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    jA = j6;
                                }
                                if ((i8 & 512) != 0) {
                                    jB = a.f12575a.b(composerD, 6);
                                    i9 = (-1879048193) & i9;
                                } else {
                                    jB = j7;
                                }
                                if ((i8 & 1024) != 0) {
                                    jE = a.f12575a.e(composerD, 6);
                                    i20 &= -15;
                                } else {
                                    jE = j8;
                                }
                                if ((i8 & 2048) != 0) {
                                    jD = a.f12575a.d(composerD, 6);
                                    i20 &= -113;
                                } else {
                                    jD = j10;
                                }
                                if (i21 != 0) {
                                    f8 = a.f12575a.f();
                                } else {
                                    f8 = f6;
                                }
                                if (i24 != 0) {
                                    jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    jVar3 = jVar;
                                }
                                function15 = function8;
                                function16 = function9;
                                x1Var3 = x1VarC;
                                modifier4 = modifier2;
                                i25 = 94478519;
                                int i3111 = i9;
                                function17 = function7;
                                function18 = function14;
                                j15 = jA;
                                j16 = jE;
                                long j1117 = jD;
                                i26 = i3111;
                                i27 = i20;
                                j17 = jB;
                                j18 = j1117;
                            }
                            composerD.J();
                            if (d.P()) {
                                d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                            }
                            composer2 = composerD;
                            C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier4;
                            function10 = function18;
                            function11 = function17;
                            function12 = function15;
                            function13 = function16;
                            x1Var2 = x1Var3;
                            j13 = j15;
                            j14 = j17;
                            j11 = j16;
                            j12 = j18;
                            f7 = f8;
                            jVar2 = jVar3;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            function10 = function3;
                            f7 = f6;
                            jVar2 = jVar;
                            x1Var2 = x1VarC;
                            modifier3 = modifier2;
                            j11 = j8;
                            j12 = j10;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            j13 = j6;
                            j14 = j7;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.j
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i20 |= 384;
                    i23 = i8 & 8192;
                    if (i23 != 0) {
                        i24 = i23;
                        if ((i7 & 3072) == 0) {
                            i20 |= composerD.changed(jVar) ? 2048 : 1024;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i12 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function3;
                                }
                                if (i14 != 0) {
                                    function7 = null;
                                }
                                if (i16 != 0) {
                                    function8 = null;
                                }
                                if (i18 != 0) {
                                    function9 = null;
                                }
                                if ((i8 & 128) != 0) {
                                    i9 &= -29360129;
                                    x1VarC = a.f12575a.c(composerD, 6);
                                }
                                if ((i8 & 256) != 0) {
                                    jA = a.f12575a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    jA = j6;
                                }
                                if ((i8 & 512) != 0) {
                                    jB = a.f12575a.b(composerD, 6);
                                    i9 = (-1879048193) & i9;
                                } else {
                                    jB = j7;
                                }
                                if ((i8 & 1024) != 0) {
                                    jE = a.f12575a.e(composerD, 6);
                                    i20 &= -15;
                                } else {
                                    jE = j8;
                                }
                                if ((i8 & 2048) != 0) {
                                    jD = a.f12575a.d(composerD, 6);
                                    i20 &= -113;
                                } else {
                                    jD = j10;
                                }
                                if (i21 != 0) {
                                    f8 = a.f12575a.f();
                                } else {
                                    f8 = f6;
                                }
                                if (i24 != 0) {
                                    jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    jVar3 = jVar;
                                }
                                function15 = function8;
                                function16 = function9;
                                x1Var3 = x1VarC;
                                modifier4 = modifier2;
                                i25 = 94478519;
                                int i3112 = i9;
                                function17 = function7;
                                function18 = function14;
                                j15 = jA;
                                j16 = jE;
                                long j1118 = jD;
                                i26 = i3112;
                                i27 = i20;
                                j17 = jB;
                                j18 = j1118;
                            } else {
                                if (i10 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i12 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function3;
                                }
                                if (i14 != 0) {
                                    function7 = null;
                                }
                                if (i16 != 0) {
                                    function8 = null;
                                }
                                if (i18 != 0) {
                                    function9 = null;
                                }
                                if ((i8 & 128) != 0) {
                                    i9 &= -29360129;
                                    x1VarC = a.f12575a.c(composerD, 6);
                                }
                                if ((i8 & 256) != 0) {
                                    jA = a.f12575a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    jA = j6;
                                }
                                if ((i8 & 512) != 0) {
                                    jB = a.f12575a.b(composerD, 6);
                                    i9 = (-1879048193) & i9;
                                } else {
                                    jB = j7;
                                }
                                if ((i8 & 1024) != 0) {
                                    jE = a.f12575a.e(composerD, 6);
                                    i20 &= -15;
                                } else {
                                    jE = j8;
                                }
                                if ((i8 & 2048) != 0) {
                                    jD = a.f12575a.d(composerD, 6);
                                    i20 &= -113;
                                } else {
                                    jD = j10;
                                }
                                if (i21 != 0) {
                                    f8 = a.f12575a.f();
                                } else {
                                    f8 = f6;
                                }
                                if (i24 != 0) {
                                    jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    jVar3 = jVar;
                                }
                                function15 = function8;
                                function16 = function9;
                                x1Var3 = x1VarC;
                                modifier4 = modifier2;
                                i25 = 94478519;
                                int i3113 = i9;
                                function17 = function7;
                                function18 = function14;
                                j15 = jA;
                                j16 = jE;
                                long j1119 = jD;
                                i26 = i3113;
                                i27 = i20;
                                j17 = jB;
                                j18 = j1119;
                            }
                            composerD.J();
                            if (d.P()) {
                                d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                            }
                            composer2 = composerD;
                            C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier4;
                            function10 = function18;
                            function11 = function17;
                            function12 = function15;
                            function13 = function16;
                            x1Var2 = x1Var3;
                            j13 = j15;
                            j14 = j17;
                            j11 = j16;
                            j12 = j18;
                            f7 = f8;
                            jVar2 = jVar3;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            function10 = function3;
                            f7 = f6;
                            jVar2 = jVar;
                            x1Var2 = x1VarC;
                            modifier3 = modifier2;
                            j11 = j8;
                            j12 = j10;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            j13 = j6;
                            j14 = j7;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.j
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i20 |= 3072;
                    i24 = i23;
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i3114 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j11110 = jD;
                            i26 = i3114;
                            i27 = i20;
                            j17 = jB;
                            j18 = j11110;
                        } else {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i3115 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j11111 = jD;
                            i26 = i3115;
                            i27 = i20;
                            j17 = jB;
                            j18 = j11111;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                        }
                        composer2 = composerD;
                        C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                        function10 = function18;
                        function11 = function17;
                        function12 = function15;
                        function13 = function16;
                        x1Var2 = x1Var3;
                        j13 = j15;
                        j14 = j17;
                        j11 = j16;
                        j12 = j18;
                        f7 = f8;
                        jVar2 = jVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        function10 = function3;
                        f7 = f6;
                        jVar2 = jVar;
                        x1Var2 = x1VarC;
                        modifier3 = modifier2;
                        j11 = j8;
                        j12 = j10;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        j13 = j6;
                        j14 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.j
                            public final Object invoke(Object obj, Object obj2) {
                                return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 24576;
                function7 = function4;
                i16 = i8 & 32;
                if (i16 != 0) {
                    i9 |= 196608;
                    function8 = function5;
                } else {
                    function8 = function5;
                    if ((i6 & 196608) == 0) {
                        if (composerD.R(function8)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i9 |= i17;
                    }
                }
                i18 = i8 & 64;
                if (i18 != 0) {
                    i9 |= 1572864;
                    function9 = function6;
                } else {
                    function9 = function6;
                    if ((i6 & 1572864) == 0) {
                        if (composerD.R(function9)) {
                            i19 = 1048576;
                        } else {
                            i19 = 524288;
                        }
                        i9 |= i19;
                    }
                }
                if ((i6 & 12582912) == 0) {
                    if ((i8 & 128) == 0) {
                        x1VarC = x1Var;
                        if (composerD.changed(x1VarC)) {
                        }
                        i9 |= i32;
                    } else {
                        x1VarC = x1Var;
                    }
                    i9 |= i32;
                } else {
                    x1VarC = x1Var;
                }
                if ((i6 & 100663296) != 0) {
                    if ((i8 & 256) == 0) {
                        i31 = 33554432;
                    } else {
                        i31 = 33554432;
                    }
                    i9 |= i31;
                }
                if ((805306368 & i6) != 0) {
                    if ((i8 & 512) == 0) {
                        i30 = 268435456;
                    } else {
                        i30 = 268435456;
                    }
                    i9 |= i30;
                }
                if ((i7 & 6) == 0) {
                    if ((i8 & 1024) == 0) {
                        i29 = 2;
                    } else {
                        i29 = 2;
                    }
                    i20 = i7 | i29;
                } else {
                    i20 = i7;
                }
                if ((i7 & 48) == 0) {
                    j10 = j9;
                    if ((i8 & 2048) == 0) {
                        i28 = 16;
                    } else {
                        i28 = 16;
                    }
                    i20 |= i28;
                } else {
                    j10 = j9;
                }
                i21 = i8 & 4096;
                if (i21 != 0) {
                    if ((i7 & 384) == 0) {
                        if (composerD.x(f6)) {
                            i22 = 256;
                        } else {
                            i22 = 128;
                        }
                        i20 |= i22;
                    }
                    i23 = i8 & 8192;
                    if (i23 != 0) {
                        i24 = i23;
                        if ((i7 & 3072) == 0) {
                            i20 |= composerD.changed(jVar) ? 2048 : 1024;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i12 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function3;
                                }
                                if (i14 != 0) {
                                    function7 = null;
                                }
                                if (i16 != 0) {
                                    function8 = null;
                                }
                                if (i18 != 0) {
                                    function9 = null;
                                }
                                if ((i8 & 128) != 0) {
                                    i9 &= -29360129;
                                    x1VarC = a.f12575a.c(composerD, 6);
                                }
                                if ((i8 & 256) != 0) {
                                    jA = a.f12575a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    jA = j6;
                                }
                                if ((i8 & 512) != 0) {
                                    jB = a.f12575a.b(composerD, 6);
                                    i9 = (-1879048193) & i9;
                                } else {
                                    jB = j7;
                                }
                                if ((i8 & 1024) != 0) {
                                    jE = a.f12575a.e(composerD, 6);
                                    i20 &= -15;
                                } else {
                                    jE = j8;
                                }
                                if ((i8 & 2048) != 0) {
                                    jD = a.f12575a.d(composerD, 6);
                                    i20 &= -113;
                                } else {
                                    jD = j10;
                                }
                                if (i21 != 0) {
                                    f8 = a.f12575a.f();
                                } else {
                                    f8 = f6;
                                }
                                if (i24 != 0) {
                                    jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    jVar3 = jVar;
                                }
                                function15 = function8;
                                function16 = function9;
                                x1Var3 = x1VarC;
                                modifier4 = modifier2;
                                i25 = 94478519;
                                int i3116 = i9;
                                function17 = function7;
                                function18 = function14;
                                j15 = jA;
                                j16 = jE;
                                long j11112 = jD;
                                i26 = i3116;
                                i27 = i20;
                                j17 = jB;
                                j18 = j11112;
                            } else {
                                if (i10 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i12 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function3;
                                }
                                if (i14 != 0) {
                                    function7 = null;
                                }
                                if (i16 != 0) {
                                    function8 = null;
                                }
                                if (i18 != 0) {
                                    function9 = null;
                                }
                                if ((i8 & 128) != 0) {
                                    i9 &= -29360129;
                                    x1VarC = a.f12575a.c(composerD, 6);
                                }
                                if ((i8 & 256) != 0) {
                                    jA = a.f12575a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    jA = j6;
                                }
                                if ((i8 & 512) != 0) {
                                    jB = a.f12575a.b(composerD, 6);
                                    i9 = (-1879048193) & i9;
                                } else {
                                    jB = j7;
                                }
                                if ((i8 & 1024) != 0) {
                                    jE = a.f12575a.e(composerD, 6);
                                    i20 &= -15;
                                } else {
                                    jE = j8;
                                }
                                if ((i8 & 2048) != 0) {
                                    jD = a.f12575a.d(composerD, 6);
                                    i20 &= -113;
                                } else {
                                    jD = j10;
                                }
                                if (i21 != 0) {
                                    f8 = a.f12575a.f();
                                } else {
                                    f8 = f6;
                                }
                                if (i24 != 0) {
                                    jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    jVar3 = jVar;
                                }
                                function15 = function8;
                                function16 = function9;
                                x1Var3 = x1VarC;
                                modifier4 = modifier2;
                                i25 = 94478519;
                                int i3117 = i9;
                                function17 = function7;
                                function18 = function14;
                                j15 = jA;
                                j16 = jE;
                                long j11113 = jD;
                                i26 = i3117;
                                i27 = i20;
                                j17 = jB;
                                j18 = j11113;
                            }
                            composerD.J();
                            if (d.P()) {
                                d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                            }
                            composer2 = composerD;
                            C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier4;
                            function10 = function18;
                            function11 = function17;
                            function12 = function15;
                            function13 = function16;
                            x1Var2 = x1Var3;
                            j13 = j15;
                            j14 = j17;
                            j11 = j16;
                            j12 = j18;
                            f7 = f8;
                            jVar2 = jVar3;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            function10 = function3;
                            f7 = f6;
                            jVar2 = jVar;
                            x1Var2 = x1VarC;
                            modifier3 = modifier2;
                            j11 = j8;
                            j12 = j10;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            j13 = j6;
                            j14 = j7;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.j
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i20 |= 3072;
                    i24 = i23;
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i3118 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j11114 = jD;
                            i26 = i3118;
                            i27 = i20;
                            j17 = jB;
                            j18 = j11114;
                        } else {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i3119 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j11115 = jD;
                            i26 = i3119;
                            i27 = i20;
                            j17 = jB;
                            j18 = j11115;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                        }
                        composer2 = composerD;
                        C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                        function10 = function18;
                        function11 = function17;
                        function12 = function15;
                        function13 = function16;
                        x1Var2 = x1Var3;
                        j13 = j15;
                        j14 = j17;
                        j11 = j16;
                        j12 = j18;
                        f7 = f8;
                        jVar2 = jVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        function10 = function3;
                        f7 = f6;
                        jVar2 = jVar;
                        x1Var2 = x1VarC;
                        modifier3 = modifier2;
                        j11 = j8;
                        j12 = j10;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        j13 = j6;
                        j14 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.j
                            public final Object invoke(Object obj, Object obj2) {
                                return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 384;
                i23 = i8 & 8192;
                if (i23 != 0) {
                    i24 = i23;
                    if ((i7 & 3072) == 0) {
                        i20 |= composerD.changed(jVar) ? 2048 : 1024;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i31110 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j11116 = jD;
                            i26 = i31110;
                            i27 = i20;
                            j17 = jB;
                            j18 = j11116;
                        } else {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i31111 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j11117 = jD;
                            i26 = i31111;
                            i27 = i20;
                            j17 = jB;
                            j18 = j11117;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                        }
                        composer2 = composerD;
                        C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                        function10 = function18;
                        function11 = function17;
                        function12 = function15;
                        function13 = function16;
                        x1Var2 = x1Var3;
                        j13 = j15;
                        j14 = j17;
                        j11 = j16;
                        j12 = j18;
                        f7 = f8;
                        jVar2 = jVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        function10 = function3;
                        f7 = f6;
                        jVar2 = jVar;
                        x1Var2 = x1VarC;
                        modifier3 = modifier2;
                        j11 = j8;
                        j12 = j10;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        j13 = j6;
                        j14 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.j
                            public final Object invoke(Object obj, Object obj2) {
                                return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 3072;
                i24 = i23;
                if ((i9 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            function14 = null;
                        } else {
                            function14 = function3;
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        }
                        if (i18 != 0) {
                            function9 = null;
                        }
                        if ((i8 & 128) != 0) {
                            i9 &= -29360129;
                            x1VarC = a.f12575a.c(composerD, 6);
                        }
                        if ((i8 & 256) != 0) {
                            jA = a.f12575a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            jA = j6;
                        }
                        if ((i8 & 512) != 0) {
                            jB = a.f12575a.b(composerD, 6);
                            i9 = (-1879048193) & i9;
                        } else {
                            jB = j7;
                        }
                        if ((i8 & 1024) != 0) {
                            jE = a.f12575a.e(composerD, 6);
                            i20 &= -15;
                        } else {
                            jE = j8;
                        }
                        if ((i8 & 2048) != 0) {
                            jD = a.f12575a.d(composerD, 6);
                            i20 &= -113;
                        } else {
                            jD = j10;
                        }
                        if (i21 != 0) {
                            f8 = a.f12575a.f();
                        } else {
                            f8 = f6;
                        }
                        if (i24 != 0) {
                            jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            jVar3 = jVar;
                        }
                        function15 = function8;
                        function16 = function9;
                        x1Var3 = x1VarC;
                        modifier4 = modifier2;
                        i25 = 94478519;
                        int i31112 = i9;
                        function17 = function7;
                        function18 = function14;
                        j15 = jA;
                        j16 = jE;
                        long j11118 = jD;
                        i26 = i31112;
                        i27 = i20;
                        j17 = jB;
                        j18 = j11118;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            function14 = null;
                        } else {
                            function14 = function3;
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        }
                        if (i18 != 0) {
                            function9 = null;
                        }
                        if ((i8 & 128) != 0) {
                            i9 &= -29360129;
                            x1VarC = a.f12575a.c(composerD, 6);
                        }
                        if ((i8 & 256) != 0) {
                            jA = a.f12575a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            jA = j6;
                        }
                        if ((i8 & 512) != 0) {
                            jB = a.f12575a.b(composerD, 6);
                            i9 = (-1879048193) & i9;
                        } else {
                            jB = j7;
                        }
                        if ((i8 & 1024) != 0) {
                            jE = a.f12575a.e(composerD, 6);
                            i20 &= -15;
                        } else {
                            jE = j8;
                        }
                        if ((i8 & 2048) != 0) {
                            jD = a.f12575a.d(composerD, 6);
                            i20 &= -113;
                        } else {
                            jD = j10;
                        }
                        if (i21 != 0) {
                            f8 = a.f12575a.f();
                        } else {
                            f8 = f6;
                        }
                        if (i24 != 0) {
                            jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            jVar3 = jVar;
                        }
                        function15 = function8;
                        function16 = function9;
                        x1Var3 = x1VarC;
                        modifier4 = modifier2;
                        i25 = 94478519;
                        int i31113 = i9;
                        function17 = function7;
                        function18 = function14;
                        j15 = jA;
                        j16 = jE;
                        long j11119 = jD;
                        i26 = i31113;
                        i27 = i20;
                        j17 = jB;
                        j18 = j11119;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                    }
                    composer2 = composerD;
                    C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                    function10 = function18;
                    function11 = function17;
                    function12 = function15;
                    function13 = function16;
                    x1Var2 = x1Var3;
                    j13 = j15;
                    j14 = j17;
                    j11 = j16;
                    j12 = j18;
                    f7 = f8;
                    jVar2 = jVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    function10 = function3;
                    f7 = f6;
                    jVar2 = jVar;
                    x1Var2 = x1VarC;
                    modifier3 = modifier2;
                    j11 = j8;
                    j12 = j10;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    j13 = j6;
                    j14 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.j
                        public final Object invoke(Object obj, Object obj2) {
                            return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 384;
            modifier2 = modifier;
            i12 = i8 & 8;
            if (i12 != 0) {
                if ((i6 & 3072) == 0) {
                    if (composerD.R(function3)) {
                        i13 = 2048;
                    } else {
                        i13 = 1024;
                    }
                    i9 |= i13;
                }
                i14 = i8 & 16;
                if (i14 != 0) {
                    if ((i6 & 24576) == 0) {
                        function7 = function4;
                        if (composerD.R(function7)) {
                            i15 = 16384;
                        } else {
                            i15 = 8192;
                        }
                        i9 |= i15;
                    }
                    i16 = i8 & 32;
                    if (i16 != 0) {
                        i9 |= 196608;
                        function8 = function5;
                    } else {
                        function8 = function5;
                        if ((i6 & 196608) == 0) {
                            if (composerD.R(function8)) {
                                i17 = 131072;
                            } else {
                                i17 = 65536;
                            }
                            i9 |= i17;
                        }
                    }
                    i18 = i8 & 64;
                    if (i18 != 0) {
                        i9 |= 1572864;
                        function9 = function6;
                    } else {
                        function9 = function6;
                        if ((i6 & 1572864) == 0) {
                            if (composerD.R(function9)) {
                                i19 = 1048576;
                            } else {
                                i19 = 524288;
                            }
                            i9 |= i19;
                        }
                    }
                    if ((i6 & 12582912) == 0) {
                        if ((i8 & 128) == 0) {
                            x1VarC = x1Var;
                            if (composerD.changed(x1VarC)) {
                            }
                            i9 |= i32;
                        } else {
                            x1VarC = x1Var;
                        }
                        i9 |= i32;
                    } else {
                        x1VarC = x1Var;
                    }
                    if ((i6 & 100663296) != 0) {
                        if ((i8 & 256) == 0) {
                            i31 = 33554432;
                        } else {
                            i31 = 33554432;
                        }
                        i9 |= i31;
                    }
                    if ((805306368 & i6) != 0) {
                        if ((i8 & 512) == 0) {
                            i30 = 268435456;
                        } else {
                            i30 = 268435456;
                        }
                        i9 |= i30;
                    }
                    if ((i7 & 6) == 0) {
                        if ((i8 & 1024) == 0) {
                            i29 = 2;
                        } else {
                            i29 = 2;
                        }
                        i20 = i7 | i29;
                    } else {
                        i20 = i7;
                    }
                    if ((i7 & 48) == 0) {
                        j10 = j9;
                        if ((i8 & 2048) == 0) {
                            i28 = 16;
                        } else {
                            i28 = 16;
                        }
                        i20 |= i28;
                    } else {
                        j10 = j9;
                    }
                    i21 = i8 & 4096;
                    if (i21 != 0) {
                        if ((i7 & 384) == 0) {
                            if (composerD.x(f6)) {
                                i22 = 256;
                            } else {
                                i22 = 128;
                            }
                            i20 |= i22;
                        }
                        i23 = i8 & 8192;
                        if (i23 != 0) {
                            i24 = i23;
                            if ((i7 & 3072) == 0) {
                                i20 |= composerD.changed(jVar) ? 2048 : 1024;
                            }
                            if ((i9 & 306783379) == 306783378) {
                                z6 = true;
                            } else {
                                z6 = true;
                            }
                            if (composerD.g(z6, i9 & 1)) {
                                composerD.S();
                                if ((i6 & 1) != 0) {
                                    if (i10 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i12 != 0) {
                                        function14 = null;
                                    } else {
                                        function14 = function3;
                                    }
                                    if (i14 != 0) {
                                        function7 = null;
                                    }
                                    if (i16 != 0) {
                                        function8 = null;
                                    }
                                    if (i18 != 0) {
                                        function9 = null;
                                    }
                                    if ((i8 & 128) != 0) {
                                        i9 &= -29360129;
                                        x1VarC = a.f12575a.c(composerD, 6);
                                    }
                                    if ((i8 & 256) != 0) {
                                        jA = a.f12575a.a(composerD, 6);
                                        i9 &= -234881025;
                                    } else {
                                        jA = j6;
                                    }
                                    if ((i8 & 512) != 0) {
                                        jB = a.f12575a.b(composerD, 6);
                                        i9 = (-1879048193) & i9;
                                    } else {
                                        jB = j7;
                                    }
                                    if ((i8 & 1024) != 0) {
                                        jE = a.f12575a.e(composerD, 6);
                                        i20 &= -15;
                                    } else {
                                        jE = j8;
                                    }
                                    if ((i8 & 2048) != 0) {
                                        jD = a.f12575a.d(composerD, 6);
                                        i20 &= -113;
                                    } else {
                                        jD = j10;
                                    }
                                    if (i21 != 0) {
                                        f8 = a.f12575a.f();
                                    } else {
                                        f8 = f6;
                                    }
                                    if (i24 != 0) {
                                        jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                    } else {
                                        jVar3 = jVar;
                                    }
                                    function15 = function8;
                                    function16 = function9;
                                    x1Var3 = x1VarC;
                                    modifier4 = modifier2;
                                    i25 = 94478519;
                                    int i31114 = i9;
                                    function17 = function7;
                                    function18 = function14;
                                    j15 = jA;
                                    j16 = jE;
                                    long j111110 = jD;
                                    i26 = i31114;
                                    i27 = i20;
                                    j17 = jB;
                                    j18 = j111110;
                                } else {
                                    if (i10 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i12 != 0) {
                                        function14 = null;
                                    } else {
                                        function14 = function3;
                                    }
                                    if (i14 != 0) {
                                        function7 = null;
                                    }
                                    if (i16 != 0) {
                                        function8 = null;
                                    }
                                    if (i18 != 0) {
                                        function9 = null;
                                    }
                                    if ((i8 & 128) != 0) {
                                        i9 &= -29360129;
                                        x1VarC = a.f12575a.c(composerD, 6);
                                    }
                                    if ((i8 & 256) != 0) {
                                        jA = a.f12575a.a(composerD, 6);
                                        i9 &= -234881025;
                                    } else {
                                        jA = j6;
                                    }
                                    if ((i8 & 512) != 0) {
                                        jB = a.f12575a.b(composerD, 6);
                                        i9 = (-1879048193) & i9;
                                    } else {
                                        jB = j7;
                                    }
                                    if ((i8 & 1024) != 0) {
                                        jE = a.f12575a.e(composerD, 6);
                                        i20 &= -15;
                                    } else {
                                        jE = j8;
                                    }
                                    if ((i8 & 2048) != 0) {
                                        jD = a.f12575a.d(composerD, 6);
                                        i20 &= -113;
                                    } else {
                                        jD = j10;
                                    }
                                    if (i21 != 0) {
                                        f8 = a.f12575a.f();
                                    } else {
                                        f8 = f6;
                                    }
                                    if (i24 != 0) {
                                        jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                    } else {
                                        jVar3 = jVar;
                                    }
                                    function15 = function8;
                                    function16 = function9;
                                    x1Var3 = x1VarC;
                                    modifier4 = modifier2;
                                    i25 = 94478519;
                                    int i31115 = i9;
                                    function17 = function7;
                                    function18 = function14;
                                    j15 = jA;
                                    j16 = jE;
                                    long j111111 = jD;
                                    i26 = i31115;
                                    i27 = i20;
                                    j17 = jB;
                                    j18 = j111111;
                                }
                                composerD.J();
                                if (d.P()) {
                                    d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                                }
                                composer2 = composerD;
                                C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                                if (d.P()) {
                                    d.X();
                                }
                                modifier3 = modifier4;
                                function10 = function18;
                                function11 = function17;
                                function12 = function15;
                                function13 = function16;
                                x1Var2 = x1Var3;
                                j13 = j15;
                                j14 = j17;
                                j11 = j16;
                                j12 = j18;
                                f7 = f8;
                                jVar2 = jVar3;
                            } else {
                                composer2 = composerD;
                                composer2.r();
                                function10 = function3;
                                f7 = f6;
                                jVar2 = jVar;
                                x1Var2 = x1VarC;
                                modifier3 = modifier2;
                                j11 = j8;
                                j12 = j10;
                                function11 = function7;
                                function12 = function8;
                                function13 = function9;
                                j13 = j6;
                                j14 = j7;
                            }
                            d3VarF = composer2.F();
                            if (d3VarF != null) {
                                d3VarF.a(new Function2() { // from class: g1.j
                                    public final Object invoke(Object obj, Object obj2) {
                                        return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i20 |= 3072;
                        i24 = i23;
                        if ((i9 & 306783379) == 306783378) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i12 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function3;
                                }
                                if (i14 != 0) {
                                    function7 = null;
                                }
                                if (i16 != 0) {
                                    function8 = null;
                                }
                                if (i18 != 0) {
                                    function9 = null;
                                }
                                if ((i8 & 128) != 0) {
                                    i9 &= -29360129;
                                    x1VarC = a.f12575a.c(composerD, 6);
                                }
                                if ((i8 & 256) != 0) {
                                    jA = a.f12575a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    jA = j6;
                                }
                                if ((i8 & 512) != 0) {
                                    jB = a.f12575a.b(composerD, 6);
                                    i9 = (-1879048193) & i9;
                                } else {
                                    jB = j7;
                                }
                                if ((i8 & 1024) != 0) {
                                    jE = a.f12575a.e(composerD, 6);
                                    i20 &= -15;
                                } else {
                                    jE = j8;
                                }
                                if ((i8 & 2048) != 0) {
                                    jD = a.f12575a.d(composerD, 6);
                                    i20 &= -113;
                                } else {
                                    jD = j10;
                                }
                                if (i21 != 0) {
                                    f8 = a.f12575a.f();
                                } else {
                                    f8 = f6;
                                }
                                if (i24 != 0) {
                                    jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    jVar3 = jVar;
                                }
                                function15 = function8;
                                function16 = function9;
                                x1Var3 = x1VarC;
                                modifier4 = modifier2;
                                i25 = 94478519;
                                int i31116 = i9;
                                function17 = function7;
                                function18 = function14;
                                j15 = jA;
                                j16 = jE;
                                long j111112 = jD;
                                i26 = i31116;
                                i27 = i20;
                                j17 = jB;
                                j18 = j111112;
                            } else {
                                if (i10 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i12 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function3;
                                }
                                if (i14 != 0) {
                                    function7 = null;
                                }
                                if (i16 != 0) {
                                    function8 = null;
                                }
                                if (i18 != 0) {
                                    function9 = null;
                                }
                                if ((i8 & 128) != 0) {
                                    i9 &= -29360129;
                                    x1VarC = a.f12575a.c(composerD, 6);
                                }
                                if ((i8 & 256) != 0) {
                                    jA = a.f12575a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    jA = j6;
                                }
                                if ((i8 & 512) != 0) {
                                    jB = a.f12575a.b(composerD, 6);
                                    i9 = (-1879048193) & i9;
                                } else {
                                    jB = j7;
                                }
                                if ((i8 & 1024) != 0) {
                                    jE = a.f12575a.e(composerD, 6);
                                    i20 &= -15;
                                } else {
                                    jE = j8;
                                }
                                if ((i8 & 2048) != 0) {
                                    jD = a.f12575a.d(composerD, 6);
                                    i20 &= -113;
                                } else {
                                    jD = j10;
                                }
                                if (i21 != 0) {
                                    f8 = a.f12575a.f();
                                } else {
                                    f8 = f6;
                                }
                                if (i24 != 0) {
                                    jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    jVar3 = jVar;
                                }
                                function15 = function8;
                                function16 = function9;
                                x1Var3 = x1VarC;
                                modifier4 = modifier2;
                                i25 = 94478519;
                                int i31117 = i9;
                                function17 = function7;
                                function18 = function14;
                                j15 = jA;
                                j16 = jE;
                                long j111113 = jD;
                                i26 = i31117;
                                i27 = i20;
                                j17 = jB;
                                j18 = j111113;
                            }
                            composerD.J();
                            if (d.P()) {
                                d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                            }
                            composer2 = composerD;
                            C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier4;
                            function10 = function18;
                            function11 = function17;
                            function12 = function15;
                            function13 = function16;
                            x1Var2 = x1Var3;
                            j13 = j15;
                            j14 = j17;
                            j11 = j16;
                            j12 = j18;
                            f7 = f8;
                            jVar2 = jVar3;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            function10 = function3;
                            f7 = f6;
                            jVar2 = jVar;
                            x1Var2 = x1VarC;
                            modifier3 = modifier2;
                            j11 = j8;
                            j12 = j10;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            j13 = j6;
                            j14 = j7;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.j
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i20 |= 384;
                    i23 = i8 & 8192;
                    if (i23 != 0) {
                        i24 = i23;
                        if ((i7 & 3072) == 0) {
                            i20 |= composerD.changed(jVar) ? 2048 : 1024;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i12 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function3;
                                }
                                if (i14 != 0) {
                                    function7 = null;
                                }
                                if (i16 != 0) {
                                    function8 = null;
                                }
                                if (i18 != 0) {
                                    function9 = null;
                                }
                                if ((i8 & 128) != 0) {
                                    i9 &= -29360129;
                                    x1VarC = a.f12575a.c(composerD, 6);
                                }
                                if ((i8 & 256) != 0) {
                                    jA = a.f12575a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    jA = j6;
                                }
                                if ((i8 & 512) != 0) {
                                    jB = a.f12575a.b(composerD, 6);
                                    i9 = (-1879048193) & i9;
                                } else {
                                    jB = j7;
                                }
                                if ((i8 & 1024) != 0) {
                                    jE = a.f12575a.e(composerD, 6);
                                    i20 &= -15;
                                } else {
                                    jE = j8;
                                }
                                if ((i8 & 2048) != 0) {
                                    jD = a.f12575a.d(composerD, 6);
                                    i20 &= -113;
                                } else {
                                    jD = j10;
                                }
                                if (i21 != 0) {
                                    f8 = a.f12575a.f();
                                } else {
                                    f8 = f6;
                                }
                                if (i24 != 0) {
                                    jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    jVar3 = jVar;
                                }
                                function15 = function8;
                                function16 = function9;
                                x1Var3 = x1VarC;
                                modifier4 = modifier2;
                                i25 = 94478519;
                                int i31118 = i9;
                                function17 = function7;
                                function18 = function14;
                                j15 = jA;
                                j16 = jE;
                                long j111114 = jD;
                                i26 = i31118;
                                i27 = i20;
                                j17 = jB;
                                j18 = j111114;
                            } else {
                                if (i10 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i12 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function3;
                                }
                                if (i14 != 0) {
                                    function7 = null;
                                }
                                if (i16 != 0) {
                                    function8 = null;
                                }
                                if (i18 != 0) {
                                    function9 = null;
                                }
                                if ((i8 & 128) != 0) {
                                    i9 &= -29360129;
                                    x1VarC = a.f12575a.c(composerD, 6);
                                }
                                if ((i8 & 256) != 0) {
                                    jA = a.f12575a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    jA = j6;
                                }
                                if ((i8 & 512) != 0) {
                                    jB = a.f12575a.b(composerD, 6);
                                    i9 = (-1879048193) & i9;
                                } else {
                                    jB = j7;
                                }
                                if ((i8 & 1024) != 0) {
                                    jE = a.f12575a.e(composerD, 6);
                                    i20 &= -15;
                                } else {
                                    jE = j8;
                                }
                                if ((i8 & 2048) != 0) {
                                    jD = a.f12575a.d(composerD, 6);
                                    i20 &= -113;
                                } else {
                                    jD = j10;
                                }
                                if (i21 != 0) {
                                    f8 = a.f12575a.f();
                                } else {
                                    f8 = f6;
                                }
                                if (i24 != 0) {
                                    jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    jVar3 = jVar;
                                }
                                function15 = function8;
                                function16 = function9;
                                x1Var3 = x1VarC;
                                modifier4 = modifier2;
                                i25 = 94478519;
                                int i31119 = i9;
                                function17 = function7;
                                function18 = function14;
                                j15 = jA;
                                j16 = jE;
                                long j111115 = jD;
                                i26 = i31119;
                                i27 = i20;
                                j17 = jB;
                                j18 = j111115;
                            }
                            composerD.J();
                            if (d.P()) {
                                d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                            }
                            composer2 = composerD;
                            C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier4;
                            function10 = function18;
                            function11 = function17;
                            function12 = function15;
                            function13 = function16;
                            x1Var2 = x1Var3;
                            j13 = j15;
                            j14 = j17;
                            j11 = j16;
                            j12 = j18;
                            f7 = f8;
                            jVar2 = jVar3;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            function10 = function3;
                            f7 = f6;
                            jVar2 = jVar;
                            x1Var2 = x1VarC;
                            modifier3 = modifier2;
                            j11 = j8;
                            j12 = j10;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            j13 = j6;
                            j14 = j7;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.j
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i20 |= 3072;
                    i24 = i23;
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i311110 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j111116 = jD;
                            i26 = i311110;
                            i27 = i20;
                            j17 = jB;
                            j18 = j111116;
                        } else {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i311111 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j111117 = jD;
                            i26 = i311111;
                            i27 = i20;
                            j17 = jB;
                            j18 = j111117;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                        }
                        composer2 = composerD;
                        C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                        function10 = function18;
                        function11 = function17;
                        function12 = function15;
                        function13 = function16;
                        x1Var2 = x1Var3;
                        j13 = j15;
                        j14 = j17;
                        j11 = j16;
                        j12 = j18;
                        f7 = f8;
                        jVar2 = jVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        function10 = function3;
                        f7 = f6;
                        jVar2 = jVar;
                        x1Var2 = x1VarC;
                        modifier3 = modifier2;
                        j11 = j8;
                        j12 = j10;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        j13 = j6;
                        j14 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.j
                            public final Object invoke(Object obj, Object obj2) {
                                return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 24576;
                function7 = function4;
                i16 = i8 & 32;
                if (i16 != 0) {
                    i9 |= 196608;
                    function8 = function5;
                } else {
                    function8 = function5;
                    if ((i6 & 196608) == 0) {
                        if (composerD.R(function8)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i9 |= i17;
                    }
                }
                i18 = i8 & 64;
                if (i18 != 0) {
                    i9 |= 1572864;
                    function9 = function6;
                } else {
                    function9 = function6;
                    if ((i6 & 1572864) == 0) {
                        if (composerD.R(function9)) {
                            i19 = 1048576;
                        } else {
                            i19 = 524288;
                        }
                        i9 |= i19;
                    }
                }
                if ((i6 & 12582912) == 0) {
                    if ((i8 & 128) == 0) {
                        x1VarC = x1Var;
                        if (composerD.changed(x1VarC)) {
                        }
                        i9 |= i32;
                    } else {
                        x1VarC = x1Var;
                    }
                    i9 |= i32;
                } else {
                    x1VarC = x1Var;
                }
                if ((i6 & 100663296) != 0) {
                    if ((i8 & 256) == 0) {
                        i31 = 33554432;
                    } else {
                        i31 = 33554432;
                    }
                    i9 |= i31;
                }
                if ((805306368 & i6) != 0) {
                    if ((i8 & 512) == 0) {
                        i30 = 268435456;
                    } else {
                        i30 = 268435456;
                    }
                    i9 |= i30;
                }
                if ((i7 & 6) == 0) {
                    if ((i8 & 1024) == 0) {
                        i29 = 2;
                    } else {
                        i29 = 2;
                    }
                    i20 = i7 | i29;
                } else {
                    i20 = i7;
                }
                if ((i7 & 48) == 0) {
                    j10 = j9;
                    if ((i8 & 2048) == 0) {
                        i28 = 16;
                    } else {
                        i28 = 16;
                    }
                    i20 |= i28;
                } else {
                    j10 = j9;
                }
                i21 = i8 & 4096;
                if (i21 != 0) {
                    if ((i7 & 384) == 0) {
                        if (composerD.x(f6)) {
                            i22 = 256;
                        } else {
                            i22 = 128;
                        }
                        i20 |= i22;
                    }
                    i23 = i8 & 8192;
                    if (i23 != 0) {
                        i24 = i23;
                        if ((i7 & 3072) == 0) {
                            i20 |= composerD.changed(jVar) ? 2048 : 1024;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i12 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function3;
                                }
                                if (i14 != 0) {
                                    function7 = null;
                                }
                                if (i16 != 0) {
                                    function8 = null;
                                }
                                if (i18 != 0) {
                                    function9 = null;
                                }
                                if ((i8 & 128) != 0) {
                                    i9 &= -29360129;
                                    x1VarC = a.f12575a.c(composerD, 6);
                                }
                                if ((i8 & 256) != 0) {
                                    jA = a.f12575a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    jA = j6;
                                }
                                if ((i8 & 512) != 0) {
                                    jB = a.f12575a.b(composerD, 6);
                                    i9 = (-1879048193) & i9;
                                } else {
                                    jB = j7;
                                }
                                if ((i8 & 1024) != 0) {
                                    jE = a.f12575a.e(composerD, 6);
                                    i20 &= -15;
                                } else {
                                    jE = j8;
                                }
                                if ((i8 & 2048) != 0) {
                                    jD = a.f12575a.d(composerD, 6);
                                    i20 &= -113;
                                } else {
                                    jD = j10;
                                }
                                if (i21 != 0) {
                                    f8 = a.f12575a.f();
                                } else {
                                    f8 = f6;
                                }
                                if (i24 != 0) {
                                    jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    jVar3 = jVar;
                                }
                                function15 = function8;
                                function16 = function9;
                                x1Var3 = x1VarC;
                                modifier4 = modifier2;
                                i25 = 94478519;
                                int i311112 = i9;
                                function17 = function7;
                                function18 = function14;
                                j15 = jA;
                                j16 = jE;
                                long j111118 = jD;
                                i26 = i311112;
                                i27 = i20;
                                j17 = jB;
                                j18 = j111118;
                            } else {
                                if (i10 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i12 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function3;
                                }
                                if (i14 != 0) {
                                    function7 = null;
                                }
                                if (i16 != 0) {
                                    function8 = null;
                                }
                                if (i18 != 0) {
                                    function9 = null;
                                }
                                if ((i8 & 128) != 0) {
                                    i9 &= -29360129;
                                    x1VarC = a.f12575a.c(composerD, 6);
                                }
                                if ((i8 & 256) != 0) {
                                    jA = a.f12575a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    jA = j6;
                                }
                                if ((i8 & 512) != 0) {
                                    jB = a.f12575a.b(composerD, 6);
                                    i9 = (-1879048193) & i9;
                                } else {
                                    jB = j7;
                                }
                                if ((i8 & 1024) != 0) {
                                    jE = a.f12575a.e(composerD, 6);
                                    i20 &= -15;
                                } else {
                                    jE = j8;
                                }
                                if ((i8 & 2048) != 0) {
                                    jD = a.f12575a.d(composerD, 6);
                                    i20 &= -113;
                                } else {
                                    jD = j10;
                                }
                                if (i21 != 0) {
                                    f8 = a.f12575a.f();
                                } else {
                                    f8 = f6;
                                }
                                if (i24 != 0) {
                                    jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    jVar3 = jVar;
                                }
                                function15 = function8;
                                function16 = function9;
                                x1Var3 = x1VarC;
                                modifier4 = modifier2;
                                i25 = 94478519;
                                int i311113 = i9;
                                function17 = function7;
                                function18 = function14;
                                j15 = jA;
                                j16 = jE;
                                long j111119 = jD;
                                i26 = i311113;
                                i27 = i20;
                                j17 = jB;
                                j18 = j111119;
                            }
                            composerD.J();
                            if (d.P()) {
                                d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                            }
                            composer2 = composerD;
                            C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier4;
                            function10 = function18;
                            function11 = function17;
                            function12 = function15;
                            function13 = function16;
                            x1Var2 = x1Var3;
                            j13 = j15;
                            j14 = j17;
                            j11 = j16;
                            j12 = j18;
                            f7 = f8;
                            jVar2 = jVar3;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            function10 = function3;
                            f7 = f6;
                            jVar2 = jVar;
                            x1Var2 = x1VarC;
                            modifier3 = modifier2;
                            j11 = j8;
                            j12 = j10;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            j13 = j6;
                            j14 = j7;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.j
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i20 |= 3072;
                    i24 = i23;
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i311114 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j1111110 = jD;
                            i26 = i311114;
                            i27 = i20;
                            j17 = jB;
                            j18 = j1111110;
                        } else {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i311115 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j1111111 = jD;
                            i26 = i311115;
                            i27 = i20;
                            j17 = jB;
                            j18 = j1111111;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                        }
                        composer2 = composerD;
                        C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                        function10 = function18;
                        function11 = function17;
                        function12 = function15;
                        function13 = function16;
                        x1Var2 = x1Var3;
                        j13 = j15;
                        j14 = j17;
                        j11 = j16;
                        j12 = j18;
                        f7 = f8;
                        jVar2 = jVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        function10 = function3;
                        f7 = f6;
                        jVar2 = jVar;
                        x1Var2 = x1VarC;
                        modifier3 = modifier2;
                        j11 = j8;
                        j12 = j10;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        j13 = j6;
                        j14 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.j
                            public final Object invoke(Object obj, Object obj2) {
                                return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 384;
                i23 = i8 & 8192;
                if (i23 != 0) {
                    i24 = i23;
                    if ((i7 & 3072) == 0) {
                        i20 |= composerD.changed(jVar) ? 2048 : 1024;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i311116 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j1111112 = jD;
                            i26 = i311116;
                            i27 = i20;
                            j17 = jB;
                            j18 = j1111112;
                        } else {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i311117 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j1111113 = jD;
                            i26 = i311117;
                            i27 = i20;
                            j17 = jB;
                            j18 = j1111113;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                        }
                        composer2 = composerD;
                        C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                        function10 = function18;
                        function11 = function17;
                        function12 = function15;
                        function13 = function16;
                        x1Var2 = x1Var3;
                        j13 = j15;
                        j14 = j17;
                        j11 = j16;
                        j12 = j18;
                        f7 = f8;
                        jVar2 = jVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        function10 = function3;
                        f7 = f6;
                        jVar2 = jVar;
                        x1Var2 = x1VarC;
                        modifier3 = modifier2;
                        j11 = j8;
                        j12 = j10;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        j13 = j6;
                        j14 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.j
                            public final Object invoke(Object obj, Object obj2) {
                                return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 3072;
                i24 = i23;
                if ((i9 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            function14 = null;
                        } else {
                            function14 = function3;
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        }
                        if (i18 != 0) {
                            function9 = null;
                        }
                        if ((i8 & 128) != 0) {
                            i9 &= -29360129;
                            x1VarC = a.f12575a.c(composerD, 6);
                        }
                        if ((i8 & 256) != 0) {
                            jA = a.f12575a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            jA = j6;
                        }
                        if ((i8 & 512) != 0) {
                            jB = a.f12575a.b(composerD, 6);
                            i9 = (-1879048193) & i9;
                        } else {
                            jB = j7;
                        }
                        if ((i8 & 1024) != 0) {
                            jE = a.f12575a.e(composerD, 6);
                            i20 &= -15;
                        } else {
                            jE = j8;
                        }
                        if ((i8 & 2048) != 0) {
                            jD = a.f12575a.d(composerD, 6);
                            i20 &= -113;
                        } else {
                            jD = j10;
                        }
                        if (i21 != 0) {
                            f8 = a.f12575a.f();
                        } else {
                            f8 = f6;
                        }
                        if (i24 != 0) {
                            jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            jVar3 = jVar;
                        }
                        function15 = function8;
                        function16 = function9;
                        x1Var3 = x1VarC;
                        modifier4 = modifier2;
                        i25 = 94478519;
                        int i311118 = i9;
                        function17 = function7;
                        function18 = function14;
                        j15 = jA;
                        j16 = jE;
                        long j1111114 = jD;
                        i26 = i311118;
                        i27 = i20;
                        j17 = jB;
                        j18 = j1111114;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            function14 = null;
                        } else {
                            function14 = function3;
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        }
                        if (i18 != 0) {
                            function9 = null;
                        }
                        if ((i8 & 128) != 0) {
                            i9 &= -29360129;
                            x1VarC = a.f12575a.c(composerD, 6);
                        }
                        if ((i8 & 256) != 0) {
                            jA = a.f12575a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            jA = j6;
                        }
                        if ((i8 & 512) != 0) {
                            jB = a.f12575a.b(composerD, 6);
                            i9 = (-1879048193) & i9;
                        } else {
                            jB = j7;
                        }
                        if ((i8 & 1024) != 0) {
                            jE = a.f12575a.e(composerD, 6);
                            i20 &= -15;
                        } else {
                            jE = j8;
                        }
                        if ((i8 & 2048) != 0) {
                            jD = a.f12575a.d(composerD, 6);
                            i20 &= -113;
                        } else {
                            jD = j10;
                        }
                        if (i21 != 0) {
                            f8 = a.f12575a.f();
                        } else {
                            f8 = f6;
                        }
                        if (i24 != 0) {
                            jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            jVar3 = jVar;
                        }
                        function15 = function8;
                        function16 = function9;
                        x1Var3 = x1VarC;
                        modifier4 = modifier2;
                        i25 = 94478519;
                        int i311119 = i9;
                        function17 = function7;
                        function18 = function14;
                        j15 = jA;
                        j16 = jE;
                        long j1111115 = jD;
                        i26 = i311119;
                        i27 = i20;
                        j17 = jB;
                        j18 = j1111115;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                    }
                    composer2 = composerD;
                    C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                    function10 = function18;
                    function11 = function17;
                    function12 = function15;
                    function13 = function16;
                    x1Var2 = x1Var3;
                    j13 = j15;
                    j14 = j17;
                    j11 = j16;
                    j12 = j18;
                    f7 = f8;
                    jVar2 = jVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    function10 = function3;
                    f7 = f6;
                    jVar2 = jVar;
                    x1Var2 = x1VarC;
                    modifier3 = modifier2;
                    j11 = j8;
                    j12 = j10;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    j13 = j6;
                    j14 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.j
                        public final Object invoke(Object obj, Object obj2) {
                            return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 3072;
            i14 = i8 & 16;
            if (i14 != 0) {
                if ((i6 & 24576) == 0) {
                    function7 = function4;
                    if (composerD.R(function7)) {
                        i15 = 16384;
                    } else {
                        i15 = 8192;
                    }
                    i9 |= i15;
                }
                i16 = i8 & 32;
                if (i16 != 0) {
                    i9 |= 196608;
                    function8 = function5;
                } else {
                    function8 = function5;
                    if ((i6 & 196608) == 0) {
                        if (composerD.R(function8)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i9 |= i17;
                    }
                }
                i18 = i8 & 64;
                if (i18 != 0) {
                    i9 |= 1572864;
                    function9 = function6;
                } else {
                    function9 = function6;
                    if ((i6 & 1572864) == 0) {
                        if (composerD.R(function9)) {
                            i19 = 1048576;
                        } else {
                            i19 = 524288;
                        }
                        i9 |= i19;
                    }
                }
                if ((i6 & 12582912) == 0) {
                    if ((i8 & 128) == 0) {
                        x1VarC = x1Var;
                        if (composerD.changed(x1VarC)) {
                        }
                        i9 |= i32;
                    } else {
                        x1VarC = x1Var;
                    }
                    i9 |= i32;
                } else {
                    x1VarC = x1Var;
                }
                if ((i6 & 100663296) != 0) {
                    if ((i8 & 256) == 0) {
                        i31 = 33554432;
                    } else {
                        i31 = 33554432;
                    }
                    i9 |= i31;
                }
                if ((805306368 & i6) != 0) {
                    if ((i8 & 512) == 0) {
                        i30 = 268435456;
                    } else {
                        i30 = 268435456;
                    }
                    i9 |= i30;
                }
                if ((i7 & 6) == 0) {
                    if ((i8 & 1024) == 0) {
                        i29 = 2;
                    } else {
                        i29 = 2;
                    }
                    i20 = i7 | i29;
                } else {
                    i20 = i7;
                }
                if ((i7 & 48) == 0) {
                    j10 = j9;
                    if ((i8 & 2048) == 0) {
                        i28 = 16;
                    } else {
                        i28 = 16;
                    }
                    i20 |= i28;
                } else {
                    j10 = j9;
                }
                i21 = i8 & 4096;
                if (i21 != 0) {
                    if ((i7 & 384) == 0) {
                        if (composerD.x(f6)) {
                            i22 = 256;
                        } else {
                            i22 = 128;
                        }
                        i20 |= i22;
                    }
                    i23 = i8 & 8192;
                    if (i23 != 0) {
                        i24 = i23;
                        if ((i7 & 3072) == 0) {
                            i20 |= composerD.changed(jVar) ? 2048 : 1024;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i12 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function3;
                                }
                                if (i14 != 0) {
                                    function7 = null;
                                }
                                if (i16 != 0) {
                                    function8 = null;
                                }
                                if (i18 != 0) {
                                    function9 = null;
                                }
                                if ((i8 & 128) != 0) {
                                    i9 &= -29360129;
                                    x1VarC = a.f12575a.c(composerD, 6);
                                }
                                if ((i8 & 256) != 0) {
                                    jA = a.f12575a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    jA = j6;
                                }
                                if ((i8 & 512) != 0) {
                                    jB = a.f12575a.b(composerD, 6);
                                    i9 = (-1879048193) & i9;
                                } else {
                                    jB = j7;
                                }
                                if ((i8 & 1024) != 0) {
                                    jE = a.f12575a.e(composerD, 6);
                                    i20 &= -15;
                                } else {
                                    jE = j8;
                                }
                                if ((i8 & 2048) != 0) {
                                    jD = a.f12575a.d(composerD, 6);
                                    i20 &= -113;
                                } else {
                                    jD = j10;
                                }
                                if (i21 != 0) {
                                    f8 = a.f12575a.f();
                                } else {
                                    f8 = f6;
                                }
                                if (i24 != 0) {
                                    jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    jVar3 = jVar;
                                }
                                function15 = function8;
                                function16 = function9;
                                x1Var3 = x1VarC;
                                modifier4 = modifier2;
                                i25 = 94478519;
                                int i3111110 = i9;
                                function17 = function7;
                                function18 = function14;
                                j15 = jA;
                                j16 = jE;
                                long j1111116 = jD;
                                i26 = i3111110;
                                i27 = i20;
                                j17 = jB;
                                j18 = j1111116;
                            } else {
                                if (i10 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i12 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function3;
                                }
                                if (i14 != 0) {
                                    function7 = null;
                                }
                                if (i16 != 0) {
                                    function8 = null;
                                }
                                if (i18 != 0) {
                                    function9 = null;
                                }
                                if ((i8 & 128) != 0) {
                                    i9 &= -29360129;
                                    x1VarC = a.f12575a.c(composerD, 6);
                                }
                                if ((i8 & 256) != 0) {
                                    jA = a.f12575a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    jA = j6;
                                }
                                if ((i8 & 512) != 0) {
                                    jB = a.f12575a.b(composerD, 6);
                                    i9 = (-1879048193) & i9;
                                } else {
                                    jB = j7;
                                }
                                if ((i8 & 1024) != 0) {
                                    jE = a.f12575a.e(composerD, 6);
                                    i20 &= -15;
                                } else {
                                    jE = j8;
                                }
                                if ((i8 & 2048) != 0) {
                                    jD = a.f12575a.d(composerD, 6);
                                    i20 &= -113;
                                } else {
                                    jD = j10;
                                }
                                if (i21 != 0) {
                                    f8 = a.f12575a.f();
                                } else {
                                    f8 = f6;
                                }
                                if (i24 != 0) {
                                    jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    jVar3 = jVar;
                                }
                                function15 = function8;
                                function16 = function9;
                                x1Var3 = x1VarC;
                                modifier4 = modifier2;
                                i25 = 94478519;
                                int i3111111 = i9;
                                function17 = function7;
                                function18 = function14;
                                j15 = jA;
                                j16 = jE;
                                long j1111117 = jD;
                                i26 = i3111111;
                                i27 = i20;
                                j17 = jB;
                                j18 = j1111117;
                            }
                            composerD.J();
                            if (d.P()) {
                                d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                            }
                            composer2 = composerD;
                            C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier4;
                            function10 = function18;
                            function11 = function17;
                            function12 = function15;
                            function13 = function16;
                            x1Var2 = x1Var3;
                            j13 = j15;
                            j14 = j17;
                            j11 = j16;
                            j12 = j18;
                            f7 = f8;
                            jVar2 = jVar3;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            function10 = function3;
                            f7 = f6;
                            jVar2 = jVar;
                            x1Var2 = x1VarC;
                            modifier3 = modifier2;
                            j11 = j8;
                            j12 = j10;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            j13 = j6;
                            j14 = j7;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.j
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i20 |= 3072;
                    i24 = i23;
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i3111112 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j1111118 = jD;
                            i26 = i3111112;
                            i27 = i20;
                            j17 = jB;
                            j18 = j1111118;
                        } else {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i3111113 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j1111119 = jD;
                            i26 = i3111113;
                            i27 = i20;
                            j17 = jB;
                            j18 = j1111119;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                        }
                        composer2 = composerD;
                        C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                        function10 = function18;
                        function11 = function17;
                        function12 = function15;
                        function13 = function16;
                        x1Var2 = x1Var3;
                        j13 = j15;
                        j14 = j17;
                        j11 = j16;
                        j12 = j18;
                        f7 = f8;
                        jVar2 = jVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        function10 = function3;
                        f7 = f6;
                        jVar2 = jVar;
                        x1Var2 = x1VarC;
                        modifier3 = modifier2;
                        j11 = j8;
                        j12 = j10;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        j13 = j6;
                        j14 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.j
                            public final Object invoke(Object obj, Object obj2) {
                                return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 384;
                i23 = i8 & 8192;
                if (i23 != 0) {
                    i24 = i23;
                    if ((i7 & 3072) == 0) {
                        i20 |= composerD.changed(jVar) ? 2048 : 1024;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i3111114 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j11111110 = jD;
                            i26 = i3111114;
                            i27 = i20;
                            j17 = jB;
                            j18 = j11111110;
                        } else {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i3111115 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j11111111 = jD;
                            i26 = i3111115;
                            i27 = i20;
                            j17 = jB;
                            j18 = j11111111;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                        }
                        composer2 = composerD;
                        C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                        function10 = function18;
                        function11 = function17;
                        function12 = function15;
                        function13 = function16;
                        x1Var2 = x1Var3;
                        j13 = j15;
                        j14 = j17;
                        j11 = j16;
                        j12 = j18;
                        f7 = f8;
                        jVar2 = jVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        function10 = function3;
                        f7 = f6;
                        jVar2 = jVar;
                        x1Var2 = x1VarC;
                        modifier3 = modifier2;
                        j11 = j8;
                        j12 = j10;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        j13 = j6;
                        j14 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.j
                            public final Object invoke(Object obj, Object obj2) {
                                return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 3072;
                i24 = i23;
                if ((i9 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            function14 = null;
                        } else {
                            function14 = function3;
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        }
                        if (i18 != 0) {
                            function9 = null;
                        }
                        if ((i8 & 128) != 0) {
                            i9 &= -29360129;
                            x1VarC = a.f12575a.c(composerD, 6);
                        }
                        if ((i8 & 256) != 0) {
                            jA = a.f12575a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            jA = j6;
                        }
                        if ((i8 & 512) != 0) {
                            jB = a.f12575a.b(composerD, 6);
                            i9 = (-1879048193) & i9;
                        } else {
                            jB = j7;
                        }
                        if ((i8 & 1024) != 0) {
                            jE = a.f12575a.e(composerD, 6);
                            i20 &= -15;
                        } else {
                            jE = j8;
                        }
                        if ((i8 & 2048) != 0) {
                            jD = a.f12575a.d(composerD, 6);
                            i20 &= -113;
                        } else {
                            jD = j10;
                        }
                        if (i21 != 0) {
                            f8 = a.f12575a.f();
                        } else {
                            f8 = f6;
                        }
                        if (i24 != 0) {
                            jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            jVar3 = jVar;
                        }
                        function15 = function8;
                        function16 = function9;
                        x1Var3 = x1VarC;
                        modifier4 = modifier2;
                        i25 = 94478519;
                        int i3111116 = i9;
                        function17 = function7;
                        function18 = function14;
                        j15 = jA;
                        j16 = jE;
                        long j11111112 = jD;
                        i26 = i3111116;
                        i27 = i20;
                        j17 = jB;
                        j18 = j11111112;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            function14 = null;
                        } else {
                            function14 = function3;
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        }
                        if (i18 != 0) {
                            function9 = null;
                        }
                        if ((i8 & 128) != 0) {
                            i9 &= -29360129;
                            x1VarC = a.f12575a.c(composerD, 6);
                        }
                        if ((i8 & 256) != 0) {
                            jA = a.f12575a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            jA = j6;
                        }
                        if ((i8 & 512) != 0) {
                            jB = a.f12575a.b(composerD, 6);
                            i9 = (-1879048193) & i9;
                        } else {
                            jB = j7;
                        }
                        if ((i8 & 1024) != 0) {
                            jE = a.f12575a.e(composerD, 6);
                            i20 &= -15;
                        } else {
                            jE = j8;
                        }
                        if ((i8 & 2048) != 0) {
                            jD = a.f12575a.d(composerD, 6);
                            i20 &= -113;
                        } else {
                            jD = j10;
                        }
                        if (i21 != 0) {
                            f8 = a.f12575a.f();
                        } else {
                            f8 = f6;
                        }
                        if (i24 != 0) {
                            jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            jVar3 = jVar;
                        }
                        function15 = function8;
                        function16 = function9;
                        x1Var3 = x1VarC;
                        modifier4 = modifier2;
                        i25 = 94478519;
                        int i3111117 = i9;
                        function17 = function7;
                        function18 = function14;
                        j15 = jA;
                        j16 = jE;
                        long j11111113 = jD;
                        i26 = i3111117;
                        i27 = i20;
                        j17 = jB;
                        j18 = j11111113;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                    }
                    composer2 = composerD;
                    C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                    function10 = function18;
                    function11 = function17;
                    function12 = function15;
                    function13 = function16;
                    x1Var2 = x1Var3;
                    j13 = j15;
                    j14 = j17;
                    j11 = j16;
                    j12 = j18;
                    f7 = f8;
                    jVar2 = jVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    function10 = function3;
                    f7 = f6;
                    jVar2 = jVar;
                    x1Var2 = x1VarC;
                    modifier3 = modifier2;
                    j11 = j8;
                    j12 = j10;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    j13 = j6;
                    j14 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.j
                        public final Object invoke(Object obj, Object obj2) {
                            return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 24576;
            function7 = function4;
            i16 = i8 & 32;
            if (i16 != 0) {
                i9 |= 196608;
                function8 = function5;
            } else {
                function8 = function5;
                if ((i6 & 196608) == 0) {
                    if (composerD.R(function8)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i9 |= i17;
                }
            }
            i18 = i8 & 64;
            if (i18 != 0) {
                i9 |= 1572864;
                function9 = function6;
            } else {
                function9 = function6;
                if ((i6 & 1572864) == 0) {
                    if (composerD.R(function9)) {
                        i19 = 1048576;
                    } else {
                        i19 = 524288;
                    }
                    i9 |= i19;
                }
            }
            if ((i6 & 12582912) == 0) {
                if ((i8 & 128) == 0) {
                    x1VarC = x1Var;
                    if (composerD.changed(x1VarC)) {
                    }
                    i9 |= i32;
                } else {
                    x1VarC = x1Var;
                }
                i9 |= i32;
            } else {
                x1VarC = x1Var;
            }
            if ((i6 & 100663296) != 0) {
                if ((i8 & 256) == 0) {
                    i31 = 33554432;
                } else {
                    i31 = 33554432;
                }
                i9 |= i31;
            }
            if ((805306368 & i6) != 0) {
                if ((i8 & 512) == 0) {
                    i30 = 268435456;
                } else {
                    i30 = 268435456;
                }
                i9 |= i30;
            }
            if ((i7 & 6) == 0) {
                if ((i8 & 1024) == 0) {
                    i29 = 2;
                } else {
                    i29 = 2;
                }
                i20 = i7 | i29;
            } else {
                i20 = i7;
            }
            if ((i7 & 48) == 0) {
                j10 = j9;
                if ((i8 & 2048) == 0) {
                    i28 = 16;
                } else {
                    i28 = 16;
                }
                i20 |= i28;
            } else {
                j10 = j9;
            }
            i21 = i8 & 4096;
            if (i21 != 0) {
                if ((i7 & 384) == 0) {
                    if (composerD.x(f6)) {
                        i22 = 256;
                    } else {
                        i22 = 128;
                    }
                    i20 |= i22;
                }
                i23 = i8 & 8192;
                if (i23 != 0) {
                    i24 = i23;
                    if ((i7 & 3072) == 0) {
                        i20 |= composerD.changed(jVar) ? 2048 : 1024;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i3111118 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j11111114 = jD;
                            i26 = i3111118;
                            i27 = i20;
                            j17 = jB;
                            j18 = j11111114;
                        } else {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i3111119 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j11111115 = jD;
                            i26 = i3111119;
                            i27 = i20;
                            j17 = jB;
                            j18 = j11111115;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                        }
                        composer2 = composerD;
                        C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                        function10 = function18;
                        function11 = function17;
                        function12 = function15;
                        function13 = function16;
                        x1Var2 = x1Var3;
                        j13 = j15;
                        j14 = j17;
                        j11 = j16;
                        j12 = j18;
                        f7 = f8;
                        jVar2 = jVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        function10 = function3;
                        f7 = f6;
                        jVar2 = jVar;
                        x1Var2 = x1VarC;
                        modifier3 = modifier2;
                        j11 = j8;
                        j12 = j10;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        j13 = j6;
                        j14 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.j
                            public final Object invoke(Object obj, Object obj2) {
                                return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 3072;
                i24 = i23;
                if ((i9 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            function14 = null;
                        } else {
                            function14 = function3;
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        }
                        if (i18 != 0) {
                            function9 = null;
                        }
                        if ((i8 & 128) != 0) {
                            i9 &= -29360129;
                            x1VarC = a.f12575a.c(composerD, 6);
                        }
                        if ((i8 & 256) != 0) {
                            jA = a.f12575a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            jA = j6;
                        }
                        if ((i8 & 512) != 0) {
                            jB = a.f12575a.b(composerD, 6);
                            i9 = (-1879048193) & i9;
                        } else {
                            jB = j7;
                        }
                        if ((i8 & 1024) != 0) {
                            jE = a.f12575a.e(composerD, 6);
                            i20 &= -15;
                        } else {
                            jE = j8;
                        }
                        if ((i8 & 2048) != 0) {
                            jD = a.f12575a.d(composerD, 6);
                            i20 &= -113;
                        } else {
                            jD = j10;
                        }
                        if (i21 != 0) {
                            f8 = a.f12575a.f();
                        } else {
                            f8 = f6;
                        }
                        if (i24 != 0) {
                            jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            jVar3 = jVar;
                        }
                        function15 = function8;
                        function16 = function9;
                        x1Var3 = x1VarC;
                        modifier4 = modifier2;
                        i25 = 94478519;
                        int i31111110 = i9;
                        function17 = function7;
                        function18 = function14;
                        j15 = jA;
                        j16 = jE;
                        long j11111116 = jD;
                        i26 = i31111110;
                        i27 = i20;
                        j17 = jB;
                        j18 = j11111116;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            function14 = null;
                        } else {
                            function14 = function3;
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        }
                        if (i18 != 0) {
                            function9 = null;
                        }
                        if ((i8 & 128) != 0) {
                            i9 &= -29360129;
                            x1VarC = a.f12575a.c(composerD, 6);
                        }
                        if ((i8 & 256) != 0) {
                            jA = a.f12575a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            jA = j6;
                        }
                        if ((i8 & 512) != 0) {
                            jB = a.f12575a.b(composerD, 6);
                            i9 = (-1879048193) & i9;
                        } else {
                            jB = j7;
                        }
                        if ((i8 & 1024) != 0) {
                            jE = a.f12575a.e(composerD, 6);
                            i20 &= -15;
                        } else {
                            jE = j8;
                        }
                        if ((i8 & 2048) != 0) {
                            jD = a.f12575a.d(composerD, 6);
                            i20 &= -113;
                        } else {
                            jD = j10;
                        }
                        if (i21 != 0) {
                            f8 = a.f12575a.f();
                        } else {
                            f8 = f6;
                        }
                        if (i24 != 0) {
                            jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            jVar3 = jVar;
                        }
                        function15 = function8;
                        function16 = function9;
                        x1Var3 = x1VarC;
                        modifier4 = modifier2;
                        i25 = 94478519;
                        int i31111111 = i9;
                        function17 = function7;
                        function18 = function14;
                        j15 = jA;
                        j16 = jE;
                        long j11111117 = jD;
                        i26 = i31111111;
                        i27 = i20;
                        j17 = jB;
                        j18 = j11111117;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                    }
                    composer2 = composerD;
                    C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                    function10 = function18;
                    function11 = function17;
                    function12 = function15;
                    function13 = function16;
                    x1Var2 = x1Var3;
                    j13 = j15;
                    j14 = j17;
                    j11 = j16;
                    j12 = j18;
                    f7 = f8;
                    jVar2 = jVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    function10 = function3;
                    f7 = f6;
                    jVar2 = jVar;
                    x1Var2 = x1VarC;
                    modifier3 = modifier2;
                    j11 = j8;
                    j12 = j10;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    j13 = j6;
                    j14 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.j
                        public final Object invoke(Object obj, Object obj2) {
                            return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i20 |= 384;
            i23 = i8 & 8192;
            if (i23 != 0) {
                i24 = i23;
                if ((i7 & 3072) == 0) {
                    i20 |= composerD.changed(jVar) ? 2048 : 1024;
                }
                if ((i9 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            function14 = null;
                        } else {
                            function14 = function3;
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        }
                        if (i18 != 0) {
                            function9 = null;
                        }
                        if ((i8 & 128) != 0) {
                            i9 &= -29360129;
                            x1VarC = a.f12575a.c(composerD, 6);
                        }
                        if ((i8 & 256) != 0) {
                            jA = a.f12575a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            jA = j6;
                        }
                        if ((i8 & 512) != 0) {
                            jB = a.f12575a.b(composerD, 6);
                            i9 = (-1879048193) & i9;
                        } else {
                            jB = j7;
                        }
                        if ((i8 & 1024) != 0) {
                            jE = a.f12575a.e(composerD, 6);
                            i20 &= -15;
                        } else {
                            jE = j8;
                        }
                        if ((i8 & 2048) != 0) {
                            jD = a.f12575a.d(composerD, 6);
                            i20 &= -113;
                        } else {
                            jD = j10;
                        }
                        if (i21 != 0) {
                            f8 = a.f12575a.f();
                        } else {
                            f8 = f6;
                        }
                        if (i24 != 0) {
                            jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            jVar3 = jVar;
                        }
                        function15 = function8;
                        function16 = function9;
                        x1Var3 = x1VarC;
                        modifier4 = modifier2;
                        i25 = 94478519;
                        int i31111112 = i9;
                        function17 = function7;
                        function18 = function14;
                        j15 = jA;
                        j16 = jE;
                        long j11111118 = jD;
                        i26 = i31111112;
                        i27 = i20;
                        j17 = jB;
                        j18 = j11111118;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            function14 = null;
                        } else {
                            function14 = function3;
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        }
                        if (i18 != 0) {
                            function9 = null;
                        }
                        if ((i8 & 128) != 0) {
                            i9 &= -29360129;
                            x1VarC = a.f12575a.c(composerD, 6);
                        }
                        if ((i8 & 256) != 0) {
                            jA = a.f12575a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            jA = j6;
                        }
                        if ((i8 & 512) != 0) {
                            jB = a.f12575a.b(composerD, 6);
                            i9 = (-1879048193) & i9;
                        } else {
                            jB = j7;
                        }
                        if ((i8 & 1024) != 0) {
                            jE = a.f12575a.e(composerD, 6);
                            i20 &= -15;
                        } else {
                            jE = j8;
                        }
                        if ((i8 & 2048) != 0) {
                            jD = a.f12575a.d(composerD, 6);
                            i20 &= -113;
                        } else {
                            jD = j10;
                        }
                        if (i21 != 0) {
                            f8 = a.f12575a.f();
                        } else {
                            f8 = f6;
                        }
                        if (i24 != 0) {
                            jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            jVar3 = jVar;
                        }
                        function15 = function8;
                        function16 = function9;
                        x1Var3 = x1VarC;
                        modifier4 = modifier2;
                        i25 = 94478519;
                        int i31111113 = i9;
                        function17 = function7;
                        function18 = function14;
                        j15 = jA;
                        j16 = jE;
                        long j11111119 = jD;
                        i26 = i31111113;
                        i27 = i20;
                        j17 = jB;
                        j18 = j11111119;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                    }
                    composer2 = composerD;
                    C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                    function10 = function18;
                    function11 = function17;
                    function12 = function15;
                    function13 = function16;
                    x1Var2 = x1Var3;
                    j13 = j15;
                    j14 = j17;
                    j11 = j16;
                    j12 = j18;
                    f7 = f8;
                    jVar2 = jVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    function10 = function3;
                    f7 = f6;
                    jVar2 = jVar;
                    x1Var2 = x1VarC;
                    modifier3 = modifier2;
                    j11 = j8;
                    j12 = j10;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    j13 = j6;
                    j14 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.j
                        public final Object invoke(Object obj, Object obj2) {
                            return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i20 |= 3072;
            i24 = i23;
            if ((i9 & 306783379) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (composerD.g(z6, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        function14 = null;
                    } else {
                        function14 = function3;
                    }
                    if (i14 != 0) {
                        function7 = null;
                    }
                    if (i16 != 0) {
                        function8 = null;
                    }
                    if (i18 != 0) {
                        function9 = null;
                    }
                    if ((i8 & 128) != 0) {
                        i9 &= -29360129;
                        x1VarC = a.f12575a.c(composerD, 6);
                    }
                    if ((i8 & 256) != 0) {
                        jA = a.f12575a.a(composerD, 6);
                        i9 &= -234881025;
                    } else {
                        jA = j6;
                    }
                    if ((i8 & 512) != 0) {
                        jB = a.f12575a.b(composerD, 6);
                        i9 = (-1879048193) & i9;
                    } else {
                        jB = j7;
                    }
                    if ((i8 & 1024) != 0) {
                        jE = a.f12575a.e(composerD, 6);
                        i20 &= -15;
                    } else {
                        jE = j8;
                    }
                    if ((i8 & 2048) != 0) {
                        jD = a.f12575a.d(composerD, 6);
                        i20 &= -113;
                    } else {
                        jD = j10;
                    }
                    if (i21 != 0) {
                        f8 = a.f12575a.f();
                    } else {
                        f8 = f6;
                    }
                    if (i24 != 0) {
                        jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        jVar3 = jVar;
                    }
                    function15 = function8;
                    function16 = function9;
                    x1Var3 = x1VarC;
                    modifier4 = modifier2;
                    i25 = 94478519;
                    int i31111114 = i9;
                    function17 = function7;
                    function18 = function14;
                    j15 = jA;
                    j16 = jE;
                    long j111111110 = jD;
                    i26 = i31111114;
                    i27 = i20;
                    j17 = jB;
                    j18 = j111111110;
                } else {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        function14 = null;
                    } else {
                        function14 = function3;
                    }
                    if (i14 != 0) {
                        function7 = null;
                    }
                    if (i16 != 0) {
                        function8 = null;
                    }
                    if (i18 != 0) {
                        function9 = null;
                    }
                    if ((i8 & 128) != 0) {
                        i9 &= -29360129;
                        x1VarC = a.f12575a.c(composerD, 6);
                    }
                    if ((i8 & 256) != 0) {
                        jA = a.f12575a.a(composerD, 6);
                        i9 &= -234881025;
                    } else {
                        jA = j6;
                    }
                    if ((i8 & 512) != 0) {
                        jB = a.f12575a.b(composerD, 6);
                        i9 = (-1879048193) & i9;
                    } else {
                        jB = j7;
                    }
                    if ((i8 & 1024) != 0) {
                        jE = a.f12575a.e(composerD, 6);
                        i20 &= -15;
                    } else {
                        jE = j8;
                    }
                    if ((i8 & 2048) != 0) {
                        jD = a.f12575a.d(composerD, 6);
                        i20 &= -113;
                    } else {
                        jD = j10;
                    }
                    if (i21 != 0) {
                        f8 = a.f12575a.f();
                    } else {
                        f8 = f6;
                    }
                    if (i24 != 0) {
                        jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        jVar3 = jVar;
                    }
                    function15 = function8;
                    function16 = function9;
                    x1Var3 = x1VarC;
                    modifier4 = modifier2;
                    i25 = 94478519;
                    int i31111115 = i9;
                    function17 = function7;
                    function18 = function14;
                    j15 = jA;
                    j16 = jE;
                    long j111111111 = jD;
                    i26 = i31111115;
                    i27 = i20;
                    j17 = jB;
                    j18 = j111111111;
                }
                composerD.J();
                if (d.P()) {
                    d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                }
                composer2 = composerD;
                C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier4;
                function10 = function18;
                function11 = function17;
                function12 = function15;
                function13 = function16;
                x1Var2 = x1Var3;
                j13 = j15;
                j14 = j17;
                j11 = j16;
                j12 = j18;
                f7 = f8;
                jVar2 = jVar3;
            } else {
                composer2 = composerD;
                composer2.r();
                function10 = function3;
                f7 = f6;
                jVar2 = jVar;
                x1Var2 = x1VarC;
                modifier3 = modifier2;
                j11 = j8;
                j12 = j10;
                function11 = function7;
                function12 = function8;
                function13 = function9;
                j13 = j6;
                j14 = j7;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.j
                    public final Object invoke(Object obj, Object obj2) {
                        return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 48;
        i10 = i8 & 4;
        if (i10 != 0) {
            if ((i6 & 384) == 0) {
                modifier2 = modifier;
                if (composerD.changed(modifier2)) {
                    i11 = 256;
                } else {
                    i11 = 128;
                }
                i9 |= i11;
            }
            i12 = i8 & 8;
            if (i12 != 0) {
                if ((i6 & 3072) == 0) {
                    if (composerD.R(function3)) {
                        i13 = 2048;
                    } else {
                        i13 = 1024;
                    }
                    i9 |= i13;
                }
                i14 = i8 & 16;
                if (i14 != 0) {
                    if ((i6 & 24576) == 0) {
                        function7 = function4;
                        if (composerD.R(function7)) {
                            i15 = 16384;
                        } else {
                            i15 = 8192;
                        }
                        i9 |= i15;
                    }
                    i16 = i8 & 32;
                    if (i16 != 0) {
                        i9 |= 196608;
                        function8 = function5;
                    } else {
                        function8 = function5;
                        if ((i6 & 196608) == 0) {
                            if (composerD.R(function8)) {
                                i17 = 131072;
                            } else {
                                i17 = 65536;
                            }
                            i9 |= i17;
                        }
                    }
                    i18 = i8 & 64;
                    if (i18 != 0) {
                        i9 |= 1572864;
                        function9 = function6;
                    } else {
                        function9 = function6;
                        if ((i6 & 1572864) == 0) {
                            if (composerD.R(function9)) {
                                i19 = 1048576;
                            } else {
                                i19 = 524288;
                            }
                            i9 |= i19;
                        }
                    }
                    if ((i6 & 12582912) == 0) {
                        if ((i8 & 128) == 0) {
                            x1VarC = x1Var;
                            if (composerD.changed(x1VarC)) {
                            }
                            i9 |= i32;
                        } else {
                            x1VarC = x1Var;
                        }
                        i9 |= i32;
                    } else {
                        x1VarC = x1Var;
                    }
                    if ((i6 & 100663296) != 0) {
                        if ((i8 & 256) == 0) {
                            i31 = 33554432;
                        } else {
                            i31 = 33554432;
                        }
                        i9 |= i31;
                    }
                    if ((805306368 & i6) != 0) {
                        if ((i8 & 512) == 0) {
                            i30 = 268435456;
                        } else {
                            i30 = 268435456;
                        }
                        i9 |= i30;
                    }
                    if ((i7 & 6) == 0) {
                        if ((i8 & 1024) == 0) {
                            i29 = 2;
                        } else {
                            i29 = 2;
                        }
                        i20 = i7 | i29;
                    } else {
                        i20 = i7;
                    }
                    if ((i7 & 48) == 0) {
                        j10 = j9;
                        if ((i8 & 2048) == 0) {
                            i28 = 16;
                        } else {
                            i28 = 16;
                        }
                        i20 |= i28;
                    } else {
                        j10 = j9;
                    }
                    i21 = i8 & 4096;
                    if (i21 != 0) {
                        if ((i7 & 384) == 0) {
                            if (composerD.x(f6)) {
                                i22 = 256;
                            } else {
                                i22 = 128;
                            }
                            i20 |= i22;
                        }
                        i23 = i8 & 8192;
                        if (i23 != 0) {
                            i24 = i23;
                            if ((i7 & 3072) == 0) {
                                i20 |= composerD.changed(jVar) ? 2048 : 1024;
                            }
                            if ((i9 & 306783379) == 306783378) {
                                z6 = true;
                            } else {
                                z6 = true;
                            }
                            if (composerD.g(z6, i9 & 1)) {
                                composerD.S();
                                if ((i6 & 1) != 0) {
                                    if (i10 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i12 != 0) {
                                        function14 = null;
                                    } else {
                                        function14 = function3;
                                    }
                                    if (i14 != 0) {
                                        function7 = null;
                                    }
                                    if (i16 != 0) {
                                        function8 = null;
                                    }
                                    if (i18 != 0) {
                                        function9 = null;
                                    }
                                    if ((i8 & 128) != 0) {
                                        i9 &= -29360129;
                                        x1VarC = a.f12575a.c(composerD, 6);
                                    }
                                    if ((i8 & 256) != 0) {
                                        jA = a.f12575a.a(composerD, 6);
                                        i9 &= -234881025;
                                    } else {
                                        jA = j6;
                                    }
                                    if ((i8 & 512) != 0) {
                                        jB = a.f12575a.b(composerD, 6);
                                        i9 = (-1879048193) & i9;
                                    } else {
                                        jB = j7;
                                    }
                                    if ((i8 & 1024) != 0) {
                                        jE = a.f12575a.e(composerD, 6);
                                        i20 &= -15;
                                    } else {
                                        jE = j8;
                                    }
                                    if ((i8 & 2048) != 0) {
                                        jD = a.f12575a.d(composerD, 6);
                                        i20 &= -113;
                                    } else {
                                        jD = j10;
                                    }
                                    if (i21 != 0) {
                                        f8 = a.f12575a.f();
                                    } else {
                                        f8 = f6;
                                    }
                                    if (i24 != 0) {
                                        jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                    } else {
                                        jVar3 = jVar;
                                    }
                                    function15 = function8;
                                    function16 = function9;
                                    x1Var3 = x1VarC;
                                    modifier4 = modifier2;
                                    i25 = 94478519;
                                    int i31111116 = i9;
                                    function17 = function7;
                                    function18 = function14;
                                    j15 = jA;
                                    j16 = jE;
                                    long j111111112 = jD;
                                    i26 = i31111116;
                                    i27 = i20;
                                    j17 = jB;
                                    j18 = j111111112;
                                } else {
                                    if (i10 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i12 != 0) {
                                        function14 = null;
                                    } else {
                                        function14 = function3;
                                    }
                                    if (i14 != 0) {
                                        function7 = null;
                                    }
                                    if (i16 != 0) {
                                        function8 = null;
                                    }
                                    if (i18 != 0) {
                                        function9 = null;
                                    }
                                    if ((i8 & 128) != 0) {
                                        i9 &= -29360129;
                                        x1VarC = a.f12575a.c(composerD, 6);
                                    }
                                    if ((i8 & 256) != 0) {
                                        jA = a.f12575a.a(composerD, 6);
                                        i9 &= -234881025;
                                    } else {
                                        jA = j6;
                                    }
                                    if ((i8 & 512) != 0) {
                                        jB = a.f12575a.b(composerD, 6);
                                        i9 = (-1879048193) & i9;
                                    } else {
                                        jB = j7;
                                    }
                                    if ((i8 & 1024) != 0) {
                                        jE = a.f12575a.e(composerD, 6);
                                        i20 &= -15;
                                    } else {
                                        jE = j8;
                                    }
                                    if ((i8 & 2048) != 0) {
                                        jD = a.f12575a.d(composerD, 6);
                                        i20 &= -113;
                                    } else {
                                        jD = j10;
                                    }
                                    if (i21 != 0) {
                                        f8 = a.f12575a.f();
                                    } else {
                                        f8 = f6;
                                    }
                                    if (i24 != 0) {
                                        jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                    } else {
                                        jVar3 = jVar;
                                    }
                                    function15 = function8;
                                    function16 = function9;
                                    x1Var3 = x1VarC;
                                    modifier4 = modifier2;
                                    i25 = 94478519;
                                    int i31111117 = i9;
                                    function17 = function7;
                                    function18 = function14;
                                    j15 = jA;
                                    j16 = jE;
                                    long j111111113 = jD;
                                    i26 = i31111117;
                                    i27 = i20;
                                    j17 = jB;
                                    j18 = j111111113;
                                }
                                composerD.J();
                                if (d.P()) {
                                    d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                                }
                                composer2 = composerD;
                                C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                                if (d.P()) {
                                    d.X();
                                }
                                modifier3 = modifier4;
                                function10 = function18;
                                function11 = function17;
                                function12 = function15;
                                function13 = function16;
                                x1Var2 = x1Var3;
                                j13 = j15;
                                j14 = j17;
                                j11 = j16;
                                j12 = j18;
                                f7 = f8;
                                jVar2 = jVar3;
                            } else {
                                composer2 = composerD;
                                composer2.r();
                                function10 = function3;
                                f7 = f6;
                                jVar2 = jVar;
                                x1Var2 = x1VarC;
                                modifier3 = modifier2;
                                j11 = j8;
                                j12 = j10;
                                function11 = function7;
                                function12 = function8;
                                function13 = function9;
                                j13 = j6;
                                j14 = j7;
                            }
                            d3VarF = composer2.F();
                            if (d3VarF != null) {
                                d3VarF.a(new Function2() { // from class: g1.j
                                    public final Object invoke(Object obj, Object obj2) {
                                        return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i20 |= 3072;
                        i24 = i23;
                        if ((i9 & 306783379) == 306783378) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i12 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function3;
                                }
                                if (i14 != 0) {
                                    function7 = null;
                                }
                                if (i16 != 0) {
                                    function8 = null;
                                }
                                if (i18 != 0) {
                                    function9 = null;
                                }
                                if ((i8 & 128) != 0) {
                                    i9 &= -29360129;
                                    x1VarC = a.f12575a.c(composerD, 6);
                                }
                                if ((i8 & 256) != 0) {
                                    jA = a.f12575a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    jA = j6;
                                }
                                if ((i8 & 512) != 0) {
                                    jB = a.f12575a.b(composerD, 6);
                                    i9 = (-1879048193) & i9;
                                } else {
                                    jB = j7;
                                }
                                if ((i8 & 1024) != 0) {
                                    jE = a.f12575a.e(composerD, 6);
                                    i20 &= -15;
                                } else {
                                    jE = j8;
                                }
                                if ((i8 & 2048) != 0) {
                                    jD = a.f12575a.d(composerD, 6);
                                    i20 &= -113;
                                } else {
                                    jD = j10;
                                }
                                if (i21 != 0) {
                                    f8 = a.f12575a.f();
                                } else {
                                    f8 = f6;
                                }
                                if (i24 != 0) {
                                    jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    jVar3 = jVar;
                                }
                                function15 = function8;
                                function16 = function9;
                                x1Var3 = x1VarC;
                                modifier4 = modifier2;
                                i25 = 94478519;
                                int i31111118 = i9;
                                function17 = function7;
                                function18 = function14;
                                j15 = jA;
                                j16 = jE;
                                long j111111114 = jD;
                                i26 = i31111118;
                                i27 = i20;
                                j17 = jB;
                                j18 = j111111114;
                            } else {
                                if (i10 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i12 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function3;
                                }
                                if (i14 != 0) {
                                    function7 = null;
                                }
                                if (i16 != 0) {
                                    function8 = null;
                                }
                                if (i18 != 0) {
                                    function9 = null;
                                }
                                if ((i8 & 128) != 0) {
                                    i9 &= -29360129;
                                    x1VarC = a.f12575a.c(composerD, 6);
                                }
                                if ((i8 & 256) != 0) {
                                    jA = a.f12575a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    jA = j6;
                                }
                                if ((i8 & 512) != 0) {
                                    jB = a.f12575a.b(composerD, 6);
                                    i9 = (-1879048193) & i9;
                                } else {
                                    jB = j7;
                                }
                                if ((i8 & 1024) != 0) {
                                    jE = a.f12575a.e(composerD, 6);
                                    i20 &= -15;
                                } else {
                                    jE = j8;
                                }
                                if ((i8 & 2048) != 0) {
                                    jD = a.f12575a.d(composerD, 6);
                                    i20 &= -113;
                                } else {
                                    jD = j10;
                                }
                                if (i21 != 0) {
                                    f8 = a.f12575a.f();
                                } else {
                                    f8 = f6;
                                }
                                if (i24 != 0) {
                                    jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    jVar3 = jVar;
                                }
                                function15 = function8;
                                function16 = function9;
                                x1Var3 = x1VarC;
                                modifier4 = modifier2;
                                i25 = 94478519;
                                int i31111119 = i9;
                                function17 = function7;
                                function18 = function14;
                                j15 = jA;
                                j16 = jE;
                                long j111111115 = jD;
                                i26 = i31111119;
                                i27 = i20;
                                j17 = jB;
                                j18 = j111111115;
                            }
                            composerD.J();
                            if (d.P()) {
                                d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                            }
                            composer2 = composerD;
                            C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier4;
                            function10 = function18;
                            function11 = function17;
                            function12 = function15;
                            function13 = function16;
                            x1Var2 = x1Var3;
                            j13 = j15;
                            j14 = j17;
                            j11 = j16;
                            j12 = j18;
                            f7 = f8;
                            jVar2 = jVar3;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            function10 = function3;
                            f7 = f6;
                            jVar2 = jVar;
                            x1Var2 = x1VarC;
                            modifier3 = modifier2;
                            j11 = j8;
                            j12 = j10;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            j13 = j6;
                            j14 = j7;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.j
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i20 |= 384;
                    i23 = i8 & 8192;
                    if (i23 != 0) {
                        i24 = i23;
                        if ((i7 & 3072) == 0) {
                            i20 |= composerD.changed(jVar) ? 2048 : 1024;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i12 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function3;
                                }
                                if (i14 != 0) {
                                    function7 = null;
                                }
                                if (i16 != 0) {
                                    function8 = null;
                                }
                                if (i18 != 0) {
                                    function9 = null;
                                }
                                if ((i8 & 128) != 0) {
                                    i9 &= -29360129;
                                    x1VarC = a.f12575a.c(composerD, 6);
                                }
                                if ((i8 & 256) != 0) {
                                    jA = a.f12575a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    jA = j6;
                                }
                                if ((i8 & 512) != 0) {
                                    jB = a.f12575a.b(composerD, 6);
                                    i9 = (-1879048193) & i9;
                                } else {
                                    jB = j7;
                                }
                                if ((i8 & 1024) != 0) {
                                    jE = a.f12575a.e(composerD, 6);
                                    i20 &= -15;
                                } else {
                                    jE = j8;
                                }
                                if ((i8 & 2048) != 0) {
                                    jD = a.f12575a.d(composerD, 6);
                                    i20 &= -113;
                                } else {
                                    jD = j10;
                                }
                                if (i21 != 0) {
                                    f8 = a.f12575a.f();
                                } else {
                                    f8 = f6;
                                }
                                if (i24 != 0) {
                                    jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    jVar3 = jVar;
                                }
                                function15 = function8;
                                function16 = function9;
                                x1Var3 = x1VarC;
                                modifier4 = modifier2;
                                i25 = 94478519;
                                int i311111110 = i9;
                                function17 = function7;
                                function18 = function14;
                                j15 = jA;
                                j16 = jE;
                                long j111111116 = jD;
                                i26 = i311111110;
                                i27 = i20;
                                j17 = jB;
                                j18 = j111111116;
                            } else {
                                if (i10 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i12 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function3;
                                }
                                if (i14 != 0) {
                                    function7 = null;
                                }
                                if (i16 != 0) {
                                    function8 = null;
                                }
                                if (i18 != 0) {
                                    function9 = null;
                                }
                                if ((i8 & 128) != 0) {
                                    i9 &= -29360129;
                                    x1VarC = a.f12575a.c(composerD, 6);
                                }
                                if ((i8 & 256) != 0) {
                                    jA = a.f12575a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    jA = j6;
                                }
                                if ((i8 & 512) != 0) {
                                    jB = a.f12575a.b(composerD, 6);
                                    i9 = (-1879048193) & i9;
                                } else {
                                    jB = j7;
                                }
                                if ((i8 & 1024) != 0) {
                                    jE = a.f12575a.e(composerD, 6);
                                    i20 &= -15;
                                } else {
                                    jE = j8;
                                }
                                if ((i8 & 2048) != 0) {
                                    jD = a.f12575a.d(composerD, 6);
                                    i20 &= -113;
                                } else {
                                    jD = j10;
                                }
                                if (i21 != 0) {
                                    f8 = a.f12575a.f();
                                } else {
                                    f8 = f6;
                                }
                                if (i24 != 0) {
                                    jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    jVar3 = jVar;
                                }
                                function15 = function8;
                                function16 = function9;
                                x1Var3 = x1VarC;
                                modifier4 = modifier2;
                                i25 = 94478519;
                                int i311111111 = i9;
                                function17 = function7;
                                function18 = function14;
                                j15 = jA;
                                j16 = jE;
                                long j111111117 = jD;
                                i26 = i311111111;
                                i27 = i20;
                                j17 = jB;
                                j18 = j111111117;
                            }
                            composerD.J();
                            if (d.P()) {
                                d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                            }
                            composer2 = composerD;
                            C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier4;
                            function10 = function18;
                            function11 = function17;
                            function12 = function15;
                            function13 = function16;
                            x1Var2 = x1Var3;
                            j13 = j15;
                            j14 = j17;
                            j11 = j16;
                            j12 = j18;
                            f7 = f8;
                            jVar2 = jVar3;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            function10 = function3;
                            f7 = f6;
                            jVar2 = jVar;
                            x1Var2 = x1VarC;
                            modifier3 = modifier2;
                            j11 = j8;
                            j12 = j10;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            j13 = j6;
                            j14 = j7;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.j
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i20 |= 3072;
                    i24 = i23;
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i311111112 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j111111118 = jD;
                            i26 = i311111112;
                            i27 = i20;
                            j17 = jB;
                            j18 = j111111118;
                        } else {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i311111113 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j111111119 = jD;
                            i26 = i311111113;
                            i27 = i20;
                            j17 = jB;
                            j18 = j111111119;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                        }
                        composer2 = composerD;
                        C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                        function10 = function18;
                        function11 = function17;
                        function12 = function15;
                        function13 = function16;
                        x1Var2 = x1Var3;
                        j13 = j15;
                        j14 = j17;
                        j11 = j16;
                        j12 = j18;
                        f7 = f8;
                        jVar2 = jVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        function10 = function3;
                        f7 = f6;
                        jVar2 = jVar;
                        x1Var2 = x1VarC;
                        modifier3 = modifier2;
                        j11 = j8;
                        j12 = j10;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        j13 = j6;
                        j14 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.j
                            public final Object invoke(Object obj, Object obj2) {
                                return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 24576;
                function7 = function4;
                i16 = i8 & 32;
                if (i16 != 0) {
                    i9 |= 196608;
                    function8 = function5;
                } else {
                    function8 = function5;
                    if ((i6 & 196608) == 0) {
                        if (composerD.R(function8)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i9 |= i17;
                    }
                }
                i18 = i8 & 64;
                if (i18 != 0) {
                    i9 |= 1572864;
                    function9 = function6;
                } else {
                    function9 = function6;
                    if ((i6 & 1572864) == 0) {
                        if (composerD.R(function9)) {
                            i19 = 1048576;
                        } else {
                            i19 = 524288;
                        }
                        i9 |= i19;
                    }
                }
                if ((i6 & 12582912) == 0) {
                    if ((i8 & 128) == 0) {
                        x1VarC = x1Var;
                        if (composerD.changed(x1VarC)) {
                        }
                        i9 |= i32;
                    } else {
                        x1VarC = x1Var;
                    }
                    i9 |= i32;
                } else {
                    x1VarC = x1Var;
                }
                if ((i6 & 100663296) != 0) {
                    if ((i8 & 256) == 0) {
                        i31 = 33554432;
                    } else {
                        i31 = 33554432;
                    }
                    i9 |= i31;
                }
                if ((805306368 & i6) != 0) {
                    if ((i8 & 512) == 0) {
                        i30 = 268435456;
                    } else {
                        i30 = 268435456;
                    }
                    i9 |= i30;
                }
                if ((i7 & 6) == 0) {
                    if ((i8 & 1024) == 0) {
                        i29 = 2;
                    } else {
                        i29 = 2;
                    }
                    i20 = i7 | i29;
                } else {
                    i20 = i7;
                }
                if ((i7 & 48) == 0) {
                    j10 = j9;
                    if ((i8 & 2048) == 0) {
                        i28 = 16;
                    } else {
                        i28 = 16;
                    }
                    i20 |= i28;
                } else {
                    j10 = j9;
                }
                i21 = i8 & 4096;
                if (i21 != 0) {
                    if ((i7 & 384) == 0) {
                        if (composerD.x(f6)) {
                            i22 = 256;
                        } else {
                            i22 = 128;
                        }
                        i20 |= i22;
                    }
                    i23 = i8 & 8192;
                    if (i23 != 0) {
                        i24 = i23;
                        if ((i7 & 3072) == 0) {
                            i20 |= composerD.changed(jVar) ? 2048 : 1024;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i12 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function3;
                                }
                                if (i14 != 0) {
                                    function7 = null;
                                }
                                if (i16 != 0) {
                                    function8 = null;
                                }
                                if (i18 != 0) {
                                    function9 = null;
                                }
                                if ((i8 & 128) != 0) {
                                    i9 &= -29360129;
                                    x1VarC = a.f12575a.c(composerD, 6);
                                }
                                if ((i8 & 256) != 0) {
                                    jA = a.f12575a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    jA = j6;
                                }
                                if ((i8 & 512) != 0) {
                                    jB = a.f12575a.b(composerD, 6);
                                    i9 = (-1879048193) & i9;
                                } else {
                                    jB = j7;
                                }
                                if ((i8 & 1024) != 0) {
                                    jE = a.f12575a.e(composerD, 6);
                                    i20 &= -15;
                                } else {
                                    jE = j8;
                                }
                                if ((i8 & 2048) != 0) {
                                    jD = a.f12575a.d(composerD, 6);
                                    i20 &= -113;
                                } else {
                                    jD = j10;
                                }
                                if (i21 != 0) {
                                    f8 = a.f12575a.f();
                                } else {
                                    f8 = f6;
                                }
                                if (i24 != 0) {
                                    jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    jVar3 = jVar;
                                }
                                function15 = function8;
                                function16 = function9;
                                x1Var3 = x1VarC;
                                modifier4 = modifier2;
                                i25 = 94478519;
                                int i311111114 = i9;
                                function17 = function7;
                                function18 = function14;
                                j15 = jA;
                                j16 = jE;
                                long j1111111110 = jD;
                                i26 = i311111114;
                                i27 = i20;
                                j17 = jB;
                                j18 = j1111111110;
                            } else {
                                if (i10 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i12 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function3;
                                }
                                if (i14 != 0) {
                                    function7 = null;
                                }
                                if (i16 != 0) {
                                    function8 = null;
                                }
                                if (i18 != 0) {
                                    function9 = null;
                                }
                                if ((i8 & 128) != 0) {
                                    i9 &= -29360129;
                                    x1VarC = a.f12575a.c(composerD, 6);
                                }
                                if ((i8 & 256) != 0) {
                                    jA = a.f12575a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    jA = j6;
                                }
                                if ((i8 & 512) != 0) {
                                    jB = a.f12575a.b(composerD, 6);
                                    i9 = (-1879048193) & i9;
                                } else {
                                    jB = j7;
                                }
                                if ((i8 & 1024) != 0) {
                                    jE = a.f12575a.e(composerD, 6);
                                    i20 &= -15;
                                } else {
                                    jE = j8;
                                }
                                if ((i8 & 2048) != 0) {
                                    jD = a.f12575a.d(composerD, 6);
                                    i20 &= -113;
                                } else {
                                    jD = j10;
                                }
                                if (i21 != 0) {
                                    f8 = a.f12575a.f();
                                } else {
                                    f8 = f6;
                                }
                                if (i24 != 0) {
                                    jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    jVar3 = jVar;
                                }
                                function15 = function8;
                                function16 = function9;
                                x1Var3 = x1VarC;
                                modifier4 = modifier2;
                                i25 = 94478519;
                                int i311111115 = i9;
                                function17 = function7;
                                function18 = function14;
                                j15 = jA;
                                j16 = jE;
                                long j1111111111 = jD;
                                i26 = i311111115;
                                i27 = i20;
                                j17 = jB;
                                j18 = j1111111111;
                            }
                            composerD.J();
                            if (d.P()) {
                                d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                            }
                            composer2 = composerD;
                            C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier4;
                            function10 = function18;
                            function11 = function17;
                            function12 = function15;
                            function13 = function16;
                            x1Var2 = x1Var3;
                            j13 = j15;
                            j14 = j17;
                            j11 = j16;
                            j12 = j18;
                            f7 = f8;
                            jVar2 = jVar3;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            function10 = function3;
                            f7 = f6;
                            jVar2 = jVar;
                            x1Var2 = x1VarC;
                            modifier3 = modifier2;
                            j11 = j8;
                            j12 = j10;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            j13 = j6;
                            j14 = j7;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.j
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i20 |= 3072;
                    i24 = i23;
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i311111116 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j1111111112 = jD;
                            i26 = i311111116;
                            i27 = i20;
                            j17 = jB;
                            j18 = j1111111112;
                        } else {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i311111117 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j1111111113 = jD;
                            i26 = i311111117;
                            i27 = i20;
                            j17 = jB;
                            j18 = j1111111113;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                        }
                        composer2 = composerD;
                        C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                        function10 = function18;
                        function11 = function17;
                        function12 = function15;
                        function13 = function16;
                        x1Var2 = x1Var3;
                        j13 = j15;
                        j14 = j17;
                        j11 = j16;
                        j12 = j18;
                        f7 = f8;
                        jVar2 = jVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        function10 = function3;
                        f7 = f6;
                        jVar2 = jVar;
                        x1Var2 = x1VarC;
                        modifier3 = modifier2;
                        j11 = j8;
                        j12 = j10;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        j13 = j6;
                        j14 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.j
                            public final Object invoke(Object obj, Object obj2) {
                                return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 384;
                i23 = i8 & 8192;
                if (i23 != 0) {
                    i24 = i23;
                    if ((i7 & 3072) == 0) {
                        i20 |= composerD.changed(jVar) ? 2048 : 1024;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i311111118 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j1111111114 = jD;
                            i26 = i311111118;
                            i27 = i20;
                            j17 = jB;
                            j18 = j1111111114;
                        } else {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i311111119 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j1111111115 = jD;
                            i26 = i311111119;
                            i27 = i20;
                            j17 = jB;
                            j18 = j1111111115;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                        }
                        composer2 = composerD;
                        C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                        function10 = function18;
                        function11 = function17;
                        function12 = function15;
                        function13 = function16;
                        x1Var2 = x1Var3;
                        j13 = j15;
                        j14 = j17;
                        j11 = j16;
                        j12 = j18;
                        f7 = f8;
                        jVar2 = jVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        function10 = function3;
                        f7 = f6;
                        jVar2 = jVar;
                        x1Var2 = x1VarC;
                        modifier3 = modifier2;
                        j11 = j8;
                        j12 = j10;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        j13 = j6;
                        j14 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.j
                            public final Object invoke(Object obj, Object obj2) {
                                return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 3072;
                i24 = i23;
                if ((i9 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            function14 = null;
                        } else {
                            function14 = function3;
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        }
                        if (i18 != 0) {
                            function9 = null;
                        }
                        if ((i8 & 128) != 0) {
                            i9 &= -29360129;
                            x1VarC = a.f12575a.c(composerD, 6);
                        }
                        if ((i8 & 256) != 0) {
                            jA = a.f12575a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            jA = j6;
                        }
                        if ((i8 & 512) != 0) {
                            jB = a.f12575a.b(composerD, 6);
                            i9 = (-1879048193) & i9;
                        } else {
                            jB = j7;
                        }
                        if ((i8 & 1024) != 0) {
                            jE = a.f12575a.e(composerD, 6);
                            i20 &= -15;
                        } else {
                            jE = j8;
                        }
                        if ((i8 & 2048) != 0) {
                            jD = a.f12575a.d(composerD, 6);
                            i20 &= -113;
                        } else {
                            jD = j10;
                        }
                        if (i21 != 0) {
                            f8 = a.f12575a.f();
                        } else {
                            f8 = f6;
                        }
                        if (i24 != 0) {
                            jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            jVar3 = jVar;
                        }
                        function15 = function8;
                        function16 = function9;
                        x1Var3 = x1VarC;
                        modifier4 = modifier2;
                        i25 = 94478519;
                        int i3111111110 = i9;
                        function17 = function7;
                        function18 = function14;
                        j15 = jA;
                        j16 = jE;
                        long j1111111116 = jD;
                        i26 = i3111111110;
                        i27 = i20;
                        j17 = jB;
                        j18 = j1111111116;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            function14 = null;
                        } else {
                            function14 = function3;
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        }
                        if (i18 != 0) {
                            function9 = null;
                        }
                        if ((i8 & 128) != 0) {
                            i9 &= -29360129;
                            x1VarC = a.f12575a.c(composerD, 6);
                        }
                        if ((i8 & 256) != 0) {
                            jA = a.f12575a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            jA = j6;
                        }
                        if ((i8 & 512) != 0) {
                            jB = a.f12575a.b(composerD, 6);
                            i9 = (-1879048193) & i9;
                        } else {
                            jB = j7;
                        }
                        if ((i8 & 1024) != 0) {
                            jE = a.f12575a.e(composerD, 6);
                            i20 &= -15;
                        } else {
                            jE = j8;
                        }
                        if ((i8 & 2048) != 0) {
                            jD = a.f12575a.d(composerD, 6);
                            i20 &= -113;
                        } else {
                            jD = j10;
                        }
                        if (i21 != 0) {
                            f8 = a.f12575a.f();
                        } else {
                            f8 = f6;
                        }
                        if (i24 != 0) {
                            jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            jVar3 = jVar;
                        }
                        function15 = function8;
                        function16 = function9;
                        x1Var3 = x1VarC;
                        modifier4 = modifier2;
                        i25 = 94478519;
                        int i3111111111 = i9;
                        function17 = function7;
                        function18 = function14;
                        j15 = jA;
                        j16 = jE;
                        long j1111111117 = jD;
                        i26 = i3111111111;
                        i27 = i20;
                        j17 = jB;
                        j18 = j1111111117;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                    }
                    composer2 = composerD;
                    C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                    function10 = function18;
                    function11 = function17;
                    function12 = function15;
                    function13 = function16;
                    x1Var2 = x1Var3;
                    j13 = j15;
                    j14 = j17;
                    j11 = j16;
                    j12 = j18;
                    f7 = f8;
                    jVar2 = jVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    function10 = function3;
                    f7 = f6;
                    jVar2 = jVar;
                    x1Var2 = x1VarC;
                    modifier3 = modifier2;
                    j11 = j8;
                    j12 = j10;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    j13 = j6;
                    j14 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.j
                        public final Object invoke(Object obj, Object obj2) {
                            return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 3072;
            i14 = i8 & 16;
            if (i14 != 0) {
                if ((i6 & 24576) == 0) {
                    function7 = function4;
                    if (composerD.R(function7)) {
                        i15 = 16384;
                    } else {
                        i15 = 8192;
                    }
                    i9 |= i15;
                }
                i16 = i8 & 32;
                if (i16 != 0) {
                    i9 |= 196608;
                    function8 = function5;
                } else {
                    function8 = function5;
                    if ((i6 & 196608) == 0) {
                        if (composerD.R(function8)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i9 |= i17;
                    }
                }
                i18 = i8 & 64;
                if (i18 != 0) {
                    i9 |= 1572864;
                    function9 = function6;
                } else {
                    function9 = function6;
                    if ((i6 & 1572864) == 0) {
                        if (composerD.R(function9)) {
                            i19 = 1048576;
                        } else {
                            i19 = 524288;
                        }
                        i9 |= i19;
                    }
                }
                if ((i6 & 12582912) == 0) {
                    if ((i8 & 128) == 0) {
                        x1VarC = x1Var;
                        if (composerD.changed(x1VarC)) {
                        }
                        i9 |= i32;
                    } else {
                        x1VarC = x1Var;
                    }
                    i9 |= i32;
                } else {
                    x1VarC = x1Var;
                }
                if ((i6 & 100663296) != 0) {
                    if ((i8 & 256) == 0) {
                        i31 = 33554432;
                    } else {
                        i31 = 33554432;
                    }
                    i9 |= i31;
                }
                if ((805306368 & i6) != 0) {
                    if ((i8 & 512) == 0) {
                        i30 = 268435456;
                    } else {
                        i30 = 268435456;
                    }
                    i9 |= i30;
                }
                if ((i7 & 6) == 0) {
                    if ((i8 & 1024) == 0) {
                        i29 = 2;
                    } else {
                        i29 = 2;
                    }
                    i20 = i7 | i29;
                } else {
                    i20 = i7;
                }
                if ((i7 & 48) == 0) {
                    j10 = j9;
                    if ((i8 & 2048) == 0) {
                        i28 = 16;
                    } else {
                        i28 = 16;
                    }
                    i20 |= i28;
                } else {
                    j10 = j9;
                }
                i21 = i8 & 4096;
                if (i21 != 0) {
                    if ((i7 & 384) == 0) {
                        if (composerD.x(f6)) {
                            i22 = 256;
                        } else {
                            i22 = 128;
                        }
                        i20 |= i22;
                    }
                    i23 = i8 & 8192;
                    if (i23 != 0) {
                        i24 = i23;
                        if ((i7 & 3072) == 0) {
                            i20 |= composerD.changed(jVar) ? 2048 : 1024;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i12 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function3;
                                }
                                if (i14 != 0) {
                                    function7 = null;
                                }
                                if (i16 != 0) {
                                    function8 = null;
                                }
                                if (i18 != 0) {
                                    function9 = null;
                                }
                                if ((i8 & 128) != 0) {
                                    i9 &= -29360129;
                                    x1VarC = a.f12575a.c(composerD, 6);
                                }
                                if ((i8 & 256) != 0) {
                                    jA = a.f12575a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    jA = j6;
                                }
                                if ((i8 & 512) != 0) {
                                    jB = a.f12575a.b(composerD, 6);
                                    i9 = (-1879048193) & i9;
                                } else {
                                    jB = j7;
                                }
                                if ((i8 & 1024) != 0) {
                                    jE = a.f12575a.e(composerD, 6);
                                    i20 &= -15;
                                } else {
                                    jE = j8;
                                }
                                if ((i8 & 2048) != 0) {
                                    jD = a.f12575a.d(composerD, 6);
                                    i20 &= -113;
                                } else {
                                    jD = j10;
                                }
                                if (i21 != 0) {
                                    f8 = a.f12575a.f();
                                } else {
                                    f8 = f6;
                                }
                                if (i24 != 0) {
                                    jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    jVar3 = jVar;
                                }
                                function15 = function8;
                                function16 = function9;
                                x1Var3 = x1VarC;
                                modifier4 = modifier2;
                                i25 = 94478519;
                                int i3111111112 = i9;
                                function17 = function7;
                                function18 = function14;
                                j15 = jA;
                                j16 = jE;
                                long j1111111118 = jD;
                                i26 = i3111111112;
                                i27 = i20;
                                j17 = jB;
                                j18 = j1111111118;
                            } else {
                                if (i10 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i12 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function3;
                                }
                                if (i14 != 0) {
                                    function7 = null;
                                }
                                if (i16 != 0) {
                                    function8 = null;
                                }
                                if (i18 != 0) {
                                    function9 = null;
                                }
                                if ((i8 & 128) != 0) {
                                    i9 &= -29360129;
                                    x1VarC = a.f12575a.c(composerD, 6);
                                }
                                if ((i8 & 256) != 0) {
                                    jA = a.f12575a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    jA = j6;
                                }
                                if ((i8 & 512) != 0) {
                                    jB = a.f12575a.b(composerD, 6);
                                    i9 = (-1879048193) & i9;
                                } else {
                                    jB = j7;
                                }
                                if ((i8 & 1024) != 0) {
                                    jE = a.f12575a.e(composerD, 6);
                                    i20 &= -15;
                                } else {
                                    jE = j8;
                                }
                                if ((i8 & 2048) != 0) {
                                    jD = a.f12575a.d(composerD, 6);
                                    i20 &= -113;
                                } else {
                                    jD = j10;
                                }
                                if (i21 != 0) {
                                    f8 = a.f12575a.f();
                                } else {
                                    f8 = f6;
                                }
                                if (i24 != 0) {
                                    jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    jVar3 = jVar;
                                }
                                function15 = function8;
                                function16 = function9;
                                x1Var3 = x1VarC;
                                modifier4 = modifier2;
                                i25 = 94478519;
                                int i3111111113 = i9;
                                function17 = function7;
                                function18 = function14;
                                j15 = jA;
                                j16 = jE;
                                long j1111111119 = jD;
                                i26 = i3111111113;
                                i27 = i20;
                                j17 = jB;
                                j18 = j1111111119;
                            }
                            composerD.J();
                            if (d.P()) {
                                d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                            }
                            composer2 = composerD;
                            C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier4;
                            function10 = function18;
                            function11 = function17;
                            function12 = function15;
                            function13 = function16;
                            x1Var2 = x1Var3;
                            j13 = j15;
                            j14 = j17;
                            j11 = j16;
                            j12 = j18;
                            f7 = f8;
                            jVar2 = jVar3;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            function10 = function3;
                            f7 = f6;
                            jVar2 = jVar;
                            x1Var2 = x1VarC;
                            modifier3 = modifier2;
                            j11 = j8;
                            j12 = j10;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            j13 = j6;
                            j14 = j7;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.j
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i20 |= 3072;
                    i24 = i23;
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i3111111114 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j11111111110 = jD;
                            i26 = i3111111114;
                            i27 = i20;
                            j17 = jB;
                            j18 = j11111111110;
                        } else {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i3111111115 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j11111111111 = jD;
                            i26 = i3111111115;
                            i27 = i20;
                            j17 = jB;
                            j18 = j11111111111;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                        }
                        composer2 = composerD;
                        C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                        function10 = function18;
                        function11 = function17;
                        function12 = function15;
                        function13 = function16;
                        x1Var2 = x1Var3;
                        j13 = j15;
                        j14 = j17;
                        j11 = j16;
                        j12 = j18;
                        f7 = f8;
                        jVar2 = jVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        function10 = function3;
                        f7 = f6;
                        jVar2 = jVar;
                        x1Var2 = x1VarC;
                        modifier3 = modifier2;
                        j11 = j8;
                        j12 = j10;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        j13 = j6;
                        j14 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.j
                            public final Object invoke(Object obj, Object obj2) {
                                return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 384;
                i23 = i8 & 8192;
                if (i23 != 0) {
                    i24 = i23;
                    if ((i7 & 3072) == 0) {
                        i20 |= composerD.changed(jVar) ? 2048 : 1024;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i3111111116 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j11111111112 = jD;
                            i26 = i3111111116;
                            i27 = i20;
                            j17 = jB;
                            j18 = j11111111112;
                        } else {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i3111111117 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j11111111113 = jD;
                            i26 = i3111111117;
                            i27 = i20;
                            j17 = jB;
                            j18 = j11111111113;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                        }
                        composer2 = composerD;
                        C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                        function10 = function18;
                        function11 = function17;
                        function12 = function15;
                        function13 = function16;
                        x1Var2 = x1Var3;
                        j13 = j15;
                        j14 = j17;
                        j11 = j16;
                        j12 = j18;
                        f7 = f8;
                        jVar2 = jVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        function10 = function3;
                        f7 = f6;
                        jVar2 = jVar;
                        x1Var2 = x1VarC;
                        modifier3 = modifier2;
                        j11 = j8;
                        j12 = j10;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        j13 = j6;
                        j14 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.j
                            public final Object invoke(Object obj, Object obj2) {
                                return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 3072;
                i24 = i23;
                if ((i9 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            function14 = null;
                        } else {
                            function14 = function3;
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        }
                        if (i18 != 0) {
                            function9 = null;
                        }
                        if ((i8 & 128) != 0) {
                            i9 &= -29360129;
                            x1VarC = a.f12575a.c(composerD, 6);
                        }
                        if ((i8 & 256) != 0) {
                            jA = a.f12575a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            jA = j6;
                        }
                        if ((i8 & 512) != 0) {
                            jB = a.f12575a.b(composerD, 6);
                            i9 = (-1879048193) & i9;
                        } else {
                            jB = j7;
                        }
                        if ((i8 & 1024) != 0) {
                            jE = a.f12575a.e(composerD, 6);
                            i20 &= -15;
                        } else {
                            jE = j8;
                        }
                        if ((i8 & 2048) != 0) {
                            jD = a.f12575a.d(composerD, 6);
                            i20 &= -113;
                        } else {
                            jD = j10;
                        }
                        if (i21 != 0) {
                            f8 = a.f12575a.f();
                        } else {
                            f8 = f6;
                        }
                        if (i24 != 0) {
                            jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            jVar3 = jVar;
                        }
                        function15 = function8;
                        function16 = function9;
                        x1Var3 = x1VarC;
                        modifier4 = modifier2;
                        i25 = 94478519;
                        int i3111111118 = i9;
                        function17 = function7;
                        function18 = function14;
                        j15 = jA;
                        j16 = jE;
                        long j11111111114 = jD;
                        i26 = i3111111118;
                        i27 = i20;
                        j17 = jB;
                        j18 = j11111111114;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            function14 = null;
                        } else {
                            function14 = function3;
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        }
                        if (i18 != 0) {
                            function9 = null;
                        }
                        if ((i8 & 128) != 0) {
                            i9 &= -29360129;
                            x1VarC = a.f12575a.c(composerD, 6);
                        }
                        if ((i8 & 256) != 0) {
                            jA = a.f12575a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            jA = j6;
                        }
                        if ((i8 & 512) != 0) {
                            jB = a.f12575a.b(composerD, 6);
                            i9 = (-1879048193) & i9;
                        } else {
                            jB = j7;
                        }
                        if ((i8 & 1024) != 0) {
                            jE = a.f12575a.e(composerD, 6);
                            i20 &= -15;
                        } else {
                            jE = j8;
                        }
                        if ((i8 & 2048) != 0) {
                            jD = a.f12575a.d(composerD, 6);
                            i20 &= -113;
                        } else {
                            jD = j10;
                        }
                        if (i21 != 0) {
                            f8 = a.f12575a.f();
                        } else {
                            f8 = f6;
                        }
                        if (i24 != 0) {
                            jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            jVar3 = jVar;
                        }
                        function15 = function8;
                        function16 = function9;
                        x1Var3 = x1VarC;
                        modifier4 = modifier2;
                        i25 = 94478519;
                        int i3111111119 = i9;
                        function17 = function7;
                        function18 = function14;
                        j15 = jA;
                        j16 = jE;
                        long j11111111115 = jD;
                        i26 = i3111111119;
                        i27 = i20;
                        j17 = jB;
                        j18 = j11111111115;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                    }
                    composer2 = composerD;
                    C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                    function10 = function18;
                    function11 = function17;
                    function12 = function15;
                    function13 = function16;
                    x1Var2 = x1Var3;
                    j13 = j15;
                    j14 = j17;
                    j11 = j16;
                    j12 = j18;
                    f7 = f8;
                    jVar2 = jVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    function10 = function3;
                    f7 = f6;
                    jVar2 = jVar;
                    x1Var2 = x1VarC;
                    modifier3 = modifier2;
                    j11 = j8;
                    j12 = j10;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    j13 = j6;
                    j14 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.j
                        public final Object invoke(Object obj, Object obj2) {
                            return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 24576;
            function7 = function4;
            i16 = i8 & 32;
            if (i16 != 0) {
                i9 |= 196608;
                function8 = function5;
            } else {
                function8 = function5;
                if ((i6 & 196608) == 0) {
                    if (composerD.R(function8)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i9 |= i17;
                }
            }
            i18 = i8 & 64;
            if (i18 != 0) {
                i9 |= 1572864;
                function9 = function6;
            } else {
                function9 = function6;
                if ((i6 & 1572864) == 0) {
                    if (composerD.R(function9)) {
                        i19 = 1048576;
                    } else {
                        i19 = 524288;
                    }
                    i9 |= i19;
                }
            }
            if ((i6 & 12582912) == 0) {
                if ((i8 & 128) == 0) {
                    x1VarC = x1Var;
                    if (composerD.changed(x1VarC)) {
                    }
                    i9 |= i32;
                } else {
                    x1VarC = x1Var;
                }
                i9 |= i32;
            } else {
                x1VarC = x1Var;
            }
            if ((i6 & 100663296) != 0) {
                if ((i8 & 256) == 0) {
                    i31 = 33554432;
                } else {
                    i31 = 33554432;
                }
                i9 |= i31;
            }
            if ((805306368 & i6) != 0) {
                if ((i8 & 512) == 0) {
                    i30 = 268435456;
                } else {
                    i30 = 268435456;
                }
                i9 |= i30;
            }
            if ((i7 & 6) == 0) {
                if ((i8 & 1024) == 0) {
                    i29 = 2;
                } else {
                    i29 = 2;
                }
                i20 = i7 | i29;
            } else {
                i20 = i7;
            }
            if ((i7 & 48) == 0) {
                j10 = j9;
                if ((i8 & 2048) == 0) {
                    i28 = 16;
                } else {
                    i28 = 16;
                }
                i20 |= i28;
            } else {
                j10 = j9;
            }
            i21 = i8 & 4096;
            if (i21 != 0) {
                if ((i7 & 384) == 0) {
                    if (composerD.x(f6)) {
                        i22 = 256;
                    } else {
                        i22 = 128;
                    }
                    i20 |= i22;
                }
                i23 = i8 & 8192;
                if (i23 != 0) {
                    i24 = i23;
                    if ((i7 & 3072) == 0) {
                        i20 |= composerD.changed(jVar) ? 2048 : 1024;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i31111111110 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j11111111116 = jD;
                            i26 = i31111111110;
                            i27 = i20;
                            j17 = jB;
                            j18 = j11111111116;
                        } else {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i31111111111 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j11111111117 = jD;
                            i26 = i31111111111;
                            i27 = i20;
                            j17 = jB;
                            j18 = j11111111117;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                        }
                        composer2 = composerD;
                        C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                        function10 = function18;
                        function11 = function17;
                        function12 = function15;
                        function13 = function16;
                        x1Var2 = x1Var3;
                        j13 = j15;
                        j14 = j17;
                        j11 = j16;
                        j12 = j18;
                        f7 = f8;
                        jVar2 = jVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        function10 = function3;
                        f7 = f6;
                        jVar2 = jVar;
                        x1Var2 = x1VarC;
                        modifier3 = modifier2;
                        j11 = j8;
                        j12 = j10;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        j13 = j6;
                        j14 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.j
                            public final Object invoke(Object obj, Object obj2) {
                                return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 3072;
                i24 = i23;
                if ((i9 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            function14 = null;
                        } else {
                            function14 = function3;
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        }
                        if (i18 != 0) {
                            function9 = null;
                        }
                        if ((i8 & 128) != 0) {
                            i9 &= -29360129;
                            x1VarC = a.f12575a.c(composerD, 6);
                        }
                        if ((i8 & 256) != 0) {
                            jA = a.f12575a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            jA = j6;
                        }
                        if ((i8 & 512) != 0) {
                            jB = a.f12575a.b(composerD, 6);
                            i9 = (-1879048193) & i9;
                        } else {
                            jB = j7;
                        }
                        if ((i8 & 1024) != 0) {
                            jE = a.f12575a.e(composerD, 6);
                            i20 &= -15;
                        } else {
                            jE = j8;
                        }
                        if ((i8 & 2048) != 0) {
                            jD = a.f12575a.d(composerD, 6);
                            i20 &= -113;
                        } else {
                            jD = j10;
                        }
                        if (i21 != 0) {
                            f8 = a.f12575a.f();
                        } else {
                            f8 = f6;
                        }
                        if (i24 != 0) {
                            jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            jVar3 = jVar;
                        }
                        function15 = function8;
                        function16 = function9;
                        x1Var3 = x1VarC;
                        modifier4 = modifier2;
                        i25 = 94478519;
                        int i31111111112 = i9;
                        function17 = function7;
                        function18 = function14;
                        j15 = jA;
                        j16 = jE;
                        long j11111111118 = jD;
                        i26 = i31111111112;
                        i27 = i20;
                        j17 = jB;
                        j18 = j11111111118;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            function14 = null;
                        } else {
                            function14 = function3;
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        }
                        if (i18 != 0) {
                            function9 = null;
                        }
                        if ((i8 & 128) != 0) {
                            i9 &= -29360129;
                            x1VarC = a.f12575a.c(composerD, 6);
                        }
                        if ((i8 & 256) != 0) {
                            jA = a.f12575a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            jA = j6;
                        }
                        if ((i8 & 512) != 0) {
                            jB = a.f12575a.b(composerD, 6);
                            i9 = (-1879048193) & i9;
                        } else {
                            jB = j7;
                        }
                        if ((i8 & 1024) != 0) {
                            jE = a.f12575a.e(composerD, 6);
                            i20 &= -15;
                        } else {
                            jE = j8;
                        }
                        if ((i8 & 2048) != 0) {
                            jD = a.f12575a.d(composerD, 6);
                            i20 &= -113;
                        } else {
                            jD = j10;
                        }
                        if (i21 != 0) {
                            f8 = a.f12575a.f();
                        } else {
                            f8 = f6;
                        }
                        if (i24 != 0) {
                            jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            jVar3 = jVar;
                        }
                        function15 = function8;
                        function16 = function9;
                        x1Var3 = x1VarC;
                        modifier4 = modifier2;
                        i25 = 94478519;
                        int i31111111113 = i9;
                        function17 = function7;
                        function18 = function14;
                        j15 = jA;
                        j16 = jE;
                        long j11111111119 = jD;
                        i26 = i31111111113;
                        i27 = i20;
                        j17 = jB;
                        j18 = j11111111119;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                    }
                    composer2 = composerD;
                    C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                    function10 = function18;
                    function11 = function17;
                    function12 = function15;
                    function13 = function16;
                    x1Var2 = x1Var3;
                    j13 = j15;
                    j14 = j17;
                    j11 = j16;
                    j12 = j18;
                    f7 = f8;
                    jVar2 = jVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    function10 = function3;
                    f7 = f6;
                    jVar2 = jVar;
                    x1Var2 = x1VarC;
                    modifier3 = modifier2;
                    j11 = j8;
                    j12 = j10;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    j13 = j6;
                    j14 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.j
                        public final Object invoke(Object obj, Object obj2) {
                            return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i20 |= 384;
            i23 = i8 & 8192;
            if (i23 != 0) {
                i24 = i23;
                if ((i7 & 3072) == 0) {
                    i20 |= composerD.changed(jVar) ? 2048 : 1024;
                }
                if ((i9 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            function14 = null;
                        } else {
                            function14 = function3;
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        }
                        if (i18 != 0) {
                            function9 = null;
                        }
                        if ((i8 & 128) != 0) {
                            i9 &= -29360129;
                            x1VarC = a.f12575a.c(composerD, 6);
                        }
                        if ((i8 & 256) != 0) {
                            jA = a.f12575a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            jA = j6;
                        }
                        if ((i8 & 512) != 0) {
                            jB = a.f12575a.b(composerD, 6);
                            i9 = (-1879048193) & i9;
                        } else {
                            jB = j7;
                        }
                        if ((i8 & 1024) != 0) {
                            jE = a.f12575a.e(composerD, 6);
                            i20 &= -15;
                        } else {
                            jE = j8;
                        }
                        if ((i8 & 2048) != 0) {
                            jD = a.f12575a.d(composerD, 6);
                            i20 &= -113;
                        } else {
                            jD = j10;
                        }
                        if (i21 != 0) {
                            f8 = a.f12575a.f();
                        } else {
                            f8 = f6;
                        }
                        if (i24 != 0) {
                            jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            jVar3 = jVar;
                        }
                        function15 = function8;
                        function16 = function9;
                        x1Var3 = x1VarC;
                        modifier4 = modifier2;
                        i25 = 94478519;
                        int i31111111114 = i9;
                        function17 = function7;
                        function18 = function14;
                        j15 = jA;
                        j16 = jE;
                        long j111111111110 = jD;
                        i26 = i31111111114;
                        i27 = i20;
                        j17 = jB;
                        j18 = j111111111110;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            function14 = null;
                        } else {
                            function14 = function3;
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        }
                        if (i18 != 0) {
                            function9 = null;
                        }
                        if ((i8 & 128) != 0) {
                            i9 &= -29360129;
                            x1VarC = a.f12575a.c(composerD, 6);
                        }
                        if ((i8 & 256) != 0) {
                            jA = a.f12575a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            jA = j6;
                        }
                        if ((i8 & 512) != 0) {
                            jB = a.f12575a.b(composerD, 6);
                            i9 = (-1879048193) & i9;
                        } else {
                            jB = j7;
                        }
                        if ((i8 & 1024) != 0) {
                            jE = a.f12575a.e(composerD, 6);
                            i20 &= -15;
                        } else {
                            jE = j8;
                        }
                        if ((i8 & 2048) != 0) {
                            jD = a.f12575a.d(composerD, 6);
                            i20 &= -113;
                        } else {
                            jD = j10;
                        }
                        if (i21 != 0) {
                            f8 = a.f12575a.f();
                        } else {
                            f8 = f6;
                        }
                        if (i24 != 0) {
                            jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            jVar3 = jVar;
                        }
                        function15 = function8;
                        function16 = function9;
                        x1Var3 = x1VarC;
                        modifier4 = modifier2;
                        i25 = 94478519;
                        int i31111111115 = i9;
                        function17 = function7;
                        function18 = function14;
                        j15 = jA;
                        j16 = jE;
                        long j111111111111 = jD;
                        i26 = i31111111115;
                        i27 = i20;
                        j17 = jB;
                        j18 = j111111111111;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                    }
                    composer2 = composerD;
                    C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                    function10 = function18;
                    function11 = function17;
                    function12 = function15;
                    function13 = function16;
                    x1Var2 = x1Var3;
                    j13 = j15;
                    j14 = j17;
                    j11 = j16;
                    j12 = j18;
                    f7 = f8;
                    jVar2 = jVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    function10 = function3;
                    f7 = f6;
                    jVar2 = jVar;
                    x1Var2 = x1VarC;
                    modifier3 = modifier2;
                    j11 = j8;
                    j12 = j10;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    j13 = j6;
                    j14 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.j
                        public final Object invoke(Object obj, Object obj2) {
                            return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i20 |= 3072;
            i24 = i23;
            if ((i9 & 306783379) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (composerD.g(z6, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        function14 = null;
                    } else {
                        function14 = function3;
                    }
                    if (i14 != 0) {
                        function7 = null;
                    }
                    if (i16 != 0) {
                        function8 = null;
                    }
                    if (i18 != 0) {
                        function9 = null;
                    }
                    if ((i8 & 128) != 0) {
                        i9 &= -29360129;
                        x1VarC = a.f12575a.c(composerD, 6);
                    }
                    if ((i8 & 256) != 0) {
                        jA = a.f12575a.a(composerD, 6);
                        i9 &= -234881025;
                    } else {
                        jA = j6;
                    }
                    if ((i8 & 512) != 0) {
                        jB = a.f12575a.b(composerD, 6);
                        i9 = (-1879048193) & i9;
                    } else {
                        jB = j7;
                    }
                    if ((i8 & 1024) != 0) {
                        jE = a.f12575a.e(composerD, 6);
                        i20 &= -15;
                    } else {
                        jE = j8;
                    }
                    if ((i8 & 2048) != 0) {
                        jD = a.f12575a.d(composerD, 6);
                        i20 &= -113;
                    } else {
                        jD = j10;
                    }
                    if (i21 != 0) {
                        f8 = a.f12575a.f();
                    } else {
                        f8 = f6;
                    }
                    if (i24 != 0) {
                        jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        jVar3 = jVar;
                    }
                    function15 = function8;
                    function16 = function9;
                    x1Var3 = x1VarC;
                    modifier4 = modifier2;
                    i25 = 94478519;
                    int i31111111116 = i9;
                    function17 = function7;
                    function18 = function14;
                    j15 = jA;
                    j16 = jE;
                    long j111111111112 = jD;
                    i26 = i31111111116;
                    i27 = i20;
                    j17 = jB;
                    j18 = j111111111112;
                } else {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        function14 = null;
                    } else {
                        function14 = function3;
                    }
                    if (i14 != 0) {
                        function7 = null;
                    }
                    if (i16 != 0) {
                        function8 = null;
                    }
                    if (i18 != 0) {
                        function9 = null;
                    }
                    if ((i8 & 128) != 0) {
                        i9 &= -29360129;
                        x1VarC = a.f12575a.c(composerD, 6);
                    }
                    if ((i8 & 256) != 0) {
                        jA = a.f12575a.a(composerD, 6);
                        i9 &= -234881025;
                    } else {
                        jA = j6;
                    }
                    if ((i8 & 512) != 0) {
                        jB = a.f12575a.b(composerD, 6);
                        i9 = (-1879048193) & i9;
                    } else {
                        jB = j7;
                    }
                    if ((i8 & 1024) != 0) {
                        jE = a.f12575a.e(composerD, 6);
                        i20 &= -15;
                    } else {
                        jE = j8;
                    }
                    if ((i8 & 2048) != 0) {
                        jD = a.f12575a.d(composerD, 6);
                        i20 &= -113;
                    } else {
                        jD = j10;
                    }
                    if (i21 != 0) {
                        f8 = a.f12575a.f();
                    } else {
                        f8 = f6;
                    }
                    if (i24 != 0) {
                        jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        jVar3 = jVar;
                    }
                    function15 = function8;
                    function16 = function9;
                    x1Var3 = x1VarC;
                    modifier4 = modifier2;
                    i25 = 94478519;
                    int i31111111117 = i9;
                    function17 = function7;
                    function18 = function14;
                    j15 = jA;
                    j16 = jE;
                    long j111111111113 = jD;
                    i26 = i31111111117;
                    i27 = i20;
                    j17 = jB;
                    j18 = j111111111113;
                }
                composerD.J();
                if (d.P()) {
                    d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                }
                composer2 = composerD;
                C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier4;
                function10 = function18;
                function11 = function17;
                function12 = function15;
                function13 = function16;
                x1Var2 = x1Var3;
                j13 = j15;
                j14 = j17;
                j11 = j16;
                j12 = j18;
                f7 = f8;
                jVar2 = jVar3;
            } else {
                composer2 = composerD;
                composer2.r();
                function10 = function3;
                f7 = f6;
                jVar2 = jVar;
                x1Var2 = x1VarC;
                modifier3 = modifier2;
                j11 = j8;
                j12 = j10;
                function11 = function7;
                function12 = function8;
                function13 = function9;
                j13 = j6;
                j14 = j7;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.j
                    public final Object invoke(Object obj, Object obj2) {
                        return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 384;
        modifier2 = modifier;
        i12 = i8 & 8;
        if (i12 != 0) {
            if ((i6 & 3072) == 0) {
                if (composerD.R(function3)) {
                    i13 = 2048;
                } else {
                    i13 = 1024;
                }
                i9 |= i13;
            }
            i14 = i8 & 16;
            if (i14 != 0) {
                if ((i6 & 24576) == 0) {
                    function7 = function4;
                    if (composerD.R(function7)) {
                        i15 = 16384;
                    } else {
                        i15 = 8192;
                    }
                    i9 |= i15;
                }
                i16 = i8 & 32;
                if (i16 != 0) {
                    i9 |= 196608;
                    function8 = function5;
                } else {
                    function8 = function5;
                    if ((i6 & 196608) == 0) {
                        if (composerD.R(function8)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i9 |= i17;
                    }
                }
                i18 = i8 & 64;
                if (i18 != 0) {
                    i9 |= 1572864;
                    function9 = function6;
                } else {
                    function9 = function6;
                    if ((i6 & 1572864) == 0) {
                        if (composerD.R(function9)) {
                            i19 = 1048576;
                        } else {
                            i19 = 524288;
                        }
                        i9 |= i19;
                    }
                }
                if ((i6 & 12582912) == 0) {
                    if ((i8 & 128) == 0) {
                        x1VarC = x1Var;
                        if (composerD.changed(x1VarC)) {
                        }
                        i9 |= i32;
                    } else {
                        x1VarC = x1Var;
                    }
                    i9 |= i32;
                } else {
                    x1VarC = x1Var;
                }
                if ((i6 & 100663296) != 0) {
                    if ((i8 & 256) == 0) {
                        i31 = 33554432;
                    } else {
                        i31 = 33554432;
                    }
                    i9 |= i31;
                }
                if ((805306368 & i6) != 0) {
                    if ((i8 & 512) == 0) {
                        i30 = 268435456;
                    } else {
                        i30 = 268435456;
                    }
                    i9 |= i30;
                }
                if ((i7 & 6) == 0) {
                    if ((i8 & 1024) == 0) {
                        i29 = 2;
                    } else {
                        i29 = 2;
                    }
                    i20 = i7 | i29;
                } else {
                    i20 = i7;
                }
                if ((i7 & 48) == 0) {
                    j10 = j9;
                    if ((i8 & 2048) == 0) {
                        i28 = 16;
                    } else {
                        i28 = 16;
                    }
                    i20 |= i28;
                } else {
                    j10 = j9;
                }
                i21 = i8 & 4096;
                if (i21 != 0) {
                    if ((i7 & 384) == 0) {
                        if (composerD.x(f6)) {
                            i22 = 256;
                        } else {
                            i22 = 128;
                        }
                        i20 |= i22;
                    }
                    i23 = i8 & 8192;
                    if (i23 != 0) {
                        i24 = i23;
                        if ((i7 & 3072) == 0) {
                            i20 |= composerD.changed(jVar) ? 2048 : 1024;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i12 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function3;
                                }
                                if (i14 != 0) {
                                    function7 = null;
                                }
                                if (i16 != 0) {
                                    function8 = null;
                                }
                                if (i18 != 0) {
                                    function9 = null;
                                }
                                if ((i8 & 128) != 0) {
                                    i9 &= -29360129;
                                    x1VarC = a.f12575a.c(composerD, 6);
                                }
                                if ((i8 & 256) != 0) {
                                    jA = a.f12575a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    jA = j6;
                                }
                                if ((i8 & 512) != 0) {
                                    jB = a.f12575a.b(composerD, 6);
                                    i9 = (-1879048193) & i9;
                                } else {
                                    jB = j7;
                                }
                                if ((i8 & 1024) != 0) {
                                    jE = a.f12575a.e(composerD, 6);
                                    i20 &= -15;
                                } else {
                                    jE = j8;
                                }
                                if ((i8 & 2048) != 0) {
                                    jD = a.f12575a.d(composerD, 6);
                                    i20 &= -113;
                                } else {
                                    jD = j10;
                                }
                                if (i21 != 0) {
                                    f8 = a.f12575a.f();
                                } else {
                                    f8 = f6;
                                }
                                if (i24 != 0) {
                                    jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    jVar3 = jVar;
                                }
                                function15 = function8;
                                function16 = function9;
                                x1Var3 = x1VarC;
                                modifier4 = modifier2;
                                i25 = 94478519;
                                int i31111111118 = i9;
                                function17 = function7;
                                function18 = function14;
                                j15 = jA;
                                j16 = jE;
                                long j111111111114 = jD;
                                i26 = i31111111118;
                                i27 = i20;
                                j17 = jB;
                                j18 = j111111111114;
                            } else {
                                if (i10 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i12 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function3;
                                }
                                if (i14 != 0) {
                                    function7 = null;
                                }
                                if (i16 != 0) {
                                    function8 = null;
                                }
                                if (i18 != 0) {
                                    function9 = null;
                                }
                                if ((i8 & 128) != 0) {
                                    i9 &= -29360129;
                                    x1VarC = a.f12575a.c(composerD, 6);
                                }
                                if ((i8 & 256) != 0) {
                                    jA = a.f12575a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    jA = j6;
                                }
                                if ((i8 & 512) != 0) {
                                    jB = a.f12575a.b(composerD, 6);
                                    i9 = (-1879048193) & i9;
                                } else {
                                    jB = j7;
                                }
                                if ((i8 & 1024) != 0) {
                                    jE = a.f12575a.e(composerD, 6);
                                    i20 &= -15;
                                } else {
                                    jE = j8;
                                }
                                if ((i8 & 2048) != 0) {
                                    jD = a.f12575a.d(composerD, 6);
                                    i20 &= -113;
                                } else {
                                    jD = j10;
                                }
                                if (i21 != 0) {
                                    f8 = a.f12575a.f();
                                } else {
                                    f8 = f6;
                                }
                                if (i24 != 0) {
                                    jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    jVar3 = jVar;
                                }
                                function15 = function8;
                                function16 = function9;
                                x1Var3 = x1VarC;
                                modifier4 = modifier2;
                                i25 = 94478519;
                                int i31111111119 = i9;
                                function17 = function7;
                                function18 = function14;
                                j15 = jA;
                                j16 = jE;
                                long j111111111115 = jD;
                                i26 = i31111111119;
                                i27 = i20;
                                j17 = jB;
                                j18 = j111111111115;
                            }
                            composerD.J();
                            if (d.P()) {
                                d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                            }
                            composer2 = composerD;
                            C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier4;
                            function10 = function18;
                            function11 = function17;
                            function12 = function15;
                            function13 = function16;
                            x1Var2 = x1Var3;
                            j13 = j15;
                            j14 = j17;
                            j11 = j16;
                            j12 = j18;
                            f7 = f8;
                            jVar2 = jVar3;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            function10 = function3;
                            f7 = f6;
                            jVar2 = jVar;
                            x1Var2 = x1VarC;
                            modifier3 = modifier2;
                            j11 = j8;
                            j12 = j10;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            j13 = j6;
                            j14 = j7;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.j
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i20 |= 3072;
                    i24 = i23;
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i311111111110 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j111111111116 = jD;
                            i26 = i311111111110;
                            i27 = i20;
                            j17 = jB;
                            j18 = j111111111116;
                        } else {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i311111111111 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j111111111117 = jD;
                            i26 = i311111111111;
                            i27 = i20;
                            j17 = jB;
                            j18 = j111111111117;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                        }
                        composer2 = composerD;
                        C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                        function10 = function18;
                        function11 = function17;
                        function12 = function15;
                        function13 = function16;
                        x1Var2 = x1Var3;
                        j13 = j15;
                        j14 = j17;
                        j11 = j16;
                        j12 = j18;
                        f7 = f8;
                        jVar2 = jVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        function10 = function3;
                        f7 = f6;
                        jVar2 = jVar;
                        x1Var2 = x1VarC;
                        modifier3 = modifier2;
                        j11 = j8;
                        j12 = j10;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        j13 = j6;
                        j14 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.j
                            public final Object invoke(Object obj, Object obj2) {
                                return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 384;
                i23 = i8 & 8192;
                if (i23 != 0) {
                    i24 = i23;
                    if ((i7 & 3072) == 0) {
                        i20 |= composerD.changed(jVar) ? 2048 : 1024;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i311111111112 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j111111111118 = jD;
                            i26 = i311111111112;
                            i27 = i20;
                            j17 = jB;
                            j18 = j111111111118;
                        } else {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i311111111113 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j111111111119 = jD;
                            i26 = i311111111113;
                            i27 = i20;
                            j17 = jB;
                            j18 = j111111111119;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                        }
                        composer2 = composerD;
                        C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                        function10 = function18;
                        function11 = function17;
                        function12 = function15;
                        function13 = function16;
                        x1Var2 = x1Var3;
                        j13 = j15;
                        j14 = j17;
                        j11 = j16;
                        j12 = j18;
                        f7 = f8;
                        jVar2 = jVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        function10 = function3;
                        f7 = f6;
                        jVar2 = jVar;
                        x1Var2 = x1VarC;
                        modifier3 = modifier2;
                        j11 = j8;
                        j12 = j10;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        j13 = j6;
                        j14 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.j
                            public final Object invoke(Object obj, Object obj2) {
                                return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 3072;
                i24 = i23;
                if ((i9 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            function14 = null;
                        } else {
                            function14 = function3;
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        }
                        if (i18 != 0) {
                            function9 = null;
                        }
                        if ((i8 & 128) != 0) {
                            i9 &= -29360129;
                            x1VarC = a.f12575a.c(composerD, 6);
                        }
                        if ((i8 & 256) != 0) {
                            jA = a.f12575a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            jA = j6;
                        }
                        if ((i8 & 512) != 0) {
                            jB = a.f12575a.b(composerD, 6);
                            i9 = (-1879048193) & i9;
                        } else {
                            jB = j7;
                        }
                        if ((i8 & 1024) != 0) {
                            jE = a.f12575a.e(composerD, 6);
                            i20 &= -15;
                        } else {
                            jE = j8;
                        }
                        if ((i8 & 2048) != 0) {
                            jD = a.f12575a.d(composerD, 6);
                            i20 &= -113;
                        } else {
                            jD = j10;
                        }
                        if (i21 != 0) {
                            f8 = a.f12575a.f();
                        } else {
                            f8 = f6;
                        }
                        if (i24 != 0) {
                            jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            jVar3 = jVar;
                        }
                        function15 = function8;
                        function16 = function9;
                        x1Var3 = x1VarC;
                        modifier4 = modifier2;
                        i25 = 94478519;
                        int i311111111114 = i9;
                        function17 = function7;
                        function18 = function14;
                        j15 = jA;
                        j16 = jE;
                        long j1111111111110 = jD;
                        i26 = i311111111114;
                        i27 = i20;
                        j17 = jB;
                        j18 = j1111111111110;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            function14 = null;
                        } else {
                            function14 = function3;
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        }
                        if (i18 != 0) {
                            function9 = null;
                        }
                        if ((i8 & 128) != 0) {
                            i9 &= -29360129;
                            x1VarC = a.f12575a.c(composerD, 6);
                        }
                        if ((i8 & 256) != 0) {
                            jA = a.f12575a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            jA = j6;
                        }
                        if ((i8 & 512) != 0) {
                            jB = a.f12575a.b(composerD, 6);
                            i9 = (-1879048193) & i9;
                        } else {
                            jB = j7;
                        }
                        if ((i8 & 1024) != 0) {
                            jE = a.f12575a.e(composerD, 6);
                            i20 &= -15;
                        } else {
                            jE = j8;
                        }
                        if ((i8 & 2048) != 0) {
                            jD = a.f12575a.d(composerD, 6);
                            i20 &= -113;
                        } else {
                            jD = j10;
                        }
                        if (i21 != 0) {
                            f8 = a.f12575a.f();
                        } else {
                            f8 = f6;
                        }
                        if (i24 != 0) {
                            jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            jVar3 = jVar;
                        }
                        function15 = function8;
                        function16 = function9;
                        x1Var3 = x1VarC;
                        modifier4 = modifier2;
                        i25 = 94478519;
                        int i311111111115 = i9;
                        function17 = function7;
                        function18 = function14;
                        j15 = jA;
                        j16 = jE;
                        long j1111111111111 = jD;
                        i26 = i311111111115;
                        i27 = i20;
                        j17 = jB;
                        j18 = j1111111111111;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                    }
                    composer2 = composerD;
                    C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                    function10 = function18;
                    function11 = function17;
                    function12 = function15;
                    function13 = function16;
                    x1Var2 = x1Var3;
                    j13 = j15;
                    j14 = j17;
                    j11 = j16;
                    j12 = j18;
                    f7 = f8;
                    jVar2 = jVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    function10 = function3;
                    f7 = f6;
                    jVar2 = jVar;
                    x1Var2 = x1VarC;
                    modifier3 = modifier2;
                    j11 = j8;
                    j12 = j10;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    j13 = j6;
                    j14 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.j
                        public final Object invoke(Object obj, Object obj2) {
                            return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 24576;
            function7 = function4;
            i16 = i8 & 32;
            if (i16 != 0) {
                i9 |= 196608;
                function8 = function5;
            } else {
                function8 = function5;
                if ((i6 & 196608) == 0) {
                    if (composerD.R(function8)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i9 |= i17;
                }
            }
            i18 = i8 & 64;
            if (i18 != 0) {
                i9 |= 1572864;
                function9 = function6;
            } else {
                function9 = function6;
                if ((i6 & 1572864) == 0) {
                    if (composerD.R(function9)) {
                        i19 = 1048576;
                    } else {
                        i19 = 524288;
                    }
                    i9 |= i19;
                }
            }
            if ((i6 & 12582912) == 0) {
                if ((i8 & 128) == 0) {
                    x1VarC = x1Var;
                    if (composerD.changed(x1VarC)) {
                    }
                    i9 |= i32;
                } else {
                    x1VarC = x1Var;
                }
                i9 |= i32;
            } else {
                x1VarC = x1Var;
            }
            if ((i6 & 100663296) != 0) {
                if ((i8 & 256) == 0) {
                    i31 = 33554432;
                } else {
                    i31 = 33554432;
                }
                i9 |= i31;
            }
            if ((805306368 & i6) != 0) {
                if ((i8 & 512) == 0) {
                    i30 = 268435456;
                } else {
                    i30 = 268435456;
                }
                i9 |= i30;
            }
            if ((i7 & 6) == 0) {
                if ((i8 & 1024) == 0) {
                    i29 = 2;
                } else {
                    i29 = 2;
                }
                i20 = i7 | i29;
            } else {
                i20 = i7;
            }
            if ((i7 & 48) == 0) {
                j10 = j9;
                if ((i8 & 2048) == 0) {
                    i28 = 16;
                } else {
                    i28 = 16;
                }
                i20 |= i28;
            } else {
                j10 = j9;
            }
            i21 = i8 & 4096;
            if (i21 != 0) {
                if ((i7 & 384) == 0) {
                    if (composerD.x(f6)) {
                        i22 = 256;
                    } else {
                        i22 = 128;
                    }
                    i20 |= i22;
                }
                i23 = i8 & 8192;
                if (i23 != 0) {
                    i24 = i23;
                    if ((i7 & 3072) == 0) {
                        i20 |= composerD.changed(jVar) ? 2048 : 1024;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i311111111116 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j1111111111112 = jD;
                            i26 = i311111111116;
                            i27 = i20;
                            j17 = jB;
                            j18 = j1111111111112;
                        } else {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i311111111117 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j1111111111113 = jD;
                            i26 = i311111111117;
                            i27 = i20;
                            j17 = jB;
                            j18 = j1111111111113;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                        }
                        composer2 = composerD;
                        C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                        function10 = function18;
                        function11 = function17;
                        function12 = function15;
                        function13 = function16;
                        x1Var2 = x1Var3;
                        j13 = j15;
                        j14 = j17;
                        j11 = j16;
                        j12 = j18;
                        f7 = f8;
                        jVar2 = jVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        function10 = function3;
                        f7 = f6;
                        jVar2 = jVar;
                        x1Var2 = x1VarC;
                        modifier3 = modifier2;
                        j11 = j8;
                        j12 = j10;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        j13 = j6;
                        j14 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.j
                            public final Object invoke(Object obj, Object obj2) {
                                return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 3072;
                i24 = i23;
                if ((i9 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            function14 = null;
                        } else {
                            function14 = function3;
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        }
                        if (i18 != 0) {
                            function9 = null;
                        }
                        if ((i8 & 128) != 0) {
                            i9 &= -29360129;
                            x1VarC = a.f12575a.c(composerD, 6);
                        }
                        if ((i8 & 256) != 0) {
                            jA = a.f12575a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            jA = j6;
                        }
                        if ((i8 & 512) != 0) {
                            jB = a.f12575a.b(composerD, 6);
                            i9 = (-1879048193) & i9;
                        } else {
                            jB = j7;
                        }
                        if ((i8 & 1024) != 0) {
                            jE = a.f12575a.e(composerD, 6);
                            i20 &= -15;
                        } else {
                            jE = j8;
                        }
                        if ((i8 & 2048) != 0) {
                            jD = a.f12575a.d(composerD, 6);
                            i20 &= -113;
                        } else {
                            jD = j10;
                        }
                        if (i21 != 0) {
                            f8 = a.f12575a.f();
                        } else {
                            f8 = f6;
                        }
                        if (i24 != 0) {
                            jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            jVar3 = jVar;
                        }
                        function15 = function8;
                        function16 = function9;
                        x1Var3 = x1VarC;
                        modifier4 = modifier2;
                        i25 = 94478519;
                        int i311111111118 = i9;
                        function17 = function7;
                        function18 = function14;
                        j15 = jA;
                        j16 = jE;
                        long j1111111111114 = jD;
                        i26 = i311111111118;
                        i27 = i20;
                        j17 = jB;
                        j18 = j1111111111114;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            function14 = null;
                        } else {
                            function14 = function3;
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        }
                        if (i18 != 0) {
                            function9 = null;
                        }
                        if ((i8 & 128) != 0) {
                            i9 &= -29360129;
                            x1VarC = a.f12575a.c(composerD, 6);
                        }
                        if ((i8 & 256) != 0) {
                            jA = a.f12575a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            jA = j6;
                        }
                        if ((i8 & 512) != 0) {
                            jB = a.f12575a.b(composerD, 6);
                            i9 = (-1879048193) & i9;
                        } else {
                            jB = j7;
                        }
                        if ((i8 & 1024) != 0) {
                            jE = a.f12575a.e(composerD, 6);
                            i20 &= -15;
                        } else {
                            jE = j8;
                        }
                        if ((i8 & 2048) != 0) {
                            jD = a.f12575a.d(composerD, 6);
                            i20 &= -113;
                        } else {
                            jD = j10;
                        }
                        if (i21 != 0) {
                            f8 = a.f12575a.f();
                        } else {
                            f8 = f6;
                        }
                        if (i24 != 0) {
                            jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            jVar3 = jVar;
                        }
                        function15 = function8;
                        function16 = function9;
                        x1Var3 = x1VarC;
                        modifier4 = modifier2;
                        i25 = 94478519;
                        int i311111111119 = i9;
                        function17 = function7;
                        function18 = function14;
                        j15 = jA;
                        j16 = jE;
                        long j1111111111115 = jD;
                        i26 = i311111111119;
                        i27 = i20;
                        j17 = jB;
                        j18 = j1111111111115;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                    }
                    composer2 = composerD;
                    C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                    function10 = function18;
                    function11 = function17;
                    function12 = function15;
                    function13 = function16;
                    x1Var2 = x1Var3;
                    j13 = j15;
                    j14 = j17;
                    j11 = j16;
                    j12 = j18;
                    f7 = f8;
                    jVar2 = jVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    function10 = function3;
                    f7 = f6;
                    jVar2 = jVar;
                    x1Var2 = x1VarC;
                    modifier3 = modifier2;
                    j11 = j8;
                    j12 = j10;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    j13 = j6;
                    j14 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.j
                        public final Object invoke(Object obj, Object obj2) {
                            return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i20 |= 384;
            i23 = i8 & 8192;
            if (i23 != 0) {
                i24 = i23;
                if ((i7 & 3072) == 0) {
                    i20 |= composerD.changed(jVar) ? 2048 : 1024;
                }
                if ((i9 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            function14 = null;
                        } else {
                            function14 = function3;
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        }
                        if (i18 != 0) {
                            function9 = null;
                        }
                        if ((i8 & 128) != 0) {
                            i9 &= -29360129;
                            x1VarC = a.f12575a.c(composerD, 6);
                        }
                        if ((i8 & 256) != 0) {
                            jA = a.f12575a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            jA = j6;
                        }
                        if ((i8 & 512) != 0) {
                            jB = a.f12575a.b(composerD, 6);
                            i9 = (-1879048193) & i9;
                        } else {
                            jB = j7;
                        }
                        if ((i8 & 1024) != 0) {
                            jE = a.f12575a.e(composerD, 6);
                            i20 &= -15;
                        } else {
                            jE = j8;
                        }
                        if ((i8 & 2048) != 0) {
                            jD = a.f12575a.d(composerD, 6);
                            i20 &= -113;
                        } else {
                            jD = j10;
                        }
                        if (i21 != 0) {
                            f8 = a.f12575a.f();
                        } else {
                            f8 = f6;
                        }
                        if (i24 != 0) {
                            jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            jVar3 = jVar;
                        }
                        function15 = function8;
                        function16 = function9;
                        x1Var3 = x1VarC;
                        modifier4 = modifier2;
                        i25 = 94478519;
                        int i3111111111110 = i9;
                        function17 = function7;
                        function18 = function14;
                        j15 = jA;
                        j16 = jE;
                        long j1111111111116 = jD;
                        i26 = i3111111111110;
                        i27 = i20;
                        j17 = jB;
                        j18 = j1111111111116;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            function14 = null;
                        } else {
                            function14 = function3;
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        }
                        if (i18 != 0) {
                            function9 = null;
                        }
                        if ((i8 & 128) != 0) {
                            i9 &= -29360129;
                            x1VarC = a.f12575a.c(composerD, 6);
                        }
                        if ((i8 & 256) != 0) {
                            jA = a.f12575a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            jA = j6;
                        }
                        if ((i8 & 512) != 0) {
                            jB = a.f12575a.b(composerD, 6);
                            i9 = (-1879048193) & i9;
                        } else {
                            jB = j7;
                        }
                        if ((i8 & 1024) != 0) {
                            jE = a.f12575a.e(composerD, 6);
                            i20 &= -15;
                        } else {
                            jE = j8;
                        }
                        if ((i8 & 2048) != 0) {
                            jD = a.f12575a.d(composerD, 6);
                            i20 &= -113;
                        } else {
                            jD = j10;
                        }
                        if (i21 != 0) {
                            f8 = a.f12575a.f();
                        } else {
                            f8 = f6;
                        }
                        if (i24 != 0) {
                            jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            jVar3 = jVar;
                        }
                        function15 = function8;
                        function16 = function9;
                        x1Var3 = x1VarC;
                        modifier4 = modifier2;
                        i25 = 94478519;
                        int i3111111111111 = i9;
                        function17 = function7;
                        function18 = function14;
                        j15 = jA;
                        j16 = jE;
                        long j1111111111117 = jD;
                        i26 = i3111111111111;
                        i27 = i20;
                        j17 = jB;
                        j18 = j1111111111117;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                    }
                    composer2 = composerD;
                    C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                    function10 = function18;
                    function11 = function17;
                    function12 = function15;
                    function13 = function16;
                    x1Var2 = x1Var3;
                    j13 = j15;
                    j14 = j17;
                    j11 = j16;
                    j12 = j18;
                    f7 = f8;
                    jVar2 = jVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    function10 = function3;
                    f7 = f6;
                    jVar2 = jVar;
                    x1Var2 = x1VarC;
                    modifier3 = modifier2;
                    j11 = j8;
                    j12 = j10;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    j13 = j6;
                    j14 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.j
                        public final Object invoke(Object obj, Object obj2) {
                            return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i20 |= 3072;
            i24 = i23;
            if ((i9 & 306783379) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (composerD.g(z6, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        function14 = null;
                    } else {
                        function14 = function3;
                    }
                    if (i14 != 0) {
                        function7 = null;
                    }
                    if (i16 != 0) {
                        function8 = null;
                    }
                    if (i18 != 0) {
                        function9 = null;
                    }
                    if ((i8 & 128) != 0) {
                        i9 &= -29360129;
                        x1VarC = a.f12575a.c(composerD, 6);
                    }
                    if ((i8 & 256) != 0) {
                        jA = a.f12575a.a(composerD, 6);
                        i9 &= -234881025;
                    } else {
                        jA = j6;
                    }
                    if ((i8 & 512) != 0) {
                        jB = a.f12575a.b(composerD, 6);
                        i9 = (-1879048193) & i9;
                    } else {
                        jB = j7;
                    }
                    if ((i8 & 1024) != 0) {
                        jE = a.f12575a.e(composerD, 6);
                        i20 &= -15;
                    } else {
                        jE = j8;
                    }
                    if ((i8 & 2048) != 0) {
                        jD = a.f12575a.d(composerD, 6);
                        i20 &= -113;
                    } else {
                        jD = j10;
                    }
                    if (i21 != 0) {
                        f8 = a.f12575a.f();
                    } else {
                        f8 = f6;
                    }
                    if (i24 != 0) {
                        jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        jVar3 = jVar;
                    }
                    function15 = function8;
                    function16 = function9;
                    x1Var3 = x1VarC;
                    modifier4 = modifier2;
                    i25 = 94478519;
                    int i3111111111112 = i9;
                    function17 = function7;
                    function18 = function14;
                    j15 = jA;
                    j16 = jE;
                    long j1111111111118 = jD;
                    i26 = i3111111111112;
                    i27 = i20;
                    j17 = jB;
                    j18 = j1111111111118;
                } else {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        function14 = null;
                    } else {
                        function14 = function3;
                    }
                    if (i14 != 0) {
                        function7 = null;
                    }
                    if (i16 != 0) {
                        function8 = null;
                    }
                    if (i18 != 0) {
                        function9 = null;
                    }
                    if ((i8 & 128) != 0) {
                        i9 &= -29360129;
                        x1VarC = a.f12575a.c(composerD, 6);
                    }
                    if ((i8 & 256) != 0) {
                        jA = a.f12575a.a(composerD, 6);
                        i9 &= -234881025;
                    } else {
                        jA = j6;
                    }
                    if ((i8 & 512) != 0) {
                        jB = a.f12575a.b(composerD, 6);
                        i9 = (-1879048193) & i9;
                    } else {
                        jB = j7;
                    }
                    if ((i8 & 1024) != 0) {
                        jE = a.f12575a.e(composerD, 6);
                        i20 &= -15;
                    } else {
                        jE = j8;
                    }
                    if ((i8 & 2048) != 0) {
                        jD = a.f12575a.d(composerD, 6);
                        i20 &= -113;
                    } else {
                        jD = j10;
                    }
                    if (i21 != 0) {
                        f8 = a.f12575a.f();
                    } else {
                        f8 = f6;
                    }
                    if (i24 != 0) {
                        jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        jVar3 = jVar;
                    }
                    function15 = function8;
                    function16 = function9;
                    x1Var3 = x1VarC;
                    modifier4 = modifier2;
                    i25 = 94478519;
                    int i3111111111113 = i9;
                    function17 = function7;
                    function18 = function14;
                    j15 = jA;
                    j16 = jE;
                    long j1111111111119 = jD;
                    i26 = i3111111111113;
                    i27 = i20;
                    j17 = jB;
                    j18 = j1111111111119;
                }
                composerD.J();
                if (d.P()) {
                    d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                }
                composer2 = composerD;
                C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier4;
                function10 = function18;
                function11 = function17;
                function12 = function15;
                function13 = function16;
                x1Var2 = x1Var3;
                j13 = j15;
                j14 = j17;
                j11 = j16;
                j12 = j18;
                f7 = f8;
                jVar2 = jVar3;
            } else {
                composer2 = composerD;
                composer2.r();
                function10 = function3;
                f7 = f6;
                jVar2 = jVar;
                x1Var2 = x1VarC;
                modifier3 = modifier2;
                j11 = j8;
                j12 = j10;
                function11 = function7;
                function12 = function8;
                function13 = function9;
                j13 = j6;
                j14 = j7;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.j
                    public final Object invoke(Object obj, Object obj2) {
                        return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 3072;
        i14 = i8 & 16;
        if (i14 != 0) {
            if ((i6 & 24576) == 0) {
                function7 = function4;
                if (composerD.R(function7)) {
                    i15 = 16384;
                } else {
                    i15 = 8192;
                }
                i9 |= i15;
            }
            i16 = i8 & 32;
            if (i16 != 0) {
                i9 |= 196608;
                function8 = function5;
            } else {
                function8 = function5;
                if ((i6 & 196608) == 0) {
                    if (composerD.R(function8)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i9 |= i17;
                }
            }
            i18 = i8 & 64;
            if (i18 != 0) {
                i9 |= 1572864;
                function9 = function6;
            } else {
                function9 = function6;
                if ((i6 & 1572864) == 0) {
                    if (composerD.R(function9)) {
                        i19 = 1048576;
                    } else {
                        i19 = 524288;
                    }
                    i9 |= i19;
                }
            }
            if ((i6 & 12582912) == 0) {
                if ((i8 & 128) == 0) {
                    x1VarC = x1Var;
                    if (composerD.changed(x1VarC)) {
                    }
                    i9 |= i32;
                } else {
                    x1VarC = x1Var;
                }
                i9 |= i32;
            } else {
                x1VarC = x1Var;
            }
            if ((i6 & 100663296) != 0) {
                if ((i8 & 256) == 0) {
                    i31 = 33554432;
                } else {
                    i31 = 33554432;
                }
                i9 |= i31;
            }
            if ((805306368 & i6) != 0) {
                if ((i8 & 512) == 0) {
                    i30 = 268435456;
                } else {
                    i30 = 268435456;
                }
                i9 |= i30;
            }
            if ((i7 & 6) == 0) {
                if ((i8 & 1024) == 0) {
                    i29 = 2;
                } else {
                    i29 = 2;
                }
                i20 = i7 | i29;
            } else {
                i20 = i7;
            }
            if ((i7 & 48) == 0) {
                j10 = j9;
                if ((i8 & 2048) == 0) {
                    i28 = 16;
                } else {
                    i28 = 16;
                }
                i20 |= i28;
            } else {
                j10 = j9;
            }
            i21 = i8 & 4096;
            if (i21 != 0) {
                if ((i7 & 384) == 0) {
                    if (composerD.x(f6)) {
                        i22 = 256;
                    } else {
                        i22 = 128;
                    }
                    i20 |= i22;
                }
                i23 = i8 & 8192;
                if (i23 != 0) {
                    i24 = i23;
                    if ((i7 & 3072) == 0) {
                        i20 |= composerD.changed(jVar) ? 2048 : 1024;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i3111111111114 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j11111111111110 = jD;
                            i26 = i3111111111114;
                            i27 = i20;
                            j17 = jB;
                            j18 = j11111111111110;
                        } else {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                function14 = null;
                            } else {
                                function14 = function3;
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            }
                            if (i18 != 0) {
                                function9 = null;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                                x1VarC = a.f12575a.c(composerD, 6);
                            }
                            if ((i8 & 256) != 0) {
                                jA = a.f12575a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                jA = j6;
                            }
                            if ((i8 & 512) != 0) {
                                jB = a.f12575a.b(composerD, 6);
                                i9 = (-1879048193) & i9;
                            } else {
                                jB = j7;
                            }
                            if ((i8 & 1024) != 0) {
                                jE = a.f12575a.e(composerD, 6);
                                i20 &= -15;
                            } else {
                                jE = j8;
                            }
                            if ((i8 & 2048) != 0) {
                                jD = a.f12575a.d(composerD, 6);
                                i20 &= -113;
                            } else {
                                jD = j10;
                            }
                            if (i21 != 0) {
                                f8 = a.f12575a.f();
                            } else {
                                f8 = f6;
                            }
                            if (i24 != 0) {
                                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                jVar3 = jVar;
                            }
                            function15 = function8;
                            function16 = function9;
                            x1Var3 = x1VarC;
                            modifier4 = modifier2;
                            i25 = 94478519;
                            int i3111111111115 = i9;
                            function17 = function7;
                            function18 = function14;
                            j15 = jA;
                            j16 = jE;
                            long j11111111111111 = jD;
                            i26 = i3111111111115;
                            i27 = i20;
                            j17 = jB;
                            j18 = j11111111111111;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                        }
                        composer2 = composerD;
                        C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                        function10 = function18;
                        function11 = function17;
                        function12 = function15;
                        function13 = function16;
                        x1Var2 = x1Var3;
                        j13 = j15;
                        j14 = j17;
                        j11 = j16;
                        j12 = j18;
                        f7 = f8;
                        jVar2 = jVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        function10 = function3;
                        f7 = f6;
                        jVar2 = jVar;
                        x1Var2 = x1VarC;
                        modifier3 = modifier2;
                        j11 = j8;
                        j12 = j10;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        j13 = j6;
                        j14 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.j
                            public final Object invoke(Object obj, Object obj2) {
                                return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 3072;
                i24 = i23;
                if ((i9 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            function14 = null;
                        } else {
                            function14 = function3;
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        }
                        if (i18 != 0) {
                            function9 = null;
                        }
                        if ((i8 & 128) != 0) {
                            i9 &= -29360129;
                            x1VarC = a.f12575a.c(composerD, 6);
                        }
                        if ((i8 & 256) != 0) {
                            jA = a.f12575a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            jA = j6;
                        }
                        if ((i8 & 512) != 0) {
                            jB = a.f12575a.b(composerD, 6);
                            i9 = (-1879048193) & i9;
                        } else {
                            jB = j7;
                        }
                        if ((i8 & 1024) != 0) {
                            jE = a.f12575a.e(composerD, 6);
                            i20 &= -15;
                        } else {
                            jE = j8;
                        }
                        if ((i8 & 2048) != 0) {
                            jD = a.f12575a.d(composerD, 6);
                            i20 &= -113;
                        } else {
                            jD = j10;
                        }
                        if (i21 != 0) {
                            f8 = a.f12575a.f();
                        } else {
                            f8 = f6;
                        }
                        if (i24 != 0) {
                            jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            jVar3 = jVar;
                        }
                        function15 = function8;
                        function16 = function9;
                        x1Var3 = x1VarC;
                        modifier4 = modifier2;
                        i25 = 94478519;
                        int i3111111111116 = i9;
                        function17 = function7;
                        function18 = function14;
                        j15 = jA;
                        j16 = jE;
                        long j11111111111112 = jD;
                        i26 = i3111111111116;
                        i27 = i20;
                        j17 = jB;
                        j18 = j11111111111112;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            function14 = null;
                        } else {
                            function14 = function3;
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        }
                        if (i18 != 0) {
                            function9 = null;
                        }
                        if ((i8 & 128) != 0) {
                            i9 &= -29360129;
                            x1VarC = a.f12575a.c(composerD, 6);
                        }
                        if ((i8 & 256) != 0) {
                            jA = a.f12575a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            jA = j6;
                        }
                        if ((i8 & 512) != 0) {
                            jB = a.f12575a.b(composerD, 6);
                            i9 = (-1879048193) & i9;
                        } else {
                            jB = j7;
                        }
                        if ((i8 & 1024) != 0) {
                            jE = a.f12575a.e(composerD, 6);
                            i20 &= -15;
                        } else {
                            jE = j8;
                        }
                        if ((i8 & 2048) != 0) {
                            jD = a.f12575a.d(composerD, 6);
                            i20 &= -113;
                        } else {
                            jD = j10;
                        }
                        if (i21 != 0) {
                            f8 = a.f12575a.f();
                        } else {
                            f8 = f6;
                        }
                        if (i24 != 0) {
                            jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            jVar3 = jVar;
                        }
                        function15 = function8;
                        function16 = function9;
                        x1Var3 = x1VarC;
                        modifier4 = modifier2;
                        i25 = 94478519;
                        int i3111111111117 = i9;
                        function17 = function7;
                        function18 = function14;
                        j15 = jA;
                        j16 = jE;
                        long j11111111111113 = jD;
                        i26 = i3111111111117;
                        i27 = i20;
                        j17 = jB;
                        j18 = j11111111111113;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                    }
                    composer2 = composerD;
                    C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                    function10 = function18;
                    function11 = function17;
                    function12 = function15;
                    function13 = function16;
                    x1Var2 = x1Var3;
                    j13 = j15;
                    j14 = j17;
                    j11 = j16;
                    j12 = j18;
                    f7 = f8;
                    jVar2 = jVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    function10 = function3;
                    f7 = f6;
                    jVar2 = jVar;
                    x1Var2 = x1VarC;
                    modifier3 = modifier2;
                    j11 = j8;
                    j12 = j10;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    j13 = j6;
                    j14 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.j
                        public final Object invoke(Object obj, Object obj2) {
                            return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i20 |= 384;
            i23 = i8 & 8192;
            if (i23 != 0) {
                i24 = i23;
                if ((i7 & 3072) == 0) {
                    i20 |= composerD.changed(jVar) ? 2048 : 1024;
                }
                if ((i9 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            function14 = null;
                        } else {
                            function14 = function3;
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        }
                        if (i18 != 0) {
                            function9 = null;
                        }
                        if ((i8 & 128) != 0) {
                            i9 &= -29360129;
                            x1VarC = a.f12575a.c(composerD, 6);
                        }
                        if ((i8 & 256) != 0) {
                            jA = a.f12575a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            jA = j6;
                        }
                        if ((i8 & 512) != 0) {
                            jB = a.f12575a.b(composerD, 6);
                            i9 = (-1879048193) & i9;
                        } else {
                            jB = j7;
                        }
                        if ((i8 & 1024) != 0) {
                            jE = a.f12575a.e(composerD, 6);
                            i20 &= -15;
                        } else {
                            jE = j8;
                        }
                        if ((i8 & 2048) != 0) {
                            jD = a.f12575a.d(composerD, 6);
                            i20 &= -113;
                        } else {
                            jD = j10;
                        }
                        if (i21 != 0) {
                            f8 = a.f12575a.f();
                        } else {
                            f8 = f6;
                        }
                        if (i24 != 0) {
                            jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            jVar3 = jVar;
                        }
                        function15 = function8;
                        function16 = function9;
                        x1Var3 = x1VarC;
                        modifier4 = modifier2;
                        i25 = 94478519;
                        int i3111111111118 = i9;
                        function17 = function7;
                        function18 = function14;
                        j15 = jA;
                        j16 = jE;
                        long j11111111111114 = jD;
                        i26 = i3111111111118;
                        i27 = i20;
                        j17 = jB;
                        j18 = j11111111111114;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            function14 = null;
                        } else {
                            function14 = function3;
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        }
                        if (i18 != 0) {
                            function9 = null;
                        }
                        if ((i8 & 128) != 0) {
                            i9 &= -29360129;
                            x1VarC = a.f12575a.c(composerD, 6);
                        }
                        if ((i8 & 256) != 0) {
                            jA = a.f12575a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            jA = j6;
                        }
                        if ((i8 & 512) != 0) {
                            jB = a.f12575a.b(composerD, 6);
                            i9 = (-1879048193) & i9;
                        } else {
                            jB = j7;
                        }
                        if ((i8 & 1024) != 0) {
                            jE = a.f12575a.e(composerD, 6);
                            i20 &= -15;
                        } else {
                            jE = j8;
                        }
                        if ((i8 & 2048) != 0) {
                            jD = a.f12575a.d(composerD, 6);
                            i20 &= -113;
                        } else {
                            jD = j10;
                        }
                        if (i21 != 0) {
                            f8 = a.f12575a.f();
                        } else {
                            f8 = f6;
                        }
                        if (i24 != 0) {
                            jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            jVar3 = jVar;
                        }
                        function15 = function8;
                        function16 = function9;
                        x1Var3 = x1VarC;
                        modifier4 = modifier2;
                        i25 = 94478519;
                        int i3111111111119 = i9;
                        function17 = function7;
                        function18 = function14;
                        j15 = jA;
                        j16 = jE;
                        long j11111111111115 = jD;
                        i26 = i3111111111119;
                        i27 = i20;
                        j17 = jB;
                        j18 = j11111111111115;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                    }
                    composer2 = composerD;
                    C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                    function10 = function18;
                    function11 = function17;
                    function12 = function15;
                    function13 = function16;
                    x1Var2 = x1Var3;
                    j13 = j15;
                    j14 = j17;
                    j11 = j16;
                    j12 = j18;
                    f7 = f8;
                    jVar2 = jVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    function10 = function3;
                    f7 = f6;
                    jVar2 = jVar;
                    x1Var2 = x1VarC;
                    modifier3 = modifier2;
                    j11 = j8;
                    j12 = j10;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    j13 = j6;
                    j14 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.j
                        public final Object invoke(Object obj, Object obj2) {
                            return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i20 |= 3072;
            i24 = i23;
            if ((i9 & 306783379) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (composerD.g(z6, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        function14 = null;
                    } else {
                        function14 = function3;
                    }
                    if (i14 != 0) {
                        function7 = null;
                    }
                    if (i16 != 0) {
                        function8 = null;
                    }
                    if (i18 != 0) {
                        function9 = null;
                    }
                    if ((i8 & 128) != 0) {
                        i9 &= -29360129;
                        x1VarC = a.f12575a.c(composerD, 6);
                    }
                    if ((i8 & 256) != 0) {
                        jA = a.f12575a.a(composerD, 6);
                        i9 &= -234881025;
                    } else {
                        jA = j6;
                    }
                    if ((i8 & 512) != 0) {
                        jB = a.f12575a.b(composerD, 6);
                        i9 = (-1879048193) & i9;
                    } else {
                        jB = j7;
                    }
                    if ((i8 & 1024) != 0) {
                        jE = a.f12575a.e(composerD, 6);
                        i20 &= -15;
                    } else {
                        jE = j8;
                    }
                    if ((i8 & 2048) != 0) {
                        jD = a.f12575a.d(composerD, 6);
                        i20 &= -113;
                    } else {
                        jD = j10;
                    }
                    if (i21 != 0) {
                        f8 = a.f12575a.f();
                    } else {
                        f8 = f6;
                    }
                    if (i24 != 0) {
                        jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        jVar3 = jVar;
                    }
                    function15 = function8;
                    function16 = function9;
                    x1Var3 = x1VarC;
                    modifier4 = modifier2;
                    i25 = 94478519;
                    int i31111111111110 = i9;
                    function17 = function7;
                    function18 = function14;
                    j15 = jA;
                    j16 = jE;
                    long j11111111111116 = jD;
                    i26 = i31111111111110;
                    i27 = i20;
                    j17 = jB;
                    j18 = j11111111111116;
                } else {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        function14 = null;
                    } else {
                        function14 = function3;
                    }
                    if (i14 != 0) {
                        function7 = null;
                    }
                    if (i16 != 0) {
                        function8 = null;
                    }
                    if (i18 != 0) {
                        function9 = null;
                    }
                    if ((i8 & 128) != 0) {
                        i9 &= -29360129;
                        x1VarC = a.f12575a.c(composerD, 6);
                    }
                    if ((i8 & 256) != 0) {
                        jA = a.f12575a.a(composerD, 6);
                        i9 &= -234881025;
                    } else {
                        jA = j6;
                    }
                    if ((i8 & 512) != 0) {
                        jB = a.f12575a.b(composerD, 6);
                        i9 = (-1879048193) & i9;
                    } else {
                        jB = j7;
                    }
                    if ((i8 & 1024) != 0) {
                        jE = a.f12575a.e(composerD, 6);
                        i20 &= -15;
                    } else {
                        jE = j8;
                    }
                    if ((i8 & 2048) != 0) {
                        jD = a.f12575a.d(composerD, 6);
                        i20 &= -113;
                    } else {
                        jD = j10;
                    }
                    if (i21 != 0) {
                        f8 = a.f12575a.f();
                    } else {
                        f8 = f6;
                    }
                    if (i24 != 0) {
                        jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        jVar3 = jVar;
                    }
                    function15 = function8;
                    function16 = function9;
                    x1Var3 = x1VarC;
                    modifier4 = modifier2;
                    i25 = 94478519;
                    int i31111111111111 = i9;
                    function17 = function7;
                    function18 = function14;
                    j15 = jA;
                    j16 = jE;
                    long j11111111111117 = jD;
                    i26 = i31111111111111;
                    i27 = i20;
                    j17 = jB;
                    j18 = j11111111111117;
                }
                composerD.J();
                if (d.P()) {
                    d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                }
                composer2 = composerD;
                C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier4;
                function10 = function18;
                function11 = function17;
                function12 = function15;
                function13 = function16;
                x1Var2 = x1Var3;
                j13 = j15;
                j14 = j17;
                j11 = j16;
                j12 = j18;
                f7 = f8;
                jVar2 = jVar3;
            } else {
                composer2 = composerD;
                composer2.r();
                function10 = function3;
                f7 = f6;
                jVar2 = jVar;
                x1Var2 = x1VarC;
                modifier3 = modifier2;
                j11 = j8;
                j12 = j10;
                function11 = function7;
                function12 = function8;
                function13 = function9;
                j13 = j6;
                j14 = j7;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.j
                    public final Object invoke(Object obj, Object obj2) {
                        return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 24576;
        function7 = function4;
        i16 = i8 & 32;
        if (i16 != 0) {
            i9 |= 196608;
            function8 = function5;
        } else {
            function8 = function5;
            if ((i6 & 196608) == 0) {
                if (composerD.R(function8)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i9 |= i17;
            }
        }
        i18 = i8 & 64;
        if (i18 != 0) {
            i9 |= 1572864;
            function9 = function6;
        } else {
            function9 = function6;
            if ((i6 & 1572864) == 0) {
                if (composerD.R(function9)) {
                    i19 = 1048576;
                } else {
                    i19 = 524288;
                }
                i9 |= i19;
            }
        }
        if ((i6 & 12582912) == 0) {
            if ((i8 & 128) == 0) {
                x1VarC = x1Var;
                if (composerD.changed(x1VarC)) {
                }
                i9 |= i32;
            } else {
                x1VarC = x1Var;
            }
            i9 |= i32;
        } else {
            x1VarC = x1Var;
        }
        if ((i6 & 100663296) != 0) {
            if ((i8 & 256) == 0) {
                i31 = 33554432;
            } else {
                i31 = 33554432;
            }
            i9 |= i31;
        }
        if ((805306368 & i6) != 0) {
            if ((i8 & 512) == 0) {
                i30 = 268435456;
            } else {
                i30 = 268435456;
            }
            i9 |= i30;
        }
        if ((i7 & 6) == 0) {
            if ((i8 & 1024) == 0) {
                i29 = 2;
            } else {
                i29 = 2;
            }
            i20 = i7 | i29;
        } else {
            i20 = i7;
        }
        if ((i7 & 48) == 0) {
            j10 = j9;
            if ((i8 & 2048) == 0) {
                i28 = 16;
            } else {
                i28 = 16;
            }
            i20 |= i28;
        } else {
            j10 = j9;
        }
        i21 = i8 & 4096;
        if (i21 != 0) {
            if ((i7 & 384) == 0) {
                if (composerD.x(f6)) {
                    i22 = 256;
                } else {
                    i22 = 128;
                }
                i20 |= i22;
            }
            i23 = i8 & 8192;
            if (i23 != 0) {
                i24 = i23;
                if ((i7 & 3072) == 0) {
                    i20 |= composerD.changed(jVar) ? 2048 : 1024;
                }
                if ((i9 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            function14 = null;
                        } else {
                            function14 = function3;
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        }
                        if (i18 != 0) {
                            function9 = null;
                        }
                        if ((i8 & 128) != 0) {
                            i9 &= -29360129;
                            x1VarC = a.f12575a.c(composerD, 6);
                        }
                        if ((i8 & 256) != 0) {
                            jA = a.f12575a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            jA = j6;
                        }
                        if ((i8 & 512) != 0) {
                            jB = a.f12575a.b(composerD, 6);
                            i9 = (-1879048193) & i9;
                        } else {
                            jB = j7;
                        }
                        if ((i8 & 1024) != 0) {
                            jE = a.f12575a.e(composerD, 6);
                            i20 &= -15;
                        } else {
                            jE = j8;
                        }
                        if ((i8 & 2048) != 0) {
                            jD = a.f12575a.d(composerD, 6);
                            i20 &= -113;
                        } else {
                            jD = j10;
                        }
                        if (i21 != 0) {
                            f8 = a.f12575a.f();
                        } else {
                            f8 = f6;
                        }
                        if (i24 != 0) {
                            jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            jVar3 = jVar;
                        }
                        function15 = function8;
                        function16 = function9;
                        x1Var3 = x1VarC;
                        modifier4 = modifier2;
                        i25 = 94478519;
                        int i31111111111112 = i9;
                        function17 = function7;
                        function18 = function14;
                        j15 = jA;
                        j16 = jE;
                        long j11111111111118 = jD;
                        i26 = i31111111111112;
                        i27 = i20;
                        j17 = jB;
                        j18 = j11111111111118;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            function14 = null;
                        } else {
                            function14 = function3;
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        }
                        if (i18 != 0) {
                            function9 = null;
                        }
                        if ((i8 & 128) != 0) {
                            i9 &= -29360129;
                            x1VarC = a.f12575a.c(composerD, 6);
                        }
                        if ((i8 & 256) != 0) {
                            jA = a.f12575a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            jA = j6;
                        }
                        if ((i8 & 512) != 0) {
                            jB = a.f12575a.b(composerD, 6);
                            i9 = (-1879048193) & i9;
                        } else {
                            jB = j7;
                        }
                        if ((i8 & 1024) != 0) {
                            jE = a.f12575a.e(composerD, 6);
                            i20 &= -15;
                        } else {
                            jE = j8;
                        }
                        if ((i8 & 2048) != 0) {
                            jD = a.f12575a.d(composerD, 6);
                            i20 &= -113;
                        } else {
                            jD = j10;
                        }
                        if (i21 != 0) {
                            f8 = a.f12575a.f();
                        } else {
                            f8 = f6;
                        }
                        if (i24 != 0) {
                            jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            jVar3 = jVar;
                        }
                        function15 = function8;
                        function16 = function9;
                        x1Var3 = x1VarC;
                        modifier4 = modifier2;
                        i25 = 94478519;
                        int i31111111111113 = i9;
                        function17 = function7;
                        function18 = function14;
                        j15 = jA;
                        j16 = jE;
                        long j11111111111119 = jD;
                        i26 = i31111111111113;
                        i27 = i20;
                        j17 = jB;
                        j18 = j11111111111119;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                    }
                    composer2 = composerD;
                    C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                    function10 = function18;
                    function11 = function17;
                    function12 = function15;
                    function13 = function16;
                    x1Var2 = x1Var3;
                    j13 = j15;
                    j14 = j17;
                    j11 = j16;
                    j12 = j18;
                    f7 = f8;
                    jVar2 = jVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    function10 = function3;
                    f7 = f6;
                    jVar2 = jVar;
                    x1Var2 = x1VarC;
                    modifier3 = modifier2;
                    j11 = j8;
                    j12 = j10;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    j13 = j6;
                    j14 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.j
                        public final Object invoke(Object obj, Object obj2) {
                            return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i20 |= 3072;
            i24 = i23;
            if ((i9 & 306783379) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (composerD.g(z6, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        function14 = null;
                    } else {
                        function14 = function3;
                    }
                    if (i14 != 0) {
                        function7 = null;
                    }
                    if (i16 != 0) {
                        function8 = null;
                    }
                    if (i18 != 0) {
                        function9 = null;
                    }
                    if ((i8 & 128) != 0) {
                        i9 &= -29360129;
                        x1VarC = a.f12575a.c(composerD, 6);
                    }
                    if ((i8 & 256) != 0) {
                        jA = a.f12575a.a(composerD, 6);
                        i9 &= -234881025;
                    } else {
                        jA = j6;
                    }
                    if ((i8 & 512) != 0) {
                        jB = a.f12575a.b(composerD, 6);
                        i9 = (-1879048193) & i9;
                    } else {
                        jB = j7;
                    }
                    if ((i8 & 1024) != 0) {
                        jE = a.f12575a.e(composerD, 6);
                        i20 &= -15;
                    } else {
                        jE = j8;
                    }
                    if ((i8 & 2048) != 0) {
                        jD = a.f12575a.d(composerD, 6);
                        i20 &= -113;
                    } else {
                        jD = j10;
                    }
                    if (i21 != 0) {
                        f8 = a.f12575a.f();
                    } else {
                        f8 = f6;
                    }
                    if (i24 != 0) {
                        jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        jVar3 = jVar;
                    }
                    function15 = function8;
                    function16 = function9;
                    x1Var3 = x1VarC;
                    modifier4 = modifier2;
                    i25 = 94478519;
                    int i31111111111114 = i9;
                    function17 = function7;
                    function18 = function14;
                    j15 = jA;
                    j16 = jE;
                    long j111111111111110 = jD;
                    i26 = i31111111111114;
                    i27 = i20;
                    j17 = jB;
                    j18 = j111111111111110;
                } else {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        function14 = null;
                    } else {
                        function14 = function3;
                    }
                    if (i14 != 0) {
                        function7 = null;
                    }
                    if (i16 != 0) {
                        function8 = null;
                    }
                    if (i18 != 0) {
                        function9 = null;
                    }
                    if ((i8 & 128) != 0) {
                        i9 &= -29360129;
                        x1VarC = a.f12575a.c(composerD, 6);
                    }
                    if ((i8 & 256) != 0) {
                        jA = a.f12575a.a(composerD, 6);
                        i9 &= -234881025;
                    } else {
                        jA = j6;
                    }
                    if ((i8 & 512) != 0) {
                        jB = a.f12575a.b(composerD, 6);
                        i9 = (-1879048193) & i9;
                    } else {
                        jB = j7;
                    }
                    if ((i8 & 1024) != 0) {
                        jE = a.f12575a.e(composerD, 6);
                        i20 &= -15;
                    } else {
                        jE = j8;
                    }
                    if ((i8 & 2048) != 0) {
                        jD = a.f12575a.d(composerD, 6);
                        i20 &= -113;
                    } else {
                        jD = j10;
                    }
                    if (i21 != 0) {
                        f8 = a.f12575a.f();
                    } else {
                        f8 = f6;
                    }
                    if (i24 != 0) {
                        jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        jVar3 = jVar;
                    }
                    function15 = function8;
                    function16 = function9;
                    x1Var3 = x1VarC;
                    modifier4 = modifier2;
                    i25 = 94478519;
                    int i31111111111115 = i9;
                    function17 = function7;
                    function18 = function14;
                    j15 = jA;
                    j16 = jE;
                    long j111111111111111 = jD;
                    i26 = i31111111111115;
                    i27 = i20;
                    j17 = jB;
                    j18 = j111111111111111;
                }
                composerD.J();
                if (d.P()) {
                    d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                }
                composer2 = composerD;
                C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier4;
                function10 = function18;
                function11 = function17;
                function12 = function15;
                function13 = function16;
                x1Var2 = x1Var3;
                j13 = j15;
                j14 = j17;
                j11 = j16;
                j12 = j18;
                f7 = f8;
                jVar2 = jVar3;
            } else {
                composer2 = composerD;
                composer2.r();
                function10 = function3;
                f7 = f6;
                jVar2 = jVar;
                x1Var2 = x1VarC;
                modifier3 = modifier2;
                j11 = j8;
                j12 = j10;
                function11 = function7;
                function12 = function8;
                function13 = function9;
                j13 = j6;
                j14 = j7;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.j
                    public final Object invoke(Object obj, Object obj2) {
                        return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i20 |= 384;
        i23 = i8 & 8192;
        if (i23 != 0) {
            i24 = i23;
            if ((i7 & 3072) == 0) {
                i20 |= composerD.changed(jVar) ? 2048 : 1024;
            }
            if ((i9 & 306783379) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (composerD.g(z6, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        function14 = null;
                    } else {
                        function14 = function3;
                    }
                    if (i14 != 0) {
                        function7 = null;
                    }
                    if (i16 != 0) {
                        function8 = null;
                    }
                    if (i18 != 0) {
                        function9 = null;
                    }
                    if ((i8 & 128) != 0) {
                        i9 &= -29360129;
                        x1VarC = a.f12575a.c(composerD, 6);
                    }
                    if ((i8 & 256) != 0) {
                        jA = a.f12575a.a(composerD, 6);
                        i9 &= -234881025;
                    } else {
                        jA = j6;
                    }
                    if ((i8 & 512) != 0) {
                        jB = a.f12575a.b(composerD, 6);
                        i9 = (-1879048193) & i9;
                    } else {
                        jB = j7;
                    }
                    if ((i8 & 1024) != 0) {
                        jE = a.f12575a.e(composerD, 6);
                        i20 &= -15;
                    } else {
                        jE = j8;
                    }
                    if ((i8 & 2048) != 0) {
                        jD = a.f12575a.d(composerD, 6);
                        i20 &= -113;
                    } else {
                        jD = j10;
                    }
                    if (i21 != 0) {
                        f8 = a.f12575a.f();
                    } else {
                        f8 = f6;
                    }
                    if (i24 != 0) {
                        jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        jVar3 = jVar;
                    }
                    function15 = function8;
                    function16 = function9;
                    x1Var3 = x1VarC;
                    modifier4 = modifier2;
                    i25 = 94478519;
                    int i31111111111116 = i9;
                    function17 = function7;
                    function18 = function14;
                    j15 = jA;
                    j16 = jE;
                    long j111111111111112 = jD;
                    i26 = i31111111111116;
                    i27 = i20;
                    j17 = jB;
                    j18 = j111111111111112;
                } else {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        function14 = null;
                    } else {
                        function14 = function3;
                    }
                    if (i14 != 0) {
                        function7 = null;
                    }
                    if (i16 != 0) {
                        function8 = null;
                    }
                    if (i18 != 0) {
                        function9 = null;
                    }
                    if ((i8 & 128) != 0) {
                        i9 &= -29360129;
                        x1VarC = a.f12575a.c(composerD, 6);
                    }
                    if ((i8 & 256) != 0) {
                        jA = a.f12575a.a(composerD, 6);
                        i9 &= -234881025;
                    } else {
                        jA = j6;
                    }
                    if ((i8 & 512) != 0) {
                        jB = a.f12575a.b(composerD, 6);
                        i9 = (-1879048193) & i9;
                    } else {
                        jB = j7;
                    }
                    if ((i8 & 1024) != 0) {
                        jE = a.f12575a.e(composerD, 6);
                        i20 &= -15;
                    } else {
                        jE = j8;
                    }
                    if ((i8 & 2048) != 0) {
                        jD = a.f12575a.d(composerD, 6);
                        i20 &= -113;
                    } else {
                        jD = j10;
                    }
                    if (i21 != 0) {
                        f8 = a.f12575a.f();
                    } else {
                        f8 = f6;
                    }
                    if (i24 != 0) {
                        jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        jVar3 = jVar;
                    }
                    function15 = function8;
                    function16 = function9;
                    x1Var3 = x1VarC;
                    modifier4 = modifier2;
                    i25 = 94478519;
                    int i31111111111117 = i9;
                    function17 = function7;
                    function18 = function14;
                    j15 = jA;
                    j16 = jE;
                    long j111111111111113 = jD;
                    i26 = i31111111111117;
                    i27 = i20;
                    j17 = jB;
                    j18 = j111111111111113;
                }
                composerD.J();
                if (d.P()) {
                    d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
                }
                composer2 = composerD;
                C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier4;
                function10 = function18;
                function11 = function17;
                function12 = function15;
                function13 = function16;
                x1Var2 = x1Var3;
                j13 = j15;
                j14 = j17;
                j11 = j16;
                j12 = j18;
                f7 = f8;
                jVar2 = jVar3;
            } else {
                composer2 = composerD;
                composer2.r();
                function10 = function3;
                f7 = f6;
                jVar2 = jVar;
                x1Var2 = x1VarC;
                modifier3 = modifier2;
                j11 = j8;
                j12 = j10;
                function11 = function7;
                function12 = function8;
                function13 = function9;
                j13 = j6;
                j14 = j7;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.j
                    public final Object invoke(Object obj, Object obj2) {
                        return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i20 |= 3072;
        i24 = i23;
        if ((i9 & 306783379) == 306783378) {
            z6 = true;
        } else {
            z6 = true;
        }
        if (composerD.g(z6, i9 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i10 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i12 != 0) {
                    function14 = null;
                } else {
                    function14 = function3;
                }
                if (i14 != 0) {
                    function7 = null;
                }
                if (i16 != 0) {
                    function8 = null;
                }
                if (i18 != 0) {
                    function9 = null;
                }
                if ((i8 & 128) != 0) {
                    i9 &= -29360129;
                    x1VarC = a.f12575a.c(composerD, 6);
                }
                if ((i8 & 256) != 0) {
                    jA = a.f12575a.a(composerD, 6);
                    i9 &= -234881025;
                } else {
                    jA = j6;
                }
                if ((i8 & 512) != 0) {
                    jB = a.f12575a.b(composerD, 6);
                    i9 = (-1879048193) & i9;
                } else {
                    jB = j7;
                }
                if ((i8 & 1024) != 0) {
                    jE = a.f12575a.e(composerD, 6);
                    i20 &= -15;
                } else {
                    jE = j8;
                }
                if ((i8 & 2048) != 0) {
                    jD = a.f12575a.d(composerD, 6);
                    i20 &= -113;
                } else {
                    jD = j10;
                }
                if (i21 != 0) {
                    f8 = a.f12575a.f();
                } else {
                    f8 = f6;
                }
                if (i24 != 0) {
                    jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                } else {
                    jVar3 = jVar;
                }
                function15 = function8;
                function16 = function9;
                x1Var3 = x1VarC;
                modifier4 = modifier2;
                i25 = 94478519;
                int i31111111111118 = i9;
                function17 = function7;
                function18 = function14;
                j15 = jA;
                j16 = jE;
                long j111111111111114 = jD;
                i26 = i31111111111118;
                i27 = i20;
                j17 = jB;
                j18 = j111111111111114;
            } else {
                if (i10 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i12 != 0) {
                    function14 = null;
                } else {
                    function14 = function3;
                }
                if (i14 != 0) {
                    function7 = null;
                }
                if (i16 != 0) {
                    function8 = null;
                }
                if (i18 != 0) {
                    function9 = null;
                }
                if ((i8 & 128) != 0) {
                    i9 &= -29360129;
                    x1VarC = a.f12575a.c(composerD, 6);
                }
                if ((i8 & 256) != 0) {
                    jA = a.f12575a.a(composerD, 6);
                    i9 &= -234881025;
                } else {
                    jA = j6;
                }
                if ((i8 & 512) != 0) {
                    jB = a.f12575a.b(composerD, 6);
                    i9 = (-1879048193) & i9;
                } else {
                    jB = j7;
                }
                if ((i8 & 1024) != 0) {
                    jE = a.f12575a.e(composerD, 6);
                    i20 &= -15;
                } else {
                    jE = j8;
                }
                if ((i8 & 2048) != 0) {
                    jD = a.f12575a.d(composerD, 6);
                    i20 &= -113;
                } else {
                    jD = j10;
                }
                if (i21 != 0) {
                    f8 = a.f12575a.f();
                } else {
                    f8 = f6;
                }
                if (i24 != 0) {
                    jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                } else {
                    jVar3 = jVar;
                }
                function15 = function8;
                function16 = function9;
                x1Var3 = x1VarC;
                modifier4 = modifier2;
                i25 = 94478519;
                int i31111111111119 = i9;
                function17 = function7;
                function18 = function14;
                j15 = jA;
                j16 = jE;
                long j111111111111115 = jD;
                i26 = i31111111111119;
                i27 = i20;
                j17 = jB;
                j18 = j111111111111115;
            }
            composerD.J();
            if (d.P()) {
                d.Y(i25, i26, i27, "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)");
            }
            composer2 = composerD;
            C0335g.j(function0, function2, modifier4, function18, function17, function15, function16, x1Var3, j15, j17, j16, j18, f8, jVar3, composer2, i26 & 2147483646, i27 & 8190);
            if (d.P()) {
                d.X();
            }
            modifier3 = modifier4;
            function10 = function18;
            function11 = function17;
            function12 = function15;
            function13 = function16;
            x1Var2 = x1Var3;
            j13 = j15;
            j14 = j17;
            j11 = j16;
            j12 = j18;
            f7 = f8;
            jVar2 = jVar3;
        } else {
            composer2 = composerD;
            composer2.r();
            function10 = function3;
            f7 = f6;
            jVar2 = jVar;
            x1Var2 = x1VarC;
            modifier3 = modifier2;
            j11 = j8;
            j12 = j10;
            function11 = function7;
            function12 = function8;
            function13 = function9;
            j13 = j6;
            j14 = j7;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.j
                public final Object invoke(Object obj, Object obj2) {
                    return C0337k.c(function0, function2, modifier3, function10, function11, function12, function13, x1Var2, j13, j14, j11, j12, f7, jVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(Function0 function0, Function2 function2, Modifier modifier, Function2 function3, Function2 function4, Function2 function5, Function2 function6, x1 x1Var, long j6, long j7, long j8, long j9, float f6, j jVar, int i6, int i7, int i8, Composer composer, int i9) {
        b(function0, function2, modifier, function3, function4, function5, function6, x1Var, j6, j7, j8, j9, f6, jVar, composer, k2.a(i6 | 1), k2.a(i7), i8);
        return Unit.INSTANCE;
    }
}
