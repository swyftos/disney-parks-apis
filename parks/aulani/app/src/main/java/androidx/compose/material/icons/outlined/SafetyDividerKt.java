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

/* JADX INFO: compiled from: SafetyDivider.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_safetyDivider", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SafetyDivider", "Landroidx/compose/material/icons/Icons$Outlined;", "getSafetyDivider", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SafetyDividerKt {
    private static ImageVector _safetyDivider;

    static {
    }

    public static final ImageVector getSafetyDivider(Icons.Outlined r19) {
        ImageVector r0 = _safetyDivider;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.SafetyDivider", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(11.0f, 5.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(14.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(5.0f);
        r12.close();
        r12.moveTo(5.0f, 12.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-2.0f, 0.9f, -2.0f, 2.0f);
        r12.curveTo(3.0f, 11.1f, 3.9f, 12.0f, 5.0f, 12.0f);
        r12.close();
        r12.moveTo(7.78f, 13.58f);
        r12.curveTo(6.93f, 13.21f, 5.99f, 13.0f, 5.0f, 13.0f);
        r12.reflectiveCurveToRelative(-1.93f, 0.21f, -2.78f, 0.58f);
        r12.curveTo(1.48f, 13.9f, 1.0f, 14.62f, 1.0f, 15.43f);
        r12.lineTo(1.0f, 16.0f);
        r12.horizontalLineToRelative(8.0f);
        r12.lineToRelative(0.0f, -0.57f);
        r12.curveTo(9.0f, 14.62f, 8.52f, 13.9f, 7.78f, 13.58f);
        r12.close();
        r12.moveTo(19.0f, 12.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-2.0f, 0.9f, -2.0f, 2.0f);
        r12.curveTo(17.0f, 11.1f, 17.9f, 12.0f, 19.0f, 12.0f);
        r12.close();
        r12.moveTo(21.78f, 13.58f);
        r12.curveTo(20.93f, 13.21f, 19.99f, 13.0f, 19.0f, 13.0f);
        r12.reflectiveCurveToRelative(-1.93f, 0.21f, -2.78f, 0.58f);
        r12.curveTo(15.48f, 13.9f, 15.0f, 14.62f, 15.0f, 15.43f);
        r12.lineTo(15.0f, 16.0f);
        r12.horizontalLineToRelative(8.0f);
        r12.lineToRelative(0.0f, -0.57f);
        r12.curveTo(23.0f, 14.62f, 22.52f, 13.9f, 21.78f, 13.58f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _safetyDivider = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
