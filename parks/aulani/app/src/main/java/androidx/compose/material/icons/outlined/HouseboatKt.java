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

/* JADX INFO: compiled from: Houseboat.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_houseboat", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Houseboat", "Landroidx/compose/material/icons/Icons$Outlined;", "getHouseboat", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class HouseboatKt {
    private static ImageVector _houseboat;

    static {
    }

    public static final ImageVector getHouseboat(Icons.Outlined r19) {
        ImageVector r0 = _houseboat;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Houseboat", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 16.0f);
        r12.curveToRelative(-1.95f, 0.0f, -2.1f, 1.0f, -3.34f, 1.0f);
        r12.curveToRelative(-1.19f, 0.0f, -1.42f, -1.0f, -3.33f, -1.0f);
        r12.curveTo(3.38f, 16.0f, 3.24f, 17.0f, 2.0f, 17.0f);
        r12.verticalLineToRelative(2.0f);
        r12.curveToRelative(1.9f, 0.0f, 2.17f, -1.0f, 3.35f, -1.0f);
        r12.curveToRelative(1.19f, 0.0f, 1.42f, 1.0f, 3.33f, 1.0f);
        r12.curveToRelative(1.95f, 0.0f, 2.08f, -1.0f, 3.32f, -1.0f);
        r12.reflectiveCurveToRelative(1.37f, 1.0f, 3.32f, 1.0f);
        r12.curveToRelative(1.91f, 0.0f, 2.14f, -1.0f, 3.33f, -1.0f);
        r12.curveToRelative(1.18f, 0.0f, 1.45f, 1.0f, 3.35f, 1.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.curveToRelative(-1.24f, 0.0f, -1.38f, -1.0f, -3.33f, -1.0f);
        r12.curveToRelative(-1.91f, 0.0f, -2.14f, 1.0f, -3.33f, 1.0f);
        r12.curveTo(14.1f, 17.0f, 13.95f, 16.0f, 12.0f, 16.0f);
        r12.close();
        r12.moveTo(20.34f, 11.34f);
        r12.lineToRelative(-1.37f, 1.37f);
        r12.curveTo(18.78f, 12.89f, 18.52f, 13.0f, 18.26f, 13.0f);
        r12.horizontalLineTo(17.0f);
        r12.verticalLineTo(9.65f);
        r12.lineToRelative(1.32f, 0.97f);
        r12.lineTo(19.5f, 9.0f);
        r12.lineTo(12.0f, 3.5f);
        r12.lineTo(4.5f, 9.0f);
        r12.lineToRelative(1.18f, 1.61f);
        r12.lineTo(7.0f, 9.65f);
        r12.verticalLineTo(13.0f);
        r12.horizontalLineTo(5.74f);
        r12.curveToRelative(-0.27f, 0.0f, -0.52f, -0.11f, -0.71f, -0.29f);
        r12.lineToRelative(-1.37f, -1.37f);
        r12.lineToRelative(-1.41f, 1.41f);
        r12.lineToRelative(1.37f, 1.37f);
        r12.curveTo(4.18f, 14.68f, 4.95f, 15.0f, 5.74f, 15.0f);
        r12.horizontalLineToRelative(12.51f);
        r12.curveToRelative(0.8f, 0.0f, 1.56f, -0.32f, 2.12f, -0.88f);
        r12.lineToRelative(1.37f, -1.37f);
        r12.lineTo(20.34f, 11.34f);
        r12.close();
        r12.moveTo(13.0f, 13.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineTo(9.0f);
        r12.verticalLineTo(8.18f);
        r12.lineToRelative(3.0f, -2.2f);
        r12.lineToRelative(3.0f, 2.2f);
        r12.verticalLineTo(13.0f);
        r12.horizontalLineTo(13.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _houseboat = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
