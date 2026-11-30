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

/* JADX INFO: compiled from: ThumbsUpDown.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_thumbsUpDown", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ThumbsUpDown", "Landroidx/compose/material/icons/Icons$Outlined;", "getThumbsUpDown", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ThumbsUpDownKt {
    private static ImageVector _thumbsUpDown;

    static {
    }

    public static final ImageVector getThumbsUpDown(Icons.Outlined r19) {
        ImageVector r0 = _thumbsUpDown;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.ThumbsUpDown", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 6.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.lineTo(5.82f, 5.0f);
        r12.lineToRelative(0.66f, -3.18f);
        r12.lineToRelative(0.02f, -0.23f);
        r12.curveToRelative(0.0f, -0.31f, -0.13f, -0.59f, -0.33f, -0.8f);
        r12.lineTo(5.38f, 0.0f);
        r12.lineTo(0.44f, 4.94f);
        r12.curveTo(0.17f, 5.21f, 0.0f, 5.59f, 0.0f, 6.0f);
        r12.verticalLineToRelative(6.5f);
        r12.curveToRelative(0.0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f);
        r12.horizontalLineToRelative(6.75f);
        r12.curveToRelative(0.62f, 0.0f, 1.15f, -0.38f, 1.38f, -0.91f);
        r12.lineToRelative(2.26f, -5.29f);
        r12.curveToRelative(0.07f, -0.17f, 0.11f, -0.36f, 0.11f, -0.55f);
        r12.lineTo(12.0f, 6.0f);
        r12.close();
        r12.moveTo(10.0f, 7.13f);
        r12.lineTo(7.92f, 12.0f);
        r12.lineTo(2.0f, 12.0f);
        r12.lineTo(2.0f, 6.21f);
        r12.lineToRelative(1.93f, -1.93f);
        r12.lineTo(3.36f, 7.0f);
        r12.lineTo(10.0f, 7.0f);
        r12.verticalLineToRelative(0.13f);
        r12.close();
        r12.moveTo(22.5f, 10.0f);
        r12.horizontalLineToRelative(-6.75f);
        r12.curveToRelative(-0.62f, 0.0f, -1.15f, 0.38f, -1.38f, 0.91f);
        r12.lineToRelative(-2.26f, 5.29f);
        r12.curveToRelative(-0.07f, 0.17f, -0.11f, 0.36f, -0.11f, 0.55f);
        r12.lineTo(12.0f, 18.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(5.18f);
        r12.lineToRelative(-0.66f, 3.18f);
        r12.lineToRelative(-0.02f, 0.24f);
        r12.curveToRelative(0.0f, 0.31f, 0.13f, 0.59f, 0.33f, 0.8f);
        r12.lineToRelative(0.79f, 0.78f);
        r12.lineToRelative(4.94f, -4.94f);
        r12.curveToRelative(0.27f, -0.27f, 0.44f, -0.65f, 0.44f, -1.06f);
        r12.verticalLineToRelative(-6.5f);
        r12.curveToRelative(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
        r12.close();
        r12.moveTo(22.0f, 17.79f);
        r12.lineToRelative(-1.93f, 1.93f);
        r12.lineToRelative(0.57f, -2.72f);
        r12.lineTo(14.0f, 17.0f);
        r12.verticalLineToRelative(-0.13f);
        r12.lineTo(16.08f, 12.0f);
        r12.lineTo(22.0f, 12.0f);
        r12.verticalLineToRelative(5.79f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _thumbsUpDown = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
