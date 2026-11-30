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

/* JADX INFO: compiled from: RailwayAlert.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_railwayAlert", "Landroidx/compose/ui/graphics/vector/ImageVector;", "RailwayAlert", "Landroidx/compose/material/icons/Icons$Rounded;", "getRailwayAlert", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RailwayAlertKt {
    private static ImageVector _railwayAlert;

    static {
    }

    public static final ImageVector getRailwayAlert(Icons.Rounded r19) {
        ImageVector r0 = _railwayAlert;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.RailwayAlert", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(4.0f, 11.0f);
        r12.verticalLineTo(8.0f);
        r12.horizontalLineToRelative(7.29f);
        r12.curveToRelative(-0.77f, -2.6f, 0.21f, -4.61f, 0.37f, -4.97f);
        r12.curveTo(2.97f, 2.67f, 2.0f, 5.02f, 2.0f, 7.0f);
        r12.verticalLineToRelative(9.5f);
        r12.curveTo(2.0f, 18.43f, 3.57f, 20.0f, 5.5f, 20.0f);
        r12.lineToRelative(-1.21f, 0.81f);
        r12.curveTo(4.11f, 20.93f, 4.0f, 21.13f, 4.0f, 21.35f);
        r12.verticalLineToRelative(0.0f);
        r12.curveTo(4.0f, 21.71f, 4.29f, 22.0f, 4.65f, 22.0f);
        r12.horizontalLineToRelative(10.7f);
        r12.curveToRelative(0.36f, 0.0f, 0.65f, -0.29f, 0.65f, -0.65f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, -0.22f, -0.11f, -0.42f, -0.29f, -0.54f);
        r12.lineTo(14.5f, 20.0f);
        r12.curveToRelative(1.93f, 0.0f, 3.5f, -1.57f, 3.5f, -3.5f);
        r12.verticalLineTo(13.0f);
        r12.curveToRelative(-1.91f, 0.0f, -3.63f, -0.76f, -4.89f, -2.0f);
        r12.horizontalLineTo(4.0f);
        r12.close();
        r12.moveTo(10.0f, 17.0f);
        r12.curveToRelative(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        r12.curveToRelative(0.0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
        r12.reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f);
        r12.curveTo(11.5f, 16.33f, 10.83f, 17.0f, 10.0f, 17.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(18.0f, 1.0f);
        r15.curveToRelative(-2.76f, 0.0f, -5.0f, 2.24f, -5.0f, 5.0f);
        r15.reflectiveCurveToRelative(2.24f, 5.0f, 5.0f, 5.0f);
        r15.reflectiveCurveToRelative(5.0f, -2.24f, 5.0f, -5.0f);
        r15.reflectiveCurveTo(20.76f, 1.0f, 18.0f, 1.0f);
        r15.close();
        r15.moveTo(18.0f, 9.0f);
        r15.curveToRelative(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        r15.curveTo(17.5f, 8.22f, 17.72f, 8.0f, 18.0f, 8.0f);
        r15.reflectiveCurveToRelative(0.5f, 0.22f, 0.5f, 0.5f);
        r15.curveTo(18.5f, 8.78f, 18.28f, 9.0f, 18.0f, 9.0f);
        r15.close();
        r15.moveTo(18.5f, 6.5f);
        r15.curveTo(18.5f, 6.78f, 18.28f, 7.0f, 18.0f, 7.0f);
        r15.reflectiveCurveToRelative(-0.5f, -0.22f, -0.5f, -0.5f);
        r15.verticalLineToRelative(-3.0f);
        r15.curveTo(17.5f, 3.22f, 17.72f, 3.0f, 18.0f, 3.0f);
        r15.reflectiveCurveToRelative(0.5f, 0.22f, 0.5f, 0.5f);
        r15.verticalLineTo(6.5f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _railwayAlert = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
