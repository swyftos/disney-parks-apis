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

/* JADX INFO: compiled from: Stairs.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_stairs", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Stairs", "Landroidx/compose/material/icons/Icons$Outlined;", "getStairs", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class StairsKt {
    private static ImageVector _stairs;

    static {
    }

    public static final ImageVector getStairs(Icons.Outlined r19) {
        ImageVector r0 = _stairs;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Stairs", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(19.0f, 5.0f);
        r12.verticalLineToRelative(14.0f);
        r12.horizontalLineTo(5.0f);
        r12.verticalLineTo(5.0f);
        r12.horizontalLineTo(19.0f);
        r12.moveTo(19.0f, 3.0f);
        r12.horizontalLineTo(5.0f);
        r12.curveTo(3.9f, 3.0f, 3.0f, 3.9f, 3.0f, 5.0f);
        r12.verticalLineToRelative(14.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(14.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineTo(5.0f);
        r12.curveTo(21.0f, 3.9f, 20.1f, 3.0f, 19.0f, 3.0f);
        r12.lineTo(19.0f, 3.0f);
        r12.close();
        r12.moveTo(18.0f, 6.0f);
        r12.horizontalLineToRelative(-4.42f);
        r12.verticalLineToRelative(3.33f);
        r12.horizontalLineTo(11.0f);
        r12.verticalLineToRelative(3.33f);
        r12.horizontalLineTo(8.42f);
        r12.verticalLineTo(16.0f);
        r12.horizontalLineTo(6.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(4.42f);
        r12.verticalLineToRelative(-3.33f);
        r12.horizontalLineTo(13.0f);
        r12.verticalLineToRelative(-3.33f);
        r12.horizontalLineToRelative(2.58f);
        r12.verticalLineTo(8.0f);
        r12.horizontalLineTo(18.0f);
        r12.verticalLineTo(6.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _stairs = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
