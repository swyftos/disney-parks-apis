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

/* JADX INFO: compiled from: ThermostatAuto.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_thermostatAuto", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ThermostatAuto", "Landroidx/compose/material/icons/Icons$Outlined;", "getThermostatAuto", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ThermostatAutoKt {
    private static ImageVector _thermostatAuto;

    static {
    }

    public static final ImageVector getThermostatAuto(Icons.Outlined r19) {
        ImageVector r0 = _thermostatAuto;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.ThermostatAuto", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(11.0f, 12.0f);
        r12.verticalLineTo(6.0f);
        r12.curveToRelative(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
        r12.reflectiveCurveTo(5.0f, 4.34f, 5.0f, 6.0f);
        r12.verticalLineToRelative(6.0f);
        r12.curveToRelative(-1.21f, 0.91f, -2.0f, 2.37f, -2.0f, 4.0f);
        r12.curveToRelative(0.0f, 1.12f, 0.38f, 2.14f, 1.0f, 2.97f);
        r12.verticalLineTo(19.0f);
        r12.horizontalLineToRelative(0.02f);
        r12.curveToRelative(0.91f, 1.21f, 2.35f, 2.0f, 3.98f, 2.0f);
        r12.reflectiveCurveToRelative(3.06f, -0.79f, 3.98f, -2.0f);
        r12.horizontalLineTo(12.0f);
        r12.verticalLineToRelative(-0.03f);
        r12.curveToRelative(0.62f, -0.83f, 1.0f, -1.85f, 1.0f, -2.97f);
        r12.curveTo(13.0f, 14.37f, 12.21f, 12.91f, 11.0f, 12.0f);
        r12.close();
        r12.moveTo(5.0f, 16.0f);
        r12.curveToRelative(0.0f, -0.94f, 0.45f, -1.84f, 1.2f, -2.4f);
        r12.lineTo(7.0f, 13.0f);
        r12.verticalLineTo(6.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r12.verticalLineToRelative(7.0f);
        r12.lineToRelative(0.8f, 0.6f);
        r12.curveToRelative(0.75f, 0.57f, 1.2f, 1.46f, 1.2f, 2.4f);
        r12.horizontalLineTo(5.0f);
        r12.close();
        r12.moveTo(18.62f, 4.0f);
        r12.horizontalLineToRelative(-1.61f);
        r12.lineToRelative(-3.38f, 9.0f);
        r12.horizontalLineToRelative(1.56f);
        r12.lineTo(16.0f, 10.7f);
        r12.horizontalLineToRelative(3.63f);
        r12.lineToRelative(0.8f, 2.3f);
        r12.horizontalLineTo(22.0f);
        r12.lineTo(18.62f, 4.0f);
        r12.close();
        r12.moveTo(16.47f, 9.39f);
        r12.lineToRelative(1.31f, -3.72f);
        r12.horizontalLineToRelative(0.08f);
        r12.lineToRelative(1.31f, 3.72f);
        r12.horizontalLineTo(16.47f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _thermostatAuto = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
