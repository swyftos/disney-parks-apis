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

/* JADX INFO: compiled from: AddShoppingCart.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_addShoppingCart", "Landroidx/compose/ui/graphics/vector/ImageVector;", "AddShoppingCart", "Landroidx/compose/material/icons/Icons$Filled;", "getAddShoppingCart", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AddShoppingCartKt {
    private static ImageVector _addShoppingCart;

    static {
    }

    public static final ImageVector getAddShoppingCart(Icons.Filled r19) {
        ImageVector r0 = _addShoppingCart;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.AddShoppingCart", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(11.0f, 9.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.lineTo(13.0f, 6.0f);
        r12.horizontalLineToRelative(3.0f);
        r12.lineTo(16.0f, 4.0f);
        r12.horizontalLineToRelative(-3.0f);
        r12.lineTo(13.0f, 1.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(3.0f);
        r12.lineTo(8.0f, 4.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(3.0f);
        r12.verticalLineToRelative(3.0f);
        r12.close();
        r12.moveTo(7.0f, 18.0f);
        r12.curveToRelative(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        r12.reflectiveCurveTo(5.9f, 22.0f, 7.0f, 22.0f);
        r12.reflectiveCurveToRelative(2.0f, -0.9f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-0.9f, -2.0f, -2.0f, -2.0f);
        r12.close();
        r12.moveTo(17.0f, 18.0f);
        r12.curveToRelative(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        r12.reflectiveCurveToRelative(0.89f, 2.0f, 1.99f, 2.0f);
        r12.reflectiveCurveToRelative(2.0f, -0.9f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-0.9f, -2.0f, -2.0f, -2.0f);
        r12.close();
        r12.moveTo(7.17f, 14.75f);
        r12.lineToRelative(0.03f, -0.12f);
        r12.lineToRelative(0.9f, -1.63f);
        r12.horizontalLineToRelative(7.45f);
        r12.curveToRelative(0.75f, 0.0f, 1.41f, -0.41f, 1.75f, -1.03f);
        r12.lineToRelative(3.86f, -7.01f);
        r12.lineTo(19.42f, 4.0f);
        r12.horizontalLineToRelative(-0.01f);
        r12.lineToRelative(-1.1f, 2.0f);
        r12.lineToRelative(-2.76f, 5.0f);
        r12.lineTo(8.53f, 11.0f);
        r12.lineToRelative(-0.13f, -0.27f);
        r12.lineTo(6.16f, 6.0f);
        r12.lineToRelative(-0.95f, -2.0f);
        r12.lineToRelative(-0.94f, -2.0f);
        r12.lineTo(1.0f, 2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.lineToRelative(3.6f, 7.59f);
        r12.lineToRelative(-1.35f, 2.45f);
        r12.curveToRelative(-0.16f, 0.28f, -0.25f, 0.61f, -0.25f, 0.96f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(12.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.lineTo(7.42f, 15.0f);
        r12.curveToRelative(-0.13f, 0.0f, -0.25f, -0.11f, -0.25f, -0.25f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _addShoppingCart = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
