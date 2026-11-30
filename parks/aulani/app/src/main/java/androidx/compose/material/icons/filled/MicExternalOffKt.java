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

/* JADX INFO: compiled from: MicExternalOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_micExternalOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "MicExternalOff", "Landroidx/compose/material/icons/Icons$Filled;", "getMicExternalOff", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MicExternalOffKt {
    private static ImageVector _micExternalOff;

    static {
    }

    public static final ImageVector getMicExternalOff(Icons.Filled r19) {
        ImageVector r0 = _micExternalOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.MicExternalOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.19f, 21.19f);
        r12.lineTo(2.81f, 2.81f);
        r12.lineTo(1.39f, 4.22f);
        r12.lineTo(5.17f, 8.0f);
        r12.lineTo(4.0f, 8.0f);
        r12.lineToRelative(1.0f, 10.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.curveToRelative(0.0f, 2.21f, 1.79f, 4.0f, 4.0f, 4.0f);
        r12.reflectiveCurveToRelative(4.0f, -1.79f, 4.0f, -4.0f);
        r12.verticalLineToRelative(-1.17f);
        r12.lineToRelative(5.78f, 5.78f);
        r12.lineToRelative(1.41f, -1.42f);
        r12.close();
        r12.moveTo(12.0f, 18.0f);
        r12.curveToRelative(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        r12.reflectiveCurveToRelative(-2.0f, -0.9f, -2.0f, -2.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.lineToRelative(0.56f, -5.61f);
        r12.lineTo(12.0f, 14.83f);
        r12.lineTo(12.0f, 18.0f);
        r12.close();
        r12.moveTo(14.0f, 6.0f);
        r12.verticalLineToRelative(5.17f);
        r12.lineToRelative(-2.0f, -2.0f);
        r12.lineTo(12.0f, 6.0f);
        r12.curveToRelative(0.0f, -2.21f, 1.79f, -4.0f, 4.0f, -4.0f);
        r12.reflectiveCurveToRelative(4.0f, 1.79f, 4.0f, 4.0f);
        r12.verticalLineToRelative(11.17f);
        r12.lineToRelative(-2.0f, -2.0f);
        r12.lineTo(18.0f, 6.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-2.0f, 0.9f, -2.0f, 2.0f);
        r12.close();
        r12.moveTo(10.0f, 5.0f);
        r12.curveToRelative(0.0f, 0.62f, -0.2f, 1.18f, -0.52f, 1.66f);
        r12.lineTo(5.33f, 2.51f);
        r12.curveTo(5.81f, 2.19f, 6.38f, 2.0f, 7.0f, 2.0f);
        r12.curveToRelative(1.66f, 0.0f, 3.0f, 1.34f, 3.0f, 3.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _micExternalOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
