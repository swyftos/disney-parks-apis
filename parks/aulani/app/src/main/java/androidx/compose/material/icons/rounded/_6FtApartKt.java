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

/* JADX INFO: compiled from: _6FtApart.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"__6FtApart", "Landroidx/compose/ui/graphics/vector/ImageVector;", "_6FtApart", "Landroidx/compose/material/icons/Icons$Rounded;", "get_6FtApart", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class _6FtApartKt {
    private static ImageVector __6FtApart;

    static {
    }

    public static final ImageVector get_6FtApart(Icons.Rounded r19) {
        ImageVector r0 = __6FtApart;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded._6FtApart", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(6.0f, 6.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.reflectiveCurveTo(7.1f, 2.0f, 6.0f, 2.0f);
        r12.reflectiveCurveTo(4.0f, 2.9f, 4.0f, 4.0f);
        r12.reflectiveCurveTo(4.9f, 6.0f, 6.0f, 6.0f);
        r12.close();
        r12.moveTo(10.0f, 9.43f);
        r12.curveToRelative(0.0f, -0.81f, -0.48f, -1.53f, -1.22f, -1.85f);
        r12.curveTo(7.93f, 7.21f, 6.99f, 7.0f, 6.0f, 7.0f);
        r12.curveTo(5.01f, 7.0f, 4.07f, 7.21f, 3.22f, 7.58f);
        r12.curveTo(2.48f, 7.9f, 2.0f, 8.62f, 2.0f, 9.43f);
        r12.verticalLineTo(10.0f);
        r12.horizontalLineToRelative(8.0f);
        r12.verticalLineTo(9.43f);
        r12.close();
        r12.moveTo(18.0f, 6.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-0.9f, -2.0f, -2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-2.0f, 0.9f, -2.0f, 2.0f);
        r12.reflectiveCurveTo(16.9f, 6.0f, 18.0f, 6.0f);
        r12.close();
        r12.moveTo(22.0f, 9.43f);
        r12.curveToRelative(0.0f, -0.81f, -0.48f, -1.53f, -1.22f, -1.85f);
        r12.curveTo(19.93f, 7.21f, 18.99f, 7.0f, 18.0f, 7.0f);
        r12.curveToRelative(-0.99f, 0.0f, -1.93f, 0.21f, -2.78f, 0.58f);
        r12.curveTo(14.48f, 7.9f, 14.0f, 8.62f, 14.0f, 9.43f);
        r12.verticalLineTo(10.0f);
        r12.horizontalLineToRelative(8.0f);
        r12.verticalLineTo(9.43f);
        r12.close();
        r12.moveTo(21.65f, 14.35f);
        r12.lineToRelative(-1.79f, 1.79f);
        r12.curveTo(19.54f, 16.46f, 19.0f, 16.24f, 19.0f, 15.79f);
        r12.verticalLineToRelative(-0.8f);
        r12.lineTo(5.0f, 15.0f);
        r12.verticalLineToRelative(0.79f);
        r12.curveToRelative(0.0f, 0.45f, -0.54f, 0.67f, -0.85f, 0.35f);
        r12.lineToRelative(-1.79f, -1.79f);
        r12.curveToRelative(-0.2f, -0.2f, -0.2f, -0.51f, 0.0f, -0.71f);
        r12.lineToRelative(1.79f, -1.79f);
        r12.curveTo(4.46f, 11.54f, 5.0f, 11.76f, 5.0f, 12.21f);
        r12.verticalLineToRelative(0.8f);
        r12.lineTo(19.0f, 13.0f);
        r12.verticalLineToRelative(-0.79f);
        r12.curveToRelative(0.0f, -0.45f, 0.54f, -0.67f, 0.85f, -0.35f);
        r12.lineToRelative(1.79f, 1.79f);
        r12.curveTo(21.84f, 13.84f, 21.84f, 14.16f, 21.65f, 14.35f);
        r12.close();
        r12.moveTo(10.0f, 18.5f);
        r12.lineTo(10.0f, 18.5f);
        r12.curveToRelative(0.0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f);
        r12.horizontalLineToRelative(-2.0f);
        r12.curveTo(7.22f, 18.0f, 7.0f, 18.22f, 7.0f, 18.5f);
        r12.verticalLineToRelative(3.0f);
        r12.curveTo(7.0f, 21.78f, 7.22f, 22.0f, 7.5f, 22.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.curveToRelative(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
        r12.verticalLineTo(20.0f);
        r12.curveToRelative(0.0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f);
        r12.horizontalLineTo(8.0f);
        r12.verticalLineTo(19.0f);
        r12.horizontalLineToRelative(1.5f);
        r12.curveTo(9.78f, 19.0f, 10.0f, 18.78f, 10.0f, 18.5f);
        r12.close();
        r12.moveTo(9.0f, 20.5f);
        r12.verticalLineTo(21.0f);
        r12.horizontalLineTo(8.0f);
        r12.verticalLineToRelative(-0.5f);
        r12.horizontalLineTo(9.0f);
        r12.close();
        r12.moveTo(17.0f, 19.0f);
        r12.horizontalLineToRelative(-0.5f);
        r12.verticalLineToRelative(2.5f);
        r12.curveToRelative(0.0f, 0.28f, -0.22f, 0.5f, -0.5f, 0.5f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        r12.verticalLineTo(19.0f);
        r12.horizontalLineTo(15.0f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f);
        r12.horizontalLineToRelative(2.0f);
        r12.curveToRelative(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
        r12.verticalLineToRelative(0.0f);
        r12.curveTo(17.5f, 18.78f, 17.28f, 19.0f, 17.0f, 19.0f);
        r12.close();
        r12.moveTo(14.0f, 18.5f);
        r12.curveToRelative(0.0f, 0.28f, -0.22f, 0.5f, -0.5f, 0.5f);
        r12.horizontalLineToRelative(-1.0f);
        r12.verticalLineToRelative(0.5f);
        r12.horizontalLineTo(13.0f);
        r12.curveToRelative(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
        r12.curveToRelative(0.0f, 0.28f, -0.22f, 0.5f, -0.5f, 0.5f);
        r12.horizontalLineToRelative(-0.5f);
        r12.verticalLineToRelative(1.0f);
        r12.curveToRelative(0.0f, 0.28f, -0.22f, 0.5f, -0.5f, 0.5f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        r12.verticalLineToRelative(-3.0f);
        r12.curveToRelative(0.0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f);
        r12.horizontalLineToRelative(1.5f);
        r12.curveTo(13.78f, 18.0f, 14.0f, 18.22f, 14.0f, 18.5f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        __6FtApart = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
