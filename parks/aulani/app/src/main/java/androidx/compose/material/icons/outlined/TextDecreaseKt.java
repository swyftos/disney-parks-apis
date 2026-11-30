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

/* JADX INFO: compiled from: TextDecrease.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_textDecrease", "Landroidx/compose/ui/graphics/vector/ImageVector;", "TextDecrease", "Landroidx/compose/material/icons/Icons$Outlined;", "getTextDecrease", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TextDecreaseKt {
    private static ImageVector _textDecrease;

    static {
    }

    public static final ImageVector getTextDecrease(Icons.Outlined r18) {
        ImageVector r0 = _textDecrease;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.TextDecrease", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(0.99f, 19.0f);
        r2.horizontalLineToRelative(2.42f);
        r2.lineToRelative(1.27f, -3.58f);
        r2.horizontalLineToRelative(5.65f);
        r2.lineTo(11.59f, 19.0f);
        r2.horizontalLineToRelative(2.42f);
        r2.lineTo(8.75f, 5.0f);
        r2.horizontalLineToRelative(-2.5f);
        r2.lineTo(0.99f, 19.0f);
        r2.close();
        r2.moveTo(5.41f, 13.39f);
        r2.lineTo(7.44f, 7.6f);
        r2.horizontalLineToRelative(0.12f);
        r2.lineToRelative(2.03f, 5.79f);
        r2.horizontalLineTo(5.41f);
        r2.close();
        r2.moveTo(23.0f, 11.0f);
        r2.verticalLineToRelative(2.0f);
        r2.horizontalLineToRelative(-8.0f);
        r2.verticalLineToRelative(-2.0f);
        r2.horizontalLineTo(23.0f);
        r2.close();
        ImageVector r4 = ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _textDecrease = r4;
        Intrinsics.checkNotNull(r4);
        return r4;
    }
}
