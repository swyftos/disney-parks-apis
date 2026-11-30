package j2;

import androidx.compose.ui.graphics.k1;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0014\n\u0002\b\u0005\u001a!\u0010\u0004\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a_\u0010\r\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\r\u0010\u0013\u001a_\u0010\f\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u001a\"\u001a\u0010\u001f\u001a\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"", "Lj2/h;", "Landroidx/compose/ui/graphics/k1;", "target", "c", "(Ljava/util/List;Landroidx/compose/ui/graphics/k1;)Landroidx/compose/ui/graphics/k1;", "p", "", "x0", "y0", "x1", "y1", "a", "b", "theta", "", "isMoreThanHalf", "isPositiveArc", "", "(Landroidx/compose/ui/graphics/k1;DDDDDDDZZ)V", "cx", "cy", "e1x", "e1y", "start", "sweep", "(Landroidx/compose/ui/graphics/k1;DDDDDDDDD)V", "", "[F", "getEmptyArray", "()[F", "EmptyArray", "ui-graphics_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPathParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathParser.kt\nandroidx/compose/ui/graphics/vector/PathParserKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,546:1\n545#1:552\n35#2,5:547\n*S KotlinDebug\n*F\n+ 1 PathParser.kt\nandroidx/compose/ui/graphics/vector/PathParserKt\n*L\n405#1:552\n207#1:547,5\n*E\n"})
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float[] f18596a = new float[0];

    private static final void a(k1 k1Var, double d7, double d8, double d9, double d10, double d11, double d12, double d13, double d14, double d15) {
        double d16 = 4;
        int iCeil = (int) Math.ceil(Math.abs((d15 * d16) / 3.141592653589793d));
        double dCos = Math.cos(d13);
        double dSin = Math.sin(d13);
        double dCos2 = Math.cos(d14);
        double dSin2 = Math.sin(d14);
        double d17 = -d9;
        double d18 = d17 * dCos;
        double d19 = d10 * dSin;
        double d20 = (d18 * dSin2) - (d19 * dCos2);
        double d21 = d17 * dSin;
        double d22 = d10 * dCos;
        double d23 = (dSin2 * d21) + (dCos2 * d22);
        double d24 = d15 / ((double) iCeil);
        double d25 = d23;
        double d26 = d20;
        int i6 = 0;
        double d27 = d11;
        double d28 = d12;
        double d29 = d14;
        while (i6 < iCeil) {
            double d30 = d29 + d24;
            double dSin3 = Math.sin(d30);
            double dCos3 = Math.cos(d30);
            int i7 = i6;
            double d31 = (d7 + ((d9 * dCos) * dCos3)) - (d19 * dSin3);
            double d32 = d16;
            double d33 = d8 + (d9 * dSin * dCos3) + (d22 * dSin3);
            double d34 = (d18 * dSin3) - (d19 * dCos3);
            double d35 = (dSin3 * d21) + (dCos3 * d22);
            double d36 = d30 - d29;
            int i8 = iCeil;
            double dTan = Math.tan(d36 / ((double) 2));
            double dSin4 = (Math.sin(d36) * (Math.sqrt(d32 + ((3.0d * dTan) * dTan)) - ((double) 1))) / ((double) 3);
            k1Var.u((float) (d27 + (d26 * dSin4)), (float) (d28 + (d25 * dSin4)), (float) (d31 - (dSin4 * d34)), (float) (d33 - (dSin4 * d35)), (float) d31, (float) d33);
            dSin = dSin;
            d24 = d24;
            d27 = d31;
            d28 = d33;
            i6 = i7 + 1;
            d29 = d30;
            d25 = d35;
            iCeil = i8;
            d26 = d34;
            dCos = dCos;
            d16 = d32;
        }
    }

    private static final void b(k1 k1Var, double d7, double d8, double d9, double d10, double d11, double d12, double d13, boolean z6, boolean z7) {
        double d14;
        double d15;
        double d16 = (d13 / ((double) 180)) * 3.141592653589793d;
        double dCos = Math.cos(d16);
        double dSin = Math.sin(d16);
        double d17 = ((d7 * dCos) + (d8 * dSin)) / d11;
        double d18 = (((-d7) * dSin) + (d8 * dCos)) / d12;
        double d19 = ((d9 * dCos) + (d10 * dSin)) / d11;
        double d20 = (((-d9) * dSin) + (d10 * dCos)) / d12;
        double d21 = d17 - d19;
        double d22 = d18 - d20;
        double d23 = 2;
        double d24 = (d17 + d19) / d23;
        double d25 = (d18 + d20) / d23;
        double d26 = (d21 * d21) + (d22 * d22);
        if (d26 == 0.0d) {
            return;
        }
        double d27 = (1.0d / d26) - 0.25d;
        if (d27 < 0.0d) {
            double dSqrt = (float) (Math.sqrt(d26) / 1.99999d);
            b(k1Var, d7, d8, d9, d10, d11 * dSqrt, d12 * dSqrt, d13, z6, z7);
            return;
        }
        double dSqrt2 = Math.sqrt(d27);
        double d28 = d21 * dSqrt2;
        double d29 = dSqrt2 * d22;
        if (z6 == z7) {
            d14 = d24 - d29;
            d15 = d25 + d28;
        } else {
            d14 = d24 + d29;
            d15 = d25 - d28;
        }
        double dAtan2 = Math.atan2(d18 - d15, d17 - d14);
        double dAtan3 = Math.atan2(d20 - d15, d19 - d14) - dAtan2;
        if (z7 != (dAtan3 >= 0.0d)) {
            dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
        }
        double d30 = d14 * d11;
        double d31 = d15 * d12;
        a(k1Var, (d30 * dCos) - (d31 * dSin), (d30 * dSin) + (d31 * dCos), d11, d12, d7, d8, d16, dAtan2, dAtan3);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final k1 c(List<? extends h> list, k1 k1Var) throws NoWhenBranchMatchedException {
        float f6;
        float f7;
        float x6;
        float x7;
        float y6;
        float dy2;
        float f8;
        float f9;
        float dx1;
        float dy1;
        float dy3;
        List<? extends h> list2 = list;
        k1 k1Var2 = k1Var;
        int iJ = k1Var2.j();
        k1Var2.f();
        k1Var2.p(iJ);
        h hVar = list2.isEmpty() ? h.b.f18543c : list2.get(0);
        int size = list2.size();
        float f10 = 0.0f;
        int i6 = 0;
        float arcStartX = 0.0f;
        float arcStartY = 0.0f;
        float x8 = 0.0f;
        float y7 = 0.0f;
        float f11 = 0.0f;
        float f12 = 0.0f;
        while (i6 < size) {
            h hVar2 = list2.get(i6);
            if (hVar2 instanceof h.b) {
                k1Var2.close();
                size = size;
                f10 = f10;
                hVar2 = hVar2;
                arcStartX = f11;
                x8 = arcStartX;
                arcStartY = f12;
            } else {
                if (hVar2 instanceof h.RelativeMoveTo) {
                    h.RelativeMoveTo relativeMoveTo = (h.RelativeMoveTo) hVar2;
                    x8 += relativeMoveTo.getDx();
                    y7 += relativeMoveTo.getDy();
                    k1Var2.b(relativeMoveTo.getDx(), relativeMoveTo.getDy());
                    f11 = x8;
                    f12 = y7;
                } else if (hVar2 instanceof h.MoveTo) {
                    h.MoveTo moveTo = (h.MoveTo) hVar2;
                    float x9 = moveTo.getX();
                    float y8 = moveTo.getY();
                    k1Var2.l(moveTo.getX(), moveTo.getY());
                    x8 = x9;
                    f11 = x8;
                    y7 = y8;
                    f12 = y7;
                } else {
                    if (hVar2 instanceof h.RelativeLineTo) {
                        h.RelativeLineTo relativeLineTo = (h.RelativeLineTo) hVar2;
                        k1Var2.w(relativeLineTo.getDx(), relativeLineTo.getDy());
                        x8 += relativeLineTo.getDx();
                        dy2 = relativeLineTo.getDy();
                    } else {
                        if (hVar2 instanceof h.LineTo) {
                            h.LineTo lineTo = (h.LineTo) hVar2;
                            k1Var2.n(lineTo.getX(), lineTo.getY());
                            x7 = lineTo.getX();
                            y6 = lineTo.getY();
                        } else if (hVar2 instanceof h.RelativeHorizontalTo) {
                            h.RelativeHorizontalTo relativeHorizontalTo = (h.RelativeHorizontalTo) hVar2;
                            k1Var2.w(relativeHorizontalTo.getDx(), f10);
                            x8 += relativeHorizontalTo.getDx();
                        } else if (hVar2 instanceof h.HorizontalTo) {
                            h.HorizontalTo horizontalTo = (h.HorizontalTo) hVar2;
                            k1Var2.n(horizontalTo.getX(), y7);
                            x8 = horizontalTo.getX();
                        } else if (hVar2 instanceof h.RelativeVerticalTo) {
                            h.RelativeVerticalTo relativeVerticalTo = (h.RelativeVerticalTo) hVar2;
                            k1Var2.w(f10, relativeVerticalTo.getDy());
                            dy2 = relativeVerticalTo.getDy();
                        } else if (hVar2 instanceof h.VerticalTo) {
                            h.VerticalTo verticalTo = (h.VerticalTo) hVar2;
                            k1Var2.n(x8, verticalTo.getY());
                            y7 = verticalTo.getY();
                        } else {
                            if (hVar2 instanceof h.RelativeCurveTo) {
                                h.RelativeCurveTo relativeCurveTo = (h.RelativeCurveTo) hVar2;
                                k1Var2.c(relativeCurveTo.getDx1(), relativeCurveTo.getDy1(), relativeCurveTo.getDx2(), relativeCurveTo.getDy2(), relativeCurveTo.getDx3(), relativeCurveTo.getDy3());
                                dx1 = relativeCurveTo.getDx2() + x8;
                                dy1 = relativeCurveTo.getDy2() + y7;
                                x8 += relativeCurveTo.getDx3();
                                dy3 = relativeCurveTo.getDy3();
                            } else {
                                if (hVar2 instanceof h.CurveTo) {
                                    h.CurveTo curveTo = (h.CurveTo) hVar2;
                                    k1Var.u(curveTo.getX1(), curveTo.getY1(), curveTo.getX2(), curveTo.getY2(), curveTo.getX3(), curveTo.getY3());
                                    float x10 = curveTo.getX2();
                                    float y9 = curveTo.getY2();
                                    float x11 = curveTo.getX3();
                                    float y10 = curveTo.getY3();
                                    x8 = x11;
                                    y7 = y10;
                                    size = size;
                                    f10 = f10;
                                    i6 = i6;
                                    hVar2 = hVar2;
                                    arcStartX = x10;
                                    arcStartY = y9;
                                } else if (hVar2 instanceof h.RelativeReflectiveCurveTo) {
                                    if (hVar.getIsCurve()) {
                                        float f13 = x8 - arcStartX;
                                        f9 = y7 - arcStartY;
                                        f8 = f13;
                                    } else {
                                        f8 = f10;
                                        f9 = f8;
                                    }
                                    h.RelativeReflectiveCurveTo relativeReflectiveCurveTo = (h.RelativeReflectiveCurveTo) hVar2;
                                    k1Var.c(f8, f9, relativeReflectiveCurveTo.getDx1(), relativeReflectiveCurveTo.getDy1(), relativeReflectiveCurveTo.getDx2(), relativeReflectiveCurveTo.getDy2());
                                    dx1 = relativeReflectiveCurveTo.getDx1() + x8;
                                    dy1 = relativeReflectiveCurveTo.getDy1() + y7;
                                    x8 += relativeReflectiveCurveTo.getDx2();
                                    dy3 = relativeReflectiveCurveTo.getDy2();
                                } else {
                                    if (hVar2 instanceof h.ReflectiveCurveTo) {
                                        if (hVar.getIsCurve()) {
                                            float f14 = 2;
                                            x8 = (x8 * f14) - arcStartX;
                                            y7 = (f14 * y7) - arcStartY;
                                        }
                                        h.ReflectiveCurveTo reflectiveCurveTo = (h.ReflectiveCurveTo) hVar2;
                                        k1Var.u(x8, y7, reflectiveCurveTo.getX1(), reflectiveCurveTo.getY1(), reflectiveCurveTo.getX2(), reflectiveCurveTo.getY2());
                                        x6 = reflectiveCurveTo.getX1();
                                        float y11 = reflectiveCurveTo.getY1();
                                        float x12 = reflectiveCurveTo.getX2();
                                        float y12 = reflectiveCurveTo.getY2();
                                        x8 = x12;
                                        y7 = y12;
                                        arcStartY = y11;
                                    } else if (hVar2 instanceof h.RelativeQuadTo) {
                                        h.RelativeQuadTo relativeQuadTo = (h.RelativeQuadTo) hVar2;
                                        k1Var.h(relativeQuadTo.getDx1(), relativeQuadTo.getDy1(), relativeQuadTo.getDx2(), relativeQuadTo.getDy2());
                                        arcStartX = relativeQuadTo.getDx1() + x8;
                                        arcStartY = relativeQuadTo.getDy1() + y7;
                                        x8 += relativeQuadTo.getDx2();
                                        dy2 = relativeQuadTo.getDy2();
                                    } else if (hVar2 instanceof h.QuadTo) {
                                        h.QuadTo quadTo = (h.QuadTo) hVar2;
                                        k1Var.q(quadTo.getX1(), quadTo.getY1(), quadTo.getX2(), quadTo.getY2());
                                        arcStartX = quadTo.getX1();
                                        arcStartY = quadTo.getY1();
                                        x7 = quadTo.getX2();
                                        y6 = quadTo.getY2();
                                    } else if (hVar2 instanceof h.RelativeReflectiveQuadTo) {
                                        if (hVar.getIsQuad()) {
                                            f6 = x8 - arcStartX;
                                            f7 = y7 - arcStartY;
                                        } else {
                                            f6 = f10;
                                            f7 = f6;
                                        }
                                        h.RelativeReflectiveQuadTo relativeReflectiveQuadTo = (h.RelativeReflectiveQuadTo) hVar2;
                                        k1Var.h(f6, f7, relativeReflectiveQuadTo.getDx(), relativeReflectiveQuadTo.getDy());
                                        x6 = f6 + x8;
                                        float f15 = f7 + y7;
                                        x8 += relativeReflectiveQuadTo.getDx();
                                        y7 += relativeReflectiveQuadTo.getDy();
                                        arcStartY = f15;
                                    } else if (hVar2 instanceof h.ReflectiveQuadTo) {
                                        if (hVar.getIsQuad()) {
                                            float f16 = 2;
                                            x8 = (x8 * f16) - arcStartX;
                                            y7 = (f16 * y7) - arcStartY;
                                        }
                                        h.ReflectiveQuadTo reflectiveQuadTo = (h.ReflectiveQuadTo) hVar2;
                                        k1Var.q(x8, y7, reflectiveQuadTo.getX(), reflectiveQuadTo.getY());
                                        float f17 = x8;
                                        x8 = reflectiveQuadTo.getX();
                                        arcStartX = f17;
                                        size = size;
                                        f10 = f10;
                                        i6 = i6;
                                        arcStartY = y7;
                                        hVar2 = hVar2;
                                        y7 = reflectiveQuadTo.getY();
                                    } else if (hVar2 instanceof h.RelativeArcTo) {
                                        h.RelativeArcTo relativeArcTo = (h.RelativeArcTo) hVar2;
                                        float arcStartDx = relativeArcTo.getArcStartDx() + x8;
                                        float arcStartDy = relativeArcTo.getArcStartDy() + y7;
                                        f10 = f10;
                                        hVar2 = hVar2;
                                        size = size;
                                        b(k1Var, x8, y7, arcStartDx, arcStartDy, relativeArcTo.getHorizontalEllipseRadius(), relativeArcTo.getVerticalEllipseRadius(), relativeArcTo.getTheta(), relativeArcTo.getIsMoreThanHalf(), relativeArcTo.getIsPositiveArc());
                                        arcStartX = arcStartDx;
                                        x8 = arcStartX;
                                        arcStartY = arcStartDy;
                                    } else {
                                        size = size;
                                        f10 = f10;
                                        hVar2 = hVar2;
                                        if (!(hVar2 instanceof h.ArcTo)) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        h.ArcTo arcTo = (h.ArcTo) hVar2;
                                        b(k1Var, x8, y7, arcTo.getArcStartX(), arcTo.getArcStartY(), arcTo.getHorizontalEllipseRadius(), arcTo.getVerticalEllipseRadius(), arcTo.getTheta(), arcTo.getIsMoreThanHalf(), arcTo.getIsPositiveArc());
                                        arcStartX = arcTo.getArcStartX();
                                        x8 = arcStartX;
                                        arcStartY = arcTo.getArcStartY();
                                    }
                                    arcStartX = x6;
                                }
                                i6++;
                                k1Var2 = k1Var;
                                hVar = hVar2;
                                size = size;
                                f10 = f10;
                                list2 = list;
                            }
                            y7 += dy3;
                            arcStartX = dx1;
                            arcStartY = dy1;
                        }
                        y7 = y6;
                        x8 = x7;
                    }
                    y7 += dy2;
                }
                hVar2 = hVar2;
                i6++;
                k1Var2 = k1Var;
                hVar = hVar2;
                size = size;
                f10 = f10;
                list2 = list;
            }
            y7 = arcStartY;
            i6++;
            k1Var2 = k1Var;
            hVar = hVar2;
            size = size;
            f10 = f10;
            list2 = list;
        }
        return k1Var;
    }
}
