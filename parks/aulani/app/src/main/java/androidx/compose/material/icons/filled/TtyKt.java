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

/* JADX INFO: compiled from: Tty.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_tty", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Tty", "Landroidx/compose/material/icons/Icons$Filled;", "getTty", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TtyKt {
    private static ImageVector _tty;

    static {
    }

    public static final ImageVector getTty(Icons.Filled r19) {
        ImageVector r0 = _tty;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.Tty", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(14.0f, 4.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(4.0f);
        r12.close();
        r12.moveTo(13.0f, 7.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(7.0f);
        r12.close();
        r12.moveTo(11.0f, 4.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(4.0f);
        r12.close();
        r12.moveTo(18.0f, 9.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(7.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(9.0f);
        r12.close();
        r12.moveTo(19.0f, 6.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(4.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(6.0f);
        r12.close();
        r12.moveTo(21.0f, 9.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(7.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(9.0f);
        r12.close();
        r12.moveTo(22.0f, 6.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(4.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(6.0f);
        r12.close();
        r12.moveTo(14.62f, 14.38f);
        r12.lineTo(12.1f, 16.9f);
        r12.curveToRelative(-2.5f, -1.43f, -4.57f, -3.5f, -6.0f, -6.0f);
        r12.lineToRelative(2.52f, -2.52f);
        r12.curveTo(8.86f, 8.14f, 8.96f, 7.8f, 8.9f, 7.48f);
        r12.lineTo(8.16f, 3.8f);
        r12.curveTo(8.07f, 3.34f, 7.66f, 3.0f, 7.18f, 3.0f);
        r12.horizontalLineTo(3.03f);
        r12.curveTo(2.47f, 3.0f, 2.0f, 3.47f, 2.03f, 4.03f);
        r12.curveTo(2.2f, 6.92f, 3.05f, 9.63f, 4.43f, 12.0f);
        r12.curveToRelative(1.58f, 2.73f, 3.85f, 4.99f, 6.57f, 6.57f);
        r12.curveToRelative(2.37f, 1.37f, 5.08f, 2.23f, 7.97f, 2.4f);
        r12.curveToRelative(0.56f, 0.03f, 1.03f, -0.44f, 1.03f, -1.0f);
        r12.verticalLineToRelative(-4.15f);
        r12.curveToRelative(0.0f, -0.48f, -0.34f, -0.89f, -0.8f, -0.98f);
        r12.lineToRelative(-3.67f, -0.73f);
        r12.curveTo(15.2f, 14.04f, 14.86f, 14.14f, 14.62f, 14.38f);
        r12.close();
        r12.moveTo(14.0f, 10.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(10.0f);
        r12.close();
        r12.moveTo(11.0f, 10.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(10.0f);
        r12.close();
        r12.moveTo(19.0f, 12.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(12.0f);
        r12.close();
        r12.moveTo(22.0f, 12.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(12.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _tty = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
