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

/* JADX INFO: compiled from: VpnLock.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_vpnLock", "Landroidx/compose/ui/graphics/vector/ImageVector;", "VpnLock", "Landroidx/compose/material/icons/Icons$Outlined;", "getVpnLock", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class VpnLockKt {
    private static ImageVector _vpnLock;

    static {
    }

    public static final ImageVector getVpnLock(Icons.Outlined r19) {
        ImageVector r0 = _vpnLock;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.VpnLock", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(18.92f, 12.0f);
        r12.curveToRelative(0.04f, 0.33f, 0.08f, 0.66f, 0.08f, 1.0f);
        r12.curveToRelative(0.0f, 2.08f, -0.8f, 3.97f, -2.1f, 5.39f);
        r12.curveToRelative(-0.26f, -0.81f, -1.0f, -1.39f, -1.9f, -1.39f);
        r12.horizontalLineToRelative(-1.0f);
        r12.verticalLineToRelative(-3.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.lineTo(7.0f, 13.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.lineTo(10.0f, 8.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.lineTo(14.0f, 3.46f);
        r12.curveToRelative(-0.95f, -0.3f, -1.95f, -0.46f, -3.0f, -0.46f);
        r12.curveTo(5.48f, 3.0f, 1.0f, 7.48f, 1.0f, 13.0f);
        r12.reflectiveCurveToRelative(4.48f, 10.0f, 10.0f, 10.0f);
        r12.reflectiveCurveToRelative(10.0f, -4.48f, 10.0f, -10.0f);
        r12.curveToRelative(0.0f, -0.34f, -0.02f, -0.67f, -0.05f, -1.0f);
        r12.horizontalLineToRelative(-2.03f);
        r12.close();
        r12.moveTo(10.0f, 20.93f);
        r12.curveToRelative(-3.95f, -0.49f, -7.0f, -3.85f, -7.0f, -7.93f);
        r12.curveToRelative(0.0f, -0.62f, 0.08f, -1.21f, 0.21f, -1.79f);
        r12.lineTo(8.0f, 16.0f);
        r12.verticalLineToRelative(1.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.verticalLineToRelative(1.93f);
        r12.close();
        r12.moveTo(22.0f, 4.0f);
        r12.verticalLineToRelative(-0.5f);
        r12.curveTo(22.0f, 2.12f, 20.88f, 1.0f, 19.5f, 1.0f);
        r12.reflectiveCurveTo(17.0f, 2.12f, 17.0f, 3.5f);
        r12.lineTo(17.0f, 4.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(4.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(5.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.lineTo(23.0f, 5.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.close();
        r12.moveTo(21.0f, 4.0f);
        r12.horizontalLineToRelative(-3.0f);
        r12.verticalLineToRelative(-0.5f);
        r12.curveToRelative(0.0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
        r12.reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f);
        r12.lineTo(21.0f, 4.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _vpnLock = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
