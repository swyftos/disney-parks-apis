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

/* JADX INFO: compiled from: Kayaking.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_kayaking", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Kayaking", "Landroidx/compose/material/icons/Icons$Rounded;", "getKayaking", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class KayakingKt {
    private static ImageVector _kayaking;

    static {
    }

    public static final ImageVector getKayaking(Icons.Rounded r19) {
        ImageVector r0 = _kayaking;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Kayaking", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(2.0f, 22.0f);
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
        r12.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r12.reflectiveCurveToRelative(-0.45f, 1.0f, -1.0f, 1.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(-1.03f, 0.0f, -2.06f, -0.25f, -3.0f, -0.75f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(-1.92f, 1.02f, -4.18f, 1.0f, -6.09f, -0.05f);
        r12.curveToRelative(-1.79f, 0.87f, -3.92f, 0.98f, -5.58f, -0.14f);
        r12.curveTo(5.3f, 22.69f, 4.15f, 23.0f, 3.0f, 23.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveTo(2.45f, 23.0f, 2.0f, 22.55f, 2.0f, 22.0f);
        r12.close();
        r12.moveTo(12.0f, 5.5f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        r12.reflectiveCurveToRelative(0.9f, 2.0f, 2.0f, 2.0f);
        r12.reflectiveCurveToRelative(2.0f, -0.9f, 2.0f, -2.0f);
        r12.reflectiveCurveTo(13.1f, 5.5f, 12.0f, 5.5f);
        r12.close();
        r12.moveTo(21.47f, 18.45f);
        r12.curveToRelative(-0.42f, 0.14f, -0.9f, 0.28f, -1.41f, 0.42f);
        r12.curveToRelative(-0.53f, -0.15f, -1.03f, -0.43f, -1.45f, -0.77f);
        r12.curveToRelative(-0.35f, -0.29f, -0.87f, -0.29f, -1.23f, 0.0f);
        r12.curveTo(16.72f, 18.63f, 15.9f, 19.0f, 15.0f, 19.0f);
        r12.reflectiveCurveToRelative(-1.72f, -0.37f, -2.39f, -0.91f);
        r12.curveToRelative(-0.35f, -0.28f, -0.87f, -0.28f, -1.22f, 0.0f);
        r12.curveTo(10.72f, 18.63f, 9.9f, 19.0f, 9.0f, 19.0f);
        r12.reflectiveCurveToRelative(-1.72f, -0.37f, -2.39f, -0.91f);
        r12.curveToRelative(-0.35f, -0.29f, -0.87f, -0.28f, -1.23f, 0.0f);
        r12.curveToRelative(-0.43f, 0.35f, -0.92f, 0.62f, -1.45f, 0.77f);
        r12.curveToRelative(-0.51f, -0.14f, -0.98f, -0.28f, -1.4f, -0.42f);
        r12.curveToRelative(-0.92f, -0.3f, -0.92f, -1.6f, 0.0f, -1.9f);
        r12.curveToRelative(1.21f, -0.39f, 2.79f, -0.82f, 4.6f, -1.13f);
        r12.lineToRelative(1.35f, -4.17f);
        r12.curveToRelative(0.31f, -0.95f, 1.32f, -1.47f, 2.27f, -1.16f);
        r12.curveToRelative(0.09f, 0.03f, 0.19f, 0.07f, 0.27f, 0.11f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.lineToRelative(2.47f, 1.3f);
        r12.lineToRelative(2.84f, -1.5f);
        r12.lineToRelative(1.65f, -3.71f);
        r12.lineToRelative(-0.36f, -0.93f);
        r12.curveToRelative(-0.1f, -0.25f, -0.09f, -0.52f, 0.02f, -0.76f);
        r12.lineToRelative(0.74f, -1.68f);
        r12.curveToRelative(0.22f, -0.51f, 0.82f, -0.73f, 1.32f, -0.51f);
        r12.lineToRelative(1.37f, 0.61f);
        r12.curveToRelative(0.5f, 0.23f, 0.73f, 0.82f, 0.5f, 1.32f);
        r12.lineToRelative(-0.75f, 1.68f);
        r12.curveToRelative(-0.11f, 0.24f, -0.31f, 0.43f, -0.56f, 0.53f);
        r12.lineTo(19.36f, 6.9f);
        r12.lineToRelative(-3.72f, 8.34f);
        r12.curveToRelative(2.33f, 0.3f, 4.35f, 0.84f, 5.82f, 1.31f);
        r12.curveTo(22.39f, 16.85f, 22.4f, 18.15f, 21.47f, 18.45f);
        r12.close();
        r12.moveTo(15.02f, 12.96f);
        r12.lineToRelative(-0.59f, 0.31f);
        r12.curveToRelative(-0.58f, 0.31f, -1.28f, 0.31f, -1.86f, 0.0f);
        r12.lineToRelative(-0.81f, -0.43f);
        r12.lineToRelative(-0.71f, 2.17f);
        r12.curveTo(11.36f, 15.01f, 11.68f, 15.0f, 12.0f, 15.0f);
        r12.curveToRelative(0.71f, 0.0f, 1.4f, 0.03f, 2.07f, 0.08f);
        r12.lineTo(15.02f, 12.96f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _kayaking = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
