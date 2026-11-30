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

/* JADX INFO: compiled from: Pool.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_pool", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Pool", "Landroidx/compose/material/icons/Icons$Rounded;", "getPool", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PoolKt {
    private static ImageVector _pool;

    static {
    }

    public static final ImageVector getPool(Icons.Rounded r20) {
        ImageVector r0 = _pool;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Pool", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(6.11f, 5.56f);
        r12.curveTo(7.3f, 5.7f, 8.14f, 6.14f, 9.0f, 7.0f);
        r12.lineToRelative(1.0f, 1.0f);
        r12.lineToRelative(-3.25f, 3.25f);
        r12.curveToRelative(0.31f, 0.12f, 0.56f, 0.27f, 0.77f, 0.39f);
        r12.curveToRelative(0.37f, 0.23f, 0.59f, 0.36f, 1.15f, 0.36f);
        r12.reflectiveCurveToRelative(0.78f, -0.13f, 1.15f, -0.36f);
        r12.curveToRelative(0.46f, -0.27f, 1.08f, -0.64f, 2.19f, -0.64f);
        r12.reflectiveCurveToRelative(1.73f, 0.37f, 2.18f, 0.64f);
        r12.curveToRelative(0.37f, 0.22f, 0.6f, 0.36f, 1.15f, 0.36f);
        r12.curveToRelative(0.55f, 0.0f, 0.78f, -0.13f, 1.15f, -0.36f);
        r12.curveToRelative(0.12f, -0.07f, 0.26f, -0.15f, 0.41f, -0.23f);
        r12.lineTo(10.48f, 5.0f);
        r12.curveTo(9.22f, 3.74f, 8.04f, 3.2f, 6.3f, 3.05f);
        r12.curveTo(5.6f, 2.99f, 5.0f, 3.56f, 5.0f, 4.26f);
        r12.verticalLineToRelative(0.09f);
        r12.curveToRelative(0.0f, 0.63f, 0.49f, 1.13f, 1.11f, 1.21f);
        r12.close();
        r12.moveTo(21.35f, 18.91f);
        r12.curveToRelative(-0.17f, -0.06f, -0.32f, -0.15f, -0.5f, -0.27f);
        r12.curveToRelative(-0.45f, -0.27f, -1.07f, -0.64f, -2.18f, -0.64f);
        r12.reflectiveCurveToRelative(-1.73f, 0.37f, -2.18f, 0.64f);
        r12.curveToRelative(-0.37f, 0.23f, -0.6f, 0.36f, -1.15f, 0.36f);
        r12.curveToRelative(-0.55f, 0.0f, -0.78f, -0.14f, -1.15f, -0.36f);
        r12.curveToRelative(-0.45f, -0.27f, -1.07f, -0.64f, -2.18f, -0.64f);
        r12.reflectiveCurveToRelative(-1.73f, 0.37f, -2.19f, 0.64f);
        r12.curveToRelative(-0.37f, 0.23f, -0.59f, 0.36f, -1.15f, 0.36f);
        r12.reflectiveCurveToRelative(-0.78f, -0.13f, -1.15f, -0.36f);
        r12.curveToRelative(-0.45f, -0.27f, -1.07f, -0.64f, -2.18f, -0.64f);
        r12.reflectiveCurveToRelative(-1.73f, 0.37f, -2.19f, 0.64f);
        r12.curveToRelative(-0.18f, 0.11f, -0.33f, 0.2f, -0.5f, 0.27f);
        r12.curveToRelative(-0.38f, 0.13f, -0.65f, 0.45f, -0.65f, 0.85f);
        r12.verticalLineToRelative(0.12f);
        r12.curveToRelative(0.0f, 0.67f, 0.66f, 1.13f, 1.3f, 0.91f);
        r12.curveToRelative(0.37f, -0.13f, 0.65f, -0.3f, 0.89f, -0.44f);
        r12.curveToRelative(0.37f, -0.22f, 0.6f, -0.35f, 1.15f, -0.35f);
        r12.curveToRelative(0.55f, 0.0f, 0.78f, 0.13f, 1.15f, 0.36f);
        r12.curveToRelative(0.45f, 0.27f, 1.07f, 0.64f, 2.18f, 0.64f);
        r12.reflectiveCurveToRelative(1.73f, -0.37f, 2.19f, -0.64f);
        r12.curveToRelative(0.37f, -0.23f, 0.59f, -0.36f, 1.15f, -0.36f);
        r12.curveToRelative(0.55f, 0.0f, 0.78f, 0.14f, 1.15f, 0.36f);
        r12.curveToRelative(0.45f, 0.27f, 1.07f, 0.64f, 2.18f, 0.64f);
        r12.reflectiveCurveToRelative(1.72f, -0.37f, 2.18f, -0.64f);
        r12.curveToRelative(0.37f, -0.23f, 0.59f, -0.36f, 1.15f, -0.36f);
        r12.curveToRelative(0.55f, 0.0f, 0.78f, 0.14f, 1.15f, 0.36f);
        r12.curveToRelative(0.23f, 0.14f, 0.51f, 0.31f, 0.88f, 0.44f);
        r12.curveToRelative(0.63f, 0.22f, 1.3f, -0.24f, 1.3f, -0.91f);
        r12.verticalLineToRelative(-0.12f);
        r12.curveToRelative(0.0f, -0.41f, -0.27f, -0.73f, -0.65f, -0.86f);
        r12.close();
        r12.moveTo(3.11f, 16.35f);
        r12.curveToRelative(0.47f, -0.13f, 0.81f, -0.33f, 1.09f, -0.49f);
        r12.curveToRelative(0.37f, -0.23f, 0.6f, -0.36f, 1.15f, -0.36f);
        r12.curveToRelative(0.55f, 0.0f, 0.78f, 0.14f, 1.15f, 0.36f);
        r12.curveToRelative(0.45f, 0.27f, 1.07f, 0.64f, 2.18f, 0.64f);
        r12.reflectiveCurveToRelative(1.73f, -0.37f, 2.18f, -0.64f);
        r12.curveToRelative(0.37f, -0.23f, 0.59f, -0.36f, 1.15f, -0.36f);
        r12.curveToRelative(0.55f, 0.0f, 0.78f, 0.14f, 1.15f, 0.36f);
        r12.curveToRelative(0.45f, 0.27f, 1.07f, 0.64f, 2.18f, 0.64f);
        r12.reflectiveCurveToRelative(1.73f, -0.37f, 2.18f, -0.64f);
        r12.curveToRelative(0.37f, -0.23f, 0.59f, -0.36f, 1.15f, -0.36f);
        r12.curveToRelative(0.55f, 0.0f, 0.78f, 0.14f, 1.15f, 0.36f);
        r12.curveToRelative(0.23f, 0.14f, 0.5f, 0.3f, 0.85f, 0.43f);
        r12.curveToRelative(0.63f, 0.23f, 1.31f, -0.24f, 1.31f, -0.91f);
        r12.verticalLineToRelative(-0.12f);
        r12.curveToRelative(0.0f, -0.4f, -0.27f, -0.72f, -0.64f, -0.86f);
        r12.curveToRelative(-0.17f, -0.06f, -0.32f, -0.15f, -0.51f, -0.26f);
        r12.curveToRelative(-0.45f, -0.27f, -1.07f, -0.64f, -2.18f, -0.64f);
        r12.reflectiveCurveToRelative(-1.73f, 0.37f, -2.18f, 0.64f);
        r12.curveToRelative(-0.37f, 0.23f, -0.6f, 0.36f, -1.15f, 0.36f);
        r12.reflectiveCurveToRelative(-0.78f, -0.14f, -1.15f, -0.36f);
        r12.curveToRelative(-0.45f, -0.27f, -1.07f, -0.64f, -2.18f, -0.64f);
        r12.reflectiveCurveToRelative(-1.73f, 0.37f, -2.18f, 0.64f);
        r12.curveToRelative(-0.37f, 0.23f, -0.59f, 0.36f, -1.15f, 0.36f);
        r12.curveToRelative(-0.55f, 0.0f, -0.78f, -0.14f, -1.15f, -0.36f);
        r12.curveToRelative(-0.45f, -0.27f, -1.07f, -0.64f, -2.18f, -0.64f);
        r12.reflectiveCurveToRelative(-1.73f, 0.37f, -2.18f, 0.64f);
        r12.curveToRelative(-0.18f, 0.11f, -0.33f, 0.2f, -0.5f, 0.27f);
        r12.curveToRelative(-0.38f, 0.13f, -0.65f, 0.45f, -0.65f, 0.85f);
        r12.verticalLineToRelative(0.23f);
        r12.curveToRelative(0.0f, 0.58f, 0.55f, 1.02f, 1.11f, 0.86f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(16.5f, 5.5f);
        r15.moveToRelative(-2.5f, 0.0f);
        r15.arcToRelative(2.5f, 2.5f, 0.0f, true, true, 5.0f, 0.0f);
        r15.arcToRelative(2.5f, 2.5f, 0.0f, true, true, -5.0f, 0.0f);
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _pool = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
