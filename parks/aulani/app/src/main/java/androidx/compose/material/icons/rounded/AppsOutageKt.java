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

/* JADX INFO: compiled from: AppsOutage.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_appsOutage", "Landroidx/compose/ui/graphics/vector/ImageVector;", "AppsOutage", "Landroidx/compose/material/icons/Icons$Rounded;", "getAppsOutage", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AppsOutageKt {
    private static ImageVector _appsOutage;

    static {
    }

    public static final ImageVector getAppsOutage(Icons.Rounded r19) {
        ImageVector r0 = _appsOutage;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.AppsOutage", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(6.0f, 8.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.reflectiveCurveTo(7.1f, 4.0f, 6.0f, 4.0f);
        r12.reflectiveCurveTo(4.0f, 4.9f, 4.0f, 6.0f);
        r12.reflectiveCurveTo(4.9f, 8.0f, 6.0f, 8.0f);
        r12.close();
        r12.moveTo(12.0f, 20.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-0.9f, -2.0f, -2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-2.0f, 0.9f, -2.0f, 2.0f);
        r12.reflectiveCurveTo(10.9f, 20.0f, 12.0f, 20.0f);
        r12.close();
        r12.moveTo(6.0f, 20.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-0.9f, -2.0f, -2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-2.0f, 0.9f, -2.0f, 2.0f);
        r12.reflectiveCurveTo(4.9f, 20.0f, 6.0f, 20.0f);
        r12.close();
        r12.moveTo(6.0f, 14.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-0.9f, -2.0f, -2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-2.0f, 0.9f, -2.0f, 2.0f);
        r12.reflectiveCurveTo(4.9f, 14.0f, 6.0f, 14.0f);
        r12.close();
        r12.moveTo(12.0f, 14.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-0.9f, -2.0f, -2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-2.0f, 0.9f, -2.0f, 2.0f);
        r12.reflectiveCurveTo(10.9f, 14.0f, 12.0f, 14.0f);
        r12.close();
        r12.moveTo(12.07f, 4.0f);
        r12.curveTo(12.05f, 4.0f, 12.02f, 4.0f, 12.0f, 4.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        r12.reflectiveCurveToRelative(0.9f, 2.0f, 2.0f, 2.0f);
        r12.curveToRelative(0.22f, 0.0f, 0.43f, -0.04f, 0.63f, -0.1f);
        r12.curveTo(12.22f, 7.01f, 12.0f, 6.03f, 12.0f, 5.0f);
        r12.curveTo(12.0f, 4.66f, 12.02f, 4.33f, 12.07f, 4.0f);
        r12.close();
        r12.moveTo(19.0f, 12.0f);
        r12.curveToRelative(-1.03f, 0.0f, -2.01f, -0.22f, -2.9f, -0.63f);
        r12.curveTo(16.04f, 11.57f, 16.0f, 11.78f, 16.0f, 12.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.reflectiveCurveToRelative(2.0f, -0.9f, 2.0f, -2.0f);
        r12.curveToRelative(0.0f, -0.02f, 0.0f, -0.05f, 0.0f, -0.07f);
        r12.curveTo(19.67f, 11.98f, 19.34f, 12.0f, 19.0f, 12.0f);
        r12.close();
        r12.moveTo(18.0f, 20.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-0.9f, -2.0f, -2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-2.0f, 0.9f, -2.0f, 2.0f);
        r12.reflectiveCurveTo(16.9f, 20.0f, 18.0f, 20.0f);
        r12.close();
        r12.moveTo(19.0f, 0.0f);
        r12.curveToRelative(-2.76f, 0.0f, -5.0f, 2.24f, -5.0f, 5.0f);
        r12.reflectiveCurveToRelative(2.24f, 5.0f, 5.0f, 5.0f);
        r12.reflectiveCurveToRelative(5.0f, -2.24f, 5.0f, -5.0f);
        r12.reflectiveCurveTo(21.76f, 0.0f, 19.0f, 0.0f);
        r12.close();
        r12.moveTo(19.5f, 7.5f);
        r12.curveTo(19.5f, 7.78f, 19.28f, 8.0f, 19.0f, 8.0f);
        r12.curveToRelative(-0.27f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        r12.reflectiveCurveTo(18.72f, 7.0f, 19.0f, 7.0f);
        r12.reflectiveCurveTo(19.5f, 7.22f, 19.5f, 7.5f);
        r12.close();
        r12.moveTo(19.0f, 6.0f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        r12.verticalLineToRelative(-3.0f);
        r12.curveTo(18.5f, 2.22f, 18.72f, 2.0f, 19.0f, 2.0f);
        r12.reflectiveCurveToRelative(0.5f, 0.22f, 0.5f, 0.5f);
        r12.verticalLineToRelative(3.0f);
        r12.curveTo(19.5f, 5.78f, 19.28f, 6.0f, 19.0f, 6.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _appsOutage = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
