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

/* JADX INFO: compiled from: Balance.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_balance", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Balance", "Landroidx/compose/material/icons/Icons$Rounded;", "getBalance", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BalanceKt {
    private static ImageVector _balance;

    static {
    }

    public static final ImageVector getBalance(Icons.Rounded r19) {
        ImageVector r0 = _balance;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Balance", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(13.0f, 19.0f);
        r12.verticalLineTo(7.83f);
        r12.curveToRelative(0.85f, -0.3f, 1.53f, -0.98f, 1.83f, -1.83f);
        r12.horizontalLineTo(18.0f);
        r12.lineToRelative(-2.78f, 6.49f);
        r12.curveToRelative(-0.17f, 0.39f, -0.23f, 0.84f, -0.11f, 1.25f);
        r12.curveToRelative(0.39f, 1.3f, 1.76f, 2.26f, 3.39f, 2.26f);
        r12.reflectiveCurveToRelative(3.01f, -0.96f, 3.39f, -2.26f);
        r12.curveToRelative(0.12f, -0.41f, 0.06f, -0.86f, -0.11f, -1.25f);
        r12.lineTo(19.0f, 6.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(-0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineToRelative(-5.17f);
        r12.curveTo(14.42f, 2.83f, 13.31f, 2.0f, 12.0f, 2.0f);
        r12.reflectiveCurveTo(9.58f, 2.83f, 9.17f, 4.0f);
        r12.lineTo(4.0f, 4.0f);
        r12.curveTo(3.45f, 4.0f, 3.0f, 4.45f, 3.0f, 5.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.lineToRelative(-2.78f, 6.49f);
        r12.curveToRelative(-0.17f, 0.39f, -0.23f, 0.84f, -0.11f, 1.25f);
        r12.curveTo(2.49f, 15.04f, 3.87f, 16.0f, 5.5f, 16.0f);
        r12.reflectiveCurveToRelative(3.01f, -0.96f, 3.39f, -2.26f);
        r12.curveToRelative(0.12f, -0.41f, 0.06f, -0.86f, -0.11f, -1.25f);
        r12.lineTo(6.0f, 6.0f);
        r12.horizontalLineToRelative(3.17f);
        r12.curveToRelative(0.3f, 0.85f, 0.98f, 1.53f, 1.83f, 1.83f);
        r12.verticalLineTo(19.0f);
        r12.moveTo(11.0f, 19.0f);
        r12.horizontalLineTo(3.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.reflectiveCurveToRelative(0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(18.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(-0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineToRelative(-8.0f);
        r12.moveTo(20.37f, 13.0f);
        r12.horizontalLineToRelative(-3.74f);
        r12.lineToRelative(1.87f, -4.36f);
        r12.lineTo(20.37f, 13.0f);
        r12.close();
        r12.moveTo(7.37f, 13.0f);
        r12.horizontalLineTo(3.63f);
        r12.lineTo(5.5f, 8.64f);
        r12.lineTo(7.37f, 13.0f);
        r12.close();
        r12.moveTo(12.0f, 6.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r12.curveTo(13.0f, 5.55f, 12.55f, 6.0f, 12.0f, 6.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _balance = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
