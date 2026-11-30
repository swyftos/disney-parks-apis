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

/* JADX INFO: compiled from: Skateboarding.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_skateboarding", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Skateboarding", "Landroidx/compose/material/icons/Icons$Outlined;", "getSkateboarding", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SkateboardingKt {
    private static ImageVector _skateboarding;

    static {
    }

    public static final ImageVector getSkateboarding(Icons.Outlined r19) {
        ImageVector r0 = _skateboarding;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Skateboarding", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(13.0f, 3.0f);
        r12.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(2.0f, 0.9f, 2.0f, 2.0f);
        r12.curveToRelative(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        r12.reflectiveCurveTo(13.0f, 4.1f, 13.0f, 3.0f);
        r12.close();
        r12.moveTo(7.25f, 22.5f);
        r12.curveToRelative(-0.41f, 0.0f, -0.75f, 0.34f, -0.75f, 0.75f);
        r12.reflectiveCurveTo(6.84f, 24.0f, 7.25f, 24.0f);
        r12.reflectiveCurveTo(8.0f, 23.66f, 8.0f, 23.25f);
        r12.reflectiveCurveTo(7.66f, 22.5f, 7.25f, 22.5f);
        r12.close();
        r12.moveTo(15.75f, 22.5f);
        r12.curveToRelative(-0.41f, 0.0f, -0.75f, 0.34f, -0.75f, 0.75f);
        r12.reflectiveCurveTo(15.34f, 24.0f, 15.75f, 24.0f);
        r12.reflectiveCurveToRelative(0.75f, -0.34f, 0.75f, -0.75f);
        r12.reflectiveCurveTo(16.16f, 22.5f, 15.75f, 22.5f);
        r12.close();
        r12.moveTo(19.24f, 19.0f);
        r12.curveToRelative(-0.24f, 0.0f, -0.45f, 0.11f, -0.59f, 0.3f);
        r12.curveToRelative(-0.55f, 0.73f, -1.42f, 1.2f, -2.4f, 1.2f);
        r12.horizontalLineTo(16.0f);
        r12.verticalLineToRelative(-6.0f);
        r12.lineToRelative(-4.32f, -2.67f);
        r12.lineToRelative(1.8f, -2.89f);
        r12.curveTo(14.63f, 10.78f, 16.68f, 12.0f, 19.0f, 12.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.curveToRelative(-1.85f, 0.0f, -3.44f, -1.12f, -4.13f, -2.72f);
        r12.lineToRelative(-0.52f, -1.21f);
        r12.curveTo(14.16f, 5.64f, 13.61f, 5.0f, 12.7f, 5.0f);
        r12.horizontalLineTo(7.0f);
        r12.lineTo(4.5f, 9.0f);
        r12.lineToRelative(1.7f, 1.06f);
        r12.lineTo(8.1f, 7.0f);
        r12.horizontalLineToRelative(2.35f);
        r12.lineToRelative(-2.4f, 3.84f);
        r12.curveToRelative(-0.31f, 0.5f, -0.39f, 1.11f, -0.21f, 1.67f);
        r12.lineToRelative(1.34f, 4.15f);
        r12.lineToRelative(-3.12f, 3.76f);
        r12.curveToRelative(-0.7f, -0.16f, -1.3f, -0.57f, -1.71f, -1.12f);
        r12.curveTo(4.21f, 19.11f, 3.99f, 19.0f, 3.75f, 19.0f);
        r12.curveTo(3.31f, 19.0f, 3.0f, 19.36f, 3.0f, 19.75f);
        r12.curveToRelative(0.0f, 0.15f, 0.05f, 0.31f, 0.15f, 0.45f);
        r12.curveToRelative(0.82f, 1.1f, 2.13f, 1.8f, 3.6f, 1.8f);
        r12.horizontalLineToRelative(9.5f);
        r12.curveToRelative(1.47f, 0.0f, 2.78f, -0.7f, 3.6f, -1.8f);
        r12.curveToRelative(0.1f, -0.14f, 0.15f, -0.3f, 0.15f, -0.45f);
        r12.curveTo(20.0f, 19.36f, 19.68f, 19.0f, 19.24f, 19.0f);
        r12.close();
        r12.moveTo(14.0f, 20.5f);
        r12.horizontalLineTo(8.6f);
        r12.lineToRelative(2.9f, -3.5f);
        r12.lineToRelative(-1.0f, -3.3f);
        r12.lineToRelative(3.5f, 2.2f);
        r12.verticalLineTo(20.5f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _skateboarding = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
