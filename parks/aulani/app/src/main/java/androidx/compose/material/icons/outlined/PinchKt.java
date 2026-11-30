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

/* JADX INFO: compiled from: Pinch.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_pinch", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Pinch", "Landroidx/compose/material/icons/Icons$Outlined;", "getPinch", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PinchKt {
    private static ImageVector _pinch;

    static {
    }

    public static final ImageVector getPinch(Icons.Outlined r19) {
        ImageVector r0 = _pinch;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Pinch", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(6.0f, 2.5f);
        r12.verticalLineTo(1.0f);
        r12.horizontalLineToRelative(5.0f);
        r12.verticalLineToRelative(5.0f);
        r12.horizontalLineTo(9.5f);
        r12.verticalLineTo(3.56f);
        r12.lineTo(3.56f, 9.5f);
        r12.horizontalLineTo(6.0f);
        r12.verticalLineTo(11.0f);
        r12.horizontalLineTo(1.0f);
        r12.verticalLineTo(6.0f);
        r12.horizontalLineToRelative(1.5f);
        r12.verticalLineToRelative(2.44f);
        r12.lineTo(8.44f, 2.5f);
        r12.horizontalLineTo(6.0f);
        r12.close();
        r12.moveTo(21.89f, 13.77f);
        r12.lineToRelative(-3.8f, -1.67f);
        r12.curveTo(17.96f, 12.04f, 17.81f, 12.0f, 17.65f, 12.0f);
        r12.horizontalLineTo(17.0f);
        r12.verticalLineTo(7.5f);
        r12.curveTo(17.0f, 6.12f, 15.88f, 5.0f, 14.5f, 5.0f);
        r12.reflectiveCurveTo(12.0f, 6.12f, 12.0f, 7.5f);
        r12.verticalLineToRelative(8.15f);
        r12.lineToRelative(-1.87f, -0.4f);
        r12.curveToRelative(-0.19f, -0.03f, -1.02f, -0.15f, -1.73f, 0.56f);
        r12.lineTo(7.0f, 17.22f);
        r12.lineToRelative(5.12f, 5.19f);
        r12.curveTo(12.49f, 22.79f, 13.0f, 23.0f, 13.53f, 23.0f);
        r12.horizontalLineToRelative(6.55f);
        r12.curveToRelative(0.98f, 0.0f, 1.81f, -0.7f, 1.97f, -1.67f);
        r12.lineToRelative(0.92f, -5.44f);
        r12.curveTo(23.12f, 15.03f, 22.68f, 14.17f, 21.89f, 13.77f);
        r12.close();
        r12.moveTo(20.08f, 21.0f);
        r12.horizontalLineToRelative(-6.55f);
        r12.lineToRelative(-3.7f, -3.78f);
        r12.lineTo(14.0f, 18.11f);
        r12.verticalLineTo(7.5f);
        r12.curveTo(14.0f, 7.22f, 14.22f, 7.0f, 14.5f, 7.0f);
        r12.reflectiveCurveTo(15.0f, 7.22f, 15.0f, 7.5f);
        r12.verticalLineToRelative(6.18f);
        r12.horizontalLineToRelative(1.76f);
        r12.lineTo(21.0f, 15.56f);
        r12.lineTo(20.08f, 21.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _pinch = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
