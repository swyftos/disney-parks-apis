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

/* JADX INFO: compiled from: SwipeUp.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_swipeUp", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SwipeUp", "Landroidx/compose/material/icons/Icons$Outlined;", "getSwipeUp", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SwipeUpKt {
    private static ImageVector _swipeUp;

    static {
    }

    public static final ImageVector getSwipeUp(Icons.Outlined r19) {
        ImageVector r0 = _swipeUp;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.SwipeUp", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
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
        r12.moveTo(2.06f, 5.56f);
        r12.lineTo(1.0f, 4.5f);
        r12.lineTo(4.5f, 1.0f);
        r12.lineTo(8.0f, 4.5f);
        r12.lineTo(6.94f, 5.56f);
        r12.lineTo(5.32f, 3.94f);
        r12.curveTo(5.11f, 4.76f, 5.0f, 5.62f, 5.0f, 6.5f);
        r12.curveToRelative(0.0f, 2.42f, 0.82f, 4.65f, 2.2f, 6.43f);
        r12.lineTo(6.13f, 14.0f);
        r12.curveTo(4.49f, 11.95f, 3.5f, 9.34f, 3.5f, 6.5f);
        r12.curveToRelative(0.0f, -0.92f, 0.1f, -1.82f, 0.3f, -2.68f);
        r12.lineTo(2.06f, 5.56f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _swipeUp = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
