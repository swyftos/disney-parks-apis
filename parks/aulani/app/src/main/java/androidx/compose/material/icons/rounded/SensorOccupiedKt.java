package androidx.compose.material.icons.rounded;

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

/* JADX INFO: compiled from: SensorOccupied.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_sensorOccupied", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SensorOccupied", "Landroidx/compose/material/icons/Icons$Rounded;", "getSensorOccupied", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SensorOccupiedKt {
    private static ImageVector _sensorOccupied;

    static {
    }

    public static final ImageVector getSensorOccupied(Icons.Rounded r19) {
        ImageVector r0 = _sensorOccupied;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.SensorOccupied", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 11.0f);
        r12.curveToRelative(1.66f, 0.0f, 3.0f, -1.34f, 3.0f, -3.0f);
        r12.reflectiveCurveToRelative(-1.34f, -3.0f, -3.0f, -3.0f);
        r12.reflectiveCurveTo(9.0f, 6.34f, 9.0f, 8.0f);
        r12.reflectiveCurveTo(10.34f, 11.0f, 12.0f, 11.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(12.0f, 12.0f);
        r15.curveToRelative(-1.84f, 0.0f, -3.56f, 0.5f, -5.03f, 1.37f);
        r15.curveTo(6.36f, 13.73f, 6.0f, 14.39f, 6.0f, 15.09f);
        r15.lineTo(6.0f, 16.0f);
        r15.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r15.horizontalLineToRelative(10.0f);
        r15.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r15.lineToRelative(0.0f, -0.91f);
        r15.curveToRelative(0.0f, -0.7f, -0.36f, -1.36f, -0.97f, -1.72f);
        r15.curveTo(15.56f, 12.5f, 13.84f, 12.0f, 12.0f, 12.0f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(22.11f, 7.79f);
        r18.lineTo(22.11f, 7.79f);
        r18.curveToRelative(0.55f, -0.23f, 0.78f, -0.88f, 0.5f, -1.41f);
        r18.curveToRelative(-1.13f, -2.12f, -2.87f, -3.86f, -4.99f, -4.99f);
        r18.curveToRelative(-0.52f, -0.28f, -1.17f, -0.04f, -1.4f, 0.5f);
        r18.verticalLineToRelative(0.0f);
        r18.curveToRelative(-0.19f, 0.47f, -0.01f, 1.02f, 0.43f, 1.25f);
        r18.curveToRelative(1.79f, 0.94f, 3.26f, 2.42f, 4.21f, 4.21f);
        r18.curveTo(21.09f, 7.8f, 21.64f, 7.98f, 22.11f, 7.79f);
        r18.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r20 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(7.79f, 1.89f);
        r112.lineTo(7.79f, 1.89f);
        r112.curveToRelative(-0.23f, -0.55f, -0.88f, -0.78f, -1.4f, -0.5f);
        r112.curveTo(4.27f, 2.52f, 2.52f, 4.26f, 1.4f, 6.38f);
        r112.curveToRelative(-0.28f, 0.52f, -0.05f, 1.18f, 0.5f, 1.41f);
        r112.lineToRelative(0.0f, 0.0f);
        r112.curveToRelative(0.47f, 0.2f, 1.02f, 0.01f, 1.25f, -0.43f);
        r112.curveToRelative(0.94f, -1.79f, 2.42f, -3.26f, 4.21f, -4.21f);
        r112.curveTo(7.8f, 2.91f, 7.98f, 2.36f, 7.79f, 1.89f);
        r112.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r9, "", r20, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r21 = VectorKt.getDefaultFillType();
        Brush r22 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r113 = StrokeCap.Companion.getButt-KaPHkGw();
        int r114 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r115 = new PathBuilder();
        r115.moveTo(1.89f, 16.21f);
        r115.lineTo(1.89f, 16.21f);
        r115.curveToRelative(-0.55f, 0.23f, -0.78f, 0.88f, -0.5f, 1.4f);
        r115.curveToRelative(1.13f, 2.12f, 2.87f, 3.87f, 5.0f, 5.0f);
        r115.curveToRelative(0.52f, 0.28f, 1.17f, 0.04f, 1.4f, -0.5f);
        r115.lineToRelative(0.0f, 0.0f);
        r115.curveToRelative(0.19f, -0.47f, 0.01f, -1.02f, -0.43f, -1.25f);
        r115.curveToRelative(-1.79f, -0.94f, -3.26f, -2.42f, -4.21f, -4.21f);
        r115.curveTo(2.91f, 16.2f, 2.36f, 16.02f, 1.89f, 16.21f);
        r115.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r115.getNodes(), r21, "", r22, 1.0f, null, 1.0f, 1.0f, r113, r114, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r23 = VectorKt.getDefaultFillType();
        Brush r24 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r116 = StrokeCap.Companion.getButt-KaPHkGw();
        int r117 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r118 = new PathBuilder();
        r118.moveTo(16.21f, 22.11f);
        r118.lineTo(16.21f, 22.11f);
        r118.curveToRelative(0.23f, 0.55f, 0.88f, 0.78f, 1.4f, 0.5f);
        r118.curveToRelative(2.12f, -1.13f, 3.87f, -2.87f, 5.0f, -5.0f);
        r118.curveToRelative(0.28f, -0.52f, 0.04f, -1.17f, -0.5f, -1.4f);
        r118.horizontalLineToRelative(0.0f);
        r118.curveToRelative(-0.47f, -0.19f, -1.02f, -0.01f, -1.25f, 0.43f);
        r118.curveToRelative(-0.94f, 1.79f, -2.42f, 3.26f, -4.21f, 4.21f);
        r118.curveTo(16.2f, 21.09f, 16.02f, 21.64f, 16.21f, 22.11f);
        r118.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r118.getNodes(), r23, "", r24, 1.0f, null, 1.0f, 1.0f, r116, r117, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _sensorOccupied = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
