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

/* JADX INFO: compiled from: MediaBluetoothOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_mediaBluetoothOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "MediaBluetoothOff", "Landroidx/compose/material/icons/Icons$Rounded;", "getMediaBluetoothOff", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MediaBluetoothOffKt {
    private static ImageVector _mediaBluetoothOff;

    static {
    }

    public static final ImageVector getMediaBluetoothOff(Icons.Rounded r19) {
        ImageVector r0 = _mediaBluetoothOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.MediaBluetoothOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(9.0f, 6.17f);
        r12.verticalLineTo(5.0f);
        r12.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(1.17f);
        r12.lineTo(9.0f, 6.17f);
        r12.close();
        r12.moveTo(19.42f, 15.0f);
        r12.lineToRelative(2.18f, 2.17f);
        r12.curveToRelative(0.22f, 0.22f, 0.22f, 0.58f, 0.0f, 0.8f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(-0.22f, 0.22f, -0.58f, 0.22f, -0.8f, 0.0f);
        r12.lineToRelative(-5.98f, -5.98f);
        r12.curveToRelative(-0.22f, -0.22f, -0.22f, -0.58f, 0.0f, -0.8f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.22f, -0.22f, 0.58f, -0.22f, 0.8f, 0.0f);
        r12.lineToRelative(2.35f, 2.35f);
        r12.verticalLineTo(9.61f);
        r12.curveToRelative(0.0f, -0.45f, 0.54f, -0.67f, 0.85f, -0.35f);
        r12.lineToRelative(2.82f, 2.82f);
        r12.curveToRelative(0.2f, 0.2f, 0.2f, 0.51f, 0.0f, 0.71f);
        r12.lineTo(19.42f, 15.0f);
        r12.close();
        r12.moveTo(19.17f, 13.55f);
        r12.lineToRelative(1.13f, -1.13f);
        r12.lineToRelative(-1.13f, -1.13f);
        r12.verticalLineTo(13.55f);
        r12.close();
        r12.moveTo(20.49f, 20.49f);
        r12.curveToRelative(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        r12.lineToRelative(-3.28f, -3.28f);
        r12.lineToRelative(-0.16f, 0.16f);
        r12.curveToRelative(-0.23f, 0.23f, -0.62f, 0.23f, -0.85f, 0.0f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(-0.23f, -0.23f, -0.23f, -0.62f, 0.0f, -0.85f);
        r12.lineToRelative(0.16f, -0.16f);
        r12.lineTo(11.0f, 13.83f);
        r12.lineToRelative(0.0f, 3.02f);
        r12.curveToRelative(0.0f, 2.07f, -1.68f, 4.01f, -3.74f, 4.14f);
        r12.curveTo(4.94f, 21.13f, 3.0f, 19.29f, 3.0f, 17.0f);
        r12.curveToRelative(0.0f, -2.21f, 1.79f, -4.0f, 4.01f, -4.0f);
        r12.curveToRelative(0.73f, 0.0f, 1.41f, 0.21f, 2.0f, 0.55f);
        r12.verticalLineToRelative(-1.72f);
        r12.lineTo(2.1f, 4.92f);
        r12.curveToRelative(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        r12.lineTo(20.49f, 20.49f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _mediaBluetoothOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
