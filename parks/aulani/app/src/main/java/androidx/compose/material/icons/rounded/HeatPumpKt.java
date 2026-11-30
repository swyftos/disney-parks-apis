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

/* JADX INFO: compiled from: HeatPump.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_heatPump", "Landroidx/compose/ui/graphics/vector/ImageVector;", "HeatPump", "Landroidx/compose/material/icons/Icons$Rounded;", "getHeatPump", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class HeatPumpKt {
    private static ImageVector _heatPump;

    static {
    }

    public static final ImageVector getHeatPump(Icons.Rounded r19) {
        ImageVector r0 = _heatPump;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.HeatPump", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(19.0f, 3.0f);
        r12.horizontalLineTo(5.0f);
        r12.curveTo(3.9f, 3.0f, 3.0f, 3.9f, 3.0f, 5.0f);
        r12.verticalLineToRelative(14.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(14.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineTo(5.0f);
        r12.curveTo(21.0f, 3.9f, 20.1f, 3.0f, 19.0f, 3.0f);
        r12.close();
        r12.moveTo(12.75f, 7.08f);
        r12.curveToRelative(0.82f, 0.12f, 1.57f, 0.44f, 2.2f, 0.91f);
        r12.lineToRelative(-2.2f, 2.2f);
        r12.verticalLineTo(7.08f);
        r12.close();
        r12.moveTo(11.25f, 7.08f);
        r12.verticalLineToRelative(3.11f);
        r12.lineToRelative(-2.2f, -2.2f);
        r12.curveTo(9.68f, 7.52f, 10.43f, 7.2f, 11.25f, 7.08f);
        r12.close();
        r12.moveTo(7.99f, 9.05f);
        r12.lineToRelative(2.2f, 2.2f);
        r12.horizontalLineTo(7.08f);
        r12.curveTo(7.2f, 10.43f, 7.52f, 9.68f, 7.99f, 9.05f);
        r12.close();
        r12.moveTo(7.08f, 12.75f);
        r12.horizontalLineToRelative(3.11f);
        r12.lineToRelative(-2.2f, 2.2f);
        r12.curveTo(7.52f, 14.32f, 7.2f, 13.57f, 7.08f, 12.75f);
        r12.close();
        r12.moveTo(11.25f, 16.92f);
        r12.curveToRelative(-0.82f, -0.12f, -1.57f, -0.44f, -2.2f, -0.91f);
        r12.lineToRelative(2.2f, -2.2f);
        r12.verticalLineTo(16.92f);
        r12.close();
        r12.moveTo(12.0f, 13.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r12.curveTo(13.0f, 12.55f, 12.55f, 13.0f, 12.0f, 13.0f);
        r12.close();
        r12.moveTo(12.75f, 16.92f);
        r12.verticalLineToRelative(-3.11f);
        r12.lineToRelative(2.2f, 2.2f);
        r12.curveTo(14.32f, 16.48f, 13.57f, 16.8f, 12.75f, 16.92f);
        r12.close();
        r12.moveTo(16.01f, 14.95f);
        r12.lineToRelative(-2.2f, -2.2f);
        r12.horizontalLineToRelative(3.11f);
        r12.curveTo(16.8f, 13.57f, 16.48f, 14.32f, 16.01f, 14.95f);
        r12.close();
        r12.moveTo(13.81f, 11.25f);
        r12.lineToRelative(2.2f, -2.2f);
        r12.curveToRelative(0.47f, 0.64f, 0.79f, 1.39f, 0.91f, 2.2f);
        r12.horizontalLineTo(13.81f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _heatPump = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
