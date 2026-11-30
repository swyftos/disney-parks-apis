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

/* JADX INFO: compiled from: CreditCardOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_creditCardOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "CreditCardOff", "Landroidx/compose/material/icons/Icons$Outlined;", "getCreditCardOff", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CreditCardOffKt {
    private static ImageVector _creditCardOff;

    static {
    }

    public static final ImageVector getCreditCardOff(Icons.Outlined r19) {
        ImageVector r0 = _creditCardOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.CreditCardOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(6.83f, 4.0f);
        r12.horizontalLineTo(20.0f);
        r12.curveToRelative(1.11f, 0.0f, 2.0f, 0.89f, 2.0f, 2.0f);
        r12.verticalLineToRelative(12.0f);
        r12.curveToRelative(0.0f, 0.34f, -0.08f, 0.66f, -0.23f, 0.94f);
        r12.lineTo(20.0f, 17.17f);
        r12.verticalLineTo(12.0f);
        r12.horizontalLineToRelative(-5.17f);
        r12.lineToRelative(-4.0f, -4.0f);
        r12.horizontalLineTo(20.0f);
        r12.verticalLineTo(6.0f);
        r12.horizontalLineTo(8.83f);
        r12.lineTo(6.83f, 4.0f);
        r12.close();
        r12.moveTo(20.49f, 23.31f);
        r12.lineTo(17.17f, 20.0f);
        r12.horizontalLineTo(4.0f);
        r12.curveToRelative(-1.11f, 0.0f, -2.0f, -0.89f, -2.0f, -2.0f);
        r12.lineTo(2.01f, 6.0f);
        r12.curveToRelative(0.0f, -0.34f, 0.08f, -0.66f, 0.23f, -0.93f);
        r12.lineTo(0.69f, 3.51f);
        r12.lineTo(2.1f, 2.1f);
        r12.lineToRelative(19.8f, 19.8f);
        r12.lineTo(20.49f, 23.31f);
        r12.close();
        r12.moveTo(4.0f, 6.83f);
        r12.verticalLineTo(8.0f);
        r12.horizontalLineToRelative(1.17f);
        r12.lineTo(4.0f, 6.83f);
        r12.close();
        r12.moveTo(15.17f, 18.0f);
        r12.lineToRelative(-6.0f, -6.0f);
        r12.horizontalLineTo(4.0f);
        r12.verticalLineToRelative(6.0f);
        r12.horizontalLineTo(15.17f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _creditCardOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
