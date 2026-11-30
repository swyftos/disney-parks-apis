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

/* JADX INFO: compiled from: VapeFree.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_vapeFree", "Landroidx/compose/ui/graphics/vector/ImageVector;", "VapeFree", "Landroidx/compose/material/icons/Icons$Outlined;", "getVapeFree", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class VapeFreeKt {
    private static ImageVector _vapeFree;

    static {
    }

    public static final ImageVector getVapeFree(Icons.Outlined r19) {
        ImageVector r0 = _vapeFree;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.VapeFree", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(2.0f, 16.5f);
        r12.horizontalLineToRelative(1.0f);
        r12.curveToRelative(1.33f, 0.0f, 2.71f, -0.18f, 4.0f, -0.5f);
        r12.verticalLineToRelative(3.0f);
        r12.curveToRelative(-1.29f, -0.32f, -2.67f, -0.5f, -4.0f, -0.5f);
        r12.horizontalLineTo(2.0f);
        r12.verticalLineTo(16.5f);
        r12.close();
        r12.moveTo(16.17f, 19.0f);
        r12.horizontalLineTo(8.0f);
        r12.verticalLineToRelative(-3.0f);
        r12.horizontalLineToRelative(5.17f);
        r12.lineTo(1.39f, 4.22f);
        r12.lineToRelative(1.41f, -1.41f);
        r12.lineToRelative(18.38f, 18.38f);
        r12.lineToRelative(-1.41f, 1.41f);
        r12.lineTo(16.17f, 19.0f);
        r12.close();
        r12.moveTo(18.83f, 16.0f);
        r12.horizontalLineTo(22.0f);
        r12.verticalLineToRelative(3.0f);
        r12.horizontalLineToRelative(-0.17f);
        r12.lineTo(18.83f, 16.0f);
        r12.close();
        r12.moveTo(11.0f, 17.5f);
        r12.curveToRelative(0.0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f);
        r12.reflectiveCurveTo(10.0f, 17.22f, 10.0f, 17.5f);
        r12.curveToRelative(0.0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f);
        r12.reflectiveCurveTo(11.0f, 17.78f, 11.0f, 17.5f);
        r12.close();
        r12.moveTo(22.0f, 12.76f);
        r12.verticalLineTo(15.0f);
        r12.horizontalLineToRelative(-1.5f);
        r12.verticalLineToRelative(-2.23f);
        r12.curveToRelative(0.0f, -2.24f, -1.76f, -4.07f, -4.0f, -4.07f);
        r12.verticalLineTo(7.2f);
        r12.curveToRelative(1.02f, 0.0f, 1.85f, -0.83f, 1.85f, -1.85f);
        r12.reflectiveCurveTo(17.52f, 3.5f, 16.5f, 3.5f);
        r12.verticalLineTo(2.0f);
        r12.curveToRelative(1.85f, 0.0f, 3.35f, 1.5f, 3.35f, 3.35f);
        r12.curveToRelative(0.0f, 0.93f, -0.38f, 1.77f, -1.0f, 2.38f);
        r12.curveTo(20.72f, 8.62f, 22.0f, 10.54f, 22.0f, 12.76f);
        r12.close();
        r12.moveTo(11.15f, 8.32f);
        r12.curveToRelative(0.0f, -0.01f, 0.0f, -0.01f, 0.0f, -0.02f);
        r12.curveToRelative(0.0f, -1.85f, 1.5f, -3.35f, 3.35f, -3.35f);
        r12.verticalLineToRelative(1.5f);
        r12.curveToRelative(-1.02f, 0.0f, -1.85f, 0.73f, -1.85f, 1.75f);
        r12.reflectiveCurveToRelative(0.83f, 2.0f, 1.85f, 2.0f);
        r12.horizontalLineToRelative(1.53f);
        r12.curveToRelative(1.87f, 0.0f, 3.47f, 1.35f, 3.47f, 3.16f);
        r12.verticalLineTo(15.0f);
        r12.horizontalLineTo(18.0f);
        r12.verticalLineToRelative(-1.3f);
        r12.curveToRelative(0.0f, -1.31f, -0.92f, -2.05f, -1.97f, -2.05f);
        r12.horizontalLineTo(14.5f);
        r12.curveToRelative(-0.01f, 0.0f, -0.01f, 0.0f, -0.02f, 0.0f);
        r12.lineTo(11.15f, 8.32f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _vapeFree = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
