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

/* JADX INFO: compiled from: SwipeVertical.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_swipeVertical", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SwipeVertical", "Landroidx/compose/material/icons/Icons$Outlined;", "getSwipeVertical", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SwipeVerticalKt {
    private static ImageVector _swipeVertical;

    static {
    }

    public static final ImageVector getSwipeVertical(Icons.Outlined r19) {
        ImageVector r0 = _swipeVertical;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.SwipeVertical", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(1.0f, 2.0f);
        r12.horizontalLineToRelative(3.5f);
        r12.horizontalLineTo(6.0f);
        r12.verticalLineToRelative(1.5f);
        r12.verticalLineTo(7.0f);
        r12.horizontalLineTo(4.5f);
        r12.verticalLineTo(4.09f);
        r12.curveToRelative(-1.86f, 2.11f, -3.0f, 4.88f, -3.0f, 7.91f);
        r12.reflectiveCurveToRelative(1.14f, 5.79f, 3.0f, 7.91f);
        r12.verticalLineTo(17.0f);
        r12.horizontalLineTo(6.0f);
        r12.verticalLineToRelative(3.5f);
        r12.verticalLineTo(22.0f);
        r12.horizontalLineTo(4.5f);
        r12.horizontalLineTo(1.0f);
        r12.verticalLineToRelative(-1.5f);
        r12.horizontalLineToRelative(2.02f);
        r12.curveTo(1.13f, 18.18f, 0.0f, 15.22f, 0.0f, 12.0f);
        r12.reflectiveCurveToRelative(1.13f, -6.18f, 3.02f, -8.5f);
        r12.horizontalLineTo(1.0f);
        r12.verticalLineTo(2.0f);
        r12.close();
        r12.moveTo(20.22f, 10.0f);
        r12.lineToRelative(-4.15f, 0.01f);
        r12.curveToRelative(-0.16f, -0.01f, -0.31f, 0.02f, -0.45f, 0.08f);
        r12.lineToRelative(-0.59f, 0.26f);
        r12.lineTo(13.2f, 6.25f);
        r12.curveToRelative(-0.56f, -1.26f, -2.04f, -1.83f, -3.3f, -1.27f);
        r12.reflectiveCurveToRelative(-1.83f, 2.04f, -1.27f, 3.3f);
        r12.lineToRelative(3.3f, 7.45f);
        r12.lineToRelative(-1.87f, 0.39f);
        r12.curveToRelative(-0.19f, 0.05f, -0.99f, 0.27f, -1.36f, 1.21f);
        r12.lineTo(8.0f, 19.19f);
        r12.lineToRelative(6.78f, 2.67f);
        r12.curveToRelative(0.49f, 0.19f, 1.05f, 0.18f, 1.53f, -0.04f);
        r12.lineToRelative(5.99f, -2.65f);
        r12.curveToRelative(0.89f, -0.4f, 1.37f, -1.38f, 1.13f, -2.32f);
        r12.lineToRelative(-1.36f, -5.34f);
        r12.curveTo(21.85f, 10.65f, 21.1f, 10.04f, 20.22f, 10.0f);
        r12.close();
        r12.moveTo(21.49f, 17.34f);
        r12.lineTo(15.5f, 20.0f);
        r12.lineToRelative(-4.92f, -1.96f);
        r12.lineToRelative(4.18f, -0.88f);
        r12.lineToRelative(-4.3f, -9.7f);
        r12.curveToRelative(-0.11f, -0.25f, 0.0f, -0.55f, 0.25f, -0.66f);
        r12.curveToRelative(0.25f, -0.11f, 0.55f, 0.0f, 0.66f, 0.25f);
        r12.lineToRelative(2.5f, 5.65f);
        r12.lineToRelative(1.61f, -0.71f);
        r12.lineTo(20.13f, 12.0f);
        r12.lineTo(21.49f, 17.34f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _swipeVertical = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
