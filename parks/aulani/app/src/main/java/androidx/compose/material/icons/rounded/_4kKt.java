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

/* JADX INFO: compiled from: _4k.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"__4k", "Landroidx/compose/ui/graphics/vector/ImageVector;", "_4k", "Landroidx/compose/material/icons/Icons$Rounded;", "get_4k", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class _4kKt {
    private static ImageVector __4k;

    static {
    }

    public static final ImageVector get_4k(Icons.Rounded r19) {
        ImageVector r0 = __4k;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded._4k", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(19.0f, 3.0f);
        r12.lineTo(5.0f, 3.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        r12.verticalLineToRelative(14.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(14.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.lineTo(21.0f, 5.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.89f, -2.0f, -2.0f, -2.0f);
        r12.close();
        r12.moveTo(12.0f, 12.76f);
        r12.curveToRelative(0.0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f);
        r12.lineTo(11.0f, 13.51f);
        r12.verticalLineToRelative(0.74f);
        r12.curveToRelative(0.0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f);
        r12.reflectiveCurveToRelative(-0.75f, -0.34f, -0.75f, -0.75f);
        r12.verticalLineToRelative(-0.75f);
        r12.horizontalLineToRelative(-2.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.lineTo(6.5f, 9.75f);
        r12.curveToRelative(0.0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f);
        r12.reflectiveCurveToRelative(0.75f, 0.34f, 0.75f, 0.75f);
        r12.lineTo(8.0f, 12.0f);
        r12.horizontalLineToRelative(1.5f);
        r12.lineTo(9.5f, 9.75f);
        r12.curveToRelative(0.0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f);
        r12.reflectiveCurveToRelative(0.75f, 0.34f, 0.75f, 0.75f);
        r12.lineTo(11.0f, 12.0f);
        r12.horizontalLineToRelative(0.25f);
        r12.curveToRelative(0.41f, 0.0f, 0.75f, 0.34f, 0.75f, 0.75f);
        r12.verticalLineToRelative(0.01f);
        r12.close();
        r12.moveTo(17.47f, 13.9f);
        r12.curveToRelative(0.22f, 0.33f, 0.13f, 0.77f, -0.2f, 0.98f);
        r12.curveToRelative(-0.12f, 0.08f, -0.26f, 0.12f, -0.39f, 0.12f);
        r12.curveToRelative(-0.23f, 0.0f, -0.45f, -0.11f, -0.59f, -0.32f);
        r12.lineTo(14.5f, 12.0f);
        r12.verticalLineToRelative(2.24f);
        r12.curveToRelative(0.0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f);
        r12.curveToRelative(-0.41f, 0.01f, -0.75f, -0.33f, -0.75f, -0.74f);
        r12.verticalLineToRelative(-4.5f);
        r12.curveToRelative(0.0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f);
        r12.reflectiveCurveToRelative(0.75f, 0.34f, 0.75f, 0.75f);
        r12.verticalLineToRelative(2.24f);
        r12.lineToRelative(1.79f, -2.68f);
        r12.curveToRelative(0.22f, -0.33f, 0.66f, -0.41f, 0.98f, -0.2f);
        r12.curveToRelative(0.33f, 0.22f, 0.41f, 0.66f, 0.2f, 0.98f);
        r12.lineTo(16.2f, 12.0f);
        r12.lineToRelative(1.27f, 1.9f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        __4k = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
