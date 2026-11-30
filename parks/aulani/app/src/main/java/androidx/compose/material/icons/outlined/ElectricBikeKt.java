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

/* JADX INFO: compiled from: ElectricBike.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_electricBike", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ElectricBike", "Landroidx/compose/material/icons/Icons$Outlined;", "getElectricBike", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ElectricBikeKt {
    private static ImageVector _electricBike;

    static {
    }

    public static final ImageVector getElectricBike(Icons.Outlined r19) {
        ImageVector r0 = _electricBike;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.ElectricBike", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(19.0f, 7.0f);
        r12.horizontalLineToRelative(-0.82f);
        r12.lineToRelative(-1.7f, -4.68f);
        r12.curveTo(16.19f, 1.53f, 15.44f, 1.0f, 14.6f, 1.0f);
        r12.horizontalLineTo(12.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.6f);
        r12.lineToRelative(1.46f, 4.0f);
        r12.horizontalLineToRelative(-4.81f);
        r12.lineToRelative(-0.36f, -1.0f);
        r12.horizontalLineTo(12.0f);
        r12.verticalLineTo(4.0f);
        r12.horizontalLineTo(7.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(1.75f);
        r12.lineToRelative(1.82f, 5.0f);
        r12.horizontalLineTo(9.9f);
        r12.curveTo(9.46f, 8.77f, 7.59f, 7.12f, 5.25f, 7.01f);
        r12.curveTo(2.45f, 6.87f, 0.0f, 9.2f, 0.0f, 12.0f);
        r12.curveToRelative(0.0f, 2.8f, 2.2f, 5.0f, 5.0f, 5.0f);
        r12.curveToRelative(2.46f, 0.0f, 4.45f, -1.69f, 4.9f, -4.0f);
        r12.horizontalLineToRelative(4.2f);
        r12.curveToRelative(0.44f, 2.23f, 2.31f, 3.88f, 4.65f, 3.99f);
        r12.curveToRelative(2.8f, 0.13f, 5.25f, -2.19f, 5.25f, -5.0f);
        r12.curveTo(24.0f, 9.2f, 21.8f, 7.0f, 19.0f, 7.0f);
        r12.close();
        r12.moveTo(7.82f, 13.0f);
        r12.curveToRelative(-0.4f, 1.17f, -1.49f, 2.0f, -2.82f, 2.0f);
        r12.curveToRelative(-1.68f, 0.0f, -3.0f, -1.32f, -3.0f, -3.0f);
        r12.reflectiveCurveToRelative(1.32f, -3.0f, 3.0f, -3.0f);
        r12.curveToRelative(1.33f, 0.0f, 2.42f, 0.83f, 2.82f, 2.0f);
        r12.horizontalLineTo(5.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineTo(7.82f);
        r12.close();
        r12.moveTo(14.1f, 11.0f);
        r12.horizontalLineToRelative(-1.4f);
        r12.lineToRelative(-0.73f, -2.0f);
        r12.horizontalLineTo(15.0f);
        r12.curveTo(14.56f, 9.58f, 14.24f, 10.25f, 14.1f, 11.0f);
        r12.close();
        r12.moveTo(19.0f, 15.0f);
        r12.curveToRelative(-1.68f, 0.0f, -3.0f, -1.32f, -3.0f, -3.0f);
        r12.curveToRelative(0.0f, -0.93f, 0.41f, -1.73f, 1.05f, -2.28f);
        r12.lineToRelative(0.96f, 2.64f);
        r12.lineToRelative(1.88f, -0.68f);
        r12.lineToRelative(-0.97f, -2.67f);
        r12.curveTo(18.94f, 9.01f, 18.97f, 9.0f, 19.0f, 9.0f);
        r12.curveToRelative(1.68f, 0.0f, 3.0f, 1.32f, 3.0f, 3.0f);
        r12.reflectiveCurveTo(20.68f, 15.0f, 19.0f, 15.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(11.0f, 20.0f);
        r2.lineToRelative(-4.0f, 0.0f);
        r2.lineToRelative(6.0f, 3.0f);
        r2.lineToRelative(0.0f, -2.0f);
        r2.lineToRelative(4.0f, 0.0f);
        r2.lineToRelative(-6.0f, -3.0f);
        r2.close();
        ImageVector r7 = ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _electricBike = r7;
        Intrinsics.checkNotNull(r7);
        return r7;
    }
}
