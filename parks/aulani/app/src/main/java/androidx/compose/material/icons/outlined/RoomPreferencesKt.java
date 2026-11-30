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

/* JADX INFO: compiled from: RoomPreferences.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_roomPreferences", "Landroidx/compose/ui/graphics/vector/ImageVector;", "RoomPreferences", "Landroidx/compose/material/icons/Icons$Outlined;", "getRoomPreferences", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RoomPreferencesKt {
    private static ImageVector _roomPreferences;

    static {
    }

    public static final ImageVector getRoomPreferences(Icons.Outlined r19) {
        ImageVector r0 = _roomPreferences;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.RoomPreferences", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.69f, 16.37f);
        r12.lineToRelative(1.14f, -1.0f);
        r12.lineToRelative(-1.0f, -1.73f);
        r12.lineToRelative(-1.45f, 0.49f);
        r12.curveToRelative(-0.32f, -0.27f, -0.68f, -0.48f, -1.08f, -0.63f);
        r12.lineTo(19.0f, 12.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.lineToRelative(-0.3f, 1.49f);
        r12.curveToRelative(-0.4f, 0.15f, -0.76f, 0.36f, -1.08f, 0.63f);
        r12.lineToRelative(-1.45f, -0.49f);
        r12.lineToRelative(-1.0f, 1.73f);
        r12.lineToRelative(1.14f, 1.0f);
        r12.curveToRelative(-0.08f, 0.5f, -0.08f, 0.76f, 0.0f, 1.26f);
        r12.lineToRelative(-1.14f, 1.0f);
        r12.lineToRelative(1.0f, 1.73f);
        r12.lineToRelative(1.45f, -0.49f);
        r12.curveToRelative(0.32f, 0.27f, 0.68f, 0.48f, 1.08f, 0.63f);
        r12.lineTo(17.0f, 22.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.lineToRelative(0.3f, -1.49f);
        r12.curveToRelative(0.4f, -0.15f, 0.76f, -0.36f, 1.08f, -0.63f);
        r12.lineToRelative(1.45f, 0.49f);
        r12.lineToRelative(1.0f, -1.73f);
        r12.lineToRelative(-1.14f, -1.0f);
        r12.curveTo(21.77f, 17.13f, 21.77f, 16.87f, 21.69f, 16.37f);
        r12.close();
        r12.moveTo(18.0f, 19.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        r12.reflectiveCurveToRelative(0.9f, -2.0f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(2.0f, 0.9f, 2.0f, 2.0f);
        r12.reflectiveCurveTo(19.1f, 19.0f, 18.0f, 19.0f);
        r12.close();
        r12.moveTo(19.0f, 4.0f);
        r12.verticalLineToRelative(6.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(6.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(6.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(5.0f);
        r12.horizontalLineTo(7.0f);
        r12.verticalLineToRelative(14.0f);
        r12.horizontalLineToRelative(5.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineTo(3.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(3.0f);
        r12.horizontalLineToRelative(10.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineTo(19.0f);
        r12.close();
        r12.moveTo(12.0f, 13.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(13.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _roomPreferences = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
