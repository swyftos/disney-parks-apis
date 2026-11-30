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

/* JADX INFO: compiled from: PointOfSale.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_pointOfSale", "Landroidx/compose/ui/graphics/vector/ImageVector;", "PointOfSale", "Landroidx/compose/material/icons/Icons$Outlined;", "getPointOfSale", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PointOfSaleKt {
    private static ImageVector _pointOfSale;

    static {
    }

    public static final ImageVector getPointOfSale(Icons.Outlined r19) {
        ImageVector r0 = _pointOfSale;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.PointOfSale", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(17.0f, 2.0f);
        r12.horizontalLineTo(7.0f);
        r12.curveTo(5.9f, 2.0f, 5.0f, 2.9f, 5.0f, 4.0f);
        r12.verticalLineToRelative(2.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(10.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineTo(4.0f);
        r12.curveTo(19.0f, 2.9f, 18.1f, 2.0f, 17.0f, 2.0f);
        r12.close();
        r12.moveTo(17.0f, 6.0f);
        r12.horizontalLineTo(7.0f);
        r12.verticalLineTo(4.0f);
        r12.horizontalLineToRelative(10.0f);
        r12.verticalLineTo(6.0f);
        r12.close();
        r12.moveTo(20.0f, 22.0f);
        r12.horizontalLineTo(4.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.horizontalLineToRelative(20.0f);
        r12.verticalLineToRelative(1.0f);
        r12.curveTo(22.0f, 21.1f, 21.1f, 22.0f, 20.0f, 22.0f);
        r12.close();
        r12.moveTo(18.53f, 10.19f);
        r12.curveTo(18.21f, 9.47f, 17.49f, 9.0f, 16.7f, 9.0f);
        r12.horizontalLineTo(7.3f);
        r12.curveToRelative(-0.79f, 0.0f, -1.51f, 0.47f, -1.83f, 1.19f);
        r12.lineTo(2.0f, 18.0f);
        r12.horizontalLineToRelative(20.0f);
        r12.lineTo(18.53f, 10.19f);
        r12.close();
        r12.moveTo(9.5f, 16.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.curveTo(8.22f, 16.0f, 8.0f, 15.78f, 8.0f, 15.5f);
        r12.curveTo(8.0f, 15.22f, 8.22f, 15.0f, 8.5f, 15.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.curveToRelative(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
        r12.curveTo(10.0f, 15.78f, 9.78f, 16.0f, 9.5f, 16.0f);
        r12.close();
        r12.moveTo(9.5f, 14.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.curveTo(8.22f, 14.0f, 8.0f, 13.78f, 8.0f, 13.5f);
        r12.curveTo(8.0f, 13.22f, 8.22f, 13.0f, 8.5f, 13.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.curveToRelative(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
        r12.curveTo(10.0f, 13.78f, 9.78f, 14.0f, 9.5f, 14.0f);
        r12.close();
        r12.moveTo(9.5f, 12.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.curveTo(8.22f, 12.0f, 8.0f, 11.78f, 8.0f, 11.5f);
        r12.curveTo(8.0f, 11.22f, 8.22f, 11.0f, 8.5f, 11.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.curveToRelative(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
        r12.curveTo(10.0f, 11.78f, 9.78f, 12.0f, 9.5f, 12.0f);
        r12.close();
        r12.moveTo(12.5f, 16.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        r12.curveToRelative(0.0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f);
        r12.horizontalLineToRelative(1.0f);
        r12.curveToRelative(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
        r12.curveTo(13.0f, 15.78f, 12.78f, 16.0f, 12.5f, 16.0f);
        r12.close();
        r12.moveTo(12.5f, 14.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        r12.curveToRelative(0.0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f);
        r12.horizontalLineToRelative(1.0f);
        r12.curveToRelative(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
        r12.curveTo(13.0f, 13.78f, 12.78f, 14.0f, 12.5f, 14.0f);
        r12.close();
        r12.moveTo(12.5f, 12.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        r12.curveToRelative(0.0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f);
        r12.horizontalLineToRelative(1.0f);
        r12.curveToRelative(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
        r12.curveTo(13.0f, 11.78f, 12.78f, 12.0f, 12.5f, 12.0f);
        r12.close();
        r12.moveTo(15.5f, 16.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        r12.curveToRelative(0.0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f);
        r12.horizontalLineToRelative(1.0f);
        r12.curveToRelative(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
        r12.curveTo(16.0f, 15.78f, 15.78f, 16.0f, 15.5f, 16.0f);
        r12.close();
        r12.moveTo(15.5f, 14.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        r12.curveToRelative(0.0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f);
        r12.horizontalLineToRelative(1.0f);
        r12.curveToRelative(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
        r12.curveTo(16.0f, 13.78f, 15.78f, 14.0f, 15.5f, 14.0f);
        r12.close();
        r12.moveTo(15.5f, 12.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        r12.curveToRelative(0.0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f);
        r12.horizontalLineToRelative(1.0f);
        r12.curveToRelative(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
        r12.curveTo(16.0f, 11.78f, 15.78f, 12.0f, 15.5f, 12.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _pointOfSale = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
