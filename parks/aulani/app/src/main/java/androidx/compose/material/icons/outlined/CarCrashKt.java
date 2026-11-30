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

/* JADX INFO: compiled from: CarCrash.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_carCrash", "Landroidx/compose/ui/graphics/vector/ImageVector;", "CarCrash", "Landroidx/compose/material/icons/Icons$Outlined;", "getCarCrash", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CarCrashKt {
    private static ImageVector _carCrash;

    static {
    }

    public static final ImageVector getCarCrash(Icons.Outlined r19) {
        ImageVector r0 = _carCrash;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.CarCrash", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(18.0f, 1.0f);
        r12.curveToRelative(-2.76f, 0.0f, -5.0f, 2.24f, -5.0f, 5.0f);
        r12.reflectiveCurveToRelative(2.24f, 5.0f, 5.0f, 5.0f);
        r12.reflectiveCurveToRelative(5.0f, -2.24f, 5.0f, -5.0f);
        r12.reflectiveCurveTo(20.76f, 1.0f, 18.0f, 1.0f);
        r12.close();
        r12.moveTo(18.5f, 7.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.verticalLineTo(3.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.verticalLineTo(7.0f);
        r12.close();
        r12.moveTo(18.5f, 8.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.verticalLineTo(8.0f);
        r12.horizontalLineTo(18.5f);
        r12.close();
        r12.moveTo(6.0f, 13.5f);
        r12.curveTo(6.0f, 12.67f, 6.67f, 12.0f, 7.5f, 12.0f);
        r12.reflectiveCurveTo(9.0f, 12.67f, 9.0f, 13.5f);
        r12.reflectiveCurveTo(8.33f, 15.0f, 7.5f, 15.0f);
        r12.reflectiveCurveTo(6.0f, 14.33f, 6.0f, 13.5f);
        r12.close();
        r12.moveTo(19.0f, 12.93f);
        r12.curveToRelative(0.65f, -0.09f, 1.34f, -0.28f, 2.0f, -0.6f);
        r12.horizontalLineToRelative(0.0f);
        r12.verticalLineTo(19.0f);
        r12.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.horizontalLineTo(6.0f);
        r12.verticalLineToRelative(1.0f);
        r12.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r12.horizontalLineTo(4.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.verticalLineToRelative(-8.0f);
        r12.lineToRelative(2.08f, -5.99f);
        r12.curveTo(5.29f, 4.42f, 5.84f, 4.0f, 6.5f, 4.0f);
        r12.lineToRelative(4.79f, 0.0f);
        r12.curveTo(11.1f, 4.63f, 11.0f, 5.31f, 11.0f, 6.0f);
        r12.horizontalLineTo(6.85f);
        r12.lineTo(5.81f, 9.0f);
        r12.horizontalLineToRelative(5.86f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.36f, 0.75f, 0.84f, 1.43f, 1.43f, 2.0f);
        r12.lineTo(5.0f, 11.0f);
        r12.verticalLineToRelative(5.0f);
        r12.horizontalLineToRelative(14.0f);
        r12.lineTo(19.0f, 12.93f);
        r12.close();
        r12.moveTo(17.91f, 13.0f);
        r12.curveToRelative(-0.89f, -0.01f, -1.74f, -0.19f, -2.53f, -0.51f);
        r12.curveTo(15.15f, 12.76f, 15.0f, 13.11f, 15.0f, 13.5f);
        r12.curveToRelative(0.0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f);
        r12.reflectiveCurveToRelative(1.5f, -0.67f, 1.5f, -1.5f);
        r12.curveTo(18.0f, 13.32f, 17.97f, 13.16f, 17.91f, 13.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _carCrash = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
