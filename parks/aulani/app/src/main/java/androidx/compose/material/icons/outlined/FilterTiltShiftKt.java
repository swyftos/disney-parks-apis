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

/* JADX INFO: compiled from: FilterTiltShift.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_filterTiltShift", "Landroidx/compose/ui/graphics/vector/ImageVector;", "FilterTiltShift", "Landroidx/compose/material/icons/Icons$Outlined;", "getFilterTiltShift", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FilterTiltShiftKt {
    private static ImageVector _filterTiltShift;

    static {
    }

    public static final ImageVector getFilterTiltShift(Icons.Outlined r19) {
        ImageVector r0 = _filterTiltShift;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.FilterTiltShift", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(11.0f, 4.07f);
        r12.lineTo(11.0f, 2.05f);
        r12.curveToRelative(-2.01f, 0.2f, -3.84f, 1.0f, -5.32f, 2.21f);
        r12.lineTo(7.1f, 5.69f);
        r12.curveToRelative(1.11f, -0.86f, 2.44f, -1.44f, 3.9f, -1.62f);
        r12.close();
        r12.moveTo(18.32f, 4.26f);
        r12.curveTo(16.84f, 3.05f, 15.01f, 2.25f, 13.0f, 2.05f);
        r12.verticalLineToRelative(2.02f);
        r12.curveToRelative(1.46f, 0.18f, 2.79f, 0.76f, 3.9f, 1.62f);
        r12.lineToRelative(1.42f, -1.43f);
        r12.close();
        r12.moveTo(19.93f, 11.0f);
        r12.horizontalLineToRelative(2.02f);
        r12.curveToRelative(-0.2f, -2.01f, -1.0f, -3.84f, -2.21f, -5.32f);
        r12.lineTo(18.31f, 7.1f);
        r12.curveToRelative(0.86f, 1.11f, 1.44f, 2.44f, 1.62f, 3.9f);
        r12.close();
        r12.moveTo(5.69f, 7.1f);
        r12.lineTo(4.26f, 5.68f);
        r12.curveTo(3.05f, 7.16f, 2.25f, 8.99f, 2.05f, 11.0f);
        r12.horizontalLineToRelative(2.02f);
        r12.curveToRelative(0.18f, -1.46f, 0.76f, -2.79f, 1.62f, -3.9f);
        r12.close();
        r12.moveTo(4.07f, 13.0f);
        r12.lineTo(2.05f, 13.0f);
        r12.curveToRelative(0.2f, 2.01f, 1.0f, 3.84f, 2.21f, 5.32f);
        r12.lineToRelative(1.43f, -1.43f);
        r12.curveToRelative(-0.86f, -1.1f, -1.44f, -2.43f, -1.62f, -3.89f);
        r12.close();
        r12.moveTo(15.0f, 12.0f);
        r12.curveToRelative(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
        r12.reflectiveCurveToRelative(-3.0f, 1.34f, -3.0f, 3.0f);
        r12.reflectiveCurveToRelative(1.34f, 3.0f, 3.0f, 3.0f);
        r12.reflectiveCurveToRelative(3.0f, -1.34f, 3.0f, -3.0f);
        r12.close();
        r12.moveTo(18.31f, 16.9f);
        r12.lineToRelative(1.43f, 1.43f);
        r12.curveToRelative(1.21f, -1.48f, 2.01f, -3.32f, 2.21f, -5.32f);
        r12.horizontalLineToRelative(-2.02f);
        r12.curveToRelative(-0.18f, 1.45f, -0.76f, 2.78f, -1.62f, 3.89f);
        r12.close();
        r12.moveTo(13.0f, 19.93f);
        r12.verticalLineToRelative(2.02f);
        r12.curveToRelative(2.01f, -0.2f, 3.84f, -1.0f, 5.32f, -2.21f);
        r12.lineToRelative(-1.43f, -1.43f);
        r12.curveToRelative(-1.1f, 0.86f, -2.43f, 1.44f, -3.89f, 1.62f);
        r12.close();
        r12.moveTo(5.68f, 19.74f);
        r12.curveTo(7.16f, 20.95f, 9.0f, 21.75f, 11.0f, 21.95f);
        r12.verticalLineToRelative(-2.02f);
        r12.curveToRelative(-1.46f, -0.18f, -2.79f, -0.76f, -3.9f, -1.62f);
        r12.lineToRelative(-1.42f, 1.43f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _filterTiltShift = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
