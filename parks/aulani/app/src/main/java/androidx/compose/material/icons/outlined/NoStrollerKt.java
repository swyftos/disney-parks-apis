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

/* JADX INFO: compiled from: NoStroller.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_noStroller", "Landroidx/compose/ui/graphics/vector/ImageVector;", "NoStroller", "Landroidx/compose/material/icons/Icons$Outlined;", "getNoStroller", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class NoStrollerKt {
    private static ImageVector _noStroller;

    static {
    }

    public static final ImageVector getNoStroller(Icons.Outlined r19) {
        ImageVector r0 = _noStroller;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.NoStroller", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(8.0f, 20.0f);
        r12.curveToRelative(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        r12.reflectiveCurveToRelative(-2.0f, -0.9f, -2.0f, -2.0f);
        r12.reflectiveCurveToRelative(0.9f, -2.0f, 2.0f, -2.0f);
        r12.reflectiveCurveTo(8.0f, 18.9f, 8.0f, 20.0f);
        r12.close();
        r12.moveTo(15.0f, 8.66f);
        r12.verticalLineToRelative(3.51f);
        r12.lineToRelative(2.0f, 2.0f);
        r12.verticalLineToRelative(-7.9f);
        r12.curveTo(17.58f, 5.59f, 17.97f, 5.0f, 18.65f, 5.0f);
        r12.curveTo(19.42f, 5.0f, 20.0f, 5.66f, 20.0f, 6.48f);
        r12.verticalLineTo(7.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(6.48f);
        r12.curveTo(22.0f, 4.56f, 20.52f, 3.0f, 18.65f, 3.0f);
        r12.curveToRelative(-1.66f, 0.0f, -2.54f, 1.27f, -3.18f, 2.03f);
        r12.lineToRelative(-3.5f, 4.11f);
        r12.lineToRelative(1.42f, 1.42f);
        r12.lineTo(15.0f, 8.66f);
        r12.close();
        r12.moveTo(19.78f, 22.61f);
        r12.lineToRelative(-1.91f, -1.91f);
        r12.curveTo(17.58f, 21.46f, 16.86f, 22.0f, 16.0f, 22.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        r12.curveToRelative(0.0f, -0.86f, 0.54f, -1.58f, 1.3f, -1.87f);
        r12.lineTo(14.17f, 17.0f);
        r12.horizontalLineTo(7.43f);
        r12.curveToRelative(-0.85f, 0.0f, -1.31f, -1.0f, -0.76f, -1.65f);
        r12.lineToRelative(2.69f, -3.16f);
        r12.lineTo(1.39f, 4.22f);
        r12.lineToRelative(1.41f, -1.41f);
        r12.lineToRelative(7.86f, 7.86f);
        r12.lineToRelative(1.42f, 1.42f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.lineToRelative(9.11f, 9.11f);
        r12.lineTo(19.78f, 22.61f);
        r12.close();
        r12.moveTo(12.17f, 15.0f);
        r12.lineToRelative(-1.39f, -1.39f);
        r12.lineTo(9.6f, 15.0f);
        r12.horizontalLineTo(12.17f);
        r12.close();
        r12.moveTo(10.0f, 5.0f);
        r12.curveToRelative(0.29f, 0.0f, 0.58f, 0.02f, 0.86f, 0.05f);
        r12.lineTo(9.49f, 6.67f);
        r12.lineToRelative(1.42f, 1.42f);
        r12.lineTo(14.3f, 4.1f);
        r12.curveTo(13.03f, 3.4f, 11.56f, 3.0f, 10.0f, 3.0f);
        r12.curveTo(8.77f, 3.0f, 7.6f, 3.25f, 6.53f, 3.7f);
        r12.lineTo(8.1f, 5.27f);
        r12.curveTo(8.71f, 5.1f, 9.35f, 5.0f, 10.0f, 5.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _noStroller = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
