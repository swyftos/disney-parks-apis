package p004i1;

import androidx.compose.foundation.layout.i3;
import androidx.compose.ui.e;
import j2.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;
import p008n1.b3;
import p008n1.m;
import p008n1.w;
import p008n1.w3;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a-\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lx3/h;", "thickness", "Landroidx/compose/ui/graphics/i0;", "color", "", "c", "(Landroidx/compose/ui/e;FJLn1/m;II)V", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDivider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Divider.kt\nandroidx/compose/material3/DividerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 8 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,119:1\n1282#2,6:120\n1282#2,6:126\n75#3:132\n123#4:133\n30#5:134\n30#5:141\n30#5:145\n30#5:152\n53#6,3:135\n60#6:139\n53#6,3:142\n53#6,3:146\n70#6:150\n53#6,3:153\n57#7:138\n61#7:149\n22#8:140\n22#8:151\n*S KotlinDebug\n*F\n+ 1 Divider.kt\nandroidx/compose/material3/DividerKt\n*L\n54#1:120,6\n82#1:126,6\n103#1:132\n103#1:133\n58#1:134\n59#1:141\n86#1:145\n87#1:152\n58#1:135,3\n59#1:139\n59#1:142,3\n86#1:146,3\n87#1:150\n87#1:153,3\n59#1:138\n87#1:149\n59#1:140\n87#1:151\n*E\n"})
public final class f6 {
    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0067  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:40:0x0072  */
    /* JADX WARN: Code duplicated, block: B:49:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x008e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0091  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:54:0x009b  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:81:0x0103  */
    /* JADX WARN: Code duplicated, block: B:84:0x010e  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    public static final void c(@Nullable e eVar, float f6, long j6, @Nullable m mVar, final int i6, final int i7) {
        e eVar2;
        int i8;
        float f7;
        final long jA;
        boolean z5;
        boolean z6;
        e eVar3;
        final float fB;
        w3 w3VarC;
        boolean z7;
        boolean z8;
        Object objN;
        int i9;
        m mVarA = mVar.A(75144485);
        int i10 = i7 & 1;
        if (i10 != 0) {
            i8 = i6 | 6;
            eVar2 = eVar;
        } else if ((i6 & 6) == 0) {
            eVar2 = eVar;
            i8 = (mVarA.changed(eVar2) ? 4 : 2) | i6;
        } else {
            eVar2 = eVar;
            i8 = i6;
        }
        int i11 = i7 & 2;
        if (i11 == 0) {
            if ((i6 & 48) == 0) {
                f7 = f6;
                i8 |= mVarA.u(f7) ? 32 : 16;
            }
            if ((i6 & 384) == 0) {
                jA = j6;
                if ((i7 & 4) == 0 || !mVarA.x(jA)) {
                    i9 = 128;
                } else {
                    i9 = 256;
                }
                i8 |= i9;
            } else {
                jA = j6;
            }
            z5 = true;
            if ((i8 & 147) != 146) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (mVarA.e(z6, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0 || mVarA.p()) {
                    if (i10 != 0) {
                        eVar3 = e.INSTANCE;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i11 != 0) {
                        fB = c6.f12856a.b();
                    } else {
                        fB = f7;
                    }
                    if ((i7 & 4) != 0) {
                        i8 &= -897;
                        jA = c6.f12856a.a(mVarA, 6);
                    }
                } else {
                    mVarA.n();
                    if ((i7 & 4) != 0) {
                        i8 &= -897;
                    }
                    eVar3 = eVar2;
                    fB = f7;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(75144485, i8, -1, "androidx.compose.material3.HorizontalDivider (Divider.kt:53)");
                }
                e eVarI = i3.i(i3.h(eVar3, 0.0f, 1, null), fB);
                if ((i8 & 112) == 32) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if ((((i8 & 896) ^ 384) > 256 || !mVarA.x(jA)) && (i8 & 384) != 256) {
                }
                z8 = z7 | z5;
                objN = mVarA.N();
                if (z8 || objN == m.INSTANCE.a()) {
                    objN = new Function1() { // from class: i1.d6
                        public final Object invoke(Object obj) {
                            return f6.d(fB, jA, (f) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                androidx.compose.foundation.w.b(eVarI, (Function1) objN, mVarA, 0);
                if (w.P()) {
                    w.X();
                }
            } else {
                mVarA.n();
                eVar3 = eVar2;
                fB = f7;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                final e eVar4 = eVar3;
                final float f8 = fB;
                final long j7 = jA;
                w3VarC.a(new Function2() { // from class: i1.e6
                    public final Object invoke(Object obj, Object obj2) {
                        return f6.e(eVar4, f8, j7, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        f7 = f6;
        if ((i6 & 384) == 0) {
            jA = j6;
            if ((i7 & 4) == 0) {
                i9 = 128;
            } else {
                i9 = 128;
            }
            i8 |= i9;
        } else {
            jA = j6;
        }
        z5 = true;
        if ((i8 & 147) != 146) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (mVarA.e(z6, i8 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i10 != 0) {
                    eVar3 = e.INSTANCE;
                } else {
                    eVar3 = eVar2;
                }
                if (i11 != 0) {
                    fB = c6.f12856a.b();
                } else {
                    fB = f7;
                }
                if ((i7 & 4) != 0) {
                    i8 &= -897;
                    jA = c6.f12856a.a(mVarA, 6);
                }
            } else {
                if (i10 != 0) {
                    eVar3 = e.INSTANCE;
                } else {
                    eVar3 = eVar2;
                }
                if (i11 != 0) {
                    fB = c6.f12856a.b();
                } else {
                    fB = f7;
                }
                if ((i7 & 4) != 0) {
                    i8 &= -897;
                    jA = c6.f12856a.a(mVarA, 6);
                }
            }
            mVarA.H();
            if (w.P()) {
                w.Y(75144485, i8, -1, "androidx.compose.material3.HorizontalDivider (Divider.kt:53)");
            }
            e eVarI2 = i3.i(i3.h(eVar3, 0.0f, 1, null), fB);
            if ((i8 & 112) == 32) {
                z7 = true;
            } else {
                z7 = false;
            }
            z5 = ((i8 & 896) ^ 384) > 256 ? false : false;
            z8 = z7 | z5;
            objN = mVarA.N();
            if (z8) {
                objN = new Function1() { // from class: i1.d6
                    public final Object invoke(Object obj) {
                        return f6.d(fB, jA, (f) obj);
                    }
                };
                mVarA.G(objN);
            } else {
                objN = new Function1() { // from class: i1.d6
                    public final Object invoke(Object obj) {
                        return f6.d(fB, jA, (f) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.foundation.w.b(eVarI2, (Function1) objN, mVarA, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
            eVar3 = eVar2;
            fB = f7;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            final e eVar5 = eVar3;
            final float f9 = fB;
            final long j8 = jA;
            w3VarC.a(new Function2() { // from class: i1.e6
                public final Object invoke(Object obj, Object obj2) {
                    return f6.e(eVar5, f9, j8, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(float f6, long j6, f fVar) {
        float fT1 = fVar.T1(f6);
        float f7 = 2;
        f.g2(fVar, j6, h2.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fVar.T1(f6) / f7)) & 4294967295L)), h2.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.b() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(fVar.T1(f6) / f7)) & 4294967295L)), fT1, 0, null, 0.0f, null, 0, 496, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(e eVar, float f6, long j6, int i6, int i7, m mVar, int i8) {
        c(eVar, f6, j6, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }
}
