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

/* JADX INFO: compiled from: ReduceCapacity.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_reduceCapacity", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ReduceCapacity", "Landroidx/compose/material/icons/Icons$Rounded;", "getReduceCapacity", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ReduceCapacityKt {
    private static ImageVector _reduceCapacity;

    static {
    }

    public static final ImageVector getReduceCapacity(Icons.Rounded r19) {
        ImageVector r0 = _reduceCapacity;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.ReduceCapacity", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(16.0f, 4.0f);
        r12.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(2.0f, 0.9f, 2.0f, 2.0f);
        r12.reflectiveCurveToRelative(-0.9f, 2.0f, -2.0f, 2.0f);
        r12.reflectiveCurveTo(16.0f, 5.1f, 16.0f, 4.0f);
        r12.close();
        r12.moveTo(20.78f, 7.58f);
        r12.curveTo(19.93f, 7.21f, 18.99f, 7.0f, 18.0f, 7.0f);
        r12.curveToRelative(-0.67f, 0.0f, -1.31f, 0.1f, -1.92f, 0.28f);
        r12.curveTo(16.66f, 7.83f, 17.0f, 8.6f, 17.0f, 9.43f);
        r12.verticalLineTo(10.0f);
        r12.horizontalLineToRelative(5.0f);
        r12.verticalLineTo(9.43f);
        r12.curveTo(22.0f, 8.62f, 21.52f, 7.9f, 20.78f, 7.58f);
        r12.close();
        r12.moveTo(6.0f, 6.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.reflectiveCurveTo(7.1f, 2.0f, 6.0f, 2.0f);
        r12.reflectiveCurveTo(4.0f, 2.9f, 4.0f, 4.0f);
        r12.reflectiveCurveTo(4.9f, 6.0f, 6.0f, 6.0f);
        r12.close();
        r12.moveTo(7.92f, 7.28f);
        r12.curveTo(7.31f, 7.1f, 6.67f, 7.0f, 6.0f, 7.0f);
        r12.curveTo(5.01f, 7.0f, 4.07f, 7.21f, 3.22f, 7.58f);
        r12.curveTo(2.48f, 7.9f, 2.0f, 8.62f, 2.0f, 9.43f);
        r12.verticalLineTo(10.0f);
        r12.horizontalLineToRelative(5.0f);
        r12.verticalLineTo(9.43f);
        r12.curveTo(7.0f, 8.6f, 7.34f, 7.83f, 7.92f, 7.28f);
        r12.close();
        r12.moveTo(10.0f, 4.0f);
        r12.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(2.0f, 0.9f, 2.0f, 2.0f);
        r12.reflectiveCurveToRelative(-0.9f, 2.0f, -2.0f, 2.0f);
        r12.reflectiveCurveTo(10.0f, 5.1f, 10.0f, 4.0f);
        r12.close();
        r12.moveTo(16.0f, 10.0f);
        r12.horizontalLineTo(8.0f);
        r12.verticalLineTo(9.43f);
        r12.curveTo(8.0f, 8.62f, 8.48f, 7.9f, 9.22f, 7.58f);
        r12.curveTo(10.07f, 7.21f, 11.01f, 7.0f, 12.0f, 7.0f);
        r12.curveToRelative(0.99f, 0.0f, 1.93f, 0.21f, 2.78f, 0.58f);
        r12.curveTo(15.52f, 7.9f, 16.0f, 8.62f, 16.0f, 9.43f);
        r12.verticalLineTo(10.0f);
        r12.close();
        r12.moveTo(15.0f, 16.0f);
        r12.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(2.0f, 0.9f, 2.0f, 2.0f);
        r12.reflectiveCurveToRelative(-0.9f, 2.0f, -2.0f, 2.0f);
        r12.reflectiveCurveTo(15.0f, 17.1f, 15.0f, 16.0f);
        r12.close();
        r12.moveTo(21.0f, 22.0f);
        r12.horizontalLineToRelative(-8.0f);
        r12.verticalLineToRelative(-0.57f);
        r12.curveToRelative(0.0f, -0.81f, 0.48f, -1.53f, 1.22f, -1.85f);
        r12.curveTo(15.07f, 19.21f, 16.01f, 19.0f, 17.0f, 19.0f);
        r12.curveToRelative(0.99f, 0.0f, 1.93f, 0.21f, 2.78f, 0.58f);
        r12.curveTo(20.52f, 19.9f, 21.0f, 20.62f, 21.0f, 21.43f);
        r12.verticalLineTo(22.0f);
        r12.close();
        r12.moveTo(5.0f, 16.0f);
        r12.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(2.0f, 0.9f, 2.0f, 2.0f);
        r12.reflectiveCurveToRelative(-0.9f, 2.0f, -2.0f, 2.0f);
        r12.reflectiveCurveTo(5.0f, 17.1f, 5.0f, 16.0f);
        r12.close();
        r12.moveTo(11.0f, 22.0f);
        r12.horizontalLineTo(3.0f);
        r12.verticalLineToRelative(-0.57f);
        r12.curveToRelative(0.0f, -0.81f, 0.48f, -1.53f, 1.22f, -1.85f);
        r12.curveTo(5.07f, 19.21f, 6.01f, 19.0f, 7.0f, 19.0f);
        r12.curveToRelative(0.99f, 0.0f, 1.93f, 0.21f, 2.78f, 0.58f);
        r12.curveTo(10.52f, 19.9f, 11.0f, 20.62f, 11.0f, 21.43f);
        r12.verticalLineTo(22.0f);
        r12.close();
        r12.moveTo(13.79f, 13.0f);
        r12.horizontalLineToRelative(-1.04f);
        r12.verticalLineToRelative(-1.25f);
        r12.curveToRelative(0.0f, -0.41f, -0.34f, -0.75f, -0.75f, -0.75f);
        r12.reflectiveCurveToRelative(-0.75f, 0.34f, -0.75f, 0.75f);
        r12.verticalLineTo(13.0f);
        r12.horizontalLineToRelative(-1.04f);
        r12.curveToRelative(-0.45f, 0.0f, -0.67f, 0.54f, -0.35f, 0.85f);
        r12.lineToRelative(1.79f, 1.79f);
        r12.curveToRelative(0.2f, 0.2f, 0.51f, 0.2f, 0.71f, 0.0f);
        r12.lineToRelative(1.79f, -1.79f);
        r12.curveTo(14.46f, 13.54f, 14.24f, 13.0f, 13.79f, 13.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _reduceCapacity = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
