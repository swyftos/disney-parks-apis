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

/* JADX INFO: compiled from: PortableWifiOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_portableWifiOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "PortableWifiOff", "Landroidx/compose/material/icons/Icons$Rounded;", "getPortableWifiOff", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PortableWifiOffKt {
    private static ImageVector _portableWifiOff;

    static {
    }

    public static final ImageVector getPortableWifiOff(Icons.Rounded r19) {
        ImageVector r0 = _portableWifiOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.PortableWifiOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(2.71f, 3.07f);
        r12.curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        r12.lineTo(4.1f, 5.87f);
        r12.curveTo(2.79f, 7.57f, 2.0f, 9.69f, 2.0f, 12.0f);
        r12.curveToRelative(0.0f, 3.3f, 1.6f, 6.22f, 4.06f, 8.04f);
        r12.curveToRelative(0.48f, 0.35f, 1.16f, 0.21f, 1.46f, -0.31f);
        r12.curveToRelative(0.25f, -0.43f, 0.14f, -0.99f, -0.26f, -1.29f);
        r12.curveTo(5.29f, 16.98f, 4.0f, 14.65f, 4.0f, 12.0f);
        r12.curveToRelative(0.0f, -1.76f, 0.57f, -3.38f, 1.53f, -4.69f);
        r12.lineToRelative(1.43f, 1.44f);
        r12.curveTo(6.36f, 9.68f, 6.0f, 10.8f, 6.0f, 12.0f);
        r12.curveToRelative(0.0f, 1.8f, 0.8f, 3.41f, 2.06f, 4.51f);
        r12.curveToRelative(0.46f, 0.4f, 1.19f, 0.25f, 1.5f, -0.28f);
        r12.lineToRelative(0.01f, -0.01f);
        r12.curveToRelative(0.24f, -0.42f, 0.13f, -0.94f, -0.23f, -1.26f);
        r12.curveTo(8.52f, 14.23f, 8.0f, 13.18f, 8.0f, 12.0f);
        r12.curveToRelative(0.0f, -0.65f, 0.17f, -1.25f, 0.44f, -1.79f);
        r12.lineToRelative(1.58f, 1.58f);
        r12.lineTo(10.0f, 12.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.lineToRelative(0.21f, -0.02f);
        r12.lineToRelative(6.81f, 6.81f);
        r12.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r12.curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        r12.lineTo(4.13f, 3.07f);
        r12.curveToRelative(-0.39f, -0.39f, -1.03f, -0.39f, -1.42f, 0.0f);
        r12.close();
        r12.moveTo(17.71f, 13.82f);
        r12.curveToRelative(0.18f, -0.57f, 0.29f, -1.19f, 0.29f, -1.82f);
        r12.curveToRelative(0.0f, -3.31f, -2.69f, -6.0f, -6.0f, -6.0f);
        r12.curveToRelative(-0.63f, 0.0f, -1.25f, 0.11f, -1.82f, 0.29f);
        r12.lineToRelative(1.72f, 1.72f);
        r12.curveToRelative(0.03f, 0.0f, 0.06f, -0.01f, 0.1f, -0.01f);
        r12.curveToRelative(2.21f, 0.0f, 4.0f, 1.79f, 4.0f, 4.0f);
        r12.curveToRelative(0.0f, 0.04f, -0.01f, 0.07f, -0.01f, 0.11f);
        r12.lineToRelative(1.72f, 1.71f);
        r12.close();
        r12.moveTo(12.0f, 4.0f);
        r12.curveToRelative(4.42f, 0.0f, 8.0f, 3.58f, 8.0f, 8.0f);
        r12.curveToRelative(0.0f, 1.2f, -0.29f, 2.32f, -0.77f, 3.35f);
        r12.lineToRelative(1.49f, 1.49f);
        r12.curveTo(21.53f, 15.4f, 22.0f, 13.76f, 22.0f, 12.0f);
        r12.curveToRelative(0.0f, -5.52f, -4.48f, -10.0f, -10.0f, -10.0f);
        r12.curveToRelative(-1.76f, 0.0f, -3.4f, 0.48f, -4.84f, 1.28f);
        r12.lineToRelative(1.48f, 1.48f);
        r12.curveTo(9.66f, 4.28f, 10.8f, 4.0f, 12.0f, 4.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _portableWifiOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
