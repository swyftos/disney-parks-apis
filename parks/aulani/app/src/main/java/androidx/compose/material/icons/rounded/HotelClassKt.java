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

/* JADX INFO: compiled from: HotelClass.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_hotelClass", "Landroidx/compose/ui/graphics/vector/ImageVector;", "HotelClass", "Landroidx/compose/material/icons/Icons$Rounded;", "getHotelClass", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class HotelClassKt {
    private static ImageVector _hotelClass;

    static {
    }

    public static final ImageVector getHotelClass(Icons.Rounded r19) {
        ImageVector r0 = _hotelClass;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.HotelClass", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(8.58f, 10.0f);
        r12.horizontalLineTo(2.56f);
        r12.curveToRelative(-0.49f, 0.0f, -0.69f, 0.62f, -0.29f, 0.91f);
        r12.lineToRelative(4.91f, 3.51f);
        r12.lineToRelative(-1.89f, 6.1f);
        r12.curveToRelative(-0.14f, 0.46f, 0.39f, 0.84f, 0.78f, 0.55f);
        r12.lineTo(11.0f, 17.31f);
        r12.lineToRelative(4.93f, 3.75f);
        r12.curveToRelative(0.39f, 0.29f, 0.92f, -0.08f, 0.78f, -0.55f);
        r12.lineToRelative(-1.89f, -6.1f);
        r12.lineToRelative(4.91f, -3.51f);
        r12.curveToRelative(0.4f, -0.28f, 0.2f, -0.91f, -0.29f, -0.91f);
        r12.horizontalLineToRelative(-6.02f);
        r12.lineToRelative(-1.95f, -6.42f);
        r12.curveToRelative(-0.14f, -0.47f, -0.81f, -0.47f, -0.96f, 0.0f);
        r12.lineTo(8.58f, 10.0f);
        r12.close();
        r12.moveTo(20.9f, 20.51f);
        r12.lineToRelative(-1.4f, -4.52f);
        r12.lineToRelative(2.91f, -2.08f);
        r12.curveToRelative(0.4f, -0.28f, 0.2f, -0.91f, -0.29f, -0.91f);
        r12.horizontalLineToRelative(-1.88f);
        r12.lineToRelative(-3.08f, 2.2f);
        r12.lineToRelative(1.46f, 4.72f);
        r12.lineToRelative(1.5f, 1.14f);
        r12.curveTo(20.51f, 21.35f, 21.04f, 20.97f, 20.9f, 20.51f);
        r12.close();
        r12.moveTo(17.0f, 8.0f);
        r12.lineToRelative(-1.34f, -4.42f);
        r12.curveToRelative(-0.14f, -0.47f, -0.81f, -0.47f, -0.96f, 0.0f);
        r12.lineToRelative(-0.57f, 1.87f);
        r12.lineTo(14.91f, 8.0f);
        r12.horizontalLineTo(17.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _hotelClass = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
