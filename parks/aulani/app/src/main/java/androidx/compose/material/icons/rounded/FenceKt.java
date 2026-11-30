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

/* JADX INFO: compiled from: Fence.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_fence", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Fence", "Landroidx/compose/material/icons/Icons$Rounded;", "getFence", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FenceKt {
    private static ImageVector _fence;

    static {
    }

    public static final ImageVector getFence(Icons.Rounded r19) {
        ImageVector r0 = _fence;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Fence", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.0f, 11.0f);
        r12.lineTo(21.0f, 11.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.verticalLineTo(7.0f);
        r12.lineToRelative(-2.29f, -2.29f);
        r12.curveToRelative(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        r12.lineTo(14.0f, 6.0f);
        r12.lineToRelative(-1.29f, -1.29f);
        r12.curveToRelative(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        r12.lineTo(10.0f, 6.0f);
        r12.lineTo(8.71f, 4.71f);
        r12.curveToRelative(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        r12.lineTo(5.0f, 7.0f);
        r12.verticalLineToRelative(3.0f);
        r12.horizontalLineTo(4.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineTo(4.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.verticalLineToRelative(3.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(12.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineToRelative(-3.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.curveTo(20.55f, 12.0f, 21.0f, 11.55f, 21.0f, 11.0f);
        r12.close();
        r12.moveTo(16.0f, 6.83f);
        r12.lineToRelative(1.0f, 1.0f);
        r12.verticalLineTo(10.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(7.83f);
        r12.lineToRelative(0.41f, -0.41f);
        r12.lineTo(16.0f, 6.83f);
        r12.close();
        r12.moveTo(12.0f, 6.83f);
        r12.lineToRelative(0.59f, 0.59f);
        r12.lineTo(13.0f, 7.83f);
        r12.verticalLineTo(10.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(7.83f);
        r12.lineToRelative(0.41f, -0.41f);
        r12.lineTo(12.0f, 6.83f);
        r12.close();
        r12.moveTo(11.0f, 14.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineTo(11.0f);
        r12.close();
        r12.moveTo(13.0f, 16.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineTo(13.0f);
        r12.close();
        r12.moveTo(7.0f, 7.83f);
        r12.lineToRelative(1.0f, -1.0f);
        r12.lineToRelative(0.59f, 0.59f);
        r12.lineTo(9.0f, 7.83f);
        r12.verticalLineTo(10.0f);
        r12.horizontalLineTo(7.0f);
        r12.verticalLineTo(7.83f);
        r12.close();
        r12.moveTo(7.0f, 12.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineTo(7.0f);
        r12.verticalLineTo(12.0f);
        r12.close();
        r12.moveTo(7.0f, 16.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineTo(7.0f);
        r12.verticalLineTo(16.0f);
        r12.close();
        r12.moveTo(17.0f, 18.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(18.0f);
        r12.close();
        r12.moveTo(17.0f, 14.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(14.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _fence = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
