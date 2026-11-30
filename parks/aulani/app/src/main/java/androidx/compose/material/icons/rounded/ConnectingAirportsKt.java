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

/* JADX INFO: compiled from: ConnectingAirports.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_connectingAirports", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ConnectingAirports", "Landroidx/compose/material/icons/Icons$Rounded;", "getConnectingAirports", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ConnectingAirportsKt {
    private static ImageVector _connectingAirports;

    static {
    }

    public static final ImageVector getConnectingAirports(Icons.Rounded r19) {
        ImageVector r0 = _connectingAirports;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.ConnectingAirports", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(15.93f, 10.6f);
        r12.curveToRelative(0.39f, 0.0f, 0.66f, 0.37f, 0.55f, 0.74f);
        r12.lineTo(15.4f, 15.0f);
        r12.horizontalLineToRelative(2.85f);
        r12.lineToRelative(0.59f, -0.78f);
        r12.curveToRelative(0.1f, -0.14f, 0.26f, -0.22f, 0.43f, -0.22f);
        r12.curveToRelative(0.36f, 0.0f, 0.62f, 0.35f, 0.52f, 0.7f);
        r12.lineTo(19.4f, 16.0f);
        r12.lineToRelative(0.39f, 1.3f);
        r12.curveToRelative(0.1f, 0.35f, -0.16f, 0.7f, -0.52f, 0.7f);
        r12.curveToRelative(-0.17f, 0.0f, -0.33f, -0.08f, -0.43f, -0.22f);
        r12.lineTo(18.25f, 17.0f);
        r12.horizontalLineTo(15.4f);
        r12.lineToRelative(1.08f, 3.66f);
        r12.curveToRelative(0.11f, 0.37f, -0.17f, 0.74f, -0.55f, 0.74f);
        r12.curveToRelative(-0.2f, 0.0f, -0.39f, -0.11f, -0.5f, -0.28f);
        r12.lineTo(13.0f, 17.0f);
        r12.horizontalLineToRelative(-2.97f);
        r12.curveToRelative(-0.53f, 0.0f, -1.0f, -0.4f, -1.03f, -0.93f);
        r12.curveTo(8.96f, 15.48f, 9.43f, 15.0f, 10.0f, 15.0f);
        r12.horizontalLineToRelative(3.0f);
        r12.lineToRelative(2.43f, -4.12f);
        r12.curveTo(15.54f, 10.71f, 15.73f, 10.6f, 15.93f, 10.6f);
        r12.close();
        r12.moveTo(8.07f, 2.6f);
        r12.curveToRelative(-0.39f, 0.0f, -0.66f, 0.37f, -0.55f, 0.74f);
        r12.lineTo(8.6f, 7.0f);
        r12.horizontalLineTo(5.75f);
        r12.lineTo(5.16f, 6.22f);
        r12.curveTo(5.06f, 6.08f, 4.9f, 6.0f, 4.73f, 6.0f);
        r12.curveTo(4.37f, 6.0f, 4.11f, 6.35f, 4.21f, 6.7f);
        r12.lineTo(4.6f, 8.0f);
        r12.lineTo(4.21f, 9.3f);
        r12.curveTo(4.11f, 9.65f, 4.37f, 10.0f, 4.73f, 10.0f);
        r12.curveToRelative(0.17f, 0.0f, 0.33f, -0.08f, 0.43f, -0.22f);
        r12.lineTo(5.75f, 9.0f);
        r12.horizontalLineTo(8.6f);
        r12.lineToRelative(-1.08f, 3.66f);
        r12.curveToRelative(-0.11f, 0.37f, 0.17f, 0.74f, 0.55f, 0.74f);
        r12.curveToRelative(0.2f, 0.0f, 0.39f, -0.11f, 0.5f, -0.28f);
        r12.lineTo(11.0f, 9.0f);
        r12.horizontalLineToRelative(2.97f);
        r12.curveToRelative(0.53f, 0.0f, 1.0f, -0.4f, 1.03f, -0.93f);
        r12.curveTo(15.04f, 7.48f, 14.57f, 7.0f, 14.0f, 7.0f);
        r12.horizontalLineToRelative(-3.0f);
        r12.lineTo(8.57f, 2.88f);
        r12.curveTo(8.46f, 2.71f, 8.27f, 2.6f, 8.07f, 2.6f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _connectingAirports = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
