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

/* JADX INFO: compiled from: Brightness4.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_brightness4", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Brightness4", "Landroidx/compose/material/icons/Icons$Outlined;", "getBrightness4", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class Brightness4Kt {
    private static ImageVector _brightness4;

    static {
    }

    public static final ImageVector getBrightness4(Icons.Outlined r19) {
        ImageVector r0 = _brightness4;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Brightness4", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.0f, 8.69f);
        r12.lineTo(20.0f, 4.0f);
        r12.horizontalLineToRelative(-4.69f);
        r12.lineTo(12.0f, 0.69f);
        r12.lineTo(8.69f, 4.0f);
        r12.lineTo(4.0f, 4.0f);
        r12.verticalLineToRelative(4.69f);
        r12.lineTo(0.69f, 12.0f);
        r12.lineTo(4.0f, 15.31f);
        r12.lineTo(4.0f, 20.0f);
        r12.horizontalLineToRelative(4.69f);
        r12.lineTo(12.0f, 23.31f);
        r12.lineTo(15.31f, 20.0f);
        r12.lineTo(20.0f, 20.0f);
        r12.verticalLineToRelative(-4.69f);
        r12.lineTo(23.31f, 12.0f);
        r12.lineTo(20.0f, 8.69f);
        r12.close();
        r12.moveTo(18.0f, 14.48f);
        r12.lineTo(18.0f, 18.0f);
        r12.horizontalLineToRelative(-3.52f);
        r12.lineTo(12.0f, 20.48f);
        r12.lineTo(9.52f, 18.0f);
        r12.lineTo(6.0f, 18.0f);
        r12.verticalLineToRelative(-3.52f);
        r12.lineTo(3.52f, 12.0f);
        r12.lineTo(6.0f, 9.52f);
        r12.lineTo(6.0f, 6.0f);
        r12.horizontalLineToRelative(3.52f);
        r12.lineTo(12.0f, 3.52f);
        r12.lineTo(14.48f, 6.0f);
        r12.lineTo(18.0f, 6.0f);
        r12.verticalLineToRelative(3.52f);
        r12.lineTo(20.48f, 12.0f);
        r12.lineTo(18.0f, 14.48f);
        r12.close();
        r12.moveTo(12.29f, 7.0f);
        r12.curveToRelative(-0.74f, 0.0f, -1.45f, 0.17f, -2.08f, 0.46f);
        r12.curveToRelative(1.72f, 0.79f, 2.92f, 2.53f, 2.92f, 4.54f);
        r12.reflectiveCurveToRelative(-1.2f, 3.75f, -2.92f, 4.54f);
        r12.curveToRelative(0.63f, 0.29f, 1.34f, 0.46f, 2.08f, 0.46f);
        r12.curveToRelative(2.76f, 0.0f, 5.0f, -2.24f, 5.0f, -5.0f);
        r12.reflectiveCurveToRelative(-2.24f, -5.0f, -5.0f, -5.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _brightness4 = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
