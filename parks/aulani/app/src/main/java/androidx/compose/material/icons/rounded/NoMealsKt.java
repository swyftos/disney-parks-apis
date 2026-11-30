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

/* JADX INFO: compiled from: NoMeals.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_noMeals", "Landroidx/compose/ui/graphics/vector/ImageVector;", "NoMeals", "Landroidx/compose/material/icons/Icons$Rounded;", "getNoMeals", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class NoMealsKt {
    private static ImageVector _noMeals;

    static {
    }

    public static final ImageVector getNoMeals(Icons.Rounded r19) {
        ImageVector r0 = _noMeals;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.NoMeals", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.0f, 18.17f);
        r12.lineToRelative(-2.0f, -2.0f);
        r12.verticalLineTo(14.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        r12.verticalLineTo(6.0f);
        r12.curveToRelative(0.0f, -1.49f, 1.6f, -3.32f, 3.76f, -3.85f);
        r12.curveTo(20.39f, 2.0f, 21.0f, 2.48f, 21.0f, 3.13f);
        r12.verticalLineTo(18.17f);
        r12.close();
        r12.moveTo(21.19f, 22.61f);
        r12.curveToRelative(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        r12.lineToRelative(-9.76f, -9.76f);
        r12.curveTo(9.69f, 12.94f, 9.36f, 13.0f, 9.0f, 13.0f);
        r12.verticalLineToRelative(8.0f);
        r12.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r12.reflectiveCurveToRelative(-1.0f, -0.45f, -1.0f, -1.0f);
        r12.verticalLineToRelative(-8.0f);
        r12.curveToRelative(-2.21f, 0.0f, -4.0f, -1.79f, -4.0f, -4.0f);
        r12.verticalLineTo(5.83f);
        r12.lineTo(1.39f, 4.22f);
        r12.curveTo(1.0f, 3.83f, 1.0f, 3.2f, 1.39f, 2.81f);
        r12.curveToRelative(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        r12.lineToRelative(18.38f, 18.38f);
        r12.curveTo(21.58f, 21.58f, 21.58f, 22.22f, 21.19f, 22.61f);
        r12.close();
        r12.moveTo(6.17f, 9.0f);
        r12.lineTo(5.0f, 7.83f);
        r12.verticalLineTo(9.0f);
        r12.horizontalLineTo(6.17f);
        r12.close();
        r12.moveTo(13.0f, 9.0f);
        r12.verticalLineTo(3.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.reflectiveCurveToRelative(-1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(5.17f);
        r12.lineToRelative(1.85f, 1.85f);
        r12.curveTo(12.94f, 9.69f, 13.0f, 9.36f, 13.0f, 9.0f);
        r12.close();
        r12.moveTo(9.0f, 3.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.reflectiveCurveTo(7.0f, 2.45f, 7.0f, 3.0f);
        r12.verticalLineToRelative(1.17f);
        r12.lineToRelative(2.0f, 2.0f);
        r12.verticalLineTo(3.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _noMeals = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
