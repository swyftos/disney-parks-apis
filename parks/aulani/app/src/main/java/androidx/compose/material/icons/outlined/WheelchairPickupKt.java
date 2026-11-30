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

/* JADX INFO: compiled from: WheelchairPickup.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_wheelchairPickup", "Landroidx/compose/ui/graphics/vector/ImageVector;", "WheelchairPickup", "Landroidx/compose/material/icons/Icons$Outlined;", "getWheelchairPickup", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class WheelchairPickupKt {
    private static ImageVector _wheelchairPickup;

    static {
    }

    public static final ImageVector getWheelchairPickup(Icons.Outlined r19) {
        ImageVector r0 = _wheelchairPickup;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.WheelchairPickup", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(4.5f, 4.0f);
        r12.curveToRelative(0.0f, -1.11f, 0.89f, -2.0f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(2.0f, 0.89f, 2.0f, 2.0f);
        r12.reflectiveCurveToRelative(-0.89f, 2.0f, -2.0f, 2.0f);
        r12.reflectiveCurveTo(4.5f, 5.11f, 4.5f, 4.0f);
        r12.close();
        r12.moveTo(10.0f, 10.95f);
        r12.verticalLineTo(9.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.horizontalLineTo(5.0f);
        r12.curveTo(3.9f, 7.0f, 3.0f, 7.9f, 3.0f, 9.0f);
        r12.verticalLineToRelative(6.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(7.0f);
        r12.horizontalLineToRelative(3.5f);
        r12.verticalLineToRelative(-0.11f);
        r12.curveToRelative(-1.24f, -1.26f, -2.0f, -2.99f, -2.0f, -4.89f);
        r12.curveTo(6.5f, 14.42f, 7.91f, 12.16f, 10.0f, 10.95f);
        r12.close();
        r12.moveTo(16.5f, 17.0f);
        r12.curveToRelative(0.0f, 1.65f, -1.35f, 3.0f, -3.0f, 3.0f);
        r12.reflectiveCurveToRelative(-3.0f, -1.35f, -3.0f, -3.0f);
        r12.curveToRelative(0.0f, -1.11f, 0.61f, -2.06f, 1.5f, -2.58f);
        r12.verticalLineToRelative(-2.16f);
        r12.curveTo(9.98f, 12.9f, 8.5f, 14.77f, 8.5f, 17.0f);
        r12.curveToRelative(0.0f, 2.76f, 2.24f, 5.0f, 5.0f, 5.0f);
        r12.reflectiveCurveToRelative(5.0f, -2.24f, 5.0f, -5.0f);
        r12.horizontalLineTo(16.5f);
        r12.close();
        r12.moveTo(19.54f, 14.0f);
        r12.horizontalLineTo(15.0f);
        r12.verticalLineTo(8.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(8.0f);
        r12.horizontalLineToRelative(5.46f);
        r12.lineToRelative(2.47f, 3.71f);
        r12.lineToRelative(1.66f, -1.11f);
        r12.lineTo(19.54f, 14.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _wheelchairPickup = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
