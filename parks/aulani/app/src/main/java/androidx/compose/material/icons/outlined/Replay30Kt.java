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

/* JADX INFO: compiled from: Replay30.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_replay30", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Replay30", "Landroidx/compose/material/icons/Icons$Outlined;", "getReplay30", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class Replay30Kt {
    private static ImageVector _replay30;

    static {
    }

    public static final ImageVector getReplay30(Icons.Outlined r19) {
        ImageVector r0 = _replay30;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Replay30", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 5.0f);
        r12.lineTo(12.0f, 1.0f);
        r12.lineTo(7.0f, 6.0f);
        r12.lineToRelative(5.0f, 5.0f);
        r12.lineTo(12.0f, 7.0f);
        r12.curveToRelative(3.31f, 0.0f, 6.0f, 2.69f, 6.0f, 6.0f);
        r12.reflectiveCurveToRelative(-2.69f, 6.0f, -6.0f, 6.0f);
        r12.reflectiveCurveToRelative(-6.0f, -2.69f, -6.0f, -6.0f);
        r12.lineTo(4.0f, 13.0f);
        r12.curveToRelative(0.0f, 4.42f, 3.58f, 8.0f, 8.0f, 8.0f);
        r12.reflectiveCurveToRelative(8.0f, -3.58f, 8.0f, -8.0f);
        r12.reflectiveCurveToRelative(-3.58f, -8.0f, -8.0f, -8.0f);
        r12.close();
        r12.moveTo(9.56f, 13.49f);
        r12.horizontalLineToRelative(0.45f);
        r12.curveToRelative(0.21f, 0.0f, 0.37f, -0.05f, 0.48f, -0.16f);
        r12.reflectiveCurveToRelative(0.16f, -0.25f, 0.16f, -0.43f);
        r12.curveToRelative(0.0f, -0.08f, -0.01f, -0.15f, -0.04f, -0.22f);
        r12.reflectiveCurveToRelative(-0.06f, -0.12f, -0.11f, -0.17f);
        r12.reflectiveCurveToRelative(-0.11f, -0.09f, -0.18f, -0.11f);
        r12.reflectiveCurveToRelative(-0.16f, -0.04f, -0.25f, -0.04f);
        r12.curveToRelative(-0.08f, 0.0f, -0.15f, 0.01f, -0.22f, 0.03f);
        r12.reflectiveCurveToRelative(-0.13f, 0.05f, -0.18f, 0.1f);
        r12.reflectiveCurveToRelative(-0.09f, 0.09f, -0.12f, 0.15f);
        r12.reflectiveCurveToRelative(-0.05f, 0.13f, -0.05f, 0.2f);
        r12.horizontalLineToRelative(-0.85f);
        r12.curveToRelative(0.0f, -0.18f, 0.04f, -0.34f, 0.11f, -0.48f);
        r12.reflectiveCurveToRelative(0.17f, -0.27f, 0.3f, -0.37f);
        r12.reflectiveCurveToRelative(0.27f, -0.18f, 0.44f, -0.23f);
        r12.reflectiveCurveToRelative(0.35f, -0.08f, 0.54f, -0.08f);
        r12.curveToRelative(0.21f, 0.0f, 0.41f, 0.03f, 0.59f, 0.08f);
        r12.reflectiveCurveToRelative(0.33f, 0.13f, 0.46f, 0.23f);
        r12.reflectiveCurveToRelative(0.23f, 0.23f, 0.3f, 0.38f);
        r12.reflectiveCurveToRelative(0.11f, 0.33f, 0.11f, 0.53f);
        r12.curveToRelative(0.0f, 0.09f, -0.01f, 0.18f, -0.04f, 0.27f);
        r12.reflectiveCurveToRelative(-0.07f, 0.17f, -0.13f, 0.25f);
        r12.reflectiveCurveToRelative(-0.12f, 0.15f, -0.2f, 0.22f);
        r12.reflectiveCurveToRelative(-0.17f, 0.12f, -0.28f, 0.17f);
        r12.curveToRelative(0.24f, 0.09f, 0.42f, 0.21f, 0.54f, 0.39f);
        r12.reflectiveCurveToRelative(0.18f, 0.38f, 0.18f, 0.61f);
        r12.curveToRelative(0.0f, 0.2f, -0.04f, 0.38f, -0.12f, 0.53f);
        r12.reflectiveCurveToRelative(-0.18f, 0.29f, -0.32f, 0.39f);
        r12.reflectiveCurveToRelative(-0.29f, 0.19f, -0.48f, 0.24f);
        r12.reflectiveCurveToRelative(-0.38f, 0.08f, -0.6f, 0.08f);
        r12.curveToRelative(-0.18f, 0.0f, -0.36f, -0.02f, -0.53f, -0.07f);
        r12.reflectiveCurveToRelative(-0.33f, -0.12f, -0.46f, -0.23f);
        r12.reflectiveCurveToRelative(-0.25f, -0.23f, -0.33f, -0.38f);
        r12.reflectiveCurveToRelative(-0.12f, -0.34f, -0.12f, -0.55f);
        r12.horizontalLineToRelative(0.85f);
        r12.curveToRelative(0.0f, 0.08f, 0.02f, 0.15f, 0.05f, 0.22f);
        r12.reflectiveCurveToRelative(0.07f, 0.12f, 0.13f, 0.17f);
        r12.reflectiveCurveToRelative(0.12f, 0.09f, 0.2f, 0.11f);
        r12.reflectiveCurveToRelative(0.16f, 0.04f, 0.25f, 0.04f);
        r12.curveToRelative(0.1f, 0.0f, 0.19f, -0.01f, 0.27f, -0.04f);
        r12.reflectiveCurveToRelative(0.15f, -0.07f, 0.2f, -0.12f);
        r12.reflectiveCurveToRelative(0.1f, -0.11f, 0.13f, -0.18f);
        r12.reflectiveCurveToRelative(0.04f, -0.15f, 0.04f, -0.24f);
        r12.curveToRelative(0.0f, -0.11f, -0.02f, -0.21f, -0.05f, -0.29f);
        r12.reflectiveCurveToRelative(-0.08f, -0.15f, -0.14f, -0.2f);
        r12.reflectiveCurveToRelative(-0.13f, -0.09f, -0.22f, -0.11f);
        r12.reflectiveCurveToRelative(-0.18f, -0.04f, -0.29f, -0.04f);
        r12.horizontalLineToRelative(-0.47f);
        r12.verticalLineToRelative(-0.65f);
        r12.close();
        r12.moveTo(15.3f, 14.24f);
        r12.curveToRelative(0.0f, 0.32f, -0.03f, 0.6f, -0.1f, 0.82f);
        r12.reflectiveCurveToRelative(-0.17f, 0.42f, -0.29f, 0.57f);
        r12.reflectiveCurveToRelative(-0.28f, 0.26f, -0.45f, 0.33f);
        r12.reflectiveCurveToRelative(-0.37f, 0.1f, -0.59f, 0.1f);
        r12.reflectiveCurveToRelative(-0.41f, -0.03f, -0.59f, -0.1f);
        r12.reflectiveCurveToRelative(-0.33f, -0.18f, -0.46f, -0.33f);
        r12.reflectiveCurveToRelative(-0.23f, -0.34f, -0.3f, -0.57f);
        r12.reflectiveCurveToRelative(-0.11f, -0.5f, -0.11f, -0.82f);
        r12.verticalLineToRelative(-0.74f);
        r12.curveToRelative(0.0f, -0.32f, 0.03f, -0.6f, 0.1f, -0.82f);
        r12.reflectiveCurveToRelative(0.17f, -0.42f, 0.29f, -0.57f);
        r12.reflectiveCurveToRelative(0.28f, -0.26f, 0.45f, -0.33f);
        r12.reflectiveCurveToRelative(0.37f, -0.1f, 0.59f, -0.1f);
        r12.reflectiveCurveToRelative(0.41f, 0.03f, 0.59f, 0.1f);
        r12.reflectiveCurveToRelative(0.33f, 0.18f, 0.46f, 0.33f);
        r12.reflectiveCurveToRelative(0.23f, 0.34f, 0.3f, 0.57f);
        r12.reflectiveCurveToRelative(0.11f, 0.5f, 0.11f, 0.82f);
        r12.verticalLineToRelative(0.74f);
        r12.close();
        r12.moveTo(14.45f, 13.38f);
        r12.curveToRelative(0.0f, -0.19f, -0.01f, -0.35f, -0.04f, -0.48f);
        r12.reflectiveCurveToRelative(-0.07f, -0.23f, -0.12f, -0.31f);
        r12.reflectiveCurveToRelative(-0.11f, -0.14f, -0.19f, -0.17f);
        r12.reflectiveCurveToRelative(-0.16f, -0.05f, -0.25f, -0.05f);
        r12.reflectiveCurveToRelative(-0.18f, 0.02f, -0.25f, 0.05f);
        r12.reflectiveCurveToRelative(-0.14f, 0.09f, -0.19f, 0.17f);
        r12.reflectiveCurveToRelative(-0.09f, 0.18f, -0.12f, 0.31f);
        r12.reflectiveCurveToRelative(-0.04f, 0.29f, -0.04f, 0.48f);
        r12.verticalLineToRelative(0.97f);
        r12.curveToRelative(0.0f, 0.19f, 0.01f, 0.35f, 0.04f, 0.48f);
        r12.reflectiveCurveToRelative(0.07f, 0.24f, 0.12f, 0.32f);
        r12.reflectiveCurveToRelative(0.11f, 0.14f, 0.19f, 0.17f);
        r12.reflectiveCurveToRelative(0.16f, 0.05f, 0.25f, 0.05f);
        r12.reflectiveCurveToRelative(0.18f, -0.02f, 0.25f, -0.05f);
        r12.reflectiveCurveToRelative(0.14f, -0.09f, 0.19f, -0.17f);
        r12.reflectiveCurveToRelative(0.09f, -0.19f, 0.11f, -0.32f);
        r12.curveToRelative(0.03f, -0.13f, 0.04f, -0.29f, 0.04f, -0.48f);
        r12.verticalLineToRelative(-0.97f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _replay30 = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
