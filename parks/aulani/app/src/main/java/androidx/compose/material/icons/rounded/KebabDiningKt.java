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

/* JADX INFO: compiled from: KebabDining.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_kebabDining", "Landroidx/compose/ui/graphics/vector/ImageVector;", "KebabDining", "Landroidx/compose/material/icons/Icons$Rounded;", "getKebabDining", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class KebabDiningKt {
    private static ImageVector _kebabDining;

    static {
    }

    public static final ImageVector getKebabDining(Icons.Rounded r19) {
        ImageVector r0 = _kebabDining;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.KebabDining", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(7.75f, 13.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineTo(8.5f);
        r12.curveToRelative(1.38f, 0.0f, 2.5f, 1.12f, 2.5f, 2.5f);
        r12.curveToRelative(0.0f, 1.38f, -1.12f, 2.5f, -2.5f, 2.5f);
        r12.horizontalLineTo(7.75f);
        r12.verticalLineToRelative(3.25f);
        r12.curveTo(7.75f, 22.66f, 7.41f, 23.0f, 7.0f, 23.0f);
        r12.reflectiveCurveToRelative(-0.75f, -0.34f, -0.75f, -0.75f);
        r12.verticalLineTo(19.0f);
        r12.horizontalLineTo(5.5f);
        r12.curveTo(4.12f, 19.0f, 3.0f, 17.88f, 3.0f, 16.5f);
        r12.curveTo(3.0f, 15.12f, 4.12f, 14.0f, 5.5f, 14.0f);
        r12.horizontalLineToRelative(0.75f);
        r12.verticalLineToRelative(-1.0f);
        r12.horizontalLineTo(4.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.verticalLineTo(9.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.horizontalLineToRelative(2.25f);
        r12.verticalLineTo(7.0f);
        r12.horizontalLineTo(5.5f);
        r12.curveTo(4.12f, 7.0f, 3.0f, 5.88f, 3.0f, 4.5f);
        r12.curveTo(3.0f, 3.12f, 4.12f, 2.0f, 5.5f, 2.0f);
        r12.horizontalLineToRelative(0.75f);
        r12.verticalLineTo(1.75f);
        r12.curveTo(6.25f, 1.34f, 6.59f, 1.0f, 7.0f, 1.0f);
        r12.reflectiveCurveToRelative(0.75f, 0.34f, 0.75f, 0.75f);
        r12.verticalLineTo(2.0f);
        r12.horizontalLineTo(8.5f);
        r12.curveTo(9.88f, 2.0f, 11.0f, 3.12f, 11.0f, 4.5f);
        r12.curveTo(11.0f, 5.88f, 9.88f, 7.0f, 8.5f, 7.0f);
        r12.horizontalLineTo(7.75f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineTo(10.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r12.verticalLineToRelative(3.0f);
        r12.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r12.horizontalLineTo(7.75f);
        r12.close();
        r12.moveTo(17.75f, 13.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineToRelative(0.75f);
        r12.curveToRelative(1.38f, 0.0f, 2.5f, 1.12f, 2.5f, 2.5f);
        r12.curveToRelative(0.0f, 1.38f, -1.12f, 2.5f, -2.5f, 2.5f);
        r12.horizontalLineToRelative(-0.75f);
        r12.verticalLineToRelative(3.25f);
        r12.curveToRelative(0.0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f);
        r12.reflectiveCurveToRelative(-0.75f, -0.34f, -0.75f, -0.75f);
        r12.verticalLineTo(19.0f);
        r12.horizontalLineTo(15.5f);
        r12.curveToRelative(-1.38f, 0.0f, -2.5f, -1.12f, -2.5f, -2.5f);
        r12.curveToRelative(0.0f, -1.38f, 1.12f, -2.5f, 2.5f, -2.5f);
        r12.horizontalLineToRelative(0.75f);
        r12.verticalLineToRelative(-1.0f);
        r12.horizontalLineTo(14.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.verticalLineTo(9.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.horizontalLineToRelative(2.25f);
        r12.verticalLineTo(7.0f);
        r12.horizontalLineTo(15.5f);
        r12.curveTo(14.12f, 7.0f, 13.0f, 5.88f, 13.0f, 4.5f);
        r12.curveTo(13.0f, 3.12f, 14.12f, 2.0f, 15.5f, 2.0f);
        r12.horizontalLineToRelative(0.75f);
        r12.verticalLineTo(1.75f);
        r12.curveTo(16.25f, 1.34f, 16.59f, 1.0f, 17.0f, 1.0f);
        r12.reflectiveCurveToRelative(0.75f, 0.34f, 0.75f, 0.75f);
        r12.verticalLineTo(2.0f);
        r12.horizontalLineToRelative(0.75f);
        r12.curveTo(19.88f, 2.0f, 21.0f, 3.12f, 21.0f, 4.5f);
        r12.curveTo(21.0f, 5.88f, 19.88f, 7.0f, 18.5f, 7.0f);
        r12.horizontalLineToRelative(-0.75f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineTo(20.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r12.verticalLineToRelative(3.0f);
        r12.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r12.horizontalLineTo(17.75f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _kebabDining = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
