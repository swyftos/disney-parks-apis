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

/* JADX INFO: compiled from: WbAuto.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_wbAuto", "Landroidx/compose/ui/graphics/vector/ImageVector;", "WbAuto", "Landroidx/compose/material/icons/Icons$Rounded;", "getWbAuto", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class WbAutoKt {
    private static ImageVector _wbAuto;

    static {
    }

    public static final ImageVector getWbAuto(Icons.Rounded r19) {
        ImageVector r0 = _wbAuto;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.WbAuto", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(6.85f, 12.65f);
        r12.horizontalLineToRelative(2.3f);
        r12.lineTo(8.0f, 9.0f);
        r12.close();
        r12.moveTo(22.72f, 7.0f);
        r12.curveToRelative(-0.42f, 0.0f, -0.77f, 0.3f, -0.85f, 0.7f);
        r12.lineToRelative(-1.07f, 5.59f);
        r12.lineToRelative(-1.31f, -5.51f);
        r12.curveToRelative(-0.11f, -0.46f, -0.52f, -0.78f, -0.99f, -0.78f);
        r12.reflectiveCurveToRelative(-0.88f, 0.32f, -0.98f, 0.78f);
        r12.lineToRelative(-1.31f, 5.51f);
        r12.lineToRelative(-1.07f, -5.59f);
        r12.curveToRelative(-0.08f, -0.4f, -0.44f, -0.7f, -0.85f, -0.7f);
        r12.curveToRelative(-0.01f, 0.0f, -0.03f, 0.01f, -0.04f, 0.01f);
        r12.curveTo(12.78f, 5.18f, 10.53f, 4.0f, 8.0f, 4.0f);
        r12.curveToRelative(-4.42f, 0.0f, -8.0f, 3.58f, -8.0f, 8.0f);
        r12.reflectiveCurveToRelative(3.58f, 8.0f, 8.0f, 8.0f);
        r12.curveToRelative(3.17f, 0.0f, 5.9f, -1.85f, 7.2f, -4.52f);
        r12.curveToRelative(0.2f, 0.32f, 0.55f, 0.52f, 0.94f, 0.52f);
        r12.curveToRelative(0.51f, 0.0f, 0.95f, -0.35f, 1.07f, -0.84f);
        r12.lineTo(18.5f, 9.9f);
        r12.lineToRelative(1.29f, 5.26f);
        r12.curveToRelative(0.12f, 0.49f, 0.57f, 0.84f, 1.07f, 0.84f);
        r12.curveToRelative(0.52f, 0.0f, 0.96f, -0.36f, 1.08f, -0.86f);
        r12.lineToRelative(1.61f, -7.08f);
        r12.curveToRelative(0.13f, -0.54f, -0.28f, -1.06f, -0.83f, -1.06f);
        r12.close();
        r12.moveTo(10.93f, 16.0f);
        r12.curveToRelative(-0.38f, 0.0f, -0.72f, -0.24f, -0.84f, -0.6f);
        r12.lineTo(9.6f, 14.0f);
        r12.lineTo(6.4f, 14.0f);
        r12.lineToRelative(-0.49f, 1.4f);
        r12.curveToRelative(-0.13f, 0.36f, -0.46f, 0.6f, -0.84f, 0.6f);
        r12.curveToRelative(-0.62f, 0.0f, -1.05f, -0.61f, -0.84f, -1.19f);
        r12.lineToRelative(2.44f, -6.86f);
        r12.curveTo(6.87f, 7.38f, 7.4f, 7.0f, 8.0f, 7.0f);
        r12.reflectiveCurveToRelative(1.13f, 0.38f, 1.34f, 0.94f);
        r12.lineToRelative(2.44f, 6.86f);
        r12.curveToRelative(0.2f, 0.59f, -0.23f, 1.2f, -0.85f, 1.2f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _wbAuto = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
