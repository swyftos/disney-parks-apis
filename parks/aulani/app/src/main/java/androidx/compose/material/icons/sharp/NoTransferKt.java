package androidx.compose.material.icons.sharp;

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
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_noTransfer", "Landroidx/compose/ui/graphics/vector/ImageVector;", "NoTransfer", "Landroidx/compose/material/icons/Icons$Sharp;", "getNoTransfer", "(Landroidx/compose/material/icons/Icons$Sharp;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class NoTransferKt {
    private static ImageVector _noTransfer;

    static {
    }

    public static final ImageVector getNoTransfer(Icons.Sharp r19) {
        ImageVector r0 = _noTransfer;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Sharp.NoTransfer", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(5.78f, 2.95f);
        r12.curveTo(7.24f, 2.16f, 9.48f, 2.0f, 12.0f, 2.0f);
        r12.curveToRelative(4.42f, 0.0f, 8.0f, 0.5f, 8.0f, 4.0f);
        r12.verticalLineToRelative(10.0f);
        r12.curveToRelative(0.0f, 0.35f, -0.08f, 0.67f, -0.19f, 0.98f);
        r12.lineTo(13.83f, 11.0f);
        r12.horizontalLineTo(18.0f);
        r12.verticalLineTo(6.0f);
        r12.horizontalLineTo(8.83f);
        r12.lineTo(5.78f, 2.95f);
        r12.close();
        r12.moveTo(19.78f, 22.61f);
        r12.lineTo(18.17f, 21.0f);
        r12.horizontalLineTo(16.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineTo(8.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineTo(5.0f);
        r12.verticalLineToRelative(-2.78f);
        r12.curveTo(4.39f, 17.67f, 4.0f, 16.88f, 4.0f, 16.0f);
        r12.verticalLineTo(6.83f);
        r12.lineTo(1.39f, 4.22f);
        r12.lineToRelative(1.41f, -1.41f);
        r12.lineToRelative(18.38f, 18.38f);
        r12.lineTo(19.78f, 22.61f);
        r12.close();
        r12.moveTo(9.0f, 15.5f);
        r12.curveTo(9.0f, 14.67f, 8.33f, 14.0f, 7.5f, 14.0f);
        r12.reflectiveCurveTo(6.0f, 14.67f, 6.0f, 15.5f);
        r12.curveTo(6.0f, 16.33f, 6.67f, 17.0f, 7.5f, 17.0f);
        r12.reflectiveCurveTo(9.0f, 16.33f, 9.0f, 15.5f);
        r12.close();
        r12.moveTo(8.17f, 11.0f);
        r12.lineTo(6.0f, 8.83f);
        r12.verticalLineTo(11.0f);
        r12.horizontalLineTo(8.17f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _noTransfer = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
