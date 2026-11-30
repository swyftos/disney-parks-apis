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

/* JADX INFO: compiled from: StrikethroughS.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_strikethroughS", "Landroidx/compose/ui/graphics/vector/ImageVector;", "StrikethroughS", "Landroidx/compose/material/icons/Icons$Rounded;", "getStrikethroughS", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class StrikethroughSKt {
    private static ImageVector _strikethroughS;

    static {
    }

    public static final ImageVector getStrikethroughS(Icons.Rounded r19) {
        ImageVector r0 = _strikethroughS;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.StrikethroughS", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(14.59f, 7.52f);
        r12.curveToRelative(0.0f, -0.31f, -0.05f, -0.59f, -0.15f, -0.85f);
        r12.curveToRelative(-0.09f, -0.27f, -0.24f, -0.49f, -0.44f, -0.68f);
        r12.curveToRelative(-0.2f, -0.19f, -0.45f, -0.33f, -0.75f, -0.44f);
        r12.curveToRelative(-0.3f, -0.1f, -0.66f, -0.16f, -1.06f, -0.16f);
        r12.curveToRelative(-0.39f, 0.0f, -0.74f, 0.04f, -1.03f, 0.13f);
        r12.reflectiveCurveToRelative(-0.53f, 0.21f, -0.72f, 0.36f);
        r12.curveToRelative(-0.19f, 0.16f, -0.34f, 0.34f, -0.44f, 0.55f);
        r12.curveToRelative(-0.1f, 0.21f, -0.15f, 0.43f, -0.15f, 0.66f);
        r12.curveToRelative(0.0f, 0.48f, 0.25f, 0.88f, 0.74f, 1.21f);
        r12.curveToRelative(0.38f, 0.25f, 0.77f, 0.48f, 1.41f, 0.7f);
        r12.horizontalLineTo(7.39f);
        r12.curveToRelative(-0.05f, -0.08f, -0.11f, -0.17f, -0.15f, -0.25f);
        r12.curveToRelative(-0.26f, -0.48f, -0.39f, -1.03f, -0.39f, -1.67f);
        r12.curveToRelative(0.0f, -0.61f, 0.13f, -1.16f, 0.4f, -1.67f);
        r12.curveToRelative(0.26f, -0.5f, 0.63f, -0.93f, 1.11f, -1.29f);
        r12.curveToRelative(0.48f, -0.35f, 1.05f, -0.63f, 1.7f, -0.83f);
        r12.curveToRelative(0.66f, -0.19f, 1.39f, -0.29f, 2.18f, -0.29f);
        r12.curveToRelative(0.81f, 0.0f, 1.54f, 0.11f, 2.21f, 0.34f);
        r12.curveToRelative(0.66f, 0.22f, 1.23f, 0.54f, 1.69f, 0.94f);
        r12.curveToRelative(0.47f, 0.4f, 0.83f, 0.88f, 1.08f, 1.43f);
        r12.reflectiveCurveToRelative(0.38f, 1.15f, 0.38f, 1.81f);
        r12.horizontalLineToRelative(-3.01f);
        r12.moveTo(20.0f, 10.0f);
        r12.horizontalLineTo(4.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.reflectiveCurveToRelative(0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(8.62f);
        r12.curveToRelative(0.18f, 0.07f, 0.4f, 0.14f, 0.55f, 0.2f);
        r12.curveToRelative(0.37f, 0.17f, 0.66f, 0.34f, 0.87f, 0.51f);
        r12.reflectiveCurveToRelative(0.35f, 0.36f, 0.43f, 0.57f);
        r12.curveToRelative(0.07f, 0.2f, 0.11f, 0.43f, 0.11f, 0.69f);
        r12.curveToRelative(0.0f, 0.23f, -0.05f, 0.45f, -0.14f, 0.66f);
        r12.curveToRelative(-0.09f, 0.2f, -0.23f, 0.38f, -0.42f, 0.53f);
        r12.curveToRelative(-0.19f, 0.15f, -0.42f, 0.26f, -0.71f, 0.35f);
        r12.curveToRelative(-0.29f, 0.08f, -0.63f, 0.13f, -1.01f, 0.13f);
        r12.curveToRelative(-0.43f, 0.0f, -0.83f, -0.04f, -1.18f, -0.13f);
        r12.reflectiveCurveToRelative(-0.66f, -0.23f, -0.91f, -0.42f);
        r12.curveToRelative(-0.25f, -0.19f, -0.45f, -0.44f, -0.59f, -0.75f);
        r12.reflectiveCurveToRelative(-0.25f, -0.76f, -0.25f, -1.21f);
        r12.horizontalLineTo(6.4f);
        r12.curveToRelative(0.0f, 0.55f, 0.08f, 1.13f, 0.24f, 1.58f);
        r12.reflectiveCurveToRelative(0.37f, 0.85f, 0.65f, 1.21f);
        r12.curveToRelative(0.28f, 0.35f, 0.6f, 0.66f, 0.98f, 0.92f);
        r12.curveToRelative(0.37f, 0.26f, 0.78f, 0.48f, 1.22f, 0.65f);
        r12.curveToRelative(0.44f, 0.17f, 0.9f, 0.3f, 1.38f, 0.39f);
        r12.curveToRelative(0.48f, 0.08f, 0.96f, 0.13f, 1.44f, 0.13f);
        r12.curveToRelative(0.8f, 0.0f, 1.53f, -0.09f, 2.18f, -0.28f);
        r12.reflectiveCurveToRelative(1.21f, -0.45f, 1.67f, -0.79f);
        r12.curveToRelative(0.46f, -0.34f, 0.82f, -0.77f, 1.07f, -1.27f);
        r12.reflectiveCurveToRelative(0.38f, -1.07f, 0.38f, -1.71f);
        r12.curveToRelative(0.0f, -0.6f, -0.1f, -1.14f, -0.31f, -1.61f);
        r12.curveToRelative(-0.05f, -0.11f, -0.11f, -0.23f, -0.17f, -0.33f);
        r12.horizontalLineTo(20.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineTo(11.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _strikethroughS = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
