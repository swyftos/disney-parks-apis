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

/* JADX INFO: compiled from: WaterfallChart.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_waterfallChart", "Landroidx/compose/ui/graphics/vector/ImageVector;", "WaterfallChart", "Landroidx/compose/material/icons/Icons$Rounded;", "getWaterfallChart", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class WaterfallChartKt {
    private static ImageVector _waterfallChart;

    static {
    }

    public static final ImageVector getWaterfallChart(Icons.Rounded r19) {
        ImageVector r0 = _waterfallChart;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.WaterfallChart", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(19.5f, 4.0f);
        r12.lineTo(19.5f, 4.0f);
        r12.curveTo(20.33f, 4.0f, 21.0f, 4.67f, 21.0f, 5.5f);
        r12.verticalLineToRelative(13.0f);
        r12.curveToRelative(0.0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        r12.verticalLineToRelative(-13.0f);
        r12.curveTo(18.0f, 4.67f, 18.67f, 4.0f, 19.5f, 4.0f);
        r12.close();
        r12.moveTo(4.5f, 13.0f);
        r12.lineTo(4.5f, 13.0f);
        r12.curveTo(5.33f, 13.0f, 6.0f, 13.67f, 6.0f, 14.5f);
        r12.verticalLineToRelative(4.0f);
        r12.curveTo(6.0f, 19.33f, 5.33f, 20.0f, 4.5f, 20.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveTo(3.67f, 20.0f, 3.0f, 19.33f, 3.0f, 18.5f);
        r12.verticalLineToRelative(-4.0f);
        r12.curveTo(3.0f, 13.67f, 3.67f, 13.0f, 4.5f, 13.0f);
        r12.close();
        r12.moveTo(15.5f, 4.0f);
        r12.lineTo(15.5f, 4.0f);
        r12.curveTo(16.33f, 4.0f, 17.0f, 4.67f, 17.0f, 5.5f);
        r12.verticalLineToRelative(0.0f);
        r12.curveTo(17.0f, 6.33f, 16.33f, 7.0f, 15.5f, 7.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveTo(14.67f, 7.0f, 14.0f, 6.33f, 14.0f, 5.5f);
        r12.verticalLineToRelative(0.0f);
        r12.curveTo(14.0f, 4.67f, 14.67f, 4.0f, 15.5f, 4.0f);
        r12.close();
        r12.moveTo(11.5f, 5.0f);
        r12.lineTo(11.5f, 5.0f);
        r12.curveTo(12.33f, 5.0f, 13.0f, 5.67f, 13.0f, 6.5f);
        r12.verticalLineToRelative(1.0f);
        r12.curveTo(13.0f, 8.33f, 12.33f, 9.0f, 11.5f, 9.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveTo(10.67f, 9.0f, 10.0f, 8.33f, 10.0f, 7.5f);
        r12.verticalLineToRelative(-1.0f);
        r12.curveTo(10.0f, 5.67f, 10.67f, 5.0f, 11.5f, 5.0f);
        r12.close();
        r12.moveTo(8.5f, 10.0f);
        r12.lineTo(8.5f, 10.0f);
        r12.curveToRelative(0.83f, 0.0f, 1.5f, 0.67f, 1.5f, 1.5f);
        r12.verticalLineToRelative(1.0f);
        r12.curveToRelative(0.0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveTo(7.67f, 14.0f, 7.0f, 13.33f, 7.0f, 12.5f);
        r12.verticalLineToRelative(-1.0f);
        r12.curveTo(7.0f, 10.67f, 7.67f, 10.0f, 8.5f, 10.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _waterfallChart = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
