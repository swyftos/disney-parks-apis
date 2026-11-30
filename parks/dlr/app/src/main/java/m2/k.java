package m2;

import androidx.compose.ui.graphics.k1;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0014\n\u0002\b\u0005\u001a!\u0010\u0004\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a_\u0010\r\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\r\u0010\u0013\u001a_\u0010\f\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u001a\"\u001a\u0010\u001f\u001a\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"", "Lm2/h;", "Landroidx/compose/ui/graphics/k1;", "target", "c", "(Ljava/util/List;Landroidx/compose/ui/graphics/k1;)Landroidx/compose/ui/graphics/k1;", "p", "", "x0", "y0", "x1", "y1", "a", "b", "theta", "", "isMoreThanHalf", "isPositiveArc", "", "(Landroidx/compose/ui/graphics/k1;DDDDDDDZZ)V", "cx", "cy", "e1x", "e1y", "start", "sweep", "(Landroidx/compose/ui/graphics/k1;DDDDDDDDD)V", "", "[F", "getEmptyArray", "()[F", "EmptyArray", "ui-graphics_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPathParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathParser.kt\nandroidx/compose/ui/graphics/vector/PathParserKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,546:1\n545#1:552\n35#2,5:547\n*S KotlinDebug\n*F\n+ 1 PathParser.kt\nandroidx/compose/ui/graphics/vector/PathParserKt\n*L\n405#1:552\n207#1:547,5\n*E\n"})
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final float[] f19268a = new float[0];

    private static final void a(k1 k1Var, double d6, double d7, double d8, double d9, double d10, double d11, double d12, double d13, double d14) {
        double d15 = 4;
        int iCeil = (int) Math.ceil(Math.abs((d14 * d15) / 3.141592653589793d));
        double dCos = Math.cos(d12);
        double dSin = Math.sin(d12);
        double dCos2 = Math.cos(d13);
        double dSin2 = Math.sin(d13);
        double d16 = -d8;
        double d17 = d16 * dCos;
        double d18 = d9 * dSin;
        double d19 = (d17 * dSin2) - (d18 * dCos2);
        double d20 = d16 * dSin;
        double d21 = d9 * dCos;
        double d22 = (dSin2 * d20) + (dCos2 * d21);
        double d23 = d14 / ((double) iCeil);
        double d24 = d22;
        double d25 = d19;
        int i6 = 0;
        double d26 = d10;
        double d27 = d11;
        double d28 = d13;
        while (i6 < iCeil) {
            double d29 = d28 + d23;
            double dSin3 = Math.sin(d29);
            double dCos3 = Math.cos(d29);
            int i7 = i6;
            double d30 = (d6 + ((d8 * dCos) * dCos3)) - (d18 * dSin3);
            double d31 = d15;
            double d32 = d7 + (d8 * dSin * dCos3) + (d21 * dSin3);
            double d33 = (d17 * dSin3) - (d18 * dCos3);
            double d34 = (dSin3 * d20) + (dCos3 * d21);
            double d35 = d29 - d28;
            int i8 = iCeil;
            double dTan = Math.tan(d35 / ((double) 2));
            double dSin4 = (Math.sin(d35) * (Math.sqrt(d31 + ((3.0d * dTan) * dTan)) - ((double) 1))) / ((double) 3);
            k1Var.v((float) (d26 + (d25 * dSin4)), (float) (d27 + (d24 * dSin4)), (float) (d30 - (dSin4 * d33)), (float) (d32 - (dSin4 * d34)), (float) d30, (float) d32);
            dSin = dSin;
            d23 = d23;
            d26 = d30;
            d27 = d32;
            i6 = i7 + 1;
            d28 = d29;
            d24 = d34;
            iCeil = i8;
            d25 = d33;
            dCos = dCos;
            d15 = d31;
        }
    }

    private static final void b(k1 k1Var, double d6, double d7, double d8, double d9, double d10, double d11, double d12, boolean z5, boolean z6) {
        double d13;
        double d14;
        double d15 = (d12 / ((double) 180)) * 3.141592653589793d;
        double dCos = Math.cos(d15);
        double dSin = Math.sin(d15);
        double d16 = ((d6 * dCos) + (d7 * dSin)) / d10;
        double d17 = (((-d6) * dSin) + (d7 * dCos)) / d11;
        double d18 = ((d8 * dCos) + (d9 * dSin)) / d10;
        double d19 = (((-d8) * dSin) + (d9 * dCos)) / d11;
        double d20 = d16 - d18;
        double d21 = d17 - d19;
        double d22 = 2;
        double d23 = (d16 + d18) / d22;
        double d24 = (d17 + d19) / d22;
        double d25 = (d20 * d20) + (d21 * d21);
        if (d25 == 0.0d) {
            return;
        }
        double d26 = (1.0d / d25) - 0.25d;
        if (d26 < 0.0d) {
            double dSqrt = (float) (Math.sqrt(d25) / 1.99999d);
            b(k1Var, d6, d7, d8, d9, d10 * dSqrt, d11 * dSqrt, d12, z5, z6);
            return;
        }
        double dSqrt2 = Math.sqrt(d26);
        double d27 = d20 * dSqrt2;
        double d28 = dSqrt2 * d21;
        if (z5 == z6) {
            d13 = d23 - d28;
            d14 = d24 + d27;
        } else {
            d13 = d23 + d28;
            d14 = d24 - d27;
        }
        double dAtan2 = Math.atan2(d17 - d14, d16 - d13);
        double dAtan3 = Math.atan2(d19 - d14, d18 - d13) - dAtan2;
        if (z6 != (dAtan3 >= 0.0d)) {
            dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
        }
        double d29 = d13 * d10;
        double d30 = d14 * d11;
        a(k1Var, (d29 * dCos) - (d30 * dSin), (d29 * dSin) + (d30 * dCos), d10, d11, d6, d7, d15, dAtan2, dAtan3);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final k1 c(@NotNull List<? extends h> list, @NotNull k1 k1Var) throws NoWhenBranchMatchedException {
        float f6;
        float f7;
        float x5;
        float x6;
        float y5;
        float dy2;
        float f8;
        float f9;
        float dx1;
        float dy1;
        float dy3;
        List<? extends h> list2 = list;
        k1 k1Var2 = k1Var;
        int iK = k1Var2.k();
        k1Var2.f();
        k1Var2.q(iK);
        h hVar = list2.isEmpty() ? h.b.f19215c : list2.get(0);
        int size = list2.size();
        float f10 = 0.0f;
        int i6 = 0;
        float arcStartX = 0.0f;
        float arcStartY = 0.0f;
        float x7 = 0.0f;
        float y6 = 0.0f;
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
                x7 = arcStartX;
                arcStartY = f12;
            } else {
                if (hVar2 instanceof h.RelativeMoveTo) {
                    h.RelativeMoveTo relativeMoveTo = (h.RelativeMoveTo) hVar2;
                    x7 += relativeMoveTo.getDx();
                    y6 += relativeMoveTo.getDy();
                    k1Var2.b(relativeMoveTo.getDx(), relativeMoveTo.getDy());
                    f11 = x7;
                    f12 = y6;
                } else if (hVar2 instanceof h.MoveTo) {
                    h.MoveTo moveTo = (h.MoveTo) hVar2;
                    float x8 = moveTo.getX();
                    float y7 = moveTo.getY();
                    k1Var2.m(moveTo.getX(), moveTo.getY());
                    x7 = x8;
                    f11 = x7;
                    y6 = y7;
                    f12 = y6;
                } else {
                    if (hVar2 instanceof h.RelativeLineTo) {
                        h.RelativeLineTo relativeLineTo = (h.RelativeLineTo) hVar2;
                        k1Var2.x(relativeLineTo.getDx(), relativeLineTo.getDy());
                        x7 += relativeLineTo.getDx();
                        dy2 = relativeLineTo.getDy();
                    } else {
                        if (hVar2 instanceof h.LineTo) {
                            h.LineTo lineTo = (h.LineTo) hVar2;
                            k1Var2.o(lineTo.getX(), lineTo.getY());
                            x6 = lineTo.getX();
                            y5 = lineTo.getY();
                        } else if (hVar2 instanceof h.RelativeHorizontalTo) {
                            h.RelativeHorizontalTo relativeHorizontalTo = (h.RelativeHorizontalTo) hVar2;
                            k1Var2.x(relativeHorizontalTo.getDx(), f10);
                            x7 += relativeHorizontalTo.getDx();
                        } else if (hVar2 instanceof h.HorizontalTo) {
                            h.HorizontalTo horizontalTo = (h.HorizontalTo) hVar2;
                            k1Var2.o(horizontalTo.getX(), y6);
                            x7 = horizontalTo.getX();
                        } else if (hVar2 instanceof h.RelativeVerticalTo) {
                            h.RelativeVerticalTo relativeVerticalTo = (h.RelativeVerticalTo) hVar2;
                            k1Var2.x(f10, relativeVerticalTo.getDy());
                            dy2 = relativeVerticalTo.getDy();
                        } else if (hVar2 instanceof h.VerticalTo) {
                            h.VerticalTo verticalTo = (h.VerticalTo) hVar2;
                            k1Var2.o(x7, verticalTo.getY());
                            y6 = verticalTo.getY();
                        } else {
                            if (hVar2 instanceof h.RelativeCurveTo) {
                                h.RelativeCurveTo relativeCurveTo = (h.RelativeCurveTo) hVar2;
                                k1Var2.c(relativeCurveTo.getDx1(), relativeCurveTo.getDy1(), relativeCurveTo.getDx2(), relativeCurveTo.getDy2(), relativeCurveTo.getDx3(), relativeCurveTo.getDy3());
                                dx1 = relativeCurveTo.getDx2() + x7;
                                dy1 = relativeCurveTo.getDy2() + y6;
                                x7 += relativeCurveTo.getDx3();
                                dy3 = relativeCurveTo.getDy3();
                            } else {
                                if (hVar2 instanceof h.CurveTo) {
                                    h.CurveTo curveTo = (h.CurveTo) hVar2;
                                    k1Var.v(curveTo.getX1(), curveTo.getY1(), curveTo.getX2(), curveTo.getY2(), curveTo.getX3(), curveTo.getY3());
                                    float x9 = curveTo.getX2();
                                    float y8 = curveTo.getY2();
                                    float x10 = curveTo.getX3();
                                    float y9 = curveTo.getY3();
                                    x7 = x10;
                                    y6 = y9;
                                    size = size;
                                    f10 = f10;
                                    i6 = i6;
                                    hVar2 = hVar2;
                                    arcStartX = x9;
                                    arcStartY = y8;
                                } else if (hVar2 instanceof h.RelativeReflectiveCurveTo) {
                                    if (hVar.getIsCurve()) {
                                        float f13 = x7 - arcStartX;
                                        f9 = y6 - arcStartY;
                                        f8 = f13;
                                    } else {
                                        f8 = f10;
                                        f9 = f8;
                                    }
                                    h.RelativeReflectiveCurveTo relativeReflectiveCurveTo = (h.RelativeReflectiveCurveTo) hVar2;
                                    k1Var.c(f8, f9, relativeReflectiveCurveTo.getDx1(), relativeReflectiveCurveTo.getDy1(), relativeReflectiveCurveTo.getDx2(), relativeReflectiveCurveTo.getDy2());
                                    dx1 = relativeReflectiveCurveTo.getDx1() + x7;
                                    dy1 = relativeReflectiveCurveTo.getDy1() + y6;
                                    x7 += relativeReflectiveCurveTo.getDx2();
                                    dy3 = relativeReflectiveCurveTo.getDy2();
                                } else {
                                    if (hVar2 instanceof h.ReflectiveCurveTo) {
                                        if (hVar.getIsCurve()) {
                                            float f14 = 2;
                                            x7 = (x7 * f14) - arcStartX;
                                            y6 = (f14 * y6) - arcStartY;
                                        }
                                        h.ReflectiveCurveTo reflectiveCurveTo = (h.ReflectiveCurveTo) hVar2;
                                        k1Var.v(x7, y6, reflectiveCurveTo.getX1(), reflectiveCurveTo.getY1(), reflectiveCurveTo.getX2(), reflectiveCurveTo.getY2());
                                        x5 = reflectiveCurveTo.getX1();
                                        float y10 = reflectiveCurveTo.getY1();
                                        float x11 = reflectiveCurveTo.getX2();
                                        float y11 = reflectiveCurveTo.getY2();
                                        x7 = x11;
                                        y6 = y11;
                                        arcStartY = y10;
                                    } else if (hVar2 instanceof h.RelativeQuadTo) {
                                        h.RelativeQuadTo relativeQuadTo = (h.RelativeQuadTo) hVar2;
                                        k1Var.h(relativeQuadTo.getDx1(), relativeQuadTo.getDy1(), relativeQuadTo.getDx2(), relativeQuadTo.getDy2());
                                        arcStartX = relativeQuadTo.getDx1() + x7;
                                        arcStartY = relativeQuadTo.getDy1() + y6;
                                        x7 += relativeQuadTo.getDx2();
                                        dy2 = relativeQuadTo.getDy2();
                                    } else if (hVar2 instanceof h.QuadTo) {
                                        h.QuadTo quadTo = (h.QuadTo) hVar2;
                                        k1Var.s(quadTo.getX1(), quadTo.getY1(), quadTo.getX2(), quadTo.getY2());
                                        arcStartX = quadTo.getX1();
                                        arcStartY = quadTo.getY1();
                                        x6 = quadTo.getX2();
                                        y5 = quadTo.getY2();
                                    } else if (hVar2 instanceof h.RelativeReflectiveQuadTo) {
                                        if (hVar.getIsQuad()) {
                                            f6 = x7 - arcStartX;
                                            f7 = y6 - arcStartY;
                                        } else {
                                            f6 = f10;
                                            f7 = f6;
                                        }
                                        h.RelativeReflectiveQuadTo relativeReflectiveQuadTo = (h.RelativeReflectiveQuadTo) hVar2;
                                        k1Var.h(f6, f7, relativeReflectiveQuadTo.getDx(), relativeReflectiveQuadTo.getDy());
                                        x5 = f6 + x7;
                                        float f15 = f7 + y6;
                                        x7 += relativeReflectiveQuadTo.getDx();
                                        y6 += relativeReflectiveQuadTo.getDy();
                                        arcStartY = f15;
                                    } else if (hVar2 instanceof h.ReflectiveQuadTo) {
                                        if (hVar.getIsQuad()) {
                                            float f16 = 2;
                                            x7 = (x7 * f16) - arcStartX;
                                            y6 = (f16 * y6) - arcStartY;
                                        }
                                        h.ReflectiveQuadTo reflectiveQuadTo = (h.ReflectiveQuadTo) hVar2;
                                        k1Var.s(x7, y6, reflectiveQuadTo.getX(), reflectiveQuadTo.getY());
                                        float f17 = x7;
                                        x7 = reflectiveQuadTo.getX();
                                        arcStartX = f17;
                                        size = size;
                                        f10 = f10;
                                        i6 = i6;
                                        arcStartY = y6;
                                        hVar2 = hVar2;
                                        y6 = reflectiveQuadTo.getY();
                                    } else if (hVar2 instanceof h.RelativeArcTo) {
                                        h.RelativeArcTo relativeArcTo = (h.RelativeArcTo) hVar2;
                                        float arcStartDx = relativeArcTo.getArcStartDx() + x7;
                                        float arcStartDy = relativeArcTo.getArcStartDy() + y6;
                                        f10 = f10;
                                        hVar2 = hVar2;
                                        size = size;
                                        b(k1Var, x7, y6, arcStartDx, arcStartDy, relativeArcTo.getHorizontalEllipseRadius(), relativeArcTo.getVerticalEllipseRadius(), relativeArcTo.getTheta(), relativeArcTo.getIsMoreThanHalf(), relativeArcTo.getIsPositiveArc());
                                        arcStartX = arcStartDx;
                                        x7 = arcStartX;
                                        arcStartY = arcStartDy;
                                    } else {
                                        size = size;
                                        f10 = f10;
                                        hVar2 = hVar2;
                                        if (!(hVar2 instanceof h.ArcTo)) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        h.ArcTo arcTo = (h.ArcTo) hVar2;
                                        b(k1Var, x7, y6, arcTo.getArcStartX(), arcTo.getArcStartY(), arcTo.getHorizontalEllipseRadius(), arcTo.getVerticalEllipseRadius(), arcTo.getTheta(), arcTo.getIsMoreThanHalf(), arcTo.getIsPositiveArc());
                                        arcStartX = arcTo.getArcStartX();
                                        x7 = arcStartX;
                                        arcStartY = arcTo.getArcStartY();
                                    }
                                    arcStartX = x5;
                                }
                                i6++;
                                k1Var2 = k1Var;
                                hVar = hVar2;
                                size = size;
                                f10 = f10;
                                list2 = list;
                            }
                            y6 += dy3;
                            arcStartX = dx1;
                            arcStartY = dy1;
                        }
                        y6 = y5;
                        x7 = x6;
                    }
                    y6 += dy2;
                }
                hVar2 = hVar2;
                i6++;
                k1Var2 = k1Var;
                hVar = hVar2;
                size = size;
                f10 = f10;
                list2 = list;
            }
            y6 = arcStartY;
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
