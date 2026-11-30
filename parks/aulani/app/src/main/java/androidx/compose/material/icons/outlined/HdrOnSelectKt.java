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

/* JADX INFO: compiled from: HdrOnSelect.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_hdrOnSelect", "Landroidx/compose/ui/graphics/vector/ImageVector;", "HdrOnSelect", "Landroidx/compose/material/icons/Icons$Outlined;", "getHdrOnSelect", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class HdrOnSelectKt {
    private static ImageVector _hdrOnSelect;

    static {
    }

    public static final ImageVector getHdrOnSelect(Icons.Outlined r19) {
        ImageVector r0 = _hdrOnSelect;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.HdrOnSelect", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(18.0f, 18.5f);
        r12.verticalLineToRelative(-1.0f);
        r12.curveToRelative(0.0f, -0.8f, -0.7f, -1.5f, -1.5f, -1.5f);
        r12.horizontalLineTo(13.0f);
        r12.verticalLineToRelative(6.0f);
        r12.horizontalLineToRelative(1.5f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(1.1f);
        r12.lineToRelative(0.9f, 2.0f);
        r12.horizontalLineTo(18.0f);
        r12.lineToRelative(-0.9f, -2.1f);
        r12.curveTo(17.6f, 19.6f, 18.0f, 19.1f, 18.0f, 18.5f);
        r12.close();
        r12.moveTo(16.5f, 18.5f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(18.5f);
        r12.close();
        r12.moveTo(3.5f, 18.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineTo(0.0f);
        r12.verticalLineToRelative(6.0f);
        r12.horizontalLineToRelative(1.5f);
        r12.verticalLineToRelative(-2.5f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(22.0f);
        r12.horizontalLineTo(5.0f);
        r12.verticalLineToRelative(-6.0f);
        r12.horizontalLineTo(3.5f);
        r12.verticalLineTo(18.0f);
        r12.close();
        r12.moveTo(10.0f, 16.0f);
        r12.horizontalLineTo(6.5f);
        r12.verticalLineToRelative(6.0f);
        r12.horizontalLineTo(10.0f);
        r12.curveToRelative(0.8f, 0.0f, 1.5f, -0.7f, 1.5f, -1.5f);
        r12.verticalLineToRelative(-3.0f);
        r12.curveTo(11.5f, 16.7f, 10.8f, 16.0f, 10.0f, 16.0f);
        r12.close();
        r12.moveTo(10.0f, 20.5f);
        r12.horizontalLineTo(8.0f);
        r12.verticalLineToRelative(-3.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(20.5f);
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
        r12.horizontalLineTo(22.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(20.0f);
        r12.close();
        r12.moveTo(12.0f, 4.0f);
        r12.curveToRelative(2.21f, 0.0f, 4.0f, 1.79f, 4.0f, 4.0f);
        r12.reflectiveCurveToRelative(-1.79f, 4.0f, -4.0f, 4.0f);
        r12.reflectiveCurveToRelative(-4.0f, -1.79f, -4.0f, -4.0f);
        r12.reflectiveCurveTo(9.79f, 4.0f, 12.0f, 4.0f);
        r12.moveTo(12.0f, 2.0f);
        r12.curveTo(8.69f, 2.0f, 6.0f, 4.69f, 6.0f, 8.0f);
        r12.reflectiveCurveToRelative(2.69f, 6.0f, 6.0f, 6.0f);
        r12.reflectiveCurveToRelative(6.0f, -2.69f, 6.0f, -6.0f);
        r12.reflectiveCurveTo(15.31f, 2.0f, 12.0f, 2.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _hdrOnSelect = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
