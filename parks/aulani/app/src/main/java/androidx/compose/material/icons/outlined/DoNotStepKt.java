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

/* JADX INFO: compiled from: DoNotStep.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_doNotStep", "Landroidx/compose/ui/graphics/vector/ImageVector;", "DoNotStep", "Landroidx/compose/material/icons/Icons$Outlined;", "getDoNotStep", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DoNotStepKt {
    private static ImageVector _doNotStep;

    static {
    }

    public static final ImageVector getDoNotStep(Icons.Outlined r19) {
        ImageVector r0 = _doNotStep;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.DoNotStep", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(18.51f, 15.68f);
        r12.lineToRelative(-1.41f, -1.41f);
        r12.lineToRelative(4.48f, -4.48f);
        r12.lineTo(23.0f, 11.2f);
        r12.lineTo(18.51f, 15.68f);
        r12.close();
        r12.moveTo(14.98f, 12.15f);
        r12.moveTo(14.98f, 12.15f);
        r12.lineToRelative(3.07f, -3.07f);
        r12.lineTo(13.8f, 4.82f);
        r12.lineToRelative(-3.08f, 3.07f);
        r12.lineTo(9.3f, 6.47f);
        r12.lineTo(13.8f, 2.0f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.lineToRelative(7.08f, 7.08f);
        r12.lineToRelative(-4.48f, 4.48f);
        r12.lineTo(14.98f, 12.15f);
        r12.close();
        r12.moveTo(21.18f, 21.2f);
        r12.lineToRelative(-1.41f, 1.41f);
        r12.lineToRelative(-5.94f, -5.94f);
        r12.lineTo(10.5f, 20.0f);
        r12.horizontalLineTo(1.0f);
        r12.verticalLineToRelative(-2.63f);
        r12.curveToRelative(0.0f, -0.84f, 0.52f, -1.57f, 1.3f, -1.88f);
        r12.curveToRelative(0.58f, -0.23f, 1.28f, -0.56f, 1.97f, -1.02f);
        r12.lineToRelative(1.38f, 1.38f);
        r12.curveTo(5.74f, 15.95f, 5.87f, 16.0f, 6.0f, 16.0f);
        r12.reflectiveCurveToRelative(0.26f, -0.05f, 0.36f, -0.15f);
        r12.curveToRelative(0.2f, -0.2f, 0.2f, -0.51f, 0.0f, -0.71f);
        r12.lineToRelative(-1.28f, -1.28f);
        r12.curveToRelative(0.27f, -0.24f, 0.53f, -0.51f, 0.77f, -0.8f);
        r12.lineToRelative(1.27f, 1.27f);
        r12.curveToRelative(0.09f, 0.1f, 0.23f, 0.15f, 0.35f, 0.15f);
        r12.reflectiveCurveToRelative(0.25f, -0.05f, 0.35f, -0.15f);
        r12.curveToRelative(0.2f, -0.2f, 0.2f, -0.51f, 0.0f, -0.71f);
        r12.lineToRelative(-1.4f, -1.4f);
        r12.curveToRelative(0.19f, -0.34f, 0.34f, -0.72f, 0.45f, -1.12f);
        r12.lineToRelative(1.71f, 1.72f);
        r12.curveToRelative(0.09f, 0.1f, 0.23f, 0.15f, 0.35f, 0.15f);
        r12.reflectiveCurveToRelative(0.25f, -0.05f, 0.35f, -0.15f);
        r12.curveToRelative(0.19f, -0.2f, 0.19f, -0.5f, 0.01f, -0.7f);
        r12.lineToRelative(-7.9f, -7.9f);
        r12.lineToRelative(1.42f, -1.41f);
        r12.lineTo(21.18f, 21.2f);
        r12.close();
        r12.moveTo(12.42f, 15.26f);
        r12.lineToRelative(-1.67f, -1.68f);
        r12.lineTo(7.42f, 16.9f);
        r12.curveToRelative(-0.78f, 0.78f, -2.05f, 0.78f, -2.83f, -0.01f);
        r12.lineTo(4.4f, 16.72f);
        r12.lineToRelative(-0.47f, 0.24f);
        r12.curveToRelative(-0.29f, 0.14f, -0.59f, 0.27f, -0.89f, 0.39f);
        r12.lineTo(3.03f, 18.0f);
        r12.horizontalLineToRelative(6.64f);
        r12.lineTo(12.42f, 15.26f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _doNotStep = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
