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

/* JADX INFO: compiled from: Water.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_water", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Water", "Landroidx/compose/material/icons/Icons$Rounded;", "getWater", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class WaterKt {
    private static ImageVector _water;

    static {
    }

    public static final ImageVector getWater(Icons.Rounded r19) {
        ImageVector r0 = _water;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Water", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.98f, 14.0f);
        r12.horizontalLineTo(22.0f);
        r12.horizontalLineTo(21.98f);
        r12.close();
        r12.moveTo(5.35f, 13.0f);
        r12.curveToRelative(1.19f, 0.0f, 1.42f, 1.0f, 3.33f, 1.0f);
        r12.curveToRelative(1.95f, 0.0f, 2.09f, -1.0f, 3.33f, -1.0f);
        r12.curveToRelative(1.19f, 0.0f, 1.42f, 1.0f, 3.33f, 1.0f);
        r12.curveToRelative(1.95f, 0.0f, 2.09f, -1.0f, 3.33f, -1.0f);
        r12.curveToRelative(0.93f, 0.0f, 1.05f, 0.45f, 2.01f, 0.79f);
        r12.curveToRelative(0.63f, 0.22f, 1.3f, -0.24f, 1.3f, -0.91f);
        r12.curveToRelative(0.0f, -0.52f, -0.23f, -0.83f, -0.64f, -0.97f);
        r12.curveToRelative(-0.6f, -0.22f, -1.15f, -0.9f, -2.69f, -0.9f);
        r12.curveToRelative(-1.95f, 0.0f, -2.09f, 1.0f, -3.33f, 1.0f);
        r12.curveToRelative(-1.19f, 0.0f, -1.42f, -1.0f, -3.33f, -1.0f);
        r12.curveToRelative(-1.95f, 0.0f, -2.09f, 1.0f, -3.33f, 1.0f);
        r12.curveToRelative(-1.19f, 0.0f, -1.42f, -1.0f, -3.33f, -1.0f);
        r12.curveToRelative(-1.54f, 0.0f, -2.13f, 0.71f, -2.68f, 0.91f);
        r12.curveTo(2.24f, 12.05f, 2.0f, 12.35f, 2.0f, 12.89f);
        r12.curveToRelative(0.0f, 0.67f, 0.66f, 1.13f, 1.29f, 0.91f);
        r12.curveTo(4.35f, 13.44f, 4.39f, 13.0f, 5.35f, 13.0f);
        r12.close();
        r12.moveTo(18.67f, 15.0f);
        r12.curveToRelative(-1.95f, 0.0f, -2.09f, 1.0f, -3.33f, 1.0f);
        r12.curveToRelative(-1.19f, 0.0f, -1.42f, -1.0f, -3.33f, -1.0f);
        r12.curveToRelative(-1.95f, 0.0f, -2.1f, 1.0f, -3.34f, 1.0f);
        r12.curveToRelative(-1.24f, 0.0f, -1.38f, -1.0f, -3.33f, -1.0f);
        r12.curveToRelative(-1.53f, 0.0f, -2.15f, 0.71f, -2.69f, 0.91f);
        r12.curveTo(2.24f, 16.05f, 2.0f, 16.36f, 2.0f, 16.89f);
        r12.curveToRelative(0.0f, 0.67f, 0.66f, 1.13f, 1.3f, 0.91f);
        r12.curveTo(4.32f, 17.44f, 4.38f, 17.0f, 5.34f, 17.0f);
        r12.curveToRelative(1.24f, 0.0f, 1.38f, 1.0f, 3.33f, 1.0f);
        r12.curveToRelative(1.95f, 0.0f, 2.1f, -1.0f, 3.34f, -1.0f);
        r12.curveToRelative(1.19f, 0.0f, 1.42f, 1.0f, 3.33f, 1.0f);
        r12.curveToRelative(1.94f, 0.0f, 2.09f, -1.0f, 3.33f, -1.0f);
        r12.curveToRelative(0.94f, 0.0f, 1.06f, 0.46f, 2.03f, 0.8f);
        r12.curveToRelative(0.63f, 0.22f, 1.3f, -0.24f, 1.3f, -0.91f);
        r12.curveToRelative(0.0f, -0.53f, -0.24f, -0.83f, -0.65f, -0.98f);
        r12.curveTo(20.82f, 15.72f, 20.21f, 15.0f, 18.67f, 15.0f);
        r12.close();
        r12.moveTo(5.35f, 9.0f);
        r12.curveToRelative(1.19f, 0.0f, 1.42f, 1.0f, 3.33f, 1.0f);
        r12.curveToRelative(1.95f, 0.0f, 2.09f, -1.0f, 3.33f, -1.0f);
        r12.curveToRelative(1.19f, 0.0f, 1.42f, 1.0f, 3.33f, 1.0f);
        r12.curveToRelative(1.95f, 0.0f, 2.09f, -1.0f, 3.33f, -1.0f);
        r12.curveToRelative(0.93f, 0.0f, 1.05f, 0.45f, 2.01f, 0.79f);
        r12.curveToRelative(0.63f, 0.22f, 1.3f, -0.24f, 1.3f, -0.91f);
        r12.curveToRelative(0.0f, -0.52f, -0.23f, -0.83f, -0.64f, -0.97f);
        r12.curveTo(20.74f, 7.68f, 20.19f, 7.0f, 18.65f, 7.0f);
        r12.curveToRelative(-1.95f, 0.0f, -2.09f, 1.0f, -3.33f, 1.0f);
        r12.curveToRelative(-1.19f, 0.0f, -1.42f, -1.0f, -3.33f, -1.0f);
        r12.curveTo(10.04f, 7.0f, 9.9f, 8.0f, 8.66f, 8.0f);
        r12.curveTo(7.47f, 8.0f, 7.24f, 7.0f, 5.33f, 7.0f);
        r12.curveTo(3.79f, 7.0f, 3.2f, 7.71f, 2.65f, 7.91f);
        r12.curveTo(2.24f, 8.05f, 2.0f, 8.35f, 2.0f, 8.89f);
        r12.curveToRelative(0.0f, 0.67f, 0.66f, 1.13f, 1.29f, 0.91f);
        r12.curveTo(4.35f, 9.44f, 4.39f, 9.0f, 5.35f, 9.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _water = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
