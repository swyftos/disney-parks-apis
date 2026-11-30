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

/* JADX INFO: compiled from: MotionPhotosAuto.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_motionPhotosAuto", "Landroidx/compose/ui/graphics/vector/ImageVector;", "MotionPhotosAuto", "Landroidx/compose/material/icons/Icons$Filled;", "getMotionPhotosAuto", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MotionPhotosAutoKt {
    private static ImageVector _motionPhotosAuto;

    static {
    }

    public static final ImageVector getMotionPhotosAuto(Icons.Filled r19) {
        ImageVector r0 = _motionPhotosAuto;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.MotionPhotosAuto", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(2.88f, 7.88f);
        r12.lineToRelative(1.54f, 1.54f);
        r12.curveTo(4.15f, 10.23f, 4.0f, 11.1f, 4.0f, 12.0f);
        r12.curveToRelative(0.0f, 4.41f, 3.59f, 8.0f, 8.0f, 8.0f);
        r12.reflectiveCurveToRelative(8.0f, -3.59f, 8.0f, -8.0f);
        r12.reflectiveCurveToRelative(-3.59f, -8.0f, -8.0f, -8.0f);
        r12.curveToRelative(-0.9f, 0.0f, -1.77f, 0.15f, -2.58f, 0.42f);
        r12.lineTo(7.89f, 2.89f);
        r12.curveTo(9.15f, 2.32f, 10.54f, 2.0f, 12.0f, 2.0f);
        r12.curveToRelative(5.52f, 0.0f, 10.0f, 4.48f, 10.0f, 10.0f);
        r12.reflectiveCurveToRelative(-4.48f, 10.0f, -10.0f, 10.0f);
        r12.reflectiveCurveTo(2.0f, 17.52f, 2.0f, 12.0f);
        r12.curveTo(2.0f, 10.53f, 2.32f, 9.14f, 2.88f, 7.88f);
        r12.close();
        r12.moveTo(7.0f, 5.5f);
        r12.curveTo(7.0f, 6.33f, 6.33f, 7.0f, 5.5f, 7.0f);
        r12.reflectiveCurveTo(4.0f, 6.33f, 4.0f, 5.5f);
        r12.reflectiveCurveTo(4.67f, 4.0f, 5.5f, 4.0f);
        r12.reflectiveCurveTo(7.0f, 4.67f, 7.0f, 5.5f);
        r12.close();
        r12.moveTo(12.03f, 8.99f);
        r12.horizontalLineToRelative(-0.07f);
        r12.lineToRelative(-1.16f, 3.31f);
        r12.horizontalLineToRelative(2.39f);
        r12.lineTo(12.03f, 8.99f);
        r12.close();
        r12.moveTo(12.0f, 18.0f);
        r12.curveToRelative(3.31f, 0.0f, 6.0f, -2.69f, 6.0f, -6.0f);
        r12.reflectiveCurveToRelative(-2.69f, -6.0f, -6.0f, -6.0f);
        r12.reflectiveCurveToRelative(-6.0f, 2.69f, -6.0f, 6.0f);
        r12.reflectiveCurveTo(8.69f, 18.0f, 12.0f, 18.0f);
        r12.close();
        r12.moveTo(11.29f, 7.5f);
        r12.horizontalLineToRelative(1.43f);
        r12.lineToRelative(3.01f, 8.0f);
        r12.horizontalLineToRelative(-1.39f);
        r12.lineToRelative(-0.72f, -2.04f);
        r12.horizontalLineToRelative(-3.23f);
        r12.lineTo(9.66f, 15.5f);
        r12.horizontalLineTo(8.28f);
        r12.lineTo(11.29f, 7.5f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _motionPhotosAuto = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
