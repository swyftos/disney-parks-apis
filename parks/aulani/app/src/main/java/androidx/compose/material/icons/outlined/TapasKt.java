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

/* JADX INFO: compiled from: Tapas.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_tapas", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Tapas", "Landroidx/compose/material/icons/Icons$Outlined;", "getTapas", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TapasKt {
    private static ImageVector _tapas;

    static {
    }

    public static final ImageVector getTapas(Icons.Outlined r19) {
        ImageVector r0 = _tapas;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Tapas", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(22.0f, 10.0f);
        r12.verticalLineTo(1.0f);
        r12.horizontalLineToRelative(-8.0f);
        r12.verticalLineToRelative(9.0f);
        r12.curveToRelative(0.0f, 1.86f, 1.28f, 3.41f, 3.0f, 3.86f);
        r12.verticalLineTo(21.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(6.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(-7.14f);
        r12.curveTo(20.72f, 13.41f, 22.0f, 11.86f, 22.0f, 10.0f);
        r12.close();
        r12.moveTo(20.0f, 3.0f);
        r12.verticalLineToRelative(3.0f);
        r12.horizontalLineToRelative(-4.0f);
        r12.verticalLineTo(3.0f);
        r12.horizontalLineTo(20.0f);
        r12.close();
        r12.moveTo(16.0f, 10.0f);
        r12.verticalLineTo(8.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.verticalLineToRelative(2.0f);
        r12.curveToRelative(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        r12.reflectiveCurveTo(16.0f, 11.1f, 16.0f, 10.0f);
        r12.close();
        r12.moveTo(10.0f, 9.0f);
        r12.horizontalLineTo(8.0f);
        r12.verticalLineTo(8.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.curveToRelative(1.38f, 0.0f, 2.5f, -1.12f, 2.5f, -2.5f);
        r12.curveTo(12.5f, 4.12f, 11.38f, 3.0f, 10.0f, 3.0f);
        r12.horizontalLineTo(8.0f);
        r12.verticalLineTo(1.0f);
        r12.horizontalLineTo(6.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineTo(4.0f);
        r12.curveTo(2.62f, 3.0f, 1.5f, 4.12f, 1.5f, 5.5f);
        r12.curveTo(1.5f, 6.88f, 2.62f, 8.0f, 4.0f, 8.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineTo(4.0f);
        r12.curveToRelative(-1.38f, 0.0f, -2.5f, 1.12f, -2.5f, 2.5f);
        r12.curveTo(1.5f, 12.88f, 2.62f, 14.0f, 4.0f, 14.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(9.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(-9.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.curveToRelative(1.38f, 0.0f, 2.5f, -1.12f, 2.5f, -2.5f);
        r12.curveTo(12.5f, 10.12f, 11.38f, 9.0f, 10.0f, 9.0f);
        r12.close();
        r12.moveTo(4.0f, 6.0f);
        r12.curveTo(3.72f, 6.0f, 3.5f, 5.78f, 3.5f, 5.5f);
        r12.reflectiveCurveTo(3.72f, 5.0f, 4.0f, 5.0f);
        r12.horizontalLineToRelative(6.0f);
        r12.curveToRelative(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
        r12.reflectiveCurveTo(10.28f, 6.0f, 10.0f, 6.0f);
        r12.horizontalLineTo(4.0f);
        r12.close();
        r12.moveTo(10.0f, 12.0f);
        r12.horizontalLineTo(4.0f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        r12.reflectiveCurveTo(3.72f, 11.0f, 4.0f, 11.0f);
        r12.horizontalLineToRelative(6.0f);
        r12.curveToRelative(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
        r12.reflectiveCurveTo(10.28f, 12.0f, 10.0f, 12.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _tapas = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
