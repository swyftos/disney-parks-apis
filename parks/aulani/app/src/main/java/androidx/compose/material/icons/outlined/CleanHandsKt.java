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

/* JADX INFO: compiled from: CleanHands.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_cleanHands", "Landroidx/compose/ui/graphics/vector/ImageVector;", "CleanHands", "Landroidx/compose/material/icons/Icons$Outlined;", "getCleanHands", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CleanHandsKt {
    private static ImageVector _cleanHands;

    static {
    }

    public static final ImageVector getCleanHands(Icons.Outlined r19) {
        ImageVector r0 = _cleanHands;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.CleanHands", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(16.99f, 5.0f);
        r12.lineToRelative(0.63f, 1.37f);
        r12.lineTo(18.99f, 7.0f);
        r12.lineToRelative(-1.37f, 0.63f);
        r12.lineTo(16.99f, 9.0f);
        r12.lineToRelative(-0.63f, -1.37f);
        r12.lineTo(14.99f, 7.0f);
        r12.lineToRelative(1.37f, -0.63f);
        r12.lineTo(16.99f, 5.0f);
        r12.moveTo(20.0f, 14.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.curveToRelative(0.0f, -1.1f, -2.0f, -4.0f, -2.0f, -4.0f);
        r12.reflectiveCurveToRelative(-2.0f, 2.9f, -2.0f, 4.0f);
        r12.curveTo(18.0f, 13.1f, 18.9f, 14.0f, 20.0f, 14.0f);
        r12.close();
        r12.moveTo(11.0f, 6.1f);
        r12.verticalLineTo(4.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.curveToRelative(0.57f, 0.0f, 1.1f, 0.17f, 1.55f, 0.45f);
        r12.lineToRelative(1.43f, -1.43f);
        r12.curveTo(15.15f, 2.39f, 14.13f, 2.0f, 13.0f, 2.0f);
        r12.curveToRelative(-1.47f, 0.0f, -5.44f, 0.0f, -5.5f, 0.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineTo(9.0f);
        r12.verticalLineToRelative(2.11f);
        r12.curveTo(7.22f, 6.48f, 5.8f, 7.79f, 5.25f, 9.5f);
        r12.horizontalLineToRelative(2.16f);
        r12.curveTo(7.94f, 8.61f, 8.89f, 8.0f, 10.0f, 8.0f);
        r12.curveToRelative(1.62f, 0.0f, 2.94f, 1.29f, 2.99f, 2.9f);
        r12.lineTo(15.0f, 11.65f);
        r12.verticalLineTo(11.0f);
        r12.curveTo(15.0f, 8.58f, 13.28f, 6.56f, 11.0f, 6.1f);
        r12.close();
        r12.moveTo(22.0f, 19.0f);
        r12.verticalLineToRelative(1.0f);
        r12.lineToRelative(-8.0f, 2.5f);
        r12.lineToRelative(-7.0f, -1.94f);
        r12.verticalLineTo(22.0f);
        r12.horizontalLineTo(1.0f);
        r12.verticalLineTo(11.0f);
        r12.horizontalLineToRelative(7.97f);
        r12.lineToRelative(6.16f, 2.3f);
        r12.curveTo(16.25f, 13.72f, 17.0f, 14.8f, 17.0f, 16.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.curveTo(20.66f, 16.0f, 22.0f, 17.34f, 22.0f, 19.0f);
        r12.close();
        r12.moveTo(5.0f, 20.0f);
        r12.verticalLineToRelative(-7.0f);
        r12.horizontalLineTo(3.0f);
        r12.verticalLineToRelative(7.0f);
        r12.horizontalLineTo(5.0f);
        r12.close();
        r12.moveTo(19.9f, 18.57f);
        r12.curveToRelative(-0.16f, -0.33f, -0.51f, -0.56f, -0.9f, -0.56f);
        r12.horizontalLineToRelative(-5.35f);
        r12.curveToRelative(-0.54f, 0.0f, -1.07f, -0.09f, -1.58f, -0.26f);
        r12.lineToRelative(-2.38f, -0.79f);
        r12.lineToRelative(0.63f, -1.9f);
        r12.lineToRelative(2.38f, 0.79f);
        r12.curveTo(13.01f, 15.95f, 15.0f, 16.0f, 15.0f, 16.0f);
        r12.curveToRelative(0.0f, -0.37f, -0.23f, -0.7f, -0.57f, -0.83f);
        r12.lineTo(8.61f, 13.0f);
        r12.horizontalLineTo(7.0f);
        r12.verticalLineToRelative(5.48f);
        r12.lineToRelative(6.97f, 1.93f);
        r12.lineTo(19.9f, 18.57f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _cleanHands = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
