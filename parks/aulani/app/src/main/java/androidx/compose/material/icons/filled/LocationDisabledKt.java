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

/* JADX INFO: compiled from: LocationDisabled.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_locationDisabled", "Landroidx/compose/ui/graphics/vector/ImageVector;", "LocationDisabled", "Landroidx/compose/material/icons/Icons$Filled;", "getLocationDisabled", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LocationDisabledKt {
    private static ImageVector _locationDisabled;

    static {
    }

    public static final ImageVector getLocationDisabled(Icons.Filled r19) {
        ImageVector r0 = _locationDisabled;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.LocationDisabled", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.94f, 11.0f);
        r12.curveToRelative(-0.46f, -4.17f, -3.77f, -7.48f, -7.94f, -7.94f);
        r12.lineTo(13.0f, 1.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(2.06f);
        r12.curveToRelative(-1.13f, 0.12f, -2.19f, 0.46f, -3.16f, 0.97f);
        r12.lineToRelative(1.5f, 1.5f);
        r12.curveTo(10.16f, 5.19f, 11.06f, 5.0f, 12.0f, 5.0f);
        r12.curveToRelative(3.87f, 0.0f, 7.0f, 3.13f, 7.0f, 7.0f);
        r12.curveToRelative(0.0f, 0.94f, -0.19f, 1.84f, -0.52f, 2.65f);
        r12.lineToRelative(1.5f, 1.5f);
        r12.curveToRelative(0.5f, -0.96f, 0.84f, -2.02f, 0.97f, -3.15f);
        r12.lineTo(23.0f, 13.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(-2.06f);
        r12.close();
        r12.moveTo(3.0f, 4.27f);
        r12.lineToRelative(2.04f, 2.04f);
        r12.curveTo(3.97f, 7.62f, 3.25f, 9.23f, 3.06f, 11.0f);
        r12.lineTo(1.0f, 11.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.06f);
        r12.curveToRelative(0.46f, 4.17f, 3.77f, 7.48f, 7.94f, 7.94f);
        r12.lineTo(11.0f, 23.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(-2.06f);
        r12.curveToRelative(1.77f, -0.2f, 3.38f, -0.91f, 4.69f, -1.98f);
        r12.lineTo(19.73f, 21.0f);
        r12.lineTo(21.0f, 19.73f);
        r12.lineTo(4.27f, 3.0f);
        r12.lineTo(3.0f, 4.27f);
        r12.close();
        r12.moveTo(16.27f, 17.54f);
        r12.curveTo(15.09f, 18.45f, 13.61f, 19.0f, 12.0f, 19.0f);
        r12.curveToRelative(-3.87f, 0.0f, -7.0f, -3.13f, -7.0f, -7.0f);
        r12.curveToRelative(0.0f, -1.61f, 0.55f, -3.09f, 1.46f, -4.27f);
        r12.lineToRelative(9.81f, 9.81f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _locationDisabled = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
