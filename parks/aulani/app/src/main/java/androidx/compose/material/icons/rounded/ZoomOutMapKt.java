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

/* JADX INFO: compiled from: ZoomOutMap.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_zoomOutMap", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ZoomOutMap", "Landroidx/compose/material/icons/Icons$Rounded;", "getZoomOutMap", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ZoomOutMapKt {
    private static ImageVector _zoomOutMap;

    static {
    }

    public static final ImageVector getZoomOutMap(Icons.Rounded r19) {
        ImageVector r0 = _zoomOutMap;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.ZoomOutMap", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(15.85f, 3.85f);
        r12.lineTo(17.3f, 5.3f);
        r12.lineToRelative(-2.18f, 2.16f);
        r12.curveToRelative(-0.39f, 0.39f, -0.39f, 1.03f, 0.0f, 1.42f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.39f, 0.39f, 1.03f, 0.39f, 1.42f, 0.0f);
        r12.lineTo(18.7f, 6.7f);
        r12.lineToRelative(1.45f, 1.45f);
        r12.curveTo(20.46f, 8.46f, 21.0f, 8.24f, 21.0f, 7.79f);
        r12.verticalLineTo(3.5f);
        r12.curveTo(21.0f, 3.22f, 20.78f, 3.0f, 20.5f, 3.0f);
        r12.horizontalLineToRelative(-4.29f);
        r12.curveTo(15.76f, 3.0f, 15.54f, 3.54f, 15.85f, 3.85f);
        r12.close();
        r12.moveTo(3.85f, 8.15f);
        r12.lineTo(5.3f, 6.7f);
        r12.lineToRelative(2.16f, 2.18f);
        r12.curveToRelative(0.39f, 0.39f, 1.03f, 0.39f, 1.42f, 0.0f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.39f, -0.39f, 0.39f, -1.03f, 0.0f, -1.42f);
        r12.lineTo(6.7f, 5.3f);
        r12.lineToRelative(1.45f, -1.45f);
        r12.curveTo(8.46f, 3.54f, 8.24f, 3.0f, 7.79f, 3.0f);
        r12.horizontalLineTo(3.5f);
        r12.curveTo(3.22f, 3.0f, 3.0f, 3.22f, 3.0f, 3.5f);
        r12.verticalLineToRelative(4.29f);
        r12.curveTo(3.0f, 8.24f, 3.54f, 8.46f, 3.85f, 8.15f);
        r12.close();
        r12.moveTo(8.15f, 20.15f);
        r12.lineTo(6.7f, 18.7f);
        r12.lineToRelative(2.18f, -2.16f);
        r12.curveToRelative(0.39f, -0.39f, 0.39f, -1.03f, 0.0f, -1.42f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(-0.39f, -0.39f, -1.03f, -0.39f, -1.42f, 0.0f);
        r12.lineTo(5.3f, 17.3f);
        r12.lineToRelative(-1.45f, -1.45f);
        r12.curveTo(3.54f, 15.54f, 3.0f, 15.76f, 3.0f, 16.21f);
        r12.verticalLineToRelative(4.29f);
        r12.curveTo(3.0f, 20.78f, 3.22f, 21.0f, 3.5f, 21.0f);
        r12.horizontalLineToRelative(4.29f);
        r12.curveTo(8.24f, 21.0f, 8.46f, 20.46f, 8.15f, 20.15f);
        r12.close();
        r12.moveTo(20.15f, 15.85f);
        r12.lineTo(18.7f, 17.3f);
        r12.lineToRelative(-2.16f, -2.18f);
        r12.curveToRelative(-0.39f, -0.39f, -1.03f, -0.39f, -1.42f, 0.0f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(-0.39f, 0.39f, -0.39f, 1.03f, 0.0f, 1.42f);
        r12.lineToRelative(2.18f, 2.16f);
        r12.lineToRelative(-1.45f, 1.45f);
        r12.curveTo(15.54f, 20.46f, 15.76f, 21.0f, 16.21f, 21.0f);
        r12.horizontalLineToRelative(4.29f);
        r12.curveToRelative(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
        r12.verticalLineToRelative(-4.29f);
        r12.curveTo(21.0f, 15.76f, 20.46f, 15.54f, 20.15f, 15.85f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _zoomOutMap = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
