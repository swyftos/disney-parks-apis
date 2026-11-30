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

/* JADX INFO: compiled from: SwipeVertical.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_swipeVertical", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SwipeVertical", "Landroidx/compose/material/icons/Icons$Sharp;", "getSwipeVertical", "(Landroidx/compose/material/icons/Icons$Sharp;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SwipeVerticalKt {
    private static ImageVector _swipeVertical;

    static {
    }

    public static final ImageVector getSwipeVertical(Icons.Sharp r19) {
        ImageVector r0 = _swipeVertical;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Sharp.SwipeVertical", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(1.0f, 3.5f);
        r12.horizontalLineToRelative(2.02f);
        r12.curveTo(1.13f, 5.82f, 0.0f, 8.78f, 0.0f, 12.0f);
        r12.reflectiveCurveToRelative(1.13f, 6.18f, 3.02f, 8.5f);
        r12.horizontalLineTo(1.0f);
        r12.verticalLineTo(22.0f);
        r12.horizontalLineToRelative(5.0f);
        r12.verticalLineToRelative(-5.0f);
        r12.horizontalLineTo(4.5f);
        r12.verticalLineToRelative(2.91f);
        r12.curveToRelative(-1.86f, -2.11f, -3.0f, -4.88f, -3.0f, -7.91f);
        r12.reflectiveCurveToRelative(1.14f, -5.79f, 3.0f, -7.91f);
        r12.verticalLineTo(7.0f);
        r12.horizontalLineTo(6.0f);
        r12.verticalLineTo(2.0f);
        r12.horizontalLineTo(1.0f);
        r12.verticalLineTo(3.5f);
        r12.close();
        r12.moveTo(21.71f, 11.18f);
        r12.lineToRelative(2.09f, 7.39f);
        r12.lineToRelative(-8.23f, 3.65f);
        r12.lineToRelative(-6.84f, -2.85f);
        r12.lineToRelative(0.61f, -1.62f);
        r12.lineToRelative(3.8f, -0.75f);
        r12.lineTo(8.79f, 7.17f);
        r12.curveToRelative(-0.34f, -0.76f, 0.0f, -1.64f, 0.76f, -1.98f);
        r12.curveToRelative(0.76f, -0.34f, 1.64f, 0.0f, 1.98f, 0.76f);
        r12.lineToRelative(2.43f, 5.49f);
        r12.lineToRelative(1.26f, -0.56f);
        r12.lineTo(21.71f, 11.18f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _swipeVertical = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
