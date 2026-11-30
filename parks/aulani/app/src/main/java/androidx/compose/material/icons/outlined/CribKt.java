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

/* JADX INFO: compiled from: Crib.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_crib", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Crib", "Landroidx/compose/material/icons/Icons$Outlined;", "getCrib", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CribKt {
    private static ImageVector _crib;

    static {
    }

    public static final ImageVector getCrib(Icons.Outlined r19) {
        ImageVector r0 = _crib;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Crib", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(18.0f, 9.0f);
        r12.horizontalLineToRelative(-6.0f);
        r12.verticalLineTo(4.0f);
        r12.horizontalLineTo(8.0f);
        r12.curveTo(5.79f, 4.0f, 4.0f, 5.79f, 4.0f, 8.0f);
        r12.verticalLineToRelative(6.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.93f);
        r12.curveToRelative(-0.61f, -0.35f, -1.16f, -0.78f, -1.65f, -1.27f);
        r12.lineToRelative(-1.42f, 1.42f);
        r12.curveTo(6.74f, 20.88f, 9.24f, 22.0f, 12.0f, 22.0f);
        r12.curveToRelative(2.76f, 0.0f, 5.26f, -1.12f, 7.07f, -2.93f);
        r12.lineToRelative(-1.42f, -1.42f);
        r12.curveToRelative(-0.49f, 0.49f, -1.05f, 0.92f, -1.65f, 1.27f);
        r12.verticalLineTo(16.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineToRelative(-3.0f);
        r12.curveTo(20.0f, 9.9f, 19.1f, 9.0f, 18.0f, 9.0f);
        r12.close();
        r12.moveTo(14.0f, 19.75f);
        r12.curveTo(13.36f, 19.91f, 12.69f, 20.0f, 12.0f, 20.0f);
        r12.curveToRelative(-0.69f, 0.0f, -1.36f, -0.09f, -2.0f, -0.25f);
        r12.verticalLineTo(16.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.verticalLineTo(19.75f);
        r12.close();
        r12.moveTo(18.0f, 14.0f);
        r12.horizontalLineTo(6.0f);
        r12.verticalLineTo(8.0f);
        r12.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(5.0f);
        r12.horizontalLineToRelative(8.0f);
        r12.verticalLineTo(14.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _crib = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
