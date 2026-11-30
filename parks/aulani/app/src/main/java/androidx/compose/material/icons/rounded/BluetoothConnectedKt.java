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

/* JADX INFO: compiled from: BluetoothConnected.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_bluetoothConnected", "Landroidx/compose/ui/graphics/vector/ImageVector;", "BluetoothConnected", "Landroidx/compose/material/icons/Icons$Rounded;", "getBluetoothConnected", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BluetoothConnectedKt {
    private static ImageVector _bluetoothConnected;

    static {
    }

    public static final ImageVector getBluetoothConnected(Icons.Rounded r19) {
        ImageVector r0 = _bluetoothConnected;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.BluetoothConnected", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(6.0f, 13.0f);
        r12.curveToRelative(0.55f, -0.55f, 0.55f, -1.44f, 0.0f, -1.99f);
        r12.lineTo(6.0f, 11.0f);
        r12.curveToRelative(-0.55f, -0.55f, -1.45f, -0.55f, -2.0f, 0.0f);
        r12.reflectiveCurveToRelative(-0.55f, 1.45f, 0.0f, 2.0f);
        r12.reflectiveCurveToRelative(1.45f, 0.55f, 2.0f, 0.0f);
        r12.close();
        r12.moveTo(20.0f, 11.0f);
        r12.curveToRelative(-0.56f, -0.56f, -1.45f, -0.56f, -2.0f, -0.01f);
        r12.lineTo(18.0f, 11.0f);
        r12.curveToRelative(-0.55f, 0.55f, -0.55f, 1.44f, 0.0f, 1.99f);
        r12.lineTo(18.0f, 13.0f);
        r12.curveToRelative(0.55f, 0.55f, 1.44f, 0.55f, 1.99f, 0.0f);
        r12.lineTo(20.0f, 13.0f);
        r12.curveToRelative(0.55f, -0.55f, 0.55f, -1.45f, 0.0f, -2.0f);
        r12.close();
        r12.moveTo(17.0f, 7.0f);
        r12.lineToRelative(-4.29f, -4.29f);
        r12.curveToRelative(-0.63f, -0.63f, -1.71f, -0.19f, -1.71f, 0.7f);
        r12.verticalLineToRelative(6.18f);
        r12.lineTo(7.11f, 5.7f);
        r12.curveToRelative(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        r12.curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        r12.lineTo(10.59f, 12.0f);
        r12.lineTo(5.7f, 16.89f);
        r12.curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        r12.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r12.lineTo(11.0f, 14.41f);
        r12.verticalLineToRelative(6.18f);
        r12.curveToRelative(0.0f, 0.89f, 1.08f, 1.34f, 1.71f, 0.71f);
        r12.lineTo(17.0f, 17.0f);
        r12.curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.42f);
        r12.lineTo(13.41f, 12.0f);
        r12.lineTo(17.0f, 8.42f);
        r12.curveToRelative(0.39f, -0.39f, 0.39f, -1.03f, 0.0f, -1.42f);
        r12.close();
        r12.moveTo(14.88f, 16.29f);
        r12.lineTo(13.0f, 18.17f);
        r12.verticalLineToRelative(-3.76f);
        r12.lineToRelative(1.88f, 1.88f);
        r12.close();
        r12.moveTo(13.0f, 9.59f);
        r12.lineTo(13.0f, 5.83f);
        r12.lineToRelative(1.88f, 1.88f);
        r12.lineTo(13.0f, 9.59f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _bluetoothConnected = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
