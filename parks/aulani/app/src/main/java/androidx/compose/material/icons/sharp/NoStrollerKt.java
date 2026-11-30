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

/* JADX INFO: compiled from: NoStroller.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_noStroller", "Landroidx/compose/ui/graphics/vector/ImageVector;", "NoStroller", "Landroidx/compose/material/icons/Icons$Sharp;", "getNoStroller", "(Landroidx/compose/material/icons/Icons$Sharp;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class NoStrollerKt {
    private static ImageVector _noStroller;

    static {
    }

    public static final ImageVector getNoStroller(Icons.Sharp r19) {
        ImageVector r0 = _noStroller;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Sharp.NoStroller", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(10.91f, 8.08f);
        r12.lineTo(6.53f, 3.7f);
        r12.curveTo(7.6f, 3.25f, 8.77f, 3.0f, 10.0f, 3.0f);
        r12.curveToRelative(1.56f, 0.0f, 3.03f, 0.4f, 4.3f, 1.1f);
        r12.lineTo(10.91f, 8.08f);
        r12.close();
        r12.moveTo(21.19f, 21.19f);
        r12.lineToRelative(-4.78f, -4.78f);
        r12.lineToRelative(-5.75f, -5.75f);
        r12.lineTo(2.81f, 2.81f);
        r12.lineTo(1.39f, 4.22f);
        r12.lineToRelative(7.97f, 7.97f);
        r12.lineTo(5.27f, 17.0f);
        r12.horizontalLineToRelative(8.9f);
        r12.lineToRelative(1.13f, 1.13f);
        r12.curveToRelative(-0.88f, 0.33f, -1.47f, 1.25f, -1.26f, 2.28f);
        r12.curveToRelative(0.15f, 0.76f, 0.78f, 1.39f, 1.54f, 1.54f);
        r12.curveToRelative(1.03f, 0.21f, 1.95f, -0.38f, 2.28f, -1.26f);
        r12.lineToRelative(1.91f, 1.91f);
        r12.lineTo(21.19f, 21.19f);
        r12.close();
        r12.moveTo(6.0f, 18.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        r12.reflectiveCurveToRelative(0.9f, 2.0f, 2.0f, 2.0f);
        r12.reflectiveCurveToRelative(2.0f, -0.9f, 2.0f, -2.0f);
        r12.reflectiveCurveTo(7.1f, 18.0f, 6.0f, 18.0f);
        r12.close();
        r12.moveTo(17.0f, 6.27f);
        r12.curveTo(17.58f, 5.59f, 17.97f, 5.0f, 18.65f, 5.0f);
        r12.curveTo(19.42f, 5.0f, 20.0f, 5.66f, 20.0f, 6.48f);
        r12.verticalLineTo(7.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(6.48f);
        r12.curveTo(22.0f, 4.56f, 20.52f, 3.0f, 18.65f, 3.0f);
        r12.curveToRelative(-1.66f, 0.0f, -2.54f, 1.27f, -3.18f, 2.03f);
        r12.lineToRelative(-3.5f, 4.11f);
        r12.lineTo(17.0f, 14.17f);
        r12.verticalLineTo(6.27f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _noStroller = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
