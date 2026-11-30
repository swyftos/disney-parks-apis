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

/* JADX INFO: compiled from: HourglassDisabled.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_hourglassDisabled", "Landroidx/compose/ui/graphics/vector/ImageVector;", "HourglassDisabled", "Landroidx/compose/material/icons/Icons$Outlined;", "getHourglassDisabled", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class HourglassDisabledKt {
    private static ImageVector _hourglassDisabled;

    static {
    }

    public static final ImageVector getHourglassDisabled(Icons.Outlined r23) {
        ImageVector r0 = _hourglassDisabled;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.HourglassDisabled", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(8.0f, 4.0f);
        r2.lineToRelative(8.0f, 0.0f);
        r2.lineToRelative(0.0f, 3.5f);
        r2.lineToRelative(-2.84f, 2.84f);
        r2.lineToRelative(1.25f, 1.25f);
        r2.lineToRelative(3.59f, -3.58f);
        r2.lineToRelative(-0.01f, -0.01f);
        r2.lineToRelative(0.01f, 0.0f);
        r2.lineToRelative(0.0f, -6.0f);
        r2.lineToRelative(-12.0f, 0.0f);
        r2.lineToRelative(0.0f, 1.17f);
        r2.lineToRelative(2.0f, 2.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r7 = new PathBuilder();
        r7.moveTo(2.1f, 2.1f);
        r7.lineTo(0.69f, 3.51f);
        r7.lineToRelative(8.9f, 8.9f);
        r7.lineTo(6.0f, 16.0f);
        r7.lineToRelative(0.01f, 0.01f);
        r7.horizontalLineTo(6.0f);
        r7.verticalLineTo(22.0f);
        r7.horizontalLineToRelative(12.0f);
        r7.verticalLineToRelative(-1.17f);
        r7.lineToRelative(2.49f, 2.49f);
        r7.lineToRelative(1.41f, -1.41f);
        r7.lineTo(2.1f, 2.1f);
        r7.close();
        r7.moveTo(16.0f, 20.0f);
        r7.horizontalLineTo(8.0f);
        r7.verticalLineToRelative(-3.5f);
        r7.lineToRelative(2.84f, -2.84f);
        r7.lineTo(16.0f, 18.83f);
        r7.verticalLineTo(20.0f);
        r7.close();
        ImageVector r8 = ImageVector.Builder.addPath-oIyEayM$default(r1, r7.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _hourglassDisabled = r8;
        Intrinsics.checkNotNull(r8);
        return r8;
    }
}
