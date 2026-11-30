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

/* JADX INFO: compiled from: DirectionsBoat.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_directionsBoat", "Landroidx/compose/ui/graphics/vector/ImageVector;", "DirectionsBoat", "Landroidx/compose/material/icons/Icons$Outlined;", "getDirectionsBoat", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DirectionsBoatKt {
    private static ImageVector _directionsBoat;

    static {
    }

    public static final ImageVector getDirectionsBoat(Icons.Outlined r19) {
        ImageVector r0 = _directionsBoat;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.DirectionsBoat", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(13.0f, 3.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.lineTo(11.0f, 3.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.moveToRelative(-1.0f, 7.11f);
        r12.lineToRelative(5.38f, 1.77f);
        r12.lineToRelative(2.39f, 0.78f);
        r12.lineToRelative(-1.12f, 3.97f);
        r12.curveToRelative(-0.54f, -0.3f, -0.94f, -0.71f, -1.14f, -0.94f);
        r12.lineTo(16.0f, 13.96f);
        r12.lineToRelative(-1.51f, 1.72f);
        r12.curveToRelative(-0.34f, 0.4f, -1.28f, 1.32f, -2.49f, 1.32f);
        r12.reflectiveCurveToRelative(-2.15f, -0.92f, -2.49f, -1.32f);
        r12.lineTo(8.0f, 13.96f);
        r12.lineToRelative(-1.51f, 1.72f);
        r12.curveToRelative(-0.2f, 0.23f, -0.6f, 0.63f, -1.14f, 0.93f);
        r12.lineToRelative(-1.13f, -3.96f);
        r12.lineToRelative(2.4f, -0.79f);
        r12.lineTo(12.0f, 10.11f);
        r12.moveTo(15.0f, 1.0f);
        r12.lineTo(9.0f, 1.0f);
        r12.verticalLineToRelative(3.0f);
        r12.lineTo(6.0f, 4.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        r12.verticalLineToRelative(4.62f);
        r12.lineToRelative(-1.29f, 0.42f);
        r12.curveToRelative(-0.26f, 0.08f, -0.48f, 0.26f, -0.6f, 0.5f);
        r12.reflectiveCurveToRelative(-0.15f, 0.52f, -0.06f, 0.78f);
        r12.lineTo(3.95f, 19.0f);
        r12.lineTo(4.0f, 19.0f);
        r12.curveToRelative(1.6f, 0.0f, 3.02f, -0.88f, 4.0f, -2.0f);
        r12.curveToRelative(0.98f, 1.12f, 2.4f, 2.0f, 4.0f, 2.0f);
        r12.reflectiveCurveToRelative(3.02f, -0.88f, 4.0f, -2.0f);
        r12.curveToRelative(0.98f, 1.12f, 2.4f, 2.0f, 4.0f, 2.0f);
        r12.horizontalLineToRelative(0.05f);
        r12.lineToRelative(1.89f, -6.68f);
        r12.curveToRelative(0.08f, -0.26f, 0.06f, -0.54f, -0.06f, -0.78f);
        r12.reflectiveCurveToRelative(-0.34f, -0.42f, -0.6f, -0.5f);
        r12.lineTo(20.0f, 10.62f);
        r12.lineTo(20.0f, 6.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.horizontalLineToRelative(-3.0f);
        r12.lineTo(15.0f, 1.0f);
        r12.close();
        r12.moveTo(6.0f, 9.97f);
        r12.lineTo(6.0f, 6.0f);
        r12.horizontalLineToRelative(12.0f);
        r12.verticalLineToRelative(3.97f);
        r12.lineTo(12.0f, 8.0f);
        r12.lineTo(6.0f, 9.97f);
        r12.close();
        r12.moveTo(16.0f, 19.68f);
        r12.curveToRelative(-1.22f, 0.85f, -2.61f, 1.28f, -4.0f, 1.28f);
        r12.reflectiveCurveToRelative(-2.78f, -0.43f, -4.0f, -1.28f);
        r12.curveTo(6.78f, 20.53f, 5.39f, 21.0f, 4.0f, 21.0f);
        r12.lineTo(2.0f, 21.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.curveToRelative(1.38f, 0.0f, 2.74f, -0.35f, 4.0f, -0.99f);
        r12.curveToRelative(1.26f, 0.64f, 2.63f, 0.97f, 4.0f, 0.97f);
        r12.reflectiveCurveToRelative(2.74f, -0.32f, 4.0f, -0.97f);
        r12.curveToRelative(1.26f, 0.65f, 2.62f, 0.99f, 4.0f, 0.99f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.curveToRelative(-1.39f, 0.0f, -2.78f, -0.47f, -4.0f, -1.32f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _directionsBoat = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
