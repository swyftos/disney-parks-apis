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

/* JADX INFO: compiled from: Scale.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_scale", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Scale", "Landroidx/compose/material/icons/Icons$Outlined;", "getScale", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ScaleKt {
    private static ImageVector _scale;

    static {
    }

    public static final ImageVector getScale(Icons.Outlined r19) {
        ImageVector r0 = _scale;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Scale", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(14.0f, 11.0f);
        r12.verticalLineTo(8.0f);
        r12.curveToRelative(4.56f, -0.58f, 8.0f, -3.1f, 8.0f, -6.0f);
        r12.horizontalLineTo(2.0f);
        r12.curveToRelative(0.0f, 2.9f, 3.44f, 5.42f, 8.0f, 6.0f);
        r12.lineToRelative(0.0f, 3.0f);
        r12.curveToRelative(-3.68f, 0.73f, -8.0f, 3.61f, -8.0f, 11.0f);
        r12.horizontalLineToRelative(6.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineTo(4.13f);
        r12.curveToRelative(0.93f, -6.83f, 6.65f, -7.2f, 7.87f, -7.2f);
        r12.reflectiveCurveToRelative(6.94f, 0.37f, 7.87f, 7.2f);
        r12.horizontalLineTo(16.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(6.0f);
        r12.curveTo(22.0f, 14.61f, 17.68f, 11.73f, 14.0f, 11.0f);
        r12.close();
        r12.moveTo(18.87f, 4.0f);
        r12.curveTo(17.5f, 5.19f, 15.0f, 6.12f, 12.0f, 6.12f);
        r12.curveTo(9.0f, 6.12f, 6.5f, 5.19f, 5.13f, 4.0f);
        r12.horizontalLineTo(18.87f);
        r12.close();
        r12.moveTo(12.0f, 22.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.22f, -1.05f, 0.59f, -1.41f);
        r12.curveTo(11.39f, 17.79f, 16.0f, 16.0f, 16.0f, 16.0f);
        r12.reflectiveCurveToRelative(-1.79f, 4.61f, -2.59f, 5.41f);
        r12.curveTo(13.05f, 21.78f, 12.55f, 22.0f, 12.0f, 22.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _scale = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
