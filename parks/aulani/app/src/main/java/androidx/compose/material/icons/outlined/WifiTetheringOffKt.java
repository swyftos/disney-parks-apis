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

/* JADX INFO: compiled from: WifiTetheringOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_wifiTetheringOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "WifiTetheringOff", "Landroidx/compose/material/icons/Icons$Outlined;", "getWifiTetheringOff", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class WifiTetheringOffKt {
    private static ImageVector _wifiTetheringOff;

    static {
    }

    public static final ImageVector getWifiTetheringOff(Icons.Outlined r19) {
        ImageVector r0 = _wifiTetheringOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.WifiTetheringOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(2.81f, 2.81f);
        r12.lineTo(1.39f, 4.22f);
        r12.lineToRelative(2.69f, 2.69f);
        r12.curveTo(2.78f, 8.6f, 2.0f, 10.71f, 2.0f, 13.0f);
        r12.curveToRelative(0.0f, 2.76f, 1.12f, 5.26f, 2.93f, 7.07f);
        r12.lineToRelative(1.42f, -1.42f);
        r12.curveTo(4.9f, 17.21f, 4.0f, 15.21f, 4.0f, 13.0f);
        r12.curveToRelative(0.0f, -1.75f, 0.57f, -3.35f, 1.51f, -4.66f);
        r12.lineToRelative(1.43f, 1.43f);
        r12.curveTo(6.35f, 10.7f, 6.0f, 11.81f, 6.0f, 13.0f);
        r12.curveToRelative(0.0f, 1.66f, 0.68f, 3.15f, 1.76f, 4.24f);
        r12.lineToRelative(1.42f, -1.42f);
        r12.curveTo(8.45f, 15.1f, 8.0f, 14.11f, 8.0f, 13.0f);
        r12.curveToRelative(0.0f, -0.63f, 0.15f, -1.23f, 0.41f, -1.76f);
        r12.lineToRelative(1.61f, 1.61f);
        r12.curveToRelative(0.0f, 0.05f, -0.02f, 0.1f, -0.02f, 0.15f);
        r12.curveToRelative(0.0f, 0.55f, 0.23f, 1.05f, 0.59f, 1.41f);
        r12.curveTo(10.95f, 14.77f, 11.45f, 15.0f, 12.0f, 15.0f);
        r12.curveToRelative(0.05f, 0.0f, 0.1f, -0.01f, 0.16f, -0.02f);
        r12.lineToRelative(7.62f, 7.62f);
        r12.lineToRelative(1.41f, -1.41f);
        r12.lineTo(2.81f, 2.81f);
        r12.close();
        r12.moveTo(17.7f, 14.87f);
        r12.curveTo(17.89f, 14.28f, 18.0f, 13.65f, 18.0f, 13.0f);
        r12.curveToRelative(0.0f, -3.31f, -2.69f, -6.0f, -6.0f, -6.0f);
        r12.curveToRelative(-0.65f, 0.0f, -1.28f, 0.1f, -1.87f, 0.3f);
        r12.lineToRelative(1.71f, 1.71f);
        r12.curveTo(11.89f, 9.0f, 11.95f, 9.0f, 12.0f, 9.0f);
        r12.curveToRelative(2.21f, 0.0f, 4.0f, 1.79f, 4.0f, 4.0f);
        r12.curveToRelative(0.0f, 0.05f, 0.0f, 0.11f, -0.01f, 0.16f);
        r12.lineTo(17.7f, 14.87f);
        r12.close();
        r12.moveTo(12.0f, 5.0f);
        r12.curveToRelative(4.42f, 0.0f, 8.0f, 3.58f, 8.0f, 8.0f);
        r12.curveToRelative(0.0f, 1.22f, -0.27f, 2.37f, -0.77f, 3.4f);
        r12.lineToRelative(1.49f, 1.49f);
        r12.curveTo(21.53f, 16.45f, 22.0f, 14.78f, 22.0f, 13.0f);
        r12.curveToRelative(0.0f, -5.52f, -4.48f, -10.0f, -10.0f, -10.0f);
        r12.curveToRelative(-1.78f, 0.0f, -3.44f, 0.46f, -4.89f, 1.28f);
        r12.lineToRelative(1.48f, 1.48f);
        r12.curveTo(9.63f, 5.27f, 10.78f, 5.0f, 12.0f, 5.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _wifiTetheringOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
