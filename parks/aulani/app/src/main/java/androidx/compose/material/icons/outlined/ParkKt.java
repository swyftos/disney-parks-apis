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

/* JADX INFO: compiled from: Park.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_park", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Park", "Landroidx/compose/material/icons/Icons$Outlined;", "getPark", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ParkKt {
    private static ImageVector _park;

    static {
    }

    public static final ImageVector getPark(Icons.Outlined r18) {
        ImageVector r0 = _park;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Park", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(17.0f, 12.0f);
        r2.horizontalLineToRelative(2.0f);
        r2.lineTo(12.0f, 2.0f);
        r2.lineTo(5.05f, 12.0f);
        r2.horizontalLineTo(7.0f);
        r2.lineToRelative(-3.9f, 6.0f);
        r2.horizontalLineToRelative(6.92f);
        r2.verticalLineToRelative(4.0f);
        r2.horizontalLineToRelative(3.95f);
        r2.verticalLineToRelative(-4.0f);
        r2.horizontalLineTo(21.0f);
        r2.lineTo(17.0f, 12.0f);
        r2.close();
        r2.moveTo(6.79f, 16.0f);
        r2.lineToRelative(3.9f, -6.0f);
        r2.horizontalLineTo(8.88f);
        r2.lineToRelative(3.13f, -4.5f);
        r2.lineToRelative(3.15f, 4.5f);
        r2.horizontalLineToRelative(-1.9f);
        r2.lineToRelative(4.0f, 6.0f);
        r2.horizontalLineTo(6.79f);
        r2.close();
        ImageVector r4 = ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _park = r4;
        Intrinsics.checkNotNull(r4);
        return r4;
    }
}
