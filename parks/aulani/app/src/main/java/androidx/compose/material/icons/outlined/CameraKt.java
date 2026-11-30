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

/* JADX INFO: compiled from: Camera.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_camera", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Camera", "Landroidx/compose/material/icons/Icons$Outlined;", "getCamera", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CameraKt {
    private static ImageVector _camera;

    static {
    }

    public static final ImageVector getCamera(Icons.Outlined r19) {
        ImageVector r0 = _camera;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Camera", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(14.25f, 2.26f);
        r12.lineToRelative(-0.08f, -0.04f);
        r12.lineToRelative(-0.01f, 0.02f);
        r12.curveTo(13.46f, 2.09f, 12.74f, 2.0f, 12.0f, 2.0f);
        r12.curveTo(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        r12.reflectiveCurveToRelative(4.48f, 10.0f, 10.0f, 10.0f);
        r12.reflectiveCurveToRelative(10.0f, -4.48f, 10.0f, -10.0f);
        r12.curveToRelative(0.0f, -4.75f, -3.31f, -8.72f, -7.75f, -9.74f);
        r12.close();
        r12.moveTo(19.41f, 9.0f);
        r12.horizontalLineToRelative(-7.99f);
        r12.lineToRelative(2.71f, -4.7f);
        r12.curveToRelative(2.4f, 0.66f, 4.35f, 2.42f, 5.28f, 4.7f);
        r12.close();
        r12.moveTo(13.1f, 4.08f);
        r12.lineTo(10.27f, 9.0f);
        r12.lineToRelative(-1.15f, 2.0f);
        r12.lineTo(6.4f, 6.3f);
        r12.curveTo(7.84f, 4.88f, 9.82f, 4.0f, 12.0f, 4.0f);
        r12.curveToRelative(0.37f, 0.0f, 0.74f, 0.03f, 1.1f, 0.08f);
        r12.close();
        r12.moveTo(5.7f, 7.09f);
        r12.lineTo(8.54f, 12.0f);
        r12.lineToRelative(1.15f, 2.0f);
        r12.lineTo(4.26f, 14.0f);
        r12.curveTo(4.1f, 13.36f, 4.0f, 12.69f, 4.0f, 12.0f);
        r12.curveToRelative(0.0f, -1.85f, 0.64f, -3.55f, 1.7f, -4.91f);
        r12.close();
        r12.moveTo(4.59f, 15.0f);
        r12.horizontalLineToRelative(7.98f);
        r12.lineToRelative(-2.71f, 4.7f);
        r12.curveToRelative(-2.4f, -0.67f, -4.34f, -2.42f, -5.27f, -4.7f);
        r12.close();
        r12.moveTo(10.9f, 19.91f);
        r12.lineTo(14.89f, 13.0f);
        r12.lineToRelative(2.72f, 4.7f);
        r12.curveTo(16.16f, 19.12f, 14.18f, 20.0f, 12.0f, 20.0f);
        r12.curveToRelative(-0.38f, 0.0f, -0.74f, -0.04f, -1.1f, -0.09f);
        r12.close();
        r12.moveTo(18.3f, 16.91f);
        r12.lineToRelative(-4.0f, -6.91f);
        r12.horizontalLineToRelative(5.43f);
        r12.curveToRelative(0.17f, 0.64f, 0.27f, 1.31f, 0.27f, 2.0f);
        r12.curveToRelative(0.0f, 1.85f, -0.64f, 3.55f, -1.7f, 4.91f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _camera = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
