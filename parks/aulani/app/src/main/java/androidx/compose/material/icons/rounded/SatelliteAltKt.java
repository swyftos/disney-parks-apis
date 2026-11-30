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

/* JADX INFO: compiled from: SatelliteAlt.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_satelliteAlt", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SatelliteAlt", "Landroidx/compose/material/icons/Icons$Rounded;", "getSatelliteAlt", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SatelliteAltKt {
    private static ImageVector _satelliteAlt;

    static {
    }

    public static final ImageVector getSatelliteAlt(Icons.Rounded r19) {
        ImageVector r0 = _satelliteAlt;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.SatelliteAlt", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.95f, 14.88f);
        r12.curveToRelative(-0.4f, 3.18f, -2.89f, 5.67f, -6.07f, 6.07f);
        r12.curveTo(14.37f, 21.01f, 14.0f, 21.44f, 14.0f, 21.94f);
        r12.curveToRelative(0.0f, 0.04f, 0.0f, 0.08f, 0.01f, 0.12f);
        r12.curveToRelative(0.07f, 0.55f, 0.57f, 0.94f, 1.12f, 0.87f);
        r12.curveToRelative(4.09f, -0.51f, 7.3f, -3.72f, 7.81f, -7.81f);
        r12.curveToRelative(0.06f, -0.55f, -0.33f, -1.05f, -0.88f, -1.11f);
        r12.curveTo(21.51f, 13.94f, 21.01f, 14.33f, 20.95f, 14.88f);
        r12.close();
        r12.moveTo(18.84f, 15.26f);
        r12.curveToRelative(0.14f, -0.53f, -0.18f, -1.08f, -0.72f, -1.22f);
        r12.curveToRelative(-0.54f, -0.14f, -1.08f, 0.18f, -1.22f, 0.72f);
        r12.curveToRelative(-0.27f, 1.05f, -1.09f, 1.87f, -2.15f, 2.15f);
        r12.curveTo(14.3f, 17.03f, 14.0f, 17.43f, 14.0f, 17.88f);
        r12.curveToRelative(0.0f, 0.08f, 0.01f, 0.17f, 0.03f, 0.25f);
        r12.curveToRelative(0.14f, 0.53f, 0.69f, 0.85f, 1.22f, 0.72f);
        r12.curveTo(17.02f, 18.38f, 18.39f, 17.01f, 18.84f, 15.26f);
        r12.close();
        r12.moveTo(21.8f, 4.12f);
        r12.lineToRelative(-3.54f, -3.54f);
        r12.curveToRelative(-0.78f, -0.78f, -2.05f, -0.78f, -2.83f, 0.0f);
        r12.lineToRelative(-3.18f, 3.18f);
        r12.curveToRelative(-0.78f, 0.78f, -0.78f, 2.05f, 0.0f, 2.83f);
        r12.lineToRelative(1.24f, 1.24f);
        r12.lineToRelative(-0.71f, 0.71f);
        r12.lineTo(11.55f, 7.3f);
        r12.curveToRelative(-0.78f, -0.78f, -2.05f, -0.78f, -2.83f, 0.0f);
        r12.lineTo(7.3f, 8.72f);
        r12.curveToRelative(-0.78f, 0.78f, -0.78f, 2.05f, 0.0f, 2.83f);
        r12.lineToRelative(1.24f, 1.24f);
        r12.lineToRelative(-0.71f, 0.71f);
        r12.lineTo(6.6f, 12.25f);
        r12.curveToRelative(-0.78f, -0.78f, -2.05f, -0.78f, -2.83f, 0.0f);
        r12.lineToRelative(-3.18f, 3.18f);
        r12.curveToRelative(-0.78f, 0.78f, -0.78f, 2.05f, 0.0f, 2.83f);
        r12.lineToRelative(3.54f, 3.54f);
        r12.curveToRelative(0.78f, 0.78f, 2.05f, 0.78f, 2.83f, 0.0f);
        r12.lineToRelative(3.18f, -3.18f);
        r12.curveToRelative(0.78f, -0.78f, 0.78f, -2.05f, 0.0f, -2.83f);
        r12.lineToRelative(-1.24f, -1.24f);
        r12.lineToRelative(0.71f, -0.71f);
        r12.lineToRelative(1.24f, 1.24f);
        r12.curveToRelative(0.78f, 0.78f, 2.05f, 0.78f, 2.83f, 0.0f);
        r12.lineToRelative(1.41f, -1.41f);
        r12.curveToRelative(0.78f, -0.78f, 0.78f, -2.05f, 0.0f, -2.83f);
        r12.lineTo(13.84f, 9.6f);
        r12.lineToRelative(0.71f, -0.71f);
        r12.lineToRelative(1.24f, 1.24f);
        r12.curveToRelative(0.78f, 0.78f, 2.05f, 0.78f, 2.83f, 0.0f);
        r12.lineToRelative(3.18f, -3.18f);
        r12.curveTo(22.58f, 6.17f, 22.58f, 4.9f, 21.8f, 4.12f);
        r12.close();
        r12.moveTo(5.54f, 20.38f);
        r12.lineTo(2.0f, 16.85f);
        r12.lineToRelative(1.06f, -1.06f);
        r12.lineToRelative(3.54f, 3.54f);
        r12.lineTo(5.54f, 20.38f);
        r12.close();
        r12.moveTo(7.66f, 18.26f);
        r12.lineToRelative(-3.54f, -3.54f);
        r12.lineToRelative(1.06f, -1.06f);
        r12.lineToRelative(3.54f, 3.54f);
        r12.lineTo(7.66f, 18.26f);
        r12.close();
        r12.moveTo(17.2f, 8.72f);
        r12.lineToRelative(-3.54f, -3.54f);
        r12.lineToRelative(1.06f, -1.06f);
        r12.lineToRelative(3.54f, 3.54f);
        r12.lineTo(17.2f, 8.72f);
        r12.close();
        r12.moveTo(19.32f, 6.6f);
        r12.lineToRelative(-3.54f, -3.54f);
        r12.lineTo(16.85f, 2.0f);
        r12.lineToRelative(3.54f, 3.54f);
        r12.lineTo(19.32f, 6.6f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _satelliteAlt = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
