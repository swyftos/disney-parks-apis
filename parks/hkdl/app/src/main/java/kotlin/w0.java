package kotlin;

import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.platform.g1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.d3;
import p008k1.k2;
import u3.h;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a7\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/i0;", "color", "Lu3/h;", "thickness", "startIndent", "", "b", "(Landroidx/compose/ui/Modifier;JFFLandroidx/compose/runtime/Composer;II)V", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDivider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Divider.kt\nandroidx/compose/material/DividerKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,68:1\n113#2:69\n113#2:70\n123#2:72\n75#3:71\n*S KotlinDebug\n*F\n+ 1 Divider.kt\nandroidx/compose/material/DividerKt\n*L\n49#1:69\n50#1:70\n60#1:72\n60#1:71\n*E\n"})
public final class w0 {
    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:40:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:51:0x008b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0092  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a3 A[PHI: r2 r4 r7 r9
  0x00a3: PHI (r2v8 androidx.compose.ui.Modifier) = (r2v5 androidx.compose.ui.Modifier), (r2v10 androidx.compose.ui.Modifier) binds: [B:69:0x00d6, B:59:0x00a2] A[DONT_GENERATE, DONT_INLINE]
  0x00a3: PHI (r4v29 int) = (r4v13 int), (r4v30 int) binds: [B:69:0x00d6, B:59:0x00a2] A[DONT_GENERATE, DONT_INLINE]
  0x00a3: PHI (r7v8 long) = (r7v4 long), (r7v1 long) binds: [B:69:0x00d6, B:59:0x00a2] A[DONT_GENERATE, DONT_INLINE]
  0x00a3: PHI (r9v8 float) = (r9v5 float), (r9v2 float) binds: [B:69:0x00d6, B:59:0x00a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:61:0x00a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:80:0x0112  */
    /* JADX WARN: Code duplicated, block: B:81:0x0131  */
    /* JADX WARN: Code duplicated, block: B:84:0x0161  */
    /* JADX WARN: Code duplicated, block: B:87:0x0168  */
    /* JADX WARN: Code duplicated, block: B:90:0x0174  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    public static final void b(Modifier modifier, long j6, float f6, float f7, Composer composer, final int i6, final int i7) {
        Modifier modifier2;
        int i8;
        long jP;
        float fH;
        int i9;
        float f8;
        int i10;
        boolean z6;
        Modifier modifier3;
        final float f9;
        final float f10;
        d3 d3VarF;
        float fH2;
        Modifier modifierR;
        float fH3;
        Composer composerD = composer.D(-1249392198);
        int i11 = i7 & 1;
        if (i11 != 0) {
            i8 = i6 | 6;
            modifier2 = modifier;
        } else if ((i6 & 6) == 0) {
            modifier2 = modifier;
            i8 = (composerD.changed(modifier2) ? 4 : 2) | i6;
        } else {
            modifier2 = modifier;
            i8 = i6;
        }
        if ((i6 & 48) == 0) {
            jP = j6;
            i8 |= ((i7 & 2) == 0 && composerD.A(jP)) ? 32 : 16;
        } else {
            jP = j6;
        }
        int i12 = i7 & 4;
        if (i12 == 0) {
            if ((i6 & 384) == 0) {
                fH = f6;
                i8 |= composerD.x(fH) ? 256 : 128;
            }
            i9 = i7 & 8;
            if (i9 != 0) {
                if ((i6 & 3072) == 0) {
                    f8 = f7;
                    if (composerD.x(f8)) {
                        i10 = 2048;
                    } else {
                        i10 = 1024;
                    }
                    i8 |= i10;
                }
                if ((i8 & 1171) != 1170) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0 || composerD.s()) {
                        if (i11 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i7 & 2) != 0) {
                            jP = i0.p(s2.f9692a.a(composerD, 6).i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                            i8 &= -113;
                        }
                        if (i12 != 0) {
                            fH = h.h(1);
                        }
                        if (i9 != 0) {
                            fH2 = h.h(0);
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(-1249392198, i8, -1, "androidx.compose.material.Divider (Divider.kt:50)");
                        }
                        if (fH2 == 0.0f) {
                            modifierR = Modifier.INSTANCE;
                        } else {
                            modifierR = o2.r(Modifier.INSTANCE, fH2, 0.0f, 0.0f, 0.0f, 14, null);
                        }
                        if (h.l(fH, h.INSTANCE.a())) {
                            composerD.v(-455967894);
                            fH3 = h.h(1.0f / ((u3.d) composerD.p(g1.f())).getDensity());
                            composerD.t();
                        } else {
                            composerD.v(-455901337);
                            composerD.t();
                            fH3 = fH;
                        }
                        p.b(androidx.compose.foundation.h.d(g3.i(g3.h(modifier3.then(modifierR), 0.0f, 1, null), fH3), jP, null, 2, null), composerD, 0);
                        if (d.P()) {
                            d.X();
                        }
                        f9 = fH2;
                    } else {
                        composerD.r();
                        if ((i7 & 2) != 0) {
                            i8 &= -113;
                        }
                        modifier3 = modifier2;
                    }
                    fH2 = f8;
                    composerD.J();
                    if (d.P()) {
                        d.Y(-1249392198, i8, -1, "androidx.compose.material.Divider (Divider.kt:50)");
                    }
                    if (fH2 == 0.0f) {
                        modifierR = Modifier.INSTANCE;
                    } else {
                        modifierR = o2.r(Modifier.INSTANCE, fH2, 0.0f, 0.0f, 0.0f, 14, null);
                    }
                    if (h.l(fH, h.INSTANCE.a())) {
                        composerD.v(-455967894);
                        fH3 = h.h(1.0f / ((u3.d) composerD.p(g1.f())).getDensity());
                        composerD.t();
                    } else {
                        composerD.v(-455901337);
                        composerD.t();
                        fH3 = fH;
                    }
                    p.b(androidx.compose.foundation.h.d(g3.i(g3.h(modifier3.then(modifierR), 0.0f, 1, null), fH3), jP, null, 2, null), composerD, 0);
                    if (d.P()) {
                        d.X();
                    }
                    f9 = fH2;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    f9 = f8;
                }
                f10 = fH;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier4 = modifier3;
                    final long j7 = jP;
                    d3VarF.a(new Function2() { // from class: b1.v0
                        public final Object invoke(Object obj, Object obj2) {
                            return w0.c(modifier4, j7, f10, f9, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            f8 = f7;
            if ((i8 & 1171) != 1170) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i7 & 2) != 0) {
                        jP = i0.p(s2.f9692a.a(composerD, 6).i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                        i8 &= -113;
                    }
                    if (i12 != 0) {
                        fH = h.h(1);
                    }
                    if (i9 != 0) {
                        fH2 = h.h(0);
                    } else {
                        fH2 = f8;
                    }
                } else {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i7 & 2) != 0) {
                        jP = i0.p(s2.f9692a.a(composerD, 6).i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                        i8 &= -113;
                    }
                    if (i12 != 0) {
                        fH = h.h(1);
                    }
                    if (i9 != 0) {
                        fH2 = h.h(0);
                    } else {
                        fH2 = f8;
                    }
                }
                composerD.J();
                if (d.P()) {
                    d.Y(-1249392198, i8, -1, "androidx.compose.material.Divider (Divider.kt:50)");
                }
                if (fH2 == 0.0f) {
                    modifierR = Modifier.INSTANCE;
                } else {
                    modifierR = o2.r(Modifier.INSTANCE, fH2, 0.0f, 0.0f, 0.0f, 14, null);
                }
                if (h.l(fH, h.INSTANCE.a())) {
                    composerD.v(-455967894);
                    fH3 = h.h(1.0f / ((u3.d) composerD.p(g1.f())).getDensity());
                    composerD.t();
                } else {
                    composerD.v(-455901337);
                    composerD.t();
                    fH3 = fH;
                }
                p.b(androidx.compose.foundation.h.d(g3.i(g3.h(modifier3.then(modifierR), 0.0f, 1, null), fH3), jP, null, 2, null), composerD, 0);
                if (d.P()) {
                    d.X();
                }
                f9 = fH2;
            } else {
                composerD.r();
                modifier3 = modifier2;
                f9 = f8;
            }
            f10 = fH;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier5 = modifier3;
                final long j8 = jP;
                d3VarF.a(new Function2() { // from class: b1.v0
                    public final Object invoke(Object obj, Object obj2) {
                        return w0.c(modifier5, j8, f10, f9, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        fH = f6;
        i9 = i7 & 8;
        if (i9 != 0) {
            if ((i6 & 3072) == 0) {
                f8 = f7;
                if (composerD.x(f8)) {
                    i10 = 2048;
                } else {
                    i10 = 1024;
                }
                i8 |= i10;
            }
            if ((i8 & 1171) != 1170) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i7 & 2) != 0) {
                        jP = i0.p(s2.f9692a.a(composerD, 6).i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                        i8 &= -113;
                    }
                    if (i12 != 0) {
                        fH = h.h(1);
                    }
                    if (i9 != 0) {
                        fH2 = h.h(0);
                    } else {
                        fH2 = f8;
                    }
                } else {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i7 & 2) != 0) {
                        jP = i0.p(s2.f9692a.a(composerD, 6).i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                        i8 &= -113;
                    }
                    if (i12 != 0) {
                        fH = h.h(1);
                    }
                    if (i9 != 0) {
                        fH2 = h.h(0);
                    } else {
                        fH2 = f8;
                    }
                }
                composerD.J();
                if (d.P()) {
                    d.Y(-1249392198, i8, -1, "androidx.compose.material.Divider (Divider.kt:50)");
                }
                if (fH2 == 0.0f) {
                    modifierR = Modifier.INSTANCE;
                } else {
                    modifierR = o2.r(Modifier.INSTANCE, fH2, 0.0f, 0.0f, 0.0f, 14, null);
                }
                if (h.l(fH, h.INSTANCE.a())) {
                    composerD.v(-455967894);
                    fH3 = h.h(1.0f / ((u3.d) composerD.p(g1.f())).getDensity());
                    composerD.t();
                } else {
                    composerD.v(-455901337);
                    composerD.t();
                    fH3 = fH;
                }
                p.b(androidx.compose.foundation.h.d(g3.i(g3.h(modifier3.then(modifierR), 0.0f, 1, null), fH3), jP, null, 2, null), composerD, 0);
                if (d.P()) {
                    d.X();
                }
                f9 = fH2;
            } else {
                composerD.r();
                modifier3 = modifier2;
                f9 = f8;
            }
            f10 = fH;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier6 = modifier3;
                final long j9 = jP;
                d3VarF.a(new Function2() { // from class: b1.v0
                    public final Object invoke(Object obj, Object obj2) {
                        return w0.c(modifier6, j9, f10, f9, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        f8 = f7;
        if ((i8 & 1171) != 1170) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerD.g(z6, i8 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i7 & 2) != 0) {
                    jP = i0.p(s2.f9692a.a(composerD, 6).i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                    i8 &= -113;
                }
                if (i12 != 0) {
                    fH = h.h(1);
                }
                if (i9 != 0) {
                    fH2 = h.h(0);
                } else {
                    fH2 = f8;
                }
            } else {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i7 & 2) != 0) {
                    jP = i0.p(s2.f9692a.a(composerD, 6).i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                    i8 &= -113;
                }
                if (i12 != 0) {
                    fH = h.h(1);
                }
                if (i9 != 0) {
                    fH2 = h.h(0);
                } else {
                    fH2 = f8;
                }
            }
            composerD.J();
            if (d.P()) {
                d.Y(-1249392198, i8, -1, "androidx.compose.material.Divider (Divider.kt:50)");
            }
            if (fH2 == 0.0f) {
                modifierR = Modifier.INSTANCE;
            } else {
                modifierR = o2.r(Modifier.INSTANCE, fH2, 0.0f, 0.0f, 0.0f, 14, null);
            }
            if (h.l(fH, h.INSTANCE.a())) {
                composerD.v(-455967894);
                fH3 = h.h(1.0f / ((u3.d) composerD.p(g1.f())).getDensity());
                composerD.t();
            } else {
                composerD.v(-455901337);
                composerD.t();
                fH3 = fH;
            }
            p.b(androidx.compose.foundation.h.d(g3.i(g3.h(modifier3.then(modifierR), 0.0f, 1, null), fH3), jP, null, 2, null), composerD, 0);
            if (d.P()) {
                d.X();
            }
            f9 = fH2;
        } else {
            composerD.r();
            modifier3 = modifier2;
            f9 = f8;
        }
        f10 = fH;
        d3VarF = composerD.F();
        if (d3VarF != null) {
            final Modifier modifier7 = modifier3;
            final long j10 = jP;
            d3VarF.a(new Function2() { // from class: b1.v0
                public final Object invoke(Object obj, Object obj2) {
                    return w0.c(modifier7, j10, f10, f9, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(Modifier modifier, long j6, float f6, float f7, int i6, int i7, Composer composer, int i8) {
        b(modifier, j6, f6, f7, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }
}
