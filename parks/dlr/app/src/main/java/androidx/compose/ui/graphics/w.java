package androidx.compose.ui.graphics;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a7\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\b\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\t\u001a/\u0010\n\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a9\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001aA\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a'\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"", "p0", "p1", "p2", "p3", "t", "d", "(FFFFF)F", "c", "(FFF)F", "e", "(FFFF)F", "", "roots", "", "index", "f", "(FFF[FI)I", "p0y", "p1y", "p2y", "p3y", "Landroidx/collection/i;", "b", "(FFFF[FI)J", "r", "g", "(F[FI)I", "ui-graphics_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBezier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Bezier.kt\nandroidx/compose/ui/graphics/BezierKt\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,1001:1\n151#1:1002\n469#1:1003\n470#1:1014\n469#1:1015\n470#1:1026\n469#1:1027\n470#1:1038\n469#1:1039\n470#1:1050\n469#1:1051\n470#1:1062\n451#1:1063\n451#1:1064\n451#1:1065\n469#1:1066\n470#1:1077\n469#1:1078\n470#1:1089\n469#1:1090\n470#1:1101\n469#1:1112\n470#1:1123\n469#1:1124\n470#1:1135\n469#1:1136\n470#1:1147\n469#1:1148\n470#1:1159\n469#1:1160\n470#1:1171\n469#1:1172\n470#1:1183\n270#1:1184\n270#1:1185\n975#1:1186\n975#1:1187\n989#1:1188\n989#1:1189\n270#1:1190\n469#1:1201\n470#1:1212\n453#1:1213\n453#1:1216\n65#2,10:1004\n65#2,10:1016\n65#2,10:1028\n65#2,10:1040\n65#2,10:1052\n65#2,10:1067\n65#2,10:1079\n65#2,10:1091\n83#2,10:1102\n65#2,10:1113\n65#2,10:1125\n65#2,10:1137\n65#2,10:1149\n65#2,10:1161\n65#2,10:1173\n65#2,10:1191\n65#2,10:1202\n46#2:1214\n56#2:1215\n65#2,10:1217\n*S KotlinDebug\n*F\n+ 1 Bezier.kt\nandroidx/compose/ui/graphics/BezierKt\n*L\n131#1:1002\n131#1:1003\n131#1:1014\n151#1:1015\n151#1:1026\n171#1:1027\n171#1:1038\n174#1:1039\n174#1:1050\n176#1:1051\n176#1:1062\n205#1:1063\n207#1:1064\n209#1:1065\n212#1:1066\n212#1:1077\n217#1:1078\n217#1:1089\n220#1:1090\n220#1:1101\n241#1:1112\n241#1:1123\n244#1:1124\n244#1:1135\n247#1:1136\n247#1:1147\n251#1:1148\n251#1:1159\n254#1:1160\n254#1:1171\n261#1:1172\n261#1:1183\n344#1:1184\n359#1:1185\n378#1:1186\n379#1:1187\n403#1:1188\n404#1:1189\n436#1:1190\n480#1:1201\n480#1:1212\n615#1:1213\n796#1:1216\n131#1:1004,10\n151#1:1016,10\n171#1:1028,10\n174#1:1040,10\n176#1:1052,10\n212#1:1067,10\n217#1:1079,10\n220#1:1091,10\n237#1:1102,10\n241#1:1113,10\n244#1:1125,10\n247#1:1137,10\n251#1:1149,10\n254#1:1161,10\n261#1:1173,10\n469#1:1191,10\n480#1:1202,10\n780#1:1214\n783#1:1215\n836#1:1217,10\n*E\n"})
public final class w {
    public static final long b(float f6, float f7, float f8, float f9, @NotNull float[] fArr, int i6) {
        float f10 = (f7 - f6) * 3.0f;
        float f11 = (f8 - f7) * 3.0f;
        float f12 = (f9 - f8) * 3.0f;
        int iF = f(f10, f11, f12, fArr, i6);
        float f13 = (f11 - f10) * 2.0f;
        int iG = iF + g((-f13) / (((f12 - f11) * 2.0f) - f13), fArr, i6 + iF);
        float fMin = Math.min(f6, f9);
        float fMax = Math.max(f6, f9);
        for (int i7 = 0; i7 < iG; i7++) {
            float fD = d(f6, f7, f8, f9, fArr[i7]);
            fMin = Math.min(fMin, fD);
            fMax = Math.max(fMax, fD);
        }
        return androidx.collection.i.a(fMin, fMax);
    }

    public static final float c(float f6, float f7, float f8) {
        return ((((((f6 - f7) + 0.33333334f) * f8) + (f7 - (2.0f * f6))) * f8) + f6) * 3.0f * f8;
    }

    private static final float d(float f6, float f7, float f8, float f9, float f10) {
        float f11 = (f9 + ((f7 - f8) * 3.0f)) - f6;
        return (((((f11 * f10) + (((f8 - (2.0f * f7)) + f6) * 3.0f)) * f10) + ((f7 - f6) * 3.0f)) * f10) + f6;
    }

    public static final float e(float f6, float f7, float f8, float f9) {
        float f10;
        float f11;
        double d6 = f6;
        double d7 = ((d6 - (((double) f7) * 2.0d)) + ((double) f8)) * 3.0d;
        double d8 = ((double) (f7 - f6)) * 3.0d;
        double d9 = ((double) (-f6)) + (((double) (f7 - f8)) * 3.0d) + ((double) f9);
        if (Math.abs(d9 - 0.0d) < 1.0E-7d) {
            if (Math.abs(d7 - 0.0d) < 1.0E-7d) {
                if (Math.abs(d8 - 0.0d) < 1.0E-7d) {
                    return Float.NaN;
                }
                float f12 = (float) ((-d6) / d8);
                f10 = f12 >= 0.0f ? f12 : 0.0f;
                f11 = f10 <= 1.0f ? f10 : 1.0f;
                if (Math.abs(f11 - f12) > 1.05E-6f) {
                    return Float.NaN;
                }
                return f11;
            }
            double dSqrt = Math.sqrt((d8 * d8) - ((4.0d * d7) * d6));
            double d10 = d7 * 2.0d;
            float f13 = (float) ((dSqrt - d8) / d10);
            float f14 = f13 < 0.0f ? 0.0f : f13;
            if (f14 > 1.0f) {
                f14 = 1.0f;
            }
            if (Math.abs(f14 - f13) > 1.05E-6f) {
                f14 = Float.NaN;
            }
            if (!Float.isNaN(f14)) {
                return f14;
            }
            float f15 = (float) (((-d8) - dSqrt) / d10);
            f10 = f15 >= 0.0f ? f15 : 0.0f;
            f11 = f10 <= 1.0f ? f10 : 1.0f;
            if (Math.abs(f11 - f15) > 1.05E-6f) {
                return Float.NaN;
            }
            return f11;
        }
        double d11 = d7 / d9;
        double d12 = d8 / d9;
        double d13 = d6 / d9;
        double d14 = ((d12 * 3.0d) - (d11 * d11)) / 9.0d;
        double d15 = (((((2.0d * d11) * d11) * d11) - ((9.0d * d11) * d12)) + (d13 * 27.0d)) / 54.0d;
        double d16 = d14 * d14 * d14;
        double d17 = (d15 * d15) + d16;
        double d18 = d11 / 3.0d;
        if (d17 >= 0.0d) {
            if (d17 != 0.0d) {
                double dSqrt2 = Math.sqrt(d17);
                float fA = (float) (((double) (z3.c.a((float) ((-d15) + dSqrt2)) - z3.c.a((float) (d15 + dSqrt2)))) - d18);
                f10 = fA >= 0.0f ? fA : 0.0f;
                f11 = f10 <= 1.0f ? f10 : 1.0f;
                if (Math.abs(f11 - fA) > 1.05E-6f) {
                    return Float.NaN;
                }
                return f11;
            }
            float f16 = -z3.c.a((float) d15);
            float f17 = (float) d18;
            float f18 = (2.0f * f16) - f17;
            float f19 = f18 < 0.0f ? 0.0f : f18;
            if (f19 > 1.0f) {
                f19 = 1.0f;
            }
            if (Math.abs(f19 - f18) > 1.05E-6f) {
                f19 = Float.NaN;
            }
            if (!Float.isNaN(f19)) {
                return f19;
            }
            float f20 = (-f16) - f17;
            f10 = f20 >= 0.0f ? f20 : 0.0f;
            f11 = f10 <= 1.0f ? f10 : 1.0f;
            if (Math.abs(f11 - f20) > 1.05E-6f) {
                return Float.NaN;
            }
            return f11;
        }
        double dSqrt3 = Math.sqrt(-d16);
        double d19 = (-d15) / dSqrt3;
        if (d19 < -1.0d) {
            d19 = -1.0d;
        }
        if (d19 > 1.0d) {
            d19 = 1.0d;
        }
        double dAcos = Math.acos(d19);
        double dA = z3.c.a((float) dSqrt3) * 2.0f;
        float fCos = (float) ((Math.cos(dAcos / 3.0d) * dA) - d18);
        float f21 = fCos < 0.0f ? 0.0f : fCos;
        if (f21 > 1.0f) {
            f21 = 1.0f;
        }
        if (Math.abs(f21 - fCos) > 1.05E-6f) {
            f21 = Float.NaN;
        }
        if (!Float.isNaN(f21)) {
            return f21;
        }
        float fCos2 = (float) ((Math.cos((6.283185307179586d + dAcos) / 3.0d) * dA) - d18);
        float f22 = fCos2 < 0.0f ? 0.0f : fCos2;
        if (f22 > 1.0f) {
            f22 = 1.0f;
        }
        if (Math.abs(f22 - fCos2) > 1.05E-6f) {
            f22 = Float.NaN;
        }
        if (!Float.isNaN(f22)) {
            return f22;
        }
        float fCos3 = (float) ((dA * Math.cos((dAcos + 12.566370614359172d) / 3.0d)) - d18);
        f10 = fCos3 >= 0.0f ? fCos3 : 0.0f;
        f11 = f10 <= 1.0f ? f10 : 1.0f;
        if (Math.abs(f11 - fCos3) > 1.05E-6f) {
            return Float.NaN;
        }
        return f11;
    }

    private static final int f(float f6, float f7, float f8, float[] fArr, int i6) {
        double d6 = f6;
        double d7 = f7;
        double d8 = f8;
        double d9 = d7 * 2.0d;
        double d10 = (d6 - d9) + d8;
        if (d10 == 0.0d) {
            if (d7 == d8) {
                return 0;
            }
            return g((float) ((d9 - d8) / (d9 - (d8 * 2.0d))), fArr, i6);
        }
        double d11 = -Math.sqrt((d7 * d7) - (d8 * d6));
        double d12 = (-d6) + d7;
        int iG = g((float) ((-(d11 + d12)) / d10), fArr, i6);
        int iG2 = iG + g((float) ((d11 - d12) / d10), fArr, i6 + iG);
        if (iG2 <= 1) {
            return iG2;
        }
        float f9 = fArr[i6];
        int i7 = i6 + 1;
        float f10 = fArr[i7];
        if (f9 <= f10) {
            return f9 == f10 ? iG2 - 1 : iG2;
        }
        fArr[i6] = f10;
        fArr[i7] = f9;
        return iG2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int g(float f6, float[] fArr, int i6) {
        float f7 = f6 >= 0.0f ? f6 : 0.0f;
        if (f7 > 1.0f) {
            f7 = 1.0f;
        }
        if (Math.abs(f7 - f6) > 1.05E-6f) {
            f7 = Float.NaN;
        }
        fArr[i6] = f7;
        return !Float.isNaN(f7) ? 1 : 0;
    }
}
