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

/* JADX INFO: compiled from: BreakfastDining.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_breakfastDining", "Landroidx/compose/ui/graphics/vector/ImageVector;", "BreakfastDining", "Landroidx/compose/material/icons/Icons$Outlined;", "getBreakfastDining", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BreakfastDiningKt {
    private static ImageVector _breakfastDining;

    static {
    }

    public static final ImageVector getBreakfastDining(Icons.Outlined r19) {
        ImageVector r0 = _breakfastDining;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.BreakfastDining", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(18.0f, 3.0f);
        r12.horizontalLineTo(6.0f);
        r12.curveTo(3.79f, 3.0f, 2.0f, 4.79f, 2.0f, 7.0f);
        r12.curveToRelative(0.0f, 1.48f, 0.81f, 2.75f, 2.0f, 3.45f);
        r12.verticalLineTo(19.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(12.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineToRelative(-8.55f);
        r12.curveToRelative(1.19f, -0.69f, 2.0f, -1.97f, 2.0f, -3.45f);
        r12.curveTo(22.0f, 4.79f, 20.21f, 3.0f, 18.0f, 3.0f);
        r12.close();
        r12.moveTo(19.0f, 8.72f);
        r12.lineTo(18.0f, 9.3f);
        r12.verticalLineTo(19.0f);
        r12.horizontalLineTo(6.0f);
        r12.verticalLineTo(9.31f);
        r12.lineTo(5.01f, 8.73f);
        r12.curveTo(4.38f, 8.35f, 4.0f, 7.71f, 4.0f, 7.0f);
        r12.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        r12.horizontalLineToRelative(12.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        r12.curveTo(20.0f, 7.71f, 19.62f, 8.36f, 19.0f, 8.72f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(12.71f, 9.29f);
        r15.curveTo(12.51f, 9.1f, 12.26f, 9.0f, 12.0f, 9.0f);
        r15.reflectiveCurveToRelative(-0.51f, 0.1f, -0.71f, 0.29f);
        r15.lineToRelative(-3.0f, 3.0f);
        r15.curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        r15.lineToRelative(3.0f, 3.0f);
        r15.curveTo(11.49f, 16.9f, 11.74f, 17.0f, 12.0f, 17.0f);
        r15.reflectiveCurveToRelative(0.51f, -0.1f, 0.71f, -0.29f);
        r15.lineToRelative(3.0f, -3.0f);
        r15.curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        r15.lineTo(12.71f, 9.29f);
        r15.close();
        r15.moveTo(12.0f, 14.58f);
        r15.lineTo(10.41f, 13.0f);
        r15.lineTo(12.0f, 11.41f);
        r15.lineTo(13.59f, 13.0f);
        r15.lineTo(12.0f, 14.58f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _breakfastDining = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
