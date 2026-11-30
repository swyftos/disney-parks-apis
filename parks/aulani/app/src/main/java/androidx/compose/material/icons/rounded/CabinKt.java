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

/* JADX INFO: compiled from: Cabin.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_cabin", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Cabin", "Landroidx/compose/material/icons/Icons$Rounded;", "getCabin", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CabinKt {
    private static ImageVector _cabin;

    static {
    }

    public static final ImageVector getCabin(Icons.Rounded r19) {
        ImageVector r0 = _cabin;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Cabin", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(4.37f, 3.55f);
        r12.curveTo(4.89f, 2.62f, 5.87f, 2.0f, 7.0f, 2.0f);
        r12.curveToRelative(0.38f, 0.0f, 0.72f, -0.22f, 0.89f, -0.53f);
        r12.curveTo(8.04f, 1.16f, 8.39f, 1.0f, 8.73f, 1.0f);
        r12.curveToRelative(0.74f, 0.0f, 1.26f, 0.8f, 0.9f, 1.45f);
        r12.curveTo(9.11f, 3.38f, 8.13f, 4.0f, 7.0f, 4.0f);
        r12.curveTo(6.62f, 4.0f, 6.28f, 4.22f, 6.11f, 4.53f);
        r12.curveTo(5.96f, 4.84f, 5.61f, 5.0f, 5.27f, 5.0f);
        r12.curveTo(4.53f, 5.0f, 4.01f, 4.2f, 4.37f, 3.55f);
        r12.close();
        r12.moveTo(22.39f, 12.19f);
        r12.curveToRelative(-0.34f, 0.44f, -0.96f, 0.52f, -1.4f, 0.19f);
        r12.lineTo(20.0f, 11.62f);
        r12.verticalLineTo(20.0f);
        r12.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r12.horizontalLineTo(5.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.verticalLineToRelative(-8.38f);
        r12.lineToRelative(-0.99f, 0.76f);
        r12.curveToRelative(-0.44f, 0.34f, -1.07f, 0.25f, -1.4f, -0.19f);
        r12.curveToRelative(-0.33f, -0.44f, -0.25f, -1.07f, 0.19f, -1.4f);
        r12.lineTo(4.0f, 9.11f);
        r12.verticalLineTo(7.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r12.verticalLineToRelative(0.58f);
        r12.lineToRelative(5.39f, -4.12f);
        r12.curveToRelative(0.36f, -0.27f, 0.86f, -0.27f, 1.21f, 0.0f);
        r12.lineToRelative(9.6f, 7.33f);
        r12.curveTo(22.64f, 11.13f, 22.73f, 11.76f, 22.39f, 12.19f);
        r12.close();
        r12.moveTo(10.06f, 7.0f);
        r12.horizontalLineToRelative(3.89f);
        r12.lineTo(12.0f, 5.52f);
        r12.lineTo(10.06f, 7.0f);
        r12.close();
        r12.moveTo(6.0f, 10.1f);
        r12.verticalLineTo(11.0f);
        r12.horizontalLineToRelative(12.0f);
        r12.verticalLineToRelative(-0.9f);
        r12.lineTo(16.56f, 9.0f);
        r12.horizontalLineTo(7.44f);
        r12.lineTo(6.0f, 10.1f);
        r12.close();
        r12.moveTo(6.0f, 13.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(12.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineTo(6.0f);
        r12.close();
        r12.moveTo(18.0f, 19.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineTo(6.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineTo(18.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _cabin = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
