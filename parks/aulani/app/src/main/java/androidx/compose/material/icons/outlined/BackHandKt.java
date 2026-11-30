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

/* JADX INFO: compiled from: BackHand.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_backHand", "Landroidx/compose/ui/graphics/vector/ImageVector;", "BackHand", "Landroidx/compose/material/icons/Icons$Outlined;", "getBackHand", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BackHandKt {
    private static ImageVector _backHand;

    static {
    }

    public static final ImageVector getBackHand(Icons.Outlined r19) {
        ImageVector r0 = _backHand;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.BackHand", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.0f, 7.0f);
        r12.curveToRelative(0.0f, -1.38f, -1.12f, -2.5f, -2.5f, -2.5f);
        r12.curveToRelative(-0.17f, 0.0f, -0.34f, 0.02f, -0.5f, 0.05f);
        r12.verticalLineTo(4.0f);
        r12.curveToRelative(0.0f, -1.38f, -1.12f, -2.5f, -2.5f, -2.5f);
        r12.curveToRelative(-0.23f, 0.0f, -0.46f, 0.03f, -0.67f, 0.09f);
        r12.curveTo(14.46f, 0.66f, 13.56f, 0.0f, 12.5f, 0.0f);
        r12.curveToRelative(-1.23f, 0.0f, -2.25f, 0.89f, -2.46f, 2.06f);
        r12.curveTo(9.87f, 2.02f, 9.69f, 2.0f, 9.5f, 2.0f);
        r12.curveTo(8.12f, 2.0f, 7.0f, 3.12f, 7.0f, 4.5f);
        r12.verticalLineToRelative(5.89f);
        r12.curveToRelative(-0.34f, -0.31f, -0.76f, -0.54f, -1.22f, -0.66f);
        r12.lineTo(5.01f, 9.52f);
        r12.curveToRelative(-0.83f, -0.23f, -1.7f, 0.09f, -2.19f, 0.83f);
        r12.curveToRelative(-0.38f, 0.57f, -0.4f, 1.31f, -0.15f, 1.95f);
        r12.lineToRelative(2.56f, 6.43f);
        r12.curveTo(6.49f, 21.91f, 9.57f, 24.0f, 13.0f, 24.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(4.42f, 0.0f, 8.0f, -3.58f, 8.0f, -8.0f);
        r12.verticalLineTo(7.0f);
        r12.close();
        r12.moveTo(19.0f, 16.0f);
        r12.curveToRelative(0.0f, 3.31f, -2.69f, 6.0f, -6.0f, 6.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(-2.61f, 0.0f, -4.95f, -1.59f, -5.91f, -4.01f);
        r12.lineToRelative(-2.6f, -6.54f);
        r12.lineToRelative(0.53f, 0.14f);
        r12.curveToRelative(0.46f, 0.12f, 0.83f, 0.46f, 1.0f, 0.9f);
        r12.lineTo(7.0f, 15.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(4.5f);
        r12.curveTo(9.0f, 4.22f, 9.22f, 4.0f, 9.5f, 4.0f);
        r12.reflectiveCurveTo(10.0f, 4.22f, 10.0f, 4.5f);
        r12.verticalLineTo(12.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(2.5f);
        r12.curveTo(12.0f, 2.22f, 12.22f, 2.0f, 12.5f, 2.0f);
        r12.reflectiveCurveTo(13.0f, 2.22f, 13.0f, 2.5f);
        r12.verticalLineTo(12.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(4.0f);
        r12.curveToRelative(0.0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f);
        r12.reflectiveCurveTo(16.0f, 3.72f, 16.0f, 4.0f);
        r12.verticalLineToRelative(8.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(7.0f);
        r12.curveToRelative(0.0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f);
        r12.reflectiveCurveTo(19.0f, 6.72f, 19.0f, 7.0f);
        r12.lineTo(19.0f, 16.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _backHand = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
