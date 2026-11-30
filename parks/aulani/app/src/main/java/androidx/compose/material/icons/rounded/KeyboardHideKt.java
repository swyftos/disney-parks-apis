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

/* JADX INFO: compiled from: KeyboardHide.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_keyboardHide", "Landroidx/compose/ui/graphics/vector/ImageVector;", "KeyboardHide", "Landroidx/compose/material/icons/Icons$Rounded;", "getKeyboardHide", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class KeyboardHideKt {
    private static ImageVector _keyboardHide;

    static {
    }

    public static final ImageVector getKeyboardHide(Icons.Rounded r19) {
        ImageVector r0 = _keyboardHide;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.KeyboardHide", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.0f, 3.0f);
        r12.lineTo(4.0f, 3.0f);
        r12.curveToRelative(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        r12.lineTo(2.0f, 15.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(16.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.lineTo(22.0f, 5.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.close();
        r12.moveTo(11.0f, 6.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.lineTo(11.0f, 6.0f);
        r12.close();
        r12.moveTo(11.0f, 9.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.lineTo(11.0f, 9.0f);
        r12.close();
        r12.moveTo(8.0f, 6.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.lineTo(8.0f, 8.0f);
        r12.lineTo(8.0f, 6.0f);
        r12.close();
        r12.moveTo(8.0f, 9.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.lineTo(8.0f, 11.0f);
        r12.lineTo(8.0f, 9.0f);
        r12.close();
        r12.moveTo(7.0f, 11.0f);
        r12.lineTo(5.0f, 11.0f);
        r12.lineTo(5.0f, 9.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.close();
        r12.moveTo(7.0f, 8.0f);
        r12.lineTo(5.0f, 8.0f);
        r12.lineTo(5.0f, 6.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.close();
        r12.moveTo(15.0f, 15.0f);
        r12.lineTo(9.0f, 15.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.reflectiveCurveToRelative(0.45f, -1.0f, 1.0f, -1.0f);
        r12.horizontalLineToRelative(6.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r12.reflectiveCurveToRelative(-0.45f, 1.0f, -1.0f, 1.0f);
        r12.close();
        r12.moveTo(16.0f, 11.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.lineTo(14.0f, 9.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.close();
        r12.moveTo(16.0f, 8.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.lineTo(14.0f, 6.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.close();
        r12.moveTo(19.0f, 11.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.lineTo(17.0f, 9.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.close();
        r12.moveTo(19.0f, 8.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.lineTo(17.0f, 6.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.close();
        r12.moveTo(12.35f, 22.65f);
        r12.lineToRelative(2.79f, -2.79f);
        r12.curveToRelative(0.31f, -0.31f, 0.09f, -0.85f, -0.35f, -0.85f);
        r12.lineTo(9.21f, 19.01f);
        r12.curveToRelative(-0.45f, 0.0f, -0.67f, 0.54f, -0.35f, 0.85f);
        r12.lineToRelative(2.79f, 2.79f);
        r12.curveToRelative(0.19f, 0.19f, 0.51f, 0.19f, 0.7f, 0.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _keyboardHide = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
