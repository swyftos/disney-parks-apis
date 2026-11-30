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

/* JADX INFO: compiled from: Icecream.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_icecream", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Icecream", "Landroidx/compose/material/icons/Icons$Outlined;", "getIcecream", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class IcecreamKt {
    private static ImageVector _icecream;

    static {
    }

    public static final ImageVector getIcecream(Icons.Outlined r19) {
        ImageVector r0 = _icecream;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Icecream", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(18.38f, 6.24f);
        r12.curveTo(17.79f, 3.24f, 15.14f, 1.0f, 12.0f, 1.0f);
        r12.reflectiveCurveTo(6.21f, 3.24f, 5.62f, 6.24f);
        r12.curveTo(4.08f, 6.81f, 3.0f, 8.29f, 3.0f, 10.0f);
        r12.curveToRelative(0.0f, 2.21f, 1.79f, 4.0f, 4.0f, 4.0f);
        r12.curveToRelative(0.12f, 0.0f, 0.23f, -0.02f, 0.34f, -0.02f);
        r12.lineTo(12.07f, 23.0f);
        r12.lineToRelative(4.61f, -9.03f);
        r12.curveTo(16.79f, 13.98f, 16.89f, 14.0f, 17.0f, 14.0f);
        r12.curveToRelative(2.21f, 0.0f, 4.0f, -1.79f, 4.0f, -4.0f);
        r12.curveTo(21.0f, 8.29f, 19.92f, 6.81f, 18.38f, 6.24f);
        r12.close();
        r12.moveTo(12.05f, 18.63f);
        r12.lineToRelative(-2.73f, -5.21f);
        r12.curveTo(10.15f, 13.79f, 11.06f, 14.0f, 12.0f, 14.0f);
        r12.curveToRelative(0.95f, 0.0f, 1.88f, -0.21f, 2.72f, -0.6f);
        r12.lineTo(12.05f, 18.63f);
        r12.close();
        r12.moveTo(17.0f, 12.0f);
        r12.curveToRelative(-0.52f, 0.0f, -1.01f, -0.2f, -1.39f, -0.56f);
        r12.lineToRelative(-0.56f, -0.54f);
        r12.lineToRelative(-0.66f, 0.42f);
        r12.curveTo(13.68f, 11.76f, 12.86f, 12.0f, 12.0f, 12.0f);
        r12.reflectiveCurveToRelative(-1.68f, -0.24f, -2.39f, -0.69f);
        r12.lineTo(8.95f, 10.9f);
        r12.lineToRelative(-0.56f, 0.54f);
        r12.curveTo(8.01f, 11.79f, 7.52f, 12.0f, 7.0f, 12.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, -0.89f, -2.0f, -2.0f);
        r12.curveToRelative(0.0f, -0.98f, 0.72f, -1.82f, 1.68f, -1.97f);
        r12.lineTo(7.45f, 7.9f);
        r12.lineToRelative(0.06f, -0.78f);
        r12.curveTo(7.71f, 4.8f, 9.66f, 3.0f, 12.0f, 3.0f);
        r12.reflectiveCurveToRelative(4.29f, 1.8f, 4.48f, 4.12f);
        r12.lineToRelative(0.06f, 0.78f);
        r12.lineToRelative(0.77f, 0.12f);
        r12.curveTo(18.28f, 8.18f, 19.0f, 9.01f, 19.0f, 10.0f);
        r12.curveTo(19.0f, 11.1f, 18.1f, 12.0f, 17.0f, 12.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _icecream = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
