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

/* JADX INFO: compiled from: SatelliteAlt.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_satelliteAlt", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SatelliteAlt", "Landroidx/compose/material/icons/Icons$Outlined;", "getSatelliteAlt", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SatelliteAltKt {
    private static ImageVector _satelliteAlt;

    static {
    }

    public static final ImageVector getSatelliteAlt(Icons.Outlined r19) {
        ImageVector r0 = _satelliteAlt;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.SatelliteAlt", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.0f, 14.0f);
        r12.lineToRelative(2.0f, 0.0f);
        r12.curveToRelative(0.0f, 4.97f, -4.03f, 9.0f, -9.0f, 9.0f);
        r12.lineToRelative(0.0f, -2.0f);
        r12.curveTo(17.87f, 21.0f, 21.0f, 17.87f, 21.0f, 14.0f);
        r12.close();
        r12.moveTo(14.0f, 17.0f);
        r12.lineToRelative(0.0f, 2.0f);
        r12.curveToRelative(2.76f, 0.0f, 5.0f, -2.24f, 5.0f, -5.0f);
        r12.lineToRelative(-2.0f, 0.0f);
        r12.curveTo(17.0f, 15.66f, 15.66f, 17.0f, 14.0f, 17.0f);
        r12.close();
        r12.moveTo(18.26f, 0.59f);
        r12.lineToRelative(3.54f, 3.54f);
        r12.curveToRelative(0.78f, 0.78f, 0.78f, 2.05f, 0.0f, 2.83f);
        r12.lineToRelative(-3.18f, 3.18f);
        r12.curveToRelative(-0.78f, 0.78f, -2.05f, 0.78f, -2.83f, 0.0f);
        r12.lineToRelative(-1.24f, -1.24f);
        r12.lineTo(13.84f, 9.6f);
        r12.lineToRelative(1.24f, 1.24f);
        r12.curveToRelative(0.78f, 0.78f, 0.78f, 2.05f, 0.0f, 2.83f);
        r12.lineToRelative(-1.41f, 1.41f);
        r12.curveToRelative(-0.78f, 0.78f, -2.05f, 0.78f, -2.83f, 0.0f);
        r12.lineTo(9.6f, 13.84f);
        r12.lineToRelative(-0.71f, 0.71f);
        r12.lineToRelative(1.24f, 1.24f);
        r12.curveToRelative(0.78f, 0.78f, 0.78f, 2.05f, 0.0f, 2.83f);
        r12.lineTo(6.95f, 21.8f);
        r12.curveToRelative(-0.78f, 0.78f, -2.05f, 0.78f, -2.83f, 0.0f);
        r12.lineToRelative(-3.54f, -3.54f);
        r12.curveToRelative(-0.78f, -0.78f, -0.78f, -2.05f, 0.0f, -2.83f);
        r12.lineToRelative(3.18f, -3.18f);
        r12.curveToRelative(0.78f, -0.78f, 2.05f, -0.78f, 2.83f, 0.0f);
        r12.lineToRelative(1.24f, 1.24f);
        r12.lineToRelative(0.71f, -0.71f);
        r12.lineTo(7.3f, 11.55f);
        r12.curveToRelative(-0.78f, -0.78f, -0.78f, -2.05f, 0.0f, -2.83f);
        r12.lineTo(8.72f, 7.3f);
        r12.curveToRelative(0.78f, -0.78f, 2.05f, -0.78f, 2.83f, 0.0f);
        r12.lineToRelative(1.24f, 1.24f);
        r12.lineToRelative(0.71f, -0.71f);
        r12.lineTo(12.25f, 6.6f);
        r12.curveToRelative(-0.78f, -0.78f, -0.78f, -2.05f, 0.0f, -2.83f);
        r12.lineToRelative(3.18f, -3.18f);
        r12.curveTo(16.22f, -0.2f, 17.48f, -0.2f, 18.26f, 0.59f);
        r12.close();
        r12.moveTo(3.06f, 15.79f);
        r12.lineTo(2.0f, 16.85f);
        r12.lineToRelative(3.54f, 3.54f);
        r12.lineToRelative(1.06f, -1.06f);
        r12.lineTo(3.06f, 15.79f);
        r12.close();
        r12.moveTo(5.18f, 13.67f);
        r12.lineToRelative(-1.06f, 1.06f);
        r12.lineToRelative(3.54f, 3.54f);
        r12.lineToRelative(1.06f, -1.06f);
        r12.lineTo(5.18f, 13.67f);
        r12.close();
        r12.moveTo(10.13f, 8.72f);
        r12.lineToRelative(-1.41f, 1.41f);
        r12.lineToRelative(3.54f, 3.54f);
        r12.lineToRelative(1.41f, -1.41f);
        r12.lineTo(10.13f, 8.72f);
        r12.close();
        r12.moveTo(14.73f, 4.12f);
        r12.lineToRelative(-1.06f, 1.06f);
        r12.lineToRelative(3.54f, 3.54f);
        r12.lineToRelative(1.06f, -1.06f);
        r12.lineTo(14.73f, 4.12f);
        r12.close();
        r12.moveTo(16.85f, 2.0f);
        r12.lineToRelative(-1.06f, 1.06f);
        r12.lineToRelative(3.54f, 3.54f);
        r12.lineToRelative(1.06f, -1.06f);
        r12.lineTo(16.85f, 2.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _satelliteAlt = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
