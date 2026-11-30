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

/* JADX INFO: compiled from: BrightnessAuto.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_brightnessAuto", "Landroidx/compose/ui/graphics/vector/ImageVector;", "BrightnessAuto", "Landroidx/compose/material/icons/Icons$Outlined;", "getBrightnessAuto", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BrightnessAutoKt {
    private static ImageVector _brightnessAuto;

    static {
    }

    public static final ImageVector getBrightnessAuto(Icons.Outlined r18) {
        ImageVector r0 = _brightnessAuto;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.BrightnessAuto", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(11.0f, 7.0f);
        r2.lineToRelative(-3.2f, 9.0f);
        r2.horizontalLineToRelative(1.9f);
        r2.lineToRelative(0.7f, -2.0f);
        r2.horizontalLineToRelative(3.2f);
        r2.lineToRelative(0.7f, 2.0f);
        r2.horizontalLineToRelative(1.9f);
        r2.lineTo(13.0f, 7.0f);
        r2.horizontalLineToRelative(-2.0f);
        r2.close();
        r2.moveTo(10.85f, 12.65f);
        r2.lineTo(12.0f, 9.0f);
        r2.lineToRelative(1.15f, 3.65f);
        r2.horizontalLineToRelative(-2.3f);
        r2.close();
        r2.moveTo(20.0f, 8.69f);
        r2.lineTo(20.0f, 4.0f);
        r2.horizontalLineToRelative(-4.69f);
        r2.lineTo(12.0f, 0.69f);
        r2.lineTo(8.69f, 4.0f);
        r2.lineTo(4.0f, 4.0f);
        r2.verticalLineToRelative(4.69f);
        r2.lineTo(0.69f, 12.0f);
        r2.lineTo(4.0f, 15.31f);
        r2.lineTo(4.0f, 20.0f);
        r2.horizontalLineToRelative(4.69f);
        r2.lineTo(12.0f, 23.31f);
        r2.lineTo(15.31f, 20.0f);
        r2.lineTo(20.0f, 20.0f);
        r2.verticalLineToRelative(-4.69f);
        r2.lineTo(23.31f, 12.0f);
        r2.lineTo(20.0f, 8.69f);
        r2.close();
        r2.moveTo(18.0f, 14.48f);
        r2.lineTo(18.0f, 18.0f);
        r2.horizontalLineToRelative(-3.52f);
        r2.lineTo(12.0f, 20.48f);
        r2.lineTo(9.52f, 18.0f);
        r2.lineTo(6.0f, 18.0f);
        r2.verticalLineToRelative(-3.52f);
        r2.lineTo(3.52f, 12.0f);
        r2.lineTo(6.0f, 9.52f);
        r2.lineTo(6.0f, 6.0f);
        r2.horizontalLineToRelative(3.52f);
        r2.lineTo(12.0f, 3.52f);
        r2.lineTo(14.48f, 6.0f);
        r2.lineTo(18.0f, 6.0f);
        r2.verticalLineToRelative(3.52f);
        r2.lineTo(20.48f, 12.0f);
        r2.lineTo(18.0f, 14.48f);
        r2.close();
        ImageVector r4 = ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _brightnessAuto = r4;
        Intrinsics.checkNotNull(r4);
        return r4;
    }
}
