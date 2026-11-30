package androidx.compose.material.icons.sharp;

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

/* JADX INFO: compiled from: Loyalty.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_loyalty", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Loyalty", "Landroidx/compose/material/icons/Icons$Sharp;", "getLoyalty", "(Landroidx/compose/material/icons/Icons$Sharp;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LoyaltyKt {
    private static ImageVector _loyalty;

    static {
    }

    public static final ImageVector getLoyalty(Icons.Sharp r19) {
        ImageVector r0 = _loyalty;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Sharp.Loyalty", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(11.83f, 2.0f);
        r12.horizontalLineTo(2.0f);
        r12.verticalLineToRelative(9.83f);
        r12.lineToRelative(10.99f, 11.0f);
        r12.reflectiveCurveToRelative(1.05f, -1.05f, 1.41f, -1.42f);
        r12.lineTo(22.82f, 13.0f);
        r12.lineTo(11.83f, 2.0f);
        r12.close();
        r12.moveTo(5.5f, 7.0f);
        r12.curveTo(4.67f, 7.0f, 4.0f, 6.33f, 4.0f, 5.5f);
        r12.reflectiveCurveTo(4.67f, 4.0f, 5.5f, 4.0f);
        r12.reflectiveCurveTo(7.0f, 4.67f, 7.0f, 5.5f);
        r12.reflectiveCurveTo(6.33f, 7.0f, 5.5f, 7.0f);
        r12.close();
        r12.moveTo(13.0f, 19.54f);
        r12.lineToRelative(-4.27f, -4.27f);
        r12.curveTo(8.28f, 14.81f, 8.0f, 14.19f, 8.0f, 13.5f);
        r12.curveToRelative(0.0f, -1.38f, 1.12f, -2.5f, 2.5f, -2.5f);
        r12.curveToRelative(0.69f, 0.0f, 1.32f, 0.28f, 1.77f, 0.74f);
        r12.lineToRelative(0.73f, 0.72f);
        r12.lineToRelative(0.73f, -0.73f);
        r12.curveToRelative(0.45f, -0.45f, 1.08f, -0.73f, 1.77f, -0.73f);
        r12.curveToRelative(1.38f, 0.0f, 2.5f, 1.12f, 2.5f, 2.5f);
        r12.curveToRelative(0.0f, 0.69f, -0.28f, 1.32f, -0.73f, 1.77f);
        r12.lineTo(13.0f, 19.54f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _loyalty = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
