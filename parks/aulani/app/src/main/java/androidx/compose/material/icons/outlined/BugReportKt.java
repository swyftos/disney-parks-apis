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

/* JADX INFO: compiled from: BugReport.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_bugReport", "Landroidx/compose/ui/graphics/vector/ImageVector;", "BugReport", "Landroidx/compose/material/icons/Icons$Outlined;", "getBugReport", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BugReportKt {
    private static ImageVector _bugReport;

    static {
    }

    public static final ImageVector getBugReport(Icons.Outlined r19) {
        ImageVector r0 = _bugReport;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.BugReport", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.0f, 8.0f);
        r12.horizontalLineToRelative(-2.81f);
        r12.curveToRelative(-0.45f, -0.78f, -1.07f, -1.45f, -1.82f, -1.96f);
        r12.lineTo(17.0f, 4.41f);
        r12.lineTo(15.59f, 3.0f);
        r12.lineToRelative(-2.17f, 2.17f);
        r12.curveTo(12.96f, 5.06f, 12.49f, 5.0f, 12.0f, 5.0f);
        r12.reflectiveCurveToRelative(-0.96f, 0.06f, -1.41f, 0.17f);
        r12.lineTo(8.41f, 3.0f);
        r12.lineTo(7.0f, 4.41f);
        r12.lineToRelative(1.62f, 1.63f);
        r12.curveTo(7.88f, 6.55f, 7.26f, 7.22f, 6.81f, 8.0f);
        r12.lineTo(4.0f, 8.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.09f);
        r12.curveToRelative(-0.05f, 0.33f, -0.09f, 0.66f, -0.09f, 1.0f);
        r12.verticalLineToRelative(1.0f);
        r12.lineTo(4.0f, 12.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(1.0f);
        r12.curveToRelative(0.0f, 0.34f, 0.04f, 0.67f, 0.09f, 1.0f);
        r12.lineTo(4.0f, 16.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.81f);
        r12.curveToRelative(1.04f, 1.79f, 2.97f, 3.0f, 5.19f, 3.0f);
        r12.reflectiveCurveToRelative(4.15f, -1.21f, 5.19f, -3.0f);
        r12.lineTo(20.0f, 18.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(-2.09f);
        r12.curveToRelative(0.05f, -0.33f, 0.09f, -0.66f, 0.09f, -1.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.curveToRelative(0.0f, -0.34f, -0.04f, -0.67f, -0.09f, -1.0f);
        r12.lineTo(20.0f, 10.0f);
        r12.lineTo(20.0f, 8.0f);
        r12.close();
        r12.moveTo(16.0f, 12.0f);
        r12.verticalLineToRelative(3.0f);
        r12.curveToRelative(0.0f, 0.22f, -0.03f, 0.47f, -0.07f, 0.7f);
        r12.lineToRelative(-0.1f, 0.65f);
        r12.lineToRelative(-0.37f, 0.65f);
        r12.curveToRelative(-0.72f, 1.24f, -2.04f, 2.0f, -3.46f, 2.0f);
        r12.reflectiveCurveToRelative(-2.74f, -0.77f, -3.46f, -2.0f);
        r12.lineToRelative(-0.37f, -0.64f);
        r12.lineToRelative(-0.1f, -0.65f);
        r12.curveTo(8.03f, 15.48f, 8.0f, 15.23f, 8.0f, 15.0f);
        r12.verticalLineToRelative(-4.0f);
        r12.curveToRelative(0.0f, -0.23f, 0.03f, -0.48f, 0.07f, -0.7f);
        r12.lineToRelative(0.1f, -0.65f);
        r12.lineToRelative(0.37f, -0.65f);
        r12.curveToRelative(0.3f, -0.52f, 0.72f, -0.97f, 1.21f, -1.31f);
        r12.lineToRelative(0.57f, -0.39f);
        r12.lineToRelative(0.74f, -0.18f);
        r12.curveToRelative(0.31f, -0.08f, 0.63f, -0.12f, 0.94f, -0.12f);
        r12.curveToRelative(0.32f, 0.0f, 0.63f, 0.04f, 0.95f, 0.12f);
        r12.lineToRelative(0.68f, 0.16f);
        r12.lineToRelative(0.61f, 0.42f);
        r12.curveToRelative(0.5f, 0.34f, 0.91f, 0.78f, 1.21f, 1.31f);
        r12.lineToRelative(0.38f, 0.65f);
        r12.lineToRelative(0.1f, 0.65f);
        r12.curveToRelative(0.04f, 0.22f, 0.07f, 0.47f, 0.07f, 0.69f);
        r12.verticalLineToRelative(1.0f);
        r12.close();
        r12.moveTo(10.0f, 14.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(-4.0f);
        r12.close();
        r12.moveTo(10.0f, 10.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(-4.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _bugReport = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
