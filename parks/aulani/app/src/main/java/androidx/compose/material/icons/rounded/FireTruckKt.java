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

/* JADX INFO: compiled from: FireTruck.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_fireTruck", "Landroidx/compose/ui/graphics/vector/ImageVector;", "FireTruck", "Landroidx/compose/material/icons/Icons$Rounded;", "getFireTruck", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FireTruckKt {
    private static ImageVector _fireTruck;

    static {
    }

    public static final ImageVector getFireTruck(Icons.Rounded r19) {
        ImageVector r0 = _fireTruck;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.FireTruck", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(22.9f, 10.69f);
        r12.lineToRelative(-1.44f, -4.32f);
        r12.curveTo(21.18f, 5.55f, 20.42f, 5.0f, 19.56f, 5.0f);
        r12.horizontalLineTo(19.0f);
        r12.verticalLineTo(4.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        r12.verticalLineToRelative(4.0f);
        r12.horizontalLineTo(3.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        r12.verticalLineToRelative(3.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.curveToRelative(0.0f, 1.66f, 1.34f, 3.0f, 3.0f, 3.0f);
        r12.reflectiveCurveToRelative(3.0f, -1.34f, 3.0f, -3.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.curveToRelative(0.0f, 1.66f, 1.34f, 3.0f, 3.0f, 3.0f);
        r12.reflectiveCurveToRelative(3.0f, -1.34f, 3.0f, -3.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineToRelative(-4.68f);
        r12.curveTo(23.0f, 11.11f, 22.97f, 10.9f, 22.9f, 10.69f);
        r12.close();
        r12.moveTo(7.0f, 19.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.reflectiveCurveToRelative(0.45f, -1.0f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r12.reflectiveCurveTo(7.55f, 19.0f, 7.0f, 19.0f);
        r12.close();
        r12.moveTo(17.0f, 19.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.reflectiveCurveToRelative(0.45f, -1.0f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r12.reflectiveCurveTo(17.55f, 19.0f, 17.0f, 19.0f);
        r12.close();
        r12.moveTo(14.0f, 11.0f);
        r12.verticalLineTo(7.0f);
        r12.horizontalLineToRelative(5.56f);
        r12.lineToRelative(1.33f, 4.0f);
        r12.horizontalLineTo(14.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(10.25f, 8.5f);
        r15.horizontalLineTo(10.0f);
        r15.verticalLineToRelative(-2.0f);
        r15.horizontalLineToRelative(0.25f);
        r15.curveTo(10.66f, 6.5f, 11.0f, 6.16f, 11.0f, 5.75f);
        r15.verticalLineToRelative(0.0f);
        r15.curveTo(11.0f, 5.34f, 10.66f, 5.0f, 10.25f, 5.0f);
        r15.horizontalLineToRelative(-8.5f);
        r15.curveTo(1.34f, 5.0f, 1.0f, 5.34f, 1.0f, 5.75f);
        r15.verticalLineToRelative(0.0f);
        r15.curveTo(1.0f, 6.16f, 1.34f, 6.5f, 1.75f, 6.5f);
        r15.horizontalLineTo(2.0f);
        r15.verticalLineToRelative(2.0f);
        r15.horizontalLineTo(1.75f);
        r15.curveTo(1.34f, 8.5f, 1.0f, 8.84f, 1.0f, 9.25f);
        r15.verticalLineToRelative(0.0f);
        r15.curveTo(1.0f, 9.66f, 1.34f, 10.0f, 1.75f, 10.0f);
        r15.horizontalLineToRelative(8.5f);
        r15.curveTo(10.66f, 10.0f, 11.0f, 9.66f, 11.0f, 9.25f);
        r15.verticalLineToRelative(0.0f);
        r15.curveTo(11.0f, 8.84f, 10.66f, 8.5f, 10.25f, 8.5f);
        r15.close();
        r15.moveTo(5.25f, 8.5f);
        r15.horizontalLineTo(3.5f);
        r15.verticalLineToRelative(-2.0f);
        r15.horizontalLineToRelative(1.75f);
        r15.verticalLineTo(8.5f);
        r15.close();
        r15.moveTo(8.5f, 8.5f);
        r15.horizontalLineTo(6.75f);
        r15.verticalLineToRelative(-2.0f);
        r15.horizontalLineTo(8.5f);
        r15.verticalLineTo(8.5f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _fireTruck = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
