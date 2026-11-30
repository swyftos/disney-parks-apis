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

/* JADX INFO: compiled from: SortByAlpha.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_sortByAlpha", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SortByAlpha", "Landroidx/compose/material/icons/Icons$Outlined;", "getSortByAlpha", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SortByAlphaKt {
    private static ImageVector _sortByAlpha;

    static {
    }

    public static final ImageVector getSortByAlpha(Icons.Outlined r18) {
        ImageVector r0 = _sortByAlpha;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.SortByAlpha", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(14.94f, 4.66f);
        r2.horizontalLineToRelative(-4.72f);
        r2.lineToRelative(2.36f, -2.36f);
        r2.lineToRelative(2.36f, 2.36f);
        r2.close();
        r2.moveTo(10.25f, 19.37f);
        r2.horizontalLineToRelative(4.66f);
        r2.lineToRelative(-2.33f, 2.33f);
        r2.lineToRelative(-2.33f, -2.33f);
        r2.close();
        r2.moveTo(6.1f, 6.27f);
        r2.lineTo(1.6f, 17.73f);
        r2.horizontalLineToRelative(1.84f);
        r2.lineToRelative(0.92f, -2.45f);
        r2.horizontalLineToRelative(5.11f);
        r2.lineToRelative(0.92f, 2.45f);
        r2.horizontalLineToRelative(1.84f);
        r2.lineTo(7.74f, 6.27f);
        r2.lineTo(6.1f, 6.27f);
        r2.close();
        r2.moveTo(4.97f, 13.64f);
        r2.lineToRelative(1.94f, -5.18f);
        r2.lineToRelative(1.94f, 5.18f);
        r2.lineTo(4.97f, 13.64f);
        r2.close();
        r2.moveTo(15.73f, 16.14f);
        r2.horizontalLineToRelative(6.12f);
        r2.verticalLineToRelative(1.59f);
        r2.horizontalLineToRelative(-8.53f);
        r2.verticalLineToRelative(-1.29f);
        r2.lineToRelative(5.92f, -8.56f);
        r2.horizontalLineToRelative(-5.88f);
        r2.verticalLineToRelative(-1.6f);
        r2.horizontalLineToRelative(8.3f);
        r2.verticalLineToRelative(1.26f);
        r2.lineToRelative(-5.93f, 8.6f);
        r2.close();
        ImageVector r4 = ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _sortByAlpha = r4;
        Intrinsics.checkNotNull(r4);
        return r4;
    }
}
