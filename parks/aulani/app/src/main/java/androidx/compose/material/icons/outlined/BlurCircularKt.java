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

/* JADX INFO: compiled from: BlurCircular.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_blurCircular", "Landroidx/compose/ui/graphics/vector/ImageVector;", "BlurCircular", "Landroidx/compose/material/icons/Icons$Outlined;", "getBlurCircular", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BlurCircularKt {
    private static ImageVector _blurCircular;

    static {
    }

    public static final ImageVector getBlurCircular(Icons.Outlined r19) {
        ImageVector r0 = _blurCircular;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.BlurCircular", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(10.0f, 9.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.reflectiveCurveToRelative(0.45f, 1.0f, 1.0f, 1.0f);
        r12.reflectiveCurveToRelative(1.0f, -0.45f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(-0.45f, -1.0f, -1.0f, -1.0f);
        r12.close();
        r12.moveTo(10.0f, 13.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.reflectiveCurveToRelative(0.45f, 1.0f, 1.0f, 1.0f);
        r12.reflectiveCurveToRelative(1.0f, -0.45f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(-0.45f, -1.0f, -1.0f, -1.0f);
        r12.close();
        r12.moveTo(7.0f, 9.5f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, 0.22f, -0.5f, 0.5f);
        r12.reflectiveCurveToRelative(0.22f, 0.5f, 0.5f, 0.5f);
        r12.reflectiveCurveToRelative(0.5f, -0.22f, 0.5f, -0.5f);
        r12.reflectiveCurveToRelative(-0.22f, -0.5f, -0.5f, -0.5f);
        r12.close();
        r12.moveTo(10.0f, 16.5f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, 0.22f, -0.5f, 0.5f);
        r12.reflectiveCurveToRelative(0.22f, 0.5f, 0.5f, 0.5f);
        r12.reflectiveCurveToRelative(0.5f, -0.22f, 0.5f, -0.5f);
        r12.reflectiveCurveToRelative(-0.22f, -0.5f, -0.5f, -0.5f);
        r12.close();
        r12.moveTo(7.0f, 13.5f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, 0.22f, -0.5f, 0.5f);
        r12.reflectiveCurveToRelative(0.22f, 0.5f, 0.5f, 0.5f);
        r12.reflectiveCurveToRelative(0.5f, -0.22f, 0.5f, -0.5f);
        r12.reflectiveCurveToRelative(-0.22f, -0.5f, -0.5f, -0.5f);
        r12.close();
        r12.moveTo(10.0f, 7.5f);
        r12.curveToRelative(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
        r12.reflectiveCurveToRelative(-0.22f, -0.5f, -0.5f, -0.5f);
        r12.reflectiveCurveToRelative(-0.5f, 0.22f, -0.5f, 0.5f);
        r12.reflectiveCurveToRelative(0.22f, 0.5f, 0.5f, 0.5f);
        r12.close();
        r12.moveTo(14.0f, 9.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.reflectiveCurveToRelative(0.45f, 1.0f, 1.0f, 1.0f);
        r12.reflectiveCurveToRelative(1.0f, -0.45f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(-0.45f, -1.0f, -1.0f, -1.0f);
        r12.close();
        r12.moveTo(14.0f, 7.5f);
        r12.curveToRelative(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
        r12.reflectiveCurveToRelative(-0.22f, -0.5f, -0.5f, -0.5f);
        r12.reflectiveCurveToRelative(-0.5f, 0.22f, -0.5f, 0.5f);
        r12.reflectiveCurveToRelative(0.22f, 0.5f, 0.5f, 0.5f);
        r12.close();
        r12.moveTo(17.0f, 13.5f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, 0.22f, -0.5f, 0.5f);
        r12.reflectiveCurveToRelative(0.22f, 0.5f, 0.5f, 0.5f);
        r12.reflectiveCurveToRelative(0.5f, -0.22f, 0.5f, -0.5f);
        r12.reflectiveCurveToRelative(-0.22f, -0.5f, -0.5f, -0.5f);
        r12.close();
        r12.moveTo(17.0f, 9.5f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, 0.22f, -0.5f, 0.5f);
        r12.reflectiveCurveToRelative(0.22f, 0.5f, 0.5f, 0.5f);
        r12.reflectiveCurveToRelative(0.5f, -0.22f, 0.5f, -0.5f);
        r12.reflectiveCurveToRelative(-0.22f, -0.5f, -0.5f, -0.5f);
        r12.close();
        r12.moveTo(12.0f, 2.0f);
        r12.curveTo(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        r12.reflectiveCurveToRelative(4.48f, 10.0f, 10.0f, 10.0f);
        r12.reflectiveCurveToRelative(10.0f, -4.48f, 10.0f, -10.0f);
        r12.reflectiveCurveTo(17.52f, 2.0f, 12.0f, 2.0f);
        r12.close();
        r12.moveTo(12.0f, 20.0f);
        r12.curveToRelative(-4.42f, 0.0f, -8.0f, -3.58f, -8.0f, -8.0f);
        r12.reflectiveCurveToRelative(3.58f, -8.0f, 8.0f, -8.0f);
        r12.reflectiveCurveToRelative(8.0f, 3.58f, 8.0f, 8.0f);
        r12.reflectiveCurveToRelative(-3.58f, 8.0f, -8.0f, 8.0f);
        r12.close();
        r12.moveTo(14.0f, 16.5f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, 0.22f, -0.5f, 0.5f);
        r12.reflectiveCurveToRelative(0.22f, 0.5f, 0.5f, 0.5f);
        r12.reflectiveCurveToRelative(0.5f, -0.22f, 0.5f, -0.5f);
        r12.reflectiveCurveToRelative(-0.22f, -0.5f, -0.5f, -0.5f);
        r12.close();
        r12.moveTo(14.0f, 13.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.reflectiveCurveToRelative(0.45f, 1.0f, 1.0f, 1.0f);
        r12.reflectiveCurveToRelative(1.0f, -0.45f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(-0.45f, -1.0f, -1.0f, -1.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _blurCircular = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
