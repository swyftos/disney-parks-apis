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

/* JADX INFO: compiled from: Tty.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_tty", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Tty", "Landroidx/compose/material/icons/Icons$Outlined;", "getTty", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TtyKt {
    private static ImageVector _tty;

    static {
    }

    public static final ImageVector getTty(Icons.Outlined r19) {
        ImageVector r0 = _tty;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Tty", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(16.0f, 6.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(4.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(6.0f);
        r12.close();
        r12.moveTo(18.0f, 7.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(7.0f);
        r12.close();
        r12.moveTo(19.0f, 9.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(7.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(9.0f);
        r12.close();
        r12.moveTo(19.0f, 4.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(4.0f);
        r12.close();
        r12.moveTo(15.0f, 7.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(7.0f);
        r12.close();
        r12.moveTo(19.0f, 10.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(10.0f);
        r12.close();
        r12.moveTo(16.0f, 10.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(10.0f);
        r12.close();
        r12.moveTo(13.0f, 4.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(4.0f);
        r12.close();
        r12.moveTo(20.0f, 15.82f);
        r12.verticalLineToRelative(4.15f);
        r12.curveToRelative(0.0f, 0.56f, -0.47f, 1.03f, -1.03f, 1.0f);
        r12.curveToRelative(-2.89f, -0.17f, -5.6f, -1.03f, -7.97f, -2.4f);
        r12.curveTo(8.27f, 16.99f, 6.01f, 14.73f, 4.43f, 12.0f);
        r12.curveTo(3.05f, 9.63f, 2.2f, 6.92f, 2.03f, 4.03f);
        r12.curveTo(2.0f, 3.47f, 2.47f, 3.0f, 3.03f, 3.0f);
        r12.horizontalLineToRelative(4.15f);
        r12.curveToRelative(0.48f, 0.0f, 0.89f, 0.34f, 0.98f, 0.8f);
        r12.lineTo(8.9f, 7.48f);
        r12.curveToRelative(0.07f, 0.33f, -0.04f, 0.67f, -0.27f, 0.9f);
        r12.lineTo(6.1f, 10.9f);
        r12.curveToRelative(1.43f, 2.5f, 3.5f, 4.57f, 6.0f, 6.0f);
        r12.lineToRelative(2.52f, -2.52f);
        r12.curveToRelative(0.24f, -0.24f, 0.58f, -0.34f, 0.9f, -0.27f);
        r12.lineToRelative(3.67f, 0.73f);
        r12.curveTo(19.66f, 14.93f, 20.0f, 15.34f, 20.0f, 15.82f);
        r12.close();
        r12.moveTo(5.18f, 8.99f);
        r12.lineToRelative(1.65f, -1.65f);
        r12.lineTo(6.36f, 5.0f);
        r12.horizontalLineTo(4.13f);
        r12.curveTo(4.3f, 6.37f, 4.66f, 7.71f, 5.18f, 8.99f);
        r12.close();
        r12.moveTo(18.0f, 16.64f);
        r12.lineToRelative(-2.34f, -0.47f);
        r12.lineToRelative(-1.65f, 1.65f);
        r12.curveToRelative(1.28f, 0.52f, 2.63f, 0.87f, 3.99f, 1.05f);
        r12.verticalLineTo(16.64f);
        r12.close();
        r12.moveTo(20.0f, 4.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(4.0f);
        r12.horizontalLineTo(20.0f);
        r12.close();
        r12.moveTo(20.0f, 12.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(12.0f);
        r12.close();
        r12.moveTo(13.0f, 10.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(10.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _tty = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
