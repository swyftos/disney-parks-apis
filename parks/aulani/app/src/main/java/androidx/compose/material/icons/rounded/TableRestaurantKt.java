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

/* JADX INFO: compiled from: TableRestaurant.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_tableRestaurant", "Landroidx/compose/ui/graphics/vector/ImageVector;", "TableRestaurant", "Landroidx/compose/material/icons/Icons$Rounded;", "getTableRestaurant", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TableRestaurantKt {
    private static ImageVector _tableRestaurant;

    static {
    }

    public static final ImageVector getTableRestaurant(Icons.Rounded r19) {
        ImageVector r0 = _tableRestaurant;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.TableRestaurant", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.96f, 9.73f);
        r12.lineToRelative(-1.43f, -5.0f);
        r12.curveTo(20.41f, 4.3f, 20.02f, 4.0f, 19.57f, 4.0f);
        r12.horizontalLineTo(4.43f);
        r12.curveTo(3.98f, 4.0f, 3.59f, 4.3f, 3.47f, 4.73f);
        r12.lineToRelative(-1.43f, 5.0f);
        r12.curveTo(1.86f, 10.36f, 2.34f, 11.0f, 3.0f, 11.0f);
        r12.horizontalLineToRelative(2.2f);
        r12.lineToRelative(-1.05f, 7.88f);
        r12.curveTo(4.07f, 19.47f, 4.53f, 20.0f, 5.13f, 20.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(0.5f, 0.0f, 0.92f, -0.37f, 0.98f, -0.86f);
        r12.lineTo(6.67f, 15.0f);
        r12.horizontalLineToRelative(10.67f);
        r12.lineToRelative(0.55f, 4.14f);
        r12.curveToRelative(0.07f, 0.49f, 0.49f, 0.86f, 0.98f, 0.86f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(0.6f, 0.0f, 1.06f, -0.53f, 0.98f, -1.12f);
        r12.lineTo(18.8f, 11.0f);
        r12.horizontalLineTo(21.0f);
        r12.curveTo(21.66f, 11.0f, 22.14f, 10.36f, 21.96f, 9.73f);
        r12.close();
        r12.moveTo(6.93f, 13.0f);
        r12.lineToRelative(0.27f, -2.0f);
        r12.horizontalLineToRelative(9.6f);
        r12.lineToRelative(0.27f, 2.0f);
        r12.horizontalLineTo(6.93f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _tableRestaurant = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
