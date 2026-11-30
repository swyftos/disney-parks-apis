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

/* JADX INFO: compiled from: PanoramaPhotosphere.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_panoramaPhotosphere", "Landroidx/compose/ui/graphics/vector/ImageVector;", "PanoramaPhotosphere", "Landroidx/compose/material/icons/Icons$Outlined;", "getPanoramaPhotosphere", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PanoramaPhotosphereKt {
    private static ImageVector _panoramaPhotosphere;

    static {
    }

    public static final ImageVector getPanoramaPhotosphere(Icons.Outlined r19) {
        ImageVector r0 = _panoramaPhotosphere;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.PanoramaPhotosphere", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.95f, 8.15f);
        r12.curveToRelative(-0.29f, -0.16f, -0.61f, -0.31f, -0.93f, -0.46f);
        r12.curveTo(19.4f, 4.33f, 15.98f, 2.0f, 12.0f, 2.0f);
        r12.curveTo(8.02f, 2.0f, 4.6f, 4.33f, 2.99f, 7.68f);
        r12.curveToRelative(-0.33f, 0.15f, -0.64f, 0.3f, -0.93f, 0.46f);
        r12.curveTo(1.41f, 8.5f, 1.0f, 9.17f, 1.0f, 9.91f);
        r12.verticalLineToRelative(4.18f);
        r12.curveToRelative(0.0f, 0.74f, 0.41f, 1.41f, 1.05f, 1.77f);
        r12.curveToRelative(0.29f, 0.16f, 0.61f, 0.31f, 0.93f, 0.46f);
        r12.curveTo(4.6f, 19.67f, 8.02f, 22.0f, 12.0f, 22.0f);
        r12.curveToRelative(3.98f, 0.0f, 7.4f, -2.33f, 9.01f, -5.68f);
        r12.curveToRelative(0.33f, -0.15f, 0.64f, -0.3f, 0.93f, -0.46f);
        r12.curveTo(22.59f, 15.5f, 23.0f, 14.83f, 23.0f, 14.09f);
        r12.verticalLineTo(9.91f);
        r12.curveTo(23.0f, 9.17f, 22.59f, 8.5f, 21.95f, 8.15f);
        r12.close();
        r12.moveTo(21.0f, 9.91f);
        r12.curveTo(21.0f, 9.91f, 21.0f, 9.91f, 21.0f, 9.91f);
        r12.lineToRelative(0.0f, 4.19f);
        r12.curveTo(18.81f, 15.31f, 15.53f, 16.0f, 12.0f, 16.0f);
        r12.curveToRelative(-3.53f, 0.0f, -6.81f, -0.7f, -9.0f, -1.91f);
        r12.curveToRelative(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        r12.lineToRelative(0.0f, -4.18f);
        r12.curveTo(5.2f, 8.69f, 8.47f, 8.0f, 12.0f, 8.0f);
        r12.curveTo(15.53f, 8.0f, 18.81f, 8.7f, 21.0f, 9.91f);
        r12.close();
        r12.moveTo(12.0f, 4.0f);
        r12.curveToRelative(2.37f, 0.0f, 4.49f, 1.04f, 5.95f, 2.68f);
        r12.curveTo(16.17f, 6.25f, 14.15f, 6.0f, 12.0f, 6.0f);
        r12.curveTo(9.85f, 6.0f, 7.83f, 6.25f, 6.05f, 6.68f);
        r12.curveTo(7.51f, 5.04f, 9.63f, 4.0f, 12.0f, 4.0f);
        r12.close();
        r12.moveTo(12.0f, 20.0f);
        r12.curveToRelative(-2.37f, 0.0f, -4.49f, -1.04f, -5.95f, -2.68f);
        r12.curveTo(7.83f, 17.75f, 9.85f, 18.0f, 12.0f, 18.0f);
        r12.reflectiveCurveToRelative(4.17f, -0.25f, 5.95f, -0.68f);
        r12.curveTo(16.49f, 18.96f, 14.37f, 20.0f, 12.0f, 20.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _panoramaPhotosphere = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
