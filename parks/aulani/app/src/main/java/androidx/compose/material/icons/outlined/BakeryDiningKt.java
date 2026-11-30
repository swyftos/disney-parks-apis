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

/* JADX INFO: compiled from: BakeryDining.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_bakeryDining", "Landroidx/compose/ui/graphics/vector/ImageVector;", "BakeryDining", "Landroidx/compose/material/icons/Icons$Outlined;", "getBakeryDining", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BakeryDiningKt {
    private static ImageVector _bakeryDining;

    static {
    }

    public static final ImageVector getBakeryDining(Icons.Outlined r19) {
        ImageVector r0 = _bakeryDining;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.BakeryDining", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.5f, 10.94f);
        r12.curveToRelative(0.13f, -0.32f, 0.1f, -0.23f, 0.15f, -0.39f);
        r12.curveToRelative(0.3f, -1.21f, -0.34f, -2.47f, -1.5f, -2.93f);
        r12.lineToRelative(-2.01f, -0.8f);
        r12.curveToRelative(-0.46f, -0.18f, -0.95f, -0.21f, -1.41f, -0.12f);
        r12.curveToRelative(-0.11f, -0.33f, -0.29f, -0.63f, -0.52f, -0.89f);
        r12.curveTo(14.73f, 5.29f, 14.06f, 5.0f, 13.36f, 5.0f);
        r12.horizontalLineToRelative(-2.71f);
        r12.curveTo(9.94f, 5.0f, 9.27f, 5.29f, 8.8f, 5.81f);
        r12.curveTo(8.56f, 6.07f, 8.38f, 6.37f, 8.27f, 6.69f);
        r12.curveTo(7.81f, 6.6f, 7.32f, 6.63f, 6.86f, 6.81f);
        r12.lineToRelative(-2.01f, 0.8f);
        r12.curveToRelative(-1.16f, 0.46f, -1.8f, 1.72f, -1.5f, 2.93f);
        r12.lineToRelative(0.15f, 0.38f);
        r12.curveTo(1.1f, 15.55f, 1.0f, 15.55f, 1.0f, 16.38f);
        r12.curveToRelative(0.0f, 0.91f, 0.46f, 1.74f, 1.24f, 2.22f);
        r12.curveToRelative(1.42f, 0.88f, 2.49f, 0.14f, 4.0f, -0.61f);
        r12.horizontalLineToRelative(11.53f);
        r12.curveToRelative(1.52f, 0.76f, 1.86f, 1.01f, 2.63f, 1.01f);
        r12.curveToRelative(1.0f, 0.0f, 2.61f, -0.77f, 2.61f, -2.61f);
        r12.curveTo(23.0f, 15.54f, 22.88f, 15.51f, 20.5f, 10.94f);
        r12.close();
        r12.moveTo(20.12f, 16.93f);
        r12.lineToRelative(-1.68f, -0.84f);
        r12.lineToRelative(1.08f, -2.7f);
        r12.lineToRelative(1.41f, 2.71f);
        r12.curveTo(21.21f, 16.63f, 20.64f, 17.19f, 20.12f, 16.93f);
        r12.close();
        r12.moveTo(15.09f, 15.99f);
        r12.lineToRelative(0.62f, -6.9f);
        r12.curveToRelative(0.03f, -0.33f, 0.37f, -0.54f, 0.68f, -0.42f);
        r12.lineToRelative(2.01f, 0.8f);
        r12.curveToRelative(0.22f, 0.09f, 0.34f, 0.31f, 0.31f, 0.54f);
        r12.lineToRelative(-2.4f, 5.98f);
        r12.horizontalLineTo(15.09f);
        r12.close();
        r12.moveTo(7.68f, 15.99f);
        r12.lineToRelative(-2.4f, -5.98f);
        r12.curveTo(5.25f, 9.78f, 5.37f, 9.56f, 5.59f, 9.47f);
        r12.lineToRelative(2.01f, -0.8f);
        r12.curveToRelative(0.31f, -0.12f, 0.65f, 0.08f, 0.68f, 0.42f);
        r12.lineToRelative(0.62f, 6.9f);
        r12.horizontalLineTo(7.68f);
        r12.close();
        r12.moveTo(3.07f, 16.1f);
        r12.lineToRelative(1.41f, -2.72f);
        r12.lineToRelative(1.08f, 2.71f);
        r12.lineToRelative(-1.68f, 0.84f);
        r12.curveTo(3.36f, 17.19f, 2.79f, 16.63f, 3.07f, 16.1f);
        r12.close();
        r12.moveTo(10.15f, 7.54f);
        r12.curveToRelative(-0.03f, -0.31f, 0.23f, -0.54f, 0.5f, -0.54f);
        r12.horizontalLineToRelative(2.71f);
        r12.curveToRelative(0.27f, 0.0f, 0.53f, 0.23f, 0.5f, 0.54f);
        r12.lineToRelative(-0.77f, 8.45f);
        r12.horizontalLineToRelative(-2.17f);
        r12.lineTo(10.15f, 7.54f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _bakeryDining = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
