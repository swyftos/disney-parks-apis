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

/* JADX INFO: compiled from: NearMeDisabled.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_nearMeDisabled", "Landroidx/compose/ui/graphics/vector/ImageVector;", "NearMeDisabled", "Landroidx/compose/material/icons/Icons$Outlined;", "getNearMeDisabled", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class NearMeDisabledKt {
    private static ImageVector _nearMeDisabled;

    static {
    }

    public static final ImageVector getNearMeDisabled(Icons.Outlined r18) {
        ImageVector r0 = _nearMeDisabled;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.NearMeDisabled", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(12.0f, 6.34f);
        r2.lineTo(21.0f, 3.0f);
        r2.lineToRelative(-3.34f, 9.0f);
        r2.lineToRelative(-1.56f, -1.56f);
        r2.lineToRelative(1.5f, -4.05f);
        r2.lineToRelative(-4.05f, 1.5f);
        r2.lineTo(12.0f, 6.34f);
        r2.close();
        r2.moveTo(21.19f, 21.19f);
        r2.lineToRelative(-5.07f, -5.07f);
        r2.lineTo(14.31f, 21.0f);
        r2.horizontalLineTo(12.9f);
        r2.lineToRelative(-2.83f, -7.07f);
        r2.lineTo(3.0f, 11.1f);
        r2.verticalLineTo(9.69f);
        r2.lineToRelative(4.88f, -1.81f);
        r2.lineTo(2.81f, 2.81f);
        r2.lineToRelative(1.41f, -1.41f);
        r2.lineToRelative(18.38f, 18.38f);
        r2.lineTo(21.19f, 21.19f);
        r2.close();
        r2.moveTo(14.57f, 14.57f);
        r2.lineTo(9.43f, 9.43f);
        r2.lineToRelative(-2.71f, 1.01f);
        r2.lineToRelative(4.89f, 1.95f);
        r2.lineToRelative(1.95f, 4.89f);
        r2.lineTo(14.57f, 14.57f);
        r2.close();
        ImageVector r4 = ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _nearMeDisabled = r4;
        Intrinsics.checkNotNull(r4);
        return r4;
    }
}
