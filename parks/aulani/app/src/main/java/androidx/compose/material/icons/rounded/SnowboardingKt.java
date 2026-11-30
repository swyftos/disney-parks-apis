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

/* JADX INFO: compiled from: Snowboarding.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_snowboarding", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Snowboarding", "Landroidx/compose/material/icons/Icons$Rounded;", "getSnowboarding", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SnowboardingKt {
    private static ImageVector _snowboarding;

    static {
    }

    public static final ImageVector getSnowboarding(Icons.Rounded r19) {
        ImageVector r0 = _snowboarding;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Snowboarding", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(14.0f, 3.0f);
        r12.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(2.0f, 0.9f, 2.0f, 2.0f);
        r12.curveToRelative(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        r12.reflectiveCurveTo(14.0f, 4.1f, 14.0f, 3.0f);
        r12.close();
        r12.moveTo(6.35f, 9.53f);
        r12.curveToRelative(0.47f, 0.29f, 1.09f, 0.15f, 1.38f, -0.32f);
        r12.lineTo(9.1f, 7.0f);
        r12.horizontalLineToRelative(2.35f);
        r12.lineToRelative(-2.51f, 3.99f);
        r12.curveToRelative(-0.28f, 0.45f, -0.37f, 1.0f, -0.25f, 1.52f);
        r12.lineTo(9.5f, 16.0f);
        r12.lineTo(6.0f, 18.35f);
        r12.lineToRelative(-0.47f, -0.1f);
        r12.curveToRelative(-0.96f, -0.2f, -1.71f, -0.85f, -2.1f, -1.67f);
        r12.curveToRelative(-0.1f, -0.21f, -0.28f, -0.37f, -0.51f, -0.42f);
        r12.curveToRelative(-0.43f, -0.09f, -0.82f, 0.2f, -0.9f, 0.58f);
        r12.curveTo(1.98f, 16.88f, 2.0f, 17.05f, 2.07f, 17.2f);
        r12.curveToRelative(0.58f, 1.24f, 1.71f, 2.2f, 3.15f, 2.51f);
        r12.lineToRelative(12.63f, 2.69f);
        r12.curveToRelative(1.44f, 0.31f, 2.86f, -0.11f, 3.9f, -1.01f);
        r12.curveToRelative(0.13f, -0.11f, 0.21f, -0.26f, 0.24f, -0.41f);
        r12.curveToRelative(0.08f, -0.38f, -0.16f, -0.8f, -0.59f, -0.89f);
        r12.curveToRelative(-0.23f, -0.05f, -0.46f, 0.02f, -0.64f, 0.17f);
        r12.curveToRelative(-0.69f, 0.6f, -1.64f, 0.88f, -2.6f, 0.67f);
        r12.lineTo(17.0f, 20.69f);
        r12.lineToRelative(-0.88f, -5.43f);
        r12.curveToRelative(-0.08f, -0.49f, -0.34f, -0.93f, -0.72f, -1.24f);
        r12.lineToRelative(-2.72f, -2.19f);
        r12.lineToRelative(1.8f, -2.89f);
        r12.curveToRelative(0.96f, 1.53f, 2.54f, 2.64f, 4.39f, 2.96f);
        r12.curveToRelative(0.6f, 0.11f, 1.13f, -0.39f, 1.13f, -1.0f);
        r12.curveToRelative(0.0f, -0.48f, -0.35f, -0.89f, -0.83f, -0.98f);
        r12.curveToRelative(-1.49f, -0.28f, -2.72f, -1.29f, -3.3f, -2.64f);
        r12.lineToRelative(-0.52f, -1.21f);
        r12.curveTo(15.16f, 5.64f, 14.61f, 5.0f, 13.7f, 5.0f);
        r12.horizontalLineTo(9.11f);
        r12.curveToRelative(-0.69f, 0.0f, -1.33f, 0.36f, -1.7f, 0.94f);
        r12.lineTo(6.03f, 8.15f);
        r12.curveTo(5.74f, 8.62f, 5.88f, 9.24f, 6.35f, 9.53f);
        r12.close();
        r12.moveTo(8.73f, 18.93f);
        r12.lineToRelative(2.25f, -1.51f);
        r12.curveToRelative(0.47f, -0.32f, 0.73f, -0.88f, 0.65f, -1.44f);
        r12.lineToRelative(-0.32f, -2.4f);
        r12.lineToRelative(2.84f, 2.02f);
        r12.lineToRelative(0.75f, 4.64f);
        r12.lineTo(8.73f, 18.93f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _snowboarding = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
