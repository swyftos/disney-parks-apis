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

/* JADX INFO: compiled from: PrecisionManufacturing.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_precisionManufacturing", "Landroidx/compose/ui/graphics/vector/ImageVector;", "PrecisionManufacturing", "Landroidx/compose/material/icons/Icons$Outlined;", "getPrecisionManufacturing", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PrecisionManufacturingKt {
    private static ImageVector _precisionManufacturing;

    static {
    }

    public static final ImageVector getPrecisionManufacturing(Icons.Outlined r19) {
        ImageVector r0 = _precisionManufacturing;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.PrecisionManufacturing", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(19.93f, 8.35f);
        r12.lineToRelative(-3.6f, 1.68f);
        r12.lineTo(14.0f, 7.7f);
        r12.verticalLineTo(6.3f);
        r12.lineToRelative(2.33f, -2.33f);
        r12.lineToRelative(3.6f, 1.68f);
        r12.curveToRelative(0.38f, 0.18f, 0.82f, 0.01f, 1.0f, -0.36f);
        r12.curveToRelative(0.18f, -0.38f, 0.01f, -0.82f, -0.36f, -1.0f);
        r12.lineToRelative(-3.92f, -1.83f);
        r12.curveToRelative(-0.38f, -0.18f, -0.83f, -0.1f, -1.13f, 0.2f);
        r12.lineTo(13.78f, 4.4f);
        r12.curveTo(13.6f, 4.16f, 13.32f, 4.0f, 13.0f, 4.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineTo(8.82f);
        r12.curveTo(8.4f, 4.84f, 7.3f, 4.0f, 6.0f, 4.0f);
        r12.curveTo(4.34f, 4.0f, 3.0f, 5.34f, 3.0f, 7.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.6f, 2.05f, 1.48f, 2.58f);
        r12.lineTo(7.08f, 18.0f);
        r12.horizontalLineTo(6.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineToRelative(13.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.horizontalLineToRelative(-1.62f);
        r12.lineTo(8.41f, 8.77f);
        r12.curveTo(8.58f, 8.53f, 8.72f, 8.28f, 8.82f, 8.0f);
        r12.horizontalLineTo(12.0f);
        r12.verticalLineToRelative(1.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.curveToRelative(0.32f, 0.0f, 0.6f, -0.16f, 0.78f, -0.4f);
        r12.lineToRelative(1.74f, 1.74f);
        r12.curveToRelative(0.3f, 0.3f, 0.75f, 0.38f, 1.13f, 0.2f);
        r12.lineToRelative(3.92f, -1.83f);
        r12.curveToRelative(0.38f, -0.18f, 0.54f, -0.62f, 0.36f, -1.0f);
        r12.curveTo(20.75f, 8.34f, 20.31f, 8.17f, 19.93f, 8.35f);
        r12.close();
        r12.moveTo(6.0f, 8.0f);
        r12.curveTo(5.45f, 8.0f, 5.0f, 7.55f, 5.0f, 7.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r12.curveTo(7.0f, 7.55f, 6.55f, 8.0f, 6.0f, 8.0f);
        r12.close();
        r12.moveTo(11.11f, 18.0f);
        r12.horizontalLineTo(9.17f);
        r12.lineToRelative(-2.46f, -8.0f);
        r12.horizontalLineToRelative(0.1f);
        r12.lineTo(11.11f, 18.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _precisionManufacturing = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
