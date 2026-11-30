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

/* JADX INFO: compiled from: AirplanemodeInactive.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_airplanemodeInactive", "Landroidx/compose/ui/graphics/vector/ImageVector;", "AirplanemodeInactive", "Landroidx/compose/material/icons/Icons$Outlined;", "getAirplanemodeInactive", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AirplanemodeInactiveKt {
    private static ImageVector _airplanemodeInactive;

    static {
    }

    public static final ImageVector getAirplanemodeInactive(Icons.Outlined r19) {
        ImageVector r0 = _airplanemodeInactive;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.AirplanemodeInactive", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(10.5f, 7.67f);
        r12.verticalLineTo(3.5f);
        r12.curveTo(10.5f, 2.67f, 11.17f, 2.0f, 12.0f, 2.0f);
        r12.curveToRelative(0.83f, 0.0f, 1.5f, 0.67f, 1.5f, 1.5f);
        r12.verticalLineTo(9.0f);
        r12.lineToRelative(8.5f, 5.0f);
        r12.verticalLineToRelative(2.0f);
        r12.lineToRelative(-4.49f, -1.32f);
        r12.lineTo(10.5f, 7.67f);
        r12.close();
        r12.moveTo(19.78f, 22.61f);
        r12.lineToRelative(1.41f, -1.41f);
        r12.lineTo(13.5f, 13.5f);
        r12.lineTo(9.56f, 9.56f);
        r12.lineTo(2.81f, 2.81f);
        r12.lineTo(1.39f, 4.22f);
        r12.lineToRelative(6.38f, 6.38f);
        r12.lineTo(2.0f, 14.0f);
        r12.verticalLineToRelative(2.0f);
        r12.lineToRelative(8.5f, -2.5f);
        r12.verticalLineTo(19.0f);
        r12.lineTo(8.0f, 20.5f);
        r12.lineTo(8.0f, 22.0f);
        r12.lineToRelative(4.0f, -1.0f);
        r12.lineToRelative(4.0f, 1.0f);
        r12.lineToRelative(0.0f, -1.5f);
        r12.lineTo(13.5f, 19.0f);
        r12.verticalLineToRelative(-2.67f);
        r12.lineTo(19.78f, 22.61f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _airplanemodeInactive = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
