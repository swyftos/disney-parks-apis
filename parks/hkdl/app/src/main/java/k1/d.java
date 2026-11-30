package k1;

import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.t;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import com.twobigears.audio360.AudioEngine;
import e0.m;
import g1.af;
import g1.r0;
import g1.s0;
import g1.t0;
import g1.u7;
import g1.z0;
import g2.g;
import g3.i0;
import g3.z2;
import i2.r;
import k3.d0;
import k3.l;
import k3.y;
import k3.z;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import n3.e;
import o0.i3;
import r3.a;
import r3.h;
import r3.j;
import r3.k;
import r3.q;
import r3.s;
import r3.u;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a}\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001au\u0010\u0019\u001a\u00020\u00132\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0001¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "text", "", "fillMaxWidth", "Landroidx/compose/ui/graphics/i0;", "containerColor", "contentColor", "Lg3/z2;", "style", "Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/foundation/t;", "border", "enabled", "Landroidx/compose/foundation/layout/r2;", "contentPadding", "Lkotlin/Function0;", "", "onClick", "g", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;ZJJLg3/z2;Landroidx/compose/ui/graphics/x1;Landroidx/compose/foundation/t;ZLandroidx/compose/foundation/layout/r2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;III)V", "Lg1/r0;", "colors", "d", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;ZLg1/r0;Lg3/z2;Landroidx/compose/ui/graphics/x1;Landroidx/compose/foundation/t;ZLandroidx/compose/foundation/layout/r2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class d {
    /* JADX WARN: Code duplicated, block: B:101:0x012c  */
    /* JADX WARN: Code duplicated, block: B:102:0x012e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0137  */
    /* JADX WARN: Code duplicated, block: B:107:0x0145  */
    /* JADX WARN: Code duplicated, block: B:118:0x0168 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x016a  */
    /* JADX WARN: Code duplicated, block: B:121:0x016f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0174  */
    /* JADX WARN: Code duplicated, block: B:127:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:129:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:131:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:132:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:134:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:135:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:138:0x0205  */
    /* JADX WARN: Code duplicated, block: B:140:0x0210  */
    /* JADX WARN: Code duplicated, block: B:141:0x021c  */
    /* JADX WARN: Code duplicated, block: B:144:0x025e  */
    /* JADX WARN: Code duplicated, block: B:146:0x026a  */
    /* JADX WARN: Code duplicated, block: B:149:0x027c  */
    /* JADX WARN: Code duplicated, block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x006f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0075  */
    /* JADX WARN: Code duplicated, block: B:36:0x0078  */
    /* JADX WARN: Code duplicated, block: B:40:0x007f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:45:0x008e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0094  */
    /* JADX WARN: Code duplicated, block: B:51:0x009b  */
    /* JADX WARN: Code duplicated, block: B:53:0x009f  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:76:0x00df  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:89:0x0107  */
    /* JADX WARN: Code duplicated, block: B:90:0x010a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0114  */
    /* JADX WARN: Code duplicated, block: B:96:0x011a  */
    /* JADX WARN: Code duplicated, block: B:97:0x011d  */
    public static final void d(Modifier modifier, final String str, boolean z, final r0 r0Var, z2 z2Var, x1 x1Var, t tVar, boolean z2, r2 r2Var, final Function0<Unit> function0, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        boolean z3;
        z2 z2VarC;
        x1 x1VarD;
        int i4;
        t tVar2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z4;
        final boolean z5;
        final r2 r2Var2;
        final Modifier modifier3;
        final boolean z6;
        final z2 z2Var2;
        final x1 x1Var2;
        final t tVar3;
        d3 d3VarF;
        boolean z7;
        boolean z8;
        Modifier modifier4;
        boolean z9;
        final z2 z2Var3;
        t tVar4;
        int i10;
        final r2 r2VarE;
        Modifier modifierThen;
        int i11;
        int i12;
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(r0Var, "colors");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Composer composerD = composer.D(991876659);
        int i13 = i2 & 1;
        if (i13 != 0) {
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
            i3 |= composerD.changed(str) ? 32 : 16;
        }
        int i14 = i2 & 4;
        if (i14 == 0) {
            if ((i & 384) == 0) {
                z3 = z;
                i3 |= composerD.w(z3) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
            }
            if ((i & 3072) == 0) {
                if (composerD.changed(r0Var)) {
                    i12 = 2048;
                } else {
                    i12 = 1024;
                }
                i3 |= i12;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    z2VarC = z2Var;
                    int i15 = composerD.changed(z2VarC) ? 16384 : 8192;
                    i3 |= i15;
                } else {
                    z2VarC = z2Var;
                }
                i3 |= i15;
            } else {
                z2VarC = z2Var;
            }
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    x1VarD = x1Var;
                    int i16 = composerD.changed(x1VarD) ? 131072 : 65536;
                    i3 |= i16;
                } else {
                    x1VarD = x1Var;
                }
                i3 |= i16;
            } else {
                x1VarD = x1Var;
            }
            i4 = i2 & 64;
            if (i4 != 0) {
                if ((1572864 & i) == 0) {
                    tVar2 = tVar;
                    if (composerD.changed(tVar2)) {
                        i5 = 1048576;
                    } else {
                        i5 = 524288;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 128;
                if (i6 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerD.w(z2)) {
                        i7 = 8388608;
                    } else {
                        i7 = 4194304;
                    }
                    i3 |= i7;
                }
                i8 = i2 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE;
                if (i8 != 0) {
                    if ((i & 100663296) == 0) {
                        if (composerD.changed(r2Var)) {
                            i9 = 67108864;
                        } else {
                            i9 = 33554432;
                        }
                        i3 |= i9;
                    }
                    if ((i & 805306368) == 0) {
                        if (composerD.R(function0)) {
                            i11 = 536870912;
                        } else {
                            i11 = 268435456;
                        }
                        i3 |= i11;
                    }
                    if ((i3 & 306783379) != 306783378) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (composerD.g(z4, i3 & 1)) {
                        composerD.S();
                        if ((i & 1) != 0 || composerD.s()) {
                            if (i13 != 0) {
                                modifier2 = Modifier.a;
                            }
                            if (i14 != 0) {
                                z3 = true;
                            }
                            if ((i2 & 16) != 0) {
                                i3 &= -57345;
                                z2VarC = z2.c(u7.a.e(composerD, u7.b).C(), 0L, 0L, d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                            }
                            if ((i2 & 32) != 0) {
                                x1VarD = n0.h.d(pk0.a.d.a.a());
                                i3 &= -458753;
                            }
                            if (i4 != 0) {
                                tVar2 = null;
                            }
                            if (i6 != 0) {
                                z7 = true;
                            } else {
                                z7 = z2;
                            }
                            if (i8 != 0) {
                                Modifier modifier5 = modifier2;
                                z8 = z7;
                                modifier4 = modifier5;
                                z9 = z3;
                                x1Var2 = x1VarD;
                                tVar4 = tVar2;
                                i10 = i3;
                                r2VarE = o2.e(pk0.a.c.a.f());
                                z2Var3 = z2VarC;
                            } else {
                                Modifier modifier6 = modifier2;
                                z8 = z7;
                                modifier4 = modifier6;
                                z9 = z3;
                                z2Var3 = z2VarC;
                                x1Var2 = x1VarD;
                                tVar4 = tVar2;
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(991876659, i10, -1, "com.salesforce.android.smi.ui.internal.common.component.ActionButton (ActionButton.kt:67)");
                            }
                            if (z9) {
                                modifierThen = modifier4.then(g3.h(Modifier.a, 0.0f, 1, (Object) null));
                            } else {
                                modifierThen = modifier4;
                            }
                            r2 r2Var3 = r2VarE;
                            z2 z2Var4 = z2Var3;
                            boolean z10 = z8;
                            z0.i(function0, modifierThen, z10, x1Var2, r0Var, (t0) null, tVar4, (r2) null, (m) null, v.e(-1049070535, true, new Function3() { // from class: nj0.a
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return d.e(r2VarE, str, z2Var3, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerD, 54), composerD, ((i10 >> 27) & 14) | 805306368 | ((i10 >> 15) & 896) | ((i10 >> 6) & 7168) | ((i10 << 3) & 57344) | (i10 & 3670016), 416);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            z5 = z10;
                            tVar3 = tVar4;
                            z2Var2 = z2Var4;
                            z6 = z9;
                            r2Var2 = r2Var3;
                            modifier3 = modifier4;
                        } else {
                            composerD.r();
                            if ((i2 & 16) != 0) {
                                i3 &= -57345;
                            }
                            if ((i2 & 32) != 0) {
                                i3 &= -458753;
                            }
                            modifier4 = modifier2;
                            z9 = z3;
                            z2Var3 = z2VarC;
                            x1Var2 = x1VarD;
                            tVar4 = tVar2;
                            z8 = z2;
                        }
                        i10 = i3;
                        r2VarE = r2Var;
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(991876659, i10, -1, "com.salesforce.android.smi.ui.internal.common.component.ActionButton (ActionButton.kt:67)");
                        }
                        if (z9) {
                            modifierThen = modifier4.then(g3.h(Modifier.a, 0.0f, 1, (Object) null));
                        } else {
                            modifierThen = modifier4;
                        }
                        r2 r2Var4 = r2VarE;
                        z2 z2Var5 = z2Var3;
                        boolean z11 = z8;
                        z0.i(function0, modifierThen, z11, x1Var2, r0Var, (t0) null, tVar4, (r2) null, (m) null, v.e(-1049070535, true, new Function3() { // from class: nj0.a
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return d.e(r2VarE, str, z2Var3, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerD, 54), composerD, ((i10 >> 27) & 14) | 805306368 | ((i10 >> 15) & 896) | ((i10 >> 6) & 7168) | ((i10 << 3) & 57344) | (i10 & 3670016), 416);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        z5 = z11;
                        tVar3 = tVar4;
                        z2Var2 = z2Var5;
                        z6 = z9;
                        r2Var2 = r2Var4;
                        modifier3 = modifier4;
                    } else {
                        composerD.r();
                        z5 = z2;
                        r2Var2 = r2Var;
                        modifier3 = modifier2;
                        z6 = z3;
                        z2Var2 = z2VarC;
                        x1Var2 = x1VarD;
                        tVar3 = tVar2;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: nj0.b
                            public final Object invoke(Object obj, Object obj2) {
                                return d.f(modifier3, str, z6, r0Var, z2Var2, x1Var2, tVar3, z5, r2Var2, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 100663296;
                if ((i & 805306368) == 0) {
                    if (composerD.R(function0)) {
                        i11 = 536870912;
                    } else {
                        i11 = 268435456;
                    }
                    i3 |= i11;
                }
                if ((i3 & 306783379) != 306783378) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (composerD.g(z4, i3 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i14 != 0) {
                            z3 = true;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            z2VarC = z2.c(u7.a.e(composerD, u7.b).C(), 0L, 0L, d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                        }
                        if ((i2 & 32) != 0) {
                            x1VarD = n0.h.d(pk0.a.d.a.a());
                            i3 &= -458753;
                        }
                        if (i4 != 0) {
                            tVar2 = null;
                        }
                        if (i6 != 0) {
                            z7 = true;
                        } else {
                            z7 = z2;
                        }
                        if (i8 != 0) {
                            Modifier modifier7 = modifier2;
                            z8 = z7;
                            modifier4 = modifier7;
                            z9 = z3;
                            x1Var2 = x1VarD;
                            tVar4 = tVar2;
                            i10 = i3;
                            r2VarE = o2.e(pk0.a.c.a.f());
                            z2Var3 = z2VarC;
                        } else {
                            Modifier modifier8 = modifier2;
                            z8 = z7;
                            modifier4 = modifier8;
                            z9 = z3;
                            z2Var3 = z2VarC;
                            x1Var2 = x1VarD;
                            tVar4 = tVar2;
                            i10 = i3;
                            r2VarE = r2Var;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i14 != 0) {
                            z3 = true;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            z2VarC = z2.c(u7.a.e(composerD, u7.b).C(), 0L, 0L, d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                        }
                        if ((i2 & 32) != 0) {
                            x1VarD = n0.h.d(pk0.a.d.a.a());
                            i3 &= -458753;
                        }
                        if (i4 != 0) {
                            tVar2 = null;
                        }
                        if (i6 != 0) {
                            z7 = true;
                        } else {
                            z7 = z2;
                        }
                        if (i8 != 0) {
                            Modifier modifier9 = modifier2;
                            z8 = z7;
                            modifier4 = modifier9;
                            z9 = z3;
                            x1Var2 = x1VarD;
                            tVar4 = tVar2;
                            i10 = i3;
                            r2VarE = o2.e(pk0.a.c.a.f());
                            z2Var3 = z2VarC;
                        } else {
                            Modifier modifier10 = modifier2;
                            z8 = z7;
                            modifier4 = modifier10;
                            z9 = z3;
                            z2Var3 = z2VarC;
                            x1Var2 = x1VarD;
                            tVar4 = tVar2;
                            i10 = i3;
                            r2VarE = r2Var;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(991876659, i10, -1, "com.salesforce.android.smi.ui.internal.common.component.ActionButton (ActionButton.kt:67)");
                    }
                    if (z9) {
                        modifierThen = modifier4.then(g3.h(Modifier.a, 0.0f, 1, (Object) null));
                    } else {
                        modifierThen = modifier4;
                    }
                    r2 r2Var5 = r2VarE;
                    z2 z2Var6 = z2Var3;
                    boolean z12 = z8;
                    z0.i(function0, modifierThen, z12, x1Var2, r0Var, (t0) null, tVar4, (r2) null, (m) null, v.e(-1049070535, true, new Function3() { // from class: nj0.a
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return d.e(r2VarE, str, z2Var3, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composerD, ((i10 >> 27) & 14) | 805306368 | ((i10 >> 15) & 896) | ((i10 >> 6) & 7168) | ((i10 << 3) & 57344) | (i10 & 3670016), 416);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    z5 = z12;
                    tVar3 = tVar4;
                    z2Var2 = z2Var6;
                    z6 = z9;
                    r2Var2 = r2Var5;
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    z5 = z2;
                    r2Var2 = r2Var;
                    modifier3 = modifier2;
                    z6 = z3;
                    z2Var2 = z2VarC;
                    x1Var2 = x1VarD;
                    tVar3 = tVar2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: nj0.b
                        public final Object invoke(Object obj, Object obj2) {
                            return d.f(modifier3, str, z6, r0Var, z2Var2, x1Var2, tVar3, z5, r2Var2, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 1572864;
            tVar2 = tVar;
            i6 = i2 & 128;
            if (i6 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerD.w(z2)) {
                    i7 = 8388608;
                } else {
                    i7 = 4194304;
                }
                i3 |= i7;
            }
            i8 = i2 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE;
            if (i8 != 0) {
                if ((i & 100663296) == 0) {
                    if (composerD.changed(r2Var)) {
                        i9 = 67108864;
                    } else {
                        i9 = 33554432;
                    }
                    i3 |= i9;
                }
                if ((i & 805306368) == 0) {
                    if (composerD.R(function0)) {
                        i11 = 536870912;
                    } else {
                        i11 = 268435456;
                    }
                    i3 |= i11;
                }
                if ((i3 & 306783379) != 306783378) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (composerD.g(z4, i3 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i14 != 0) {
                            z3 = true;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            z2VarC = z2.c(u7.a.e(composerD, u7.b).C(), 0L, 0L, d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                        }
                        if ((i2 & 32) != 0) {
                            x1VarD = n0.h.d(pk0.a.d.a.a());
                            i3 &= -458753;
                        }
                        if (i4 != 0) {
                            tVar2 = null;
                        }
                        if (i6 != 0) {
                            z7 = true;
                        } else {
                            z7 = z2;
                        }
                        if (i8 != 0) {
                            Modifier modifier11 = modifier2;
                            z8 = z7;
                            modifier4 = modifier11;
                            z9 = z3;
                            x1Var2 = x1VarD;
                            tVar4 = tVar2;
                            i10 = i3;
                            r2VarE = o2.e(pk0.a.c.a.f());
                            z2Var3 = z2VarC;
                        } else {
                            Modifier modifier12 = modifier2;
                            z8 = z7;
                            modifier4 = modifier12;
                            z9 = z3;
                            z2Var3 = z2VarC;
                            x1Var2 = x1VarD;
                            tVar4 = tVar2;
                            i10 = i3;
                            r2VarE = r2Var;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i14 != 0) {
                            z3 = true;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            z2VarC = z2.c(u7.a.e(composerD, u7.b).C(), 0L, 0L, d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                        }
                        if ((i2 & 32) != 0) {
                            x1VarD = n0.h.d(pk0.a.d.a.a());
                            i3 &= -458753;
                        }
                        if (i4 != 0) {
                            tVar2 = null;
                        }
                        if (i6 != 0) {
                            z7 = true;
                        } else {
                            z7 = z2;
                        }
                        if (i8 != 0) {
                            Modifier modifier13 = modifier2;
                            z8 = z7;
                            modifier4 = modifier13;
                            z9 = z3;
                            x1Var2 = x1VarD;
                            tVar4 = tVar2;
                            i10 = i3;
                            r2VarE = o2.e(pk0.a.c.a.f());
                            z2Var3 = z2VarC;
                        } else {
                            Modifier modifier14 = modifier2;
                            z8 = z7;
                            modifier4 = modifier14;
                            z9 = z3;
                            z2Var3 = z2VarC;
                            x1Var2 = x1VarD;
                            tVar4 = tVar2;
                            i10 = i3;
                            r2VarE = r2Var;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(991876659, i10, -1, "com.salesforce.android.smi.ui.internal.common.component.ActionButton (ActionButton.kt:67)");
                    }
                    if (z9) {
                        modifierThen = modifier4.then(g3.h(Modifier.a, 0.0f, 1, (Object) null));
                    } else {
                        modifierThen = modifier4;
                    }
                    r2 r2Var6 = r2VarE;
                    z2 z2Var7 = z2Var3;
                    boolean z13 = z8;
                    z0.i(function0, modifierThen, z13, x1Var2, r0Var, (t0) null, tVar4, (r2) null, (m) null, v.e(-1049070535, true, new Function3() { // from class: nj0.a
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return d.e(r2VarE, str, z2Var3, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composerD, ((i10 >> 27) & 14) | 805306368 | ((i10 >> 15) & 896) | ((i10 >> 6) & 7168) | ((i10 << 3) & 57344) | (i10 & 3670016), 416);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    z5 = z13;
                    tVar3 = tVar4;
                    z2Var2 = z2Var7;
                    z6 = z9;
                    r2Var2 = r2Var6;
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    z5 = z2;
                    r2Var2 = r2Var;
                    modifier3 = modifier2;
                    z6 = z3;
                    z2Var2 = z2VarC;
                    x1Var2 = x1VarD;
                    tVar3 = tVar2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: nj0.b
                        public final Object invoke(Object obj, Object obj2) {
                            return d.f(modifier3, str, z6, r0Var, z2Var2, x1Var2, tVar3, z5, r2Var2, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 100663296;
            if ((i & 805306368) == 0) {
                if (composerD.R(function0)) {
                    i11 = 536870912;
                } else {
                    i11 = 268435456;
                }
                i3 |= i11;
            }
            if ((i3 & 306783379) != 306783378) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (composerD.g(z4, i3 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i14 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        z2VarC = z2.c(u7.a.e(composerD, u7.b).C(), 0L, 0L, d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                    }
                    if ((i2 & 32) != 0) {
                        x1VarD = n0.h.d(pk0.a.d.a.a());
                        i3 &= -458753;
                    }
                    if (i4 != 0) {
                        tVar2 = null;
                    }
                    if (i6 != 0) {
                        z7 = true;
                    } else {
                        z7 = z2;
                    }
                    if (i8 != 0) {
                        Modifier modifier15 = modifier2;
                        z8 = z7;
                        modifier4 = modifier15;
                        z9 = z3;
                        x1Var2 = x1VarD;
                        tVar4 = tVar2;
                        i10 = i3;
                        r2VarE = o2.e(pk0.a.c.a.f());
                        z2Var3 = z2VarC;
                    } else {
                        Modifier modifier16 = modifier2;
                        z8 = z7;
                        modifier4 = modifier16;
                        z9 = z3;
                        z2Var3 = z2VarC;
                        x1Var2 = x1VarD;
                        tVar4 = tVar2;
                        i10 = i3;
                        r2VarE = r2Var;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i14 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        z2VarC = z2.c(u7.a.e(composerD, u7.b).C(), 0L, 0L, d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                    }
                    if ((i2 & 32) != 0) {
                        x1VarD = n0.h.d(pk0.a.d.a.a());
                        i3 &= -458753;
                    }
                    if (i4 != 0) {
                        tVar2 = null;
                    }
                    if (i6 != 0) {
                        z7 = true;
                    } else {
                        z7 = z2;
                    }
                    if (i8 != 0) {
                        Modifier modifier17 = modifier2;
                        z8 = z7;
                        modifier4 = modifier17;
                        z9 = z3;
                        x1Var2 = x1VarD;
                        tVar4 = tVar2;
                        i10 = i3;
                        r2VarE = o2.e(pk0.a.c.a.f());
                        z2Var3 = z2VarC;
                    } else {
                        Modifier modifier18 = modifier2;
                        z8 = z7;
                        modifier4 = modifier18;
                        z9 = z3;
                        z2Var3 = z2VarC;
                        x1Var2 = x1VarD;
                        tVar4 = tVar2;
                        i10 = i3;
                        r2VarE = r2Var;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(991876659, i10, -1, "com.salesforce.android.smi.ui.internal.common.component.ActionButton (ActionButton.kt:67)");
                }
                if (z9) {
                    modifierThen = modifier4.then(g3.h(Modifier.a, 0.0f, 1, (Object) null));
                } else {
                    modifierThen = modifier4;
                }
                r2 r2Var7 = r2VarE;
                z2 z2Var8 = z2Var3;
                boolean z14 = z8;
                z0.i(function0, modifierThen, z14, x1Var2, r0Var, (t0) null, tVar4, (r2) null, (m) null, v.e(-1049070535, true, new Function3() { // from class: nj0.a
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return d.e(r2VarE, str, z2Var3, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, ((i10 >> 27) & 14) | 805306368 | ((i10 >> 15) & 896) | ((i10 >> 6) & 7168) | ((i10 << 3) & 57344) | (i10 & 3670016), 416);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z5 = z14;
                tVar3 = tVar4;
                z2Var2 = z2Var8;
                z6 = z9;
                r2Var2 = r2Var7;
                modifier3 = modifier4;
            } else {
                composerD.r();
                z5 = z2;
                r2Var2 = r2Var;
                modifier3 = modifier2;
                z6 = z3;
                z2Var2 = z2VarC;
                x1Var2 = x1VarD;
                tVar3 = tVar2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: nj0.b
                    public final Object invoke(Object obj, Object obj2) {
                        return d.f(modifier3, str, z6, r0Var, z2Var2, x1Var2, tVar3, z5, r2Var2, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        z3 = z;
        if ((i & 3072) == 0) {
            if (composerD.changed(r0Var)) {
                i12 = 2048;
            } else {
                i12 = 1024;
            }
            i3 |= i12;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                z2VarC = z2Var;
                if (composerD.changed(z2VarC)) {
                }
                i3 |= i15;
            } else {
                z2VarC = z2Var;
            }
            i3 |= i15;
        } else {
            z2VarC = z2Var;
        }
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
                x1VarD = x1Var;
                if (composerD.changed(x1VarD)) {
                }
                i3 |= i16;
            } else {
                x1VarD = x1Var;
            }
            i3 |= i16;
        } else {
            x1VarD = x1Var;
        }
        i4 = i2 & 64;
        if (i4 != 0) {
            if ((1572864 & i) == 0) {
                tVar2 = tVar;
                if (composerD.changed(tVar2)) {
                    i5 = 1048576;
                } else {
                    i5 = 524288;
                }
                i3 |= i5;
            }
            i6 = i2 & 128;
            if (i6 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerD.w(z2)) {
                    i7 = 8388608;
                } else {
                    i7 = 4194304;
                }
                i3 |= i7;
            }
            i8 = i2 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE;
            if (i8 != 0) {
                if ((i & 100663296) == 0) {
                    if (composerD.changed(r2Var)) {
                        i9 = 67108864;
                    } else {
                        i9 = 33554432;
                    }
                    i3 |= i9;
                }
                if ((i & 805306368) == 0) {
                    if (composerD.R(function0)) {
                        i11 = 536870912;
                    } else {
                        i11 = 268435456;
                    }
                    i3 |= i11;
                }
                if ((i3 & 306783379) != 306783378) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (composerD.g(z4, i3 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i14 != 0) {
                            z3 = true;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            z2VarC = z2.c(u7.a.e(composerD, u7.b).C(), 0L, 0L, d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                        }
                        if ((i2 & 32) != 0) {
                            x1VarD = n0.h.d(pk0.a.d.a.a());
                            i3 &= -458753;
                        }
                        if (i4 != 0) {
                            tVar2 = null;
                        }
                        if (i6 != 0) {
                            z7 = true;
                        } else {
                            z7 = z2;
                        }
                        if (i8 != 0) {
                            Modifier modifier19 = modifier2;
                            z8 = z7;
                            modifier4 = modifier19;
                            z9 = z3;
                            x1Var2 = x1VarD;
                            tVar4 = tVar2;
                            i10 = i3;
                            r2VarE = o2.e(pk0.a.c.a.f());
                            z2Var3 = z2VarC;
                        } else {
                            Modifier modifier110 = modifier2;
                            z8 = z7;
                            modifier4 = modifier110;
                            z9 = z3;
                            z2Var3 = z2VarC;
                            x1Var2 = x1VarD;
                            tVar4 = tVar2;
                            i10 = i3;
                            r2VarE = r2Var;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i14 != 0) {
                            z3 = true;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            z2VarC = z2.c(u7.a.e(composerD, u7.b).C(), 0L, 0L, d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                        }
                        if ((i2 & 32) != 0) {
                            x1VarD = n0.h.d(pk0.a.d.a.a());
                            i3 &= -458753;
                        }
                        if (i4 != 0) {
                            tVar2 = null;
                        }
                        if (i6 != 0) {
                            z7 = true;
                        } else {
                            z7 = z2;
                        }
                        if (i8 != 0) {
                            Modifier modifier111 = modifier2;
                            z8 = z7;
                            modifier4 = modifier111;
                            z9 = z3;
                            x1Var2 = x1VarD;
                            tVar4 = tVar2;
                            i10 = i3;
                            r2VarE = o2.e(pk0.a.c.a.f());
                            z2Var3 = z2VarC;
                        } else {
                            Modifier modifier112 = modifier2;
                            z8 = z7;
                            modifier4 = modifier112;
                            z9 = z3;
                            z2Var3 = z2VarC;
                            x1Var2 = x1VarD;
                            tVar4 = tVar2;
                            i10 = i3;
                            r2VarE = r2Var;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(991876659, i10, -1, "com.salesforce.android.smi.ui.internal.common.component.ActionButton (ActionButton.kt:67)");
                    }
                    if (z9) {
                        modifierThen = modifier4.then(g3.h(Modifier.a, 0.0f, 1, (Object) null));
                    } else {
                        modifierThen = modifier4;
                    }
                    r2 r2Var8 = r2VarE;
                    z2 z2Var9 = z2Var3;
                    boolean z15 = z8;
                    z0.i(function0, modifierThen, z15, x1Var2, r0Var, (t0) null, tVar4, (r2) null, (m) null, v.e(-1049070535, true, new Function3() { // from class: nj0.a
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return d.e(r2VarE, str, z2Var3, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composerD, ((i10 >> 27) & 14) | 805306368 | ((i10 >> 15) & 896) | ((i10 >> 6) & 7168) | ((i10 << 3) & 57344) | (i10 & 3670016), 416);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    z5 = z15;
                    tVar3 = tVar4;
                    z2Var2 = z2Var9;
                    z6 = z9;
                    r2Var2 = r2Var8;
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    z5 = z2;
                    r2Var2 = r2Var;
                    modifier3 = modifier2;
                    z6 = z3;
                    z2Var2 = z2VarC;
                    x1Var2 = x1VarD;
                    tVar3 = tVar2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: nj0.b
                        public final Object invoke(Object obj, Object obj2) {
                            return d.f(modifier3, str, z6, r0Var, z2Var2, x1Var2, tVar3, z5, r2Var2, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 100663296;
            if ((i & 805306368) == 0) {
                if (composerD.R(function0)) {
                    i11 = 536870912;
                } else {
                    i11 = 268435456;
                }
                i3 |= i11;
            }
            if ((i3 & 306783379) != 306783378) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (composerD.g(z4, i3 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i14 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        z2VarC = z2.c(u7.a.e(composerD, u7.b).C(), 0L, 0L, d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                    }
                    if ((i2 & 32) != 0) {
                        x1VarD = n0.h.d(pk0.a.d.a.a());
                        i3 &= -458753;
                    }
                    if (i4 != 0) {
                        tVar2 = null;
                    }
                    if (i6 != 0) {
                        z7 = true;
                    } else {
                        z7 = z2;
                    }
                    if (i8 != 0) {
                        Modifier modifier113 = modifier2;
                        z8 = z7;
                        modifier4 = modifier113;
                        z9 = z3;
                        x1Var2 = x1VarD;
                        tVar4 = tVar2;
                        i10 = i3;
                        r2VarE = o2.e(pk0.a.c.a.f());
                        z2Var3 = z2VarC;
                    } else {
                        Modifier modifier114 = modifier2;
                        z8 = z7;
                        modifier4 = modifier114;
                        z9 = z3;
                        z2Var3 = z2VarC;
                        x1Var2 = x1VarD;
                        tVar4 = tVar2;
                        i10 = i3;
                        r2VarE = r2Var;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i14 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        z2VarC = z2.c(u7.a.e(composerD, u7.b).C(), 0L, 0L, d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                    }
                    if ((i2 & 32) != 0) {
                        x1VarD = n0.h.d(pk0.a.d.a.a());
                        i3 &= -458753;
                    }
                    if (i4 != 0) {
                        tVar2 = null;
                    }
                    if (i6 != 0) {
                        z7 = true;
                    } else {
                        z7 = z2;
                    }
                    if (i8 != 0) {
                        Modifier modifier115 = modifier2;
                        z8 = z7;
                        modifier4 = modifier115;
                        z9 = z3;
                        x1Var2 = x1VarD;
                        tVar4 = tVar2;
                        i10 = i3;
                        r2VarE = o2.e(pk0.a.c.a.f());
                        z2Var3 = z2VarC;
                    } else {
                        Modifier modifier116 = modifier2;
                        z8 = z7;
                        modifier4 = modifier116;
                        z9 = z3;
                        z2Var3 = z2VarC;
                        x1Var2 = x1VarD;
                        tVar4 = tVar2;
                        i10 = i3;
                        r2VarE = r2Var;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(991876659, i10, -1, "com.salesforce.android.smi.ui.internal.common.component.ActionButton (ActionButton.kt:67)");
                }
                if (z9) {
                    modifierThen = modifier4.then(g3.h(Modifier.a, 0.0f, 1, (Object) null));
                } else {
                    modifierThen = modifier4;
                }
                r2 r2Var9 = r2VarE;
                z2 z2Var10 = z2Var3;
                boolean z16 = z8;
                z0.i(function0, modifierThen, z16, x1Var2, r0Var, (t0) null, tVar4, (r2) null, (m) null, v.e(-1049070535, true, new Function3() { // from class: nj0.a
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return d.e(r2VarE, str, z2Var3, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, ((i10 >> 27) & 14) | 805306368 | ((i10 >> 15) & 896) | ((i10 >> 6) & 7168) | ((i10 << 3) & 57344) | (i10 & 3670016), 416);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z5 = z16;
                tVar3 = tVar4;
                z2Var2 = z2Var10;
                z6 = z9;
                r2Var2 = r2Var9;
                modifier3 = modifier4;
            } else {
                composerD.r();
                z5 = z2;
                r2Var2 = r2Var;
                modifier3 = modifier2;
                z6 = z3;
                z2Var2 = z2VarC;
                x1Var2 = x1VarD;
                tVar3 = tVar2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: nj0.b
                    public final Object invoke(Object obj, Object obj2) {
                        return d.f(modifier3, str, z6, r0Var, z2Var2, x1Var2, tVar3, z5, r2Var2, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 1572864;
        tVar2 = tVar;
        i6 = i2 & 128;
        if (i6 != 0) {
            i3 |= 12582912;
        } else if ((i & 12582912) == 0) {
            if (composerD.w(z2)) {
                i7 = 8388608;
            } else {
                i7 = 4194304;
            }
            i3 |= i7;
        }
        i8 = i2 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE;
        if (i8 != 0) {
            if ((i & 100663296) == 0) {
                if (composerD.changed(r2Var)) {
                    i9 = 67108864;
                } else {
                    i9 = 33554432;
                }
                i3 |= i9;
            }
            if ((i & 805306368) == 0) {
                if (composerD.R(function0)) {
                    i11 = 536870912;
                } else {
                    i11 = 268435456;
                }
                i3 |= i11;
            }
            if ((i3 & 306783379) != 306783378) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (composerD.g(z4, i3 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i14 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        z2VarC = z2.c(u7.a.e(composerD, u7.b).C(), 0L, 0L, d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                    }
                    if ((i2 & 32) != 0) {
                        x1VarD = n0.h.d(pk0.a.d.a.a());
                        i3 &= -458753;
                    }
                    if (i4 != 0) {
                        tVar2 = null;
                    }
                    if (i6 != 0) {
                        z7 = true;
                    } else {
                        z7 = z2;
                    }
                    if (i8 != 0) {
                        Modifier modifier117 = modifier2;
                        z8 = z7;
                        modifier4 = modifier117;
                        z9 = z3;
                        x1Var2 = x1VarD;
                        tVar4 = tVar2;
                        i10 = i3;
                        r2VarE = o2.e(pk0.a.c.a.f());
                        z2Var3 = z2VarC;
                    } else {
                        Modifier modifier118 = modifier2;
                        z8 = z7;
                        modifier4 = modifier118;
                        z9 = z3;
                        z2Var3 = z2VarC;
                        x1Var2 = x1VarD;
                        tVar4 = tVar2;
                        i10 = i3;
                        r2VarE = r2Var;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i14 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        z2VarC = z2.c(u7.a.e(composerD, u7.b).C(), 0L, 0L, d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                    }
                    if ((i2 & 32) != 0) {
                        x1VarD = n0.h.d(pk0.a.d.a.a());
                        i3 &= -458753;
                    }
                    if (i4 != 0) {
                        tVar2 = null;
                    }
                    if (i6 != 0) {
                        z7 = true;
                    } else {
                        z7 = z2;
                    }
                    if (i8 != 0) {
                        Modifier modifier119 = modifier2;
                        z8 = z7;
                        modifier4 = modifier119;
                        z9 = z3;
                        x1Var2 = x1VarD;
                        tVar4 = tVar2;
                        i10 = i3;
                        r2VarE = o2.e(pk0.a.c.a.f());
                        z2Var3 = z2VarC;
                    } else {
                        Modifier modifier1110 = modifier2;
                        z8 = z7;
                        modifier4 = modifier1110;
                        z9 = z3;
                        z2Var3 = z2VarC;
                        x1Var2 = x1VarD;
                        tVar4 = tVar2;
                        i10 = i3;
                        r2VarE = r2Var;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(991876659, i10, -1, "com.salesforce.android.smi.ui.internal.common.component.ActionButton (ActionButton.kt:67)");
                }
                if (z9) {
                    modifierThen = modifier4.then(g3.h(Modifier.a, 0.0f, 1, (Object) null));
                } else {
                    modifierThen = modifier4;
                }
                r2 r2Var10 = r2VarE;
                z2 z2Var11 = z2Var3;
                boolean z17 = z8;
                z0.i(function0, modifierThen, z17, x1Var2, r0Var, (t0) null, tVar4, (r2) null, (m) null, v.e(-1049070535, true, new Function3() { // from class: nj0.a
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return d.e(r2VarE, str, z2Var3, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, ((i10 >> 27) & 14) | 805306368 | ((i10 >> 15) & 896) | ((i10 >> 6) & 7168) | ((i10 << 3) & 57344) | (i10 & 3670016), 416);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z5 = z17;
                tVar3 = tVar4;
                z2Var2 = z2Var11;
                z6 = z9;
                r2Var2 = r2Var10;
                modifier3 = modifier4;
            } else {
                composerD.r();
                z5 = z2;
                r2Var2 = r2Var;
                modifier3 = modifier2;
                z6 = z3;
                z2Var2 = z2VarC;
                x1Var2 = x1VarD;
                tVar3 = tVar2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: nj0.b
                    public final Object invoke(Object obj, Object obj2) {
                        return d.f(modifier3, str, z6, r0Var, z2Var2, x1Var2, tVar3, z5, r2Var2, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 100663296;
        if ((i & 805306368) == 0) {
            if (composerD.R(function0)) {
                i11 = 536870912;
            } else {
                i11 = 268435456;
            }
            i3 |= i11;
        }
        if ((i3 & 306783379) != 306783378) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (composerD.g(z4, i3 & 1)) {
            composerD.S();
            if ((i & 1) != 0) {
                if (i13 != 0) {
                    modifier2 = Modifier.a;
                }
                if (i14 != 0) {
                    z3 = true;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                    z2VarC = z2.c(u7.a.e(composerD, u7.b).C(), 0L, 0L, d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                }
                if ((i2 & 32) != 0) {
                    x1VarD = n0.h.d(pk0.a.d.a.a());
                    i3 &= -458753;
                }
                if (i4 != 0) {
                    tVar2 = null;
                }
                if (i6 != 0) {
                    z7 = true;
                } else {
                    z7 = z2;
                }
                if (i8 != 0) {
                    Modifier modifier1111 = modifier2;
                    z8 = z7;
                    modifier4 = modifier1111;
                    z9 = z3;
                    x1Var2 = x1VarD;
                    tVar4 = tVar2;
                    i10 = i3;
                    r2VarE = o2.e(pk0.a.c.a.f());
                    z2Var3 = z2VarC;
                } else {
                    Modifier modifier1112 = modifier2;
                    z8 = z7;
                    modifier4 = modifier1112;
                    z9 = z3;
                    z2Var3 = z2VarC;
                    x1Var2 = x1VarD;
                    tVar4 = tVar2;
                    i10 = i3;
                    r2VarE = r2Var;
                }
            } else {
                if (i13 != 0) {
                    modifier2 = Modifier.a;
                }
                if (i14 != 0) {
                    z3 = true;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                    z2VarC = z2.c(u7.a.e(composerD, u7.b).C(), 0L, 0L, d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                }
                if ((i2 & 32) != 0) {
                    x1VarD = n0.h.d(pk0.a.d.a.a());
                    i3 &= -458753;
                }
                if (i4 != 0) {
                    tVar2 = null;
                }
                if (i6 != 0) {
                    z7 = true;
                } else {
                    z7 = z2;
                }
                if (i8 != 0) {
                    Modifier modifier1113 = modifier2;
                    z8 = z7;
                    modifier4 = modifier1113;
                    z9 = z3;
                    x1Var2 = x1VarD;
                    tVar4 = tVar2;
                    i10 = i3;
                    r2VarE = o2.e(pk0.a.c.a.f());
                    z2Var3 = z2VarC;
                } else {
                    Modifier modifier1114 = modifier2;
                    z8 = z7;
                    modifier4 = modifier1114;
                    z9 = z3;
                    z2Var3 = z2VarC;
                    x1Var2 = x1VarD;
                    tVar4 = tVar2;
                    i10 = i3;
                    r2VarE = r2Var;
                }
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(991876659, i10, -1, "com.salesforce.android.smi.ui.internal.common.component.ActionButton (ActionButton.kt:67)");
            }
            if (z9) {
                modifierThen = modifier4.then(g3.h(Modifier.a, 0.0f, 1, (Object) null));
            } else {
                modifierThen = modifier4;
            }
            r2 r2Var11 = r2VarE;
            z2 z2Var12 = z2Var3;
            boolean z18 = z8;
            z0.i(function0, modifierThen, z18, x1Var2, r0Var, (t0) null, tVar4, (r2) null, (m) null, v.e(-1049070535, true, new Function3() { // from class: nj0.a
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return d.e(r2VarE, str, z2Var3, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), composerD, ((i10 >> 27) & 14) | 805306368 | ((i10 >> 15) & 896) | ((i10 >> 6) & 7168) | ((i10 << 3) & 57344) | (i10 & 3670016), 416);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            z5 = z18;
            tVar3 = tVar4;
            z2Var2 = z2Var12;
            z6 = z9;
            r2Var2 = r2Var11;
            modifier3 = modifier4;
        } else {
            composerD.r();
            z5 = z2;
            r2Var2 = r2Var;
            modifier3 = modifier2;
            z6 = z3;
            z2Var2 = z2VarC;
            x1Var2 = x1VarD;
            tVar3 = tVar2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: nj0.b
                public final Object invoke(Object obj, Object obj2) {
                    return d.f(modifier3, str, z6, r0Var, z2Var2, x1Var2, tVar3, z5, r2Var2, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(r2 r2Var, String str, z2 z2Var, e3 e3Var, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(e3Var, "$this$ElevatedButton");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1049070535, i, -1, "com.salesforce.android.smi.ui.internal.common.component.ActionButton.<anonymous> (ActionButton.kt:83)");
            }
            af.g(str, o2.l(Modifier.a, r2Var), 0L, (i3) null, 0L, (y) null, (d0) null, (l) null, 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, z2Var, composer, 0, 0, 131068);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(Modifier modifier, String str, boolean z, r0 r0Var, z2 z2Var, x1 x1Var, t tVar, boolean z2, r2 r2Var, Function0 function0, int i, int i2, Composer composer, int i3) {
        d(modifier, str, z, r0Var, z2Var, x1Var, tVar, z2, r2Var, function0, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x012a  */
    /* JADX WARN: Code duplicated, block: B:103:0x0130  */
    /* JADX WARN: Code duplicated, block: B:104:0x0133  */
    /* JADX WARN: Code duplicated, block: B:106:0x013a  */
    /* JADX WARN: Code duplicated, block: B:109:0x014a  */
    /* JADX WARN: Code duplicated, block: B:113:0x0152  */
    /* JADX WARN: Code duplicated, block: B:116:0x015c  */
    /* JADX WARN: Code duplicated, block: B:118:0x0169  */
    /* JADX WARN: Code duplicated, block: B:129:0x018d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x018f  */
    /* JADX WARN: Code duplicated, block: B:131:0x0192  */
    /* JADX WARN: Code duplicated, block: B:133:0x0196  */
    /* JADX WARN: Code duplicated, block: B:136:0x019c  */
    /* JADX WARN: Code duplicated, block: B:139:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:140:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:142:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:143:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:146:0x0204  */
    /* JADX WARN: Code duplicated, block: B:148:0x0208  */
    /* JADX WARN: Code duplicated, block: B:149:0x021c  */
    /* JADX WARN: Code duplicated, block: B:152:0x022e  */
    /* JADX WARN: Code duplicated, block: B:153:0x0239  */
    /* JADX WARN: Code duplicated, block: B:156:0x028b  */
    /* JADX WARN: Code duplicated, block: B:158:0x0297  */
    /* JADX WARN: Code duplicated, block: B:161:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0068  */
    /* JADX WARN: Code duplicated, block: B:35:0x0070  */
    /* JADX WARN: Code duplicated, block: B:36:0x0073  */
    /* JADX WARN: Code duplicated, block: B:38:0x0077  */
    /* JADX WARN: Code duplicated, block: B:41:0x007f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0085  */
    /* JADX WARN: Code duplicated, block: B:44:0x0088  */
    /* JADX WARN: Code duplicated, block: B:48:0x0090  */
    /* JADX WARN: Code duplicated, block: B:50:0x0094  */
    /* JADX WARN: Code duplicated, block: B:52:0x009c  */
    /* JADX WARN: Code duplicated, block: B:53:0x009f  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:74:0x00db  */
    /* JADX WARN: Code duplicated, block: B:75:0x00de  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:86:0x0100  */
    /* JADX WARN: Code duplicated, block: B:90:0x010a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0111  */
    /* JADX WARN: Code duplicated, block: B:94:0x0115  */
    /* JADX WARN: Code duplicated, block: B:96:0x011f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0122  */
    public static final void g(Modifier modifier, final String str, boolean z, final long j, final long j2, z2 z2Var, x1 x1Var, t tVar, boolean z2, r2 r2Var, final Function0<Unit> function0, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        boolean z3;
        long j3;
        z2 z2VarC;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z4;
        final Modifier modifier2;
        final x1 x1Var2;
        final boolean z5;
        final r2 r2Var2;
        final boolean z6;
        final z2 z2Var2;
        final t tVar2;
        d3 d3VarF;
        Modifier modifier3;
        x1 x1VarD;
        t tVar3;
        boolean z7;
        int i12;
        x1 x1Var3;
        z2 z2Var3;
        boolean z8;
        t tVar4;
        boolean z9;
        r2 r2VarE;
        int i13;
        int i14;
        int i15;
        int i16;
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Composer composerD = composer.D(1654687987);
        int i17 = i3 & 1;
        if (i17 != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= composerD.changed(str) ? 32 : 16;
        }
        int i18 = i3 & 4;
        if (i18 == 0) {
            if ((i & 384) == 0) {
                z3 = z;
                i4 |= composerD.w(z3) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
            }
            if ((i & 3072) == 0) {
                j3 = j;
                if (composerD.A(j3)) {
                    i16 = 2048;
                } else {
                    i16 = 1024;
                }
                i4 |= i16;
            } else {
                j3 = j;
            }
            if ((i & 24576) == 0) {
                if (composerD.A(j2)) {
                    i15 = 16384;
                } else {
                    i15 = 8192;
                }
                i4 |= i15;
            }
            if ((196608 & i) == 0) {
                if ((i3 & 32) == 0) {
                    z2VarC = z2Var;
                    int i19 = composerD.changed(z2VarC) ? 131072 : 65536;
                    i4 |= i19;
                } else {
                    z2VarC = z2Var;
                }
                i4 |= i19;
            } else {
                z2VarC = z2Var;
            }
            if ((i & 1572864) != 0) {
                if ((i3 & 64) == 0 || !composerD.changed(x1Var)) {
                    i14 = 524288;
                } else {
                    i14 = 1048576;
                }
                i4 |= i14;
            }
            i5 = i3 & 128;
            if (i5 != 0) {
                i4 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerD.changed(tVar)) {
                    i6 = 8388608;
                } else {
                    i6 = 4194304;
                }
                i4 |= i6;
            }
            i7 = i3 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE;
            if (i7 != 0) {
                if ((i & 100663296) == 0) {
                    if (composerD.w(z2)) {
                        i8 = 67108864;
                    } else {
                        i8 = 33554432;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 512;
                if (i9 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerD.changed(r2Var)) {
                            i10 = 536870912;
                        } else {
                            i10 = 268435456;
                        }
                        i4 |= i10;
                    }
                    if ((i2 & 6) == 0) {
                        if (composerD.R(function0)) {
                            i13 = 4;
                        } else {
                            i13 = 2;
                        }
                        i11 = i2 | i13;
                    } else {
                        i11 = i2;
                    }
                    if ((i4 & 306783379) == 306783378 || (i11 & 3) != 2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (composerD.g(z4, i4 & 1)) {
                        composerD.S();
                        if ((i & 1) != 0 || composerD.s()) {
                            if (i17 != 0) {
                                modifier3 = Modifier.a;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i18 != 0) {
                                z3 = true;
                            }
                            if ((i3 & 32) != 0) {
                                i4 &= -458753;
                                z2VarC = z2.c(u7.a.e(composerD, u7.b).C(), 0L, 0L, d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                            }
                            if ((i3 & 64) != 0) {
                                x1VarD = n0.h.d(pk0.a.d.a.c());
                                i4 = (-3670017) & i4;
                            } else {
                                x1VarD = x1Var;
                            }
                            if (i5 != 0) {
                                tVar3 = null;
                            } else {
                                tVar3 = tVar;
                            }
                            z7 = i7 == 0 ? z2 : true;
                            if (i9 != 0) {
                                int i20 = i4;
                                tVar4 = tVar3;
                                z9 = z3;
                                r2VarE = o2.e(pk0.a.c.a.f());
                                i12 = i20;
                                x1Var3 = x1VarD;
                                z2Var3 = z2VarC;
                                z8 = z7;
                            } else {
                                i12 = i4;
                                x1Var3 = x1VarD;
                                z2Var3 = z2VarC;
                                z8 = z7;
                                tVar4 = tVar3;
                                z9 = z3;
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(1654687987, i12, i11, "com.salesforce.android.smi.ui.internal.common.component.ActionButton (ActionButton.kt:36)");
                            }
                            Modifier modifierC = r.c(modifier3, composerD, i12 & 14);
                            int i21 = i11;
                            r0 r0VarD = r0.d(s0.a.a(composerD, s0.r), j3, j2, 0L, 0L, 12, (Object) null);
                            int i22 = i12 & 1008;
                            int i23 = i12 >> 3;
                            Modifier modifier4 = modifier3;
                            boolean z10 = z9;
                            d(modifierC, str, z10, r0VarD, z2Var3, x1Var3, tVar4, z8, r2VarE, function0, composerD, ((i21 << 27) & 1879048192) | (i23 & 234881024) | i22 | (57344 & i23) | (458752 & i23) | (3670016 & i23) | (29360128 & i23), 0);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            z6 = z10;
                            x1Var2 = x1Var3;
                            z5 = z8;
                            r2Var2 = r2VarE;
                            modifier2 = modifier4;
                            z2Var2 = z2Var3;
                            tVar2 = tVar4;
                        } else {
                            composerD.r();
                            if ((i3 & 32) != 0) {
                                i4 &= -458753;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                            }
                            modifier3 = modifier;
                            x1Var3 = x1Var;
                            z8 = z2;
                            i12 = i4;
                            z9 = z3;
                            z2Var3 = z2VarC;
                            tVar4 = tVar;
                        }
                        r2VarE = r2Var;
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1654687987, i12, i11, "com.salesforce.android.smi.ui.internal.common.component.ActionButton (ActionButton.kt:36)");
                        }
                        Modifier modifierC2 = r.c(modifier3, composerD, i12 & 14);
                        int i24 = i11;
                        r0 r0VarD2 = r0.d(s0.a.a(composerD, s0.r), j3, j2, 0L, 0L, 12, (Object) null);
                        int i25 = i12 & 1008;
                        int i26 = i12 >> 3;
                        Modifier modifier5 = modifier3;
                        boolean z11 = z9;
                        d(modifierC2, str, z11, r0VarD2, z2Var3, x1Var3, tVar4, z8, r2VarE, function0, composerD, ((i24 << 27) & 1879048192) | (i26 & 234881024) | i25 | (57344 & i26) | (458752 & i26) | (3670016 & i26) | (29360128 & i26), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        z6 = z11;
                        x1Var2 = x1Var3;
                        z5 = z8;
                        r2Var2 = r2VarE;
                        modifier2 = modifier5;
                        z2Var2 = z2Var3;
                        tVar2 = tVar4;
                    } else {
                        composerD.r();
                        modifier2 = modifier;
                        x1Var2 = x1Var;
                        z5 = z2;
                        r2Var2 = r2Var;
                        z6 = z3;
                        z2Var2 = z2VarC;
                        tVar2 = tVar;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: nj0.c
                            public final Object invoke(Object obj, Object obj2) {
                                return d.h(modifier2, str, z6, j, j2, z2Var2, x1Var2, tVar2, z5, r2Var2, function0, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                if ((i2 & 6) == 0) {
                    if (composerD.R(function0)) {
                        i13 = 4;
                    } else {
                        i13 = 2;
                    }
                    i11 = i2 | i13;
                } else {
                    i11 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                if (composerD.g(z4, i4 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.a;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i18 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 32) != 0) {
                            i4 &= -458753;
                            z2VarC = z2.c(u7.a.e(composerD, u7.b).C(), 0L, 0L, d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                        }
                        if ((i3 & 64) != 0) {
                            x1VarD = n0.h.d(pk0.a.d.a.c());
                            i4 = (-3670017) & i4;
                        } else {
                            x1VarD = x1Var;
                        }
                        if (i5 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar;
                        }
                        if (i7 == 0) {
                        }
                        if (i9 != 0) {
                            int i27 = i4;
                            tVar4 = tVar3;
                            z9 = z3;
                            r2VarE = o2.e(pk0.a.c.a.f());
                            i12 = i27;
                            x1Var3 = x1VarD;
                            z2Var3 = z2VarC;
                            z8 = z7;
                        } else {
                            i12 = i4;
                            x1Var3 = x1VarD;
                            z2Var3 = z2VarC;
                            z8 = z7;
                            tVar4 = tVar3;
                            z9 = z3;
                            r2VarE = r2Var;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.a;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i18 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 32) != 0) {
                            i4 &= -458753;
                            z2VarC = z2.c(u7.a.e(composerD, u7.b).C(), 0L, 0L, d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                        }
                        if ((i3 & 64) != 0) {
                            x1VarD = n0.h.d(pk0.a.d.a.c());
                            i4 = (-3670017) & i4;
                        } else {
                            x1VarD = x1Var;
                        }
                        if (i5 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar;
                        }
                        if (i7 == 0) {
                        }
                        if (i9 != 0) {
                            int i28 = i4;
                            tVar4 = tVar3;
                            z9 = z3;
                            r2VarE = o2.e(pk0.a.c.a.f());
                            i12 = i28;
                            x1Var3 = x1VarD;
                            z2Var3 = z2VarC;
                            z8 = z7;
                        } else {
                            i12 = i4;
                            x1Var3 = x1VarD;
                            z2Var3 = z2VarC;
                            z8 = z7;
                            tVar4 = tVar3;
                            z9 = z3;
                            r2VarE = r2Var;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1654687987, i12, i11, "com.salesforce.android.smi.ui.internal.common.component.ActionButton (ActionButton.kt:36)");
                    }
                    Modifier modifierC3 = r.c(modifier3, composerD, i12 & 14);
                    int i29 = i11;
                    r0 r0VarD3 = r0.d(s0.a.a(composerD, s0.r), j3, j2, 0L, 0L, 12, (Object) null);
                    int i210 = i12 & 1008;
                    int i211 = i12 >> 3;
                    Modifier modifier6 = modifier3;
                    boolean z12 = z9;
                    d(modifierC3, str, z12, r0VarD3, z2Var3, x1Var3, tVar4, z8, r2VarE, function0, composerD, ((i29 << 27) & 1879048192) | (i211 & 234881024) | i210 | (57344 & i211) | (458752 & i211) | (3670016 & i211) | (29360128 & i211), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    z6 = z12;
                    x1Var2 = x1Var3;
                    z5 = z8;
                    r2Var2 = r2VarE;
                    modifier2 = modifier6;
                    z2Var2 = z2Var3;
                    tVar2 = tVar4;
                } else {
                    composerD.r();
                    modifier2 = modifier;
                    x1Var2 = x1Var;
                    z5 = z2;
                    r2Var2 = r2Var;
                    z6 = z3;
                    z2Var2 = z2VarC;
                    tVar2 = tVar;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: nj0.c
                        public final Object invoke(Object obj, Object obj2) {
                            return d.h(modifier2, str, z6, j, j2, z2Var2, x1Var2, tVar2, z5, r2Var2, function0, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 100663296;
            i9 = i3 & 512;
            if (i9 != 0) {
                if ((i & 805306368) == 0) {
                    if (composerD.changed(r2Var)) {
                        i10 = 536870912;
                    } else {
                        i10 = 268435456;
                    }
                    i4 |= i10;
                }
                if ((i2 & 6) == 0) {
                    if (composerD.R(function0)) {
                        i13 = 4;
                    } else {
                        i13 = 2;
                    }
                    i11 = i2 | i13;
                } else {
                    i11 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                if (composerD.g(z4, i4 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.a;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i18 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 32) != 0) {
                            i4 &= -458753;
                            z2VarC = z2.c(u7.a.e(composerD, u7.b).C(), 0L, 0L, d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                        }
                        if ((i3 & 64) != 0) {
                            x1VarD = n0.h.d(pk0.a.d.a.c());
                            i4 = (-3670017) & i4;
                        } else {
                            x1VarD = x1Var;
                        }
                        if (i5 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar;
                        }
                        if (i7 == 0) {
                        }
                        if (i9 != 0) {
                            int i212 = i4;
                            tVar4 = tVar3;
                            z9 = z3;
                            r2VarE = o2.e(pk0.a.c.a.f());
                            i12 = i212;
                            x1Var3 = x1VarD;
                            z2Var3 = z2VarC;
                            z8 = z7;
                        } else {
                            i12 = i4;
                            x1Var3 = x1VarD;
                            z2Var3 = z2VarC;
                            z8 = z7;
                            tVar4 = tVar3;
                            z9 = z3;
                            r2VarE = r2Var;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.a;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i18 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 32) != 0) {
                            i4 &= -458753;
                            z2VarC = z2.c(u7.a.e(composerD, u7.b).C(), 0L, 0L, d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                        }
                        if ((i3 & 64) != 0) {
                            x1VarD = n0.h.d(pk0.a.d.a.c());
                            i4 = (-3670017) & i4;
                        } else {
                            x1VarD = x1Var;
                        }
                        if (i5 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar;
                        }
                        if (i7 == 0) {
                        }
                        if (i9 != 0) {
                            int i213 = i4;
                            tVar4 = tVar3;
                            z9 = z3;
                            r2VarE = o2.e(pk0.a.c.a.f());
                            i12 = i213;
                            x1Var3 = x1VarD;
                            z2Var3 = z2VarC;
                            z8 = z7;
                        } else {
                            i12 = i4;
                            x1Var3 = x1VarD;
                            z2Var3 = z2VarC;
                            z8 = z7;
                            tVar4 = tVar3;
                            z9 = z3;
                            r2VarE = r2Var;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1654687987, i12, i11, "com.salesforce.android.smi.ui.internal.common.component.ActionButton (ActionButton.kt:36)");
                    }
                    Modifier modifierC4 = r.c(modifier3, composerD, i12 & 14);
                    int i214 = i11;
                    r0 r0VarD4 = r0.d(s0.a.a(composerD, s0.r), j3, j2, 0L, 0L, 12, (Object) null);
                    int i215 = i12 & 1008;
                    int i216 = i12 >> 3;
                    Modifier modifier7 = modifier3;
                    boolean z13 = z9;
                    d(modifierC4, str, z13, r0VarD4, z2Var3, x1Var3, tVar4, z8, r2VarE, function0, composerD, ((i214 << 27) & 1879048192) | (i216 & 234881024) | i215 | (57344 & i216) | (458752 & i216) | (3670016 & i216) | (29360128 & i216), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    z6 = z13;
                    x1Var2 = x1Var3;
                    z5 = z8;
                    r2Var2 = r2VarE;
                    modifier2 = modifier7;
                    z2Var2 = z2Var3;
                    tVar2 = tVar4;
                } else {
                    composerD.r();
                    modifier2 = modifier;
                    x1Var2 = x1Var;
                    z5 = z2;
                    r2Var2 = r2Var;
                    z6 = z3;
                    z2Var2 = z2VarC;
                    tVar2 = tVar;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: nj0.c
                        public final Object invoke(Object obj, Object obj2) {
                            return d.h(modifier2, str, z6, j, j2, z2Var2, x1Var2, tVar2, z5, r2Var2, function0, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 805306368;
            if ((i2 & 6) == 0) {
                if (composerD.R(function0)) {
                    i13 = 4;
                } else {
                    i13 = 2;
                }
                i11 = i2 | i13;
            } else {
                i11 = i2;
            }
            if ((i4 & 306783379) == 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (composerD.g(z4, i4 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i17 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i18 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 32) != 0) {
                        i4 &= -458753;
                        z2VarC = z2.c(u7.a.e(composerD, u7.b).C(), 0L, 0L, d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                    }
                    if ((i3 & 64) != 0) {
                        x1VarD = n0.h.d(pk0.a.d.a.c());
                        i4 = (-3670017) & i4;
                    } else {
                        x1VarD = x1Var;
                    }
                    if (i5 != 0) {
                        tVar3 = null;
                    } else {
                        tVar3 = tVar;
                    }
                    if (i7 == 0) {
                    }
                    if (i9 != 0) {
                        int i217 = i4;
                        tVar4 = tVar3;
                        z9 = z3;
                        r2VarE = o2.e(pk0.a.c.a.f());
                        i12 = i217;
                        x1Var3 = x1VarD;
                        z2Var3 = z2VarC;
                        z8 = z7;
                    } else {
                        i12 = i4;
                        x1Var3 = x1VarD;
                        z2Var3 = z2VarC;
                        z8 = z7;
                        tVar4 = tVar3;
                        z9 = z3;
                        r2VarE = r2Var;
                    }
                } else {
                    if (i17 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i18 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 32) != 0) {
                        i4 &= -458753;
                        z2VarC = z2.c(u7.a.e(composerD, u7.b).C(), 0L, 0L, d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                    }
                    if ((i3 & 64) != 0) {
                        x1VarD = n0.h.d(pk0.a.d.a.c());
                        i4 = (-3670017) & i4;
                    } else {
                        x1VarD = x1Var;
                    }
                    if (i5 != 0) {
                        tVar3 = null;
                    } else {
                        tVar3 = tVar;
                    }
                    if (i7 == 0) {
                    }
                    if (i9 != 0) {
                        int i218 = i4;
                        tVar4 = tVar3;
                        z9 = z3;
                        r2VarE = o2.e(pk0.a.c.a.f());
                        i12 = i218;
                        x1Var3 = x1VarD;
                        z2Var3 = z2VarC;
                        z8 = z7;
                    } else {
                        i12 = i4;
                        x1Var3 = x1VarD;
                        z2Var3 = z2VarC;
                        z8 = z7;
                        tVar4 = tVar3;
                        z9 = z3;
                        r2VarE = r2Var;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1654687987, i12, i11, "com.salesforce.android.smi.ui.internal.common.component.ActionButton (ActionButton.kt:36)");
                }
                Modifier modifierC5 = r.c(modifier3, composerD, i12 & 14);
                int i219 = i11;
                r0 r0VarD5 = r0.d(s0.a.a(composerD, s0.r), j3, j2, 0L, 0L, 12, (Object) null);
                int i2110 = i12 & 1008;
                int i2111 = i12 >> 3;
                Modifier modifier8 = modifier3;
                boolean z14 = z9;
                d(modifierC5, str, z14, r0VarD5, z2Var3, x1Var3, tVar4, z8, r2VarE, function0, composerD, ((i219 << 27) & 1879048192) | (i2111 & 234881024) | i2110 | (57344 & i2111) | (458752 & i2111) | (3670016 & i2111) | (29360128 & i2111), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z6 = z14;
                x1Var2 = x1Var3;
                z5 = z8;
                r2Var2 = r2VarE;
                modifier2 = modifier8;
                z2Var2 = z2Var3;
                tVar2 = tVar4;
            } else {
                composerD.r();
                modifier2 = modifier;
                x1Var2 = x1Var;
                z5 = z2;
                r2Var2 = r2Var;
                z6 = z3;
                z2Var2 = z2VarC;
                tVar2 = tVar;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: nj0.c
                    public final Object invoke(Object obj, Object obj2) {
                        return d.h(modifier2, str, z6, j, j2, z2Var2, x1Var2, tVar2, z5, r2Var2, function0, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 384;
        z3 = z;
        if ((i & 3072) == 0) {
            j3 = j;
            if (composerD.A(j3)) {
                i16 = 2048;
            } else {
                i16 = 1024;
            }
            i4 |= i16;
        } else {
            j3 = j;
        }
        if ((i & 24576) == 0) {
            if (composerD.A(j2)) {
                i15 = 16384;
            } else {
                i15 = 8192;
            }
            i4 |= i15;
        }
        if ((196608 & i) == 0) {
            if ((i3 & 32) == 0) {
                z2VarC = z2Var;
                if (composerD.changed(z2VarC)) {
                }
                i4 |= i19;
            } else {
                z2VarC = z2Var;
            }
            i4 |= i19;
        } else {
            z2VarC = z2Var;
        }
        if ((i & 1572864) != 0) {
            if ((i3 & 64) == 0) {
                i14 = 524288;
            } else {
                i14 = 524288;
            }
            i4 |= i14;
        }
        i5 = i3 & 128;
        if (i5 != 0) {
            i4 |= 12582912;
        } else if ((i & 12582912) == 0) {
            if (composerD.changed(tVar)) {
                i6 = 8388608;
            } else {
                i6 = 4194304;
            }
            i4 |= i6;
        }
        i7 = i3 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE;
        if (i7 != 0) {
            if ((i & 100663296) == 0) {
                if (composerD.w(z2)) {
                    i8 = 67108864;
                } else {
                    i8 = 33554432;
                }
                i4 |= i8;
            }
            i9 = i3 & 512;
            if (i9 != 0) {
                if ((i & 805306368) == 0) {
                    if (composerD.changed(r2Var)) {
                        i10 = 536870912;
                    } else {
                        i10 = 268435456;
                    }
                    i4 |= i10;
                }
                if ((i2 & 6) == 0) {
                    if (composerD.R(function0)) {
                        i13 = 4;
                    } else {
                        i13 = 2;
                    }
                    i11 = i2 | i13;
                } else {
                    i11 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                if (composerD.g(z4, i4 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.a;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i18 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 32) != 0) {
                            i4 &= -458753;
                            z2VarC = z2.c(u7.a.e(composerD, u7.b).C(), 0L, 0L, d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                        }
                        if ((i3 & 64) != 0) {
                            x1VarD = n0.h.d(pk0.a.d.a.c());
                            i4 = (-3670017) & i4;
                        } else {
                            x1VarD = x1Var;
                        }
                        if (i5 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar;
                        }
                        if (i7 == 0) {
                        }
                        if (i9 != 0) {
                            int i2112 = i4;
                            tVar4 = tVar3;
                            z9 = z3;
                            r2VarE = o2.e(pk0.a.c.a.f());
                            i12 = i2112;
                            x1Var3 = x1VarD;
                            z2Var3 = z2VarC;
                            z8 = z7;
                        } else {
                            i12 = i4;
                            x1Var3 = x1VarD;
                            z2Var3 = z2VarC;
                            z8 = z7;
                            tVar4 = tVar3;
                            z9 = z3;
                            r2VarE = r2Var;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.a;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i18 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 32) != 0) {
                            i4 &= -458753;
                            z2VarC = z2.c(u7.a.e(composerD, u7.b).C(), 0L, 0L, d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                        }
                        if ((i3 & 64) != 0) {
                            x1VarD = n0.h.d(pk0.a.d.a.c());
                            i4 = (-3670017) & i4;
                        } else {
                            x1VarD = x1Var;
                        }
                        if (i5 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar;
                        }
                        if (i7 == 0) {
                        }
                        if (i9 != 0) {
                            int i2113 = i4;
                            tVar4 = tVar3;
                            z9 = z3;
                            r2VarE = o2.e(pk0.a.c.a.f());
                            i12 = i2113;
                            x1Var3 = x1VarD;
                            z2Var3 = z2VarC;
                            z8 = z7;
                        } else {
                            i12 = i4;
                            x1Var3 = x1VarD;
                            z2Var3 = z2VarC;
                            z8 = z7;
                            tVar4 = tVar3;
                            z9 = z3;
                            r2VarE = r2Var;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1654687987, i12, i11, "com.salesforce.android.smi.ui.internal.common.component.ActionButton (ActionButton.kt:36)");
                    }
                    Modifier modifierC6 = r.c(modifier3, composerD, i12 & 14);
                    int i2114 = i11;
                    r0 r0VarD6 = r0.d(s0.a.a(composerD, s0.r), j3, j2, 0L, 0L, 12, (Object) null);
                    int i2115 = i12 & 1008;
                    int i2116 = i12 >> 3;
                    Modifier modifier9 = modifier3;
                    boolean z15 = z9;
                    d(modifierC6, str, z15, r0VarD6, z2Var3, x1Var3, tVar4, z8, r2VarE, function0, composerD, ((i2114 << 27) & 1879048192) | (i2116 & 234881024) | i2115 | (57344 & i2116) | (458752 & i2116) | (3670016 & i2116) | (29360128 & i2116), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    z6 = z15;
                    x1Var2 = x1Var3;
                    z5 = z8;
                    r2Var2 = r2VarE;
                    modifier2 = modifier9;
                    z2Var2 = z2Var3;
                    tVar2 = tVar4;
                } else {
                    composerD.r();
                    modifier2 = modifier;
                    x1Var2 = x1Var;
                    z5 = z2;
                    r2Var2 = r2Var;
                    z6 = z3;
                    z2Var2 = z2VarC;
                    tVar2 = tVar;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: nj0.c
                        public final Object invoke(Object obj, Object obj2) {
                            return d.h(modifier2, str, z6, j, j2, z2Var2, x1Var2, tVar2, z5, r2Var2, function0, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 805306368;
            if ((i2 & 6) == 0) {
                if (composerD.R(function0)) {
                    i13 = 4;
                } else {
                    i13 = 2;
                }
                i11 = i2 | i13;
            } else {
                i11 = i2;
            }
            if ((i4 & 306783379) == 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (composerD.g(z4, i4 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i17 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i18 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 32) != 0) {
                        i4 &= -458753;
                        z2VarC = z2.c(u7.a.e(composerD, u7.b).C(), 0L, 0L, d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                    }
                    if ((i3 & 64) != 0) {
                        x1VarD = n0.h.d(pk0.a.d.a.c());
                        i4 = (-3670017) & i4;
                    } else {
                        x1VarD = x1Var;
                    }
                    if (i5 != 0) {
                        tVar3 = null;
                    } else {
                        tVar3 = tVar;
                    }
                    if (i7 == 0) {
                    }
                    if (i9 != 0) {
                        int i2117 = i4;
                        tVar4 = tVar3;
                        z9 = z3;
                        r2VarE = o2.e(pk0.a.c.a.f());
                        i12 = i2117;
                        x1Var3 = x1VarD;
                        z2Var3 = z2VarC;
                        z8 = z7;
                    } else {
                        i12 = i4;
                        x1Var3 = x1VarD;
                        z2Var3 = z2VarC;
                        z8 = z7;
                        tVar4 = tVar3;
                        z9 = z3;
                        r2VarE = r2Var;
                    }
                } else {
                    if (i17 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i18 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 32) != 0) {
                        i4 &= -458753;
                        z2VarC = z2.c(u7.a.e(composerD, u7.b).C(), 0L, 0L, d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                    }
                    if ((i3 & 64) != 0) {
                        x1VarD = n0.h.d(pk0.a.d.a.c());
                        i4 = (-3670017) & i4;
                    } else {
                        x1VarD = x1Var;
                    }
                    if (i5 != 0) {
                        tVar3 = null;
                    } else {
                        tVar3 = tVar;
                    }
                    if (i7 == 0) {
                    }
                    if (i9 != 0) {
                        int i2118 = i4;
                        tVar4 = tVar3;
                        z9 = z3;
                        r2VarE = o2.e(pk0.a.c.a.f());
                        i12 = i2118;
                        x1Var3 = x1VarD;
                        z2Var3 = z2VarC;
                        z8 = z7;
                    } else {
                        i12 = i4;
                        x1Var3 = x1VarD;
                        z2Var3 = z2VarC;
                        z8 = z7;
                        tVar4 = tVar3;
                        z9 = z3;
                        r2VarE = r2Var;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1654687987, i12, i11, "com.salesforce.android.smi.ui.internal.common.component.ActionButton (ActionButton.kt:36)");
                }
                Modifier modifierC7 = r.c(modifier3, composerD, i12 & 14);
                int i2119 = i11;
                r0 r0VarD7 = r0.d(s0.a.a(composerD, s0.r), j3, j2, 0L, 0L, 12, (Object) null);
                int i21110 = i12 & 1008;
                int i21111 = i12 >> 3;
                Modifier modifier10 = modifier3;
                boolean z16 = z9;
                d(modifierC7, str, z16, r0VarD7, z2Var3, x1Var3, tVar4, z8, r2VarE, function0, composerD, ((i2119 << 27) & 1879048192) | (i21111 & 234881024) | i21110 | (57344 & i21111) | (458752 & i21111) | (3670016 & i21111) | (29360128 & i21111), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z6 = z16;
                x1Var2 = x1Var3;
                z5 = z8;
                r2Var2 = r2VarE;
                modifier2 = modifier10;
                z2Var2 = z2Var3;
                tVar2 = tVar4;
            } else {
                composerD.r();
                modifier2 = modifier;
                x1Var2 = x1Var;
                z5 = z2;
                r2Var2 = r2Var;
                z6 = z3;
                z2Var2 = z2VarC;
                tVar2 = tVar;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: nj0.c
                    public final Object invoke(Object obj, Object obj2) {
                        return d.h(modifier2, str, z6, j, j2, z2Var2, x1Var2, tVar2, z5, r2Var2, function0, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 100663296;
        i9 = i3 & 512;
        if (i9 != 0) {
            if ((i & 805306368) == 0) {
                if (composerD.changed(r2Var)) {
                    i10 = 536870912;
                } else {
                    i10 = 268435456;
                }
                i4 |= i10;
            }
            if ((i2 & 6) == 0) {
                if (composerD.R(function0)) {
                    i13 = 4;
                } else {
                    i13 = 2;
                }
                i11 = i2 | i13;
            } else {
                i11 = i2;
            }
            if ((i4 & 306783379) == 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (composerD.g(z4, i4 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i17 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i18 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 32) != 0) {
                        i4 &= -458753;
                        z2VarC = z2.c(u7.a.e(composerD, u7.b).C(), 0L, 0L, d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                    }
                    if ((i3 & 64) != 0) {
                        x1VarD = n0.h.d(pk0.a.d.a.c());
                        i4 = (-3670017) & i4;
                    } else {
                        x1VarD = x1Var;
                    }
                    if (i5 != 0) {
                        tVar3 = null;
                    } else {
                        tVar3 = tVar;
                    }
                    if (i7 == 0) {
                    }
                    if (i9 != 0) {
                        int i21112 = i4;
                        tVar4 = tVar3;
                        z9 = z3;
                        r2VarE = o2.e(pk0.a.c.a.f());
                        i12 = i21112;
                        x1Var3 = x1VarD;
                        z2Var3 = z2VarC;
                        z8 = z7;
                    } else {
                        i12 = i4;
                        x1Var3 = x1VarD;
                        z2Var3 = z2VarC;
                        z8 = z7;
                        tVar4 = tVar3;
                        z9 = z3;
                        r2VarE = r2Var;
                    }
                } else {
                    if (i17 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i18 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 32) != 0) {
                        i4 &= -458753;
                        z2VarC = z2.c(u7.a.e(composerD, u7.b).C(), 0L, 0L, d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                    }
                    if ((i3 & 64) != 0) {
                        x1VarD = n0.h.d(pk0.a.d.a.c());
                        i4 = (-3670017) & i4;
                    } else {
                        x1VarD = x1Var;
                    }
                    if (i5 != 0) {
                        tVar3 = null;
                    } else {
                        tVar3 = tVar;
                    }
                    if (i7 == 0) {
                    }
                    if (i9 != 0) {
                        int i21113 = i4;
                        tVar4 = tVar3;
                        z9 = z3;
                        r2VarE = o2.e(pk0.a.c.a.f());
                        i12 = i21113;
                        x1Var3 = x1VarD;
                        z2Var3 = z2VarC;
                        z8 = z7;
                    } else {
                        i12 = i4;
                        x1Var3 = x1VarD;
                        z2Var3 = z2VarC;
                        z8 = z7;
                        tVar4 = tVar3;
                        z9 = z3;
                        r2VarE = r2Var;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1654687987, i12, i11, "com.salesforce.android.smi.ui.internal.common.component.ActionButton (ActionButton.kt:36)");
                }
                Modifier modifierC8 = r.c(modifier3, composerD, i12 & 14);
                int i21114 = i11;
                r0 r0VarD8 = r0.d(s0.a.a(composerD, s0.r), j3, j2, 0L, 0L, 12, (Object) null);
                int i21115 = i12 & 1008;
                int i21116 = i12 >> 3;
                Modifier modifier11 = modifier3;
                boolean z17 = z9;
                d(modifierC8, str, z17, r0VarD8, z2Var3, x1Var3, tVar4, z8, r2VarE, function0, composerD, ((i21114 << 27) & 1879048192) | (i21116 & 234881024) | i21115 | (57344 & i21116) | (458752 & i21116) | (3670016 & i21116) | (29360128 & i21116), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z6 = z17;
                x1Var2 = x1Var3;
                z5 = z8;
                r2Var2 = r2VarE;
                modifier2 = modifier11;
                z2Var2 = z2Var3;
                tVar2 = tVar4;
            } else {
                composerD.r();
                modifier2 = modifier;
                x1Var2 = x1Var;
                z5 = z2;
                r2Var2 = r2Var;
                z6 = z3;
                z2Var2 = z2VarC;
                tVar2 = tVar;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: nj0.c
                    public final Object invoke(Object obj, Object obj2) {
                        return d.h(modifier2, str, z6, j, j2, z2Var2, x1Var2, tVar2, z5, r2Var2, function0, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 805306368;
        if ((i2 & 6) == 0) {
            if (composerD.R(function0)) {
                i13 = 4;
            } else {
                i13 = 2;
            }
            i11 = i2 | i13;
        } else {
            i11 = i2;
        }
        if ((i4 & 306783379) == 306783378) {
            z4 = true;
        } else {
            z4 = true;
        }
        if (composerD.g(z4, i4 & 1)) {
            composerD.S();
            if ((i & 1) != 0) {
                if (i17 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier;
                }
                if (i18 != 0) {
                    z3 = true;
                }
                if ((i3 & 32) != 0) {
                    i4 &= -458753;
                    z2VarC = z2.c(u7.a.e(composerD, u7.b).C(), 0L, 0L, d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                }
                if ((i3 & 64) != 0) {
                    x1VarD = n0.h.d(pk0.a.d.a.c());
                    i4 = (-3670017) & i4;
                } else {
                    x1VarD = x1Var;
                }
                if (i5 != 0) {
                    tVar3 = null;
                } else {
                    tVar3 = tVar;
                }
                if (i7 == 0) {
                }
                if (i9 != 0) {
                    int i21117 = i4;
                    tVar4 = tVar3;
                    z9 = z3;
                    r2VarE = o2.e(pk0.a.c.a.f());
                    i12 = i21117;
                    x1Var3 = x1VarD;
                    z2Var3 = z2VarC;
                    z8 = z7;
                } else {
                    i12 = i4;
                    x1Var3 = x1VarD;
                    z2Var3 = z2VarC;
                    z8 = z7;
                    tVar4 = tVar3;
                    z9 = z3;
                    r2VarE = r2Var;
                }
            } else {
                if (i17 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier;
                }
                if (i18 != 0) {
                    z3 = true;
                }
                if ((i3 & 32) != 0) {
                    i4 &= -458753;
                    z2VarC = z2.c(u7.a.e(composerD, u7.b).C(), 0L, 0L, d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                }
                if ((i3 & 64) != 0) {
                    x1VarD = n0.h.d(pk0.a.d.a.c());
                    i4 = (-3670017) & i4;
                } else {
                    x1VarD = x1Var;
                }
                if (i5 != 0) {
                    tVar3 = null;
                } else {
                    tVar3 = tVar;
                }
                if (i7 == 0) {
                }
                if (i9 != 0) {
                    int i21118 = i4;
                    tVar4 = tVar3;
                    z9 = z3;
                    r2VarE = o2.e(pk0.a.c.a.f());
                    i12 = i21118;
                    x1Var3 = x1VarD;
                    z2Var3 = z2VarC;
                    z8 = z7;
                } else {
                    i12 = i4;
                    x1Var3 = x1VarD;
                    z2Var3 = z2VarC;
                    z8 = z7;
                    tVar4 = tVar3;
                    z9 = z3;
                    r2VarE = r2Var;
                }
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1654687987, i12, i11, "com.salesforce.android.smi.ui.internal.common.component.ActionButton (ActionButton.kt:36)");
            }
            Modifier modifierC9 = r.c(modifier3, composerD, i12 & 14);
            int i21119 = i11;
            r0 r0VarD9 = r0.d(s0.a.a(composerD, s0.r), j3, j2, 0L, 0L, 12, (Object) null);
            int i211110 = i12 & 1008;
            int i211111 = i12 >> 3;
            Modifier modifier12 = modifier3;
            boolean z18 = z9;
            d(modifierC9, str, z18, r0VarD9, z2Var3, x1Var3, tVar4, z8, r2VarE, function0, composerD, ((i21119 << 27) & 1879048192) | (i211111 & 234881024) | i211110 | (57344 & i211111) | (458752 & i211111) | (3670016 & i211111) | (29360128 & i211111), 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            z6 = z18;
            x1Var2 = x1Var3;
            z5 = z8;
            r2Var2 = r2VarE;
            modifier2 = modifier12;
            z2Var2 = z2Var3;
            tVar2 = tVar4;
        } else {
            composerD.r();
            modifier2 = modifier;
            x1Var2 = x1Var;
            z5 = z2;
            r2Var2 = r2Var;
            z6 = z3;
            z2Var2 = z2VarC;
            tVar2 = tVar;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: nj0.c
                public final Object invoke(Object obj, Object obj2) {
                    return d.h(modifier2, str, z6, j, j2, z2Var2, x1Var2, tVar2, z5, r2Var2, function0, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Modifier modifier, String str, boolean z, long j, long j2, z2 z2Var, x1 x1Var, t tVar, boolean z2, r2 r2Var, Function0 function0, int i, int i2, int i3, Composer composer, int i4) {
        g(modifier, str, z, j, j2, z2Var, x1Var, tVar, z2, r2Var, function0, composer, k2.a(i | 1), k2.a(i2), i3);
        return Unit.INSTANCE;
    }
}
