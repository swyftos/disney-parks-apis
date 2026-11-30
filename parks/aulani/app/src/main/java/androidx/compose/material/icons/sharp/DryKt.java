package androidx.compose.material.icons.sharp;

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

/* JADX INFO: compiled from: Dry.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_dry", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Dry", "Landroidx/compose/material/icons/Icons$Sharp;", "getDry", "(Landroidx/compose/material/icons/Icons$Sharp;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DryKt {
    private static ImageVector _dry;

    static {
    }

    public static final ImageVector getDry(Icons.Sharp r19) {
        ImageVector r0 = _dry;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Sharp.Dry", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(1.0f, 12.68f);
        r12.verticalLineTo(23.0f);
        r12.horizontalLineToRelative(18.0f);
        r12.verticalLineToRelative(-2.5f);
        r12.horizontalLineToRelative(-7.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.horizontalLineToRelative(9.0f);
        r12.verticalLineTo(17.0f);
        r12.horizontalLineToRelative(-9.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.horizontalLineToRelative(10.0f);
        r12.verticalLineToRelative(-2.5f);
        r12.horizontalLineTo(12.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.horizontalLineToRelative(8.0f);
        r12.verticalLineTo(10.0f);
        r12.horizontalLineTo(8.86f);
        r12.lineToRelative(1.88f, -3.3f);
        r12.lineTo(9.12f, 5.0f);
        r12.lineTo(1.0f, 12.68f);
        r12.close();
        r12.moveTo(15.65f, 4.86f);
        r12.lineToRelative(-0.07f, -0.07f);
        r12.curveToRelative(-0.57f, -0.62f, -0.82f, -1.41f, -0.67f, -2.2f);
        r12.lineTo(15.0f, 2.0f);
        r12.horizontalLineToRelative(-1.89f);
        r12.lineToRelative(-0.06f, 0.43f);
        r12.curveToRelative(-0.2f, 1.36f, 0.27f, 2.71f, 1.3f, 3.72f);
        r12.lineToRelative(0.07f, 0.06f);
        r12.curveToRelative(0.57f, 0.62f, 0.82f, 1.41f, 0.67f, 2.2f);
        r12.lineTo(14.98f, 9.0f);
        r12.horizontalLineToRelative(1.91f);
        r12.lineToRelative(0.06f, -0.43f);
        r12.curveTo(17.16f, 7.21f, 16.68f, 5.86f, 15.65f, 4.86f);
        r12.close();
        r12.moveTo(19.65f, 4.86f);
        r12.lineToRelative(-0.07f, -0.07f);
        r12.curveToRelative(-0.57f, -0.62f, -0.82f, -1.41f, -0.67f, -2.2f);
        r12.lineTo(19.0f, 2.0f);
        r12.horizontalLineToRelative(-1.89f);
        r12.lineToRelative(-0.06f, 0.43f);
        r12.curveToRelative(-0.2f, 1.36f, 0.27f, 2.71f, 1.3f, 3.72f);
        r12.lineToRelative(0.07f, 0.06f);
        r12.curveToRelative(0.57f, 0.62f, 0.82f, 1.41f, 0.67f, 2.2f);
        r12.lineTo(18.98f, 9.0f);
        r12.horizontalLineToRelative(1.91f);
        r12.lineToRelative(0.06f, -0.43f);
        r12.curveTo(21.16f, 7.21f, 20.68f, 5.86f, 19.65f, 4.86f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _dry = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
