package androidx.compose.material.icons.rounded;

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
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_swipeLeft", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SwipeLeft", "Landroidx/compose/material/icons/Icons$Rounded;", "getSwipeLeft", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SwipeLeftKt {
    private static ImageVector _swipeLeft;

    static {
    }

    public static final ImageVector getSwipeLeft(Icons.Rounded r19) {
        ImageVector r0 = _swipeLeft;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.SwipeLeft", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(3.5f, 4.02f);
        r12.verticalLineTo(2.75f);
        r12.curveTo(3.5f, 2.34f, 3.16f, 2.0f, 2.75f, 2.0f);
        r12.reflectiveCurveTo(2.0f, 2.34f, 2.0f, 2.75f);
        r12.verticalLineTo(6.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(3.25f);
        r12.curveTo(6.66f, 7.0f, 7.0f, 6.66f, 7.0f, 6.25f);
        r12.reflectiveCurveTo(6.66f, 5.5f, 6.25f, 5.5f);
        r12.horizontalLineTo(4.09f);
        r12.curveToRelative(2.11f, -1.86f, 4.88f, -3.0f, 7.91f, -3.0f);
        r12.curveToRelative(4.42f, 0.0f, 7.27f, 2.19f, 8.25f, 4.1f);
        r12.curveTo(20.37f, 6.85f, 20.63f, 7.0f, 20.91f, 7.0f);
        r12.curveToRelative(0.56f, 0.0f, 0.93f, -0.59f, 0.67f, -1.08f);
        r12.curveTo(20.3f, 3.39f, 16.81f, 1.0f, 12.0f, 1.0f);
        r12.curveTo(8.78f, 1.0f, 5.82f, 2.13f, 3.5f, 4.02f);
        r12.close();
        r12.moveTo(5.2f, 17.43f);
        r12.curveToRelative(0.0f, -0.65f, 0.6f, -1.13f, 1.24f, -0.99f);
        r12.lineTo(10.0f, 17.24f);
        r12.verticalLineTo(6.5f);
        r12.curveTo(10.0f, 5.67f, 10.67f, 5.0f, 11.5f, 5.0f);
        r12.reflectiveCurveTo(13.0f, 5.67f, 13.0f, 6.5f);
        r12.verticalLineToRelative(6.0f);
        r12.horizontalLineToRelative(0.91f);
        r12.curveToRelative(0.31f, 0.0f, 0.62f, 0.07f, 0.89f, 0.21f);
        r12.lineToRelative(4.09f, 2.04f);
        r12.curveToRelative(0.77f, 0.38f, 1.21f, 1.22f, 1.09f, 2.07f);
        r12.lineToRelative(-0.63f, 4.46f);
        r12.curveTo(19.21f, 22.27f, 18.36f, 23.0f, 17.37f, 23.0f);
        r12.horizontalLineToRelative(-6.16f);
        r12.curveToRelative(-0.53f, 0.0f, -1.29f, -0.21f, -1.66f, -0.59f);
        r12.lineToRelative(-4.07f, -4.29f);
        r12.curveTo(5.3f, 17.94f, 5.2f, 17.69f, 5.2f, 17.43f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _swipeLeft = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
