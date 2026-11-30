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

/* JADX INFO: compiled from: LightbulbCircle.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_lightbulbCircle", "Landroidx/compose/ui/graphics/vector/ImageVector;", "LightbulbCircle", "Landroidx/compose/material/icons/Icons$Outlined;", "getLightbulbCircle", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LightbulbCircleKt {
    private static ImageVector _lightbulbCircle;

    static {
    }

    public static final ImageVector getLightbulbCircle(Icons.Outlined r19) {
        ImageVector r0 = _lightbulbCircle;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.LightbulbCircle", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 2.0f);
        r12.curveTo(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        r12.reflectiveCurveToRelative(4.48f, 10.0f, 10.0f, 10.0f);
        r12.reflectiveCurveToRelative(10.0f, -4.48f, 10.0f, -10.0f);
        r12.reflectiveCurveTo(17.52f, 2.0f, 12.0f, 2.0f);
        r12.close();
        r12.moveTo(12.0f, 20.0f);
        r12.curveToRelative(-4.41f, 0.0f, -8.0f, -3.59f, -8.0f, -8.0f);
        r12.reflectiveCurveToRelative(3.59f, -8.0f, 8.0f, -8.0f);
        r12.reflectiveCurveToRelative(8.0f, 3.59f, 8.0f, 8.0f);
        r12.reflectiveCurveTo(16.41f, 20.0f, 12.0f, 20.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(12.0f, 19.0f);
        r15.curveToRelative(0.83f, 0.0f, 1.5f, -0.67f, 1.5f, -1.5f);
        r15.horizontalLineToRelative(-3.0f);
        r15.curveTo(10.5f, 18.33f, 11.17f, 19.0f, 12.0f, 19.0f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(9.0f, 15.0f);
        r2.horizontalLineToRelative(6.0f);
        r2.verticalLineToRelative(1.5f);
        r2.horizontalLineToRelative(-6.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r18 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(12.0f, 5.0f);
        r112.curveToRelative(-2.76f, 0.0f, -5.0f, 2.24f, -5.0f, 5.0f);
        r112.curveToRelative(0.0f, 1.64f, 0.8f, 3.09f, 2.03f, 4.0f);
        r112.horizontalLineToRelative(5.95f);
        r112.curveTo(16.2f, 13.09f, 17.0f, 11.64f, 17.0f, 10.0f);
        r112.curveTo(17.0f, 7.24f, 14.76f, 5.0f, 12.0f, 5.0f);
        r112.close();
        r112.moveTo(14.43f, 12.5f);
        r112.horizontalLineTo(9.57f);
        r112.curveTo(8.89f, 11.84f, 8.5f, 10.95f, 8.5f, 10.0f);
        r112.curveToRelative(0.0f, -1.93f, 1.57f, -3.5f, 3.5f, -3.5f);
        r112.reflectiveCurveToRelative(3.5f, 1.57f, 3.5f, 3.5f);
        r112.curveTo(15.5f, 10.95f, 15.11f, 11.84f, 14.43f, 12.5f);
        r112.close();
        ImageVector r20 = ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r9, "", r18, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _lightbulbCircle = r20;
        Intrinsics.checkNotNull(r20);
        return r20;
    }
}
