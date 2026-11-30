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

/* JADX INFO: compiled from: Fort.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_fort", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Fort", "Landroidx/compose/material/icons/Icons$Rounded;", "getFort", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FortKt {
    private static ImageVector _fort;

    static {
    }

    public static final ImageVector getFort(Icons.Rounded r19) {
        ImageVector r0 = _fort;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Fort", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.0f, 4.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(4.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(4.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(2.17f);
        r12.curveToRelative(0.0f, 0.53f, 0.21f, 1.04f, 0.59f, 1.41f);
        r12.lineTo(15.0f, 9.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineTo(9.0f);
        r12.verticalLineTo(9.0f);
        r12.lineToRelative(1.41f, -1.41f);
        r12.curveTo(10.79f, 7.21f, 11.0f, 6.7f, 11.0f, 6.17f);
        r12.verticalLineTo(4.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveTo(9.45f, 3.0f, 9.0f, 3.45f, 9.0f, 4.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineTo(7.0f);
        r12.verticalLineTo(4.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveTo(5.45f, 3.0f, 5.0f, 3.45f, 5.0f, 4.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineTo(3.0f);
        r12.verticalLineTo(4.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveTo(1.45f, 3.0f, 1.0f, 3.45f, 1.0f, 4.0f);
        r12.verticalLineToRelative(2.17f);
        r12.curveTo(1.0f, 6.7f, 1.21f, 7.21f, 1.59f, 7.59f);
        r12.lineTo(3.0f, 9.0f);
        r12.verticalLineToRelative(6.0f);
        r12.lineToRelative(-1.41f, 1.41f);
        r12.curveTo(1.21f, 16.79f, 1.0f, 17.3f, 1.0f, 17.83f);
        r12.verticalLineTo(19.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(7.0f);
        r12.lineToRelative(0.0f, -2.89f);
        r12.curveToRelative(0.0f, -1.0f, 0.68f, -1.92f, 1.66f, -2.08f);
        r12.curveTo(12.92f, 15.82f, 14.0f, 16.79f, 14.0f, 18.0f);
        r12.verticalLineToRelative(3.0f);
        r12.horizontalLineToRelative(7.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineToRelative(-1.17f);
        r12.curveToRelative(0.0f, -0.53f, -0.21f, -1.04f, -0.59f, -1.41f);
        r12.lineTo(21.0f, 15.0f);
        r12.verticalLineTo(9.0f);
        r12.lineToRelative(1.41f, -1.41f);
        r12.curveTo(22.79f, 7.21f, 23.0f, 6.7f, 23.0f, 6.17f);
        r12.verticalLineTo(4.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveTo(21.45f, 3.0f, 21.0f, 3.45f, 21.0f, 4.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _fort = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
