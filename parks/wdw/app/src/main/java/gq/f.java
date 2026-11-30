package gq;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.t;
import androidx.compose.ui.graphics.x1;
import c1.v7;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import g3.g0;
import g3.u;
import i1.z7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w;
import n1.w3;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aA\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lx3/h;", ComposeSessionReplayConstants.CSS.WIDTH, ComposeSessionReplayConstants.CSS.HEIGHT, "Landroidx/compose/ui/graphics/i0;", "color", "Landroidx/compose/ui/graphics/x1;", "shape", "", "d", "(Landroidx/compose/ui/e;FFJLandroidx/compose/ui/graphics/x1;Ln1/m;II)V", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFnBHalfStackDialogDragHandle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FnBHalfStackDialogDragHandle.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/dialog/FnBHalfStackDialogDragHandleKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,47:1\n113#2:48\n113#2:49\n113#2:50\n1282#3,6:51\n*S KotlinDebug\n*F\n+ 1 FnBHalfStackDialogDragHandle.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/dialog/FnBHalfStackDialogDragHandleKt\n*L\n26#1:48\n27#1:49\n33#1:50\n34#1:51,6\n*E\n"})
public final class f {
    /* JADX WARN: Code duplicated, block: B:100:0x0180  */
    /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0082  */
    /* JADX WARN: Code duplicated, block: B:52:0x008a  */
    /* JADX WARN: Code duplicated, block: B:53:0x008d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x009f  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:89:0x010c  */
    /* JADX WARN: Code duplicated, block: B:92:0x012e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0169  */
    /* JADX WARN: Code duplicated, block: B:97:0x0170  */
    public static final void d(@Nullable androidx.compose.ui.e eVar, float f, float f2, long j, @Nullable x1 x1Var, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        float fH;
        int i4;
        float fH2;
        int i5;
        int i6;
        long j2;
        int i7;
        x1 x1Var2;
        boolean z;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        final float f3;
        final float f4;
        final long j3;
        final x1 x1Var3;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        long jP;
        long j4;
        x1 x1VarB;
        Object objN;
        n1.m mVarA = mVar.A(2145763296);
        int i8 = i2 & 1;
        if (i8 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        int i9 = i2 & 2;
        if (i9 == 0) {
            if ((i & 48) == 0) {
                fH = f;
                i3 |= mVarA.u(fH) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    fH2 = f2;
                    if (mVarA.u(fH2)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        j2 = j;
                        if (mVarA.x(j2)) {
                            i7 = 2048;
                        } else {
                            i7 = Defaults.RESPONSE_BODY_LIMIT;
                        }
                        i3 |= i7;
                    }
                    if ((i & 24576) == 0) {
                        if ((i2 & 16) == 0) {
                            x1Var2 = x1Var;
                            int i10 = mVarA.changed(x1Var2) ? 16384 : 8192;
                            i3 |= i10;
                        } else {
                            x1Var2 = x1Var;
                        }
                        i3 |= i10;
                    } else {
                        x1Var2 = x1Var;
                    }
                    if ((i3 & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA.e(z, i3 & 1)) {
                        mVarA.Q();
                        if ((i & 1) != 0 || mVarA.p()) {
                            if (i8 != 0) {
                                eVar4 = androidx.compose.ui.e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i9 != 0) {
                                fH = x3.h.h(32);
                            }
                            if (i4 != 0) {
                                fH2 = x3.h.h(4);
                            }
                            if (i6 != 0) {
                                jP = n3.a.p();
                            } else {
                                jP = j2;
                            }
                            if ((i2 & 16) != 0) {
                                i3 &= -57345;
                                float f5 = fH;
                                x1VarB = z7.a.d(mVarA, z7.b).b();
                                f3 = f5;
                                f4 = fH2;
                                j4 = jP;
                            } else {
                                f3 = fH;
                                f4 = fH2;
                                j4 = jP;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(2145763296, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.dialog.FnBHalfStackDialogDragHandle (FnBHalfStackDialogDragHandle.kt:29)");
                            }
                            androidx.compose.ui.e eVarP = p2.p(eVar4, 0.0f, x3.h.h(22), 1, (Object) null);
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: gq.c
                                    public final Object invoke(Object obj) {
                                        return f.e((g0) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVar2 = mVarA;
                            v7.c(u.c(eVarP, (Function1) objN), x1VarB, j4, 0L, (t) null, 0.0f, v.e(-1077668580, true, new Function2() { // from class: gq.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return f.f(f3, f4, (n1.m) obj, ((Integer) obj2).intValue());
                                }
                            }, mVarA, 54), mVar2, ((i3 >> 9) & 112) | 1572864 | ((i3 >> 3) & 896), 56);
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar4;
                            x1Var3 = x1VarB;
                            j3 = j4;
                        } else {
                            mVarA.n();
                            if ((i2 & 16) != 0) {
                                i3 &= -57345;
                            }
                            eVar4 = eVar2;
                            f3 = fH;
                            f4 = fH2;
                            j4 = j2;
                        }
                        x1VarB = x1Var2;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(2145763296, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.dialog.FnBHalfStackDialogDragHandle (FnBHalfStackDialogDragHandle.kt:29)");
                        }
                        androidx.compose.ui.e eVarP2 = p2.p(eVar4, 0.0f, x3.h.h(22), 1, (Object) null);
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: gq.c
                                public final Object invoke(Object obj) {
                                    return f.e((g0) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVar2 = mVarA;
                        v7.c(u.c(eVarP2, (Function1) objN), x1VarB, j4, 0L, (t) null, 0.0f, v.e(-1077668580, true, new Function2() { // from class: gq.d
                            public final Object invoke(Object obj, Object obj2) {
                                return f.f(f3, f4, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        }, mVarA, 54), mVar2, ((i3 >> 9) & 112) | 1572864 | ((i3 >> 3) & 896), 56);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar4;
                        x1Var3 = x1VarB;
                        j3 = j4;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        eVar3 = eVar2;
                        f3 = fH;
                        f4 = fH2;
                        j3 = j2;
                        x1Var3 = x1Var2;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: gq.e
                            public final Object invoke(Object obj, Object obj2) {
                                return f.g(eVar3, f3, f4, j3, x1Var3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 3072;
                j2 = j;
                if ((i & 24576) == 0) {
                    if ((i2 & 16) == 0) {
                        x1Var2 = x1Var;
                        if (mVarA.changed(x1Var2)) {
                        }
                        i3 |= i10;
                    } else {
                        x1Var2 = x1Var;
                    }
                    i3 |= i10;
                } else {
                    x1Var2 = x1Var;
                }
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i3 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i8 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            fH = x3.h.h(32);
                        }
                        if (i4 != 0) {
                            fH2 = x3.h.h(4);
                        }
                        if (i6 != 0) {
                            jP = n3.a.p();
                        } else {
                            jP = j2;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            float f6 = fH;
                            x1VarB = z7.a.d(mVarA, z7.b).b();
                            f3 = f6;
                            f4 = fH2;
                            j4 = jP;
                        } else {
                            f3 = fH;
                            f4 = fH2;
                            j4 = jP;
                            x1VarB = x1Var2;
                        }
                    } else {
                        if (i8 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            fH = x3.h.h(32);
                        }
                        if (i4 != 0) {
                            fH2 = x3.h.h(4);
                        }
                        if (i6 != 0) {
                            jP = n3.a.p();
                        } else {
                            jP = j2;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            float f7 = fH;
                            x1VarB = z7.a.d(mVarA, z7.b).b();
                            f3 = f7;
                            f4 = fH2;
                            j4 = jP;
                        } else {
                            f3 = fH;
                            f4 = fH2;
                            j4 = jP;
                            x1VarB = x1Var2;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(2145763296, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.dialog.FnBHalfStackDialogDragHandle (FnBHalfStackDialogDragHandle.kt:29)");
                    }
                    androidx.compose.ui.e eVarP3 = p2.p(eVar4, 0.0f, x3.h.h(22), 1, (Object) null);
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: gq.c
                            public final Object invoke(Object obj) {
                                return f.e((g0) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    mVar2 = mVarA;
                    v7.c(u.c(eVarP3, (Function1) objN), x1VarB, j4, 0L, (t) null, 0.0f, v.e(-1077668580, true, new Function2() { // from class: gq.d
                        public final Object invoke(Object obj, Object obj2) {
                            return f.f(f3, f4, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA, 54), mVar2, ((i3 >> 9) & 112) | 1572864 | ((i3 >> 3) & 896), 56);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar4;
                    x1Var3 = x1VarB;
                    j3 = j4;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar3 = eVar2;
                    f3 = fH;
                    f4 = fH2;
                    j3 = j2;
                    x1Var3 = x1Var2;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: gq.e
                        public final Object invoke(Object obj, Object obj2) {
                            return f.g(eVar3, f3, f4, j3, x1Var3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            fH2 = f2;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    j2 = j;
                    if (mVarA.x(j2)) {
                        i7 = 2048;
                    } else {
                        i7 = Defaults.RESPONSE_BODY_LIMIT;
                    }
                    i3 |= i7;
                }
                if ((i & 24576) == 0) {
                    if ((i2 & 16) == 0) {
                        x1Var2 = x1Var;
                        if (mVarA.changed(x1Var2)) {
                        }
                        i3 |= i10;
                    } else {
                        x1Var2 = x1Var;
                    }
                    i3 |= i10;
                } else {
                    x1Var2 = x1Var;
                }
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i3 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i8 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            fH = x3.h.h(32);
                        }
                        if (i4 != 0) {
                            fH2 = x3.h.h(4);
                        }
                        if (i6 != 0) {
                            jP = n3.a.p();
                        } else {
                            jP = j2;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            float f8 = fH;
                            x1VarB = z7.a.d(mVarA, z7.b).b();
                            f3 = f8;
                            f4 = fH2;
                            j4 = jP;
                        } else {
                            f3 = fH;
                            f4 = fH2;
                            j4 = jP;
                            x1VarB = x1Var2;
                        }
                    } else {
                        if (i8 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            fH = x3.h.h(32);
                        }
                        if (i4 != 0) {
                            fH2 = x3.h.h(4);
                        }
                        if (i6 != 0) {
                            jP = n3.a.p();
                        } else {
                            jP = j2;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            float f9 = fH;
                            x1VarB = z7.a.d(mVarA, z7.b).b();
                            f3 = f9;
                            f4 = fH2;
                            j4 = jP;
                        } else {
                            f3 = fH;
                            f4 = fH2;
                            j4 = jP;
                            x1VarB = x1Var2;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(2145763296, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.dialog.FnBHalfStackDialogDragHandle (FnBHalfStackDialogDragHandle.kt:29)");
                    }
                    androidx.compose.ui.e eVarP4 = p2.p(eVar4, 0.0f, x3.h.h(22), 1, (Object) null);
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: gq.c
                            public final Object invoke(Object obj) {
                                return f.e((g0) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    mVar2 = mVarA;
                    v7.c(u.c(eVarP4, (Function1) objN), x1VarB, j4, 0L, (t) null, 0.0f, v.e(-1077668580, true, new Function2() { // from class: gq.d
                        public final Object invoke(Object obj, Object obj2) {
                            return f.f(f3, f4, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA, 54), mVar2, ((i3 >> 9) & 112) | 1572864 | ((i3 >> 3) & 896), 56);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar4;
                    x1Var3 = x1VarB;
                    j3 = j4;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar3 = eVar2;
                    f3 = fH;
                    f4 = fH2;
                    j3 = j2;
                    x1Var3 = x1Var2;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: gq.e
                        public final Object invoke(Object obj, Object obj2) {
                            return f.g(eVar3, f3, f4, j3, x1Var3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            j2 = j;
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    x1Var2 = x1Var;
                    if (mVarA.changed(x1Var2)) {
                    }
                    i3 |= i10;
                } else {
                    x1Var2 = x1Var;
                }
                i3 |= i10;
            } else {
                x1Var2 = x1Var;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        fH = x3.h.h(32);
                    }
                    if (i4 != 0) {
                        fH2 = x3.h.h(4);
                    }
                    if (i6 != 0) {
                        jP = n3.a.p();
                    } else {
                        jP = j2;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        float f10 = fH;
                        x1VarB = z7.a.d(mVarA, z7.b).b();
                        f3 = f10;
                        f4 = fH2;
                        j4 = jP;
                    } else {
                        f3 = fH;
                        f4 = fH2;
                        j4 = jP;
                        x1VarB = x1Var2;
                    }
                } else {
                    if (i8 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        fH = x3.h.h(32);
                    }
                    if (i4 != 0) {
                        fH2 = x3.h.h(4);
                    }
                    if (i6 != 0) {
                        jP = n3.a.p();
                    } else {
                        jP = j2;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        float f11 = fH;
                        x1VarB = z7.a.d(mVarA, z7.b).b();
                        f3 = f11;
                        f4 = fH2;
                        j4 = jP;
                    } else {
                        f3 = fH;
                        f4 = fH2;
                        j4 = jP;
                        x1VarB = x1Var2;
                    }
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(2145763296, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.dialog.FnBHalfStackDialogDragHandle (FnBHalfStackDialogDragHandle.kt:29)");
                }
                androidx.compose.ui.e eVarP5 = p2.p(eVar4, 0.0f, x3.h.h(22), 1, (Object) null);
                objN = mVarA.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: gq.c
                        public final Object invoke(Object obj) {
                            return f.e((g0) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                mVar2 = mVarA;
                v7.c(u.c(eVarP5, (Function1) objN), x1VarB, j4, 0L, (t) null, 0.0f, v.e(-1077668580, true, new Function2() { // from class: gq.d
                    public final Object invoke(Object obj, Object obj2) {
                        return f.f(f3, f4, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), mVar2, ((i3 >> 9) & 112) | 1572864 | ((i3 >> 3) & 896), 56);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar4;
                x1Var3 = x1VarB;
                j3 = j4;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
                f3 = fH;
                f4 = fH2;
                j3 = j2;
                x1Var3 = x1Var2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: gq.e
                    public final Object invoke(Object obj, Object obj2) {
                        return f.g(eVar3, f3, f4, j3, x1Var3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        fH = f;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                fH2 = f2;
                if (mVarA.u(fH2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    j2 = j;
                    if (mVarA.x(j2)) {
                        i7 = 2048;
                    } else {
                        i7 = Defaults.RESPONSE_BODY_LIMIT;
                    }
                    i3 |= i7;
                }
                if ((i & 24576) == 0) {
                    if ((i2 & 16) == 0) {
                        x1Var2 = x1Var;
                        if (mVarA.changed(x1Var2)) {
                        }
                        i3 |= i10;
                    } else {
                        x1Var2 = x1Var;
                    }
                    i3 |= i10;
                } else {
                    x1Var2 = x1Var;
                }
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i3 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i8 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            fH = x3.h.h(32);
                        }
                        if (i4 != 0) {
                            fH2 = x3.h.h(4);
                        }
                        if (i6 != 0) {
                            jP = n3.a.p();
                        } else {
                            jP = j2;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            float f12 = fH;
                            x1VarB = z7.a.d(mVarA, z7.b).b();
                            f3 = f12;
                            f4 = fH2;
                            j4 = jP;
                        } else {
                            f3 = fH;
                            f4 = fH2;
                            j4 = jP;
                            x1VarB = x1Var2;
                        }
                    } else {
                        if (i8 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            fH = x3.h.h(32);
                        }
                        if (i4 != 0) {
                            fH2 = x3.h.h(4);
                        }
                        if (i6 != 0) {
                            jP = n3.a.p();
                        } else {
                            jP = j2;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            float f13 = fH;
                            x1VarB = z7.a.d(mVarA, z7.b).b();
                            f3 = f13;
                            f4 = fH2;
                            j4 = jP;
                        } else {
                            f3 = fH;
                            f4 = fH2;
                            j4 = jP;
                            x1VarB = x1Var2;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(2145763296, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.dialog.FnBHalfStackDialogDragHandle (FnBHalfStackDialogDragHandle.kt:29)");
                    }
                    androidx.compose.ui.e eVarP6 = p2.p(eVar4, 0.0f, x3.h.h(22), 1, (Object) null);
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: gq.c
                            public final Object invoke(Object obj) {
                                return f.e((g0) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    mVar2 = mVarA;
                    v7.c(u.c(eVarP6, (Function1) objN), x1VarB, j4, 0L, (t) null, 0.0f, v.e(-1077668580, true, new Function2() { // from class: gq.d
                        public final Object invoke(Object obj, Object obj2) {
                            return f.f(f3, f4, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA, 54), mVar2, ((i3 >> 9) & 112) | 1572864 | ((i3 >> 3) & 896), 56);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar4;
                    x1Var3 = x1VarB;
                    j3 = j4;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar3 = eVar2;
                    f3 = fH;
                    f4 = fH2;
                    j3 = j2;
                    x1Var3 = x1Var2;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: gq.e
                        public final Object invoke(Object obj, Object obj2) {
                            return f.g(eVar3, f3, f4, j3, x1Var3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            j2 = j;
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    x1Var2 = x1Var;
                    if (mVarA.changed(x1Var2)) {
                    }
                    i3 |= i10;
                } else {
                    x1Var2 = x1Var;
                }
                i3 |= i10;
            } else {
                x1Var2 = x1Var;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        fH = x3.h.h(32);
                    }
                    if (i4 != 0) {
                        fH2 = x3.h.h(4);
                    }
                    if (i6 != 0) {
                        jP = n3.a.p();
                    } else {
                        jP = j2;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        float f14 = fH;
                        x1VarB = z7.a.d(mVarA, z7.b).b();
                        f3 = f14;
                        f4 = fH2;
                        j4 = jP;
                    } else {
                        f3 = fH;
                        f4 = fH2;
                        j4 = jP;
                        x1VarB = x1Var2;
                    }
                } else {
                    if (i8 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        fH = x3.h.h(32);
                    }
                    if (i4 != 0) {
                        fH2 = x3.h.h(4);
                    }
                    if (i6 != 0) {
                        jP = n3.a.p();
                    } else {
                        jP = j2;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        float f15 = fH;
                        x1VarB = z7.a.d(mVarA, z7.b).b();
                        f3 = f15;
                        f4 = fH2;
                        j4 = jP;
                    } else {
                        f3 = fH;
                        f4 = fH2;
                        j4 = jP;
                        x1VarB = x1Var2;
                    }
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(2145763296, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.dialog.FnBHalfStackDialogDragHandle (FnBHalfStackDialogDragHandle.kt:29)");
                }
                androidx.compose.ui.e eVarP7 = p2.p(eVar4, 0.0f, x3.h.h(22), 1, (Object) null);
                objN = mVarA.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: gq.c
                        public final Object invoke(Object obj) {
                            return f.e((g0) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                mVar2 = mVarA;
                v7.c(u.c(eVarP7, (Function1) objN), x1VarB, j4, 0L, (t) null, 0.0f, v.e(-1077668580, true, new Function2() { // from class: gq.d
                    public final Object invoke(Object obj, Object obj2) {
                        return f.f(f3, f4, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), mVar2, ((i3 >> 9) & 112) | 1572864 | ((i3 >> 3) & 896), 56);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar4;
                x1Var3 = x1VarB;
                j3 = j4;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
                f3 = fH;
                f4 = fH2;
                j3 = j2;
                x1Var3 = x1Var2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: gq.e
                    public final Object invoke(Object obj, Object obj2) {
                        return f.g(eVar3, f3, f4, j3, x1Var3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        fH2 = f2;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                j2 = j;
                if (mVarA.x(j2)) {
                    i7 = 2048;
                } else {
                    i7 = Defaults.RESPONSE_BODY_LIMIT;
                }
                i3 |= i7;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    x1Var2 = x1Var;
                    if (mVarA.changed(x1Var2)) {
                    }
                    i3 |= i10;
                } else {
                    x1Var2 = x1Var;
                }
                i3 |= i10;
            } else {
                x1Var2 = x1Var;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        fH = x3.h.h(32);
                    }
                    if (i4 != 0) {
                        fH2 = x3.h.h(4);
                    }
                    if (i6 != 0) {
                        jP = n3.a.p();
                    } else {
                        jP = j2;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        float f16 = fH;
                        x1VarB = z7.a.d(mVarA, z7.b).b();
                        f3 = f16;
                        f4 = fH2;
                        j4 = jP;
                    } else {
                        f3 = fH;
                        f4 = fH2;
                        j4 = jP;
                        x1VarB = x1Var2;
                    }
                } else {
                    if (i8 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        fH = x3.h.h(32);
                    }
                    if (i4 != 0) {
                        fH2 = x3.h.h(4);
                    }
                    if (i6 != 0) {
                        jP = n3.a.p();
                    } else {
                        jP = j2;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        float f17 = fH;
                        x1VarB = z7.a.d(mVarA, z7.b).b();
                        f3 = f17;
                        f4 = fH2;
                        j4 = jP;
                    } else {
                        f3 = fH;
                        f4 = fH2;
                        j4 = jP;
                        x1VarB = x1Var2;
                    }
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(2145763296, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.dialog.FnBHalfStackDialogDragHandle (FnBHalfStackDialogDragHandle.kt:29)");
                }
                androidx.compose.ui.e eVarP8 = p2.p(eVar4, 0.0f, x3.h.h(22), 1, (Object) null);
                objN = mVarA.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: gq.c
                        public final Object invoke(Object obj) {
                            return f.e((g0) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                mVar2 = mVarA;
                v7.c(u.c(eVarP8, (Function1) objN), x1VarB, j4, 0L, (t) null, 0.0f, v.e(-1077668580, true, new Function2() { // from class: gq.d
                    public final Object invoke(Object obj, Object obj2) {
                        return f.f(f3, f4, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), mVar2, ((i3 >> 9) & 112) | 1572864 | ((i3 >> 3) & 896), 56);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar4;
                x1Var3 = x1VarB;
                j3 = j4;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
                f3 = fH;
                f4 = fH2;
                j3 = j2;
                x1Var3 = x1Var2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: gq.e
                    public final Object invoke(Object obj, Object obj2) {
                        return f.g(eVar3, f3, f4, j3, x1Var3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        j2 = j;
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                x1Var2 = x1Var;
                if (mVarA.changed(x1Var2)) {
                }
                i3 |= i10;
            } else {
                x1Var2 = x1Var;
            }
            i3 |= i10;
        } else {
            x1Var2 = x1Var;
        }
        if ((i3 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0) {
                if (i8 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    fH = x3.h.h(32);
                }
                if (i4 != 0) {
                    fH2 = x3.h.h(4);
                }
                if (i6 != 0) {
                    jP = n3.a.p();
                } else {
                    jP = j2;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                    float f18 = fH;
                    x1VarB = z7.a.d(mVarA, z7.b).b();
                    f3 = f18;
                    f4 = fH2;
                    j4 = jP;
                } else {
                    f3 = fH;
                    f4 = fH2;
                    j4 = jP;
                    x1VarB = x1Var2;
                }
            } else {
                if (i8 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    fH = x3.h.h(32);
                }
                if (i4 != 0) {
                    fH2 = x3.h.h(4);
                }
                if (i6 != 0) {
                    jP = n3.a.p();
                } else {
                    jP = j2;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                    float f19 = fH;
                    x1VarB = z7.a.d(mVarA, z7.b).b();
                    f3 = f19;
                    f4 = fH2;
                    j4 = jP;
                } else {
                    f3 = fH;
                    f4 = fH2;
                    j4 = jP;
                    x1VarB = x1Var2;
                }
            }
            mVarA.H();
            if (w.P()) {
                w.Y(2145763296, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.dialog.FnBHalfStackDialogDragHandle (FnBHalfStackDialogDragHandle.kt:29)");
            }
            androidx.compose.ui.e eVarP9 = p2.p(eVar4, 0.0f, x3.h.h(22), 1, (Object) null);
            objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: gq.c
                    public final Object invoke(Object obj) {
                        return f.e((g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            mVar2 = mVarA;
            v7.c(u.c(eVarP9, (Function1) objN), x1VarB, j4, 0L, (t) null, 0.0f, v.e(-1077668580, true, new Function2() { // from class: gq.d
                public final Object invoke(Object obj, Object obj2) {
                    return f.f(f3, f4, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVar2, ((i3 >> 9) & 112) | 1572864 | ((i3 >> 3) & 896), 56);
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar4;
            x1Var3 = x1VarB;
            j3 = j4;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
            f3 = fH;
            f4 = fH2;
            j3 = j2;
            x1Var3 = x1Var2;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: gq.e
                public final Object invoke(Object obj, Object obj2) {
                    return f.g(eVar3, f3, f4, j3, x1Var3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(float f, float f2, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-1077668580, i, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.dialog.FnBHalfStackDialogDragHandle.<anonymous> (FnBHalfStackDialogDragHandle.kt:37)");
            }
            androidx.compose.foundation.layout.q.b(i3.t(androidx.compose.ui.e.a, f, f2), mVar, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(androidx.compose.ui.e eVar, float f, float f2, long j, x1 x1Var, int i, int i2, n1.m mVar, int i3) {
        d(eVar, f, f2, j, x1Var, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
