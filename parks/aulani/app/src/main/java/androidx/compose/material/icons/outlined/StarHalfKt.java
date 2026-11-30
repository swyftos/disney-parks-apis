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
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StarHalf.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u001e\u0010\u0002\u001a\u00020\u0001*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"_starHalf", "Landroidx/compose/ui/graphics/vector/ImageVector;", "StarHalf", "Landroidx/compose/material/icons/Icons$Outlined;", "getStarHalf$annotations", "(Landroidx/compose/material/icons/Icons$Outlined;)V", "getStarHalf", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class StarHalfKt {
    private static ImageVector _starHalf;

    static {
    }

    @Deprecated(message = "Use the AutoMirrored version at Icons.AutoMirrored.Outlined.StarHalf", replaceWith = @ReplaceWith(expression = "Icons.AutoMirrored.Outlined.StarHalf", imports = {"androidx.compose.material.icons.automirrored.outlined.StarHalf"}))
    public static /* synthetic */ void getStarHalf$annotations(Icons.Outlined r0) {
    }

    public static final ImageVector getStarHalf(Icons.Outlined r18) {
        ImageVector r0 = _starHalf;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.StarHalf", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(22.0f, 9.24f);
        r2.lineToRelative(-7.19f, -0.62f);
        r2.lineTo(12.0f, 2.0f);
        r2.lineTo(9.19f, 8.63f);
        r2.lineTo(2.0f, 9.24f);
        r2.lineToRelative(5.46f, 4.73f);
        r2.lineTo(5.82f, 21.0f);
        r2.lineTo(12.0f, 17.27f);
        r2.lineTo(18.18f, 21.0f);
        r2.lineToRelative(-1.63f, -7.03f);
        r2.lineTo(22.0f, 9.24f);
        r2.close();
        r2.moveTo(12.0f, 15.4f);
        r2.verticalLineTo(6.1f);
        r2.lineToRelative(1.71f, 4.04f);
        r2.lineToRelative(4.38f, 0.38f);
        r2.lineToRelative(-3.32f, 2.88f);
        r2.lineToRelative(1.0f, 4.28f);
        r2.lineTo(12.0f, 15.4f);
        r2.close();
        ImageVector r4 = ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _starHalf = r4;
        Intrinsics.checkNotNull(r4);
        return r4;
    }
}
