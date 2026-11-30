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

/* JADX INFO: compiled from: SwipeLeft.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_swipeLeft", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SwipeLeft", "Landroidx/compose/material/icons/Icons$Sharp;", "getSwipeLeft", "(Landroidx/compose/material/icons/Icons$Sharp;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SwipeLeftKt {
    private static ImageVector _swipeLeft;

    static {
    }

    public static final ImageVector getSwipeLeft(Icons.Sharp r19) {
        ImageVector r0 = _swipeLeft;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Sharp.SwipeLeft", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.18f, 15.4f);
        r12.lineTo(19.1f, 23.0f);
        r12.horizontalLineToRelative(-9.0f);
        r12.lineTo(5.0f, 17.62f);
        r12.lineToRelative(1.22f, -1.23f);
        r12.lineTo(10.0f, 17.24f);
        r12.verticalLineTo(6.5f);
        r12.curveTo(10.0f, 5.67f, 10.67f, 5.0f, 11.5f, 5.0f);
        r12.reflectiveCurveTo(13.0f, 5.67f, 13.0f, 6.5f);
        r12.verticalLineToRelative(6.0f);
        r12.horizontalLineToRelative(1.38f);
        r12.lineTo(20.18f, 15.4f);
        r12.close();
        r12.moveTo(12.0f, 2.5f);
        r12.curveToRelative(4.74f, 0.0f, 7.67f, 2.52f, 8.43f, 4.5f);
        r12.horizontalLineTo(22.0f);
        r12.curveToRelative(-0.73f, -2.88f, -4.51f, -6.0f, -10.0f, -6.0f);
        r12.curveTo(8.78f, 1.0f, 5.82f, 2.13f, 3.5f, 4.02f);
        r12.verticalLineTo(2.0f);
        r12.horizontalLineTo(2.0f);
        r12.verticalLineToRelative(5.0f);
        r12.horizontalLineToRelative(5.0f);
        r12.verticalLineTo(5.5f);
        r12.horizontalLineTo(4.09f);
        r12.curveTo(6.21f, 3.64f, 8.97f, 2.5f, 12.0f, 2.5f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _swipeLeft = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
