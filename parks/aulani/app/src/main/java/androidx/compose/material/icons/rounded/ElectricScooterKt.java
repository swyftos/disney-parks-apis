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

/* JADX INFO: compiled from: ElectricScooter.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_electricScooter", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ElectricScooter", "Landroidx/compose/material/icons/Icons$Rounded;", "getElectricScooter", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ElectricScooterKt {
    private static ImageVector _electricScooter;

    static {
    }

    public static final ImageVector getElectricScooter(Icons.Rounded r19) {
        ImageVector r0 = _electricScooter;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.ElectricScooter", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(7.82f, 16.0f);
        r12.horizontalLineTo(15.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.curveToRelative(0.0f, -2.21f, 1.79f, -4.0f, 4.0f, -4.0f);
        r12.horizontalLineToRelative(0.74f);
        r12.lineToRelative(-1.9f, -8.44f);
        r12.curveTo(17.63f, 1.65f, 16.82f, 1.0f, 15.89f, 1.0f);
        r12.horizontalLineTo(13.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(2.89f);
        r12.lineToRelative(1.4f, 6.25f);
        r12.curveToRelative(0.0f, 0.0f, -0.01f, 0.0f, -0.01f, 0.0f);
        r12.curveToRelative(-2.16f, 0.65f, -3.81f, 2.48f, -4.19f, 4.75f);
        r12.horizontalLineTo(7.82f);
        r12.curveToRelative(-0.48f, -1.34f, -1.86f, -2.24f, -3.42f, -1.94f);
        r12.curveToRelative(-1.18f, 0.23f, -2.13f, 1.2f, -2.35f, 2.38f);
        r12.curveTo(1.7f, 16.34f, 3.16f, 18.0f, 5.0f, 18.0f);
        r12.curveTo(6.3f, 18.0f, 7.4f, 17.16f, 7.82f, 16.0f);
        r12.close();
        r12.moveTo(5.0f, 16.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.reflectiveCurveToRelative(0.45f, -1.0f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r12.reflectiveCurveTo(5.55f, 16.0f, 5.0f, 16.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(19.0f, 12.0f);
        r15.curveToRelative(-1.66f, 0.0f, -3.0f, 1.34f, -3.0f, 3.0f);
        r15.reflectiveCurveToRelative(1.34f, 3.0f, 3.0f, 3.0f);
        r15.reflectiveCurveToRelative(3.0f, -1.34f, 3.0f, -3.0f);
        r15.reflectiveCurveTo(20.66f, 12.0f, 19.0f, 12.0f);
        r15.close();
        r15.moveTo(19.0f, 16.0f);
        r15.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r15.reflectiveCurveToRelative(0.45f, -1.0f, 1.0f, -1.0f);
        r15.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r15.reflectiveCurveTo(19.55f, 16.0f, 19.0f, 16.0f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(11.0f, 20.0f);
        r2.lineToRelative(-4.0f, 0.0f);
        r2.lineToRelative(6.0f, 3.0f);
        r2.lineToRelative(0.0f, -2.0f);
        r2.lineToRelative(4.0f, 0.0f);
        r2.lineToRelative(-6.0f, -3.0f);
        r2.close();
        ImageVector r9 = ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _electricScooter = r9;
        Intrinsics.checkNotNull(r9);
        return r9;
    }
}
