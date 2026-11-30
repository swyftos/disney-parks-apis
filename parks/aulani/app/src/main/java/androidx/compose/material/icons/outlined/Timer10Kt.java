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

/* JADX INFO: compiled from: Timer10.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_timer10", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Timer10", "Landroidx/compose/material/icons/Icons$Outlined;", "getTimer10", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class Timer10Kt {
    private static ImageVector _timer10;

    static {
    }

    public static final ImageVector getTimer10(Icons.Outlined r19) {
        ImageVector r0 = _timer10;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Timer10", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(-0.01f, 7.72f);
        r12.lineTo(-0.01f, 9.4f);
        r12.lineToRelative(3.0f, -1.0f);
        r12.lineTo(2.99f, 18.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.lineTo(4.99f, 6.0f);
        r12.horizontalLineToRelative(-0.25f);
        r12.lineTo(-0.01f, 7.72f);
        r12.close();
        r12.moveTo(23.77f, 14.37f);
        r12.curveToRelative(-0.14f, -0.28f, -0.35f, -0.53f, -0.63f, -0.74f);
        r12.curveToRelative(-0.28f, -0.21f, -0.61f, -0.39f, -1.01f, -0.53f);
        r12.reflectiveCurveToRelative(-0.85f, -0.27f, -1.35f, -0.38f);
        r12.curveToRelative(-0.35f, -0.07f, -0.64f, -0.15f, -0.87f, -0.23f);
        r12.curveToRelative(-0.23f, -0.08f, -0.41f, -0.16f, -0.55f, -0.25f);
        r12.reflectiveCurveToRelative(-0.23f, -0.19f, -0.28f, -0.3f);
        r12.curveToRelative(-0.05f, -0.11f, -0.08f, -0.24f, -0.08f, -0.39f);
        r12.curveToRelative(0.0f, -0.14f, 0.03f, -0.28f, 0.09f, -0.41f);
        r12.reflectiveCurveToRelative(0.15f, -0.25f, 0.27f, -0.34f);
        r12.curveToRelative(0.12f, -0.1f, 0.27f, -0.18f, 0.45f, -0.24f);
        r12.reflectiveCurveToRelative(0.4f, -0.09f, 0.64f, -0.09f);
        r12.curveToRelative(0.25f, 0.0f, 0.47f, 0.04f, 0.66f, 0.11f);
        r12.reflectiveCurveToRelative(0.35f, 0.17f, 0.48f, 0.29f);
        r12.reflectiveCurveToRelative(0.22f, 0.26f, 0.29f, 0.42f);
        r12.curveToRelative(0.06f, 0.16f, 0.1f, 0.32f, 0.1f, 0.49f);
        r12.horizontalLineToRelative(1.95f);
        r12.curveToRelative(0.0f, -0.39f, -0.08f, -0.75f, -0.24f, -1.09f);
        r12.reflectiveCurveToRelative(-0.39f, -0.63f, -0.69f, -0.88f);
        r12.curveToRelative(-0.3f, -0.25f, -0.66f, -0.44f, -1.09f, -0.59f);
        r12.curveToRelative(-0.43f, -0.15f, -0.92f, -0.22f, -1.46f, -0.22f);
        r12.curveToRelative(-0.51f, 0.0f, -0.98f, 0.07f, -1.39f, 0.21f);
        r12.reflectiveCurveToRelative(-0.77f, 0.33f, -1.06f, 0.57f);
        r12.curveToRelative(-0.29f, 0.24f, -0.51f, 0.52f, -0.67f, 0.84f);
        r12.curveToRelative(-0.16f, 0.32f, -0.23f, 0.65f, -0.23f, 1.01f);
        r12.reflectiveCurveToRelative(0.08f, 0.69f, 0.23f, 0.96f);
        r12.curveToRelative(0.15f, 0.28f, 0.36f, 0.52f, 0.64f, 0.73f);
        r12.curveToRelative(0.27f, 0.21f, 0.6f, 0.38f, 0.98f, 0.53f);
        r12.curveToRelative(0.38f, 0.14f, 0.81f, 0.26f, 1.27f, 0.36f);
        r12.curveToRelative(0.39f, 0.08f, 0.71f, 0.17f, 0.95f, 0.26f);
        r12.reflectiveCurveToRelative(0.43f, 0.19f, 0.57f, 0.29f);
        r12.curveToRelative(0.13f, 0.1f, 0.22f, 0.22f, 0.27f, 0.34f);
        r12.curveToRelative(0.05f, 0.12f, 0.07f, 0.25f, 0.07f, 0.39f);
        r12.curveToRelative(0.0f, 0.32f, -0.13f, 0.57f, -0.4f, 0.77f);
        r12.reflectiveCurveToRelative(-0.66f, 0.29f, -1.17f, 0.29f);
        r12.curveToRelative(-0.22f, 0.0f, -0.43f, -0.02f, -0.64f, -0.08f);
        r12.curveToRelative(-0.21f, -0.05f, -0.4f, -0.13f, -0.56f, -0.24f);
        r12.curveToRelative(-0.17f, -0.11f, -0.3f, -0.26f, -0.41f, -0.44f);
        r12.curveToRelative(-0.11f, -0.18f, -0.17f, -0.41f, -0.18f, -0.67f);
        r12.horizontalLineToRelative(-1.89f);
        r12.curveToRelative(0.0f, 0.36f, 0.08f, 0.71f, 0.24f, 1.05f);
        r12.reflectiveCurveToRelative(0.39f, 0.65f, 0.7f, 0.93f);
        r12.curveToRelative(0.31f, 0.27f, 0.69f, 0.49f, 1.15f, 0.66f);
        r12.reflectiveCurveToRelative(0.98f, 0.25f, 1.58f, 0.25f);
        r12.curveToRelative(0.53f, 0.0f, 1.01f, -0.06f, 1.44f, -0.19f);
        r12.curveToRelative(0.43f, -0.13f, 0.8f, -0.31f, 1.11f, -0.54f);
        r12.curveToRelative(0.31f, -0.23f, 0.54f, -0.51f, 0.71f, -0.83f);
        r12.curveToRelative(0.17f, -0.32f, 0.25f, -0.67f, 0.25f, -1.06f);
        r12.curveToRelative(-0.02f, -0.4f, -0.09f, -0.74f, -0.24f, -1.02f);
        r12.close();
        r12.moveTo(13.81f, 7.05f);
        r12.curveToRelative(-0.34f, -0.4f, -0.75f, -0.7f, -1.23f, -0.88f);
        r12.curveToRelative(-0.47f, -0.18f, -1.01f, -0.27f, -1.59f, -0.27f);
        r12.reflectiveCurveToRelative(-1.11f, 0.09f, -1.59f, 0.27f);
        r12.curveToRelative(-0.48f, 0.18f, -0.89f, 0.47f, -1.23f, 0.88f);
        r12.curveToRelative(-0.34f, 0.41f, -0.6f, 0.93f, -0.79f, 1.59f);
        r12.curveToRelative(-0.18f, 0.65f, -0.28f, 1.45f, -0.28f, 2.39f);
        r12.verticalLineToRelative(1.92f);
        r12.curveToRelative(0.0f, 0.94f, 0.09f, 1.74f, 0.28f, 2.39f);
        r12.curveToRelative(0.19f, 0.66f, 0.45f, 1.19f, 0.8f, 1.6f);
        r12.curveToRelative(0.34f, 0.41f, 0.75f, 0.71f, 1.23f, 0.89f);
        r12.reflectiveCurveToRelative(1.01f, 0.28f, 1.59f, 0.28f);
        r12.curveToRelative(0.59f, 0.0f, 1.12f, -0.09f, 1.59f, -0.28f);
        r12.curveToRelative(0.48f, -0.18f, 0.88f, -0.48f, 1.22f, -0.89f);
        r12.reflectiveCurveToRelative(0.6f, -0.94f, 0.78f, -1.6f);
        r12.curveToRelative(0.18f, -0.65f, 0.28f, -1.45f, 0.28f, -2.39f);
        r12.verticalLineToRelative(-1.92f);
        r12.curveToRelative(0.0f, -0.94f, -0.09f, -1.74f, -0.28f, -2.39f);
        r12.curveToRelative(-0.18f, -0.66f, -0.44f, -1.19f, -0.78f, -1.59f);
        r12.close();
        r12.moveTo(12.89f, 13.22f);
        r12.curveToRelative(0.0f, 0.6f, -0.04f, 1.11f, -0.12f, 1.53f);
        r12.reflectiveCurveToRelative(-0.2f, 0.76f, -0.36f, 1.02f);
        r12.curveToRelative(-0.16f, 0.26f, -0.36f, 0.45f, -0.59f, 0.57f);
        r12.curveToRelative(-0.23f, 0.12f, -0.51f, 0.18f, -0.82f, 0.18f);
        r12.curveToRelative(-0.3f, 0.0f, -0.58f, -0.06f, -0.82f, -0.18f);
        r12.reflectiveCurveToRelative(-0.44f, -0.31f, -0.6f, -0.57f);
        r12.curveToRelative(-0.16f, -0.26f, -0.29f, -0.6f, -0.38f, -1.02f);
        r12.reflectiveCurveToRelative(-0.13f, -0.93f, -0.13f, -1.53f);
        r12.verticalLineToRelative(-2.5f);
        r12.curveToRelative(0.0f, -0.6f, 0.04f, -1.11f, 0.13f, -1.52f);
        r12.reflectiveCurveToRelative(0.21f, -0.74f, 0.38f, -1.0f);
        r12.curveToRelative(0.16f, -0.25f, 0.36f, -0.43f, 0.6f, -0.55f);
        r12.curveToRelative(0.24f, -0.11f, 0.51f, -0.17f, 0.81f, -0.17f);
        r12.curveToRelative(0.31f, 0.0f, 0.58f, 0.06f, 0.81f, 0.17f);
        r12.curveToRelative(0.24f, 0.11f, 0.44f, 0.29f, 0.6f, 0.55f);
        r12.curveToRelative(0.16f, 0.25f, 0.29f, 0.58f, 0.37f, 0.99f);
        r12.reflectiveCurveToRelative(0.13f, 0.92f, 0.13f, 1.52f);
        r12.verticalLineToRelative(2.51f);
        r12.horizontalLineToRelative(-0.01f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _timer10 = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
