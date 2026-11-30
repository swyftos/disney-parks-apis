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

/* JADX INFO: compiled from: OilBarrel.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_oilBarrel", "Landroidx/compose/ui/graphics/vector/ImageVector;", "OilBarrel", "Landroidx/compose/material/icons/Icons$Outlined;", "getOilBarrel", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class OilBarrelKt {
    private static ImageVector _oilBarrel;

    static {
    }

    public static final ImageVector getOilBarrel(Icons.Outlined r19) {
        ImageVector r0 = _oilBarrel;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.OilBarrel", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(9.0f, 13.05f);
        r12.curveTo(9.0f, 14.68f, 10.34f, 16.0f, 12.0f, 16.0f);
        r12.reflectiveCurveToRelative(3.0f, -1.32f, 3.0f, -2.95f);
        r12.curveToRelative(0.0f, -1.31f, -0.53f, -1.69f, -3.0f, -4.55f);
        r12.curveTo(9.52f, 11.38f, 9.0f, 11.75f, 9.0f, 13.05f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(20.0f, 13.0f);
        r15.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r15.reflectiveCurveToRelative(-0.45f, -1.0f, -1.0f, -1.0f);
        r15.horizontalLineToRelative(-1.0f);
        r15.verticalLineTo(5.0f);
        r15.horizontalLineToRelative(1.0f);
        r15.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r15.reflectiveCurveToRelative(-0.45f, -1.0f, -1.0f, -1.0f);
        r15.horizontalLineTo(4.0f);
        r15.curveTo(3.45f, 3.0f, 3.0f, 3.45f, 3.0f, 4.0f);
        r15.reflectiveCurveToRelative(0.45f, 1.0f, 1.0f, 1.0f);
        r15.horizontalLineToRelative(1.0f);
        r15.verticalLineToRelative(6.0f);
        r15.horizontalLineTo(4.0f);
        r15.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r15.reflectiveCurveToRelative(0.45f, 1.0f, 1.0f, 1.0f);
        r15.horizontalLineToRelative(1.0f);
        r15.verticalLineToRelative(6.0f);
        r15.horizontalLineTo(4.0f);
        r15.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r15.reflectiveCurveToRelative(0.45f, 1.0f, 1.0f, 1.0f);
        r15.horizontalLineToRelative(16.0f);
        r15.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r15.reflectiveCurveToRelative(-0.45f, -1.0f, -1.0f, -1.0f);
        r15.horizontalLineToRelative(-1.0f);
        r15.verticalLineToRelative(-6.0f);
        r15.horizontalLineTo(20.0f);
        r15.close();
        r15.moveTo(17.0f, 19.0f);
        r15.horizontalLineTo(7.0f);
        r15.verticalLineToRelative(-6.0f);
        r15.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r15.reflectiveCurveToRelative(-0.45f, -1.0f, -1.0f, -1.0f);
        r15.verticalLineTo(5.0f);
        r15.horizontalLineToRelative(10.0f);
        r15.verticalLineToRelative(6.0f);
        r15.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r15.reflectiveCurveToRelative(0.45f, 1.0f, 1.0f, 1.0f);
        r15.verticalLineTo(19.0f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _oilBarrel = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
