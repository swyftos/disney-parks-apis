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

/* JADX INFO: compiled from: Percent.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_percent", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Percent", "Landroidx/compose/material/icons/Icons$Rounded;", "getPercent", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PercentKt {
    private static ImageVector _percent;

    static {
    }

    public static final ImageVector getPercent(Icons.Rounded r19) {
        ImageVector r0 = _percent;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Percent", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(7.5f, 4.0f);
        r12.curveTo(5.57f, 4.0f, 4.0f, 5.57f, 4.0f, 7.5f);
        r12.reflectiveCurveTo(5.57f, 11.0f, 7.5f, 11.0f);
        r12.reflectiveCurveTo(11.0f, 9.43f, 11.0f, 7.5f);
        r12.reflectiveCurveTo(9.43f, 4.0f, 7.5f, 4.0f);
        r12.close();
        r12.moveTo(7.5f, 9.0f);
        r12.curveTo(6.67f, 9.0f, 6.0f, 8.33f, 6.0f, 7.5f);
        r12.reflectiveCurveTo(6.67f, 6.0f, 7.5f, 6.0f);
        r12.reflectiveCurveTo(9.0f, 6.67f, 9.0f, 7.5f);
        r12.reflectiveCurveTo(8.33f, 9.0f, 7.5f, 9.0f);
        r12.close();
        r12.moveTo(16.5f, 13.0f);
        r12.curveToRelative(-1.93f, 0.0f, -3.5f, 1.57f, -3.5f, 3.5f);
        r12.reflectiveCurveToRelative(1.57f, 3.5f, 3.5f, 3.5f);
        r12.reflectiveCurveToRelative(3.5f, -1.57f, 3.5f, -3.5f);
        r12.reflectiveCurveTo(18.43f, 13.0f, 16.5f, 13.0f);
        r12.close();
        r12.moveTo(16.5f, 18.0f);
        r12.curveToRelative(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        r12.reflectiveCurveToRelative(0.67f, -1.5f, 1.5f, -1.5f);
        r12.reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f);
        r12.reflectiveCurveTo(17.33f, 18.0f, 16.5f, 18.0f);
        r12.close();
        r12.moveTo(19.29f, 4.71f);
        r12.curveToRelative(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        r12.lineTo(6.12f, 19.29f);
        r12.curveToRelative(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        r12.reflectiveCurveToRelative(-0.39f, -1.02f, 0.0f, -1.41f);
        r12.lineTo(17.88f, 4.71f);
        r12.curveTo(18.27f, 4.32f, 18.9f, 4.32f, 19.29f, 4.71f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _percent = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
