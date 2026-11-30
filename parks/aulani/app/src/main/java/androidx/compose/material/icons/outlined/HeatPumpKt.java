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

/* JADX INFO: compiled from: HeatPump.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_heatPump", "Landroidx/compose/ui/graphics/vector/ImageVector;", "HeatPump", "Landroidx/compose/material/icons/Icons$Outlined;", "getHeatPump", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class HeatPumpKt {
    private static ImageVector _heatPump;

    static {
    }

    public static final ImageVector getHeatPump(Icons.Outlined r19) {
        ImageVector r0 = _heatPump;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.HeatPump", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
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
        r12.moveTo(19.0f, 19.0f);
        r12.horizontalLineTo(5.0f);
        r12.verticalLineTo(5.0f);
        r12.horizontalLineToRelative(14.0f);
        r12.verticalLineTo(19.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(12.0f, 18.0f);
        r15.curveToRelative(3.31f, 0.0f, 6.0f, -2.69f, 6.0f, -6.0f);
        r15.reflectiveCurveToRelative(-2.69f, -6.0f, -6.0f, -6.0f);
        r15.reflectiveCurveToRelative(-6.0f, 2.69f, -6.0f, 6.0f);
        r15.reflectiveCurveTo(8.69f, 18.0f, 12.0f, 18.0f);
        r15.close();
        r15.moveTo(11.25f, 15.92f);
        r15.curveToRelative(-0.55f, -0.1f, -1.05f, -0.32f, -1.5f, -0.62f);
        r15.lineToRelative(1.5f, -1.5f);
        r15.verticalLineTo(15.92f);
        r15.close();
        r15.moveTo(12.75f, 15.92f);
        r15.verticalLineToRelative(-2.11f);
        r15.lineToRelative(1.5f, 1.5f);
        r15.curveTo(13.8f, 15.61f, 13.3f, 15.82f, 12.75f, 15.92f);
        r15.close();
        r15.moveTo(15.31f, 14.25f);
        r15.lineToRelative(-1.5f, -1.5f);
        r15.horizontalLineToRelative(2.11f);
        r15.curveTo(15.82f, 13.3f, 15.61f, 13.8f, 15.31f, 14.25f);
        r15.close();
        r15.moveTo(15.92f, 11.25f);
        r15.horizontalLineToRelative(-2.11f);
        r15.lineToRelative(1.5f, -1.5f);
        r15.curveTo(15.61f, 10.2f, 15.82f, 10.7f, 15.92f, 11.25f);
        r15.close();
        r15.moveTo(12.75f, 8.08f);
        r15.curveToRelative(0.55f, 0.1f, 1.05f, 0.32f, 1.5f, 0.62f);
        r15.lineToRelative(-1.5f, 1.5f);
        r15.verticalLineTo(8.08f);
        r15.close();
        r15.moveTo(12.0f, 11.0f);
        r15.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r15.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r15.reflectiveCurveToRelative(-1.0f, -0.45f, -1.0f, -1.0f);
        r15.curveTo(11.0f, 11.45f, 11.45f, 11.0f, 12.0f, 11.0f);
        r15.close();
        r15.moveTo(11.25f, 8.08f);
        r15.verticalLineToRelative(2.11f);
        r15.lineToRelative(-1.5f, -1.5f);
        r15.curveTo(10.2f, 8.39f, 10.7f, 8.18f, 11.25f, 8.08f);
        r15.close();
        r15.moveTo(8.69f, 9.75f);
        r15.lineToRelative(1.5f, 1.5f);
        r15.horizontalLineTo(8.08f);
        r15.curveTo(8.18f, 10.7f, 8.39f, 10.2f, 8.69f, 9.75f);
        r15.close();
        r15.moveTo(10.19f, 12.75f);
        r15.lineToRelative(-1.5f, 1.5f);
        r15.curveToRelative(-0.3f, -0.44f, -0.51f, -0.95f, -0.62f, -1.5f);
        r15.horizontalLineTo(10.19f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _heatPump = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
