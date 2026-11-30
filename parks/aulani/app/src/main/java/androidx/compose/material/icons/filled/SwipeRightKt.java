package androidx.compose.material.icons.filled;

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

/* JADX INFO: compiled from: SwipeRight.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_swipeRight", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SwipeRight", "Landroidx/compose/material/icons/Icons$Filled;", "getSwipeRight", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SwipeRightKt {
    private static ImageVector _swipeRight;

    static {
    }

    public static final ImageVector getSwipeRight(Icons.Filled r19) {
        ImageVector r0 = _swipeRight;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.SwipeRight", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(19.98f, 16.82f);
        r12.lineToRelative(-0.63f, 4.46f);
        r12.curveTo(19.21f, 22.27f, 18.36f, 23.0f, 17.37f, 23.0f);
        r12.horizontalLineToRelative(-6.16f);
        r12.curveToRelative(-0.53f, 0.0f, -1.29f, -0.21f, -1.66f, -0.59f);
        r12.lineTo(5.0f, 17.62f);
        r12.lineToRelative(0.83f, -0.84f);
        r12.curveToRelative(0.24f, -0.24f, 0.58f, -0.35f, 0.92f, -0.28f);
        r12.lineTo(10.0f, 17.24f);
        r12.verticalLineTo(6.5f);
        r12.curveTo(10.0f, 5.67f, 10.67f, 5.0f, 11.5f, 5.0f);
        r12.reflectiveCurveTo(13.0f, 5.67f, 13.0f, 6.5f);
        r12.verticalLineToRelative(6.0f);
        r12.horizontalLineToRelative(0.91f);
        r12.curveToRelative(0.31f, 0.0f, 0.62f, 0.07f, 0.89f, 0.21f);
        r12.lineToRelative(4.09f, 2.04f);
        r12.curveTo(19.66f, 15.14f, 20.1f, 15.97f, 19.98f, 16.82f);
        r12.close();
        r12.moveTo(19.91f, 5.5f);
        r12.horizontalLineTo(17.0f);
        r12.verticalLineTo(7.0f);
        r12.horizontalLineToRelative(5.0f);
        r12.verticalLineTo(2.0f);
        r12.horizontalLineToRelative(-1.5f);
        r12.verticalLineToRelative(2.02f);
        r12.curveTo(18.18f, 2.13f, 15.22f, 1.0f, 12.0f, 1.0f);
        r12.curveTo(6.51f, 1.0f, 2.73f, 4.12f, 2.0f, 7.0f);
        r12.horizontalLineToRelative(1.57f);
        r12.curveTo(4.33f, 5.02f, 7.26f, 2.5f, 12.0f, 2.5f);
        r12.curveTo(15.03f, 2.5f, 17.79f, 3.64f, 19.91f, 5.5f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _swipeRight = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
