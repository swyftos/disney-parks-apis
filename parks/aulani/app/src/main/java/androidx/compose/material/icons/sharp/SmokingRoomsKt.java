package androidx.compose.material.icons.sharp;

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

/* JADX INFO: compiled from: SmokingRooms.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_smokingRooms", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SmokingRooms", "Landroidx/compose/material/icons/Icons$Sharp;", "getSmokingRooms", "(Landroidx/compose/material/icons/Icons$Sharp;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SmokingRoomsKt {
    private static ImageVector _smokingRooms;

    static {
    }

    public static final ImageVector getSmokingRooms(Icons.Sharp r19) {
        ImageVector r0 = _smokingRooms;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Sharp.SmokingRooms", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(2.0f, 16.0f);
        r12.horizontalLineToRelative(15.0f);
        r12.verticalLineToRelative(3.0f);
        r12.lineTo(2.0f, 19.0f);
        r12.verticalLineToRelative(-3.0f);
        r12.close();
        r12.moveTo(20.5f, 16.0f);
        r12.lineTo(22.0f, 16.0f);
        r12.verticalLineToRelative(3.0f);
        r12.horizontalLineToRelative(-1.5f);
        r12.verticalLineToRelative(-3.0f);
        r12.close();
        r12.moveTo(18.0f, 16.0f);
        r12.horizontalLineToRelative(1.5f);
        r12.verticalLineToRelative(3.0f);
        r12.lineTo(18.0f, 19.0f);
        r12.verticalLineToRelative(-3.0f);
        r12.close();
        r12.moveTo(18.85f, 7.73f);
        r12.curveToRelative(0.62f, -0.61f, 1.0f, -1.45f, 1.0f, -2.38f);
        r12.curveTo(19.85f, 3.5f, 18.35f, 2.0f, 16.5f, 2.0f);
        r12.verticalLineToRelative(1.5f);
        r12.curveToRelative(1.02f, 0.0f, 1.85f, 0.83f, 1.85f, 1.85f);
        r12.reflectiveCurveTo(17.52f, 7.2f, 16.5f, 7.2f);
        r12.verticalLineToRelative(1.5f);
        r12.curveToRelative(2.24f, 0.0f, 4.0f, 1.83f, 4.0f, 4.07f);
        r12.lineTo(20.5f, 15.0f);
        r12.lineTo(22.0f, 15.0f);
        r12.verticalLineToRelative(-2.24f);
        r12.curveToRelative(0.0f, -2.22f, -1.28f, -4.14f, -3.15f, -5.03f);
        r12.close();
        r12.moveTo(16.03f, 10.2f);
        r12.lineTo(14.5f, 10.2f);
        r12.curveToRelative(-1.02f, 0.0f, -1.85f, -0.98f, -1.85f, -2.0f);
        r12.reflectiveCurveToRelative(0.83f, -1.75f, 1.85f, -1.75f);
        r12.verticalLineToRelative(-1.5f);
        r12.curveToRelative(-1.85f, 0.0f, -3.35f, 1.5f, -3.35f, 3.35f);
        r12.reflectiveCurveToRelative(1.5f, 3.35f, 3.35f, 3.35f);
        r12.horizontalLineToRelative(1.53f);
        r12.curveToRelative(1.05f, 0.0f, 1.97f, 0.74f, 1.97f, 2.05f);
        r12.lineTo(18.0f, 15.0f);
        r12.horizontalLineToRelative(1.5f);
        r12.verticalLineToRelative(-1.64f);
        r12.curveToRelative(0.0f, -1.81f, -1.6f, -3.16f, -3.47f, -3.16f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _smokingRooms = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
