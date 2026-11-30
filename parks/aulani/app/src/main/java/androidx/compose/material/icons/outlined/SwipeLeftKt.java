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

/* JADX INFO: compiled from: SwipeLeft.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_swipeLeft", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SwipeLeft", "Landroidx/compose/material/icons/Icons$Outlined;", "getSwipeLeft", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SwipeLeftKt {
    private static ImageVector _swipeLeft;

    static {
    }

    public static final ImageVector getSwipeLeft(Icons.Outlined r19) {
        ImageVector r0 = _swipeLeft;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.SwipeLeft", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(18.89f, 13.77f);
        r12.lineToRelative(-3.8f, -1.67f);
        r12.curveTo(14.96f, 12.04f, 14.81f, 12.0f, 14.65f, 12.0f);
        r12.horizontalLineTo(14.0f);
        r12.verticalLineTo(7.5f);
        r12.curveTo(14.0f, 6.12f, 12.88f, 5.0f, 11.5f, 5.0f);
        r12.reflectiveCurveTo(9.0f, 6.12f, 9.0f, 7.5f);
        r12.verticalLineToRelative(8.15f);
        r12.lineToRelative(-1.87f, -0.4f);
        r12.curveToRelative(-0.19f, -0.03f, -1.02f, -0.15f, -1.73f, 0.56f);
        r12.lineTo(4.0f, 17.22f);
        r12.lineToRelative(5.12f, 5.19f);
        r12.curveTo(9.49f, 22.79f, 10.0f, 23.0f, 10.53f, 23.0f);
        r12.horizontalLineToRelative(6.55f);
        r12.curveToRelative(0.98f, 0.0f, 1.81f, -0.7f, 1.97f, -1.67f);
        r12.lineToRelative(0.92f, -5.44f);
        r12.curveTo(20.12f, 15.03f, 19.68f, 14.17f, 18.89f, 13.77f);
        r12.close();
        r12.moveTo(17.08f, 21.0f);
        r12.horizontalLineToRelative(-6.55f);
        r12.lineToRelative(-3.7f, -3.78f);
        r12.lineTo(11.0f, 18.11f);
        r12.verticalLineTo(7.5f);
        r12.curveTo(11.0f, 7.22f, 11.22f, 7.0f, 11.5f, 7.0f);
        r12.reflectiveCurveTo(12.0f, 7.22f, 12.0f, 7.5f);
        r12.verticalLineToRelative(6.18f);
        r12.horizontalLineToRelative(1.76f);
        r12.lineTo(18.0f, 15.56f);
        r12.lineTo(17.08f, 21.0f);
        r12.close();
        r12.moveTo(4.09f, 5.5f);
        r12.horizontalLineTo(7.0f);
        r12.verticalLineTo(7.0f);
        r12.horizontalLineTo(2.0f);
        r12.verticalLineTo(2.0f);
        r12.horizontalLineToRelative(1.5f);
        r12.verticalLineToRelative(2.02f);
        r12.curveTo(5.82f, 2.13f, 8.78f, 1.0f, 12.0f, 1.0f);
        r12.curveToRelative(5.49f, 0.0f, 9.27f, 3.12f, 10.0f, 6.0f);
        r12.horizontalLineToRelative(-1.57f);
        r12.curveTo(19.67f, 5.02f, 16.74f, 2.5f, 12.0f, 2.5f);
        r12.curveTo(8.97f, 2.5f, 6.21f, 3.64f, 4.09f, 5.5f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _swipeLeft = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
