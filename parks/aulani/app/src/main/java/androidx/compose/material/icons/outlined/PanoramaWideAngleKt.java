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

/* JADX INFO: compiled from: PanoramaWideAngle.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_panoramaWideAngle", "Landroidx/compose/ui/graphics/vector/ImageVector;", "PanoramaWideAngle", "Landroidx/compose/material/icons/Icons$Outlined;", "getPanoramaWideAngle", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PanoramaWideAngleKt {
    private static ImageVector _panoramaWideAngle;

    static {
    }

    public static final ImageVector getPanoramaWideAngle(Icons.Outlined r19) {
        ImageVector r0 = _panoramaWideAngle;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.PanoramaWideAngle", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 6.0f);
        r12.curveToRelative(2.45f, 0.0f, 4.71f, 0.2f, 7.29f, 0.64f);
        r12.curveToRelative(0.47f, 1.78f, 0.71f, 3.58f, 0.71f, 5.36f);
        r12.reflectiveCurveToRelative(-0.24f, 3.58f, -0.71f, 5.36f);
        r12.curveToRelative(-2.58f, 0.44f, -4.84f, 0.64f, -7.29f, 0.64f);
        r12.reflectiveCurveToRelative(-4.71f, -0.2f, -7.29f, -0.64f);
        r12.curveTo(4.24f, 15.58f, 4.0f, 13.78f, 4.0f, 12.0f);
        r12.reflectiveCurveToRelative(0.24f, -3.58f, 0.71f, -5.36f);
        r12.curveTo(7.29f, 6.2f, 9.55f, 6.0f, 12.0f, 6.0f);
        r12.moveToRelative(0.0f, -2.0f);
        r12.curveToRelative(-2.73f, 0.0f, -5.22f, 0.24f, -7.95f, 0.72f);
        r12.lineToRelative(-0.93f, 0.16f);
        r12.lineToRelative(-0.25f, 0.9f);
        r12.curveTo(2.29f, 7.85f, 2.0f, 9.93f, 2.0f, 12.0f);
        r12.reflectiveCurveToRelative(0.29f, 4.15f, 0.87f, 6.22f);
        r12.lineToRelative(0.25f, 0.89f);
        r12.lineToRelative(0.93f, 0.16f);
        r12.curveToRelative(2.73f, 0.49f, 5.22f, 0.73f, 7.95f, 0.73f);
        r12.reflectiveCurveToRelative(5.22f, -0.24f, 7.95f, -0.72f);
        r12.lineToRelative(0.93f, -0.16f);
        r12.lineToRelative(0.25f, -0.89f);
        r12.curveToRelative(0.58f, -2.08f, 0.87f, -4.16f, 0.87f, -6.23f);
        r12.reflectiveCurveToRelative(-0.29f, -4.15f, -0.87f, -6.22f);
        r12.lineToRelative(-0.25f, -0.89f);
        r12.lineToRelative(-0.93f, -0.16f);
        r12.curveTo(17.22f, 4.24f, 14.73f, 4.0f, 12.0f, 4.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _panoramaWideAngle = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
