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

/* JADX INFO: compiled from: NoFood.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_noFood", "Landroidx/compose/ui/graphics/vector/ImageVector;", "NoFood", "Landroidx/compose/material/icons/Icons$Outlined;", "getNoFood", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class NoFoodKt {
    private static ImageVector _noFood;

    static {
    }

    public static final ImageVector getNoFood(Icons.Outlined r19) {
        ImageVector r0 = _noFood;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.NoFood", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(1.0f, 21.0f);
        r12.horizontalLineToRelative(15.01f);
        r12.verticalLineToRelative(0.98f);
        r12.curveToRelative(0.0f, 0.56f, -0.45f, 1.01f, -1.01f, 1.01f);
        r12.horizontalLineTo(2.01f);
        r12.curveTo(1.45f, 22.99f, 1.0f, 22.54f, 1.0f, 21.98f);
        r12.verticalLineTo(21.0f);
        r12.close();
        r12.moveTo(20.49f, 23.31f);
        r12.lineTo(16.0f, 18.83f);
        r12.verticalLineTo(19.0f);
        r12.horizontalLineTo(1.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(13.17f);
        r12.lineToRelative(-2.0f, -2.0f);
        r12.horizontalLineTo(1.0f);
        r12.curveToRelative(0.0f, -3.24f, 2.46f, -5.17f, 5.38f, -5.79f);
        r12.lineToRelative(-5.7f, -5.7f);
        r12.lineTo(2.1f, 2.1f);
        r12.lineTo(13.0f, 13.0f);
        r12.lineToRelative(2.0f, 2.0f);
        r12.lineToRelative(6.9f, 6.9f);
        r12.lineTo(20.49f, 23.31f);
        r12.close();
        r12.moveTo(10.17f, 13.0f);
        r12.lineToRelative(-2.0f, -2.0f);
        r12.curveToRelative(-1.42f, 0.06f, -3.52f, 0.56f, -4.55f, 2.0f);
        r12.horizontalLineTo(10.17f);
        r12.close();
        r12.moveTo(23.0f, 5.0f);
        r12.horizontalLineToRelative(-5.0f);
        r12.verticalLineTo(1.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(4.0f);
        r12.horizontalLineToRelative(-5.0f);
        r12.lineToRelative(0.23f, 2.0f);
        r12.horizontalLineToRelative(9.56f);
        r12.lineToRelative(-1.0f, 9.97f);
        r12.lineToRelative(1.83f, 1.83f);
        r12.lineTo(23.0f, 5.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _noFood = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
