package p005g1;

import androidx.compose.foundation.layout.a4;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.s3;
import androidx.compose.foundation.layout.v3;
import androidx.compose.foundation.layout.z3;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import com.baidu.location.LocationConst;
import h1.a2;
import h1.b2;
import j1.j0;
import j1.o0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import p004d3.d0;
import p004d3.f0;
import p004d3.u;
import p008k1.d3;
import p008k1.k2;
import s1.v;
import u3.h;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0016\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\u0019\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013R\u001a\u0010\u001c\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0011\u001a\u0004\b\u001b\u0010\u0013R\u001a\u0010\u001f\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0011\u001a\u0004\b\u001e\u0010\u0013R\u0011\u0010\"\u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b \u0010!R\u0011\u0010$\u001a\u00020\u000b8G¢\u0006\u0006\u001a\u0004\b\u001d\u0010#R\u0011\u0010&\u001a\u00020\u000b8G¢\u0006\u0006\u001a\u0004\b%\u0010#R\u0011\u0010*\u001a\u00020'8G¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lg1/n0;", "", "<init>", "()V", "Landroidx/compose/ui/Modifier;", "modifier", "Lu3/h;", "width", "height", "Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/ui/graphics/i0;", "color", "", "c", "(Landroidx/compose/ui/Modifier;FFLandroidx/compose/ui/graphics/x1;JLandroidx/compose/runtime/Composer;II)V", "b", "F", "g", "()F", "Elevation", "getSheetPeekHeight-D9Ej5fM", "SheetPeekHeight", "d", "k", "SheetMaxWidth", "e", "i", "PositionalThreshold", "f", "l", "VelocityThreshold", "h", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/x1;", "ExpandedShape", "(Landroidx/compose/runtime/Composer;I)J", "ContainerColor", "j", "ScrimColor", "Landroidx/compose/foundation/layout/s3;", "m", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/s3;", "windowInsets", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSheetDefaults.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SheetDefaults.kt\nandroidx/compose/material3/BottomSheetDefaults\n+ 2 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,548:1\n189#2:549\n1282#3,6:550\n113#4:556\n113#4:557\n113#4:558\n113#4:559\n*S KotlinDebug\n*F\n+ 1 SheetDefaults.kt\nandroidx/compose/material3/BottomSheetDefaults\n*L\n417#1:549\n420#1:550,6\n394#1:556\n397#1:557\n404#1:558\n406#1:559\n*E\n"})
public final class n0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float SheetPeekHeight;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final float PositionalThreshold;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n0 f14093a = new n0();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float Elevation = o0.f18002a.f();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final float SheetMaxWidth = h.h(640);

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final float VelocityThreshold = h.h(125);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f14099a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f14100b;

        a(float f6, float f7) {
            this.f14099a = f6;
            this.f14100b = f7;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(-1039573072, i6, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle.<anonymous> (SheetDefaults.kt:425)");
            }
            p.b(g3.t(Modifier.INSTANCE, this.f14099a, this.f14100b), composer, 0);
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    static {
        float f6 = 56;
        SheetPeekHeight = h.h(f6);
        PositionalThreshold = h.h(f6);
    }

    private n0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(String str, f0 f0Var) {
        d0.d0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(n0 n0Var, Modifier modifier, float f6, float f7, x1 x1Var, long j6, int i6, int i7, Composer composer, int i8) {
        n0Var.c(modifier, f6, f7, x1Var, j6, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0181  */
    /* JADX WARN: Code duplicated, block: B:105:0x018f  */
    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:45:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0082  */
    /* JADX WARN: Code duplicated, block: B:52:0x008a  */
    /* JADX WARN: Code duplicated, block: B:53:0x008d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0093  */
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    /* JADX WARN: Code duplicated, block: B:60:0x009e  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:91:0x010e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0135  */
    /* JADX WARN: Code duplicated, block: B:96:0x013d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0179  */
    public final void c(Modifier modifier, float f6, float f7, x1 x1Var, long j6, Composer composer, final int i6, final int i7) {
        Modifier modifier2;
        int i8;
        float fE;
        int i9;
        float fD;
        int i10;
        x1 extraLarge;
        long jN;
        boolean z6;
        Composer composer2;
        final Modifier modifier3;
        final float f8;
        final float f9;
        final x1 x1Var2;
        final long j7;
        d3 d3VarF;
        final String strB;
        boolean zChanged;
        Object objO;
        Composer composerD = composer.D(-1364277227);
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
        int i12 = i7 & 2;
        if (i12 == 0) {
            if ((i6 & 48) == 0) {
                fE = f6;
                i8 |= composerD.x(fE) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    fD = f7;
                    if (composerD.x(fD)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                if ((i6 & 3072) == 0) {
                    if ((i7 & 8) == 0) {
                        extraLarge = x1Var;
                        int i13 = composerD.changed(extraLarge) ? 2048 : 1024;
                        i8 |= i13;
                    } else {
                        extraLarge = x1Var;
                    }
                    i8 |= i13;
                } else {
                    extraLarge = x1Var;
                }
                if ((i6 & 24576) == 0) {
                    if ((i7 & 16) == 0) {
                        jN = j6;
                        int i14 = composerD.A(jN) ? 16384 : 8192;
                        i8 |= i14;
                    } else {
                        jN = j6;
                    }
                    i8 |= i14;
                } else {
                    jN = j6;
                }
                if ((i8 & 9363) != 9362) {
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
                        if (i12 != 0) {
                            fE = o0.f18002a.e();
                        }
                        if (i9 != 0) {
                            fD = o0.f18002a.d();
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            extraLarge = u7.f14993a.d(composerD, 6).getExtraLarge();
                        }
                        if ((i7 & 16) != 0) {
                            jN = d2.n(o0.f18002a.c(), composerD, 6);
                            i8 &= -57345;
                        }
                    } else {
                        composerD.r();
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                        }
                        if ((i7 & 16) != 0) {
                            i8 &= -57345;
                        }
                        modifier3 = modifier2;
                    }
                    float f10 = fD;
                    composerD.J();
                    if (d.P()) {
                        d.Y(-1364277227, i8, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle (SheetDefaults.kt:415)");
                    }
                    a2.Companion companion = a2.INSTANCE;
                    strB = b2.b(a2.a(ra.f14689c), composerD, 0);
                    Modifier modifierP = o2.p(modifier3, 0.0f, hc.f13474a, 1, null);
                    zChanged = composerD.changed(strB);
                    objO = composerD.O();
                    if (zChanged || objO == Composer.INSTANCE.a()) {
                        objO = new Function1() { // from class: g1.l0
                            public final Object invoke(Object obj) {
                                return n0.d(strB, (f0) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    int i15 = i8 >> 6;
                    composer2 = composerD;
                    pd.c(u.f(modifierP, false, (Function1) objO, 1, null), extraLarge, jN, 0L, 0.0f, 0.0f, null, v.e(-1039573072, true, new a(fE, f10), composerD, 54), composer2, (i15 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 12582912 | (i15 & 896), 120);
                    if (d.P()) {
                        d.X();
                    }
                    f8 = f10;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier3 = modifier2;
                    f8 = fD;
                }
                f9 = fE;
                x1Var2 = extraLarge;
                j7 = jN;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.m0
                        public final Object invoke(Object obj, Object obj2) {
                            return n0.e(this.f14004a, modifier3, f9, f8, x1Var2, j7, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 384;
            fD = f7;
            if ((i6 & 3072) == 0) {
                if ((i7 & 8) == 0) {
                    extraLarge = x1Var;
                    if (composerD.changed(extraLarge)) {
                    }
                    i8 |= i13;
                } else {
                    extraLarge = x1Var;
                }
                i8 |= i13;
            } else {
                extraLarge = x1Var;
            }
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    jN = j6;
                    if (composerD.A(jN)) {
                    }
                    i8 |= i14;
                } else {
                    jN = j6;
                }
                i8 |= i14;
            } else {
                jN = j6;
            }
            if ((i8 & 9363) != 9362) {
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
                    if (i12 != 0) {
                        fE = o0.f18002a.e();
                    }
                    if (i9 != 0) {
                        fD = o0.f18002a.d();
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        extraLarge = u7.f14993a.d(composerD, 6).getExtraLarge();
                    }
                    if ((i7 & 16) != 0) {
                        jN = d2.n(o0.f18002a.c(), composerD, 6);
                        i8 &= -57345;
                    }
                } else {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        fE = o0.f18002a.e();
                    }
                    if (i9 != 0) {
                        fD = o0.f18002a.d();
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        extraLarge = u7.f14993a.d(composerD, 6).getExtraLarge();
                    }
                    if ((i7 & 16) != 0) {
                        jN = d2.n(o0.f18002a.c(), composerD, 6);
                        i8 &= -57345;
                    }
                }
                float f11 = fD;
                composerD.J();
                if (d.P()) {
                    d.Y(-1364277227, i8, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle (SheetDefaults.kt:415)");
                }
                a2.Companion companion2 = a2.INSTANCE;
                strB = b2.b(a2.a(ra.f14689c), composerD, 0);
                Modifier modifierP2 = o2.p(modifier3, 0.0f, hc.f13474a, 1, null);
                zChanged = composerD.changed(strB);
                objO = composerD.O();
                if (zChanged) {
                    objO = new Function1() { // from class: g1.l0
                        public final Object invoke(Object obj) {
                            return n0.d(strB, (f0) obj);
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function1() { // from class: g1.l0
                        public final Object invoke(Object obj) {
                            return n0.d(strB, (f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                int i16 = i8 >> 6;
                composer2 = composerD;
                pd.c(u.f(modifierP2, false, (Function1) objO, 1, null), extraLarge, jN, 0L, 0.0f, 0.0f, null, v.e(-1039573072, true, new a(fE, f11), composerD, 54), composer2, (i16 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 12582912 | (i16 & 896), 120);
                if (d.P()) {
                    d.X();
                }
                f8 = f11;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                f8 = fD;
            }
            f9 = fE;
            x1Var2 = extraLarge;
            j7 = jN;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.m0
                    public final Object invoke(Object obj, Object obj2) {
                        return n0.e(this.f14004a, modifier3, f9, f8, x1Var2, j7, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        fE = f6;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                fD = f7;
                if (composerD.x(fD)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            if ((i6 & 3072) == 0) {
                if ((i7 & 8) == 0) {
                    extraLarge = x1Var;
                    if (composerD.changed(extraLarge)) {
                    }
                    i8 |= i13;
                } else {
                    extraLarge = x1Var;
                }
                i8 |= i13;
            } else {
                extraLarge = x1Var;
            }
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    jN = j6;
                    if (composerD.A(jN)) {
                    }
                    i8 |= i14;
                } else {
                    jN = j6;
                }
                i8 |= i14;
            } else {
                jN = j6;
            }
            if ((i8 & 9363) != 9362) {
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
                    if (i12 != 0) {
                        fE = o0.f18002a.e();
                    }
                    if (i9 != 0) {
                        fD = o0.f18002a.d();
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        extraLarge = u7.f14993a.d(composerD, 6).getExtraLarge();
                    }
                    if ((i7 & 16) != 0) {
                        jN = d2.n(o0.f18002a.c(), composerD, 6);
                        i8 &= -57345;
                    }
                } else {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        fE = o0.f18002a.e();
                    }
                    if (i9 != 0) {
                        fD = o0.f18002a.d();
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        extraLarge = u7.f14993a.d(composerD, 6).getExtraLarge();
                    }
                    if ((i7 & 16) != 0) {
                        jN = d2.n(o0.f18002a.c(), composerD, 6);
                        i8 &= -57345;
                    }
                }
                float f12 = fD;
                composerD.J();
                if (d.P()) {
                    d.Y(-1364277227, i8, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle (SheetDefaults.kt:415)");
                }
                a2.Companion companion3 = a2.INSTANCE;
                strB = b2.b(a2.a(ra.f14689c), composerD, 0);
                Modifier modifierP3 = o2.p(modifier3, 0.0f, hc.f13474a, 1, null);
                zChanged = composerD.changed(strB);
                objO = composerD.O();
                if (zChanged) {
                    objO = new Function1() { // from class: g1.l0
                        public final Object invoke(Object obj) {
                            return n0.d(strB, (f0) obj);
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function1() { // from class: g1.l0
                        public final Object invoke(Object obj) {
                            return n0.d(strB, (f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                int i17 = i8 >> 6;
                composer2 = composerD;
                pd.c(u.f(modifierP3, false, (Function1) objO, 1, null), extraLarge, jN, 0L, 0.0f, 0.0f, null, v.e(-1039573072, true, new a(fE, f12), composerD, 54), composer2, (i17 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 12582912 | (i17 & 896), 120);
                if (d.P()) {
                    d.X();
                }
                f8 = f12;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                f8 = fD;
            }
            f9 = fE;
            x1Var2 = extraLarge;
            j7 = jN;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.m0
                    public final Object invoke(Object obj, Object obj2) {
                        return n0.e(this.f14004a, modifier3, f9, f8, x1Var2, j7, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        fD = f7;
        if ((i6 & 3072) == 0) {
            if ((i7 & 8) == 0) {
                extraLarge = x1Var;
                if (composerD.changed(extraLarge)) {
                }
                i8 |= i13;
            } else {
                extraLarge = x1Var;
            }
            i8 |= i13;
        } else {
            extraLarge = x1Var;
        }
        if ((i6 & 24576) == 0) {
            if ((i7 & 16) == 0) {
                jN = j6;
                if (composerD.A(jN)) {
                }
                i8 |= i14;
            } else {
                jN = j6;
            }
            i8 |= i14;
        } else {
            jN = j6;
        }
        if ((i8 & 9363) != 9362) {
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
                if (i12 != 0) {
                    fE = o0.f18002a.e();
                }
                if (i9 != 0) {
                    fD = o0.f18002a.d();
                }
                if ((i7 & 8) != 0) {
                    i8 &= -7169;
                    extraLarge = u7.f14993a.d(composerD, 6).getExtraLarge();
                }
                if ((i7 & 16) != 0) {
                    jN = d2.n(o0.f18002a.c(), composerD, 6);
                    i8 &= -57345;
                }
            } else {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i12 != 0) {
                    fE = o0.f18002a.e();
                }
                if (i9 != 0) {
                    fD = o0.f18002a.d();
                }
                if ((i7 & 8) != 0) {
                    i8 &= -7169;
                    extraLarge = u7.f14993a.d(composerD, 6).getExtraLarge();
                }
                if ((i7 & 16) != 0) {
                    jN = d2.n(o0.f18002a.c(), composerD, 6);
                    i8 &= -57345;
                }
            }
            float f13 = fD;
            composerD.J();
            if (d.P()) {
                d.Y(-1364277227, i8, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle (SheetDefaults.kt:415)");
            }
            a2.Companion companion4 = a2.INSTANCE;
            strB = b2.b(a2.a(ra.f14689c), composerD, 0);
            Modifier modifierP4 = o2.p(modifier3, 0.0f, hc.f13474a, 1, null);
            zChanged = composerD.changed(strB);
            objO = composerD.O();
            if (zChanged) {
                objO = new Function1() { // from class: g1.l0
                    public final Object invoke(Object obj) {
                        return n0.d(strB, (f0) obj);
                    }
                };
                composerD.I(objO);
            } else {
                objO = new Function1() { // from class: g1.l0
                    public final Object invoke(Object obj) {
                        return n0.d(strB, (f0) obj);
                    }
                };
                composerD.I(objO);
            }
            int i18 = i8 >> 6;
            composer2 = composerD;
            pd.c(u.f(modifierP4, false, (Function1) objO, 1, null), extraLarge, jN, 0L, 0.0f, 0.0f, null, v.e(-1039573072, true, new a(fE, f13), composerD, 54), composer2, (i18 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 12582912 | (i18 & 896), 120);
            if (d.P()) {
                d.X();
            }
            f8 = f13;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
            f8 = fD;
        }
        f9 = fE;
        x1Var2 = extraLarge;
        j7 = jN;
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.m0
                public final Object invoke(Object obj, Object obj2) {
                    return n0.e(this.f14004a, modifier3, f9, f8, x1Var2, j7, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @JvmName(name = "getContainerColor")
    public final long f(Composer composer, int i6) {
        if (d.P()) {
            d.Y(433375448, i6, -1, "androidx.compose.material3.BottomSheetDefaults.<get-ContainerColor> (SheetDefaults.kt:383)");
        }
        long jN = d2.n(o0.f18002a.a(), composer, 6);
        if (d.P()) {
            d.X();
        }
        return jN;
    }

    public final float g() {
        return Elevation;
    }

    @JvmName(name = "getExpandedShape")
    public final x1 h(Composer composer, int i6) {
        if (d.P()) {
            d.Y(1683783414, i6, -1, "androidx.compose.material3.BottomSheetDefaults.<get-ExpandedShape> (SheetDefaults.kt:379)");
        }
        x1 x1VarI = bc.i(o0.f18002a.b(), composer, 6);
        if (d.P()) {
            d.X();
        }
        return x1VarI;
    }

    public final float i() {
        return PositionalThreshold;
    }

    @JvmName(name = "getScrimColor")
    public final long j(Composer composer, int i6) {
        if (d.P()) {
            d.Y(-2040719176, i6, -1, "androidx.compose.material3.BottomSheetDefaults.<get-ScrimColor> (SheetDefaults.kt:390)");
        }
        long jP = i0.p(d2.n(j0.f17859a.a(), composer, 6), 0.32f, 0.0f, 0.0f, 0.0f, 14, null);
        if (d.P()) {
            d.X();
        }
        return jP;
    }

    public final float k() {
        return SheetMaxWidth;
    }

    public final float l() {
        return VelocityThreshold;
    }

    @JvmName(name = "getWindowInsets")
    public final s3 m(Composer composer, int i6) {
        if (d.P()) {
            d.Y(-511309409, i6, -1, "androidx.compose.material3.BottomSheetDefaults.<get-windowInsets> (SheetDefaults.kt:401)");
        }
        s3 s3VarD = a4.d(s3.INSTANCE, composer, 6);
        z3.Companion companion = z3.INSTANCE;
        s3 s3VarJ = v3.j(s3VarD, z3.l(companion.e(), companion.g()));
        if (d.P()) {
            d.X();
        }
        return s3VarJ;
    }
}
