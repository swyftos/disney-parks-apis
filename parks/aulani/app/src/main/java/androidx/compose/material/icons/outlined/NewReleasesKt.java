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

/* JADX INFO: compiled from: NewReleases.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_newReleases", "Landroidx/compose/ui/graphics/vector/ImageVector;", "NewReleases", "Landroidx/compose/material/icons/Icons$Outlined;", "getNewReleases", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class NewReleasesKt {
    private static ImageVector _newReleases;

    static {
    }

    public static final ImageVector getNewReleases(Icons.Outlined r18) {
        ImageVector r0 = _newReleases;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.NewReleases", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(23.0f, 12.0f);
        r2.lineToRelative(-2.44f, -2.78f);
        r2.lineToRelative(0.34f, -3.68f);
        r2.lineToRelative(-3.61f, -0.82f);
        r2.lineToRelative(-1.89f, -3.18f);
        r2.lineTo(12.0f, 3.0f);
        r2.lineTo(8.6f, 1.54f);
        r2.lineTo(6.71f, 4.72f);
        r2.lineToRelative(-3.61f, 0.81f);
        r2.lineToRelative(0.34f, 3.68f);
        r2.lineTo(1.0f, 12.0f);
        r2.lineToRelative(2.44f, 2.78f);
        r2.lineToRelative(-0.34f, 3.69f);
        r2.lineToRelative(3.61f, 0.82f);
        r2.lineToRelative(1.89f, 3.18f);
        r2.lineTo(12.0f, 21.0f);
        r2.lineToRelative(3.4f, 1.46f);
        r2.lineToRelative(1.89f, -3.18f);
        r2.lineToRelative(3.61f, -0.82f);
        r2.lineToRelative(-0.34f, -3.68f);
        r2.lineTo(23.0f, 12.0f);
        r2.close();
        r2.moveTo(18.49f, 14.11f);
        r2.lineToRelative(0.26f, 2.79f);
        r2.lineToRelative(-2.74f, 0.62f);
        r2.lineToRelative(-1.43f, 2.41f);
        r2.lineTo(12.0f, 18.82f);
        r2.lineToRelative(-2.58f, 1.11f);
        r2.lineToRelative(-1.43f, -2.41f);
        r2.lineToRelative(-2.74f, -0.62f);
        r2.lineToRelative(0.26f, -2.8f);
        r2.lineTo(3.66f, 12.0f);
        r2.lineToRelative(1.85f, -2.12f);
        r2.lineToRelative(-0.26f, -2.78f);
        r2.lineToRelative(2.74f, -0.61f);
        r2.lineToRelative(1.43f, -2.41f);
        r2.lineTo(12.0f, 5.18f);
        r2.lineToRelative(2.58f, -1.11f);
        r2.lineToRelative(1.43f, 2.41f);
        r2.lineToRelative(2.74f, 0.62f);
        r2.lineToRelative(-0.26f, 2.79f);
        r2.lineTo(20.34f, 12.0f);
        r2.lineToRelative(-1.85f, 2.11f);
        r2.close();
        r2.moveTo(11.0f, 15.0f);
        r2.horizontalLineToRelative(2.0f);
        r2.verticalLineToRelative(2.0f);
        r2.horizontalLineToRelative(-2.0f);
        r2.close();
        r2.moveTo(11.0f, 7.0f);
        r2.horizontalLineToRelative(2.0f);
        r2.verticalLineToRelative(6.0f);
        r2.horizontalLineToRelative(-2.0f);
        r2.close();
        ImageVector r4 = ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _newReleases = r4;
        Intrinsics.checkNotNull(r4);
        return r4;
    }
}
