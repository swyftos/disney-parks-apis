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

/* JADX INFO: compiled from: RamenDining.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_ramenDining", "Landroidx/compose/ui/graphics/vector/ImageVector;", "RamenDining", "Landroidx/compose/material/icons/Icons$Outlined;", "getRamenDining", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RamenDiningKt {
    private static ImageVector _ramenDining;

    static {
    }

    public static final ImageVector getRamenDining(Icons.Outlined r19) {
        ImageVector r0 = _ramenDining;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.RamenDining", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(19.66f, 14.0f);
        r12.curveToRelative(-0.66f, 1.92f, -2.24f, 3.54f, -4.4f, 4.39f);
        r12.lineTo(14.0f, 18.89f);
        r12.verticalLineTo(20.0f);
        r12.horizontalLineToRelative(-4.0f);
        r12.verticalLineToRelative(-1.11f);
        r12.lineToRelative(-1.27f, -0.5f);
        r12.curveToRelative(-2.16f, -0.85f, -3.74f, -2.47f, -4.4f, -4.39f);
        r12.horizontalLineTo(19.66f);
        r12.moveTo(22.0f, 2.0f);
        r12.lineTo(4.0f, 3.99f);
        r12.verticalLineTo(12.0f);
        r12.horizontalLineTo(2.0f);
        r12.curveToRelative(0.0f, 3.69f, 2.47f, 6.86f, 6.0f, 8.25f);
        r12.verticalLineTo(22.0f);
        r12.horizontalLineToRelative(8.0f);
        r12.verticalLineToRelative(-1.75f);
        r12.curveToRelative(3.53f, -1.39f, 6.0f, -4.56f, 6.0f, -8.25f);
        r12.horizontalLineTo(10.5f);
        r12.verticalLineTo(8.0f);
        r12.horizontalLineTo(22.0f);
        r12.verticalLineTo(6.5f);
        r12.horizontalLineTo(10.5f);
        r12.verticalLineTo(4.78f);
        r12.lineTo(22.0f, 3.51f);
        r12.verticalLineTo(2.0f);
        r12.lineTo(22.0f, 2.0f);
        r12.close();
        r12.moveTo(8.0f, 6.5f);
        r12.verticalLineTo(5.06f);
        r12.lineToRelative(1.0f, -0.11f);
        r12.verticalLineTo(6.5f);
        r12.horizontalLineTo(8.0f);
        r12.lineTo(8.0f, 6.5f);
        r12.close();
        r12.moveTo(5.5f, 6.5f);
        r12.verticalLineTo(5.34f);
        r12.lineToRelative(1.0f, -0.11f);
        r12.verticalLineTo(6.5f);
        r12.horizontalLineTo(5.5f);
        r12.lineTo(5.5f, 6.5f);
        r12.close();
        r12.moveTo(8.0f, 12.0f);
        r12.verticalLineTo(8.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.verticalLineToRelative(4.0f);
        r12.horizontalLineTo(8.0f);
        r12.lineTo(8.0f, 12.0f);
        r12.close();
        r12.moveTo(5.5f, 12.0f);
        r12.verticalLineTo(8.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.verticalLineToRelative(4.0f);
        r12.horizontalLineTo(5.5f);
        r12.lineTo(5.5f, 12.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _ramenDining = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
