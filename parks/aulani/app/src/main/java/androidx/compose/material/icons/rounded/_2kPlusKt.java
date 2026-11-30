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

/* JADX INFO: compiled from: _2kPlus.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"__2kPlus", "Landroidx/compose/ui/graphics/vector/ImageVector;", "_2kPlus", "Landroidx/compose/material/icons/Icons$Rounded;", "get_2kPlus", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class _2kPlusKt {
    private static ImageVector __2kPlus;

    static {
    }

    public static final ImageVector get_2kPlus(Icons.Rounded r19) {
        ImageVector r0 = __2kPlus;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded._2kPlus", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(19.0f, 3.0f);
        r12.horizontalLineTo(5.0f);
        r12.curveTo(3.9f, 3.0f, 3.0f, 3.9f, 3.0f, 5.0f);
        r12.verticalLineToRelative(14.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(14.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineTo(5.0f);
        r12.curveTo(21.0f, 3.9f, 20.1f, 3.0f, 19.0f, 3.0f);
        r12.close();
        r12.moveTo(10.0f, 11.5f);
        r12.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r12.horizontalLineTo(7.5f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineToRelative(1.75f);
        r12.curveToRelative(0.41f, 0.0f, 0.75f, 0.34f, 0.75f, 0.75f);
        r12.verticalLineToRelative(0.0f);
        r12.curveTo(10.0f, 14.66f, 9.66f, 15.0f, 9.25f, 15.0f);
        r12.horizontalLineTo(7.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.verticalLineToRelative(-1.5f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.horizontalLineToRelative(1.5f);
        r12.verticalLineToRelative(-1.0f);
        r12.horizontalLineTo(6.75f);
        r12.curveTo(6.34f, 10.5f, 6.0f, 10.16f, 6.0f, 9.75f);
        r12.verticalLineToRelative(0.0f);
        r12.curveTo(6.0f, 9.34f, 6.34f, 9.0f, 6.75f, 9.0f);
        r12.horizontalLineTo(9.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r12.verticalLineTo(11.5f);
        r12.close();
        r12.moveTo(14.04f, 14.73f);
        r12.lineToRelative(-1.54f, -1.98f);
        r12.verticalLineToRelative(1.5f);
        r12.curveToRelative(0.0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveTo(11.34f, 15.0f, 11.0f, 14.66f, 11.0f, 14.25f);
        r12.verticalLineToRelative(-4.5f);
        r12.curveTo(11.0f, 9.34f, 11.34f, 9.0f, 11.75f, 9.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(0.41f, 0.0f, 0.75f, 0.34f, 0.75f, 0.75f);
        r12.verticalLineToRelative(1.5f);
        r12.lineToRelative(1.54f, -1.98f);
        r12.curveTo(14.17f, 9.1f, 14.38f, 9.0f, 14.59f, 9.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(0.58f, 0.0f, 0.91f, 0.66f, 0.56f, 1.12f);
        r12.lineTo(13.75f, 12.0f);
        r12.lineToRelative(1.41f, 1.88f);
        r12.curveTo(15.5f, 14.34f, 15.17f, 15.0f, 14.59f, 15.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveTo(14.38f, 15.0f, 14.17f, 14.9f, 14.04f, 14.73f);
        r12.close();
        r12.moveTo(18.5f, 12.5f);
        r12.horizontalLineToRelative(-1.0f);
        r12.verticalLineToRelative(1.0f);
        r12.curveToRelative(0.0f, 0.28f, -0.22f, 0.5f, -0.5f, 0.5f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        r12.verticalLineToRelative(-1.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f);
        r12.horizontalLineToRelative(1.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.curveToRelative(0.0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.curveToRelative(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
        r12.verticalLineToRelative(0.0f);
        r12.curveTo(19.0f, 12.28f, 18.78f, 12.5f, 18.5f, 12.5f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        __2kPlus = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
