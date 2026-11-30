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

/* JADX INFO: compiled from: MotionPhotosPaused.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_motionPhotosPaused", "Landroidx/compose/ui/graphics/vector/ImageVector;", "MotionPhotosPaused", "Landroidx/compose/material/icons/Icons$Rounded;", "getMotionPhotosPaused", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MotionPhotosPausedKt {
    private static ImageVector _motionPhotosPaused;

    static {
    }

    public static final ImageVector getMotionPhotosPaused(Icons.Rounded r19) {
        ImageVector r0 = _motionPhotosPaused;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.MotionPhotosPaused", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(4.0f, 9.0f);
        r12.lineTo(4.0f, 9.0f);
        r12.curveToRelative(0.26f, 0.26f, 0.34f, 0.63f, 0.25f, 0.98f);
        r12.curveToRelative(-0.35f, 1.36f, -0.36f, 2.87f, 0.1f, 4.38f);
        r12.curveToRelative(0.88f, 2.91f, 3.44f, 5.1f, 6.44f, 5.55f);
        r12.curveToRelative(5.52f, 0.81f, 10.19f, -4.06f, 9.03f, -9.62f);
        r12.curveToRelative(-0.65f, -3.13f, -3.23f, -5.61f, -6.37f, -6.16f);
        r12.curveToRelative(-1.21f, -0.21f, -2.38f, -0.15f, -3.46f, 0.13f);
        r12.curveTo(9.64f, 4.35f, 9.26f, 4.26f, 9.01f, 4.01f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveTo(8.45f, 3.45f, 8.73f, 2.52f, 9.48f, 2.32f);
        r12.curveToRelative(1.47f, -0.38f, 3.06f, -0.44f, 4.7f, -0.09f);
        r12.curveToRelative(3.98f, 0.86f, 7.09f, 4.18f, 7.7f, 8.2f);
        r12.curveToRelative(1.04f, 6.81f, -4.82f, 12.58f, -11.64f, 11.42f);
        r12.curveTo(6.23f, 21.16f, 2.98f, 17.99f, 2.2f, 14.0f);
        r12.curveToRelative(-0.31f, -1.59f, -0.24f, -3.12f, 0.12f, -4.53f);
        r12.curveTo(2.52f, 8.72f, 3.45f, 8.45f, 4.0f, 9.0f);
        r12.close();
        r12.moveTo(7.0f, 5.5f);
        r12.curveTo(7.0f, 6.33f, 6.33f, 7.0f, 5.5f, 7.0f);
        r12.reflectiveCurveTo(4.0f, 6.33f, 4.0f, 5.5f);
        r12.reflectiveCurveTo(4.67f, 4.0f, 5.5f, 4.0f);
        r12.reflectiveCurveTo(7.0f, 4.67f, 7.0f, 5.5f);
        r12.close();
        r12.moveTo(12.0f, 6.0f);
        r12.curveToRelative(-3.31f, 0.0f, -6.0f, 2.69f, -6.0f, 6.0f);
        r12.reflectiveCurveToRelative(2.69f, 6.0f, 6.0f, 6.0f);
        r12.reflectiveCurveToRelative(6.0f, -2.69f, 6.0f, -6.0f);
        r12.reflectiveCurveTo(15.31f, 6.0f, 12.0f, 6.0f);
        r12.close();
        r12.moveTo(10.0f, 15.0f);
        r12.lineTo(10.0f, 15.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.verticalLineToRelative(-4.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r12.verticalLineToRelative(4.0f);
        r12.curveTo(11.0f, 14.55f, 10.55f, 15.0f, 10.0f, 15.0f);
        r12.close();
        r12.moveTo(14.0f, 15.0f);
        r12.lineTo(14.0f, 15.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.verticalLineToRelative(-4.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r12.verticalLineToRelative(4.0f);
        r12.curveTo(15.0f, 14.55f, 14.55f, 15.0f, 14.0f, 15.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _motionPhotosPaused = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
