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

/* JADX INFO: compiled from: DinnerDining.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_dinnerDining", "Landroidx/compose/ui/graphics/vector/ImageVector;", "DinnerDining", "Landroidx/compose/material/icons/Icons$Filled;", "getDinnerDining", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DinnerDiningKt {
    private static ImageVector _dinnerDining;

    static {
    }

    public static final ImageVector getDinnerDining(Icons.Filled r19) {
        ImageVector r0 = _dinnerDining;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.DinnerDining", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(2.0f, 19.0f);
        r12.horizontalLineToRelative(20.0f);
        r12.lineToRelative(-2.0f, 2.0f);
        r12.horizontalLineTo(4.0f);
        r12.lineTo(2.0f, 19.0f);
        r12.close();
        r12.moveTo(5.0f, 6.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineTo(5.0f);
        r12.verticalLineTo(6.0f);
        r12.close();
        r12.moveTo(5.0f, 4.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineTo(5.0f);
        r12.verticalLineTo(4.0f);
        r12.close();
        r12.moveTo(9.0f, 4.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineTo(7.0f);
        r12.verticalLineTo(4.0f);
        r12.horizontalLineTo(9.0f);
        r12.close();
        r12.moveTo(9.0f, 7.0f);
        r12.horizontalLineTo(7.0f);
        r12.verticalLineTo(6.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(7.0f);
        r12.close();
        r12.moveTo(6.0f, 15.23f);
        r12.curveToRelative(-0.36f, 0.11f, -0.69f, 0.28f, -1.0f, 0.47f);
        r12.verticalLineTo(8.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.verticalLineTo(15.23f);
        r12.close();
        r12.moveTo(4.0f, 16.52f);
        r12.curveTo(3.62f, 16.96f, 3.32f, 17.45f, 3.16f, 18.0f);
        r12.horizontalLineToRelative(16.82f);
        r12.curveToRelative(0.01f, -0.16f, 0.03f, -0.33f, 0.03f, -0.5f);
        r12.curveToRelative(0.0f, -3.04f, -2.46f, -5.5f, -5.5f, -5.5f);
        r12.curveToRelative(-2.29f, 0.0f, -4.25f, 1.4f, -5.08f, 3.4f);
        r12.curveTo(8.84f, 15.15f, 8.19f, 15.0f, 7.5f, 15.0f);
        r12.curveToRelative(-0.17f, 0.0f, -0.33f, 0.02f, -0.5f, 0.04f);
        r12.verticalLineTo(8.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.curveToRelative(1.03f, 0.06f, 1.9f, -0.96f, 2.0f, -2.0f);
        r12.horizontalLineToRelative(10.0f);
        r12.verticalLineTo(5.0f);
        r12.horizontalLineTo(11.0f);
        r12.curveToRelative(-0.1f, -1.05f, -0.97f, -1.97f, -2.0f, -2.0f);
        r12.horizontalLineTo(3.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineTo(3.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineTo(3.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.verticalLineTo(16.52f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _dinnerDining = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
