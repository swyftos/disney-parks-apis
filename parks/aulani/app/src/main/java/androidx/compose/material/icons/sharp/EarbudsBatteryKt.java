package androidx.compose.material.icons.sharp;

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

/* JADX INFO: compiled from: EarbudsBattery.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_earbudsBattery", "Landroidx/compose/ui/graphics/vector/ImageVector;", "EarbudsBattery", "Landroidx/compose/material/icons/Icons$Sharp;", "getEarbudsBattery", "(Landroidx/compose/material/icons/Icons$Sharp;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class EarbudsBatteryKt {
    private static ImageVector _earbudsBattery;

    static {
    }

    public static final ImageVector getEarbudsBattery(Icons.Sharp r19) {
        ImageVector r0 = _earbudsBattery;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Sharp.EarbudsBattery", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(20.0f, 7.0f);
        r2.lineToRelative(0.0f, -1.0f);
        r2.lineToRelative(-2.0f, 0.0f);
        r2.lineToRelative(0.0f, 1.0f);
        r2.lineToRelative(-2.0f, 0.0f);
        r2.lineToRelative(0.0f, 11.0f);
        r2.lineToRelative(6.0f, 0.0f);
        r2.lineToRelative(0.0f, -11.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r14 = new PathBuilder();
        r14.moveTo(5.38f, 16.5f);
        r14.lineTo(5.38f, 16.5f);
        r14.curveToRelative(-1.04f, 0.0f, -1.88f, -0.84f, -1.88f, -1.87f);
        r14.verticalLineTo(10.0f);
        r14.horizontalLineTo(6.0f);
        r14.verticalLineTo(6.0f);
        r14.horizontalLineTo(4.0f);
        r14.curveTo(2.9f, 6.0f, 2.0f, 6.9f, 2.0f, 8.0f);
        r14.verticalLineToRelative(6.63f);
        r14.curveTo(2.0f, 16.49f, 3.51f, 18.0f, 5.37f, 18.0f);
        r14.horizontalLineToRelative(0.0f);
        r14.curveToRelative(1.86f, 0.0f, 3.37f, -1.51f, 3.37f, -3.37f);
        r14.verticalLineTo(9.37f);
        r14.curveToRelative(0.0f, -1.04f, 0.84f, -1.87f, 1.87f, -1.87f);
        r14.horizontalLineToRelative(0.0f);
        r14.curveToRelative(1.04f, 0.0f, 1.87f, 0.84f, 1.87f, 1.87f);
        r14.verticalLineTo(14.0f);
        r14.horizontalLineTo(10.0f);
        r14.verticalLineToRelative(4.0f);
        r14.horizontalLineToRelative(2.0f);
        r14.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r14.verticalLineTo(9.37f);
        r14.curveTo(14.0f, 7.51f, 12.49f, 6.0f, 10.63f, 6.0f);
        r14.horizontalLineToRelative(0.0f);
        r14.curveTo(8.76f, 6.0f, 7.25f, 7.51f, 7.25f, 9.37f);
        r14.verticalLineToRelative(5.25f);
        r14.curveTo(7.25f, 15.66f, 6.41f, 16.5f, 5.38f, 16.5f);
        r14.close();
        ImageVector r7 = ImageVector.Builder.addPath-oIyEayM$default(r1, r14.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _earbudsBattery = r7;
        Intrinsics.checkNotNull(r7);
        return r7;
    }
}
