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

/* JADX INFO: compiled from: Timer3Select.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_timer3Select", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Timer3Select", "Landroidx/compose/material/icons/Icons$Rounded;", "getTimer3Select", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class Timer3SelectKt {
    private static ImageVector _timer3Select;

    static {
    }

    public static final ImageVector getTimer3Select(Icons.Rounded r19) {
        ImageVector r0 = _timer3Select;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Timer3Select", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.0f, 12.0f);
        r12.lineTo(21.0f, 12.0f);
        r12.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r12.horizontalLineToRelative(-3.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineToRelative(2.5f);
        r12.curveToRelative(0.83f, 0.0f, 1.5f, 0.68f, 1.5f, 1.5f);
        r12.verticalLineToRelative(2.0f);
        r12.curveToRelative(0.0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f);
        r12.horizontalLineTo(16.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.horizontalLineToRelative(3.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.horizontalLineToRelative(-2.5f);
        r12.curveToRelative(-0.82f, 0.0f, -1.5f, -0.68f, -1.5f, -1.5f);
        r12.verticalLineToRelative(-2.0f);
        r12.curveToRelative(0.0f, -0.82f, 0.68f, -1.5f, 1.5f, -1.5f);
        r12.horizontalLineTo(20.0f);
        r12.curveTo(20.55f, 11.0f, 21.0f, 11.45f, 21.0f, 12.0f);
        r12.close();
        r12.moveTo(4.0f, 6.5f);
        r12.lineTo(4.0f, 6.5f);
        r12.curveTo(4.0f, 7.33f, 4.67f, 8.0f, 5.5f, 8.0f);
        r12.horizontalLineTo(10.0f);
        r12.verticalLineToRelative(2.5f);
        r12.horizontalLineTo(5.5f);
        r12.curveTo(4.67f, 10.5f, 4.0f, 11.17f, 4.0f, 12.0f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f);
        r12.horizontalLineTo(10.0f);
        r12.verticalLineTo(16.0f);
        r12.horizontalLineTo(5.5f);
        r12.curveTo(4.67f, 16.0f, 4.0f, 16.67f, 4.0f, 17.5f);
        r12.verticalLineToRelative(0.0f);
        r12.curveTo(4.0f, 18.33f, 4.67f, 19.0f, 5.5f, 19.0f);
        r12.horizontalLineTo(10.0f);
        r12.curveToRelative(1.66f, 0.0f, 3.0f, -1.34f, 3.0f, -3.0f);
        r12.verticalLineToRelative(-1.9f);
        r12.curveToRelative(0.0f, -1.16f, -0.94f, -2.1f, -2.1f, -2.1f);
        r12.curveToRelative(1.16f, 0.0f, 2.1f, -0.94f, 2.1f, -2.1f);
        r12.verticalLineTo(8.0f);
        r12.curveToRelative(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
        r12.horizontalLineTo(5.5f);
        r12.curveTo(4.67f, 5.0f, 4.0f, 5.67f, 4.0f, 6.5f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _timer3Select = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
