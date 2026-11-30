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

/* JADX INFO: compiled from: TvOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_tvOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "TvOff", "Landroidx/compose/material/icons/Icons$Outlined;", "getTvOff", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TvOffKt {
    private static ImageVector _tvOff;

    static {
    }

    public static final ImageVector getTvOff(Icons.Outlined r19) {
        ImageVector r0 = _tvOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.TvOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.0f, 7.0f);
        r12.verticalLineToRelative(10.88f);
        r12.lineToRelative(1.85f, 1.85f);
        r12.curveToRelative(0.09f, -0.23f, 0.15f, -0.47f, 0.15f, -0.73f);
        r12.lineTo(23.0f, 7.0f);
        r12.curveToRelative(0.0f, -1.11f, -0.89f, -2.0f, -2.0f, -2.0f);
        r12.horizontalLineToRelative(-7.58f);
        r12.lineToRelative(3.29f, -3.3f);
        r12.lineTo(16.0f, 1.0f);
        r12.lineToRelative(-4.0f, 4.0f);
        r12.lineToRelative(-4.0f, -4.0f);
        r12.lineToRelative(-0.7f, 0.7f);
        r12.lineTo(10.58f, 5.0f);
        r12.lineTo(8.12f, 5.0f);
        r12.lineToRelative(2.0f, 2.0f);
        r12.lineTo(21.0f, 7.0f);
        r12.close();
        r12.moveTo(20.46f, 23.0f);
        r12.lineToRelative(1.26f, -1.27f);
        r12.lineToRelative(-1.26f, 1.26f);
        r12.close();
        r12.moveTo(2.41f, 2.13f);
        r12.lineToRelative(-0.14f, 0.14f);
        r12.lineTo(1.0f, 3.54f);
        r12.lineToRelative(1.53f, 1.53f);
        r12.curveTo(1.65f, 5.28f, 1.0f, 6.06f, 1.0f, 7.0f);
        r12.verticalLineToRelative(12.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(15.46f);
        r12.lineToRelative(1.99f, 1.99f);
        r12.lineToRelative(1.26f, -1.26f);
        r12.lineToRelative(0.15f, -0.15f);
        r12.lineTo(2.41f, 2.13f);
        r12.close();
        r12.moveTo(3.0f, 19.0f);
        r12.lineTo(3.0f, 7.0f);
        r12.horizontalLineToRelative(1.46f);
        r12.lineToRelative(12.0f, 12.0f);
        r12.lineTo(3.0f, 19.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _tvOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
