package androidx.compose.material.icons.outlined;

import androidx.compose.material.icons.Icons;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathBuilder;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoiseControlOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_noiseControlOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "NoiseControlOff", "Landroidx/compose/material/icons/Icons$Outlined;", "getNoiseControlOff", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class NoiseControlOffKt {
    private static ImageVector _noiseControlOff;

    static {
    }

    public static final ImageVector getNoiseControlOff(Icons.Outlined r20) {
        ImageVector r0 = _noiseControlOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.NoiseControlOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 4.0f);
        r12.curveToRelative(1.44f, 0.0f, 2.79f, 0.38f, 3.95f, 1.05f);
        r12.lineToRelative(1.45f, -1.45f);
        r12.curveTo(15.85f, 2.59f, 13.99f, 2.0f, 12.0f, 2.0f);
        r12.reflectiveCurveTo(8.15f, 2.59f, 6.59f, 3.59f);
        r12.lineToRelative(1.45f, 1.45f);
        r12.curveTo(9.21f, 4.38f, 10.56f, 4.0f, 12.0f, 4.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(20.0f, 12.0f);
        r15.curveToRelative(0.0f, 1.44f, -0.38f, 2.79f, -1.05f, 3.95f);
        r15.lineToRelative(1.45f, 1.45f);
        r15.curveTo(21.41f, 15.85f, 22.0f, 13.99f, 22.0f, 12.0f);
        r15.reflectiveCurveToRelative(-0.59f, -3.85f, -1.59f, -5.41f);
        r15.lineToRelative(-1.45f, 1.45f);
        r15.curveTo(19.62f, 9.21f, 20.0f, 10.56f, 20.0f, 12.0f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(12.0f, 20.0f);
        r18.curveToRelative(-1.44f, 0.0f, -2.79f, -0.38f, -3.95f, -1.05f);
        r18.lineToRelative(-1.45f, 1.45f);
        r18.curveTo(8.15f, 21.41f, 10.01f, 22.0f, 12.0f, 22.0f);
        r18.reflectiveCurveToRelative(3.85f, -0.59f, 5.41f, -1.59f);
        r18.lineToRelative(-1.45f, -1.45f);
        r18.curveTo(14.79f, 19.62f, 13.44f, 20.0f, 12.0f, 20.0f);
        r18.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r19 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(4.0f, 12.0f);
        r112.curveToRelative(0.0f, -1.44f, 0.38f, -2.79f, 1.05f, -3.95f);
        r112.lineTo(3.59f, 6.59f);
        r112.curveTo(2.59f, 8.15f, 2.0f, 10.01f, 2.0f, 12.0f);
        r112.reflectiveCurveToRelative(0.59f, 3.85f, 1.59f, 5.41f);
        r112.lineToRelative(1.45f, -1.45f);
        r112.curveTo(4.38f, 14.79f, 4.0f, 13.44f, 4.0f, 12.0f);
        r112.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r9, "", r19, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r21 = VectorKt.getDefaultFillType();
        Brush r22 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r113 = StrokeCap.Companion.getButt-KaPHkGw();
        int r114 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r115 = new PathBuilder();
        r115.moveTo(11.5f, 6.0f);
        r115.curveTo(9.02f, 6.0f, 7.0f, 8.02f, 7.0f, 10.5f);
        r115.curveToRelative(0.0f, 1.22f, 0.49f, 2.41f, 1.35f, 3.27f);
        r115.lineToRelative(1.36f, 1.36f);
        r115.curveToRelative(0.17f, 0.17f, 0.31f, 0.44f, 0.44f, 0.82f);
        r115.curveTo(10.56f, 17.17f, 11.71f, 18.0f, 13.0f, 18.0f);
        r115.curveToRelative(1.65f, 0.0f, 3.0f, -1.35f, 3.0f, -3.0f);
        r115.horizontalLineToRelative(-2.0f);
        r115.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r115.curveToRelative(-0.43f, 0.0f, -0.81f, -0.27f, -0.95f, -0.68f);
        r115.curveToRelative(-0.15f, -0.44f, -0.4f, -1.08f, -0.93f, -1.61f);
        r115.lineToRelative(-1.36f, -1.36f);
        r115.curveTo(9.28f, 11.87f, 9.0f, 11.19f, 9.0f, 10.5f);
        r115.curveTo(9.0f, 9.12f, 10.12f, 8.0f, 11.5f, 8.0f);
        r115.curveToRelative(1.21f, 0.0f, 2.22f, 0.86f, 2.45f, 2.0f);
        r115.horizontalLineToRelative(2.02f);
        r115.curveTo(15.72f, 7.75f, 13.81f, 6.0f, 11.5f, 6.0f);
        r115.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r115.getNodes(), r21, "", r22, 1.0f, null, 1.0f, 1.0f, r113, r114, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r23 = VectorKt.getDefaultFillType();
        Brush r24 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r116 = StrokeCap.Companion.getButt-KaPHkGw();
        int r117 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r118 = new PathBuilder();
        r118.moveTo(13.5f, 12.5f);
        r118.moveToRelative(-1.5f, 0.0f);
        r118.arcToRelative(1.5f, 1.5f, 0.0f, true, true, 3.0f, 0.0f);
        r118.arcToRelative(1.5f, 1.5f, 0.0f, true, true, -3.0f, 0.0f);
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r118.getNodes(), r23, "", r24, 1.0f, null, 1.0f, 1.0f, r116, r117, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _noiseControlOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
