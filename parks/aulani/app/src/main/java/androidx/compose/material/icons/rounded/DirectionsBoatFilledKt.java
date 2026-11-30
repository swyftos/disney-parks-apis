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

/* JADX INFO: compiled from: DirectionsBoatFilled.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_directionsBoatFilled", "Landroidx/compose/ui/graphics/vector/ImageVector;", "DirectionsBoatFilled", "Landroidx/compose/material/icons/Icons$Rounded;", "getDirectionsBoatFilled", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DirectionsBoatFilledKt {
    private static ImageVector _directionsBoatFilled;

    static {
    }

    public static final ImageVector getDirectionsBoatFilled(Icons.Rounded r19) {
        ImageVector r0 = _directionsBoatFilled;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.DirectionsBoatFilled", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.0f, 21.0f);
        r12.curveToRelative(-1.19f, 0.0f, -2.38f, -0.35f, -3.47f, -0.98f);
        r12.curveToRelative(-0.33f, -0.19f, -0.73f, -0.19f, -1.07f, 0.0f);
        r12.curveToRelative(-2.17f, 1.26f, -4.76f, 1.26f, -6.93f, 0.0f);
        r12.curveToRelative(-0.33f, -0.19f, -0.73f, -0.19f, -1.07f, 0.0f);
        r12.curveTo(6.38f, 20.65f, 5.19f, 21.0f, 4.0f, 21.0f);
        r12.horizontalLineTo(3.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.curveToRelative(1.38f, 0.0f, 2.74f, -0.35f, 4.0f, -0.99f);
        r12.curveToRelative(2.52f, 1.29f, 5.48f, 1.29f, 8.0f, 0.0f);
        r12.curveToRelative(1.26f, 0.65f, 2.62f, 0.99f, 4.0f, 0.99f);
        r12.horizontalLineToRelative(1.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineTo(20.0f);
        r12.close();
        r12.moveTo(3.95f, 19.0f);
        r12.horizontalLineTo(4.0f);
        r12.curveToRelative(1.27f, 0.0f, 2.42f, -0.55f, 3.33f, -1.33f);
        r12.curveToRelative(0.39f, -0.34f, 0.95f, -0.34f, 1.34f, 0.0f);
        r12.curveTo(9.58f, 18.45f, 10.73f, 19.0f, 12.0f, 19.0f);
        r12.reflectiveCurveToRelative(2.42f, -0.55f, 3.33f, -1.33f);
        r12.curveToRelative(0.39f, -0.34f, 0.95f, -0.34f, 1.34f, 0.0f);
        r12.curveTo(17.58f, 18.45f, 18.73f, 19.0f, 20.0f, 19.0f);
        r12.horizontalLineToRelative(0.05f);
        r12.lineToRelative(1.9f, -6.68f);
        r12.curveToRelative(0.11f, -0.37f, 0.04f, -1.06f, -0.66f, -1.28f);
        r12.lineTo(20.0f, 10.62f);
        r12.verticalLineTo(6.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.horizontalLineToRelative(-3.0f);
        r12.verticalLineTo(2.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineToRelative(-4.0f);
        r12.curveTo(9.45f, 1.0f, 9.0f, 1.45f, 9.0f, 2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineTo(6.0f);
        r12.curveTo(4.9f, 4.0f, 4.0f, 4.9f, 4.0f, 6.0f);
        r12.verticalLineToRelative(4.62f);
        r12.lineToRelative(-1.29f, 0.42f);
        r12.curveToRelative(-0.63f, 0.19f, -0.81f, 0.84f, -0.66f, 1.28f);
        r12.lineTo(3.95f, 19.0f);
        r12.close();
        r12.moveTo(6.0f, 6.0f);
        r12.horizontalLineToRelative(12.0f);
        r12.verticalLineToRelative(3.97f);
        r12.lineTo(12.62f, 8.2f);
        r12.curveToRelative(-0.41f, -0.13f, -0.84f, -0.13f, -1.25f, 0.0f);
        r12.lineTo(6.0f, 9.97f);
        r12.verticalLineTo(6.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _directionsBoatFilled = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
