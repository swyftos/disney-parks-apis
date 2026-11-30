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

/* JADX INFO: compiled from: PestControl.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_pestControl", "Landroidx/compose/ui/graphics/vector/ImageVector;", "PestControl", "Landroidx/compose/material/icons/Icons$Outlined;", "getPestControl", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PestControlKt {
    private static ImageVector _pestControl;

    static {
    }

    public static final ImageVector getPestControl(Icons.Outlined r19) {
        ImageVector r0 = _pestControl;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.PestControl", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.0f, 15.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(-3.07f);
        r12.curveToRelative(-0.05f, -0.39f, -0.12f, -0.77f, -0.22f, -1.14f);
        r12.lineToRelative(2.58f, -1.49f);
        r12.lineToRelative(-1.0f, -1.73f);
        r12.lineTo(16.92f, 10.0f);
        r12.curveToRelative(-0.28f, -0.48f, -0.62f, -0.91f, -0.99f, -1.29f);
        r12.curveToRelative(0.1f, -0.56f, 0.2f, -1.69f, -0.58f, -2.89f);
        r12.lineTo(17.0f, 4.17f);
        r12.lineToRelative(-1.41f, -1.41f);
        r12.lineToRelative(-1.72f, 1.72f);
        r12.curveToRelative(-1.68f, -0.89f, -3.1f, -0.33f, -3.73f, 0.0f);
        r12.lineTo(8.41f, 2.76f);
        r12.lineTo(7.0f, 4.17f);
        r12.lineToRelative(1.65f, 1.65f);
        r12.curveToRelative(-0.78f, 1.2f, -0.68f, 2.34f, -0.58f, 2.89f);
        r12.curveTo(7.7f, 9.1f, 7.36f, 9.53f, 7.08f, 10.0f);
        r12.lineTo(4.71f, 8.63f);
        r12.lineToRelative(-1.0f, 1.73f);
        r12.lineToRelative(2.58f, 1.49f);
        r12.curveToRelative(-0.1f, 0.37f, -0.17f, 0.75f, -0.22f, 1.14f);
        r12.horizontalLineTo(3.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(3.07f);
        r12.curveToRelative(0.05f, 0.39f, 0.12f, 0.77f, 0.22f, 1.14f);
        r12.lineToRelative(-2.58f, 1.49f);
        r12.lineToRelative(1.0f, 1.73f);
        r12.lineTo(7.08f, 18.0f);
        r12.curveToRelative(1.08f, 1.81f, 2.88f, 3.0f, 4.92f, 3.0f);
        r12.reflectiveCurveToRelative(3.84f, -1.19f, 4.92f, -3.0f);
        r12.lineToRelative(2.37f, 1.37f);
        r12.lineToRelative(1.0f, -1.73f);
        r12.lineToRelative(-2.58f, -1.49f);
        r12.curveToRelative(0.1f, -0.37f, 0.17f, -0.75f, 0.22f, -1.14f);
        r12.horizontalLineTo(21.0f);
        r12.close();
        r12.moveTo(12.0f, 6.0f);
        r12.curveToRelative(0.88f, 0.0f, 1.62f, 0.57f, 1.88f, 1.36f);
        r12.curveTo(13.29f, 7.13f, 12.66f, 7.0f, 12.0f, 7.0f);
        r12.reflectiveCurveToRelative(-1.29f, 0.13f, -1.88f, 0.36f);
        r12.curveTo(10.38f, 6.57f, 11.12f, 6.0f, 12.0f, 6.0f);
        r12.close();
        r12.moveTo(12.0f, 19.0f);
        r12.curveToRelative(-2.21f, 0.0f, -4.0f, -2.24f, -4.0f, -5.0f);
        r12.reflectiveCurveToRelative(1.79f, -5.0f, 4.0f, -5.0f);
        r12.reflectiveCurveToRelative(4.0f, 2.24f, 4.0f, 5.0f);
        r12.reflectiveCurveTo(14.21f, 19.0f, 12.0f, 19.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(11.0f, 11.0f);
        r2.horizontalLineToRelative(2.0f);
        r2.verticalLineToRelative(6.0f);
        r2.horizontalLineToRelative(-2.0f);
        r2.close();
        ImageVector r7 = ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _pestControl = r7;
        Intrinsics.checkNotNull(r7);
        return r7;
    }
}
