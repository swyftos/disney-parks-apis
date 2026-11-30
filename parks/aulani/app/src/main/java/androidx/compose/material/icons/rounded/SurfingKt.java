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

/* JADX INFO: compiled from: Surfing.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_surfing", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Surfing", "Landroidx/compose/material/icons/Icons$Rounded;", "getSurfing", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SurfingKt {
    private static ImageVector _surfing;

    static {
    }

    public static final ImageVector getSurfing(Icons.Rounded r19) {
        ImageVector r0 = _surfing;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Surfing", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(17.0f, 1.5f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        r12.reflectiveCurveToRelative(0.9f, 2.0f, 2.0f, 2.0f);
        r12.reflectiveCurveToRelative(2.0f, -0.9f, 2.0f, -2.0f);
        r12.reflectiveCurveTo(18.1f, 1.5f, 17.0f, 1.5f);
        r12.close();
        r12.moveTo(22.0f, 22.0f);
        r12.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(-1.03f, 0.0f, -2.05f, -0.25f, -3.0f, -0.75f);
        r12.curveToRelative(-1.92f, 1.02f, -4.18f, 1.0f, -6.09f, -0.05f);
        r12.curveToRelative(-1.79f, 0.87f, -3.92f, 0.98f, -5.58f, -0.14f);
        r12.curveTo(5.3f, 22.69f, 4.15f, 23.0f, 3.0f, 23.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(0.87f, 0.0f, 1.73f, -0.24f, 2.53f, -0.7f);
        r12.curveToRelative(0.29f, -0.16f, 0.65f, -0.17f, 0.94f, 0.0f);
        r12.curveToRelative(1.59f, 0.9f, 3.48f, 0.9f, 5.06f, 0.0f);
        r12.curveToRelative(0.29f, -0.16f, 0.65f, -0.16f, 0.94f, 0.0f);
        r12.curveToRelative(1.59f, 0.9f, 3.48f, 0.9f, 5.06f, 0.0f);
        r12.curveToRelative(0.29f, -0.16f, 0.65f, -0.16f, 0.94f, 0.0f);
        r12.curveTo(19.27f, 20.76f, 20.13f, 21.0f, 21.0f, 21.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveTo(21.55f, 21.0f, 22.0f, 21.45f, 22.0f, 22.0f);
        r12.close();
        r12.moveTo(8.04f, 18.86f);
        r12.curveTo(8.35f, 18.95f, 8.67f, 19.0f, 9.0f, 19.0f);
        r12.curveToRelative(0.9f, 0.0f, 1.72f, -0.37f, 2.39f, -0.91f);
        r12.curveToRelative(0.35f, -0.28f, 0.87f, -0.28f, 1.22f, 0.0f);
        r12.curveTo(13.28f, 18.63f, 14.1f, 19.0f, 15.0f, 19.0f);
        r12.reflectiveCurveToRelative(1.72f, -0.37f, 2.39f, -0.91f);
        r12.curveToRelative(0.03f, -0.03f, 0.07f, -0.05f, 0.11f, -0.07f);
        r12.curveToRelative(-0.46f, -0.39f, -0.97f, -0.79f, -1.5f, -1.17f);
        r12.verticalLineToRelative(-2.87f);
        r12.curveToRelative(0.0f, -0.61f, -0.28f, -1.19f, -0.77f, -1.57f);
        r12.lineTo(12.17f, 10.0f);
        r12.lineToRelative(2.25f, -1.52f);
        r12.curveToRelative(1.03f, 1.79f, 2.82f, 3.08f, 4.93f, 3.43f);
        r12.curveToRelative(0.6f, 0.1f, 1.14f, -0.39f, 1.14f, -1.0f);
        r12.curveToRelative(0.0f, -0.49f, -0.36f, -0.9f, -0.84f, -0.98f);
        r12.curveToRelative(-1.5f, -0.25f, -2.78f, -1.18f, -3.51f, -2.46f);
        r12.lineToRelative(-0.88f, -1.55f);
        r12.curveToRelative(-0.29f, -0.52f, -0.77f, -0.8f, -1.22f, -0.89f);
        r12.lineTo(9.31f, 4.15f);
        r12.curveToRelative(-0.52f, -0.1f, -1.06f, 0.02f, -1.5f, 0.32f);
        r12.lineTo(5.82f, 5.83f);
        r12.curveTo(5.37f, 6.15f, 5.25f, 6.77f, 5.56f, 7.22f);
        r12.curveTo(5.88f, 7.68f, 6.5f, 7.8f, 6.96f, 7.49f);
        r12.lineToRelative(1.99f, -1.37f);
        r12.lineToRelative(2.0f, 0.37f);
        r12.lineTo(8.8f, 7.94f);
        r12.curveTo(8.2f, 8.35f, 7.91f, 9.06f, 8.03f, 9.73f);
        r12.lineToRelative(0.52f, 3.1f);
        r12.curveTo(7.13f, 12.31f, 5.83f, 12.0f, 4.85f, 12.0f);
        r12.curveTo(4.01f, 12.0f, 3.0f, 12.25f, 3.0f, 13.28f);
        r12.curveTo(3.0f, 14.72f, 5.19f, 16.9f, 8.04f, 18.86f);
        r12.close();
        r12.moveTo(14.0f, 14.0f);
        r12.verticalLineToRelative(1.5f);
        r12.curveToRelative(-0.78f, -0.48f, -2.34f, -1.33f, -3.26f, -1.75f);
        r12.lineTo(10.3f, 11.1f);
        r12.lineTo(14.0f, 14.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _surfing = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
