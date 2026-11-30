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

/* JADX INFO: compiled from: CarRepair.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_carRepair", "Landroidx/compose/ui/graphics/vector/ImageVector;", "CarRepair", "Landroidx/compose/material/icons/Icons$Filled;", "getCarRepair", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CarRepairKt {
    private static ImageVector _carRepair;

    static {
    }

    public static final ImageVector getCarRepair(Icons.Filled r19) {
        ImageVector r0 = _carRepair;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.CarRepair", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(16.22f, 12.0f);
        r12.curveToRelative(0.68f, 0.0f, 1.22f, -0.54f, 1.22f, -1.22f);
        r12.curveToRelative(0.0f, -0.67f, -0.54f, -1.22f, -1.22f, -1.22f);
        r12.reflectiveCurveTo(15.0f, 10.11f, 15.0f, 10.78f);
        r12.curveTo(15.0f, 11.46f, 15.55f, 12.0f, 16.22f, 12.0f);
        r12.close();
        r12.moveTo(6.56f, 10.78f);
        r12.curveToRelative(0.0f, 0.67f, 0.54f, 1.22f, 1.22f, 1.22f);
        r12.reflectiveCurveTo(9.0f, 11.46f, 9.0f, 10.78f);
        r12.curveToRelative(0.0f, -0.67f, -0.54f, -1.22f, -1.22f, -1.22f);
        r12.reflectiveCurveTo(6.56f, 10.11f, 6.56f, 10.78f);
        r12.close();
        r12.moveTo(7.61f, 4.0f);
        r12.lineTo(6.28f, 8.0f);
        r12.horizontalLineToRelative(11.43f);
        r12.lineToRelative(-1.33f, -4.0f);
        r12.horizontalLineTo(7.61f);
        r12.close();
        r12.moveTo(16.28f, 3.0f);
        r12.curveToRelative(0.0f, 0.0f, 0.54f, 0.01f, 0.92f, 0.54f);
        r12.curveToRelative(0.02f, 0.02f, 0.03f, 0.04f, 0.05f, 0.07f);
        r12.curveToRelative(0.07f, 0.11f, 0.14f, 0.24f, 0.19f, 0.4f);
        r12.curveTo(17.66f, 4.66f, 19.0f, 8.69f, 19.0f, 8.69f);
        r12.verticalLineToRelative(6.5f);
        r12.curveToRelative(0.0f, 0.45f, -0.35f, 0.81f, -0.78f, 0.81f);
        r12.horizontalLineToRelative(-0.44f);
        r12.curveTo(17.35f, 16.0f, 17.0f, 15.64f, 17.0f, 15.19f);
        r12.verticalLineTo(14.0f);
        r12.horizontalLineTo(7.0f);
        r12.verticalLineToRelative(1.19f);
        r12.curveTo(7.0f, 15.64f, 6.65f, 16.0f, 6.22f, 16.0f);
        r12.horizontalLineTo(5.78f);
        r12.curveTo(5.35f, 16.0f, 5.0f, 15.64f, 5.0f, 15.19f);
        r12.verticalLineToRelative(-6.5f);
        r12.curveToRelative(0.0f, 0.0f, 1.34f, -4.02f, 1.55f, -4.69f);
        r12.curveToRelative(0.05f, -0.16f, 0.12f, -0.28f, 0.19f, -0.4f);
        r12.curveTo(6.77f, 3.58f, 6.78f, 3.56f, 6.8f, 3.54f);
        r12.curveTo(7.18f, 3.01f, 7.72f, 3.0f, 7.72f, 3.0f);
        r12.horizontalLineTo(16.28f);
        r12.close();
        r12.moveTo(4.0f, 17.01f);
        r12.horizontalLineToRelative(16.0f);
        r12.verticalLineTo(19.0f);
        r12.horizontalLineToRelative(-7.0f);
        r12.verticalLineToRelative(3.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(-3.0f);
        r12.horizontalLineTo(4.0f);
        r12.verticalLineTo(17.01f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _carRepair = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
