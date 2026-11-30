package androidx.compose.material.icons.filled;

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
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_portableWifiOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "PortableWifiOff", "Landroidx/compose/material/icons/Icons$Filled;", "getPortableWifiOff", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PortableWifiOffKt {
    private static ImageVector _portableWifiOff;

    static {
    }

    public static final ImageVector getPortableWifiOff(Icons.Filled r19) {
        ImageVector r0 = _portableWifiOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.PortableWifiOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(17.56f, 14.24f);
        r12.curveToRelative(0.28f, -0.69f, 0.44f, -1.45f, 0.44f, -2.24f);
        r12.curveToRelative(0.0f, -3.31f, -2.69f, -6.0f, -6.0f, -6.0f);
        r12.curveToRelative(-0.79f, 0.0f, -1.55f, 0.16f, -2.24f, 0.44f);
        r12.lineToRelative(1.62f, 1.62f);
        r12.curveToRelative(0.2f, -0.03f, 0.41f, -0.06f, 0.62f, -0.06f);
        r12.curveToRelative(2.21f, 0.0f, 4.0f, 1.79f, 4.0f, 4.0f);
        r12.curveToRelative(0.0f, 0.21f, -0.02f, 0.42f, -0.05f, 0.63f);
        r12.lineToRelative(1.61f, 1.61f);
        r12.close();
        r12.moveTo(12.0f, 4.0f);
        r12.curveToRelative(4.42f, 0.0f, 8.0f, 3.58f, 8.0f, 8.0f);
        r12.curveToRelative(0.0f, 1.35f, -0.35f, 2.62f, -0.95f, 3.74f);
        r12.lineToRelative(1.47f, 1.47f);
        r12.curveTo(21.46f, 15.69f, 22.0f, 13.91f, 22.0f, 12.0f);
        r12.curveToRelative(0.0f, -5.52f, -4.48f, -10.0f, -10.0f, -10.0f);
        r12.curveToRelative(-1.91f, 0.0f, -3.69f, 0.55f, -5.21f, 1.47f);
        r12.lineToRelative(1.46f, 1.46f);
        r12.curveTo(9.37f, 4.34f, 10.65f, 4.0f, 12.0f, 4.0f);
        r12.close();
        r12.moveTo(3.27f, 2.5f);
        r12.lineTo(2.0f, 3.77f);
        r12.lineToRelative(2.1f, 2.1f);
        r12.curveTo(2.79f, 7.57f, 2.0f, 9.69f, 2.0f, 12.0f);
        r12.curveToRelative(0.0f, 3.7f, 2.01f, 6.92f, 4.99f, 8.65f);
        r12.lineToRelative(1.0f, -1.73f);
        r12.curveTo(5.61f, 17.53f, 4.0f, 14.96f, 4.0f, 12.0f);
        r12.curveToRelative(0.0f, -1.76f, 0.57f, -3.38f, 1.53f, -4.69f);
        r12.lineToRelative(1.43f, 1.44f);
        r12.curveTo(6.36f, 9.68f, 6.0f, 10.8f, 6.0f, 12.0f);
        r12.curveToRelative(0.0f, 2.22f, 1.21f, 4.15f, 3.0f, 5.19f);
        r12.lineToRelative(1.0f, -1.74f);
        r12.curveToRelative(-1.19f, -0.7f, -2.0f, -1.97f, -2.0f, -3.45f);
        r12.curveToRelative(0.0f, -0.65f, 0.17f, -1.25f, 0.44f, -1.79f);
        r12.lineToRelative(1.58f, 1.58f);
        r12.lineTo(10.0f, 12.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.lineToRelative(0.21f, -0.02f);
        r12.lineToRelative(0.01f, 0.01f);
        r12.lineToRelative(7.51f, 7.51f);
        r12.lineTo(21.0f, 20.23f);
        r12.lineTo(4.27f, 3.5f);
        r12.lineToRelative(-1.0f, -1.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _portableWifiOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
