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

/* JADX INFO: compiled from: FlipCameraIos.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_flipCameraIos", "Landroidx/compose/ui/graphics/vector/ImageVector;", "FlipCameraIos", "Landroidx/compose/material/icons/Icons$Rounded;", "getFlipCameraIos", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FlipCameraIosKt {
    private static ImageVector _flipCameraIos;

    static {
    }

    public static final ImageVector getFlipCameraIos(Icons.Rounded r19) {
        ImageVector r0 = _flipCameraIos;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.FlipCameraIos", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.0f, 5.0f);
        r12.horizontalLineToRelative(-3.17f);
        r12.lineToRelative(-1.24f, -1.35f);
        r12.curveTo(15.22f, 3.24f, 14.68f, 3.0f, 14.12f, 3.0f);
        r12.horizontalLineTo(9.88f);
        r12.curveToRelative(-0.56f, 0.0f, -1.1f, 0.24f, -1.48f, 0.65f);
        r12.lineTo(7.17f, 5.0f);
        r12.horizontalLineTo(4.0f);
        r12.curveTo(2.9f, 5.0f, 2.0f, 5.9f, 2.0f, 7.0f);
        r12.verticalLineToRelative(12.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(16.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineTo(7.0f);
        r12.curveTo(22.0f, 5.9f, 21.1f, 5.0f, 20.0f, 5.0f);
        r12.close();
        r12.moveTo(13.67f, 17.7f);
        r12.curveTo(13.15f, 17.89f, 12.59f, 18.0f, 12.0f, 18.0f);
        r12.curveToRelative(-2.76f, 0.0f, -5.0f, -2.24f, -5.0f, -5.0f);
        r12.horizontalLineTo(5.0f);
        r12.lineToRelative(2.5f, -2.5f);
        r12.lineTo(10.0f, 13.0f);
        r12.horizontalLineTo(8.0f);
        r12.curveToRelative(0.0f, 2.21f, 1.79f, 4.0f, 4.0f, 4.0f);
        r12.curveToRelative(0.46f, 0.0f, 0.91f, -0.08f, 1.32f, -0.23f);
        r12.curveToRelative(0.19f, -0.07f, 0.39f, -0.03f, 0.53f, 0.11f);
        r12.curveTo(14.11f, 17.14f, 14.01f, 17.57f, 13.67f, 17.7f);
        r12.close();
        r12.moveTo(16.5f, 15.5f);
        r12.lineTo(14.0f, 13.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.curveToRelative(0.0f, -2.21f, -1.79f, -4.0f, -4.0f, -4.0f);
        r12.curveToRelative(-0.46f, 0.0f, -0.91f, 0.08f, -1.32f, 0.23f);
        r12.curveToRelative(-0.19f, 0.07f, -0.39f, 0.03f, -0.53f, -0.11f);
        r12.curveTo(9.89f, 8.86f, 9.99f, 8.43f, 10.33f, 8.3f);
        r12.curveTo(10.85f, 8.11f, 11.41f, 8.0f, 12.0f, 8.0f);
        r12.curveToRelative(2.76f, 0.0f, 5.0f, 2.24f, 5.0f, 5.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.lineTo(16.5f, 15.5f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _flipCameraIos = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
