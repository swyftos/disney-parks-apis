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

/* JADX INFO: compiled from: KeyboardCommandKey.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_keyboardCommandKey", "Landroidx/compose/ui/graphics/vector/ImageVector;", "KeyboardCommandKey", "Landroidx/compose/material/icons/Icons$Outlined;", "getKeyboardCommandKey", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class KeyboardCommandKeyKt {
    private static ImageVector _keyboardCommandKey;

    static {
    }

    public static final ImageVector getKeyboardCommandKey(Icons.Outlined r19) {
        ImageVector r0 = _keyboardCommandKey;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.KeyboardCommandKey", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(17.5f, 3.0f);
        r12.curveTo(15.57f, 3.0f, 14.0f, 4.57f, 14.0f, 6.5f);
        r12.verticalLineTo(8.0f);
        r12.horizontalLineToRelative(-4.0f);
        r12.verticalLineTo(6.5f);
        r12.curveTo(10.0f, 4.57f, 8.43f, 3.0f, 6.5f, 3.0f);
        r12.reflectiveCurveTo(3.0f, 4.57f, 3.0f, 6.5f);
        r12.reflectiveCurveTo(4.57f, 10.0f, 6.5f, 10.0f);
        r12.horizontalLineTo(8.0f);
        r12.verticalLineToRelative(4.0f);
        r12.horizontalLineTo(6.5f);
        r12.curveTo(4.57f, 14.0f, 3.0f, 15.57f, 3.0f, 17.5f);
        r12.reflectiveCurveTo(4.57f, 21.0f, 6.5f, 21.0f);
        r12.reflectiveCurveToRelative(3.5f, -1.57f, 3.5f, -3.5f);
        r12.verticalLineTo(16.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.verticalLineToRelative(1.5f);
        r12.curveToRelative(0.0f, 1.93f, 1.57f, 3.5f, 3.5f, 3.5f);
        r12.reflectiveCurveToRelative(3.5f, -1.57f, 3.5f, -3.5f);
        r12.reflectiveCurveTo(19.43f, 14.0f, 17.5f, 14.0f);
        r12.horizontalLineTo(16.0f);
        r12.verticalLineToRelative(-4.0f);
        r12.horizontalLineToRelative(1.5f);
        r12.curveToRelative(1.93f, 0.0f, 3.5f, -1.57f, 3.5f, -3.5f);
        r12.reflectiveCurveTo(19.43f, 3.0f, 17.5f, 3.0f);
        r12.lineTo(17.5f, 3.0f);
        r12.close();
        r12.moveTo(16.0f, 8.0f);
        r12.verticalLineTo(6.5f);
        r12.curveTo(16.0f, 5.67f, 16.67f, 5.0f, 17.5f, 5.0f);
        r12.reflectiveCurveTo(19.0f, 5.67f, 19.0f, 6.5f);
        r12.reflectiveCurveTo(18.33f, 8.0f, 17.5f, 8.0f);
        r12.horizontalLineTo(16.0f);
        r12.lineTo(16.0f, 8.0f);
        r12.close();
        r12.moveTo(6.5f, 8.0f);
        r12.curveTo(5.67f, 8.0f, 5.0f, 7.33f, 5.0f, 6.5f);
        r12.reflectiveCurveTo(5.67f, 5.0f, 6.5f, 5.0f);
        r12.reflectiveCurveTo(8.0f, 5.67f, 8.0f, 6.5f);
        r12.verticalLineTo(8.0f);
        r12.horizontalLineTo(6.5f);
        r12.lineTo(6.5f, 8.0f);
        r12.close();
        r12.moveTo(10.0f, 14.0f);
        r12.verticalLineToRelative(-4.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.verticalLineToRelative(4.0f);
        r12.horizontalLineTo(10.0f);
        r12.lineTo(10.0f, 14.0f);
        r12.close();
        r12.moveTo(17.5f, 19.0f);
        r12.curveToRelative(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        r12.verticalLineTo(16.0f);
        r12.horizontalLineToRelative(1.5f);
        r12.curveToRelative(0.83f, 0.0f, 1.5f, 0.67f, 1.5f, 1.5f);
        r12.reflectiveCurveTo(18.33f, 19.0f, 17.5f, 19.0f);
        r12.lineTo(17.5f, 19.0f);
        r12.close();
        r12.moveTo(6.5f, 19.0f);
        r12.curveTo(5.67f, 19.0f, 5.0f, 18.33f, 5.0f, 17.5f);
        r12.reflectiveCurveTo(5.67f, 16.0f, 6.5f, 16.0f);
        r12.horizontalLineTo(8.0f);
        r12.verticalLineToRelative(1.5f);
        r12.curveTo(8.0f, 18.33f, 7.33f, 19.0f, 6.5f, 19.0f);
        r12.lineTo(6.5f, 19.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _keyboardCommandKey = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
