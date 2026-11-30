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

/* JADX INFO: compiled from: FreeCancellation.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_freeCancellation", "Landroidx/compose/ui/graphics/vector/ImageVector;", "FreeCancellation", "Landroidx/compose/material/icons/Icons$Rounded;", "getFreeCancellation", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FreeCancellationKt {
    private static ImageVector _freeCancellation;

    static {
    }

    public static final ImageVector getFreeCancellation(Icons.Rounded r19) {
        ImageVector r0 = _freeCancellation;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.FreeCancellation", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(10.79f, 20.0f);
        r12.horizontalLineTo(5.0f);
        r12.verticalLineTo(10.0f);
        r12.horizontalLineToRelative(14.0f);
        r12.verticalLineToRelative(2.96f);
        r12.curveToRelative(0.0f, 0.89f, 1.08f, 1.34f, 1.71f, 0.71f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.19f, -0.19f, 0.29f, -0.44f, 0.29f, -0.71f);
        r12.verticalLineTo(6.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.verticalLineTo(3.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineTo(8.0f);
        r12.verticalLineTo(3.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveTo(6.45f, 2.0f, 6.0f, 2.45f, 6.0f, 3.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineTo(5.0f);
        r12.curveTo(3.89f, 4.0f, 3.01f, 4.9f, 3.01f, 6.0f);
        r12.lineTo(3.0f, 20.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(5.79f);
        r12.curveToRelative(0.89f, 0.0f, 1.34f, -1.08f, 0.71f, -1.71f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveTo(11.31f, 20.11f, 11.06f, 20.0f, 10.79f, 20.0f);
        r12.close();
        r12.moveTo(13.71f, 18.26f);
        r12.curveToRelative(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        r12.lineToRelative(1.41f, 1.41f);
        r12.lineToRelative(3.54f, -3.54f);
        r12.curveToRelative(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        r12.curveToRelative(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        r12.lineToRelative(-4.24f, 4.24f);
        r12.curveToRelative(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        r12.lineToRelative(-2.12f, -2.12f);
        r12.curveTo(13.32f, 19.28f, 13.32f, 18.65f, 13.71f, 18.26f);
        r12.close();
        r12.moveTo(11.29f, 16.29f);
        r12.curveToRelative(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        r12.lineTo(9.0f, 15.41f);
        r12.lineToRelative(-0.88f, 0.88f);
        r12.curveToRelative(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        r12.reflectiveCurveToRelative(-0.39f, -1.02f, 0.0f, -1.41f);
        r12.lineTo(7.59f, 14.0f);
        r12.lineToRelative(-0.88f, -0.88f);
        r12.curveToRelative(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        r12.reflectiveCurveToRelative(1.02f, -0.39f, 1.41f, 0.0f);
        r12.lineTo(9.0f, 12.59f);
        r12.lineToRelative(0.88f, -0.88f);
        r12.curveToRelative(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        r12.reflectiveCurveToRelative(0.39f, 1.02f, 0.0f, 1.41f);
        r12.lineTo(10.41f, 14.0f);
        r12.lineToRelative(0.88f, 0.88f);
        r12.curveTo(11.68f, 15.27f, 11.68f, 15.9f, 11.29f, 16.29f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _freeCancellation = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
