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

/* JADX INFO: compiled from: TwoWheeler.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_twoWheeler", "Landroidx/compose/ui/graphics/vector/ImageVector;", "TwoWheeler", "Landroidx/compose/material/icons/Icons$Outlined;", "getTwoWheeler", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TwoWheelerKt {
    private static ImageVector _twoWheeler;

    static {
    }

    public static final ImageVector getTwoWheeler(Icons.Outlined r19) {
        ImageVector r0 = _twoWheeler;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.TwoWheeler", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(4.17f, 11.0f);
        r12.lineTo(4.17f, 11.0f);
        r12.curveTo(4.12f, 11.0f, 4.06f, 11.0f, 4.0f, 11.0f);
        r12.horizontalLineTo(4.17f);
        r12.moveTo(13.41f, 5.0f);
        r12.horizontalLineTo(9.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(3.59f);
        r12.lineToRelative(2.0f, 2.0f);
        r12.horizontalLineTo(11.0f);
        r12.lineToRelative(-4.0f, 2.0f);
        r12.lineTo(5.0f, 9.0f);
        r12.horizontalLineTo(0.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.curveToRelative(-2.21f, 0.0f, -4.0f, 1.79f, -4.0f, 4.0f);
        r12.curveToRelative(0.0f, 2.21f, 1.79f, 4.0f, 4.0f, 4.0f);
        r12.curveToRelative(2.21f, 0.0f, 4.0f, -1.79f, 4.0f, -4.0f);
        r12.lineToRelative(2.0f, 2.0f);
        r12.horizontalLineToRelative(3.0f);
        r12.lineToRelative(3.49f, -6.1f);
        r12.lineToRelative(1.01f, 1.01f);
        r12.curveTo(16.59f, 12.64f, 16.0f, 13.75f, 16.0f, 15.0f);
        r12.curveToRelative(0.0f, 2.21f, 1.79f, 4.0f, 4.0f, 4.0f);
        r12.curveToRelative(2.21f, 0.0f, 4.0f, -1.79f, 4.0f, -4.0f);
        r12.curveToRelative(0.0f, -2.21f, -1.79f, -4.0f, -4.0f, -4.0f);
        r12.curveToRelative(-0.18f, 0.0f, -0.36f, 0.03f, -0.53f, 0.05f);
        r12.lineTo(17.41f, 9.0f);
        r12.horizontalLineTo(20.0f);
        r12.verticalLineTo(6.0f);
        r12.lineToRelative(-3.72f, 1.86f);
        r12.lineTo(13.41f, 5.0f);
        r12.lineTo(13.41f, 5.0f);
        r12.close();
        r12.moveTo(20.0f, 17.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        r12.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        r12.curveTo(22.0f, 16.1f, 21.1f, 17.0f, 20.0f, 17.0f);
        r12.lineTo(20.0f, 17.0f);
        r12.close();
        r12.moveTo(4.0f, 17.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        r12.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        r12.curveTo(6.0f, 16.1f, 5.1f, 17.0f, 4.0f, 17.0f);
        r12.lineTo(4.0f, 17.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _twoWheeler = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
