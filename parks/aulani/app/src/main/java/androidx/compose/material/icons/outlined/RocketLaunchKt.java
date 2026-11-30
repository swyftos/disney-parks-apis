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

/* JADX INFO: compiled from: RocketLaunch.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_rocketLaunch", "Landroidx/compose/ui/graphics/vector/ImageVector;", "RocketLaunch", "Landroidx/compose/material/icons/Icons$Outlined;", "getRocketLaunch", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RocketLaunchKt {
    private static ImageVector _rocketLaunch;

    static {
    }

    public static final ImageVector getRocketLaunch(Icons.Outlined r19) {
        ImageVector r0 = _rocketLaunch;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.RocketLaunch", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(6.0f, 15.0f);
        r12.curveToRelative(-0.83f, 0.0f, -1.58f, 0.34f, -2.12f, 0.88f);
        r12.curveTo(2.7f, 17.06f, 2.0f, 22.0f, 2.0f, 22.0f);
        r12.reflectiveCurveToRelative(4.94f, -0.7f, 6.12f, -1.88f);
        r12.curveTo(8.66f, 19.58f, 9.0f, 18.83f, 9.0f, 18.0f);
        r12.curveTo(9.0f, 16.34f, 7.66f, 15.0f, 6.0f, 15.0f);
        r12.close();
        r12.moveTo(6.71f, 18.71f);
        r12.curveToRelative(-0.28f, 0.28f, -2.17f, 0.76f, -2.17f, 0.76f);
        r12.reflectiveCurveToRelative(0.47f, -1.88f, 0.76f, -2.17f);
        r12.curveTo(5.47f, 17.11f, 5.72f, 17.0f, 6.0f, 17.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r12.curveTo(7.0f, 18.28f, 6.89f, 18.53f, 6.71f, 18.71f);
        r12.close();
        r12.moveTo(17.42f, 13.65f);
        r12.lineTo(17.42f, 13.65f);
        r12.curveToRelative(6.36f, -6.36f, 4.24f, -11.31f, 4.24f, -11.31f);
        r12.reflectiveCurveToRelative(-4.95f, -2.12f, -11.31f, 4.24f);
        r12.lineToRelative(-2.49f, -0.5f);
        r12.curveTo(7.21f, 5.95f, 6.53f, 6.16f, 6.05f, 6.63f);
        r12.lineTo(2.0f, 10.69f);
        r12.lineToRelative(5.0f, 2.14f);
        r12.lineTo(11.17f, 17.0f);
        r12.lineToRelative(2.14f, 5.0f);
        r12.lineToRelative(4.05f, -4.05f);
        r12.curveToRelative(0.47f, -0.47f, 0.68f, -1.15f, 0.55f, -1.81f);
        r12.lineTo(17.42f, 13.65f);
        r12.close();
        r12.moveTo(7.41f, 10.83f);
        r12.lineTo(5.5f, 10.01f);
        r12.lineToRelative(1.97f, -1.97f);
        r12.lineToRelative(1.44f, 0.29f);
        r12.curveTo(8.34f, 9.16f, 7.83f, 10.03f, 7.41f, 10.83f);
        r12.close();
        r12.moveTo(13.99f, 18.5f);
        r12.lineToRelative(-0.82f, -1.91f);
        r12.curveToRelative(0.8f, -0.42f, 1.67f, -0.93f, 2.49f, -1.5f);
        r12.lineToRelative(0.29f, 1.44f);
        r12.lineTo(13.99f, 18.5f);
        r12.close();
        r12.moveTo(16.0f, 12.24f);
        r12.curveToRelative(-1.32f, 1.32f, -3.38f, 2.4f, -4.04f, 2.73f);
        r12.lineToRelative(-2.93f, -2.93f);
        r12.curveToRelative(0.32f, -0.65f, 1.4f, -2.71f, 2.73f, -4.04f);
        r12.curveToRelative(4.68f, -4.68f, 8.23f, -3.99f, 8.23f, -3.99f);
        r12.reflectiveCurveTo(20.68f, 7.56f, 16.0f, 12.24f);
        r12.close();
        r12.moveTo(15.0f, 11.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-0.9f, -2.0f, -2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-2.0f, 0.9f, -2.0f, 2.0f);
        r12.reflectiveCurveTo(13.9f, 11.0f, 15.0f, 11.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _rocketLaunch = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
