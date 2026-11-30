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

/* JADX INFO: compiled from: Toll.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_toll", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Toll", "Landroidx/compose/material/icons/Icons$Rounded;", "getToll", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TollKt {
    private static ImageVector _toll;

    static {
    }

    public static final ImageVector getToll(Icons.Rounded r19) {
        ImageVector r0 = _toll;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Toll", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(15.0f, 4.0f);
        r12.curveToRelative(-4.42f, 0.0f, -8.0f, 3.58f, -8.0f, 8.0f);
        r12.reflectiveCurveToRelative(3.58f, 8.0f, 8.0f, 8.0f);
        r12.reflectiveCurveToRelative(8.0f, -3.58f, 8.0f, -8.0f);
        r12.reflectiveCurveToRelative(-3.58f, -8.0f, -8.0f, -8.0f);
        r12.close();
        r12.moveTo(15.0f, 18.0f);
        r12.curveToRelative(-3.31f, 0.0f, -6.0f, -2.69f, -6.0f, -6.0f);
        r12.reflectiveCurveToRelative(2.69f, -6.0f, 6.0f, -6.0f);
        r12.reflectiveCurveToRelative(6.0f, 2.69f, 6.0f, 6.0f);
        r12.reflectiveCurveToRelative(-2.69f, 6.0f, -6.0f, 6.0f);
        r12.close();
        r12.moveTo(3.0f, 12.0f);
        r12.curveToRelative(0.0f, -2.39f, 1.4f, -4.46f, 3.43f, -5.42f);
        r12.curveToRelative(0.34f, -0.16f, 0.57f, -0.47f, 0.57f, -0.84f);
        r12.verticalLineToRelative(-0.19f);
        r12.curveToRelative(0.0f, -0.68f, -0.71f, -1.11f, -1.32f, -0.82f);
        r12.curveTo(2.92f, 5.99f, 1.0f, 8.77f, 1.0f, 12.0f);
        r12.reflectiveCurveToRelative(1.92f, 6.01f, 4.68f, 7.27f);
        r12.curveToRelative(0.61f, 0.28f, 1.32f, -0.14f, 1.32f, -0.82f);
        r12.verticalLineToRelative(-0.18f);
        r12.curveToRelative(0.0f, -0.37f, -0.23f, -0.69f, -0.57f, -0.85f);
        r12.curveTo(4.4f, 16.46f, 3.0f, 14.39f, 3.0f, 12.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _toll = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
