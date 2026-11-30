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

/* JADX INFO: compiled from: Stroller.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_stroller", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Stroller", "Landroidx/compose/material/icons/Icons$Rounded;", "getStroller", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class StrollerKt {
    private static ImageVector _stroller;

    static {
    }

    public static final ImageVector getStroller(Icons.Rounded r19) {
        ImageVector r0 = _stroller;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Stroller", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(18.0f, 20.0f);
        r12.curveToRelative(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        r12.reflectiveCurveToRelative(-2.0f, -0.9f, -2.0f, -2.0f);
        r12.reflectiveCurveToRelative(0.9f, -2.0f, 2.0f, -2.0f);
        r12.reflectiveCurveTo(18.0f, 18.9f, 18.0f, 20.0f);
        r12.close();
        r12.moveTo(6.0f, 18.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        r12.reflectiveCurveToRelative(0.9f, 2.0f, 2.0f, 2.0f);
        r12.reflectiveCurveToRelative(2.0f, -0.9f, 2.0f, -2.0f);
        r12.reflectiveCurveTo(7.1f, 18.0f, 6.0f, 18.0f);
        r12.close();
        r12.moveTo(14.3f, 4.1f);
        r12.curveTo(13.03f, 3.4f, 11.56f, 3.0f, 10.0f, 3.0f);
        r12.curveTo(8.49f, 3.0f, 7.07f, 3.38f, 5.83f, 4.03f);
        r12.curveTo(5.24f, 4.34f, 5.15f, 5.15f, 5.61f, 5.61f);
        r12.lineToRelative(3.99f, 3.99f);
        r12.lineTo(14.3f, 4.1f);
        r12.close();
        r12.moveTo(21.94f, 5.83f);
        r12.curveTo(21.65f, 4.22f, 20.3f, 3.0f, 18.65f, 3.0f);
        r12.curveToRelative(-1.66f, 0.0f, -2.54f, 1.27f, -3.18f, 2.03f);
        r12.lineTo(6.71f, 15.31f);
        r12.curveToRelative(-0.55f, 0.65f, -0.09f, 1.65f, 0.76f, 1.65f);
        r12.horizontalLineTo(15.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineTo(6.27f);
        r12.curveTo(17.58f, 5.59f, 17.97f, 5.0f, 18.65f, 5.0f);
        r12.curveToRelative(0.68f, 0.0f, 1.22f, 0.52f, 1.33f, 1.21f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveTo(20.08f, 6.66f, 20.48f, 7.0f, 20.96f, 7.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.curveTo(21.96f, 5.94f, 21.95f, 5.89f, 21.94f, 5.83f);
        r12.lineTo(21.94f, 5.83f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _stroller = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
