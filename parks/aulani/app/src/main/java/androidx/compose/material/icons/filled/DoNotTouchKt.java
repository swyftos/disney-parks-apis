package androidx.compose.material.icons.filled;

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

/* JADX INFO: compiled from: DoNotTouch.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_doNotTouch", "Landroidx/compose/ui/graphics/vector/ImageVector;", "DoNotTouch", "Landroidx/compose/material/icons/Icons$Filled;", "getDoNotTouch", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DoNotTouchKt {
    private static ImageVector _doNotTouch;

    static {
    }

    public static final ImageVector getDoNotTouch(Icons.Filled r19) {
        ImageVector r0 = _doNotTouch;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.DoNotTouch", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(13.0f, 10.17f);
        r12.lineToRelative(-2.5f, -2.5f);
        r12.verticalLineTo(2.25f);
        r12.curveTo(10.5f, 1.56f, 11.06f, 1.0f, 11.75f, 1.0f);
        r12.reflectiveCurveTo(13.0f, 1.56f, 13.0f, 2.25f);
        r12.verticalLineTo(10.17f);
        r12.close();
        r12.moveTo(20.0f, 12.75f);
        r12.verticalLineTo(11.0f);
        r12.verticalLineTo(5.25f);
        r12.curveTo(20.0f, 4.56f, 19.44f, 4.0f, 18.75f, 4.0f);
        r12.reflectiveCurveTo(17.5f, 4.56f, 17.5f, 5.25f);
        r12.verticalLineTo(11.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.verticalLineTo(3.25f);
        r12.curveTo(16.5f, 2.56f, 15.94f, 2.0f, 15.25f, 2.0f);
        r12.reflectiveCurveTo(14.0f, 2.56f, 14.0f, 3.25f);
        r12.verticalLineToRelative(7.92f);
        r12.lineToRelative(6.0f, 6.0f);
        r12.verticalLineTo(12.75f);
        r12.close();
        r12.moveTo(9.5f, 4.25f);
        r12.curveTo(9.5f, 3.56f, 8.94f, 3.0f, 8.25f, 3.0f);
        r12.curveToRelative(-0.67f, 0.0f, -1.2f, 0.53f, -1.24f, 1.18f);
        r12.lineTo(9.5f, 6.67f);
        r12.verticalLineTo(4.25f);
        r12.close();
        r12.moveTo(13.0f, 10.17f);
        r12.lineToRelative(-2.5f, -2.5f);
        r12.verticalLineTo(2.25f);
        r12.curveTo(10.5f, 1.56f, 11.06f, 1.0f, 11.75f, 1.0f);
        r12.reflectiveCurveTo(13.0f, 1.56f, 13.0f, 2.25f);
        r12.verticalLineTo(10.17f);
        r12.close();
        r12.moveTo(20.0f, 12.75f);
        r12.verticalLineTo(11.0f);
        r12.verticalLineTo(5.25f);
        r12.curveTo(20.0f, 4.56f, 19.44f, 4.0f, 18.75f, 4.0f);
        r12.reflectiveCurveTo(17.5f, 4.56f, 17.5f, 5.25f);
        r12.verticalLineTo(11.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.verticalLineTo(3.25f);
        r12.curveTo(16.5f, 2.56f, 15.94f, 2.0f, 15.25f, 2.0f);
        r12.reflectiveCurveTo(14.0f, 2.56f, 14.0f, 3.25f);
        r12.verticalLineToRelative(7.92f);
        r12.lineToRelative(6.0f, 6.0f);
        r12.verticalLineTo(12.75f);
        r12.close();
        r12.moveTo(9.5f, 4.25f);
        r12.curveTo(9.5f, 3.56f, 8.94f, 3.0f, 8.25f, 3.0f);
        r12.curveToRelative(-0.67f, 0.0f, -1.2f, 0.53f, -1.24f, 1.18f);
        r12.lineTo(9.5f, 6.67f);
        r12.verticalLineTo(4.25f);
        r12.close();
        r12.moveTo(21.19f, 21.19f);
        r12.lineTo(2.81f, 2.81f);
        r12.lineTo(1.39f, 4.22f);
        r12.lineToRelative(5.63f, 5.63f);
        r12.lineTo(7.0f, 9.83f);
        r12.verticalLineToRelative(4.3f);
        r12.curveToRelative(-1.11f, -0.64f, -2.58f, -1.47f, -2.6f, -1.48f);
        r12.curveToRelative(-0.17f, -0.09f, -0.34f, -0.14f, -0.54f, -0.14f);
        r12.curveToRelative(-0.26f, 0.0f, -0.5f, 0.09f, -0.7f, 0.26f);
        r12.curveTo(3.12f, 12.78f, 2.0f, 13.88f, 2.0f, 13.88f);
        r12.lineToRelative(6.8f, 7.18f);
        r12.curveToRelative(0.57f, 0.6f, 1.35f, 0.94f, 2.18f, 0.94f);
        r12.horizontalLineTo(17.0f);
        r12.curveToRelative(0.62f, 0.0f, 1.18f, -0.19f, 1.65f, -0.52f);
        r12.lineToRelative(-0.02f, -0.02f);
        r12.lineToRelative(1.15f, 1.15f);
        r12.lineTo(21.19f, 21.19f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _doNotTouch = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
