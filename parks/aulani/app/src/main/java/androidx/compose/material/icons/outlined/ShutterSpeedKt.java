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

/* JADX INFO: compiled from: ShutterSpeed.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_shutterSpeed", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ShutterSpeed", "Landroidx/compose/material/icons/Icons$Outlined;", "getShutterSpeed", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ShutterSpeedKt {
    private static ImageVector _shutterSpeed;

    static {
    }

    public static final ImageVector getShutterSpeed(Icons.Outlined r19) {
        ImageVector r0 = _shutterSpeed;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.ShutterSpeed", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(15.0f, 1.0f);
        r12.lineTo(9.0f, 1.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(6.0f);
        r12.lineTo(15.0f, 1.0f);
        r12.close();
        r12.moveTo(19.03f, 7.39f);
        r12.lineToRelative(1.42f, -1.42f);
        r12.curveToRelative(-0.43f, -0.51f, -0.9f, -0.99f, -1.41f, -1.41f);
        r12.lineToRelative(-1.42f, 1.42f);
        r12.curveTo(16.07f, 4.74f, 14.12f, 4.0f, 12.0f, 4.0f);
        r12.curveToRelative(-4.97f, 0.0f, -9.0f, 4.03f, -9.0f, 9.0f);
        r12.reflectiveCurveToRelative(4.02f, 9.0f, 9.0f, 9.0f);
        r12.reflectiveCurveToRelative(9.0f, -4.03f, 9.0f, -9.0f);
        r12.curveToRelative(0.0f, -2.12f, -0.74f, -4.07f, -1.97f, -5.61f);
        r12.close();
        r12.moveTo(12.0f, 20.0f);
        r12.curveToRelative(-3.87f, 0.0f, -7.0f, -3.13f, -7.0f, -7.0f);
        r12.reflectiveCurveToRelative(3.13f, -7.0f, 7.0f, -7.0f);
        r12.reflectiveCurveToRelative(7.0f, 3.13f, 7.0f, 7.0f);
        r12.reflectiveCurveToRelative(-3.13f, 7.0f, -7.0f, 7.0f);
        r12.close();
        r12.moveTo(11.68f, 15.0f);
        r12.lineTo(6.35f, 15.0f);
        r12.curveToRelative(0.57f, 1.62f, 1.82f, 2.92f, 3.41f, 3.56f);
        r12.lineToRelative(-0.11f, -0.06f);
        r12.lineToRelative(2.03f, -3.5f);
        r12.close();
        r12.moveTo(17.65f, 11.0f);
        r12.curveToRelative(-0.57f, -1.6f, -1.78f, -2.89f, -3.34f, -3.54f);
        r12.lineTo(12.26f, 11.0f);
        r12.horizontalLineToRelative(5.39f);
        r12.close();
        r12.moveTo(10.61f, 18.83f);
        r12.curveToRelative(0.45f, 0.11f, 0.91f, 0.17f, 1.39f, 0.17f);
        r12.curveToRelative(1.34f, 0.0f, 2.57f, -0.45f, 3.57f, -1.19f);
        r12.lineToRelative(-2.11f, -3.9f);
        r12.lineToRelative(-2.85f, 4.92f);
        r12.close();
        r12.moveTo(7.55f, 8.99f);
        r12.curveTo(6.59f, 10.05f, 6.0f, 11.46f, 6.0f, 13.0f);
        r12.curveToRelative(0.0f, 0.34f, 0.04f, 0.67f, 0.09f, 1.0f);
        r12.horizontalLineToRelative(4.72f);
        r12.lineTo(7.55f, 8.99f);
        r12.close();
        r12.moveTo(16.34f, 17.13f);
        r12.curveTo(17.37f, 16.06f, 18.0f, 14.6f, 18.0f, 13.0f);
        r12.curveToRelative(0.0f, -0.34f, -0.04f, -0.67f, -0.09f, -1.0f);
        r12.horizontalLineToRelative(-4.34f);
        r12.lineToRelative(2.77f, 5.13f);
        r12.close();
        r12.moveTo(13.33f, 7.15f);
        r12.curveTo(12.9f, 7.06f, 12.46f, 7.0f, 12.0f, 7.0f);
        r12.curveToRelative(-1.4f, 0.0f, -2.69f, 0.49f, -3.71f, 1.29f);
        r12.lineToRelative(2.32f, 3.56f);
        r12.lineToRelative(2.72f, -4.7f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _shutterSpeed = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
