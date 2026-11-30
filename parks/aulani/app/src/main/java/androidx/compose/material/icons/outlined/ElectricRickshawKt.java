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

/* JADX INFO: compiled from: ElectricRickshaw.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_electricRickshaw", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ElectricRickshaw", "Landroidx/compose/material/icons/Icons$Outlined;", "getElectricRickshaw", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ElectricRickshawKt {
    private static ImageVector _electricRickshaw;

    static {
    }

    public static final ImageVector getElectricRickshaw(Icons.Outlined r19) {
        ImageVector r0 = _electricRickshaw;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.ElectricRickshaw", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.0f, 11.18f);
        r12.verticalLineTo(9.72f);
        r12.curveToRelative(0.0f, -0.47f, -0.16f, -0.92f, -0.46f, -1.28f);
        r12.lineTo(16.6f, 3.72f);
        r12.curveTo(16.22f, 3.26f, 15.66f, 3.0f, 15.06f, 3.0f);
        r12.horizontalLineTo(3.0f);
        r12.curveTo(1.9f, 3.0f, 1.0f, 3.9f, 1.0f, 5.0f);
        r12.verticalLineToRelative(8.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(0.18f);
        r12.curveTo(3.6f, 16.16f, 4.7f, 17.0f, 6.0f, 17.0f);
        r12.reflectiveCurveToRelative(2.4f, -0.84f, 2.82f, -2.0f);
        r12.horizontalLineToRelative(8.37f);
        r12.curveToRelative(0.41f, 1.16f, 1.51f, 2.0f, 2.82f, 2.0f);
        r12.curveToRelative(1.66f, 0.0f, 3.0f, -1.34f, 3.0f, -3.0f);
        r12.curveTo(23.0f, 12.7f, 22.16f, 11.6f, 21.0f, 11.18f);
        r12.close();
        r12.moveTo(6.0f, 15.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.reflectiveCurveToRelative(0.45f, -1.0f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r12.reflectiveCurveTo(6.55f, 15.0f, 6.0f, 15.0f);
        r12.close();
        r12.moveTo(7.0f, 11.17f);
        r12.curveTo(6.69f, 11.06f, 6.35f, 11.0f, 6.0f, 11.0f);
        r12.curveToRelative(-1.3f, 0.0f, -2.42f, 0.84f, -2.83f, 2.0f);
        r12.horizontalLineTo(3.0f);
        r12.verticalLineToRelative(-3.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.verticalLineTo(11.17f);
        r12.close();
        r12.moveTo(7.0f, 8.0f);
        r12.horizontalLineTo(3.0f);
        r12.verticalLineTo(5.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.verticalLineTo(8.0f);
        r12.close();
        r12.moveTo(14.0f, 13.0f);
        r12.horizontalLineTo(9.0f);
        r12.verticalLineToRelative(-3.0f);
        r12.horizontalLineToRelative(3.0f);
        r12.verticalLineTo(8.0f);
        r12.horizontalLineTo(9.0f);
        r12.verticalLineTo(5.0f);
        r12.horizontalLineToRelative(5.0f);
        r12.verticalLineTo(13.0f);
        r12.close();
        r12.moveTo(16.0f, 6.12f);
        r12.lineTo(18.4f, 9.0f);
        r12.horizontalLineTo(16.0f);
        r12.verticalLineTo(6.12f);
        r12.close();
        r12.moveTo(17.17f, 13.0f);
        r12.horizontalLineTo(16.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(3.0f);
        r12.verticalLineToRelative(0.17f);
        r12.curveTo(18.15f, 11.47f, 17.47f, 12.15f, 17.17f, 13.0f);
        r12.close();
        r12.moveTo(20.0f, 15.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.reflectiveCurveToRelative(0.45f, -1.0f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r12.reflectiveCurveTo(20.55f, 15.0f, 20.0f, 15.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(7.0f, 20.0f);
        r2.lineToRelative(4.0f, 0.0f);
        r2.lineToRelative(0.0f, -2.0f);
        r2.lineToRelative(6.0f, 3.0f);
        r2.lineToRelative(-4.0f, 0.0f);
        r2.lineToRelative(0.0f, 2.0f);
        r2.close();
        ImageVector r7 = ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _electricRickshaw = r7;
        Intrinsics.checkNotNull(r7);
        return r7;
    }
}
