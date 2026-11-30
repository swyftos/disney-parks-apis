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

/* JADX INFO: compiled from: SlowMotionVideo.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_slowMotionVideo", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SlowMotionVideo", "Landroidx/compose/material/icons/Icons$Rounded;", "getSlowMotionVideo", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SlowMotionVideoKt {
    private static ImageVector _slowMotionVideo;

    static {
    }

    public static final ImageVector getSlowMotionVideo(Icons.Rounded r19) {
        ImageVector r0 = _slowMotionVideo;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.SlowMotionVideo", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(10.0f, 8.5f);
        r12.verticalLineToRelative(7.0f);
        r12.curveToRelative(0.0f, 0.41f, 0.47f, 0.65f, 0.8f, 0.4f);
        r12.lineToRelative(4.67f, -3.5f);
        r12.curveToRelative(0.27f, -0.2f, 0.27f, -0.6f, 0.0f, -0.8f);
        r12.lineTo(10.8f, 8.1f);
        r12.curveToRelative(-0.33f, -0.25f, -0.8f, -0.01f, -0.8f, 0.4f);
        r12.close();
        r12.moveTo(11.0f, 3.23f);
        r12.curveToRelative(0.0f, -0.64f, -0.59f, -1.13f, -1.21f, -0.99f);
        r12.curveToRelative(-1.12f, 0.26f, -2.18f, 0.7f, -3.12f, 1.3f);
        r12.curveToRelative(-0.53f, 0.34f, -0.61f, 1.1f, -0.16f, 1.55f);
        r12.curveToRelative(0.32f, 0.32f, 0.83f, 0.4f, 1.21f, 0.16f);
        r12.curveToRelative(0.77f, -0.49f, 1.62f, -0.85f, 2.54f, -1.05f);
        r12.curveToRelative(0.44f, -0.1f, 0.74f, -0.51f, 0.74f, -0.97f);
        r12.close();
        r12.moveTo(5.1f, 6.51f);
        r12.curveToRelative(-0.46f, -0.45f, -1.21f, -0.38f, -1.55f, 0.16f);
        r12.curveToRelative(-0.6f, 0.94f, -1.04f, 2.0f, -1.3f, 3.12f);
        r12.curveToRelative(-0.14f, 0.62f, 0.34f, 1.21f, 0.98f, 1.21f);
        r12.curveToRelative(0.45f, 0.0f, 0.87f, -0.3f, 0.96f, -0.74f);
        r12.curveToRelative(0.2f, -0.91f, 0.57f, -1.77f, 1.05f, -2.53f);
        r12.curveToRelative(0.26f, -0.39f, 0.18f, -0.9f, -0.14f, -1.22f);
        r12.close();
        r12.moveTo(3.23f, 13.0f);
        r12.curveToRelative(-0.64f, 0.0f, -1.13f, 0.59f, -0.99f, 1.21f);
        r12.curveToRelative(0.26f, 1.12f, 0.7f, 2.17f, 1.3f, 3.12f);
        r12.curveToRelative(0.34f, 0.54f, 1.1f, 0.61f, 1.55f, 0.16f);
        r12.curveToRelative(0.32f, -0.32f, 0.4f, -0.83f, 0.15f, -1.21f);
        r12.curveToRelative(-0.49f, -0.76f, -0.85f, -1.61f, -1.05f, -2.53f);
        r12.curveToRelative(-0.09f, -0.45f, -0.5f, -0.75f, -0.96f, -0.75f);
        r12.close();
        r12.moveTo(6.67f, 20.45f);
        r12.curveToRelative(0.95f, 0.6f, 2.0f, 1.04f, 3.12f, 1.3f);
        r12.curveToRelative(0.62f, 0.14f, 1.21f, -0.35f, 1.21f, -0.98f);
        r12.curveToRelative(0.0f, -0.45f, -0.3f, -0.87f, -0.74f, -0.96f);
        r12.curveToRelative(-0.91f, -0.2f, -1.77f, -0.57f, -2.53f, -1.05f);
        r12.curveToRelative(-0.39f, -0.24f, -0.89f, -0.17f, -1.21f, 0.16f);
        r12.curveToRelative(-0.46f, 0.44f, -0.39f, 1.19f, 0.15f, 1.53f);
        r12.close();
        r12.moveTo(22.0f, 12.0f);
        r12.curveToRelative(0.0f, 4.73f, -3.3f, 8.71f, -7.73f, 9.74f);
        r12.curveToRelative(-0.62f, 0.15f, -1.22f, -0.34f, -1.22f, -0.98f);
        r12.curveToRelative(0.0f, -0.46f, 0.31f, -0.86f, 0.75f, -0.97f);
        r12.curveToRelative(3.55f, -0.82f, 6.2f, -4.0f, 6.2f, -7.79f);
        r12.reflectiveCurveToRelative(-2.65f, -6.97f, -6.2f, -7.79f);
        r12.curveToRelative(-0.44f, -0.1f, -0.75f, -0.51f, -0.75f, -0.97f);
        r12.curveToRelative(0.0f, -0.64f, 0.6f, -1.13f, 1.22f, -0.98f);
        r12.curveTo(18.7f, 3.29f, 22.0f, 7.27f, 22.0f, 12.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _slowMotionVideo = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
