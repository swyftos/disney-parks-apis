package i2;

import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u000e\u001a'\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a%\u0010\b\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\u0007\u001a%\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a?\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a?\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0017\u0010\u0016\u001aO\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001aO\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u001c\u0010\u001b\u001a?\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0016\u001a?\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0012\u0010\u0016\u001a\u001f\u0010\u0019\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0019\u0010\u001e\u001a\u001f\u0010\u0014\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020\u001fH\u0000¢\u0006\u0004\b\u0014\u0010 \u001a\u0017\u0010\"\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001fH\u0000¢\u0006\u0004\b\"\u0010#\u001a\u001f\u0010&\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u001fH\u0000¢\u0006\u0004\b&\u0010'\u001a\u001f\u0010(\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u001fH\u0000¢\u0006\u0004\b(\u0010'\u001a\u001f\u0010!\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u001fH\u0000¢\u0006\u0004\b!\u0010'\u001a'\u0010\u0018\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020\u001fH\u0000¢\u0006\u0004\b\u0018\u0010,¨\u0006-"}, d2 = {"Li2/c;", "source", "destination", "Li2/r;", "intent", "Li2/l;", "j", "(Li2/c;Li2/c;I)Li2/l;", "h", "Li2/i0;", "whitePoint", "Li2/a;", "adaptation", "c", "(Li2/c;Li2/i0;Li2/a;)Li2/c;", "", "x", "a", "b", "d", "g", "o", "(DDDDDD)D", "q", "e", "f", "p", "(DDDDDDDD)D", "r", "", "(Li2/i0;Li2/i0;)Z", "", "([F[F)Z", "m", "k", "([F)[F", "lhs", "rhs", "l", "([F[F)[F", "n", "matrix", "srcWhitePoint", "dstWhitePoint", "([F[F[F)[F", "ui-graphics_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nColorSpace.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorSpace.kt\nandroidx/compose/ui/graphics/colorspace/ColorSpaceKt\n+ 2 Connector.kt\nandroidx/compose/ui/graphics/colorspace/ConnectorKt\n+ 3 IntObjectMap.kt\nandroidx/collection/MutableIntObjectMap\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,717:1\n326#2:718\n679#3:719\n1#4:720\n*S KotlinDebug\n*F\n+ 1 ColorSpace.kt\nandroidx/compose/ui/graphics/colorspace/ColorSpaceKt\n*L\n401#1:718\n401#1:719\n401#1:720\n*E\n"})
public final class d {
    public static final double a(double d6, double d7, double d8, double d9, double d10, double d11) {
        return Math.copySign(o(d6 < 0.0d ? -d6 : d6, d7, d8, d9, d10, d11), d6);
    }

    public static final double b(double d6, double d7, double d8, double d9, double d10, double d11) {
        return Math.copySign(q(d6 < 0.0d ? -d6 : d6, d7, d8, d9, d10, d11), d6);
    }

    @JvmOverloads
    @NotNull
    public static final c c(@NotNull c cVar, @NotNull WhitePoint whitePoint, @NotNull a aVar) {
        if (b.e(cVar.getModel(), b.INSTANCE.b())) {
            Intrinsics.checkNotNull(cVar, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
            f0 f0Var = (f0) cVar;
            if (!f(f0Var.getWhitePoint(), whitePoint)) {
                return new f0(f0Var, l(e(aVar.getTransform(), f0Var.getWhitePoint().c(), whitePoint.c()), f0Var.getTransform()), whitePoint);
            }
        }
        return cVar;
    }

    public static /* synthetic */ c d(c cVar, WhitePoint whitePoint, a aVar, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            aVar = a.INSTANCE.a();
        }
        return c(cVar, whitePoint, aVar);
    }

    @NotNull
    public static final float[] e(@NotNull float[] fArr, @NotNull float[] fArr2, @NotNull float[] fArr3) {
        float[] fArrN = n(fArr, fArr2);
        float[] fArrN2 = n(fArr, fArr3);
        return l(k(fArr), m(new float[]{fArrN2[0] / fArrN[0], fArrN2[1] / fArrN[1], fArrN2[2] / fArrN[2]}, fArr));
    }

    public static final boolean f(@NotNull WhitePoint whitePoint, @NotNull WhitePoint whitePoint2) {
        if (whitePoint == whitePoint2) {
            return true;
        }
        return Math.abs(whitePoint.getX() - whitePoint2.getX()) < 0.001f && Math.abs(whitePoint.getY() - whitePoint2.getY()) < 0.001f;
    }

    public static final boolean g(@NotNull float[] fArr, @NotNull float[] fArr2) {
        if (fArr == fArr2) {
            return true;
        }
        int length = fArr.length;
        for (int i6 = 0; i6 < length; i6++) {
            if (Float.compare(fArr[i6], fArr2[i6]) != 0 && Math.abs(fArr[i6] - fArr2[i6]) > 0.001f) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public static final l h(@NotNull c cVar, @NotNull c cVar2, int i6) {
        int iD = cVar.getId();
        int iD2 = cVar2.getId();
        if ((iD | iD2) < 0) {
            return j(cVar, cVar2, i6);
        }
        androidx.collection.j0<l> j0VarA = m.a();
        int i7 = iD | (iD2 << 6) | (i6 << 12);
        l lVarB = j0VarA.b(i7);
        if (lVarB == null) {
            lVarB = j(cVar, cVar2, i6);
            j0VarA.r(i7, lVarB);
        }
        return lVarB;
    }

    public static /* synthetic */ l i(c cVar, c cVar2, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            cVar2 = k.f16050a.G();
        }
        if ((i7 & 2) != 0) {
            i6 = r.INSTANCE.b();
        }
        return h(cVar, cVar2, i6);
    }

    private static final l j(c cVar, c cVar2, int i6) {
        if (cVar == cVar2) {
            return l.INSTANCE.c(cVar);
        }
        long jG = cVar.getModel();
        b.Companion companion = b.INSTANCE;
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (!b.e(jG, companion.b()) || !b.e(cVar2.getModel(), companion.b())) {
            return new l(cVar, cVar2, i6, defaultConstructorMarker);
        }
        Intrinsics.checkNotNull(cVar, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
        Intrinsics.checkNotNull(cVar2, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
        return new l.b((f0) cVar, (f0) cVar2, i6, defaultConstructorMarker);
    }

    @NotNull
    public static final float[] k(@NotNull float[] fArr) {
        float f6 = fArr[0];
        float f7 = fArr[3];
        float f8 = fArr[6];
        float f9 = fArr[1];
        float f10 = fArr[4];
        float f11 = fArr[7];
        float f12 = fArr[2];
        float f13 = fArr[5];
        float f14 = fArr[8];
        float f15 = (f10 * f14) - (f11 * f13);
        float f16 = (f11 * f12) - (f9 * f14);
        float f17 = (f9 * f13) - (f10 * f12);
        float f18 = (f6 * f15) + (f7 * f16) + (f8 * f17);
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = f15 / f18;
        fArr2[1] = f16 / f18;
        fArr2[2] = f17 / f18;
        fArr2[3] = ((f8 * f13) - (f7 * f14)) / f18;
        fArr2[4] = ((f14 * f6) - (f8 * f12)) / f18;
        fArr2[5] = ((f12 * f7) - (f13 * f6)) / f18;
        fArr2[6] = ((f7 * f11) - (f8 * f10)) / f18;
        fArr2[7] = ((f8 * f9) - (f11 * f6)) / f18;
        fArr2[8] = ((f6 * f10) - (f7 * f9)) / f18;
        return fArr2;
    }

    @NotNull
    public static final float[] l(@NotNull float[] fArr, @NotNull float[] fArr2) {
        float[] fArr3 = new float[9];
        if (fArr.length < 9 || fArr2.length < 9) {
            return fArr3;
        }
        float f6 = fArr[0] * fArr2[0];
        float f7 = fArr[3];
        float f8 = fArr2[1];
        float f9 = fArr[6];
        float f10 = fArr2[2];
        fArr3[0] = f6 + (f7 * f8) + (f9 * f10);
        float f11 = fArr[1];
        float f12 = fArr2[0];
        float f13 = fArr[4];
        float f14 = fArr[7];
        fArr3[1] = (f11 * f12) + (f8 * f13) + (f14 * f10);
        float f15 = fArr[2] * f12;
        float f16 = fArr[5];
        float f17 = f15 + (fArr2[1] * f16);
        float f18 = fArr[8];
        fArr3[2] = f17 + (f10 * f18);
        float f19 = fArr[0];
        float f20 = fArr2[3] * f19;
        float f21 = fArr2[4];
        float f22 = f20 + (f7 * f21);
        float f23 = fArr2[5];
        fArr3[3] = f22 + (f9 * f23);
        float f24 = fArr[1];
        float f25 = fArr2[3];
        fArr3[4] = (f24 * f25) + (f13 * f21) + (f14 * f23);
        float f26 = fArr[2];
        fArr3[5] = (f25 * f26) + (f16 * fArr2[4]) + (f23 * f18);
        float f27 = f19 * fArr2[6];
        float f28 = fArr[3];
        float f29 = fArr2[7];
        float f30 = f27 + (f28 * f29);
        float f31 = fArr2[8];
        fArr3[6] = f30 + (f9 * f31);
        float f32 = fArr2[6];
        fArr3[7] = (f24 * f32) + (fArr[4] * f29) + (f14 * f31);
        fArr3[8] = (f26 * f32) + (fArr[5] * fArr2[7]) + (f18 * f31);
        return fArr3;
    }

    @NotNull
    public static final float[] m(@NotNull float[] fArr, @NotNull float[] fArr2) {
        float f6 = fArr[0];
        float f7 = fArr2[0] * f6;
        float f8 = fArr[1];
        float f9 = fArr2[1] * f8;
        float f10 = fArr[2];
        return new float[]{f7, f9, fArr2[2] * f10, fArr2[3] * f6, fArr2[4] * f8, fArr2[5] * f10, f6 * fArr2[6], f8 * fArr2[7], f10 * fArr2[8]};
    }

    @NotNull
    public static final float[] n(@NotNull float[] fArr, @NotNull float[] fArr2) {
        if (fArr.length < 9 || fArr2.length < 3) {
            return fArr2;
        }
        float f6 = fArr2[0];
        float f7 = fArr2[1];
        float f8 = fArr2[2];
        fArr2[0] = (fArr[0] * f6) + (fArr[3] * f7) + (fArr[6] * f8);
        fArr2[1] = (fArr[1] * f6) + (fArr[4] * f7) + (fArr[7] * f8);
        fArr2[2] = (fArr[2] * f6) + (fArr[5] * f7) + (fArr[8] * f8);
        return fArr2;
    }

    public static final double o(double d6, double d7, double d8, double d9, double d10, double d11) {
        return d6 >= d10 * d9 ? (Math.pow(d6, 1.0d / d11) - d8) / d7 : d6 / d9;
    }

    public static final double p(double d6, double d7, double d8, double d9, double d10, double d11, double d12, double d13) {
        return d6 >= d10 * d9 ? (Math.pow(d6 - d11, 1.0d / d13) - d8) / d7 : (d6 - d12) / d9;
    }

    public static final double q(double d6, double d7, double d8, double d9, double d10, double d11) {
        return d6 >= d10 ? Math.pow((d7 * d6) + d8, d11) : d9 * d6;
    }

    public static final double r(double d6, double d7, double d8, double d9, double d10, double d11, double d12, double d13) {
        return d6 >= d10 ? Math.pow((d7 * d6) + d8, d13) + d11 : (d9 * d6) + d12;
    }
}
