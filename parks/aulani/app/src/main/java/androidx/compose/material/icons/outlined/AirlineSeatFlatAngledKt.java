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

/* JADX INFO: compiled from: AirlineSeatFlatAngled.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_airlineSeatFlatAngled", "Landroidx/compose/ui/graphics/vector/ImageVector;", "AirlineSeatFlatAngled", "Landroidx/compose/material/icons/Icons$Outlined;", "getAirlineSeatFlatAngled", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AirlineSeatFlatAngledKt {
    private static ImageVector _airlineSeatFlatAngled;

    static {
    }

    public static final ImageVector getAirlineSeatFlatAngled(Icons.Outlined r19) {
        ImageVector r0 = _airlineSeatFlatAngled;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.AirlineSeatFlatAngled", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(6.0f, 6.5f);
        r12.curveToRelative(0.31f, 0.0f, 0.7f, 0.15f, 0.9f, 0.56f);
        r12.curveToRelative(0.24f, 0.5f, 0.02f, 1.1f, -0.47f, 1.34f);
        r12.curveToRelative(-0.14f, 0.06f, -0.28f, 0.1f, -0.43f, 0.1f);
        r12.curveToRelative(-0.3f, 0.0f, -0.7f, -0.15f, -0.89f, -0.56f);
        r12.curveToRelative(-0.17f, -0.34f, -0.1f, -0.63f, -0.05f, -0.78f);
        r12.curveToRelative(0.05f, -0.14f, 0.18f, -0.4f, 0.51f, -0.56f);
        r12.curveToRelative(0.14f, -0.06f, 0.28f, -0.1f, 0.43f, -0.1f);
        r12.moveToRelative(6.47f, 2.11f);
        r12.lineToRelative(6.69f, 2.41f);
        r12.curveToRelative(0.52f, 0.19f, 0.93f, 0.56f, 1.15f, 1.05f);
        r12.curveToRelative(0.22f, 0.48f, 0.25f, 1.03f, 0.06f, 1.53f);
        r12.lineToRelative(-0.01f, 0.02f);
        r12.lineToRelative(-8.59f, -3.11f);
        r12.lineToRelative(0.7f, -1.9f);
        r12.moveTo(10.0f, 15.19f);
        r12.lineToRelative(4.0f, 1.44f);
        r12.lineTo(14.0f, 17.0f);
        r12.horizontalLineToRelative(-4.0f);
        r12.verticalLineToRelative(-1.81f);
        r12.moveTo(6.0f, 4.5f);
        r12.curveToRelative(-0.44f, 0.0f, -0.88f, 0.1f, -1.3f, 0.3f);
        r12.curveToRelative(-1.49f, 0.71f, -2.12f, 2.5f, -1.4f, 4.0f);
        r12.curveToRelative(0.51f, 1.07f, 1.58f, 1.7f, 2.7f, 1.7f);
        r12.curveToRelative(0.44f, 0.0f, 0.88f, -0.1f, 1.3f, -0.3f);
        r12.curveToRelative(1.49f, -0.72f, 2.12f, -2.51f, 1.41f, -4.0f);
        r12.curveTo(8.19f, 5.13f, 7.12f, 4.5f, 6.0f, 4.5f);
        r12.close();
        r12.moveTo(11.28f, 6.05f);
        r12.lineTo(9.2f, 11.71f);
        r12.lineToRelative(12.36f, 4.47f);
        r12.lineToRelative(0.69f, -1.89f);
        r12.curveToRelative(0.77f, -2.09f, -0.31f, -4.39f, -2.41f, -5.15f);
        r12.lineToRelative(-8.56f, -3.09f);
        r12.close();
        r12.moveTo(2.19f, 10.25f);
        r12.lineToRelative(-0.69f, 1.89f);
        r12.lineTo(8.0f, 14.48f);
        r12.lineTo(8.0f, 19.0f);
        r12.horizontalLineToRelative(8.0f);
        r12.verticalLineToRelative(-1.63f);
        r12.lineTo(20.52f, 19.0f);
        r12.lineToRelative(0.69f, -1.89f);
        r12.lineToRelative(-19.02f, -6.86f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _airlineSeatFlatAngled = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
