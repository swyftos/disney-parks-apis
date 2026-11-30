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

/* JADX INFO: compiled from: ElectricCar.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_electricCar", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ElectricCar", "Landroidx/compose/material/icons/Icons$Rounded;", "getElectricCar", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ElectricCarKt {
    private static ImageVector _electricCar;

    static {
    }

    public static final ImageVector getElectricCar(Icons.Rounded r19) {
        ImageVector r0 = _electricCar;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.ElectricCar", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(18.92f, 2.01f);
        r12.curveTo(18.72f, 1.42f, 18.16f, 1.0f, 17.5f, 1.0f);
        r12.horizontalLineToRelative(-11.0f);
        r12.curveTo(5.84f, 1.0f, 5.29f, 1.42f, 5.08f, 2.01f);
        r12.lineTo(3.11f, 7.68f);
        r12.curveTo(3.04f, 7.89f, 3.0f, 8.11f, 3.0f, 8.34f);
        r12.verticalLineToRelative(7.16f);
        r12.curveTo(3.0f, 16.33f, 3.67f, 17.0f, 4.5f, 17.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveTo(5.33f, 17.0f, 6.0f, 16.33f, 6.0f, 15.5f);
        r12.verticalLineTo(15.0f);
        r12.horizontalLineToRelative(12.0f);
        r12.verticalLineToRelative(0.5f);
        r12.curveToRelative(0.0f, 0.82f, 0.67f, 1.5f, 1.5f, 1.5f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(0.82f, 0.0f, 1.5f, -0.67f, 1.5f, -1.5f);
        r12.verticalLineTo(8.34f);
        r12.curveToRelative(0.0f, -0.22f, -0.04f, -0.45f, -0.11f, -0.66f);
        r12.lineTo(18.92f, 2.01f);
        r12.close();
        r12.moveTo(6.5f, 12.0f);
        r12.curveTo(5.67f, 12.0f, 5.0f, 11.33f, 5.0f, 10.5f);
        r12.reflectiveCurveTo(5.67f, 9.0f, 6.5f, 9.0f);
        r12.reflectiveCurveTo(8.0f, 9.67f, 8.0f, 10.5f);
        r12.reflectiveCurveTo(7.33f, 12.0f, 6.5f, 12.0f);
        r12.close();
        r12.moveTo(17.5f, 12.0f);
        r12.curveToRelative(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        r12.reflectiveCurveTo(16.67f, 9.0f, 17.5f, 9.0f);
        r12.reflectiveCurveTo(19.0f, 9.67f, 19.0f, 10.5f);
        r12.reflectiveCurveTo(18.33f, 12.0f, 17.5f, 12.0f);
        r12.close();
        r12.moveTo(5.0f, 7.0f);
        r12.lineToRelative(1.27f, -3.82f);
        r12.curveTo(6.41f, 2.78f, 6.79f, 2.5f, 7.22f, 2.5f);
        r12.horizontalLineToRelative(9.56f);
        r12.curveToRelative(0.43f, 0.0f, 0.81f, 0.28f, 0.95f, 0.68f);
        r12.lineTo(19.0f, 7.0f);
        r12.horizontalLineTo(5.0f);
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
        _electricCar = r7;
        Intrinsics.checkNotNull(r7);
        return r7;
    }
}
