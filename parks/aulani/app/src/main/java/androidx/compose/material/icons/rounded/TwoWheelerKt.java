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

/* JADX INFO: compiled from: TwoWheeler.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_twoWheeler", "Landroidx/compose/ui/graphics/vector/ImageVector;", "TwoWheeler", "Landroidx/compose/material/icons/Icons$Rounded;", "getTwoWheeler", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TwoWheelerKt {
    private static ImageVector _twoWheeler;

    static {
    }

    public static final ImageVector getTwoWheeler(Icons.Rounded r19) {
        ImageVector r0 = _twoWheeler;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.TwoWheeler", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.0f, 11.0f);
        r12.curveToRelative(-0.18f, 0.0f, -0.36f, 0.03f, -0.53f, 0.05f);
        r12.lineTo(17.41f, 9.0f);
        r12.horizontalLineTo(19.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineTo(7.62f);
        r12.curveToRelative(0.0f, -0.74f, -0.78f, -1.23f, -1.45f, -0.89f);
        r12.lineToRelative(-2.28f, 1.14f);
        r12.lineToRelative(-2.57f, -2.57f);
        r12.curveTo(13.52f, 5.11f, 13.26f, 5.0f, 13.0f, 5.0f);
        r12.horizontalLineToRelative(-3.0f);
        r12.curveTo(9.45f, 5.0f, 9.0f, 5.45f, 9.0f, 6.0f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(2.17f);
        r12.curveToRelative(0.27f, 0.0f, 0.52f, 0.11f, 0.71f, 0.29f);
        r12.lineTo(14.59f, 9.0f);
        r12.horizontalLineToRelative(-3.35f);
        r12.curveToRelative(-0.16f, 0.0f, -0.31f, 0.04f, -0.45f, 0.11f);
        r12.lineToRelative(-3.14f, 1.57f);
        r12.curveToRelative(-0.38f, 0.19f, -0.85f, 0.12f, -1.15f, -0.19f);
        r12.lineToRelative(-1.2f, -1.2f);
        r12.curveTo(5.11f, 9.11f, 4.85f, 9.0f, 4.59f, 9.0f);
        r12.horizontalLineTo(1.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(3.0f);
        r12.curveToRelative(-2.52f, 0.0f, -4.49f, 2.32f, -3.89f, 4.94f);
        r12.curveToRelative(0.33f, 1.45f, 1.5f, 2.62f, 2.95f, 2.95f);
        r12.curveTo(5.68f, 19.49f, 8.0f, 17.52f, 8.0f, 15.0f);
        r12.lineToRelative(1.41f, 1.41f);
        r12.curveTo(9.79f, 16.79f, 10.3f, 17.0f, 10.83f, 17.0f);
        r12.horizontalLineToRelative(1.01f);
        r12.curveToRelative(0.72f, 0.0f, 1.38f, -0.38f, 1.74f, -1.01f);
        r12.lineToRelative(2.91f, -5.09f);
        r12.lineToRelative(1.01f, 1.01f);
        r12.curveToRelative(-1.13f, 0.91f, -1.76f, 2.41f, -1.38f, 4.05f);
        r12.curveToRelative(0.34f, 1.44f, 1.51f, 2.61f, 2.95f, 2.94f);
        r12.curveTo(21.68f, 19.49f, 24.0f, 17.51f, 24.0f, 15.0f);
        r12.curveTo(24.0f, 12.79f, 22.21f, 11.0f, 20.0f, 11.0f);
        r12.close();
        r12.moveTo(4.0f, 17.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        r12.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        r12.curveTo(6.0f, 16.1f, 5.1f, 17.0f, 4.0f, 17.0f);
        r12.close();
        r12.moveTo(20.0f, 17.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        r12.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(2.0f, 0.9f, 2.0f, 2.0f);
        r12.curveTo(22.0f, 16.1f, 21.1f, 17.0f, 20.0f, 17.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _twoWheeler = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
