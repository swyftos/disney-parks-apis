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

/* JADX INFO: compiled from: Fence.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_fence", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Fence", "Landroidx/compose/material/icons/Icons$Outlined;", "getFence", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FenceKt {
    private static ImageVector _fence;

    static {
    }

    public static final ImageVector getFence(Icons.Outlined r18) {
        ImageVector r0 = _fence;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Fence", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(21.0f, 12.0f);
        r2.verticalLineToRelative(-2.0f);
        r2.horizontalLineToRelative(-2.0f);
        r2.verticalLineTo(7.0f);
        r2.lineToRelative(-3.0f, -3.0f);
        r2.lineToRelative(-2.0f, 2.0f);
        r2.lineToRelative(-2.0f, -2.0f);
        r2.lineToRelative(-2.0f, 2.0f);
        r2.lineTo(8.0f, 4.0f);
        r2.lineTo(5.0f, 7.0f);
        r2.verticalLineToRelative(3.0f);
        r2.horizontalLineTo(3.0f);
        r2.verticalLineToRelative(2.0f);
        r2.horizontalLineToRelative(2.0f);
        r2.verticalLineToRelative(2.0f);
        r2.horizontalLineTo(3.0f);
        r2.verticalLineToRelative(2.0f);
        r2.horizontalLineToRelative(2.0f);
        r2.verticalLineToRelative(4.0f);
        r2.horizontalLineToRelative(14.0f);
        r2.verticalLineToRelative(-4.0f);
        r2.horizontalLineToRelative(2.0f);
        r2.verticalLineToRelative(-2.0f);
        r2.horizontalLineToRelative(-2.0f);
        r2.verticalLineToRelative(-2.0f);
        r2.horizontalLineTo(21.0f);
        r2.close();
        r2.moveTo(16.0f, 6.83f);
        r2.lineToRelative(1.0f, 1.0f);
        r2.verticalLineTo(10.0f);
        r2.horizontalLineToRelative(-2.0f);
        r2.verticalLineTo(7.83f);
        r2.lineToRelative(0.41f, -0.41f);
        r2.lineTo(16.0f, 6.83f);
        r2.close();
        r2.moveTo(12.0f, 6.83f);
        r2.lineToRelative(0.59f, 0.59f);
        r2.lineTo(13.0f, 7.83f);
        r2.verticalLineTo(10.0f);
        r2.horizontalLineToRelative(-2.0f);
        r2.verticalLineTo(7.83f);
        r2.lineToRelative(0.41f, -0.41f);
        r2.lineTo(12.0f, 6.83f);
        r2.close();
        r2.moveTo(11.0f, 14.0f);
        r2.verticalLineToRelative(-2.0f);
        r2.horizontalLineToRelative(2.0f);
        r2.verticalLineToRelative(2.0f);
        r2.horizontalLineTo(11.0f);
        r2.close();
        r2.moveTo(13.0f, 16.0f);
        r2.verticalLineToRelative(2.0f);
        r2.horizontalLineToRelative(-2.0f);
        r2.verticalLineToRelative(-2.0f);
        r2.horizontalLineTo(13.0f);
        r2.close();
        r2.moveTo(7.0f, 7.83f);
        r2.lineToRelative(1.0f, -1.0f);
        r2.lineToRelative(0.59f, 0.59f);
        r2.lineTo(9.0f, 7.83f);
        r2.verticalLineTo(10.0f);
        r2.horizontalLineTo(7.0f);
        r2.verticalLineTo(7.83f);
        r2.close();
        r2.moveTo(7.0f, 12.0f);
        r2.horizontalLineToRelative(2.0f);
        r2.verticalLineToRelative(2.0f);
        r2.horizontalLineTo(7.0f);
        r2.verticalLineTo(12.0f);
        r2.close();
        r2.moveTo(7.0f, 16.0f);
        r2.horizontalLineToRelative(2.0f);
        r2.verticalLineToRelative(2.0f);
        r2.horizontalLineTo(7.0f);
        r2.verticalLineTo(16.0f);
        r2.close();
        r2.moveTo(17.0f, 18.0f);
        r2.horizontalLineToRelative(-2.0f);
        r2.verticalLineToRelative(-2.0f);
        r2.horizontalLineToRelative(2.0f);
        r2.verticalLineTo(18.0f);
        r2.close();
        r2.moveTo(17.0f, 14.0f);
        r2.horizontalLineToRelative(-2.0f);
        r2.verticalLineToRelative(-2.0f);
        r2.horizontalLineToRelative(2.0f);
        r2.verticalLineTo(14.0f);
        r2.close();
        ImageVector r4 = ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _fence = r4;
        Intrinsics.checkNotNull(r4);
        return r4;
    }
}
