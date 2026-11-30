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

/* JADX INFO: compiled from: RollerSkating.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_rollerSkating", "Landroidx/compose/ui/graphics/vector/ImageVector;", "RollerSkating", "Landroidx/compose/material/icons/Icons$Outlined;", "getRollerSkating", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RollerSkatingKt {
    private static ImageVector _rollerSkating;

    static {
    }

    public static final ImageVector getRollerSkating(Icons.Outlined r19) {
        ImageVector r0 = _rollerSkating;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.RollerSkating", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.0f, 12.0f);
        r12.curveToRelative(0.0f, -1.79f, -1.19f, -3.34f, -2.91f, -3.82f);
        r12.lineToRelative(-2.62f, -0.74f);
        r12.curveTo(13.62f, 7.19f, 13.0f, 6.39f, 13.0f, 5.5f);
        r12.verticalLineTo(1.0f);
        r12.horizontalLineTo(4.0f);
        r12.verticalLineToRelative(15.0f);
        r12.horizontalLineToRelative(16.0f);
        r12.verticalLineTo(12.0f);
        r12.close();
        r12.moveTo(18.0f, 14.0f);
        r12.horizontalLineTo(6.0f);
        r12.verticalLineTo(3.0f);
        r12.horizontalLineToRelative(5.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineTo(9.5f);
        r12.curveTo(9.22f, 4.0f, 9.0f, 4.22f, 9.0f, 4.5f);
        r12.curveTo(9.0f, 4.78f, 9.22f, 5.0f, 9.5f, 5.0f);
        r12.horizontalLineTo(11.0f);
        r12.lineToRelative(0.1f, 1.0f);
        r12.horizontalLineTo(9.5f);
        r12.curveTo(9.22f, 6.0f, 9.0f, 6.22f, 9.0f, 6.5f);
        r12.curveTo(9.0f, 6.78f, 9.22f, 7.0f, 9.5f, 7.0f);
        r12.horizontalLineToRelative(1.81f);
        r12.curveToRelative(0.45f, 1.12f, 1.4f, 2.01f, 2.6f, 2.36f);
        r12.lineToRelative(2.62f, 0.73f);
        r12.curveTo(17.4f, 10.33f, 18.0f, 11.1f, 18.0f, 12.0f);
        r12.verticalLineTo(14.0f);
        r12.close();
        r12.moveTo(5.0f, 17.0f);
        r12.curveToRelative(-1.66f, 0.0f, -3.0f, 1.34f, -3.0f, 3.0f);
        r12.reflectiveCurveToRelative(1.34f, 3.0f, 3.0f, 3.0f);
        r12.reflectiveCurveToRelative(3.0f, -1.34f, 3.0f, -3.0f);
        r12.reflectiveCurveTo(6.66f, 17.0f, 5.0f, 17.0f);
        r12.close();
        r12.moveTo(5.0f, 21.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r12.curveTo(6.0f, 20.55f, 5.55f, 21.0f, 5.0f, 21.0f);
        r12.close();
        r12.moveTo(19.0f, 17.0f);
        r12.curveToRelative(-1.66f, 0.0f, -3.0f, 1.34f, -3.0f, 3.0f);
        r12.reflectiveCurveToRelative(1.34f, 3.0f, 3.0f, 3.0f);
        r12.reflectiveCurveToRelative(3.0f, -1.34f, 3.0f, -3.0f);
        r12.reflectiveCurveTo(20.66f, 17.0f, 19.0f, 17.0f);
        r12.close();
        r12.moveTo(19.0f, 21.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r12.curveTo(20.0f, 20.55f, 19.55f, 21.0f, 19.0f, 21.0f);
        r12.close();
        r12.moveTo(12.0f, 17.0f);
        r12.curveToRelative(-1.66f, 0.0f, -3.0f, 1.34f, -3.0f, 3.0f);
        r12.reflectiveCurveToRelative(1.34f, 3.0f, 3.0f, 3.0f);
        r12.reflectiveCurveToRelative(3.0f, -1.34f, 3.0f, -3.0f);
        r12.reflectiveCurveTo(13.66f, 17.0f, 12.0f, 17.0f);
        r12.close();
        r12.moveTo(12.0f, 21.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r12.curveTo(13.0f, 20.55f, 12.55f, 21.0f, 12.0f, 21.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _rollerSkating = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
