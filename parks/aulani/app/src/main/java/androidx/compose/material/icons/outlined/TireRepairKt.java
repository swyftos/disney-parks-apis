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

/* JADX INFO: compiled from: TireRepair.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_tireRepair", "Landroidx/compose/ui/graphics/vector/ImageVector;", "TireRepair", "Landroidx/compose/material/icons/Icons$Outlined;", "getTireRepair", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TireRepairKt {
    private static ImageVector _tireRepair;

    static {
    }

    public static final ImageVector getTireRepair(Icons.Outlined r19) {
        ImageVector r0 = _tireRepair;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.TireRepair", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(19.0f, 8.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.curveToRelative(0.0f, -0.28f, 0.11f, -0.53f, 0.29f, -0.71f);
        r12.curveToRelative(0.4f, -0.4f, 2.46f, -1.04f, 2.46f, -1.04f);
        r12.reflectiveCurveToRelative(-0.64f, 2.06f, -1.04f, 2.46f);
        r12.curveTo(19.53f, 7.89f, 19.28f, 8.0f, 19.0f, 8.0f);
        r12.close();
        r12.moveTo(20.0f, 13.0f);
        r12.verticalLineToRelative(5.0f);
        r12.curveToRelative(0.0f, 1.65f, -1.35f, 3.0f, -3.0f, 3.0f);
        r12.reflectiveCurveToRelative(-3.0f, -1.35f, -3.0f, -3.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.reflectiveCurveToRelative(-1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(3.0f);
        r12.curveToRelative(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        r12.horizontalLineTo(4.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        r12.verticalLineTo(5.0f);
        r12.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        r12.horizontalLineToRelative(6.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        r12.verticalLineToRelative(8.17f);
        r12.curveToRelative(0.31f, -0.11f, 0.65f, -0.17f, 1.0f, -0.17f);
        r12.curveToRelative(1.65f, 0.0f, 3.0f, 1.35f, 3.0f, 3.0f);
        r12.verticalLineToRelative(2.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.reflectiveCurveToRelative(1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineToRelative(-5.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.lineToRelative(0.0f, -1.42f);
        r12.curveToRelative(-1.77f, -0.77f, -3.0f, -2.53f, -3.0f, -4.58f);
        r12.curveToRelative(0.0f, -2.76f, 2.24f, -5.0f, 5.0f, -5.0f);
        r12.reflectiveCurveToRelative(5.0f, 2.24f, 5.0f, 5.0f);
        r12.curveToRelative(0.0f, 2.05f, -1.23f, 3.81f, -3.0f, 4.58f);
        r12.lineTo(21.0f, 13.0f);
        r12.horizontalLineTo(20.0f);
        r12.close();
        r12.moveTo(22.0f, 7.0f);
        r12.curveToRelative(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
        r12.reflectiveCurveToRelative(-3.0f, 1.34f, -3.0f, 3.0f);
        r12.reflectiveCurveToRelative(1.34f, 3.0f, 3.0f, 3.0f);
        r12.reflectiveCurveTo(22.0f, 8.66f, 22.0f, 7.0f);
        r12.close();
        r12.moveTo(10.0f, 7.0f);
        r12.lineTo(8.0f, 9.0f);
        r12.verticalLineTo(6.17f);
        r12.lineTo(9.17f, 5.0f);
        r12.horizontalLineTo(4.83f);
        r12.lineTo(6.0f, 6.17f);
        r12.verticalLineTo(9.0f);
        r12.lineTo(4.0f, 7.0f);
        r12.verticalLineToRelative(2.17f);
        r12.lineToRelative(2.0f, 2.0f);
        r12.verticalLineTo(14.0f);
        r12.lineToRelative(-2.0f, -2.0f);
        r12.verticalLineToRelative(2.17f);
        r12.lineToRelative(2.0f, 2.0f);
        r12.verticalLineTo(19.0f);
        r12.lineToRelative(-2.0f, -2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(6.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.lineToRelative(-2.0f, 2.0f);
        r12.verticalLineToRelative(-2.83f);
        r12.lineToRelative(2.0f, -2.0f);
        r12.verticalLineTo(12.0f);
        r12.lineToRelative(-2.0f, 2.0f);
        r12.verticalLineToRelative(-2.83f);
        r12.lineToRelative(2.0f, -2.0f);
        r12.verticalLineTo(7.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _tireRepair = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
