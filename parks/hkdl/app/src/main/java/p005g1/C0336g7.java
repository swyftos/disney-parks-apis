package p005g1;

import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import c2.e;
import com.baidu.location.LocationConst;
import e0.l;
import e0.m;
import h1.y0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p004d3.j;
import p008k1.b0;
import p008k1.c0;
import p008k1.d3;
import p008k1.g;
import p008k1.h2;
import p008k1.k2;
import p008k1.q3;
import u2.d0;

/* JADX INFO: renamed from: g1.g7, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a_\u0010\u000e\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aU\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0003¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/Modifier;", "modifier", "", "enabled", "Lg1/c7;", "colors", "Le0/m;", "interactionSource", "Landroidx/compose/ui/graphics/x1;", "shape", "content", "c", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLg1/c7;Le0/m;Landroidx/compose/ui/graphics/x1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "e", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/graphics/x1;Lg1/c7;Le0/m;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIconButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IconButton.kt\nandroidx/compose/material3/IconButtonKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,935:1\n1282#2,6:936\n1282#2,6:982\n1282#2,6:1028\n1282#2,6:1034\n1282#2,6:1040\n1282#2,6:1046\n1282#2,6:1052\n70#3:942\n68#3,8:943\n77#3:981\n70#3:988\n68#3,8:989\n77#3:1027\n79#4,6:951\n86#4,3:966\n89#4,2:975\n93#4:980\n79#4,6:997\n86#4,3:1012\n89#4,2:1021\n93#4:1026\n347#5,9:957\n356#5,3:977\n347#5,9:1003\n356#5,3:1023\n4206#6,6:969\n4206#6,6:1015\n*S KotlinDebug\n*F\n+ 1 IconButton.kt\nandroidx/compose/material3/IconButtonKt\n*L\n174#1:936,6\n323#1:982,6\n442#1:1028,6\n558#1:1034,6\n678#1:1040,6\n701#1:1046,6\n733#1:1052,6\n175#1:942\n175#1:943,8\n175#1:981\n324#1:988\n324#1:989,8\n324#1:1027\n175#1:951,6\n175#1:966,3\n175#1:975,2\n175#1:980\n324#1:997,6\n324#1:1012,3\n324#1:1021,2\n324#1:1026\n175#1:957,9\n175#1:977,3\n324#1:1003,9\n324#1:1023,3\n175#1:969,6\n324#1:1015,6\n*E\n"})
public final class C0336g7 {
    /* JADX WARN: Code duplicated, block: B:101:0x010d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0114  */
    /* JADX WARN: Code duplicated, block: B:106:0x011f  */
    /* JADX WARN: Code duplicated, block: B:109:0x0125  */
    /* JADX WARN: Code duplicated, block: B:110:0x012f  */
    /* JADX WARN: Code duplicated, block: B:113:0x013a  */
    /* JADX WARN: Code duplicated, block: B:116:0x016a  */
    /* JADX WARN: Code duplicated, block: B:119:0x0173  */
    /* JADX WARN: Code duplicated, block: B:122:0x0183  */
    /* JADX WARN: Code duplicated, block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:28:0x004a  */
    /* JADX WARN: Code duplicated, block: B:30:0x004e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:39:0x0064  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0084  */
    /* JADX WARN: Code duplicated, block: B:54:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x008f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0097  */
    /* JADX WARN: Code duplicated, block: B:61:0x009b  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00be  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:86:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:97:0x0105 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x0107  */
    /* JADX WARN: Code duplicated, block: B:99:0x010a  */
    public static final void c(final Function0<Unit> function0, Modifier modifier, boolean z6, c7 c7Var, m mVar, x1 x1Var, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i6, final int i7) {
        Function0<Unit> function1;
        int i8;
        Modifier modifier2;
        int i9;
        boolean z7;
        int i10;
        c7 c7VarC;
        int i11;
        m mVar2;
        int i12;
        x1 x1VarB;
        Function2<? super Composer, ? super Integer, Unit> function3;
        int i13;
        boolean z8;
        Composer composer2;
        final Modifier modifier3;
        final boolean z9;
        final c7 c7Var2;
        final m mVar3;
        final x1 x1Var2;
        d3 d3VarF;
        Modifier modifier4;
        Modifier modifier5;
        Composer composerD = composer.D(1413012038);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
            function1 = function0;
        } else {
            function1 = function0;
            if ((i6 & 6) == 0) {
                i8 = (composerD.R(function1) ? 4 : 2) | i6;
            } else {
                i8 = i6;
            }
        }
        int i14 = i7 & 2;
        if (i14 == 0) {
            if ((i6 & 48) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    z7 = z6;
                    if (composerD.w(z7)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                if ((i6 & 3072) == 0) {
                    if ((i7 & 8) == 0) {
                        c7VarC = c7Var;
                        int i15 = composerD.changed(c7VarC) ? 2048 : 1024;
                        i8 |= i15;
                    } else {
                        c7VarC = c7Var;
                    }
                    i8 |= i15;
                } else {
                    c7VarC = c7Var;
                }
                i11 = i7 & 16;
                if (i11 != 0) {
                    if ((i6 & 24576) == 0) {
                        mVar2 = mVar;
                        if (composerD.changed(mVar2)) {
                            i12 = 16384;
                        } else {
                            i12 = 8192;
                        }
                        i8 |= i12;
                    }
                    if ((196608 & i6) == 0) {
                        if ((i7 & 32) == 0) {
                            x1VarB = x1Var;
                            int i16 = composerD.changed(x1VarB) ? 131072 : 65536;
                            i8 |= i16;
                        } else {
                            x1VarB = x1Var;
                        }
                        i8 |= i16;
                    } else {
                        x1VarB = x1Var;
                    }
                    if ((i7 & 64) != 0) {
                        i8 |= 1572864;
                        function3 = function2;
                    } else {
                        function3 = function2;
                        if ((i6 & 1572864) == 0) {
                            if (composerD.R(function3)) {
                                i13 = 1048576;
                            } else {
                                i13 = 524288;
                            }
                            i8 |= i13;
                        }
                    }
                    if ((599187 & i8) != 599186) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i8 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0 || composerD.s()) {
                            if (i14 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 8) != 0) {
                                i8 &= -7169;
                                c7VarC = d7.f12962a.c(composerD, 6);
                            }
                            if (i11 != 0) {
                                mVar2 = null;
                            }
                            if ((i7 & 32) != 0) {
                                i8 &= -458753;
                                modifier5 = modifier4;
                                x1VarB = d7.f12962a.b(composerD, 6);
                            } else {
                                modifier5 = modifier4;
                            }
                        } else {
                            composerD.r();
                            if ((i7 & 8) != 0) {
                                i8 &= -7169;
                            }
                            if ((i7 & 32) != 0) {
                                i8 &= -458753;
                            }
                            modifier5 = modifier2;
                        }
                        c7 c7Var3 = c7VarC;
                        m mVar4 = mVar2;
                        boolean z10 = z7;
                        composerD.J();
                        if (d.P()) {
                            d.Y(1413012038, i8, -1, "androidx.compose.material3.IconButton (IconButton.kt:151)");
                        }
                        int i17 = i8 << 3;
                        composer2 = composerD;
                        e(modifier5, function1, z10, x1VarB, c7Var3, mVar4, function3, composer2, ((i8 >> 3) & 14) | (i17 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i8 & 896) | ((i8 >> 6) & 7168) | (57344 & i17) | (i17 & 458752) | (i8 & 3670016));
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier5;
                        z9 = z10;
                        c7Var2 = c7Var3;
                        mVar3 = mVar4;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        modifier3 = modifier2;
                        z9 = z7;
                        c7Var2 = c7VarC;
                        mVar3 = mVar2;
                    }
                    x1Var2 = x1VarB;
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.e7
                            public final Object invoke(Object obj, Object obj2) {
                                return C0336g7.d(function0, modifier3, z9, c7Var2, mVar3, x1Var2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 24576;
                mVar2 = mVar;
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        x1VarB = x1Var;
                        if (composerD.changed(x1VarB)) {
                        }
                        i8 |= i16;
                    } else {
                        x1VarB = x1Var;
                    }
                    i8 |= i16;
                } else {
                    x1VarB = x1Var;
                }
                if ((i7 & 64) != 0) {
                    i8 |= 1572864;
                    function3 = function2;
                } else {
                    function3 = function2;
                    if ((i6 & 1572864) == 0) {
                        if (composerD.R(function3)) {
                            i13 = 1048576;
                        } else {
                            i13 = 524288;
                        }
                        i8 |= i13;
                    }
                }
                if ((599187 & i8) != 599186) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i14 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            c7VarC = d7.f12962a.c(composerD, 6);
                        }
                        if (i11 != 0) {
                            mVar2 = null;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                            modifier5 = modifier4;
                            x1VarB = d7.f12962a.b(composerD, 6);
                        } else {
                            modifier5 = modifier4;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            c7VarC = d7.f12962a.c(composerD, 6);
                        }
                        if (i11 != 0) {
                            mVar2 = null;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                            modifier5 = modifier4;
                            x1VarB = d7.f12962a.b(composerD, 6);
                        } else {
                            modifier5 = modifier4;
                        }
                    }
                    c7 c7Var4 = c7VarC;
                    m mVar5 = mVar2;
                    boolean z11 = z7;
                    composerD.J();
                    if (d.P()) {
                        d.Y(1413012038, i8, -1, "androidx.compose.material3.IconButton (IconButton.kt:151)");
                    }
                    int i18 = i8 << 3;
                    composer2 = composerD;
                    e(modifier5, function1, z11, x1VarB, c7Var4, mVar5, function3, composer2, ((i8 >> 3) & 14) | (i18 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i8 & 896) | ((i8 >> 6) & 7168) | (57344 & i18) | (i18 & 458752) | (i8 & 3670016));
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier5;
                    z9 = z11;
                    c7Var2 = c7Var4;
                    mVar3 = mVar5;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier3 = modifier2;
                    z9 = z7;
                    c7Var2 = c7VarC;
                    mVar3 = mVar2;
                }
                x1Var2 = x1VarB;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.e7
                        public final Object invoke(Object obj, Object obj2) {
                            return C0336g7.d(function0, modifier3, z9, c7Var2, mVar3, x1Var2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 384;
            z7 = z6;
            if ((i6 & 3072) == 0) {
                if ((i7 & 8) == 0) {
                    c7VarC = c7Var;
                    if (composerD.changed(c7VarC)) {
                    }
                    i8 |= i15;
                } else {
                    c7VarC = c7Var;
                }
                i8 |= i15;
            } else {
                c7VarC = c7Var;
            }
            i11 = i7 & 16;
            if (i11 != 0) {
                if ((i6 & 24576) == 0) {
                    mVar2 = mVar;
                    if (composerD.changed(mVar2)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i8 |= i12;
                }
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        x1VarB = x1Var;
                        if (composerD.changed(x1VarB)) {
                        }
                        i8 |= i16;
                    } else {
                        x1VarB = x1Var;
                    }
                    i8 |= i16;
                } else {
                    x1VarB = x1Var;
                }
                if ((i7 & 64) != 0) {
                    i8 |= 1572864;
                    function3 = function2;
                } else {
                    function3 = function2;
                    if ((i6 & 1572864) == 0) {
                        if (composerD.R(function3)) {
                            i13 = 1048576;
                        } else {
                            i13 = 524288;
                        }
                        i8 |= i13;
                    }
                }
                if ((599187 & i8) != 599186) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i14 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            c7VarC = d7.f12962a.c(composerD, 6);
                        }
                        if (i11 != 0) {
                            mVar2 = null;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                            modifier5 = modifier4;
                            x1VarB = d7.f12962a.b(composerD, 6);
                        } else {
                            modifier5 = modifier4;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            c7VarC = d7.f12962a.c(composerD, 6);
                        }
                        if (i11 != 0) {
                            mVar2 = null;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                            modifier5 = modifier4;
                            x1VarB = d7.f12962a.b(composerD, 6);
                        } else {
                            modifier5 = modifier4;
                        }
                    }
                    c7 c7Var5 = c7VarC;
                    m mVar6 = mVar2;
                    boolean z12 = z7;
                    composerD.J();
                    if (d.P()) {
                        d.Y(1413012038, i8, -1, "androidx.compose.material3.IconButton (IconButton.kt:151)");
                    }
                    int i19 = i8 << 3;
                    composer2 = composerD;
                    e(modifier5, function1, z12, x1VarB, c7Var5, mVar6, function3, composer2, ((i8 >> 3) & 14) | (i19 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i8 & 896) | ((i8 >> 6) & 7168) | (57344 & i19) | (i19 & 458752) | (i8 & 3670016));
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier5;
                    z9 = z12;
                    c7Var2 = c7Var5;
                    mVar3 = mVar6;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier3 = modifier2;
                    z9 = z7;
                    c7Var2 = c7VarC;
                    mVar3 = mVar2;
                }
                x1Var2 = x1VarB;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.e7
                        public final Object invoke(Object obj, Object obj2) {
                            return C0336g7.d(function0, modifier3, z9, c7Var2, mVar3, x1Var2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            mVar2 = mVar;
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    x1VarB = x1Var;
                    if (composerD.changed(x1VarB)) {
                    }
                    i8 |= i16;
                } else {
                    x1VarB = x1Var;
                }
                i8 |= i16;
            } else {
                x1VarB = x1Var;
            }
            if ((i7 & 64) != 0) {
                i8 |= 1572864;
                function3 = function2;
            } else {
                function3 = function2;
                if ((i6 & 1572864) == 0) {
                    if (composerD.R(function3)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i8 |= i13;
                }
            }
            if ((599187 & i8) != 599186) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i14 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        c7VarC = d7.f12962a.c(composerD, 6);
                    }
                    if (i11 != 0) {
                        mVar2 = null;
                    }
                    if ((i7 & 32) != 0) {
                        i8 &= -458753;
                        modifier5 = modifier4;
                        x1VarB = d7.f12962a.b(composerD, 6);
                    } else {
                        modifier5 = modifier4;
                    }
                } else {
                    if (i14 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        c7VarC = d7.f12962a.c(composerD, 6);
                    }
                    if (i11 != 0) {
                        mVar2 = null;
                    }
                    if ((i7 & 32) != 0) {
                        i8 &= -458753;
                        modifier5 = modifier4;
                        x1VarB = d7.f12962a.b(composerD, 6);
                    } else {
                        modifier5 = modifier4;
                    }
                }
                c7 c7Var6 = c7VarC;
                m mVar7 = mVar2;
                boolean z13 = z7;
                composerD.J();
                if (d.P()) {
                    d.Y(1413012038, i8, -1, "androidx.compose.material3.IconButton (IconButton.kt:151)");
                }
                int i110 = i8 << 3;
                composer2 = composerD;
                e(modifier5, function1, z13, x1VarB, c7Var6, mVar7, function3, composer2, ((i8 >> 3) & 14) | (i110 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i8 & 896) | ((i8 >> 6) & 7168) | (57344 & i110) | (i110 & 458752) | (i8 & 3670016));
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier5;
                z9 = z13;
                c7Var2 = c7Var6;
                mVar3 = mVar7;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                z9 = z7;
                c7Var2 = c7VarC;
                mVar3 = mVar2;
            }
            x1Var2 = x1VarB;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.e7
                    public final Object invoke(Object obj, Object obj2) {
                        return C0336g7.d(function0, modifier3, z9, c7Var2, mVar3, x1Var2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        modifier2 = modifier;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                z7 = z6;
                if (composerD.w(z7)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            if ((i6 & 3072) == 0) {
                if ((i7 & 8) == 0) {
                    c7VarC = c7Var;
                    if (composerD.changed(c7VarC)) {
                    }
                    i8 |= i15;
                } else {
                    c7VarC = c7Var;
                }
                i8 |= i15;
            } else {
                c7VarC = c7Var;
            }
            i11 = i7 & 16;
            if (i11 != 0) {
                if ((i6 & 24576) == 0) {
                    mVar2 = mVar;
                    if (composerD.changed(mVar2)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i8 |= i12;
                }
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        x1VarB = x1Var;
                        if (composerD.changed(x1VarB)) {
                        }
                        i8 |= i16;
                    } else {
                        x1VarB = x1Var;
                    }
                    i8 |= i16;
                } else {
                    x1VarB = x1Var;
                }
                if ((i7 & 64) != 0) {
                    i8 |= 1572864;
                    function3 = function2;
                } else {
                    function3 = function2;
                    if ((i6 & 1572864) == 0) {
                        if (composerD.R(function3)) {
                            i13 = 1048576;
                        } else {
                            i13 = 524288;
                        }
                        i8 |= i13;
                    }
                }
                if ((599187 & i8) != 599186) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i14 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            c7VarC = d7.f12962a.c(composerD, 6);
                        }
                        if (i11 != 0) {
                            mVar2 = null;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                            modifier5 = modifier4;
                            x1VarB = d7.f12962a.b(composerD, 6);
                        } else {
                            modifier5 = modifier4;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            c7VarC = d7.f12962a.c(composerD, 6);
                        }
                        if (i11 != 0) {
                            mVar2 = null;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                            modifier5 = modifier4;
                            x1VarB = d7.f12962a.b(composerD, 6);
                        } else {
                            modifier5 = modifier4;
                        }
                    }
                    c7 c7Var7 = c7VarC;
                    m mVar8 = mVar2;
                    boolean z14 = z7;
                    composerD.J();
                    if (d.P()) {
                        d.Y(1413012038, i8, -1, "androidx.compose.material3.IconButton (IconButton.kt:151)");
                    }
                    int i111 = i8 << 3;
                    composer2 = composerD;
                    e(modifier5, function1, z14, x1VarB, c7Var7, mVar8, function3, composer2, ((i8 >> 3) & 14) | (i111 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i8 & 896) | ((i8 >> 6) & 7168) | (57344 & i111) | (i111 & 458752) | (i8 & 3670016));
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier5;
                    z9 = z14;
                    c7Var2 = c7Var7;
                    mVar3 = mVar8;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier3 = modifier2;
                    z9 = z7;
                    c7Var2 = c7VarC;
                    mVar3 = mVar2;
                }
                x1Var2 = x1VarB;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.e7
                        public final Object invoke(Object obj, Object obj2) {
                            return C0336g7.d(function0, modifier3, z9, c7Var2, mVar3, x1Var2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            mVar2 = mVar;
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    x1VarB = x1Var;
                    if (composerD.changed(x1VarB)) {
                    }
                    i8 |= i16;
                } else {
                    x1VarB = x1Var;
                }
                i8 |= i16;
            } else {
                x1VarB = x1Var;
            }
            if ((i7 & 64) != 0) {
                i8 |= 1572864;
                function3 = function2;
            } else {
                function3 = function2;
                if ((i6 & 1572864) == 0) {
                    if (composerD.R(function3)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i8 |= i13;
                }
            }
            if ((599187 & i8) != 599186) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i14 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        c7VarC = d7.f12962a.c(composerD, 6);
                    }
                    if (i11 != 0) {
                        mVar2 = null;
                    }
                    if ((i7 & 32) != 0) {
                        i8 &= -458753;
                        modifier5 = modifier4;
                        x1VarB = d7.f12962a.b(composerD, 6);
                    } else {
                        modifier5 = modifier4;
                    }
                } else {
                    if (i14 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        c7VarC = d7.f12962a.c(composerD, 6);
                    }
                    if (i11 != 0) {
                        mVar2 = null;
                    }
                    if ((i7 & 32) != 0) {
                        i8 &= -458753;
                        modifier5 = modifier4;
                        x1VarB = d7.f12962a.b(composerD, 6);
                    } else {
                        modifier5 = modifier4;
                    }
                }
                c7 c7Var8 = c7VarC;
                m mVar9 = mVar2;
                boolean z15 = z7;
                composerD.J();
                if (d.P()) {
                    d.Y(1413012038, i8, -1, "androidx.compose.material3.IconButton (IconButton.kt:151)");
                }
                int i112 = i8 << 3;
                composer2 = composerD;
                e(modifier5, function1, z15, x1VarB, c7Var8, mVar9, function3, composer2, ((i8 >> 3) & 14) | (i112 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i8 & 896) | ((i8 >> 6) & 7168) | (57344 & i112) | (i112 & 458752) | (i8 & 3670016));
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier5;
                z9 = z15;
                c7Var2 = c7Var8;
                mVar3 = mVar9;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                z9 = z7;
                c7Var2 = c7VarC;
                mVar3 = mVar2;
            }
            x1Var2 = x1VarB;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.e7
                    public final Object invoke(Object obj, Object obj2) {
                        return C0336g7.d(function0, modifier3, z9, c7Var2, mVar3, x1Var2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        z7 = z6;
        if ((i6 & 3072) == 0) {
            if ((i7 & 8) == 0) {
                c7VarC = c7Var;
                if (composerD.changed(c7VarC)) {
                }
                i8 |= i15;
            } else {
                c7VarC = c7Var;
            }
            i8 |= i15;
        } else {
            c7VarC = c7Var;
        }
        i11 = i7 & 16;
        if (i11 != 0) {
            if ((i6 & 24576) == 0) {
                mVar2 = mVar;
                if (composerD.changed(mVar2)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i8 |= i12;
            }
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    x1VarB = x1Var;
                    if (composerD.changed(x1VarB)) {
                    }
                    i8 |= i16;
                } else {
                    x1VarB = x1Var;
                }
                i8 |= i16;
            } else {
                x1VarB = x1Var;
            }
            if ((i7 & 64) != 0) {
                i8 |= 1572864;
                function3 = function2;
            } else {
                function3 = function2;
                if ((i6 & 1572864) == 0) {
                    if (composerD.R(function3)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i8 |= i13;
                }
            }
            if ((599187 & i8) != 599186) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i14 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        c7VarC = d7.f12962a.c(composerD, 6);
                    }
                    if (i11 != 0) {
                        mVar2 = null;
                    }
                    if ((i7 & 32) != 0) {
                        i8 &= -458753;
                        modifier5 = modifier4;
                        x1VarB = d7.f12962a.b(composerD, 6);
                    } else {
                        modifier5 = modifier4;
                    }
                } else {
                    if (i14 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        c7VarC = d7.f12962a.c(composerD, 6);
                    }
                    if (i11 != 0) {
                        mVar2 = null;
                    }
                    if ((i7 & 32) != 0) {
                        i8 &= -458753;
                        modifier5 = modifier4;
                        x1VarB = d7.f12962a.b(composerD, 6);
                    } else {
                        modifier5 = modifier4;
                    }
                }
                c7 c7Var9 = c7VarC;
                m mVar10 = mVar2;
                boolean z16 = z7;
                composerD.J();
                if (d.P()) {
                    d.Y(1413012038, i8, -1, "androidx.compose.material3.IconButton (IconButton.kt:151)");
                }
                int i113 = i8 << 3;
                composer2 = composerD;
                e(modifier5, function1, z16, x1VarB, c7Var9, mVar10, function3, composer2, ((i8 >> 3) & 14) | (i113 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i8 & 896) | ((i8 >> 6) & 7168) | (57344 & i113) | (i113 & 458752) | (i8 & 3670016));
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier5;
                z9 = z16;
                c7Var2 = c7Var9;
                mVar3 = mVar10;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                z9 = z7;
                c7Var2 = c7VarC;
                mVar3 = mVar2;
            }
            x1Var2 = x1VarB;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.e7
                    public final Object invoke(Object obj, Object obj2) {
                        return C0336g7.d(function0, modifier3, z9, c7Var2, mVar3, x1Var2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        mVar2 = mVar;
        if ((196608 & i6) == 0) {
            if ((i7 & 32) == 0) {
                x1VarB = x1Var;
                if (composerD.changed(x1VarB)) {
                }
                i8 |= i16;
            } else {
                x1VarB = x1Var;
            }
            i8 |= i16;
        } else {
            x1VarB = x1Var;
        }
        if ((i7 & 64) != 0) {
            i8 |= 1572864;
            function3 = function2;
        } else {
            function3 = function2;
            if ((i6 & 1572864) == 0) {
                if (composerD.R(function3)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i8 |= i13;
            }
        }
        if ((599187 & i8) != 599186) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (composerD.g(z8, i8 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i14 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i9 != 0) {
                    z7 = true;
                }
                if ((i7 & 8) != 0) {
                    i8 &= -7169;
                    c7VarC = d7.f12962a.c(composerD, 6);
                }
                if (i11 != 0) {
                    mVar2 = null;
                }
                if ((i7 & 32) != 0) {
                    i8 &= -458753;
                    modifier5 = modifier4;
                    x1VarB = d7.f12962a.b(composerD, 6);
                } else {
                    modifier5 = modifier4;
                }
            } else {
                if (i14 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i9 != 0) {
                    z7 = true;
                }
                if ((i7 & 8) != 0) {
                    i8 &= -7169;
                    c7VarC = d7.f12962a.c(composerD, 6);
                }
                if (i11 != 0) {
                    mVar2 = null;
                }
                if ((i7 & 32) != 0) {
                    i8 &= -458753;
                    modifier5 = modifier4;
                    x1VarB = d7.f12962a.b(composerD, 6);
                } else {
                    modifier5 = modifier4;
                }
            }
            c7 c7Var10 = c7VarC;
            m mVar11 = mVar2;
            boolean z17 = z7;
            composerD.J();
            if (d.P()) {
                d.Y(1413012038, i8, -1, "androidx.compose.material3.IconButton (IconButton.kt:151)");
            }
            int i114 = i8 << 3;
            composer2 = composerD;
            e(modifier5, function1, z17, x1VarB, c7Var10, mVar11, function3, composer2, ((i8 >> 3) & 14) | (i114 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i8 & 896) | ((i8 >> 6) & 7168) | (57344 & i114) | (i114 & 458752) | (i8 & 3670016));
            if (d.P()) {
                d.X();
            }
            modifier3 = modifier5;
            z9 = z17;
            c7Var2 = c7Var10;
            mVar3 = mVar11;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
            z9 = z7;
            c7Var2 = c7VarC;
            mVar3 = mVar2;
        }
        x1Var2 = x1VarB;
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.e7
                public final Object invoke(Object obj, Object obj2) {
                    return C0336g7.d(function0, modifier3, z9, c7Var2, mVar3, x1Var2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(Function0 function0, Modifier modifier, boolean z6, c7 c7Var, m mVar, x1 x1Var, Function2 function2, int i6, int i7, Composer composer, int i8) {
        c(function0, modifier, z6, c7Var, mVar, x1Var, function2, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    private static final void e(final Modifier modifier, final Function0<Unit> function0, final boolean z6, final x1 x1Var, final c7 c7Var, final m mVar, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i6) {
        int i7;
        m mVar2;
        Composer composerD = composer.D(-1134296466);
        if ((i6 & 6) == 0) {
            i7 = (composerD.changed(modifier) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.R(function0) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= composerD.w(z6) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= composerD.changed(x1Var) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= composerD.changed(c7Var) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i7 |= composerD.changed(mVar) ? 131072 : 65536;
        }
        if ((1572864 & i6) == 0) {
            i7 |= composerD.R(function2) ? 1048576 : 524288;
        }
        if (composerD.g((599187 & i7) != 599186, i7 & 1)) {
            if (d.P()) {
                d.Y(-1134296466, i7, -1, "androidx.compose.material3.IconButtonImpl (IconButton.kt:171)");
            }
            if (mVar == null) {
                composerD.v(977045485);
                Object objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = l.a();
                    composerD.I(objO);
                }
                mVar2 = (m) objO;
                composerD.t();
            } else {
                composerD.v(862800938);
                composerD.t();
                mVar2 = mVar;
            }
            int i8 = i7;
            Modifier modifierC = y0.c(z.f(h.c(e.a(g3.s(r7.h(modifier), d7.e(d7.f12962a, 0, 1, null)), x1Var), c7Var.a(z6), x1Var), mVar2, wa.e(false, 0.0f, 0L, 7, null), z6, null, j.j(j.INSTANCE.a()), function0, 8, null), null, 1, null);
            d0 d0VarI = p.i(y1.e.INSTANCE.e(), false);
            int iA = g.a(composerD, 0);
            c0 c0VarI = composerD.i();
            Modifier modifierE = c.e(composerD, modifierC);
            w2.g.Companion companion = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarI, companion.e());
            q3.b(composerA, c0VarI, companion.g());
            Function2<w2.g, Integer, Unit> function2B = companion.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion.f());
            v vVar = v.f3649a;
            b0.c(n2.a().d(i0.l(c7Var.b(z6))), function2, composerD, h2.f19058i | ((i8 >> 15) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
            composerD.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.f7
                public final Object invoke(Object obj, Object obj2) {
                    return C0336g7.f(modifier, function0, z6, x1Var, c7Var, mVar, function2, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(Modifier modifier, Function0 function0, boolean z6, x1 x1Var, c7 c7Var, m mVar, Function2 function2, int i6, Composer composer, int i7) {
        e(modifier, function0, z6, x1Var, c7Var, mVar, function2, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }
}
