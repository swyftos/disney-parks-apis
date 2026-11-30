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

/* JADX INFO: compiled from: WindPower.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_windPower", "Landroidx/compose/ui/graphics/vector/ImageVector;", "WindPower", "Landroidx/compose/material/icons/Icons$Outlined;", "getWindPower", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class WindPowerKt {
    private static ImageVector _windPower;

    static {
    }

    public static final ImageVector getWindPower(Icons.Outlined r19) {
        ImageVector r0 = _windPower;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.WindPower", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(4.0f, 3.0f);
        r2.horizontalLineToRelative(6.0f);
        r2.verticalLineToRelative(2.0f);
        r2.horizontalLineToRelative(-6.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r7 = new PathBuilder();
        r7.moveTo(1.0f, 7.0f);
        r7.horizontalLineToRelative(5.0f);
        r7.verticalLineToRelative(2.0f);
        r7.horizontalLineToRelative(-5.0f);
        r7.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r7.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r8 = VectorKt.getDefaultFillType();
        Brush r9 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r14 = StrokeCap.Companion.getButt-KaPHkGw();
        int r15 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r16 = new PathBuilder();
        r16.moveTo(3.0f, 19.0f);
        r16.horizontalLineToRelative(5.0f);
        r16.verticalLineToRelative(2.0f);
        r16.horizontalLineToRelative(-5.0f);
        r16.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r16.getNodes(), r8, "", r9, 1.0f, null, 1.0f, 1.0f, r14, r15, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r17 = VectorKt.getDefaultFillType();
        Brush r18 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(22.21f, 18.61f);
        r112.lineToRelative(-2.28f, -4.1f);
        r112.curveToRelative(-0.27f, -0.48f, -0.73f, -0.83f, -1.26f, -0.97f);
        r112.lineToRelative(-2.69f, -0.67f);
        r112.curveToRelative(-0.02f, -0.47f, -0.14f, -0.92f, -0.37f, -1.33f);
        r112.lineToRelative(3.96f, -6.59f);
        r112.curveToRelative(0.65f, -1.08f, 0.3f, -2.48f, -0.78f, -3.13f);
        r112.curveToRelative(-0.36f, -0.22f, -0.77f, -0.32f, -1.17f, -0.32f);
        r112.curveToRelative(-0.56f, 0.0f, -1.12f, 0.21f, -1.56f, 0.62f);
        r112.lineToRelative(-3.43f, 3.21f);
        r112.curveTo(12.23f, 5.7f, 12.0f, 6.23f, 12.0f, 6.78f);
        r112.verticalLineToRelative(3.4f);
        r112.curveToRelative(-0.47f, 0.17f, -0.89f, 0.45f, -1.23f, 0.82f);
        r112.horizontalLineTo(3.28f);
        r112.curveTo(2.02f, 11.0f, 1.0f, 12.02f, 1.0f, 13.28f);
        r112.curveToRelative(0.0f, 1.02f, 0.67f, 1.91f, 1.65f, 2.19f);
        r112.lineToRelative(4.51f, 1.29f);
        r112.curveToRelative(0.18f, 0.05f, 0.37f, 0.08f, 0.55f, 0.08f);
        r112.curveToRelative(0.36f, 0.0f, 0.72f, -0.1f, 1.03f, -0.29f);
        r112.lineToRelative(2.24f, -1.34f);
        r112.curveToRelative(0.29f, 0.26f, 0.63f, 0.47f, 1.02f, 0.61f);
        r112.verticalLineTo(21.0f);
        r112.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        r112.horizontalLineToRelative(6.0f);
        r112.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r112.verticalLineToRelative(-4.28f);
        r112.lineToRelative(4.61f, 4.61f);
        r112.curveToRelative(0.45f, 0.45f, 1.03f, 0.67f, 1.61f, 0.67f);
        r112.curveToRelative(0.58f, 0.0f, 1.17f, -0.22f, 1.61f, -0.67f);
        r112.horizontalLineToRelative(0.0f);
        r112.curveTo(22.55f, 20.61f, 22.71f, 19.5f, 22.21f, 18.61f);
        r112.close();
        r112.moveTo(7.72f, 14.84f);
        r112.lineTo(3.2f, 13.55f);
        r112.curveTo(3.08f, 13.52f, 3.0f, 13.4f, 3.0f, 13.28f);
        r112.curveTo(3.0f, 13.13f, 3.13f, 13.0f, 3.28f, 13.0f);
        r112.horizontalLineToRelative(6.73f);
        r112.curveToRelative(0.0f, 0.15f, 0.01f, 0.3f, 0.03f, 0.44f);
        r112.lineTo(7.72f, 14.84f);
        r112.close();
        r112.moveTo(13.0f, 14.0f);
        r112.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r112.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r112.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r112.curveTo(14.0f, 13.55f, 13.55f, 14.0f, 13.0f, 14.0f);
        r112.close();
        r112.moveTo(14.0f, 10.14f);
        r112.verticalLineTo(6.78f);
        r112.lineToRelative(3.43f, -3.21f);
        r112.curveToRelative(0.05f, -0.05f, 0.19f, -0.12f, 0.34f, -0.04f);
        r112.curveToRelative(0.13f, 0.08f, 0.18f, 0.25f, 0.1f, 0.38f);
        r112.lineToRelative(-3.74f, 6.24f);
        r112.lineTo(14.0f, 10.14f);
        r112.close();
        r112.moveTo(20.42f, 19.92f);
        r112.curveToRelative(-0.05f, 0.05f, -0.24f, 0.16f, -0.4f, 0.0f);
        r112.lineToRelative(-4.85f, -4.85f);
        r112.curveToRelative(0.08f, -0.09f, 0.16f, -0.18f, 0.24f, -0.28f);
        r112.lineToRelative(2.78f, 0.69f);
        r112.lineToRelative(2.28f, 4.1f);
        r112.curveTo(20.53f, 19.69f, 20.51f, 19.83f, 20.42f, 19.92f);
        r112.close();
        ImageVector r20 = ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r17, "", r18, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _windPower = r20;
        Intrinsics.checkNotNull(r20);
        return r20;
    }
}
