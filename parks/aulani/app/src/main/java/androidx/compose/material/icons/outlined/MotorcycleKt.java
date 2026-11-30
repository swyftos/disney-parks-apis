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

/* JADX INFO: compiled from: Motorcycle.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_motorcycle", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Motorcycle", "Landroidx/compose/material/icons/Icons$Outlined;", "getMotorcycle", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MotorcycleKt {
    private static ImageVector _motorcycle;

    static {
    }

    public static final ImageVector getMotorcycle(Icons.Outlined r19) {
        ImageVector r0 = _motorcycle;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Motorcycle", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.72f, 11.0f);
        r12.lineToRelative(-2.0f, 2.0f);
        r12.horizontalLineToRelative(-0.77f);
        r12.lineToRelative(-0.25f, -0.69f);
        r12.curveToRelative(-0.18f, -0.48f, -0.42f, -0.92f, -0.72f, -1.31f);
        r12.horizontalLineToRelative(3.74f);
        r12.moveToRelative(2.69f, -6.0f);
        r12.horizontalLineTo(11.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(3.59f);
        r12.lineToRelative(2.0f, 2.0f);
        r12.horizontalLineTo(5.0f);
        r12.curveToRelative(-2.8f, 0.0f, -5.0f, 2.2f, -5.0f, 5.0f);
        r12.reflectiveCurveToRelative(2.2f, 5.0f, 5.0f, 5.0f);
        r12.curveToRelative(2.46f, 0.0f, 4.45f, -1.69f, 4.9f, -4.0f);
        r12.horizontalLineToRelative(1.65f);
        r12.lineToRelative(2.77f, -2.77f);
        r12.curveToRelative(-0.21f, 0.54f, -0.32f, 1.14f, -0.32f, 1.77f);
        r12.curveToRelative(0.0f, 2.8f, 2.2f, 5.0f, 5.0f, 5.0f);
        r12.reflectiveCurveToRelative(5.0f, -2.2f, 5.0f, -5.0f);
        r12.curveToRelative(0.0f, -2.65f, -1.97f, -4.77f, -4.56f, -4.97f);
        r12.lineTo(15.41f, 5.0f);
        r12.close();
        r12.moveTo(19.0f, 17.0f);
        r12.curveToRelative(-1.66f, 0.0f, -3.0f, -1.34f, -3.0f, -3.0f);
        r12.reflectiveCurveToRelative(1.34f, -3.0f, 3.0f, -3.0f);
        r12.reflectiveCurveToRelative(3.0f, 1.34f, 3.0f, 3.0f);
        r12.reflectiveCurveToRelative(-1.34f, 3.0f, -3.0f, 3.0f);
        r12.close();
        r12.moveTo(5.0f, 17.0f);
        r12.curveToRelative(-1.63f, 0.0f, -3.0f, -1.37f, -3.0f, -3.0f);
        r12.reflectiveCurveToRelative(1.37f, -3.0f, 3.0f, -3.0f);
        r12.curveToRelative(1.28f, 0.0f, 2.4f, 0.85f, 2.82f, 2.0f);
        r12.horizontalLineTo(5.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.82f);
        r12.curveTo(7.4f, 16.15f, 6.28f, 17.0f, 5.0f, 17.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _motorcycle = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
