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

/* JADX INFO: compiled from: LocationDisabled.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_locationDisabled", "Landroidx/compose/ui/graphics/vector/ImageVector;", "LocationDisabled", "Landroidx/compose/material/icons/Icons$Outlined;", "getLocationDisabled", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LocationDisabledKt {
    private static ImageVector _locationDisabled;

    static {
    }

    public static final ImageVector getLocationDisabled(Icons.Outlined r19) {
        ImageVector r0 = _locationDisabled;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.LocationDisabled", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(23.0f, 13.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(-2.06f);
        r12.curveToRelative(-0.46f, -4.17f, -3.77f, -7.48f, -7.94f, -7.94f);
        r12.verticalLineTo(1.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(2.06f);
        r12.curveToRelative(-0.98f, 0.11f, -1.91f, 0.38f, -2.77f, 0.78f);
        r12.lineToRelative(1.53f, 1.53f);
        r12.curveTo(10.46f, 5.13f, 11.22f, 5.0f, 12.0f, 5.0f);
        r12.curveToRelative(3.87f, 0.0f, 7.0f, 3.13f, 7.0f, 7.0f);
        r12.curveToRelative(0.0f, 0.79f, -0.13f, 1.54f, -0.37f, 2.24f);
        r12.lineToRelative(1.53f, 1.53f);
        r12.curveToRelative(0.4f, -0.86f, 0.67f, -1.79f, 0.78f, -2.77f);
        r12.horizontalLineTo(23.0f);
        r12.close();
        r12.moveTo(4.41f, 2.86f);
        r12.lineTo(3.0f, 4.27f);
        r12.lineToRelative(2.04f, 2.04f);
        r12.curveTo(3.97f, 7.62f, 3.26f, 9.23f, 3.06f, 11.0f);
        r12.horizontalLineTo(1.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.06f);
        r12.curveToRelative(0.46f, 4.17f, 3.77f, 7.48f, 7.94f, 7.94f);
        r12.verticalLineTo(23.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(-2.06f);
        r12.curveToRelative(1.77f, -0.2f, 3.38f, -0.91f, 4.69f, -1.98f);
        r12.lineTo(19.73f, 21.0f);
        r12.lineToRelative(1.41f, -1.41f);
        r12.lineTo(4.41f, 2.86f);
        r12.close();
        r12.moveTo(12.0f, 19.0f);
        r12.curveToRelative(-3.87f, 0.0f, -7.0f, -3.13f, -7.0f, -7.0f);
        r12.curveToRelative(0.0f, -1.61f, 0.55f, -3.09f, 1.46f, -4.27f);
        r12.lineToRelative(9.81f, 9.81f);
        r12.curveTo(15.09f, 18.45f, 13.61f, 19.0f, 12.0f, 19.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _locationDisabled = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
