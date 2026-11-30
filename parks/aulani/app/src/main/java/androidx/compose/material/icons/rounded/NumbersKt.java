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

/* JADX INFO: compiled from: Numbers.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_numbers", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Numbers", "Landroidx/compose/material/icons/Icons$Rounded;", "getNumbers", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class NumbersKt {
    private static ImageVector _numbers;

    static {
    }

    public static final ImageVector getNumbers(Icons.Rounded r19) {
        ImageVector r0 = _numbers;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Numbers", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.68f, 9.27f);
        r12.lineToRelative(0.01f, -0.06f);
        r12.curveTo(20.85f, 8.59f, 20.39f, 8.0f, 19.76f, 8.0f);
        r12.horizontalLineTo(17.0f);
        r12.lineToRelative(0.7f, -2.79f);
        r12.curveTo(17.85f, 4.59f, 17.39f, 4.0f, 16.76f, 4.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(-0.45f, 0.0f, -0.83f, 0.3f, -0.94f, 0.73f);
        r12.lineTo(15.0f, 8.0f);
        r12.horizontalLineToRelative(-4.0f);
        r12.lineToRelative(0.7f, -2.79f);
        r12.curveTo(11.85f, 4.59f, 11.39f, 4.0f, 10.76f, 4.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(-0.45f, 0.0f, -0.83f, 0.3f, -0.94f, 0.73f);
        r12.lineTo(9.0f, 8.0f);
        r12.horizontalLineTo(5.76f);
        r12.curveTo(5.31f, 8.0f, 4.92f, 8.3f, 4.82f, 8.73f);
        r12.lineTo(4.8f, 8.79f);
        r12.curveTo(4.65f, 9.41f, 5.11f, 10.0f, 5.74f, 10.0f);
        r12.horizontalLineTo(8.5f);
        r12.lineToRelative(-1.0f, 4.0f);
        r12.horizontalLineTo(4.26f);
        r12.curveToRelative(-0.45f, 0.0f, -0.83f, 0.3f, -0.94f, 0.73f);
        r12.lineTo(3.3f, 14.79f);
        r12.curveTo(3.15f, 15.41f, 3.61f, 16.0f, 4.24f, 16.0f);
        r12.horizontalLineTo(7.0f);
        r12.lineToRelative(-0.7f, 2.79f);
        r12.curveTo(6.15f, 19.41f, 6.61f, 20.0f, 7.24f, 20.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(0.45f, 0.0f, 0.83f, -0.3f, 0.94f, -0.73f);
        r12.lineTo(9.0f, 16.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.lineToRelative(-0.7f, 2.79f);
        r12.curveTo(12.15f, 19.41f, 12.61f, 20.0f, 13.24f, 20.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(0.45f, 0.0f, 0.83f, -0.3f, 0.94f, -0.73f);
        r12.lineTo(15.0f, 16.0f);
        r12.horizontalLineToRelative(3.24f);
        r12.curveToRelative(0.45f, 0.0f, 0.83f, -0.3f, 0.94f, -0.73f);
        r12.lineToRelative(0.01f, -0.06f);
        r12.curveToRelative(0.15f, -0.61f, -0.31f, -1.21f, -0.94f, -1.21f);
        r12.horizontalLineTo(15.5f);
        r12.lineToRelative(1.0f, -4.0f);
        r12.horizontalLineToRelative(3.24f);
        r12.curveTo(20.19f, 10.0f, 20.58f, 9.7f, 20.68f, 9.27f);
        r12.close();
        r12.moveTo(13.5f, 14.0f);
        r12.horizontalLineToRelative(-4.0f);
        r12.lineToRelative(1.0f, -4.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.lineTo(13.5f, 14.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _numbers = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
