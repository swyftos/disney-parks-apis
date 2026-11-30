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

/* JADX INFO: compiled from: VpnKey.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_vpnKey", "Landroidx/compose/ui/graphics/vector/ImageVector;", "VpnKey", "Landroidx/compose/material/icons/Icons$Outlined;", "getVpnKey", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class VpnKeyKt {
    private static ImageVector _vpnKey;

    static {
    }

    public static final ImageVector getVpnKey(Icons.Outlined r19) {
        ImageVector r0 = _vpnKey;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.VpnKey", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(22.0f, 19.0f);
        r12.horizontalLineToRelative(-6.0f);
        r12.verticalLineToRelative(-4.0f);
        r12.horizontalLineToRelative(-2.68f);
        r12.curveToRelative(-1.14f, 2.42f, -3.6f, 4.0f, -6.32f, 4.0f);
        r12.curveToRelative(-3.86f, 0.0f, -7.0f, -3.14f, -7.0f, -7.0f);
        r12.reflectiveCurveToRelative(3.14f, -7.0f, 7.0f, -7.0f);
        r12.curveToRelative(2.72f, 0.0f, 5.17f, 1.58f, 6.32f, 4.0f);
        r12.lineTo(24.0f, 9.0f);
        r12.verticalLineToRelative(6.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(4.0f);
        r12.close();
        r12.moveTo(18.0f, 17.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(-4.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.lineTo(11.94f, 11.0f);
        r12.lineToRelative(-0.23f, -0.67f);
        r12.curveTo(11.01f, 8.34f, 9.11f, 7.0f, 7.0f, 7.0f);
        r12.curveToRelative(-2.76f, 0.0f, -5.0f, 2.24f, -5.0f, 5.0f);
        r12.reflectiveCurveToRelative(2.24f, 5.0f, 5.0f, 5.0f);
        r12.curveToRelative(2.11f, 0.0f, 4.01f, -1.34f, 4.71f, -3.33f);
        r12.lineToRelative(0.23f, -0.67f);
        r12.lineTo(18.0f, 13.0f);
        r12.verticalLineToRelative(4.0f);
        r12.close();
        r12.moveTo(7.0f, 15.0f);
        r12.curveToRelative(-1.65f, 0.0f, -3.0f, -1.35f, -3.0f, -3.0f);
        r12.reflectiveCurveToRelative(1.35f, -3.0f, 3.0f, -3.0f);
        r12.reflectiveCurveToRelative(3.0f, 1.35f, 3.0f, 3.0f);
        r12.reflectiveCurveToRelative(-1.35f, 3.0f, -3.0f, 3.0f);
        r12.close();
        r12.moveTo(7.0f, 11.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.reflectiveCurveToRelative(0.45f, 1.0f, 1.0f, 1.0f);
        r12.reflectiveCurveToRelative(1.0f, -0.45f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(-0.45f, -1.0f, -1.0f, -1.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _vpnKey = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
