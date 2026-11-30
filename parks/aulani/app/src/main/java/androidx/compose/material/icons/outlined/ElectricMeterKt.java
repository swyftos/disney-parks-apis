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

/* JADX INFO: compiled from: ElectricMeter.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_electricMeter", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ElectricMeter", "Landroidx/compose/material/icons/Icons$Outlined;", "getElectricMeter", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ElectricMeterKt {
    private static ImageVector _electricMeter;

    static {
    }

    public static final ImageVector getElectricMeter(Icons.Outlined r19) {
        ImageVector r0 = _electricMeter;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.ElectricMeter", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.0f, 11.0f);
        r12.curveToRelative(0.0f, -4.97f, -4.03f, -9.0f, -9.0f, -9.0f);
        r12.reflectiveCurveToRelative(-9.0f, 4.03f, -9.0f, 9.0f);
        r12.curveToRelative(0.0f, 3.92f, 2.51f, 7.24f, 6.0f, 8.48f);
        r12.verticalLineTo(22.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(-2.06f);
        r12.curveToRelative(0.33f, 0.04f, 0.66f, 0.06f, 1.0f, 0.06f);
        r12.reflectiveCurveToRelative(0.67f, -0.02f, 1.0f, -0.06f);
        r12.verticalLineTo(22.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(-2.52f);
        r12.curveTo(18.49f, 18.24f, 21.0f, 14.92f, 21.0f, 11.0f);
        r12.close();
        r12.moveTo(12.0f, 18.0f);
        r12.curveToRelative(-3.86f, 0.0f, -7.0f, -3.14f, -7.0f, -7.0f);
        r12.reflectiveCurveToRelative(3.14f, -7.0f, 7.0f, -7.0f);
        r12.reflectiveCurveToRelative(7.0f, 3.14f, 7.0f, 7.0f);
        r12.reflectiveCurveTo(15.86f, 18.0f, 12.0f, 18.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(8.0f, 7.0f);
        r2.horizontalLineToRelative(8.0f);
        r2.verticalLineToRelative(2.0f);
        r2.horizontalLineToRelative(-8.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r15 = StrokeCap.Companion.getButt-KaPHkGw();
        int r16 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r9 = new PathBuilder();
        r9.moveTo(12.75f, 10.0f);
        r9.lineToRelative(-3.0f, 3.0f);
        r9.lineToRelative(1.25f, 1.25f);
        r9.lineToRelative(-1.25f, 1.25f);
        r9.lineToRelative(1.5f, 1.5f);
        r9.lineToRelative(3.0f, -3.0f);
        r9.lineToRelative(-1.25f, -1.25f);
        r9.lineToRelative(1.25f, -1.25f);
        r9.close();
        ImageVector r17 = ImageVector.Builder.addPath-oIyEayM$default(r1, r9.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r15, r16, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _electricMeter = r17;
        Intrinsics.checkNotNull(r17);
        return r17;
    }
}
