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

/* JADX INFO: compiled from: AdsClick.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_adsClick", "Landroidx/compose/ui/graphics/vector/ImageVector;", "AdsClick", "Landroidx/compose/material/icons/Icons$Rounded;", "getAdsClick", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AdsClickKt {
    private static ImageVector _adsClick;

    static {
    }

    public static final ImageVector getAdsClick(Icons.Rounded r19) {
        ImageVector r0 = _adsClick;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.AdsClick", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(11.71f, 17.99f);
        r12.curveTo(8.53f, 17.84f, 6.0f, 15.22f, 6.0f, 12.0f);
        r12.curveToRelative(0.0f, -3.31f, 2.69f, -6.0f, 6.0f, -6.0f);
        r12.curveToRelative(3.22f, 0.0f, 5.84f, 2.53f, 5.99f, 5.71f);
        r12.lineToRelative(-2.1f, -0.63f);
        r12.curveTo(15.48f, 9.31f, 13.89f, 8.0f, 12.0f, 8.0f);
        r12.curveToRelative(-2.21f, 0.0f, -4.0f, 1.79f, -4.0f, 4.0f);
        r12.curveToRelative(0.0f, 1.89f, 1.31f, 3.48f, 3.08f, 3.89f);
        r12.lineTo(11.71f, 17.99f);
        r12.close();
        r12.moveTo(22.0f, 12.0f);
        r12.curveToRelative(0.0f, 0.3f, -0.01f, 0.6f, -0.04f, 0.9f);
        r12.lineToRelative(-1.97f, -0.59f);
        r12.curveTo(20.0f, 12.21f, 20.0f, 12.1f, 20.0f, 12.0f);
        r12.curveToRelative(0.0f, -4.42f, -3.58f, -8.0f, -8.0f, -8.0f);
        r12.reflectiveCurveToRelative(-8.0f, 3.58f, -8.0f, 8.0f);
        r12.reflectiveCurveToRelative(3.58f, 8.0f, 8.0f, 8.0f);
        r12.curveToRelative(0.1f, 0.0f, 0.21f, 0.0f, 0.31f, -0.01f);
        r12.lineToRelative(0.59f, 1.97f);
        r12.curveTo(12.6f, 21.99f, 12.3f, 22.0f, 12.0f, 22.0f);
        r12.curveTo(6.48f, 22.0f, 2.0f, 17.52f, 2.0f, 12.0f);
        r12.curveTo(2.0f, 6.48f, 6.48f, 2.0f, 12.0f, 2.0f);
        r12.reflectiveCurveTo(22.0f, 6.48f, 22.0f, 12.0f);
        r12.close();
        r12.moveTo(18.23f, 16.26f);
        r12.lineToRelative(2.27f, -0.76f);
        r12.curveToRelative(0.46f, -0.15f, 0.45f, -0.81f, -0.01f, -0.95f);
        r12.lineToRelative(-7.6f, -2.28f);
        r12.curveToRelative(-0.38f, -0.11f, -0.74f, 0.24f, -0.62f, 0.62f);
        r12.lineToRelative(2.28f, 7.6f);
        r12.curveToRelative(0.14f, 0.47f, 0.8f, 0.48f, 0.95f, 0.01f);
        r12.lineToRelative(0.76f, -2.27f);
        r12.lineToRelative(3.91f, 3.91f);
        r12.curveToRelative(0.2f, 0.2f, 0.51f, 0.2f, 0.71f, 0.0f);
        r12.lineToRelative(1.27f, -1.27f);
        r12.curveToRelative(0.2f, -0.2f, 0.2f, -0.51f, 0.0f, -0.71f);
        r12.lineTo(18.23f, 16.26f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _adsClick = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
