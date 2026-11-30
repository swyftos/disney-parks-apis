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

/* JADX INFO: compiled from: SocialDistance.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_socialDistance", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SocialDistance", "Landroidx/compose/material/icons/Icons$Outlined;", "getSocialDistance", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SocialDistanceKt {
    private static ImageVector _socialDistance;

    static {
    }

    public static final ImageVector getSocialDistance(Icons.Outlined r19) {
        ImageVector r0 = _socialDistance;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.SocialDistance", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(4.0f, 5.0f);
        r12.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(2.0f, 0.9f, 2.0f, 2.0f);
        r12.curveToRelative(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        r12.reflectiveCurveTo(4.0f, 6.1f, 4.0f, 5.0f);
        r12.close();
        r12.moveTo(8.78f, 8.58f);
        r12.curveTo(7.93f, 8.21f, 6.99f, 8.0f, 6.0f, 8.0f);
        r12.reflectiveCurveTo(4.07f, 8.21f, 3.22f, 8.58f);
        r12.curveTo(2.48f, 8.9f, 2.0f, 9.62f, 2.0f, 10.43f);
        r12.lineTo(2.0f, 11.0f);
        r12.horizontalLineToRelative(8.0f);
        r12.lineToRelative(0.0f, -0.57f);
        r12.curveTo(10.0f, 9.62f, 9.52f, 8.9f, 8.78f, 8.58f);
        r12.close();
        r12.moveTo(18.0f, 7.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-2.0f, 0.9f, -2.0f, 2.0f);
        r12.curveTo(16.0f, 6.1f, 16.9f, 7.0f, 18.0f, 7.0f);
        r12.close();
        r12.moveTo(20.78f, 8.58f);
        r12.curveTo(19.93f, 8.21f, 18.99f, 8.0f, 18.0f, 8.0f);
        r12.curveToRelative(-0.99f, 0.0f, -1.93f, 0.21f, -2.78f, 0.58f);
        r12.curveTo(14.48f, 8.9f, 14.0f, 9.62f, 14.0f, 10.43f);
        r12.lineTo(14.0f, 11.0f);
        r12.horizontalLineToRelative(8.0f);
        r12.lineToRelative(0.0f, -0.57f);
        r12.curveTo(22.0f, 9.62f, 21.52f, 8.9f, 20.78f, 8.58f);
        r12.close();
        r12.moveTo(18.01f, 13.01f);
        r12.lineToRelative(-1.41f, 1.41f);
        r12.lineTo(18.17f, 16.0f);
        r12.horizontalLineTo(5.83f);
        r12.lineToRelative(1.58f, -1.59f);
        r12.lineToRelative(-1.41f, -1.41f);
        r12.lineTo(2.0f, 17.0f);
        r12.lineToRelative(3.99f, 3.99f);
        r12.lineToRelative(1.41f, -1.41f);
        r12.lineTo(5.83f, 18.0f);
        r12.horizontalLineToRelative(12.34f);
        r12.lineToRelative(-1.58f, 1.58f);
        r12.lineToRelative(1.41f, 1.41f);
        r12.lineTo(22.0f, 17.0f);
        r12.lineTo(18.01f, 13.01f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _socialDistance = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
