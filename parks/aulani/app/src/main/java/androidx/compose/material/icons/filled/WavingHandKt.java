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

/* JADX INFO: compiled from: WavingHand.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_wavingHand", "Landroidx/compose/ui/graphics/vector/ImageVector;", "WavingHand", "Landroidx/compose/material/icons/Icons$Filled;", "getWavingHand", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class WavingHandKt {
    private static ImageVector _wavingHand;

    static {
    }

    public static final ImageVector getWavingHand(Icons.Filled r19) {
        ImageVector r0 = _wavingHand;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.WavingHand", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(23.0f, 17.0f);
        r12.curveToRelative(0.0f, 3.31f, -2.69f, 6.0f, -6.0f, 6.0f);
        r12.verticalLineToRelative(-1.5f);
        r12.curveToRelative(2.48f, 0.0f, 4.5f, -2.02f, 4.5f, -4.5f);
        r12.horizontalLineTo(23.0f);
        r12.close();
        r12.moveTo(1.0f, 7.0f);
        r12.curveToRelative(0.0f, -3.31f, 2.69f, -6.0f, 6.0f, -6.0f);
        r12.verticalLineToRelative(1.5f);
        r12.curveTo(4.52f, 2.5f, 2.5f, 4.52f, 2.5f, 7.0f);
        r12.horizontalLineTo(1.0f);
        r12.close();
        r12.moveTo(8.01f, 4.32f);
        r12.lineToRelative(-4.6f, 4.6f);
        r12.curveToRelative(-3.22f, 3.22f, -3.22f, 8.45f, 0.0f, 11.67f);
        r12.reflectiveCurveToRelative(8.45f, 3.22f, 11.67f, 0.0f);
        r12.lineToRelative(7.07f, -7.07f);
        r12.curveToRelative(0.49f, -0.49f, 0.49f, -1.28f, 0.0f, -1.77f);
        r12.curveToRelative(-0.49f, -0.49f, -1.28f, -0.49f, -1.77f, 0.0f);
        r12.lineToRelative(-4.42f, 4.42f);
        r12.lineToRelative(-0.71f, -0.71f);
        r12.lineToRelative(6.54f, -6.54f);
        r12.curveToRelative(0.49f, -0.49f, 0.49f, -1.28f, 0.0f, -1.77f);
        r12.reflectiveCurveToRelative(-1.28f, -0.49f, -1.77f, 0.0f);
        r12.lineToRelative(-5.83f, 5.83f);
        r12.lineToRelative(-0.71f, -0.71f);
        r12.lineToRelative(6.89f, -6.89f);
        r12.curveToRelative(0.49f, -0.49f, 0.49f, -1.28f, 0.0f, -1.77f);
        r12.reflectiveCurveToRelative(-1.28f, -0.49f, -1.77f, 0.0f);
        r12.lineToRelative(-6.89f, 6.89f);
        r12.lineTo(11.02f, 9.8f);
        r12.lineToRelative(5.48f, -5.48f);
        r12.curveToRelative(0.49f, -0.49f, 0.49f, -1.28f, 0.0f, -1.77f);
        r12.reflectiveCurveToRelative(-1.28f, -0.49f, -1.77f, 0.0f);
        r12.lineToRelative(-7.62f, 7.62f);
        r12.curveToRelative(1.22f, 1.57f, 1.11f, 3.84f, -0.33f, 5.28f);
        r12.lineToRelative(-0.71f, -0.71f);
        r12.curveToRelative(1.17f, -1.17f, 1.17f, -3.07f, 0.0f, -4.24f);
        r12.lineToRelative(-0.35f, -0.35f);
        r12.lineToRelative(4.07f, -4.07f);
        r12.curveToRelative(0.49f, -0.49f, 0.49f, -1.28f, 0.0f, -1.77f);
        r12.curveTo(9.29f, 3.83f, 8.5f, 3.83f, 8.01f, 4.32f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _wavingHand = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
