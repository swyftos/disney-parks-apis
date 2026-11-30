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

/* JADX INFO: compiled from: ReportOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_reportOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ReportOff", "Landroidx/compose/material/icons/Icons$Filled;", "getReportOff", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ReportOffKt {
    private static ImageVector _reportOff;

    static {
    }

    public static final ImageVector getReportOff(Icons.Filled r19) {
        ImageVector r0 = _reportOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.ReportOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(11.0f, 7.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.92f);
        r12.lineToRelative(6.91f, 6.91f);
        r12.lineToRelative(1.09f, -1.1f);
        r12.lineTo(21.0f, 8.27f);
        r12.lineTo(15.73f, 3.0f);
        r12.lineTo(8.27f, 3.0f);
        r12.lineTo(7.18f, 4.1f);
        r12.lineTo(11.0f, 7.92f);
        r12.close();
        r12.moveTo(22.27f, 21.73f);
        r12.lineToRelative(-20.0f, -20.01f);
        r12.lineTo(1.0f, 2.99f);
        r12.lineToRelative(3.64f, 3.64f);
        r12.lineTo(3.0f, 8.27f);
        r12.verticalLineToRelative(7.46f);
        r12.lineTo(8.27f, 21.0f);
        r12.horizontalLineToRelative(7.46f);
        r12.lineToRelative(1.64f, -1.63f);
        r12.lineTo(21.0f, 23.0f);
        r12.lineToRelative(1.27f, -1.27f);
        r12.close();
        r12.moveTo(12.0f, 17.3f);
        r12.curveToRelative(-0.72f, 0.0f, -1.3f, -0.58f, -1.3f, -1.3f);
        r12.reflectiveCurveToRelative(0.58f, -1.3f, 1.3f, -1.3f);
        r12.reflectiveCurveToRelative(1.3f, 0.58f, 1.3f, 1.3f);
        r12.reflectiveCurveToRelative(-0.58f, 1.3f, -1.3f, 1.3f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _reportOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
