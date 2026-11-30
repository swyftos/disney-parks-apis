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

/* JADX INFO: compiled from: WbShade.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_wbShade", "Landroidx/compose/ui/graphics/vector/ImageVector;", "WbShade", "Landroidx/compose/material/icons/Icons$Rounded;", "getWbShade", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class WbShadeKt {
    private static ImageVector _wbShade;

    static {
    }

    public static final ImageVector getWbShade(Icons.Rounded r19) {
        ImageVector r0 = _wbShade;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.WbShade", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(14.0f, 14.13f);
        r12.lineTo(14.0f, 14.13f);
        r12.curveToRelative(0.0f, 0.23f, 0.09f, 0.46f, 0.26f, 0.63f);
        r12.lineToRelative(4.98f, 4.98f);
        r12.curveToRelative(0.17f, 0.17f, 0.39f, 0.26f, 0.62f, 0.26f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(0.79f, 0.0f, 1.18f, -0.95f, 0.62f, -1.51f);
        r12.lineToRelative(-4.98f, -4.98f);
        r12.curveTo(14.95f, 12.95f, 14.0f, 13.35f, 14.0f, 14.13f);
        r12.close();
        r12.moveTo(15.0f, 20.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.lineToRelative(-3.0f, -3.0f);
        r12.verticalLineToRelative(2.0f);
        r12.curveTo(14.0f, 19.55f, 14.45f, 20.0f, 15.0f, 20.0f);
        r12.close();
        r12.moveTo(7.65f, 4.35f);
        r12.lineTo(2.85f, 9.15f);
        r12.curveTo(2.54f, 9.46f, 2.76f, 10.0f, 3.21f, 10.0f);
        r12.horizontalLineTo(4.0f);
        r12.verticalLineToRelative(9.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(6.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineToRelative(-9.0f);
        r12.horizontalLineToRelative(0.79f);
        r12.curveToRelative(0.45f, 0.0f, 0.67f, -0.54f, 0.35f, -0.85f);
        r12.lineTo(8.35f, 4.35f);
        r12.curveTo(8.16f, 4.16f, 7.84f, 4.16f, 7.65f, 4.35f);
        r12.close();
        r12.moveTo(9.0f, 14.0f);
        r12.horizontalLineTo(7.0f);
        r12.verticalLineToRelative(-4.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(14.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _wbShade = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
