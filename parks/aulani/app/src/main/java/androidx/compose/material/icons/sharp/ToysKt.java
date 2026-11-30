package androidx.compose.material.icons.sharp;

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

/* JADX INFO: compiled from: Toys.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_toys", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Toys", "Landroidx/compose/material/icons/Icons$Sharp;", "getToys", "(Landroidx/compose/material/icons/Icons$Sharp;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ToysKt {
    private static ImageVector _toys;

    static {
    }

    public static final ImageVector getToys(Icons.Sharp r19) {
        ImageVector r0 = _toys;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Sharp.Toys", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(18.72f, 10.0f);
        r12.lineToRelative(-2.0f, -6.0f);
        r12.horizontalLineTo(7.28f);
        r12.lineTo(5.81f, 8.4f);
        r12.lineTo(4.41f, 7.0f);
        r12.lineToRelative(1.0f, -1.0f);
        r12.lineTo(4.0f, 4.59f);
        r12.lineTo(0.59f, 8.0f);
        r12.lineTo(2.0f, 9.41f);
        r12.lineToRelative(1.0f, -1.0f);
        r12.lineTo(4.59f, 10.0f);
        r12.horizontalLineTo(2.0f);
        r12.verticalLineToRelative(8.0f);
        r12.horizontalLineToRelative(2.18f);
        r12.curveTo(4.59f, 19.16f, 5.7f, 20.0f, 7.0f, 20.0f);
        r12.curveToRelative(1.3f, 0.0f, 2.4f, -0.84f, 2.82f, -2.0f);
        r12.horizontalLineToRelative(4.37f);
        r12.curveToRelative(0.41f, 1.16f, 1.51f, 2.0f, 2.82f, 2.0f);
        r12.curveToRelative(1.3f, 0.0f, 2.41f, -0.84f, 2.82f, -2.0f);
        r12.horizontalLineTo(22.0f);
        r12.verticalLineToRelative(-8.0f);
        r12.horizontalLineTo(18.72f);
        r12.close();
        r12.moveTo(7.0f, 18.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.reflectiveCurveToRelative(0.45f, -1.0f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r12.reflectiveCurveTo(7.55f, 18.0f, 7.0f, 18.0f);
        r12.close();
        r12.moveTo(11.0f, 10.0f);
        r12.horizontalLineTo(7.41f);
        r12.lineTo(7.39f, 9.98f);
        r12.lineTo(8.72f, 6.0f);
        r12.curveToRelative(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        r12.horizontalLineTo(11.0f);
        r12.verticalLineTo(10.0f);
        r12.close();
        r12.moveTo(13.0f, 10.0f);
        r12.verticalLineTo(6.0f);
        r12.horizontalLineToRelative(2.28f);
        r12.lineToRelative(1.33f, 4.0f);
        r12.horizontalLineTo(13.0f);
        r12.close();
        r12.moveTo(17.0f, 18.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.reflectiveCurveToRelative(0.45f, -1.0f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r12.reflectiveCurveTo(17.55f, 18.0f, 17.0f, 18.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _toys = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
