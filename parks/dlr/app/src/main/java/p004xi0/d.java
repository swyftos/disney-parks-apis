package p004xi0;

import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.t;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import i1.jg;
import i1.q0;
import i1.r0;
import i1.s0;
import i1.y0;
import i1.z7;
import j2.g;
import j3.g3;
import j3.o0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import l2.r;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import n3.a0;
import n3.e0;
import n3.z;
import org.bouncycastle.i18n.TextBundle;
import org.bouncycastle.pqc.crypto.crystals.dilithium.DilithiumEngine;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.a;
import u3.h;
import u3.j;
import u3.k;
import u3.q;
import u3.s;
import u3.u;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a}\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001au\u0010\u0019\u001a\u00020\u00132\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0001¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "", TextBundle.TEXT_ENTRY, "", "fillMaxWidth", "Landroidx/compose/ui/graphics/i0;", "containerColor", "contentColor", "Lj3/g3;", "style", "Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/foundation/t;", "border", "enabled", "Landroidx/compose/foundation/layout/s2;", "contentPadding", "Lkotlin/Function0;", "", "onClick", "g", "(Landroidx/compose/ui/e;Ljava/lang/String;ZJJLj3/g3;Landroidx/compose/ui/graphics/x1;Landroidx/compose/foundation/t;ZLandroidx/compose/foundation/layout/s2;Lkotlin/jvm/functions/Function0;Ln1/m;III)V", "Li1/q0;", "colors", "d", "(Landroidx/compose/ui/e;Ljava/lang/String;ZLi1/q0;Lj3/g3;Landroidx/compose/ui/graphics/x1;Landroidx/compose/foundation/t;ZLandroidx/compose/foundation/layout/s2;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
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
    public static final void d(@Nullable e eVar, @NotNull final String str, boolean z, @NotNull final q0 q0Var, @Nullable g3 g3Var, @Nullable x1 x1Var, @Nullable t tVar, boolean z2, @Nullable s2 s2Var, @NotNull final Function0<Unit> function0, @Nullable m mVar, final int i, final int i2) {
        e eVar2;
        int i3;
        boolean z3;
        g3 g3VarC;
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
        final s2 s2Var2;
        final e eVar3;
        final boolean z6;
        final g3 g3Var2;
        final x1 x1Var2;
        final t tVar3;
        w3 w3VarC;
        boolean z7;
        boolean z8;
        e eVar4;
        boolean z9;
        final g3 g3Var3;
        t tVar4;
        int i10;
        final s2 s2VarE;
        e eVarThen;
        int i11;
        int i12;
        Intrinsics.checkNotNullParameter(str, TextBundle.TEXT_ENTRY);
        Intrinsics.checkNotNullParameter(q0Var, "colors");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        m mVarA = mVar.A(991876659);
        int i13 = i2 & 1;
        if (i13 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.changed(str) ? 32 : 16;
        }
        int i14 = i2 & 4;
        if (i14 == 0) {
            if ((i & KyberEngine.KyberPolyBytes) == 0) {
                z3 = z;
                i3 |= mVarA.t(z3) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                if (mVarA.changed(q0Var)) {
                    i12 = NewHope.SENDB_BYTES;
                } else {
                    i12 = 1024;
                }
                i3 |= i12;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    g3VarC = g3Var;
                    int i15 = mVarA.changed(g3VarC) ? 16384 : 8192;
                    i3 |= i15;
                } else {
                    g3VarC = g3Var;
                }
                i3 |= i15;
            } else {
                g3VarC = g3Var;
            }
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    x1VarD = x1Var;
                    int i16 = mVarA.changed(x1VarD) ? 131072 : 65536;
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
                    if (mVarA.changed(tVar2)) {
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
                    if (mVarA.t(z2)) {
                        i7 = 8388608;
                    } else {
                        i7 = 4194304;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 256;
                if (i8 != 0) {
                    if ((i & 100663296) == 0) {
                        if (mVarA.changed(s2Var)) {
                            i9 = 67108864;
                        } else {
                            i9 = 33554432;
                        }
                        i3 |= i9;
                    }
                    if ((i & 805306368) == 0) {
                        if (mVarA.P(function0)) {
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
                    if (mVarA.e(z4, i3 & 1)) {
                        mVarA.Q();
                        if ((i & 1) != 0 || mVarA.p()) {
                            if (i13 != 0) {
                                eVar2 = e.a;
                            }
                            if (i14 != 0) {
                                z3 = true;
                            }
                            if ((i2 & 16) != 0) {
                                i3 &= -57345;
                                g3VarC = g3.c(z7.a.e(mVarA, z7.b).E(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                            }
                            if ((i2 & 32) != 0) {
                                x1VarD = o0.h.d(zj0.a.d.a.a());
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
                                e eVar5 = eVar2;
                                z8 = z7;
                                eVar4 = eVar5;
                                z9 = z3;
                                x1Var2 = x1VarD;
                                tVar4 = tVar2;
                                i10 = i3;
                                s2VarE = p2.e(zj0.a.c.a.f());
                                g3Var3 = g3VarC;
                            } else {
                                e eVar6 = eVar2;
                                z8 = z7;
                                eVar4 = eVar6;
                                z9 = z3;
                                g3Var3 = g3VarC;
                                x1Var2 = x1VarD;
                                tVar4 = tVar2;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(991876659, i10, -1, "com.salesforce.android.smi.ui.internal.common.component.ActionButton (ActionButton.kt:67)");
                            }
                            if (z9) {
                                eVarThen = eVar4.then(i3.h(e.a, 0.0f, 1, (Object) null));
                            } else {
                                eVarThen = eVar4;
                            }
                            s2 s2Var3 = s2VarE;
                            g3 g3Var4 = g3Var3;
                            boolean z10 = z8;
                            y0.i(function0, eVarThen, z10, x1Var2, q0Var, (s0) null, tVar4, (s2) null, (f0.m) null, v.e(-1049070535, true, new Function3() { // from class: xi0.a
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return d.e(s2VarE, str, g3Var3, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                                }
                            }, mVarA, 54), mVarA, ((i10 >> 27) & 14) | 805306368 | ((i10 >> 15) & 896) | ((i10 >> 6) & 7168) | ((i10 << 3) & 57344) | (i10 & 3670016), DilithiumEngine.DilithiumPolyT0PackedBytes);
                            if (w.P()) {
                                w.X();
                            }
                            z5 = z10;
                            tVar3 = tVar4;
                            g3Var2 = g3Var4;
                            z6 = z9;
                            s2Var2 = s2Var3;
                            eVar3 = eVar4;
                        } else {
                            mVarA.n();
                            if ((i2 & 16) != 0) {
                                i3 &= -57345;
                            }
                            if ((i2 & 32) != 0) {
                                i3 &= -458753;
                            }
                            eVar4 = eVar2;
                            z9 = z3;
                            g3Var3 = g3VarC;
                            x1Var2 = x1VarD;
                            tVar4 = tVar2;
                            z8 = z2;
                        }
                        i10 = i3;
                        s2VarE = s2Var;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(991876659, i10, -1, "com.salesforce.android.smi.ui.internal.common.component.ActionButton (ActionButton.kt:67)");
                        }
                        if (z9) {
                            eVarThen = eVar4.then(i3.h(e.a, 0.0f, 1, (Object) null));
                        } else {
                            eVarThen = eVar4;
                        }
                        s2 s2Var4 = s2VarE;
                        g3 g3Var5 = g3Var3;
                        boolean z11 = z8;
                        y0.i(function0, eVarThen, z11, x1Var2, q0Var, (s0) null, tVar4, (s2) null, (f0.m) null, v.e(-1049070535, true, new Function3() { // from class: xi0.a
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return d.e(s2VarE, str, g3Var3, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA, 54), mVarA, ((i10 >> 27) & 14) | 805306368 | ((i10 >> 15) & 896) | ((i10 >> 6) & 7168) | ((i10 << 3) & 57344) | (i10 & 3670016), DilithiumEngine.DilithiumPolyT0PackedBytes);
                        if (w.P()) {
                            w.X();
                        }
                        z5 = z11;
                        tVar3 = tVar4;
                        g3Var2 = g3Var5;
                        z6 = z9;
                        s2Var2 = s2Var4;
                        eVar3 = eVar4;
                    } else {
                        mVarA.n();
                        z5 = z2;
                        s2Var2 = s2Var;
                        eVar3 = eVar2;
                        z6 = z3;
                        g3Var2 = g3VarC;
                        x1Var2 = x1VarD;
                        tVar3 = tVar2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: xi0.b
                            public final Object invoke(Object obj, Object obj2) {
                                return d.f(eVar3, str, z6, q0Var, g3Var2, x1Var2, tVar3, z5, s2Var2, function0, i, i2, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 100663296;
                if ((i & 805306368) == 0) {
                    if (mVarA.P(function0)) {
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
                if (mVarA.e(z4, i3 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i13 != 0) {
                            eVar2 = e.a;
                        }
                        if (i14 != 0) {
                            z3 = true;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            g3VarC = g3.c(z7.a.e(mVarA, z7.b).E(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                        }
                        if ((i2 & 32) != 0) {
                            x1VarD = o0.h.d(zj0.a.d.a.a());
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
                            e eVar7 = eVar2;
                            z8 = z7;
                            eVar4 = eVar7;
                            z9 = z3;
                            x1Var2 = x1VarD;
                            tVar4 = tVar2;
                            i10 = i3;
                            s2VarE = p2.e(zj0.a.c.a.f());
                            g3Var3 = g3VarC;
                        } else {
                            e eVar8 = eVar2;
                            z8 = z7;
                            eVar4 = eVar8;
                            z9 = z3;
                            g3Var3 = g3VarC;
                            x1Var2 = x1VarD;
                            tVar4 = tVar2;
                            i10 = i3;
                            s2VarE = s2Var;
                        }
                    } else {
                        if (i13 != 0) {
                            eVar2 = e.a;
                        }
                        if (i14 != 0) {
                            z3 = true;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            g3VarC = g3.c(z7.a.e(mVarA, z7.b).E(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                        }
                        if ((i2 & 32) != 0) {
                            x1VarD = o0.h.d(zj0.a.d.a.a());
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
                            e eVar9 = eVar2;
                            z8 = z7;
                            eVar4 = eVar9;
                            z9 = z3;
                            x1Var2 = x1VarD;
                            tVar4 = tVar2;
                            i10 = i3;
                            s2VarE = p2.e(zj0.a.c.a.f());
                            g3Var3 = g3VarC;
                        } else {
                            e eVar10 = eVar2;
                            z8 = z7;
                            eVar4 = eVar10;
                            z9 = z3;
                            g3Var3 = g3VarC;
                            x1Var2 = x1VarD;
                            tVar4 = tVar2;
                            i10 = i3;
                            s2VarE = s2Var;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(991876659, i10, -1, "com.salesforce.android.smi.ui.internal.common.component.ActionButton (ActionButton.kt:67)");
                    }
                    if (z9) {
                        eVarThen = eVar4.then(i3.h(e.a, 0.0f, 1, (Object) null));
                    } else {
                        eVarThen = eVar4;
                    }
                    s2 s2Var5 = s2VarE;
                    g3 g3Var6 = g3Var3;
                    boolean z12 = z8;
                    y0.i(function0, eVarThen, z12, x1Var2, q0Var, (s0) null, tVar4, (s2) null, (f0.m) null, v.e(-1049070535, true, new Function3() { // from class: xi0.a
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return d.e(s2VarE, str, g3Var3, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i10 >> 27) & 14) | 805306368 | ((i10 >> 15) & 896) | ((i10 >> 6) & 7168) | ((i10 << 3) & 57344) | (i10 & 3670016), DilithiumEngine.DilithiumPolyT0PackedBytes);
                    if (w.P()) {
                        w.X();
                    }
                    z5 = z12;
                    tVar3 = tVar4;
                    g3Var2 = g3Var6;
                    z6 = z9;
                    s2Var2 = s2Var5;
                    eVar3 = eVar4;
                } else {
                    mVarA.n();
                    z5 = z2;
                    s2Var2 = s2Var;
                    eVar3 = eVar2;
                    z6 = z3;
                    g3Var2 = g3VarC;
                    x1Var2 = x1VarD;
                    tVar3 = tVar2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: xi0.b
                        public final Object invoke(Object obj, Object obj2) {
                            return d.f(eVar3, str, z6, q0Var, g3Var2, x1Var2, tVar3, z5, s2Var2, function0, i, i2, (m) obj, ((Integer) obj2).intValue());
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
                if (mVarA.t(z2)) {
                    i7 = 8388608;
                } else {
                    i7 = 4194304;
                }
                i3 |= i7;
            }
            i8 = i2 & 256;
            if (i8 != 0) {
                if ((i & 100663296) == 0) {
                    if (mVarA.changed(s2Var)) {
                        i9 = 67108864;
                    } else {
                        i9 = 33554432;
                    }
                    i3 |= i9;
                }
                if ((i & 805306368) == 0) {
                    if (mVarA.P(function0)) {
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
                if (mVarA.e(z4, i3 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i13 != 0) {
                            eVar2 = e.a;
                        }
                        if (i14 != 0) {
                            z3 = true;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            g3VarC = g3.c(z7.a.e(mVarA, z7.b).E(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                        }
                        if ((i2 & 32) != 0) {
                            x1VarD = o0.h.d(zj0.a.d.a.a());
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
                            e eVar11 = eVar2;
                            z8 = z7;
                            eVar4 = eVar11;
                            z9 = z3;
                            x1Var2 = x1VarD;
                            tVar4 = tVar2;
                            i10 = i3;
                            s2VarE = p2.e(zj0.a.c.a.f());
                            g3Var3 = g3VarC;
                        } else {
                            e eVar12 = eVar2;
                            z8 = z7;
                            eVar4 = eVar12;
                            z9 = z3;
                            g3Var3 = g3VarC;
                            x1Var2 = x1VarD;
                            tVar4 = tVar2;
                            i10 = i3;
                            s2VarE = s2Var;
                        }
                    } else {
                        if (i13 != 0) {
                            eVar2 = e.a;
                        }
                        if (i14 != 0) {
                            z3 = true;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            g3VarC = g3.c(z7.a.e(mVarA, z7.b).E(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                        }
                        if ((i2 & 32) != 0) {
                            x1VarD = o0.h.d(zj0.a.d.a.a());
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
                            e eVar13 = eVar2;
                            z8 = z7;
                            eVar4 = eVar13;
                            z9 = z3;
                            x1Var2 = x1VarD;
                            tVar4 = tVar2;
                            i10 = i3;
                            s2VarE = p2.e(zj0.a.c.a.f());
                            g3Var3 = g3VarC;
                        } else {
                            e eVar14 = eVar2;
                            z8 = z7;
                            eVar4 = eVar14;
                            z9 = z3;
                            g3Var3 = g3VarC;
                            x1Var2 = x1VarD;
                            tVar4 = tVar2;
                            i10 = i3;
                            s2VarE = s2Var;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(991876659, i10, -1, "com.salesforce.android.smi.ui.internal.common.component.ActionButton (ActionButton.kt:67)");
                    }
                    if (z9) {
                        eVarThen = eVar4.then(i3.h(e.a, 0.0f, 1, (Object) null));
                    } else {
                        eVarThen = eVar4;
                    }
                    s2 s2Var6 = s2VarE;
                    g3 g3Var7 = g3Var3;
                    boolean z13 = z8;
                    y0.i(function0, eVarThen, z13, x1Var2, q0Var, (s0) null, tVar4, (s2) null, (f0.m) null, v.e(-1049070535, true, new Function3() { // from class: xi0.a
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return d.e(s2VarE, str, g3Var3, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i10 >> 27) & 14) | 805306368 | ((i10 >> 15) & 896) | ((i10 >> 6) & 7168) | ((i10 << 3) & 57344) | (i10 & 3670016), DilithiumEngine.DilithiumPolyT0PackedBytes);
                    if (w.P()) {
                        w.X();
                    }
                    z5 = z13;
                    tVar3 = tVar4;
                    g3Var2 = g3Var7;
                    z6 = z9;
                    s2Var2 = s2Var6;
                    eVar3 = eVar4;
                } else {
                    mVarA.n();
                    z5 = z2;
                    s2Var2 = s2Var;
                    eVar3 = eVar2;
                    z6 = z3;
                    g3Var2 = g3VarC;
                    x1Var2 = x1VarD;
                    tVar3 = tVar2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: xi0.b
                        public final Object invoke(Object obj, Object obj2) {
                            return d.f(eVar3, str, z6, q0Var, g3Var2, x1Var2, tVar3, z5, s2Var2, function0, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 100663296;
            if ((i & 805306368) == 0) {
                if (mVarA.P(function0)) {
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
            if (mVarA.e(z4, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i13 != 0) {
                        eVar2 = e.a;
                    }
                    if (i14 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        g3VarC = g3.c(z7.a.e(mVarA, z7.b).E(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                    }
                    if ((i2 & 32) != 0) {
                        x1VarD = o0.h.d(zj0.a.d.a.a());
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
                        e eVar15 = eVar2;
                        z8 = z7;
                        eVar4 = eVar15;
                        z9 = z3;
                        x1Var2 = x1VarD;
                        tVar4 = tVar2;
                        i10 = i3;
                        s2VarE = p2.e(zj0.a.c.a.f());
                        g3Var3 = g3VarC;
                    } else {
                        e eVar16 = eVar2;
                        z8 = z7;
                        eVar4 = eVar16;
                        z9 = z3;
                        g3Var3 = g3VarC;
                        x1Var2 = x1VarD;
                        tVar4 = tVar2;
                        i10 = i3;
                        s2VarE = s2Var;
                    }
                } else {
                    if (i13 != 0) {
                        eVar2 = e.a;
                    }
                    if (i14 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        g3VarC = g3.c(z7.a.e(mVarA, z7.b).E(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                    }
                    if ((i2 & 32) != 0) {
                        x1VarD = o0.h.d(zj0.a.d.a.a());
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
                        e eVar17 = eVar2;
                        z8 = z7;
                        eVar4 = eVar17;
                        z9 = z3;
                        x1Var2 = x1VarD;
                        tVar4 = tVar2;
                        i10 = i3;
                        s2VarE = p2.e(zj0.a.c.a.f());
                        g3Var3 = g3VarC;
                    } else {
                        e eVar18 = eVar2;
                        z8 = z7;
                        eVar4 = eVar18;
                        z9 = z3;
                        g3Var3 = g3VarC;
                        x1Var2 = x1VarD;
                        tVar4 = tVar2;
                        i10 = i3;
                        s2VarE = s2Var;
                    }
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(991876659, i10, -1, "com.salesforce.android.smi.ui.internal.common.component.ActionButton (ActionButton.kt:67)");
                }
                if (z9) {
                    eVarThen = eVar4.then(i3.h(e.a, 0.0f, 1, (Object) null));
                } else {
                    eVarThen = eVar4;
                }
                s2 s2Var7 = s2VarE;
                g3 g3Var8 = g3Var3;
                boolean z14 = z8;
                y0.i(function0, eVarThen, z14, x1Var2, q0Var, (s0) null, tVar4, (s2) null, (f0.m) null, v.e(-1049070535, true, new Function3() { // from class: xi0.a
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return d.e(s2VarE, str, g3Var3, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, ((i10 >> 27) & 14) | 805306368 | ((i10 >> 15) & 896) | ((i10 >> 6) & 7168) | ((i10 << 3) & 57344) | (i10 & 3670016), DilithiumEngine.DilithiumPolyT0PackedBytes);
                if (w.P()) {
                    w.X();
                }
                z5 = z14;
                tVar3 = tVar4;
                g3Var2 = g3Var8;
                z6 = z9;
                s2Var2 = s2Var7;
                eVar3 = eVar4;
            } else {
                mVarA.n();
                z5 = z2;
                s2Var2 = s2Var;
                eVar3 = eVar2;
                z6 = z3;
                g3Var2 = g3VarC;
                x1Var2 = x1VarD;
                tVar3 = tVar2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: xi0.b
                    public final Object invoke(Object obj, Object obj2) {
                        return d.f(eVar3, str, z6, q0Var, g3Var2, x1Var2, tVar3, z5, s2Var2, function0, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= KyberEngine.KyberPolyBytes;
        z3 = z;
        if ((i & 3072) == 0) {
            if (mVarA.changed(q0Var)) {
                i12 = NewHope.SENDB_BYTES;
            } else {
                i12 = 1024;
            }
            i3 |= i12;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                g3VarC = g3Var;
                if (mVarA.changed(g3VarC)) {
                }
                i3 |= i15;
            } else {
                g3VarC = g3Var;
            }
            i3 |= i15;
        } else {
            g3VarC = g3Var;
        }
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
                x1VarD = x1Var;
                if (mVarA.changed(x1VarD)) {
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
                if (mVarA.changed(tVar2)) {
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
                if (mVarA.t(z2)) {
                    i7 = 8388608;
                } else {
                    i7 = 4194304;
                }
                i3 |= i7;
            }
            i8 = i2 & 256;
            if (i8 != 0) {
                if ((i & 100663296) == 0) {
                    if (mVarA.changed(s2Var)) {
                        i9 = 67108864;
                    } else {
                        i9 = 33554432;
                    }
                    i3 |= i9;
                }
                if ((i & 805306368) == 0) {
                    if (mVarA.P(function0)) {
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
                if (mVarA.e(z4, i3 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i13 != 0) {
                            eVar2 = e.a;
                        }
                        if (i14 != 0) {
                            z3 = true;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            g3VarC = g3.c(z7.a.e(mVarA, z7.b).E(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                        }
                        if ((i2 & 32) != 0) {
                            x1VarD = o0.h.d(zj0.a.d.a.a());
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
                            e eVar19 = eVar2;
                            z8 = z7;
                            eVar4 = eVar19;
                            z9 = z3;
                            x1Var2 = x1VarD;
                            tVar4 = tVar2;
                            i10 = i3;
                            s2VarE = p2.e(zj0.a.c.a.f());
                            g3Var3 = g3VarC;
                        } else {
                            e eVar110 = eVar2;
                            z8 = z7;
                            eVar4 = eVar110;
                            z9 = z3;
                            g3Var3 = g3VarC;
                            x1Var2 = x1VarD;
                            tVar4 = tVar2;
                            i10 = i3;
                            s2VarE = s2Var;
                        }
                    } else {
                        if (i13 != 0) {
                            eVar2 = e.a;
                        }
                        if (i14 != 0) {
                            z3 = true;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            g3VarC = g3.c(z7.a.e(mVarA, z7.b).E(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                        }
                        if ((i2 & 32) != 0) {
                            x1VarD = o0.h.d(zj0.a.d.a.a());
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
                            e eVar111 = eVar2;
                            z8 = z7;
                            eVar4 = eVar111;
                            z9 = z3;
                            x1Var2 = x1VarD;
                            tVar4 = tVar2;
                            i10 = i3;
                            s2VarE = p2.e(zj0.a.c.a.f());
                            g3Var3 = g3VarC;
                        } else {
                            e eVar112 = eVar2;
                            z8 = z7;
                            eVar4 = eVar112;
                            z9 = z3;
                            g3Var3 = g3VarC;
                            x1Var2 = x1VarD;
                            tVar4 = tVar2;
                            i10 = i3;
                            s2VarE = s2Var;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(991876659, i10, -1, "com.salesforce.android.smi.ui.internal.common.component.ActionButton (ActionButton.kt:67)");
                    }
                    if (z9) {
                        eVarThen = eVar4.then(i3.h(e.a, 0.0f, 1, (Object) null));
                    } else {
                        eVarThen = eVar4;
                    }
                    s2 s2Var8 = s2VarE;
                    g3 g3Var9 = g3Var3;
                    boolean z15 = z8;
                    y0.i(function0, eVarThen, z15, x1Var2, q0Var, (s0) null, tVar4, (s2) null, (f0.m) null, v.e(-1049070535, true, new Function3() { // from class: xi0.a
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return d.e(s2VarE, str, g3Var3, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i10 >> 27) & 14) | 805306368 | ((i10 >> 15) & 896) | ((i10 >> 6) & 7168) | ((i10 << 3) & 57344) | (i10 & 3670016), DilithiumEngine.DilithiumPolyT0PackedBytes);
                    if (w.P()) {
                        w.X();
                    }
                    z5 = z15;
                    tVar3 = tVar4;
                    g3Var2 = g3Var9;
                    z6 = z9;
                    s2Var2 = s2Var8;
                    eVar3 = eVar4;
                } else {
                    mVarA.n();
                    z5 = z2;
                    s2Var2 = s2Var;
                    eVar3 = eVar2;
                    z6 = z3;
                    g3Var2 = g3VarC;
                    x1Var2 = x1VarD;
                    tVar3 = tVar2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: xi0.b
                        public final Object invoke(Object obj, Object obj2) {
                            return d.f(eVar3, str, z6, q0Var, g3Var2, x1Var2, tVar3, z5, s2Var2, function0, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 100663296;
            if ((i & 805306368) == 0) {
                if (mVarA.P(function0)) {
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
            if (mVarA.e(z4, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i13 != 0) {
                        eVar2 = e.a;
                    }
                    if (i14 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        g3VarC = g3.c(z7.a.e(mVarA, z7.b).E(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                    }
                    if ((i2 & 32) != 0) {
                        x1VarD = o0.h.d(zj0.a.d.a.a());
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
                        e eVar113 = eVar2;
                        z8 = z7;
                        eVar4 = eVar113;
                        z9 = z3;
                        x1Var2 = x1VarD;
                        tVar4 = tVar2;
                        i10 = i3;
                        s2VarE = p2.e(zj0.a.c.a.f());
                        g3Var3 = g3VarC;
                    } else {
                        e eVar114 = eVar2;
                        z8 = z7;
                        eVar4 = eVar114;
                        z9 = z3;
                        g3Var3 = g3VarC;
                        x1Var2 = x1VarD;
                        tVar4 = tVar2;
                        i10 = i3;
                        s2VarE = s2Var;
                    }
                } else {
                    if (i13 != 0) {
                        eVar2 = e.a;
                    }
                    if (i14 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        g3VarC = g3.c(z7.a.e(mVarA, z7.b).E(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                    }
                    if ((i2 & 32) != 0) {
                        x1VarD = o0.h.d(zj0.a.d.a.a());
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
                        e eVar115 = eVar2;
                        z8 = z7;
                        eVar4 = eVar115;
                        z9 = z3;
                        x1Var2 = x1VarD;
                        tVar4 = tVar2;
                        i10 = i3;
                        s2VarE = p2.e(zj0.a.c.a.f());
                        g3Var3 = g3VarC;
                    } else {
                        e eVar116 = eVar2;
                        z8 = z7;
                        eVar4 = eVar116;
                        z9 = z3;
                        g3Var3 = g3VarC;
                        x1Var2 = x1VarD;
                        tVar4 = tVar2;
                        i10 = i3;
                        s2VarE = s2Var;
                    }
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(991876659, i10, -1, "com.salesforce.android.smi.ui.internal.common.component.ActionButton (ActionButton.kt:67)");
                }
                if (z9) {
                    eVarThen = eVar4.then(i3.h(e.a, 0.0f, 1, (Object) null));
                } else {
                    eVarThen = eVar4;
                }
                s2 s2Var9 = s2VarE;
                g3 g3Var10 = g3Var3;
                boolean z16 = z8;
                y0.i(function0, eVarThen, z16, x1Var2, q0Var, (s0) null, tVar4, (s2) null, (f0.m) null, v.e(-1049070535, true, new Function3() { // from class: xi0.a
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return d.e(s2VarE, str, g3Var3, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, ((i10 >> 27) & 14) | 805306368 | ((i10 >> 15) & 896) | ((i10 >> 6) & 7168) | ((i10 << 3) & 57344) | (i10 & 3670016), DilithiumEngine.DilithiumPolyT0PackedBytes);
                if (w.P()) {
                    w.X();
                }
                z5 = z16;
                tVar3 = tVar4;
                g3Var2 = g3Var10;
                z6 = z9;
                s2Var2 = s2Var9;
                eVar3 = eVar4;
            } else {
                mVarA.n();
                z5 = z2;
                s2Var2 = s2Var;
                eVar3 = eVar2;
                z6 = z3;
                g3Var2 = g3VarC;
                x1Var2 = x1VarD;
                tVar3 = tVar2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: xi0.b
                    public final Object invoke(Object obj, Object obj2) {
                        return d.f(eVar3, str, z6, q0Var, g3Var2, x1Var2, tVar3, z5, s2Var2, function0, i, i2, (m) obj, ((Integer) obj2).intValue());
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
            if (mVarA.t(z2)) {
                i7 = 8388608;
            } else {
                i7 = 4194304;
            }
            i3 |= i7;
        }
        i8 = i2 & 256;
        if (i8 != 0) {
            if ((i & 100663296) == 0) {
                if (mVarA.changed(s2Var)) {
                    i9 = 67108864;
                } else {
                    i9 = 33554432;
                }
                i3 |= i9;
            }
            if ((i & 805306368) == 0) {
                if (mVarA.P(function0)) {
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
            if (mVarA.e(z4, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i13 != 0) {
                        eVar2 = e.a;
                    }
                    if (i14 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        g3VarC = g3.c(z7.a.e(mVarA, z7.b).E(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                    }
                    if ((i2 & 32) != 0) {
                        x1VarD = o0.h.d(zj0.a.d.a.a());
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
                        e eVar117 = eVar2;
                        z8 = z7;
                        eVar4 = eVar117;
                        z9 = z3;
                        x1Var2 = x1VarD;
                        tVar4 = tVar2;
                        i10 = i3;
                        s2VarE = p2.e(zj0.a.c.a.f());
                        g3Var3 = g3VarC;
                    } else {
                        e eVar118 = eVar2;
                        z8 = z7;
                        eVar4 = eVar118;
                        z9 = z3;
                        g3Var3 = g3VarC;
                        x1Var2 = x1VarD;
                        tVar4 = tVar2;
                        i10 = i3;
                        s2VarE = s2Var;
                    }
                } else {
                    if (i13 != 0) {
                        eVar2 = e.a;
                    }
                    if (i14 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        g3VarC = g3.c(z7.a.e(mVarA, z7.b).E(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                    }
                    if ((i2 & 32) != 0) {
                        x1VarD = o0.h.d(zj0.a.d.a.a());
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
                        e eVar119 = eVar2;
                        z8 = z7;
                        eVar4 = eVar119;
                        z9 = z3;
                        x1Var2 = x1VarD;
                        tVar4 = tVar2;
                        i10 = i3;
                        s2VarE = p2.e(zj0.a.c.a.f());
                        g3Var3 = g3VarC;
                    } else {
                        e eVar1110 = eVar2;
                        z8 = z7;
                        eVar4 = eVar1110;
                        z9 = z3;
                        g3Var3 = g3VarC;
                        x1Var2 = x1VarD;
                        tVar4 = tVar2;
                        i10 = i3;
                        s2VarE = s2Var;
                    }
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(991876659, i10, -1, "com.salesforce.android.smi.ui.internal.common.component.ActionButton (ActionButton.kt:67)");
                }
                if (z9) {
                    eVarThen = eVar4.then(i3.h(e.a, 0.0f, 1, (Object) null));
                } else {
                    eVarThen = eVar4;
                }
                s2 s2Var10 = s2VarE;
                g3 g3Var11 = g3Var3;
                boolean z17 = z8;
                y0.i(function0, eVarThen, z17, x1Var2, q0Var, (s0) null, tVar4, (s2) null, (f0.m) null, v.e(-1049070535, true, new Function3() { // from class: xi0.a
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return d.e(s2VarE, str, g3Var3, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, ((i10 >> 27) & 14) | 805306368 | ((i10 >> 15) & 896) | ((i10 >> 6) & 7168) | ((i10 << 3) & 57344) | (i10 & 3670016), DilithiumEngine.DilithiumPolyT0PackedBytes);
                if (w.P()) {
                    w.X();
                }
                z5 = z17;
                tVar3 = tVar4;
                g3Var2 = g3Var11;
                z6 = z9;
                s2Var2 = s2Var10;
                eVar3 = eVar4;
            } else {
                mVarA.n();
                z5 = z2;
                s2Var2 = s2Var;
                eVar3 = eVar2;
                z6 = z3;
                g3Var2 = g3VarC;
                x1Var2 = x1VarD;
                tVar3 = tVar2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: xi0.b
                    public final Object invoke(Object obj, Object obj2) {
                        return d.f(eVar3, str, z6, q0Var, g3Var2, x1Var2, tVar3, z5, s2Var2, function0, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 100663296;
        if ((i & 805306368) == 0) {
            if (mVarA.P(function0)) {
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
        if (mVarA.e(z4, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0) {
                if (i13 != 0) {
                    eVar2 = e.a;
                }
                if (i14 != 0) {
                    z3 = true;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                    g3VarC = g3.c(z7.a.e(mVarA, z7.b).E(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                }
                if ((i2 & 32) != 0) {
                    x1VarD = o0.h.d(zj0.a.d.a.a());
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
                    e eVar1111 = eVar2;
                    z8 = z7;
                    eVar4 = eVar1111;
                    z9 = z3;
                    x1Var2 = x1VarD;
                    tVar4 = tVar2;
                    i10 = i3;
                    s2VarE = p2.e(zj0.a.c.a.f());
                    g3Var3 = g3VarC;
                } else {
                    e eVar1112 = eVar2;
                    z8 = z7;
                    eVar4 = eVar1112;
                    z9 = z3;
                    g3Var3 = g3VarC;
                    x1Var2 = x1VarD;
                    tVar4 = tVar2;
                    i10 = i3;
                    s2VarE = s2Var;
                }
            } else {
                if (i13 != 0) {
                    eVar2 = e.a;
                }
                if (i14 != 0) {
                    z3 = true;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                    g3VarC = g3.c(z7.a.e(mVarA, z7.b).E(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                }
                if ((i2 & 32) != 0) {
                    x1VarD = o0.h.d(zj0.a.d.a.a());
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
                    e eVar1113 = eVar2;
                    z8 = z7;
                    eVar4 = eVar1113;
                    z9 = z3;
                    x1Var2 = x1VarD;
                    tVar4 = tVar2;
                    i10 = i3;
                    s2VarE = p2.e(zj0.a.c.a.f());
                    g3Var3 = g3VarC;
                } else {
                    e eVar1114 = eVar2;
                    z8 = z7;
                    eVar4 = eVar1114;
                    z9 = z3;
                    g3Var3 = g3VarC;
                    x1Var2 = x1VarD;
                    tVar4 = tVar2;
                    i10 = i3;
                    s2VarE = s2Var;
                }
            }
            mVarA.H();
            if (w.P()) {
                w.Y(991876659, i10, -1, "com.salesforce.android.smi.ui.internal.common.component.ActionButton (ActionButton.kt:67)");
            }
            if (z9) {
                eVarThen = eVar4.then(i3.h(e.a, 0.0f, 1, (Object) null));
            } else {
                eVarThen = eVar4;
            }
            s2 s2Var11 = s2VarE;
            g3 g3Var12 = g3Var3;
            boolean z18 = z8;
            y0.i(function0, eVarThen, z18, x1Var2, q0Var, (s0) null, tVar4, (s2) null, (f0.m) null, v.e(-1049070535, true, new Function3() { // from class: xi0.a
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return d.e(s2VarE, str, g3Var3, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, ((i10 >> 27) & 14) | 805306368 | ((i10 >> 15) & 896) | ((i10 >> 6) & 7168) | ((i10 << 3) & 57344) | (i10 & 3670016), DilithiumEngine.DilithiumPolyT0PackedBytes);
            if (w.P()) {
                w.X();
            }
            z5 = z18;
            tVar3 = tVar4;
            g3Var2 = g3Var12;
            z6 = z9;
            s2Var2 = s2Var11;
            eVar3 = eVar4;
        } else {
            mVarA.n();
            z5 = z2;
            s2Var2 = s2Var;
            eVar3 = eVar2;
            z6 = z3;
            g3Var2 = g3VarC;
            x1Var2 = x1VarD;
            tVar3 = tVar2;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: xi0.b
                public final Object invoke(Object obj, Object obj2) {
                    return d.f(eVar3, str, z6, q0Var, g3Var2, x1Var2, tVar3, z5, s2Var2, function0, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(s2 s2Var, String str, g3 g3Var, f3 f3Var, m mVar, int i) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$ElevatedButton");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (w.P()) {
                w.Y(-1049070535, i, -1, "com.salesforce.android.smi.ui.internal.common.component.ActionButton.<anonymous> (ActionButton.kt:83)");
            }
            jg.j(str, p2.l(e.a, s2Var), 0L, (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, g3Var, mVar, 0, 0, 131068);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(e eVar, String str, boolean z, q0 q0Var, g3 g3Var, x1 x1Var, t tVar, boolean z2, s2 s2Var, Function0 function0, int i, int i2, m mVar, int i3) {
        d(eVar, str, z, q0Var, g3Var, x1Var, tVar, z2, s2Var, function0, mVar, b3.a(i | 1), i2);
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
    public static final void g(@Nullable e eVar, @NotNull final String str, boolean z, final long j, final long j2, @Nullable g3 g3Var, @Nullable x1 x1Var, @Nullable t tVar, boolean z2, @Nullable s2 s2Var, @NotNull final Function0<Unit> function0, @Nullable m mVar, final int i, final int i2, final int i3) {
        int i4;
        boolean z3;
        long j3;
        g3 g3VarC;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z4;
        final e eVar2;
        final x1 x1Var2;
        final boolean z5;
        final s2 s2Var2;
        final boolean z6;
        final g3 g3Var2;
        final t tVar2;
        w3 w3VarC;
        e eVar3;
        x1 x1VarD;
        t tVar3;
        boolean z7;
        int i12;
        x1 x1Var3;
        g3 g3Var3;
        boolean z8;
        t tVar4;
        boolean z9;
        s2 s2VarE;
        int i13;
        int i14;
        int i15;
        int i16;
        Intrinsics.checkNotNullParameter(str, TextBundle.TEXT_ENTRY);
        Intrinsics.checkNotNullParameter(function0, "onClick");
        m mVarA = mVar.A(1654687987);
        int i17 = i3 & 1;
        if (i17 != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = (mVarA.changed(eVar) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= mVarA.changed(str) ? 32 : 16;
        }
        int i18 = i3 & 4;
        if (i18 == 0) {
            if ((i & KyberEngine.KyberPolyBytes) == 0) {
                z3 = z;
                i4 |= mVarA.t(z3) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                j3 = j;
                if (mVarA.x(j3)) {
                    i16 = NewHope.SENDB_BYTES;
                } else {
                    i16 = 1024;
                }
                i4 |= i16;
            } else {
                j3 = j;
            }
            if ((i & 24576) == 0) {
                if (mVarA.x(j2)) {
                    i15 = 16384;
                } else {
                    i15 = 8192;
                }
                i4 |= i15;
            }
            if ((196608 & i) == 0) {
                if ((i3 & 32) == 0) {
                    g3VarC = g3Var;
                    int i19 = mVarA.changed(g3VarC) ? 131072 : 65536;
                    i4 |= i19;
                } else {
                    g3VarC = g3Var;
                }
                i4 |= i19;
            } else {
                g3VarC = g3Var;
            }
            if ((i & 1572864) != 0) {
                if ((i3 & 64) == 0 || !mVarA.changed(x1Var)) {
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
                if (mVarA.changed(tVar)) {
                    i6 = 8388608;
                } else {
                    i6 = 4194304;
                }
                i4 |= i6;
            }
            i7 = i3 & 256;
            if (i7 != 0) {
                if ((i & 100663296) == 0) {
                    if (mVarA.t(z2)) {
                        i8 = 67108864;
                    } else {
                        i8 = 33554432;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 512;
                if (i9 != 0) {
                    if ((i & 805306368) == 0) {
                        if (mVarA.changed(s2Var)) {
                            i10 = 536870912;
                        } else {
                            i10 = 268435456;
                        }
                        i4 |= i10;
                    }
                    if ((i2 & 6) == 0) {
                        if (mVarA.P(function0)) {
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
                    if (mVarA.e(z4, i4 & 1)) {
                        mVarA.Q();
                        if ((i & 1) != 0 || mVarA.p()) {
                            if (i17 != 0) {
                                eVar3 = e.a;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i18 != 0) {
                                z3 = true;
                            }
                            if ((i3 & 32) != 0) {
                                i4 &= -458753;
                                g3VarC = g3.c(z7.a.e(mVarA, z7.b).E(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                            }
                            if ((i3 & 64) != 0) {
                                x1VarD = o0.h.d(zj0.a.d.a.c());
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
                                s2VarE = p2.e(zj0.a.c.a.f());
                                i12 = i20;
                                x1Var3 = x1VarD;
                                g3Var3 = g3VarC;
                                z8 = z7;
                            } else {
                                i12 = i4;
                                x1Var3 = x1VarD;
                                g3Var3 = g3VarC;
                                z8 = z7;
                                tVar4 = tVar3;
                                z9 = z3;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(1654687987, i12, i11, "com.salesforce.android.smi.ui.internal.common.component.ActionButton (ActionButton.kt:36)");
                            }
                            e eVarC = r.c(eVar3, mVarA, i12 & 14);
                            int i21 = i11;
                            q0 q0VarD = q0.d(r0.a.a(mVarA, r0.r), j3, j2, 0L, 0L, 12, (Object) null);
                            int i22 = i12 & 1008;
                            int i23 = i12 >> 3;
                            e eVar4 = eVar3;
                            boolean z10 = z9;
                            d(eVarC, str, z10, q0VarD, g3Var3, x1Var3, tVar4, z8, s2VarE, function0, mVarA, ((i21 << 27) & 1879048192) | (i23 & 234881024) | i22 | (57344 & i23) | (458752 & i23) | (3670016 & i23) | (29360128 & i23), 0);
                            if (w.P()) {
                                w.X();
                            }
                            z6 = z10;
                            x1Var2 = x1Var3;
                            z5 = z8;
                            s2Var2 = s2VarE;
                            eVar2 = eVar4;
                            g3Var2 = g3Var3;
                            tVar2 = tVar4;
                        } else {
                            mVarA.n();
                            if ((i3 & 32) != 0) {
                                i4 &= -458753;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                            }
                            eVar3 = eVar;
                            x1Var3 = x1Var;
                            z8 = z2;
                            i12 = i4;
                            z9 = z3;
                            g3Var3 = g3VarC;
                            tVar4 = tVar;
                        }
                        s2VarE = s2Var;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(1654687987, i12, i11, "com.salesforce.android.smi.ui.internal.common.component.ActionButton (ActionButton.kt:36)");
                        }
                        e eVarC2 = r.c(eVar3, mVarA, i12 & 14);
                        int i24 = i11;
                        q0 q0VarD2 = q0.d(r0.a.a(mVarA, r0.r), j3, j2, 0L, 0L, 12, (Object) null);
                        int i25 = i12 & 1008;
                        int i26 = i12 >> 3;
                        e eVar5 = eVar3;
                        boolean z11 = z9;
                        d(eVarC2, str, z11, q0VarD2, g3Var3, x1Var3, tVar4, z8, s2VarE, function0, mVarA, ((i24 << 27) & 1879048192) | (i26 & 234881024) | i25 | (57344 & i26) | (458752 & i26) | (3670016 & i26) | (29360128 & i26), 0);
                        if (w.P()) {
                            w.X();
                        }
                        z6 = z11;
                        x1Var2 = x1Var3;
                        z5 = z8;
                        s2Var2 = s2VarE;
                        eVar2 = eVar5;
                        g3Var2 = g3Var3;
                        tVar2 = tVar4;
                    } else {
                        mVarA.n();
                        eVar2 = eVar;
                        x1Var2 = x1Var;
                        z5 = z2;
                        s2Var2 = s2Var;
                        z6 = z3;
                        g3Var2 = g3VarC;
                        tVar2 = tVar;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: xi0.c
                            public final Object invoke(Object obj, Object obj2) {
                                return d.h(eVar2, str, z6, j, j2, g3Var2, x1Var2, tVar2, z5, s2Var2, function0, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                if ((i2 & 6) == 0) {
                    if (mVarA.P(function0)) {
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
                if (mVarA.e(z4, i4 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i17 != 0) {
                            eVar3 = e.a;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i18 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 32) != 0) {
                            i4 &= -458753;
                            g3VarC = g3.c(z7.a.e(mVarA, z7.b).E(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                        }
                        if ((i3 & 64) != 0) {
                            x1VarD = o0.h.d(zj0.a.d.a.c());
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
                            s2VarE = p2.e(zj0.a.c.a.f());
                            i12 = i27;
                            x1Var3 = x1VarD;
                            g3Var3 = g3VarC;
                            z8 = z7;
                        } else {
                            i12 = i4;
                            x1Var3 = x1VarD;
                            g3Var3 = g3VarC;
                            z8 = z7;
                            tVar4 = tVar3;
                            z9 = z3;
                            s2VarE = s2Var;
                        }
                    } else {
                        if (i17 != 0) {
                            eVar3 = e.a;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i18 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 32) != 0) {
                            i4 &= -458753;
                            g3VarC = g3.c(z7.a.e(mVarA, z7.b).E(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                        }
                        if ((i3 & 64) != 0) {
                            x1VarD = o0.h.d(zj0.a.d.a.c());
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
                            s2VarE = p2.e(zj0.a.c.a.f());
                            i12 = i28;
                            x1Var3 = x1VarD;
                            g3Var3 = g3VarC;
                            z8 = z7;
                        } else {
                            i12 = i4;
                            x1Var3 = x1VarD;
                            g3Var3 = g3VarC;
                            z8 = z7;
                            tVar4 = tVar3;
                            z9 = z3;
                            s2VarE = s2Var;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(1654687987, i12, i11, "com.salesforce.android.smi.ui.internal.common.component.ActionButton (ActionButton.kt:36)");
                    }
                    e eVarC3 = r.c(eVar3, mVarA, i12 & 14);
                    int i29 = i11;
                    q0 q0VarD3 = q0.d(r0.a.a(mVarA, r0.r), j3, j2, 0L, 0L, 12, (Object) null);
                    int i210 = i12 & 1008;
                    int i211 = i12 >> 3;
                    e eVar6 = eVar3;
                    boolean z12 = z9;
                    d(eVarC3, str, z12, q0VarD3, g3Var3, x1Var3, tVar4, z8, s2VarE, function0, mVarA, ((i29 << 27) & 1879048192) | (i211 & 234881024) | i210 | (57344 & i211) | (458752 & i211) | (3670016 & i211) | (29360128 & i211), 0);
                    if (w.P()) {
                        w.X();
                    }
                    z6 = z12;
                    x1Var2 = x1Var3;
                    z5 = z8;
                    s2Var2 = s2VarE;
                    eVar2 = eVar6;
                    g3Var2 = g3Var3;
                    tVar2 = tVar4;
                } else {
                    mVarA.n();
                    eVar2 = eVar;
                    x1Var2 = x1Var;
                    z5 = z2;
                    s2Var2 = s2Var;
                    z6 = z3;
                    g3Var2 = g3VarC;
                    tVar2 = tVar;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: xi0.c
                        public final Object invoke(Object obj, Object obj2) {
                            return d.h(eVar2, str, z6, j, j2, g3Var2, x1Var2, tVar2, z5, s2Var2, function0, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 100663296;
            i9 = i3 & 512;
            if (i9 != 0) {
                if ((i & 805306368) == 0) {
                    if (mVarA.changed(s2Var)) {
                        i10 = 536870912;
                    } else {
                        i10 = 268435456;
                    }
                    i4 |= i10;
                }
                if ((i2 & 6) == 0) {
                    if (mVarA.P(function0)) {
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
                if (mVarA.e(z4, i4 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i17 != 0) {
                            eVar3 = e.a;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i18 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 32) != 0) {
                            i4 &= -458753;
                            g3VarC = g3.c(z7.a.e(mVarA, z7.b).E(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                        }
                        if ((i3 & 64) != 0) {
                            x1VarD = o0.h.d(zj0.a.d.a.c());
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
                            s2VarE = p2.e(zj0.a.c.a.f());
                            i12 = i212;
                            x1Var3 = x1VarD;
                            g3Var3 = g3VarC;
                            z8 = z7;
                        } else {
                            i12 = i4;
                            x1Var3 = x1VarD;
                            g3Var3 = g3VarC;
                            z8 = z7;
                            tVar4 = tVar3;
                            z9 = z3;
                            s2VarE = s2Var;
                        }
                    } else {
                        if (i17 != 0) {
                            eVar3 = e.a;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i18 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 32) != 0) {
                            i4 &= -458753;
                            g3VarC = g3.c(z7.a.e(mVarA, z7.b).E(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                        }
                        if ((i3 & 64) != 0) {
                            x1VarD = o0.h.d(zj0.a.d.a.c());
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
                            s2VarE = p2.e(zj0.a.c.a.f());
                            i12 = i213;
                            x1Var3 = x1VarD;
                            g3Var3 = g3VarC;
                            z8 = z7;
                        } else {
                            i12 = i4;
                            x1Var3 = x1VarD;
                            g3Var3 = g3VarC;
                            z8 = z7;
                            tVar4 = tVar3;
                            z9 = z3;
                            s2VarE = s2Var;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(1654687987, i12, i11, "com.salesforce.android.smi.ui.internal.common.component.ActionButton (ActionButton.kt:36)");
                    }
                    e eVarC4 = r.c(eVar3, mVarA, i12 & 14);
                    int i214 = i11;
                    q0 q0VarD4 = q0.d(r0.a.a(mVarA, r0.r), j3, j2, 0L, 0L, 12, (Object) null);
                    int i215 = i12 & 1008;
                    int i216 = i12 >> 3;
                    e eVar7 = eVar3;
                    boolean z13 = z9;
                    d(eVarC4, str, z13, q0VarD4, g3Var3, x1Var3, tVar4, z8, s2VarE, function0, mVarA, ((i214 << 27) & 1879048192) | (i216 & 234881024) | i215 | (57344 & i216) | (458752 & i216) | (3670016 & i216) | (29360128 & i216), 0);
                    if (w.P()) {
                        w.X();
                    }
                    z6 = z13;
                    x1Var2 = x1Var3;
                    z5 = z8;
                    s2Var2 = s2VarE;
                    eVar2 = eVar7;
                    g3Var2 = g3Var3;
                    tVar2 = tVar4;
                } else {
                    mVarA.n();
                    eVar2 = eVar;
                    x1Var2 = x1Var;
                    z5 = z2;
                    s2Var2 = s2Var;
                    z6 = z3;
                    g3Var2 = g3VarC;
                    tVar2 = tVar;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: xi0.c
                        public final Object invoke(Object obj, Object obj2) {
                            return d.h(eVar2, str, z6, j, j2, g3Var2, x1Var2, tVar2, z5, s2Var2, function0, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 805306368;
            if ((i2 & 6) == 0) {
                if (mVarA.P(function0)) {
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
            if (mVarA.e(z4, i4 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i17 != 0) {
                        eVar3 = e.a;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i18 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 32) != 0) {
                        i4 &= -458753;
                        g3VarC = g3.c(z7.a.e(mVarA, z7.b).E(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                    }
                    if ((i3 & 64) != 0) {
                        x1VarD = o0.h.d(zj0.a.d.a.c());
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
                        s2VarE = p2.e(zj0.a.c.a.f());
                        i12 = i217;
                        x1Var3 = x1VarD;
                        g3Var3 = g3VarC;
                        z8 = z7;
                    } else {
                        i12 = i4;
                        x1Var3 = x1VarD;
                        g3Var3 = g3VarC;
                        z8 = z7;
                        tVar4 = tVar3;
                        z9 = z3;
                        s2VarE = s2Var;
                    }
                } else {
                    if (i17 != 0) {
                        eVar3 = e.a;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i18 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 32) != 0) {
                        i4 &= -458753;
                        g3VarC = g3.c(z7.a.e(mVarA, z7.b).E(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                    }
                    if ((i3 & 64) != 0) {
                        x1VarD = o0.h.d(zj0.a.d.a.c());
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
                        s2VarE = p2.e(zj0.a.c.a.f());
                        i12 = i218;
                        x1Var3 = x1VarD;
                        g3Var3 = g3VarC;
                        z8 = z7;
                    } else {
                        i12 = i4;
                        x1Var3 = x1VarD;
                        g3Var3 = g3VarC;
                        z8 = z7;
                        tVar4 = tVar3;
                        z9 = z3;
                        s2VarE = s2Var;
                    }
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(1654687987, i12, i11, "com.salesforce.android.smi.ui.internal.common.component.ActionButton (ActionButton.kt:36)");
                }
                e eVarC5 = r.c(eVar3, mVarA, i12 & 14);
                int i219 = i11;
                q0 q0VarD5 = q0.d(r0.a.a(mVarA, r0.r), j3, j2, 0L, 0L, 12, (Object) null);
                int i2110 = i12 & 1008;
                int i2111 = i12 >> 3;
                e eVar8 = eVar3;
                boolean z14 = z9;
                d(eVarC5, str, z14, q0VarD5, g3Var3, x1Var3, tVar4, z8, s2VarE, function0, mVarA, ((i219 << 27) & 1879048192) | (i2111 & 234881024) | i2110 | (57344 & i2111) | (458752 & i2111) | (3670016 & i2111) | (29360128 & i2111), 0);
                if (w.P()) {
                    w.X();
                }
                z6 = z14;
                x1Var2 = x1Var3;
                z5 = z8;
                s2Var2 = s2VarE;
                eVar2 = eVar8;
                g3Var2 = g3Var3;
                tVar2 = tVar4;
            } else {
                mVarA.n();
                eVar2 = eVar;
                x1Var2 = x1Var;
                z5 = z2;
                s2Var2 = s2Var;
                z6 = z3;
                g3Var2 = g3VarC;
                tVar2 = tVar;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: xi0.c
                    public final Object invoke(Object obj, Object obj2) {
                        return d.h(eVar2, str, z6, j, j2, g3Var2, x1Var2, tVar2, z5, s2Var2, function0, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= KyberEngine.KyberPolyBytes;
        z3 = z;
        if ((i & 3072) == 0) {
            j3 = j;
            if (mVarA.x(j3)) {
                i16 = NewHope.SENDB_BYTES;
            } else {
                i16 = 1024;
            }
            i4 |= i16;
        } else {
            j3 = j;
        }
        if ((i & 24576) == 0) {
            if (mVarA.x(j2)) {
                i15 = 16384;
            } else {
                i15 = 8192;
            }
            i4 |= i15;
        }
        if ((196608 & i) == 0) {
            if ((i3 & 32) == 0) {
                g3VarC = g3Var;
                if (mVarA.changed(g3VarC)) {
                }
                i4 |= i19;
            } else {
                g3VarC = g3Var;
            }
            i4 |= i19;
        } else {
            g3VarC = g3Var;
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
            if (mVarA.changed(tVar)) {
                i6 = 8388608;
            } else {
                i6 = 4194304;
            }
            i4 |= i6;
        }
        i7 = i3 & 256;
        if (i7 != 0) {
            if ((i & 100663296) == 0) {
                if (mVarA.t(z2)) {
                    i8 = 67108864;
                } else {
                    i8 = 33554432;
                }
                i4 |= i8;
            }
            i9 = i3 & 512;
            if (i9 != 0) {
                if ((i & 805306368) == 0) {
                    if (mVarA.changed(s2Var)) {
                        i10 = 536870912;
                    } else {
                        i10 = 268435456;
                    }
                    i4 |= i10;
                }
                if ((i2 & 6) == 0) {
                    if (mVarA.P(function0)) {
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
                if (mVarA.e(z4, i4 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i17 != 0) {
                            eVar3 = e.a;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i18 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 32) != 0) {
                            i4 &= -458753;
                            g3VarC = g3.c(z7.a.e(mVarA, z7.b).E(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                        }
                        if ((i3 & 64) != 0) {
                            x1VarD = o0.h.d(zj0.a.d.a.c());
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
                            s2VarE = p2.e(zj0.a.c.a.f());
                            i12 = i2112;
                            x1Var3 = x1VarD;
                            g3Var3 = g3VarC;
                            z8 = z7;
                        } else {
                            i12 = i4;
                            x1Var3 = x1VarD;
                            g3Var3 = g3VarC;
                            z8 = z7;
                            tVar4 = tVar3;
                            z9 = z3;
                            s2VarE = s2Var;
                        }
                    } else {
                        if (i17 != 0) {
                            eVar3 = e.a;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i18 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 32) != 0) {
                            i4 &= -458753;
                            g3VarC = g3.c(z7.a.e(mVarA, z7.b).E(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                        }
                        if ((i3 & 64) != 0) {
                            x1VarD = o0.h.d(zj0.a.d.a.c());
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
                            s2VarE = p2.e(zj0.a.c.a.f());
                            i12 = i2113;
                            x1Var3 = x1VarD;
                            g3Var3 = g3VarC;
                            z8 = z7;
                        } else {
                            i12 = i4;
                            x1Var3 = x1VarD;
                            g3Var3 = g3VarC;
                            z8 = z7;
                            tVar4 = tVar3;
                            z9 = z3;
                            s2VarE = s2Var;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(1654687987, i12, i11, "com.salesforce.android.smi.ui.internal.common.component.ActionButton (ActionButton.kt:36)");
                    }
                    e eVarC6 = r.c(eVar3, mVarA, i12 & 14);
                    int i2114 = i11;
                    q0 q0VarD6 = q0.d(r0.a.a(mVarA, r0.r), j3, j2, 0L, 0L, 12, (Object) null);
                    int i2115 = i12 & 1008;
                    int i2116 = i12 >> 3;
                    e eVar9 = eVar3;
                    boolean z15 = z9;
                    d(eVarC6, str, z15, q0VarD6, g3Var3, x1Var3, tVar4, z8, s2VarE, function0, mVarA, ((i2114 << 27) & 1879048192) | (i2116 & 234881024) | i2115 | (57344 & i2116) | (458752 & i2116) | (3670016 & i2116) | (29360128 & i2116), 0);
                    if (w.P()) {
                        w.X();
                    }
                    z6 = z15;
                    x1Var2 = x1Var3;
                    z5 = z8;
                    s2Var2 = s2VarE;
                    eVar2 = eVar9;
                    g3Var2 = g3Var3;
                    tVar2 = tVar4;
                } else {
                    mVarA.n();
                    eVar2 = eVar;
                    x1Var2 = x1Var;
                    z5 = z2;
                    s2Var2 = s2Var;
                    z6 = z3;
                    g3Var2 = g3VarC;
                    tVar2 = tVar;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: xi0.c
                        public final Object invoke(Object obj, Object obj2) {
                            return d.h(eVar2, str, z6, j, j2, g3Var2, x1Var2, tVar2, z5, s2Var2, function0, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 805306368;
            if ((i2 & 6) == 0) {
                if (mVarA.P(function0)) {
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
            if (mVarA.e(z4, i4 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i17 != 0) {
                        eVar3 = e.a;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i18 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 32) != 0) {
                        i4 &= -458753;
                        g3VarC = g3.c(z7.a.e(mVarA, z7.b).E(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                    }
                    if ((i3 & 64) != 0) {
                        x1VarD = o0.h.d(zj0.a.d.a.c());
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
                        s2VarE = p2.e(zj0.a.c.a.f());
                        i12 = i2117;
                        x1Var3 = x1VarD;
                        g3Var3 = g3VarC;
                        z8 = z7;
                    } else {
                        i12 = i4;
                        x1Var3 = x1VarD;
                        g3Var3 = g3VarC;
                        z8 = z7;
                        tVar4 = tVar3;
                        z9 = z3;
                        s2VarE = s2Var;
                    }
                } else {
                    if (i17 != 0) {
                        eVar3 = e.a;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i18 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 32) != 0) {
                        i4 &= -458753;
                        g3VarC = g3.c(z7.a.e(mVarA, z7.b).E(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                    }
                    if ((i3 & 64) != 0) {
                        x1VarD = o0.h.d(zj0.a.d.a.c());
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
                        s2VarE = p2.e(zj0.a.c.a.f());
                        i12 = i2118;
                        x1Var3 = x1VarD;
                        g3Var3 = g3VarC;
                        z8 = z7;
                    } else {
                        i12 = i4;
                        x1Var3 = x1VarD;
                        g3Var3 = g3VarC;
                        z8 = z7;
                        tVar4 = tVar3;
                        z9 = z3;
                        s2VarE = s2Var;
                    }
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(1654687987, i12, i11, "com.salesforce.android.smi.ui.internal.common.component.ActionButton (ActionButton.kt:36)");
                }
                e eVarC7 = r.c(eVar3, mVarA, i12 & 14);
                int i2119 = i11;
                q0 q0VarD7 = q0.d(r0.a.a(mVarA, r0.r), j3, j2, 0L, 0L, 12, (Object) null);
                int i21110 = i12 & 1008;
                int i21111 = i12 >> 3;
                e eVar10 = eVar3;
                boolean z16 = z9;
                d(eVarC7, str, z16, q0VarD7, g3Var3, x1Var3, tVar4, z8, s2VarE, function0, mVarA, ((i2119 << 27) & 1879048192) | (i21111 & 234881024) | i21110 | (57344 & i21111) | (458752 & i21111) | (3670016 & i21111) | (29360128 & i21111), 0);
                if (w.P()) {
                    w.X();
                }
                z6 = z16;
                x1Var2 = x1Var3;
                z5 = z8;
                s2Var2 = s2VarE;
                eVar2 = eVar10;
                g3Var2 = g3Var3;
                tVar2 = tVar4;
            } else {
                mVarA.n();
                eVar2 = eVar;
                x1Var2 = x1Var;
                z5 = z2;
                s2Var2 = s2Var;
                z6 = z3;
                g3Var2 = g3VarC;
                tVar2 = tVar;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: xi0.c
                    public final Object invoke(Object obj, Object obj2) {
                        return d.h(eVar2, str, z6, j, j2, g3Var2, x1Var2, tVar2, z5, s2Var2, function0, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 100663296;
        i9 = i3 & 512;
        if (i9 != 0) {
            if ((i & 805306368) == 0) {
                if (mVarA.changed(s2Var)) {
                    i10 = 536870912;
                } else {
                    i10 = 268435456;
                }
                i4 |= i10;
            }
            if ((i2 & 6) == 0) {
                if (mVarA.P(function0)) {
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
            if (mVarA.e(z4, i4 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i17 != 0) {
                        eVar3 = e.a;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i18 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 32) != 0) {
                        i4 &= -458753;
                        g3VarC = g3.c(z7.a.e(mVarA, z7.b).E(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                    }
                    if ((i3 & 64) != 0) {
                        x1VarD = o0.h.d(zj0.a.d.a.c());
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
                        s2VarE = p2.e(zj0.a.c.a.f());
                        i12 = i21112;
                        x1Var3 = x1VarD;
                        g3Var3 = g3VarC;
                        z8 = z7;
                    } else {
                        i12 = i4;
                        x1Var3 = x1VarD;
                        g3Var3 = g3VarC;
                        z8 = z7;
                        tVar4 = tVar3;
                        z9 = z3;
                        s2VarE = s2Var;
                    }
                } else {
                    if (i17 != 0) {
                        eVar3 = e.a;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i18 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 32) != 0) {
                        i4 &= -458753;
                        g3VarC = g3.c(z7.a.e(mVarA, z7.b).E(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                    }
                    if ((i3 & 64) != 0) {
                        x1VarD = o0.h.d(zj0.a.d.a.c());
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
                        s2VarE = p2.e(zj0.a.c.a.f());
                        i12 = i21113;
                        x1Var3 = x1VarD;
                        g3Var3 = g3VarC;
                        z8 = z7;
                    } else {
                        i12 = i4;
                        x1Var3 = x1VarD;
                        g3Var3 = g3VarC;
                        z8 = z7;
                        tVar4 = tVar3;
                        z9 = z3;
                        s2VarE = s2Var;
                    }
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(1654687987, i12, i11, "com.salesforce.android.smi.ui.internal.common.component.ActionButton (ActionButton.kt:36)");
                }
                e eVarC8 = r.c(eVar3, mVarA, i12 & 14);
                int i21114 = i11;
                q0 q0VarD8 = q0.d(r0.a.a(mVarA, r0.r), j3, j2, 0L, 0L, 12, (Object) null);
                int i21115 = i12 & 1008;
                int i21116 = i12 >> 3;
                e eVar11 = eVar3;
                boolean z17 = z9;
                d(eVarC8, str, z17, q0VarD8, g3Var3, x1Var3, tVar4, z8, s2VarE, function0, mVarA, ((i21114 << 27) & 1879048192) | (i21116 & 234881024) | i21115 | (57344 & i21116) | (458752 & i21116) | (3670016 & i21116) | (29360128 & i21116), 0);
                if (w.P()) {
                    w.X();
                }
                z6 = z17;
                x1Var2 = x1Var3;
                z5 = z8;
                s2Var2 = s2VarE;
                eVar2 = eVar11;
                g3Var2 = g3Var3;
                tVar2 = tVar4;
            } else {
                mVarA.n();
                eVar2 = eVar;
                x1Var2 = x1Var;
                z5 = z2;
                s2Var2 = s2Var;
                z6 = z3;
                g3Var2 = g3VarC;
                tVar2 = tVar;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: xi0.c
                    public final Object invoke(Object obj, Object obj2) {
                        return d.h(eVar2, str, z6, j, j2, g3Var2, x1Var2, tVar2, z5, s2Var2, function0, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 805306368;
        if ((i2 & 6) == 0) {
            if (mVarA.P(function0)) {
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
        if (mVarA.e(z4, i4 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0) {
                if (i17 != 0) {
                    eVar3 = e.a;
                } else {
                    eVar3 = eVar;
                }
                if (i18 != 0) {
                    z3 = true;
                }
                if ((i3 & 32) != 0) {
                    i4 &= -458753;
                    g3VarC = g3.c(z7.a.e(mVarA, z7.b).E(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                }
                if ((i3 & 64) != 0) {
                    x1VarD = o0.h.d(zj0.a.d.a.c());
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
                    s2VarE = p2.e(zj0.a.c.a.f());
                    i12 = i21117;
                    x1Var3 = x1VarD;
                    g3Var3 = g3VarC;
                    z8 = z7;
                } else {
                    i12 = i4;
                    x1Var3 = x1VarD;
                    g3Var3 = g3VarC;
                    z8 = z7;
                    tVar4 = tVar3;
                    z9 = z3;
                    s2VarE = s2Var;
                }
            } else {
                if (i17 != 0) {
                    eVar3 = e.a;
                } else {
                    eVar3 = eVar;
                }
                if (i18 != 0) {
                    z3 = true;
                }
                if ((i3 & 32) != 0) {
                    i4 &= -458753;
                    g3VarC = g3.c(z7.a.e(mVarA, z7.b).E(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                }
                if ((i3 & 64) != 0) {
                    x1VarD = o0.h.d(zj0.a.d.a.c());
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
                    s2VarE = p2.e(zj0.a.c.a.f());
                    i12 = i21118;
                    x1Var3 = x1VarD;
                    g3Var3 = g3VarC;
                    z8 = z7;
                } else {
                    i12 = i4;
                    x1Var3 = x1VarD;
                    g3Var3 = g3VarC;
                    z8 = z7;
                    tVar4 = tVar3;
                    z9 = z3;
                    s2VarE = s2Var;
                }
            }
            mVarA.H();
            if (w.P()) {
                w.Y(1654687987, i12, i11, "com.salesforce.android.smi.ui.internal.common.component.ActionButton (ActionButton.kt:36)");
            }
            e eVarC9 = r.c(eVar3, mVarA, i12 & 14);
            int i21119 = i11;
            q0 q0VarD9 = q0.d(r0.a.a(mVarA, r0.r), j3, j2, 0L, 0L, 12, (Object) null);
            int i211110 = i12 & 1008;
            int i211111 = i12 >> 3;
            e eVar12 = eVar3;
            boolean z18 = z9;
            d(eVarC9, str, z18, q0VarD9, g3Var3, x1Var3, tVar4, z8, s2VarE, function0, mVarA, ((i21119 << 27) & 1879048192) | (i211111 & 234881024) | i211110 | (57344 & i211111) | (458752 & i211111) | (3670016 & i211111) | (29360128 & i211111), 0);
            if (w.P()) {
                w.X();
            }
            z6 = z18;
            x1Var2 = x1Var3;
            z5 = z8;
            s2Var2 = s2VarE;
            eVar2 = eVar12;
            g3Var2 = g3Var3;
            tVar2 = tVar4;
        } else {
            mVarA.n();
            eVar2 = eVar;
            x1Var2 = x1Var;
            z5 = z2;
            s2Var2 = s2Var;
            z6 = z3;
            g3Var2 = g3VarC;
            tVar2 = tVar;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: xi0.c
                public final Object invoke(Object obj, Object obj2) {
                    return d.h(eVar2, str, z6, j, j2, g3Var2, x1Var2, tVar2, z5, s2Var2, function0, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(e eVar, String str, boolean z, long j, long j2, g3 g3Var, x1 x1Var, t tVar, boolean z2, s2 s2Var, Function0 function0, int i, int i2, int i3, m mVar, int i4) {
        g(eVar, str, z, j, j2, g3Var, x1Var, tVar, z2, s2Var, function0, mVar, b3.a(i | 1), b3.a(i2), i3);
        return Unit.INSTANCE;
    }
}
