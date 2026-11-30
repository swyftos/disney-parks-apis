package androidx.compose.material.icons.filled;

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

/* JADX INFO: compiled from: HdrEnhancedSelect.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_hdrEnhancedSelect", "Landroidx/compose/ui/graphics/vector/ImageVector;", "HdrEnhancedSelect", "Landroidx/compose/material/icons/Icons$Filled;", "getHdrEnhancedSelect", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class HdrEnhancedSelectKt {
    private static ImageVector _hdrEnhancedSelect;

    static {
    }

    public static final ImageVector getHdrEnhancedSelect(Icons.Filled r19) {
        ImageVector r0 = _hdrEnhancedSelect;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.HdrEnhancedSelect", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 2.0f);
        r12.curveToRelative(3.31f, 0.0f, 6.0f, 2.69f, 6.0f, 6.0f);
        r12.reflectiveCurveToRelative(-2.69f, 6.0f, -6.0f, 6.0f);
        r12.reflectiveCurveToRelative(-6.0f, -2.69f, -6.0f, -6.0f);
        r12.reflectiveCurveToRelative(2.69f, -6.0f, 6.0f, -6.0f);
        r12.close();
        r12.moveTo(12.0f, 4.0f);
        r12.curveTo(9.79f, 4.0f, 8.0f, 5.79f, 8.0f, 8.0f);
        r12.reflectiveCurveToRelative(1.79f, 4.0f, 4.0f, 4.0f);
        r12.reflectiveCurveToRelative(4.0f, -1.79f, 4.0f, -4.0f);
        r12.reflectiveCurveToRelative(-1.79f, -4.0f, -4.0f, -4.0f);
        r12.close();
        r12.moveTo(13.0f, 11.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.lineTo(11.0f, 9.0f);
        r12.lineTo(9.0f, 9.0f);
        r12.lineTo(9.0f, 7.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.lineTo(11.0f, 5.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.close();
        r12.moveTo(24.0f, 20.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(-1.5f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(-1.5f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.lineTo(22.0f, 16.5f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.lineTo(24.0f, 20.0f);
        r12.close();
        r12.moveTo(18.0f, 18.5f);
        r12.curveToRelative(0.0f, 0.6f, -0.4f, 1.1f, -0.9f, 1.4f);
        r12.lineTo(18.0f, 22.0f);
        r12.horizontalLineToRelative(-1.5f);
        r12.lineToRelative(-0.9f, -2.0f);
        r12.horizontalLineToRelative(-1.1f);
        r12.verticalLineToRelative(2.0f);
        r12.lineTo(13.0f, 22.0f);
        r12.verticalLineToRelative(-6.0f);
        r12.horizontalLineToRelative(3.5f);
        r12.curveToRelative(0.8f, 0.0f, 1.5f, 0.7f, 1.5f, 1.5f);
        r12.verticalLineToRelative(1.0f);
        r12.close();
        r12.moveTo(16.5f, 18.5f);
        r12.verticalLineToRelative(-1.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.close();
        r12.moveTo(3.5f, 18.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.lineTo(5.0f, 16.0f);
        r12.verticalLineToRelative(6.0f);
        r12.lineTo(3.5f, 22.0f);
        r12.verticalLineToRelative(-2.5f);
        r12.horizontalLineToRelative(-2.0f);
        r12.lineTo(1.5f, 22.0f);
        r12.lineTo(0.0f, 22.0f);
        r12.verticalLineToRelative(-6.0f);
        r12.horizontalLineToRelative(1.5f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.close();
        r12.moveTo(10.0f, 16.0f);
        r12.curveToRelative(0.8f, 0.0f, 1.5f, 0.7f, 1.5f, 1.5f);
        r12.verticalLineToRelative(3.0f);
        r12.curveToRelative(0.0f, 0.8f, -0.7f, 1.5f, -1.5f, 1.5f);
        r12.lineTo(6.5f, 22.0f);
        r12.verticalLineToRelative(-6.0f);
        r12.lineTo(10.0f, 16.0f);
        r12.close();
        r12.moveTo(10.0f, 20.5f);
        r12.verticalLineToRelative(-3.0f);
        r12.lineTo(8.0f, 17.5f);
        r12.verticalLineToRelative(3.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _hdrEnhancedSelect = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
