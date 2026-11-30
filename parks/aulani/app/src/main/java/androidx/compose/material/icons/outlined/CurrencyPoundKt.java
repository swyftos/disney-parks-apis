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

/* JADX INFO: compiled from: CurrencyPound.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_currencyPound", "Landroidx/compose/ui/graphics/vector/ImageVector;", "CurrencyPound", "Landroidx/compose/material/icons/Icons$Outlined;", "getCurrencyPound", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CurrencyPoundKt {
    private static ImageVector _currencyPound;

    static {
    }

    public static final ImageVector getCurrencyPound(Icons.Outlined r19) {
        ImageVector r0 = _currencyPound;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.CurrencyPound", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(14.0f, 21.0f);
        r12.curveToRelative(1.93f, 0.0f, 3.62f, -1.17f, 4.0f, -3.0f);
        r12.lineToRelative(-1.75f, -0.88f);
        r12.curveTo(16.0f, 18.21f, 15.33f, 19.0f, 14.0f, 19.0f);
        r12.lineToRelative(-4.9f, 0.0f);
        r12.curveToRelative(0.83f, -1.0f, 1.5f, -2.34f, 1.5f, -4.0f);
        r12.curveToRelative(0.0f, -0.35f, -0.03f, -0.69f, -0.08f, -1.0f);
        r12.lineTo(14.0f, 14.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.lineToRelative(-4.18f, 0.0f);
        r12.curveTo(9.0f, 10.42f, 8.0f, 9.6f, 8.0f, 8.0f);
        r12.curveToRelative(0.0f, -1.93f, 1.57f, -3.5f, 3.5f, -3.5f);
        r12.curveToRelative(1.5f, 0.0f, 2.79f, 0.95f, 3.28f, 2.28f);
        r12.lineTo(16.63f, 6.0f);
        r12.curveToRelative(-0.8f, -2.05f, -2.79f, -3.5f, -5.13f, -3.5f);
        r12.curveTo(8.46f, 2.5f, 6.0f, 4.96f, 6.0f, 8.0f);
        r12.curveToRelative(0.0f, 1.78f, 0.79f, 2.9f, 1.49f, 4.0f);
        r12.lineTo(6.0f, 12.0f);
        r12.verticalLineToRelative(2.0f);
        r12.lineToRelative(2.47f, 0.0f);
        r12.curveToRelative(0.08f, 0.31f, 0.13f, 0.64f, 0.13f, 1.0f);
        r12.curveToRelative(0.0f, 2.7f, -2.6f, 4.0f, -2.6f, 4.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineTo(14.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _currencyPound = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
