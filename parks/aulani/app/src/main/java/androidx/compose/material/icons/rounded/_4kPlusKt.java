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

/* JADX INFO: compiled from: _4kPlus.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"__4kPlus", "Landroidx/compose/ui/graphics/vector/ImageVector;", "_4kPlus", "Landroidx/compose/material/icons/Icons$Rounded;", "get_4kPlus", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class _4kPlusKt {
    private static ImageVector __4kPlus;

    static {
    }

    public static final ImageVector get_4kPlus(Icons.Rounded r19) {
        ImageVector r0 = __4kPlus;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded._4kPlus", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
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
        r12.moveTo(10.25f, 13.5f);
        r12.horizontalLineTo(10.0f);
        r12.verticalLineToRelative(0.75f);
        r12.curveTo(10.0f, 14.66f, 9.66f, 15.0f, 9.25f, 15.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(-0.41f, 0.0f, -0.75f, -0.34f, -0.75f, -0.75f);
        r12.verticalLineTo(13.5f);
        r12.horizontalLineToRelative(-2.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.verticalLineTo(9.75f);
        r12.curveTo(5.5f, 9.34f, 5.84f, 9.0f, 6.25f, 9.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveTo(6.66f, 9.0f, 7.0f, 9.34f, 7.0f, 9.75f);
        r12.verticalLineTo(12.0f);
        r12.horizontalLineToRelative(1.5f);
        r12.verticalLineTo(9.75f);
        r12.curveTo(8.5f, 9.34f, 8.84f, 9.0f, 9.25f, 9.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveTo(9.66f, 9.0f, 10.0f, 9.34f, 10.0f, 9.75f);
        r12.verticalLineTo(12.0f);
        r12.horizontalLineToRelative(0.25f);
        r12.curveToRelative(0.41f, 0.0f, 0.75f, 0.34f, 0.75f, 0.75f);
        r12.verticalLineToRelative(0.0f);
        r12.curveTo(11.0f, 13.16f, 10.66f, 13.5f, 10.25f, 13.5f);
        r12.close();
        r12.moveTo(15.09f, 15.0f);
        r12.lineTo(15.09f, 15.0f);
        r12.curveToRelative(-0.22f, 0.0f, -0.42f, -0.1f, -0.55f, -0.27f);
        r12.lineTo(13.0f, 12.75f);
        r12.verticalLineToRelative(1.55f);
        r12.curveToRelative(0.0f, 0.39f, -0.31f, 0.7f, -0.7f, 0.7f);
        r12.horizontalLineTo(12.2f);
        r12.curveToRelative(-0.39f, 0.0f, -0.7f, -0.31f, -0.7f, -0.7f);
        r12.verticalLineTo(9.7f);
        r12.curveToRelative(0.0f, -0.39f, 0.31f, -0.7f, 0.7f, -0.7f);
        r12.horizontalLineToRelative(0.09f);
        r12.curveTo(12.69f, 9.0f, 13.0f, 9.31f, 13.0f, 9.7f);
        r12.verticalLineToRelative(1.55f);
        r12.lineToRelative(1.54f, -1.98f);
        r12.curveTo(14.67f, 9.1f, 14.88f, 9.0f, 15.09f, 9.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(0.58f, 0.0f, 0.91f, 0.66f, 0.56f, 1.12f);
        r12.lineTo(14.25f, 12.0f);
        r12.lineToRelative(1.41f, 1.88f);
        r12.curveTo(16.0f, 14.34f, 15.67f, 15.0f, 15.09f, 15.0f);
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
        __4kPlus = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
