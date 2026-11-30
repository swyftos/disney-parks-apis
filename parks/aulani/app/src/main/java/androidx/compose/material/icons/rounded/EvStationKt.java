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

/* JADX INFO: compiled from: EvStation.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_evStation", "Landroidx/compose/ui/graphics/vector/ImageVector;", "EvStation", "Landroidx/compose/material/icons/Icons$Rounded;", "getEvStation", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class EvStationKt {
    private static ImageVector _evStation;

    static {
    }

    public static final ImageVector getEvStation(Icons.Rounded r19) {
        ImageVector r0 = _evStation;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.EvStation", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(19.77f, 7.23f);
        r12.lineToRelative(0.01f, -0.01f);
        r12.lineToRelative(-3.19f, -3.19f);
        r12.curveToRelative(-0.29f, -0.29f, -0.77f, -0.29f, -1.06f, 0.0f);
        r12.curveToRelative(-0.29f, 0.29f, -0.29f, 0.77f, 0.0f, 1.06f);
        r12.lineToRelative(1.58f, 1.58f);
        r12.curveToRelative(-1.05f, 0.4f, -1.76f, 1.47f, -1.58f, 2.71f);
        r12.curveToRelative(0.16f, 1.1f, 1.1f, 1.99f, 2.2f, 2.11f);
        r12.curveToRelative(0.47f, 0.05f, 0.88f, -0.03f, 1.27f, -0.2f);
        r12.verticalLineToRelative(7.21f);
        r12.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r12.reflectiveCurveToRelative(-1.0f, -0.45f, -1.0f, -1.0f);
        r12.verticalLineTo(14.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.verticalLineTo(5.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.horizontalLineTo(6.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        r12.verticalLineToRelative(15.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(8.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineToRelative(-6.5f);
        r12.horizontalLineToRelative(1.5f);
        r12.verticalLineToRelative(4.86f);
        r12.curveToRelative(0.0f, 1.31f, 0.94f, 2.5f, 2.24f, 2.63f);
        r12.curveToRelative(1.5f, 0.15f, 2.76f, -1.02f, 2.76f, -2.49f);
        r12.verticalLineTo(9.0f);
        r12.curveToRelative(0.0f, -0.69f, -0.28f, -1.32f, -0.73f, -1.77f);
        r12.close();
        r12.moveTo(18.0f, 10.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.reflectiveCurveToRelative(0.45f, -1.0f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r12.reflectiveCurveToRelative(-0.45f, 1.0f, -1.0f, 1.0f);
        r12.close();
        r12.moveTo(8.0f, 16.12f);
        r12.verticalLineTo(13.5f);
        r12.horizontalLineTo(6.83f);
        r12.curveToRelative(-0.38f, 0.0f, -0.62f, -0.4f, -0.44f, -0.74f);
        r12.lineToRelative(2.67f, -5.0f);
        r12.curveToRelative(0.24f, -0.45f, 0.94f, -0.28f, 0.94f, 0.24f);
        r12.verticalLineToRelative(3.0f);
        r12.horizontalLineToRelative(1.14f);
        r12.curveToRelative(0.38f, 0.0f, 0.62f, 0.41f, 0.43f, 0.75f);
        r12.lineToRelative(-2.64f, 4.62f);
        r12.curveToRelative(-0.25f, 0.44f, -0.93f, 0.26f, -0.93f, -0.25f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _evStation = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
