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

/* JADX INFO: compiled from: SignalWifiOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_signalWifiOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SignalWifiOff", "Landroidx/compose/material/icons/Icons$Filled;", "getSignalWifiOff", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SignalWifiOffKt {
    private static ImageVector _signalWifiOff;

    static {
    }

    public static final ImageVector getSignalWifiOff(Icons.Filled r19) {
        ImageVector r0 = _signalWifiOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.SignalWifiOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(23.64f, 7.0f);
        r12.curveToRelative(-0.45f, -0.34f, -4.93f, -4.0f, -11.64f, -4.0f);
        r12.curveToRelative(-1.5f, 0.0f, -2.89f, 0.19f, -4.15f, 0.48f);
        r12.lineTo(18.18f, 13.8f);
        r12.lineTo(23.64f, 7.0f);
        r12.close();
        r12.moveTo(17.04f, 15.22f);
        r12.lineTo(3.27f, 1.44f);
        r12.lineTo(2.0f, 2.72f);
        r12.lineToRelative(2.05f, 2.06f);
        r12.curveTo(1.91f, 5.76f, 0.59f, 6.82f, 0.36f, 7.0f);
        r12.lineToRelative(11.63f, 14.49f);
        r12.lineToRelative(0.01f, 0.01f);
        r12.lineToRelative(0.01f, -0.01f);
        r12.lineToRelative(3.9f, -4.86f);
        r12.lineToRelative(3.32f, 3.32f);
        r12.lineToRelative(1.27f, -1.27f);
        r12.lineToRelative(-3.46f, -3.46f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _signalWifiOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
