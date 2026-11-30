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

/* JADX INFO: compiled from: UsbOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_usbOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "UsbOff", "Landroidx/compose/material/icons/Icons$Rounded;", "getUsbOff", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class UsbOffKt {
    private static ImageVector _usbOff;

    static {
    }

    public static final ImageVector getUsbOff(Icons.Rounded r19) {
        ImageVector r0 = _usbOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.UsbOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(9.6f, 5.2f);
        r12.lineToRelative(2.0f, -2.67f);
        r12.curveToRelative(0.2f, -0.27f, 0.6f, -0.27f, 0.8f, 0.0f);
        r12.lineToRelative(2.0f, 2.67f);
        r12.curveTo(14.65f, 5.53f, 14.41f, 6.0f, 14.0f, 6.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.verticalLineToRelative(4.17f);
        r12.lineToRelative(-2.0f, -2.0f);
        r12.verticalLineTo(6.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.curveTo(9.59f, 6.0f, 9.35f, 5.53f, 9.6f, 5.2f);
        r12.close();
        r12.moveTo(15.5f, 12.0f);
        r12.horizontalLineTo(16.0f);
        r12.verticalLineToRelative(1.17f);
        r12.lineToRelative(1.77f, 1.77f);
        r12.curveTo(17.91f, 14.66f, 18.0f, 14.34f, 18.0f, 14.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(0.5f);
        r12.curveToRelative(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
        r12.verticalLineToRelative(-3.0f);
        r12.curveTo(19.0f, 8.22f, 18.78f, 8.0f, 18.5f, 8.0f);
        r12.horizontalLineToRelative(-3.0f);
        r12.curveTo(15.22f, 8.0f, 15.0f, 8.22f, 15.0f, 8.5f);
        r12.verticalLineToRelative(3.0f);
        r12.curveTo(15.0f, 11.78f, 15.22f, 12.0f, 15.5f, 12.0f);
        r12.close();
        r12.moveTo(20.49f, 21.9f);
        r12.lineTo(20.49f, 21.9f);
        r12.curveToRelative(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        r12.lineToRelative(-5.9f, -5.9f);
        r12.horizontalLineTo(13.0f);
        r12.verticalLineToRelative(2.28f);
        r12.curveToRelative(0.6f, 0.34f, 1.0f, 0.98f, 1.0f, 1.72f);
        r12.curveToRelative(0.0f, 1.2f, -1.07f, 2.16f, -2.31f, 1.98f);
        r12.curveToRelative(-0.88f, -0.13f, -1.59f, -0.88f, -1.68f, -1.77f);
        r12.curveToRelative(-0.08f, -0.83f, 0.33f, -1.55f, 0.99f, -1.93f);
        r12.verticalLineTo(16.0f);
        r12.horizontalLineTo(8.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        r12.verticalLineToRelative(-2.28f);
        r12.curveTo(5.4f, 11.38f, 5.0f, 10.74f, 5.0f, 10.0f);
        r12.curveToRelative(0.0f, -0.59f, 0.26f, -1.13f, 0.68f, -1.5f);
        r12.lineTo(2.1f, 4.93f);
        r12.curveToRelative(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        r12.curveToRelative(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        r12.lineToRelative(16.97f, 16.97f);
        r12.curveTo(20.88f, 20.88f, 20.88f, 21.51f, 20.49f, 21.9f);
        r12.close();
        r12.moveTo(11.0f, 13.83f);
        r12.lineToRelative(-2.51f, -2.51f);
        r12.curveToRelative(-0.14f, 0.16f, -0.31f, 0.29f, -0.49f, 0.4f);
        r12.verticalLineTo(14.0f);
        r12.horizontalLineToRelative(3.0f);
        r12.verticalLineTo(13.83f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _usbOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
