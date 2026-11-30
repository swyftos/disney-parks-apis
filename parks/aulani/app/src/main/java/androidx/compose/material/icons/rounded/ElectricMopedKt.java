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

/* JADX INFO: compiled from: ElectricMoped.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_electricMoped", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ElectricMoped", "Landroidx/compose/material/icons/Icons$Rounded;", "getElectricMoped", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ElectricMopedKt {
    private static ImageVector _electricMoped;

    static {
    }

    public static final ImageVector getElectricMoped(Icons.Rounded r19) {
        ImageVector r0 = _electricMoped;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.ElectricMoped", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(19.0f, 5.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.65f);
        r12.lineTo(13.52f, 12.0f);
        r12.horizontalLineTo(10.0f);
        r12.verticalLineTo(8.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineTo(6.0f);
        r12.curveToRelative(-2.21f, 0.0f, -4.0f, 1.79f, -4.0f, 4.0f);
        r12.verticalLineToRelative(3.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.curveToRelative(0.0f, 1.66f, 1.34f, 3.0f, 3.0f, 3.0f);
        r12.reflectiveCurveToRelative(3.0f, -1.34f, 3.0f, -3.0f);
        r12.horizontalLineToRelative(4.48f);
        r12.lineTo(19.0f, 8.35f);
        r12.verticalLineTo(5.0f);
        r12.close();
        r12.moveTo(7.0f, 15.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.curveTo(8.0f, 14.55f, 7.55f, 15.0f, 7.0f, 15.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(9.0f, 4.0f);
        r15.horizontalLineTo(6.0f);
        r15.curveTo(5.45f, 4.0f, 5.0f, 4.45f, 5.0f, 5.0f);
        r15.verticalLineToRelative(0.0f);
        r15.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r15.horizontalLineToRelative(3.0f);
        r15.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r15.verticalLineToRelative(0.0f);
        r15.curveTo(10.0f, 4.45f, 9.55f, 4.0f, 9.0f, 4.0f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(19.0f, 11.0f);
        r18.curveToRelative(-1.66f, 0.0f, -3.0f, 1.34f, -3.0f, 3.0f);
        r18.reflectiveCurveToRelative(1.34f, 3.0f, 3.0f, 3.0f);
        r18.reflectiveCurveToRelative(3.0f, -1.34f, 3.0f, -3.0f);
        r18.reflectiveCurveTo(20.66f, 11.0f, 19.0f, 11.0f);
        r18.close();
        r18.moveTo(19.0f, 15.0f);
        r18.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r18.reflectiveCurveToRelative(0.45f, -1.0f, 1.0f, -1.0f);
        r18.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r18.reflectiveCurveTo(19.55f, 15.0f, 19.0f, 15.0f);
        r18.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r20 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(7.0f, 20.0f);
        r2.lineToRelative(4.0f, 0.0f);
        r2.lineToRelative(0.0f, -2.0f);
        r2.lineToRelative(6.0f, 3.0f);
        r2.lineToRelative(-4.0f, 0.0f);
        r2.lineToRelative(0.0f, 2.0f);
        r2.close();
        ImageVector r21 = ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r9, "", r20, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _electricMoped = r21;
        Intrinsics.checkNotNull(r21);
        return r21;
    }
}
