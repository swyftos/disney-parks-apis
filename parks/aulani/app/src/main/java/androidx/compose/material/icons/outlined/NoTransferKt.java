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

/* JADX INFO: compiled from: NoTransfer.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_noTransfer", "Landroidx/compose/ui/graphics/vector/ImageVector;", "NoTransfer", "Landroidx/compose/material/icons/Icons$Outlined;", "getNoTransfer", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class NoTransferKt {
    private static ImageVector _noTransfer;

    static {
    }

    public static final ImageVector getNoTransfer(Icons.Outlined r19) {
        ImageVector r0 = _noTransfer;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.NoTransfer", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(8.5f, 13.0f);
        r12.curveToRelative(0.83f, 0.0f, 1.5f, 0.67f, 1.5f, 1.5f);
        r12.reflectiveCurveTo(9.33f, 16.0f, 8.5f, 16.0f);
        r12.reflectiveCurveTo(7.0f, 15.33f, 7.0f, 14.5f);
        r12.reflectiveCurveTo(7.67f, 13.0f, 8.5f, 13.0f);
        r12.close();
        r12.moveTo(19.78f, 22.61f);
        r12.lineToRelative(-1.64f, -1.64f);
        r12.curveTo(18.09f, 20.98f, 18.05f, 21.0f, 18.0f, 21.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.horizontalLineTo(8.0f);
        r12.verticalLineToRelative(1.0f);
        r12.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r12.horizontalLineTo(6.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.verticalLineToRelative(-1.78f);
        r12.curveTo(4.39f, 17.67f, 4.0f, 16.88f, 4.0f, 16.0f);
        r12.verticalLineTo(6.83f);
        r12.lineTo(1.39f, 4.22f);
        r12.lineToRelative(1.41f, -1.41f);
        r12.lineToRelative(18.38f, 18.38f);
        r12.lineTo(19.78f, 22.61f);
        r12.close();
        r12.moveTo(6.0f, 8.83f);
        r12.verticalLineTo(10.0f);
        r12.horizontalLineToRelative(1.17f);
        r12.lineTo(6.0f, 8.83f);
        r12.close();
        r12.moveTo(14.17f, 17.0f);
        r12.lineToRelative(-5.0f, -5.0f);
        r12.horizontalLineTo(6.0f);
        r12.verticalLineToRelative(4.0f);
        r12.curveToRelative(0.0f, 0.37f, 0.21f, 0.62f, 0.34f, 0.73f);
        r12.lineTo(6.63f, 17.0f);
        r12.horizontalLineTo(14.17f);
        r12.close();
        r12.moveTo(12.0f, 4.0f);
        r12.curveToRelative(3.69f, 0.0f, 5.11f, 0.46f, 5.66f, 0.99f);
        r12.horizontalLineTo(7.82f);
        r12.lineToRelative(2.0f, 2.0f);
        r12.horizontalLineTo(18.0f);
        r12.verticalLineTo(10.0f);
        r12.horizontalLineToRelative(-5.17f);
        r12.lineToRelative(2.0f, 2.0f);
        r12.horizontalLineTo(18.0f);
        r12.verticalLineToRelative(3.17f);
        r12.lineToRelative(1.81f, 1.81f);
        r12.curveTo(19.92f, 16.67f, 20.0f, 16.35f, 20.0f, 16.0f);
        r12.verticalLineTo(6.0f);
        r12.curveToRelative(0.0f, -3.5f, -3.58f, -4.0f, -8.0f, -4.0f);
        r12.curveTo(9.48f, 2.0f, 7.24f, 2.16f, 5.78f, 2.95f);
        r12.lineToRelative(1.53f, 1.53f);
        r12.curveTo(8.17f, 4.2f, 9.6f, 4.0f, 12.0f, 4.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _noTransfer = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
