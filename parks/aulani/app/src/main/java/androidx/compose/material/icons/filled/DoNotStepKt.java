package androidx.compose.material.icons.filled;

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
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_doNotStep", "Landroidx/compose/ui/graphics/vector/ImageVector;", "DoNotStep", "Landroidx/compose/material/icons/Icons$Filled;", "getDoNotStep", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DoNotStepKt {
    private static ImageVector _doNotStep;

    static {
    }

    public static final ImageVector getDoNotStep(Icons.Filled r19) {
        ImageVector r0 = _doNotStep;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.DoNotStep", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(1.39f, 4.22f);
        r12.lineToRelative(7.9f, 7.9f);
        r12.curveToRelative(0.18f, 0.2f, 0.18f, 0.5f, -0.01f, 0.7f);
        r12.curveToRelative(-0.1f, 0.1f, -0.23f, 0.15f, -0.35f, 0.15f);
        r12.reflectiveCurveToRelative(-0.26f, -0.05f, -0.35f, -0.15f);
        r12.lineTo(6.87f, 11.1f);
        r12.curveToRelative(-0.11f, 0.4f, -0.26f, 0.78f, -0.45f, 1.12f);
        r12.lineToRelative(1.4f, 1.4f);
        r12.curveToRelative(0.2f, 0.2f, 0.2f, 0.51f, 0.0f, 0.71f);
        r12.curveToRelative(-0.1f, 0.1f, -0.23f, 0.15f, -0.35f, 0.15f);
        r12.reflectiveCurveToRelative(-0.26f, -0.05f, -0.35f, -0.15f);
        r12.lineToRelative(-1.27f, -1.27f);
        r12.curveToRelative(-0.24f, 0.29f, -0.5f, 0.56f, -0.77f, 0.8f);
        r12.lineToRelative(1.28f, 1.28f);
        r12.curveToRelative(0.2f, 0.2f, 0.2f, 0.51f, 0.0f, 0.71f);
        r12.curveTo(6.26f, 15.95f, 6.13f, 16.0f, 6.0f, 16.0f);
        r12.reflectiveCurveToRelative(-0.26f, -0.05f, -0.35f, -0.15f);
        r12.lineToRelative(-1.38f, -1.38f);
        r12.curveToRelative(-0.69f, 0.46f, -1.39f, 0.79f, -1.97f, 1.02f);
        r12.curveTo(1.52f, 15.8f, 1.0f, 16.53f, 1.0f, 17.37f);
        r12.verticalLineTo(20.0f);
        r12.horizontalLineToRelative(9.5f);
        r12.lineToRelative(3.33f, -3.33f);
        r12.lineToRelative(5.94f, 5.94f);
        r12.lineToRelative(1.41f, -1.41f);
        r12.lineTo(2.81f, 2.81f);
        r12.lineTo(1.39f, 4.22f);
        r12.close();
        r12.moveTo(18.51f, 15.68f);
        r12.lineToRelative(-1.41f, -1.41f);
        r12.lineToRelative(4.48f, -4.48f);
        r12.lineTo(23.0f, 11.2f);
        r12.lineTo(18.51f, 15.68f);
        r12.close();
        r12.moveTo(20.88f, 9.08f);
        r12.lineToRelative(-4.48f, 4.48f);
        r12.lineTo(9.3f, 6.47f);
        r12.lineTo(13.8f, 2.0f);
        r12.lineTo(20.88f, 9.08f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _doNotStep = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
