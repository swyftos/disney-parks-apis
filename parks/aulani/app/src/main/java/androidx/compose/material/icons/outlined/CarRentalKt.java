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

/* JADX INFO: compiled from: CarRental.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_carRental", "Landroidx/compose/ui/graphics/vector/ImageVector;", "CarRental", "Landroidx/compose/material/icons/Icons$Outlined;", "getCarRental", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CarRentalKt {
    private static ImageVector _carRental;

    static {
    }

    public static final ImageVector getCarRental(Icons.Outlined r20) {
        ImageVector r0 = _carRental;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.CarRental", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(9.0f, 16.5f);
        r12.moveToRelative(-1.0f, 0.0f);
        r12.arcToRelative(1.0f, 1.0f, 0.0f, true, true, 2.0f, 0.0f);
        r12.arcToRelative(1.0f, 1.0f, 0.0f, true, true, -2.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(15.0f, 16.5f);
        r15.moveToRelative(-1.0f, 0.0f);
        r15.arcToRelative(1.0f, 1.0f, 0.0f, true, true, 2.0f, 0.0f);
        r15.arcToRelative(1.0f, 1.0f, 0.0f, true, true, -2.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(17.25f, 9.6f);
        r18.curveToRelative(-0.02f, -0.02f, -0.03f, -0.04f, -0.05f, -0.07f);
        r18.curveTo(16.82f, 9.01f, 16.28f, 9.0f, 16.28f, 9.0f);
        r18.horizontalLineTo(7.72f);
        r18.curveToRelative(0.0f, 0.0f, -0.54f, 0.01f, -0.92f, 0.54f);
        r18.curveTo(6.78f, 9.56f, 6.77f, 9.58f, 6.75f, 9.6f);
        r18.curveTo(6.68f, 9.71f, 6.61f, 9.84f, 6.56f, 10.0f);
        r18.curveTo(6.34f, 10.66f, 5.82f, 12.22f, 5.0f, 14.69f);
        r18.verticalLineToRelative(6.5f);
        r18.curveTo(5.0f, 21.64f, 5.35f, 22.0f, 5.78f, 22.0f);
        r18.horizontalLineToRelative(0.44f);
        r18.curveTo(6.65f, 22.0f, 7.0f, 21.64f, 7.0f, 21.19f);
        r18.verticalLineTo(20.0f);
        r18.horizontalLineToRelative(10.0f);
        r18.verticalLineToRelative(1.19f);
        r18.curveToRelative(0.0f, 0.45f, 0.34f, 0.81f, 0.78f, 0.81f);
        r18.horizontalLineToRelative(0.44f);
        r18.curveToRelative(0.43f, 0.0f, 0.78f, -0.36f, 0.78f, -0.81f);
        r18.verticalLineToRelative(-6.5f);
        r18.curveToRelative(-0.82f, -2.46f, -1.34f, -4.03f, -1.56f, -4.69f);
        r18.curveTo(17.39f, 9.84f, 17.32f, 9.71f, 17.25f, 9.6f);
        r18.close();
        r18.moveTo(8.33f, 11.0f);
        r18.horizontalLineToRelative(7.34f);
        r18.lineToRelative(0.23f, 0.69f);
        r18.lineTo(16.33f, 13.0f);
        r18.horizontalLineTo(7.67f);
        r18.lineTo(8.33f, 11.0f);
        r18.close();
        r18.moveTo(17.0f, 18.0f);
        r18.horizontalLineTo(7.0f);
        r18.verticalLineToRelative(-2.99f);
        r18.verticalLineTo(15.0f);
        r18.horizontalLineToRelative(10.0f);
        r18.verticalLineToRelative(0.01f);
        r18.verticalLineTo(18.0f);
        r18.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r19 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(10.83f, 3.0f);
        r112.curveTo(10.41f, 1.83f, 9.3f, 1.0f, 8.0f, 1.0f);
        r112.curveTo(6.34f, 1.0f, 5.0f, 2.34f, 5.0f, 4.0f);
        r112.curveToRelative(0.0f, 1.65f, 1.34f, 3.0f, 3.0f, 3.0f);
        r112.curveToRelative(1.3f, 0.0f, 2.41f, -0.84f, 2.83f, -2.0f);
        r112.horizontalLineTo(16.0f);
        r112.verticalLineToRelative(2.0f);
        r112.horizontalLineToRelative(2.0f);
        r112.verticalLineTo(5.0f);
        r112.horizontalLineToRelative(1.0f);
        r112.verticalLineTo(3.0f);
        r112.horizontalLineTo(10.83f);
        r112.close();
        r112.moveTo(8.0f, 5.0f);
        r112.curveTo(7.45f, 5.0f, 7.0f, 4.55f, 7.0f, 4.0f);
        r112.reflectiveCurveToRelative(0.45f, -1.0f, 1.0f, -1.0f);
        r112.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r112.reflectiveCurveTo(8.55f, 5.0f, 8.0f, 5.0f);
        r112.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r9, "", r19, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _carRental = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
