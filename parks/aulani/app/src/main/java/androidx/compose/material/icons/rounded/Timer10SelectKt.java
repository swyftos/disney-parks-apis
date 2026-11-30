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

/* JADX INFO: compiled from: Timer10Select.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_timer10Select", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Timer10Select", "Landroidx/compose/material/icons/Icons$Rounded;", "getTimer10Select", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class Timer10SelectKt {
    private static ImageVector _timer10Select;

    static {
    }

    public static final ImageVector getTimer10Select(Icons.Rounded r19) {
        ImageVector r0 = _timer10Select;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Timer10Select", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(13.0f, 8.0f);
        r12.verticalLineToRelative(8.0f);
        r12.horizontalLineToRelative(-3.0f);
        r12.verticalLineTo(8.0f);
        r12.horizontalLineTo(13.0f);
        r12.moveTo(13.0f, 5.0f);
        r12.horizontalLineToRelative(-3.0f);
        r12.curveTo(8.34f, 5.0f, 7.0f, 6.34f, 7.0f, 8.0f);
        r12.verticalLineToRelative(8.0f);
        r12.curveToRelative(0.0f, 1.66f, 1.34f, 3.0f, 3.0f, 3.0f);
        r12.horizontalLineToRelative(3.0f);
        r12.curveToRelative(1.66f, 0.0f, 3.0f, -1.34f, 3.0f, -3.0f);
        r12.verticalLineTo(8.0f);
        r12.curveTo(16.0f, 6.34f, 14.66f, 5.0f, 13.0f, 5.0f);
        r12.close();
        r12.moveTo(2.5f, 8.0f);
        r12.horizontalLineTo(3.0f);
        r12.verticalLineToRelative(9.5f);
        r12.curveTo(3.0f, 18.33f, 3.67f, 19.0f, 4.5f, 19.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveTo(5.33f, 19.0f, 6.0f, 18.33f, 6.0f, 17.5f);
        r12.verticalLineTo(7.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.horizontalLineTo(2.5f);
        r12.curveTo(1.67f, 5.0f, 1.0f, 5.67f, 1.0f, 6.5f);
        r12.verticalLineToRelative(0.0f);
        r12.curveTo(1.0f, 7.33f, 1.67f, 8.0f, 2.5f, 8.0f);
        r12.close();
        r12.moveTo(18.5f, 11.0f);
        r12.curveToRelative(-0.83f, 0.0f, -1.5f, 0.68f, -1.5f, 1.5f);
        r12.verticalLineToRelative(2.0f);
        r12.curveToRelative(0.0f, 0.82f, 0.67f, 1.5f, 1.5f, 1.5f);
        r12.horizontalLineTo(21.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineToRelative(-3.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(3.5f);
        r12.curveToRelative(0.83f, 0.0f, 1.5f, -0.67f, 1.5f, -1.5f);
        r12.verticalLineToRelative(-2.0f);
        r12.curveToRelative(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
        r12.horizontalLineTo(19.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.horizontalLineToRelative(3.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineTo(18.5f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _timer10Select = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
