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

/* JADX INFO: compiled from: Percent.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_percent", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Percent", "Landroidx/compose/material/icons/Icons$Filled;", "getPercent", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PercentKt {
    private static ImageVector _percent;

    static {
    }

    public static final ImageVector getPercent(Icons.Filled r19) {
        ImageVector r0 = _percent;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.Percent", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(7.5f, 11.0f);
        r12.curveTo(9.43f, 11.0f, 11.0f, 9.43f, 11.0f, 7.5f);
        r12.reflectiveCurveTo(9.43f, 4.0f, 7.5f, 4.0f);
        r12.reflectiveCurveTo(4.0f, 5.57f, 4.0f, 7.5f);
        r12.reflectiveCurveTo(5.57f, 11.0f, 7.5f, 11.0f);
        r12.close();
        r12.moveTo(7.5f, 6.0f);
        r12.curveTo(8.33f, 6.0f, 9.0f, 6.67f, 9.0f, 7.5f);
        r12.reflectiveCurveTo(8.33f, 9.0f, 7.5f, 9.0f);
        r12.reflectiveCurveTo(6.0f, 8.33f, 6.0f, 7.5f);
        r12.reflectiveCurveTo(6.67f, 6.0f, 7.5f, 6.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(4.002f, 18.583f);
        r2.lineToRelative(14.587f, -14.587f);
        r2.lineToRelative(1.414f, 1.414f);
        r2.lineToRelative(-14.587f, 14.587f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r15 = StrokeCap.Companion.getButt-KaPHkGw();
        int r16 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r17 = new PathBuilder();
        r17.moveTo(16.5f, 13.0f);
        r17.curveToRelative(-1.93f, 0.0f, -3.5f, 1.57f, -3.5f, 3.5f);
        r17.reflectiveCurveToRelative(1.57f, 3.5f, 3.5f, 3.5f);
        r17.reflectiveCurveToRelative(3.5f, -1.57f, 3.5f, -3.5f);
        r17.reflectiveCurveTo(18.43f, 13.0f, 16.5f, 13.0f);
        r17.close();
        r17.moveTo(16.5f, 18.0f);
        r17.curveToRelative(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        r17.reflectiveCurveToRelative(0.67f, -1.5f, 1.5f, -1.5f);
        r17.reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f);
        r17.reflectiveCurveTo(17.33f, 18.0f, 16.5f, 18.0f);
        r17.close();
        ImageVector r9 = ImageVector.Builder.addPath-oIyEayM$default(r1, r17.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r15, r16, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _percent = r9;
        Intrinsics.checkNotNull(r9);
        return r9;
    }
}
