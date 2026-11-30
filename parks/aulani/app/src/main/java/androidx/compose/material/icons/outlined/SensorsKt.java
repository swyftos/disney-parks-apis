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

/* JADX INFO: compiled from: Sensors.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_sensors", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Sensors", "Landroidx/compose/material/icons/Icons$Outlined;", "getSensors", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SensorsKt {
    private static ImageVector _sensors;

    static {
    }

    public static final ImageVector getSensors(Icons.Outlined r19) {
        ImageVector r0 = _sensors;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Sensors", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(7.76f, 16.24f);
        r12.curveTo(6.67f, 15.16f, 6.0f, 13.66f, 6.0f, 12.0f);
        r12.reflectiveCurveToRelative(0.67f, -3.16f, 1.76f, -4.24f);
        r12.lineToRelative(1.42f, 1.42f);
        r12.curveTo(8.45f, 9.9f, 8.0f, 10.9f, 8.0f, 12.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.45f, 2.1f, 1.17f, 2.83f);
        r12.lineTo(7.76f, 16.24f);
        r12.close();
        r12.moveTo(16.24f, 16.24f);
        r12.curveTo(17.33f, 15.16f, 18.0f, 13.66f, 18.0f, 12.0f);
        r12.reflectiveCurveToRelative(-0.67f, -3.16f, -1.76f, -4.24f);
        r12.lineToRelative(-1.42f, 1.42f);
        r12.curveTo(15.55f, 9.9f, 16.0f, 10.9f, 16.0f, 12.0f);
        r12.curveToRelative(0.0f, 1.1f, -0.45f, 2.1f, -1.17f, 2.83f);
        r12.lineTo(16.24f, 16.24f);
        r12.close();
        r12.moveTo(12.0f, 10.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        r12.reflectiveCurveToRelative(0.9f, 2.0f, 2.0f, 2.0f);
        r12.reflectiveCurveToRelative(2.0f, -0.9f, 2.0f, -2.0f);
        r12.reflectiveCurveTo(13.1f, 10.0f, 12.0f, 10.0f);
        r12.close();
        r12.moveTo(20.0f, 12.0f);
        r12.curveToRelative(0.0f, 2.21f, -0.9f, 4.21f, -2.35f, 5.65f);
        r12.lineToRelative(1.42f, 1.42f);
        r12.curveTo(20.88f, 17.26f, 22.0f, 14.76f, 22.0f, 12.0f);
        r12.reflectiveCurveToRelative(-1.12f, -5.26f, -2.93f, -7.07f);
        r12.lineToRelative(-1.42f, 1.42f);
        r12.curveTo(19.1f, 7.79f, 20.0f, 9.79f, 20.0f, 12.0f);
        r12.close();
        r12.moveTo(6.35f, 6.35f);
        r12.lineTo(4.93f, 4.93f);
        r12.curveTo(3.12f, 6.74f, 2.0f, 9.24f, 2.0f, 12.0f);
        r12.reflectiveCurveToRelative(1.12f, 5.26f, 2.93f, 7.07f);
        r12.lineToRelative(1.42f, -1.42f);
        r12.curveTo(4.9f, 16.21f, 4.0f, 14.21f, 4.0f, 12.0f);
        r12.reflectiveCurveTo(4.9f, 7.79f, 6.35f, 6.35f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _sensors = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
