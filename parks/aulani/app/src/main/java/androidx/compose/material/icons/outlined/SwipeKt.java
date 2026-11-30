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

/* JADX INFO: compiled from: Swipe.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_swipe", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Swipe", "Landroidx/compose/material/icons/Icons$Outlined;", "getSwipe", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SwipeKt {
    private static ImageVector _swipe;

    static {
    }

    public static final ImageVector getSwipe(Icons.Outlined r19) {
        ImageVector r0 = _swipe;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Swipe", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.5f, 2.0f);
        r12.verticalLineToRelative(2.02f);
        r12.curveTo(18.18f, 2.13f, 15.22f, 1.0f, 12.0f, 1.0f);
        r12.reflectiveCurveTo(5.82f, 2.13f, 3.5f, 4.02f);
        r12.verticalLineTo(2.0f);
        r12.horizontalLineTo(2.0f);
        r12.verticalLineToRelative(3.5f);
        r12.verticalLineTo(7.0f);
        r12.horizontalLineToRelative(1.5f);
        r12.horizontalLineTo(7.0f);
        r12.verticalLineTo(5.5f);
        r12.horizontalLineTo(4.09f);
        r12.curveToRelative(2.11f, -1.86f, 4.88f, -3.0f, 7.91f, -3.0f);
        r12.reflectiveCurveToRelative(5.79f, 1.14f, 7.91f, 3.0f);
        r12.horizontalLineTo(17.0f);
        r12.verticalLineTo(7.0f);
        r12.horizontalLineToRelative(3.5f);
        r12.horizontalLineTo(22.0f);
        r12.verticalLineTo(5.5f);
        r12.verticalLineTo(2.0f);
        r12.horizontalLineTo(20.5f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(18.89f, 13.77f);
        r15.lineToRelative(-3.8f, -1.67f);
        r15.curveTo(14.96f, 12.04f, 14.81f, 12.0f, 14.65f, 12.0f);
        r15.horizontalLineTo(14.0f);
        r15.lineToRelative(0.0f, -4.37f);
        r15.curveToRelative(0.0f, -1.32f, -0.96f, -2.5f, -2.27f, -2.62f);
        r15.curveTo(10.25f, 4.88f, 9.0f, 6.05f, 9.0f, 7.5f);
        r15.verticalLineToRelative(8.15f);
        r15.lineToRelative(-1.87f, -0.4f);
        r15.curveToRelative(-0.19f, -0.03f, -1.02f, -0.15f, -1.73f, 0.56f);
        r15.lineTo(4.0f, 17.22f);
        r15.lineToRelative(5.12f, 5.19f);
        r15.curveTo(9.49f, 22.79f, 10.0f, 23.0f, 10.53f, 23.0f);
        r15.horizontalLineToRelative(6.55f);
        r15.curveToRelative(0.98f, 0.0f, 1.81f, -0.7f, 1.97f, -1.67f);
        r15.lineToRelative(0.92f, -5.44f);
        r15.curveTo(20.12f, 15.03f, 19.68f, 14.17f, 18.89f, 13.77f);
        r15.close();
        r15.moveTo(18.0f, 15.56f);
        r15.lineTo(17.08f, 21.0f);
        r15.horizontalLineToRelative(-6.55f);
        r15.lineToRelative(-3.7f, -3.78f);
        r15.lineTo(11.0f, 18.11f);
        r15.verticalLineTo(7.5f);
        r15.curveTo(11.0f, 7.22f, 11.22f, 7.0f, 11.5f, 7.0f);
        r15.reflectiveCurveTo(12.0f, 7.22f, 12.0f, 7.5f);
        r15.verticalLineToRelative(6.18f);
        r15.horizontalLineToRelative(1.76f);
        r15.lineTo(18.0f, 15.56f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _swipe = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
