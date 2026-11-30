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

/* JADX INFO: compiled from: _3dRotation.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"__3dRotation", "Landroidx/compose/ui/graphics/vector/ImageVector;", "_3dRotation", "Landroidx/compose/material/icons/Icons$Rounded;", "get_3dRotation", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class _3dRotationKt {
    private static ImageVector __3dRotation;

    static {
    }

    public static final ImageVector get_3dRotation(Icons.Rounded r19) {
        ImageVector r0 = __3dRotation;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded._3dRotation", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(8.41f, 14.96f);
        r12.curveToRelative(-0.19f, 0.0f, -0.37f, -0.03f, -0.52f, -0.08f);
        r12.curveToRelative(-0.16f, -0.06f, -0.29f, -0.13f, -0.4f, -0.24f);
        r12.curveToRelative(-0.11f, -0.1f, -0.2f, -0.22f, -0.26f, -0.37f);
        r12.curveToRelative(-0.06f, -0.14f, -0.09f, -0.3f, -0.09f, -0.47f);
        r12.horizontalLineToRelative(-1.3f);
        r12.curveToRelative(0.0f, 0.36f, 0.07f, 0.68f, 0.21f, 0.95f);
        r12.curveToRelative(0.14f, 0.27f, 0.33f, 0.5f, 0.56f, 0.69f);
        r12.curveToRelative(0.24f, 0.18f, 0.51f, 0.32f, 0.82f, 0.41f);
        r12.curveToRelative(0.3f, 0.1f, 0.62f, 0.15f, 0.96f, 0.15f);
        r12.curveToRelative(0.37f, 0.0f, 0.72f, -0.05f, 1.03f, -0.15f);
        r12.curveToRelative(0.32f, -0.1f, 0.6f, -0.25f, 0.83f, -0.44f);
        r12.reflectiveCurveToRelative(0.42f, -0.43f, 0.55f, -0.72f);
        r12.reflectiveCurveToRelative(0.2f, -0.61f, 0.2f, -0.97f);
        r12.curveToRelative(0.0f, -0.19f, -0.02f, -0.38f, -0.07f, -0.56f);
        r12.curveToRelative(-0.05f, -0.18f, -0.12f, -0.35f, -0.23f, -0.51f);
        r12.curveToRelative(-0.1f, -0.16f, -0.24f, -0.3f, -0.4f, -0.43f);
        r12.curveToRelative(-0.17f, -0.13f, -0.37f, -0.23f, -0.61f, -0.31f);
        r12.curveToRelative(0.2f, -0.09f, 0.37f, -0.2f, 0.52f, -0.33f);
        r12.curveToRelative(0.15f, -0.13f, 0.27f, -0.27f, 0.37f, -0.42f);
        r12.curveToRelative(0.1f, -0.15f, 0.17f, -0.3f, 0.22f, -0.46f);
        r12.reflectiveCurveToRelative(0.07f, -0.32f, 0.07f, -0.48f);
        r12.curveToRelative(0.0f, -0.36f, -0.06f, -0.68f, -0.18f, -0.96f);
        r12.reflectiveCurveToRelative(-0.29f, -0.51f, -0.51f, -0.69f);
        r12.curveToRelative(-0.2f, -0.19f, -0.47f, -0.33f, -0.77f, -0.43f);
        r12.curveTo(9.1f, 8.05f, 8.76f, 8.0f, 8.39f, 8.0f);
        r12.curveToRelative(-0.36f, 0.0f, -0.69f, 0.05f, -1.0f, 0.16f);
        r12.curveToRelative(-0.3f, 0.11f, -0.57f, 0.26f, -0.79f, 0.45f);
        r12.curveToRelative(-0.21f, 0.19f, -0.38f, 0.41f, -0.51f, 0.67f);
        r12.curveToRelative(-0.12f, 0.26f, -0.18f, 0.54f, -0.18f, 0.85f);
        r12.horizontalLineToRelative(1.3f);
        r12.curveToRelative(0.0f, -0.17f, 0.03f, -0.32f, 0.09f, -0.45f);
        r12.reflectiveCurveToRelative(0.14f, -0.25f, 0.25f, -0.34f);
        r12.reflectiveCurveToRelative(0.23f, -0.17f, 0.38f, -0.22f);
        r12.reflectiveCurveToRelative(0.3f, -0.08f, 0.48f, -0.08f);
        r12.curveToRelative(0.4f, 0.0f, 0.7f, 0.1f, 0.89f, 0.31f);
        r12.curveToRelative(0.19f, 0.2f, 0.29f, 0.49f, 0.29f, 0.86f);
        r12.curveToRelative(0.0f, 0.18f, -0.03f, 0.34f, -0.08f, 0.49f);
        r12.reflectiveCurveToRelative(-0.14f, 0.27f, -0.25f, 0.37f);
        r12.curveToRelative(-0.11f, 0.1f, -0.25f, 0.18f, -0.41f, 0.24f);
        r12.curveToRelative(-0.16f, 0.06f, -0.36f, 0.09f, -0.58f, 0.09f);
        r12.lineTo(7.5f, 11.4f);
        r12.verticalLineToRelative(1.03f);
        r12.horizontalLineToRelative(0.77f);
        r12.curveToRelative(0.22f, 0.0f, 0.42f, 0.02f, 0.6f, 0.07f);
        r12.reflectiveCurveToRelative(0.33f, 0.13f, 0.45f, 0.23f);
        r12.curveToRelative(0.12f, 0.11f, 0.22f, 0.24f, 0.29f, 0.4f);
        r12.reflectiveCurveToRelative(0.1f, 0.35f, 0.1f, 0.57f);
        r12.curveToRelative(0.0f, 0.41f, -0.12f, 0.72f, -0.35f, 0.93f);
        r12.curveToRelative(-0.23f, 0.23f, -0.55f, 0.33f, -0.95f, 0.33f);
        r12.close();
        r12.moveTo(17.71f, 10.24f);
        r12.curveToRelative(-0.18f, -0.47f, -0.43f, -0.87f, -0.75f, -1.2f);
        r12.curveToRelative(-0.32f, -0.33f, -0.7f, -0.59f, -1.14f, -0.77f);
        r12.curveToRelative(-0.43f, -0.18f, -0.92f, -0.27f, -1.46f, -0.27f);
        r12.lineTo(12.0f, 8.0f);
        r12.verticalLineToRelative(8.0f);
        r12.horizontalLineToRelative(2.3f);
        r12.curveToRelative(0.55f, 0.0f, 1.06f, -0.09f, 1.51f, -0.27f);
        r12.reflectiveCurveToRelative(0.84f, -0.43f, 1.16f, -0.76f);
        r12.curveToRelative(0.32f, -0.33f, 0.57f, -0.73f, 0.74f, -1.19f);
        r12.curveToRelative(0.17f, -0.47f, 0.26f, -0.99f, 0.26f, -1.57f);
        r12.verticalLineToRelative(-0.4f);
        r12.curveToRelative(0.0f, -0.58f, -0.09f, -1.1f, -0.26f, -1.57f);
        r12.close();
        r12.moveTo(16.58f, 12.2f);
        r12.curveToRelative(0.0f, 0.42f, -0.05f, 0.79f, -0.14f, 1.13f);
        r12.curveToRelative(-0.1f, 0.33f, -0.24f, 0.62f, -0.43f, 0.85f);
        r12.reflectiveCurveToRelative(-0.43f, 0.41f, -0.71f, 0.53f);
        r12.curveToRelative(-0.29f, 0.12f, -0.62f, 0.18f, -0.99f, 0.18f);
        r12.horizontalLineToRelative(-0.91f);
        r12.lineTo(13.4f, 9.11f);
        r12.horizontalLineToRelative(0.97f);
        r12.curveToRelative(0.72f, 0.0f, 1.27f, 0.23f, 1.64f, 0.69f);
        r12.curveToRelative(0.38f, 0.46f, 0.57f, 1.12f, 0.57f, 1.99f);
        r12.verticalLineToRelative(0.41f);
        r12.close();
        r12.moveTo(15.15f, 3.84f);
        r12.lineToRelative(1.33f, -1.33f);
        r12.curveToRelative(3.09f, 1.46f, 5.34f, 4.37f, 5.89f, 7.86f);
        r12.curveToRelative(0.06f, 0.41f, 0.44f, 0.69f, 0.86f, 0.62f);
        r12.curveToRelative(0.41f, -0.06f, 0.69f, -0.45f, 0.62f, -0.86f);
        r12.curveToRelative(-0.6f, -3.81f, -2.96f, -7.01f, -6.24f, -8.75f);
        r12.curveTo(15.94f, 0.49f, 13.78f, -0.13f, 11.34f, 0.02f);
        r12.lineToRelative(3.81f, 3.82f);
        r12.close();
        r12.moveTo(8.85f, 20.15f);
        r12.lineToRelative(-1.33f, 1.33f);
        r12.curveToRelative(-3.09f, -1.46f, -5.34f, -4.37f, -5.89f, -7.86f);
        r12.curveToRelative(-0.06f, -0.41f, -0.44f, -0.69f, -0.86f, -0.62f);
        r12.curveToRelative(-0.41f, 0.06f, -0.69f, 0.45f, -0.62f, 0.86f);
        r12.curveToRelative(0.6f, 3.81f, 2.96f, 7.01f, 6.24f, 8.75f);
        r12.curveToRelative(1.67f, 0.89f, 3.83f, 1.51f, 6.27f, 1.36f);
        r12.lineToRelative(-3.81f, -3.82f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        __3dRotation = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
