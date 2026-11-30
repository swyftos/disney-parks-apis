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

/* JADX INFO: compiled from: ThumbUpOffAlt.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_thumbUpOffAlt", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ThumbUpOffAlt", "Landroidx/compose/material/icons/Icons$Outlined;", "getThumbUpOffAlt", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ThumbUpOffAltKt {
    private static ImageVector _thumbUpOffAlt;

    static {
    }

    public static final ImageVector getThumbUpOffAlt(Icons.Outlined r19) {
        ImageVector r0 = _thumbUpOffAlt;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.ThumbUpOffAlt", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(9.0f, 21.0f);
        r12.horizontalLineToRelative(9.0f);
        r12.curveToRelative(0.83f, 0.0f, 1.54f, -0.5f, 1.84f, -1.22f);
        r12.lineToRelative(3.02f, -7.05f);
        r12.curveTo(22.95f, 12.5f, 23.0f, 12.26f, 23.0f, 12.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.horizontalLineToRelative(-6.31f);
        r12.lineToRelative(0.95f, -4.57f);
        r12.lineToRelative(0.03f, -0.32f);
        r12.curveToRelative(0.0f, -0.41f, -0.17f, -0.79f, -0.44f, -1.06f);
        r12.lineTo(14.17f, 1.0f);
        r12.lineTo(7.58f, 7.59f);
        r12.curveTo(7.22f, 7.95f, 7.0f, 8.45f, 7.0f, 9.0f);
        r12.verticalLineToRelative(10.0f);
        r12.curveTo(7.0f, 20.1f, 7.9f, 21.0f, 9.0f, 21.0f);
        r12.close();
        r12.moveTo(9.0f, 9.0f);
        r12.lineToRelative(4.34f, -4.34f);
        r12.lineTo(12.0f, 10.0f);
        r12.horizontalLineToRelative(9.0f);
        r12.verticalLineToRelative(2.0f);
        r12.lineToRelative(-3.0f, 7.0f);
        r12.horizontalLineTo(9.0f);
        r12.verticalLineTo(9.0f);
        r12.close();
        r12.moveTo(1.0f, 9.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.verticalLineToRelative(12.0f);
        r12.horizontalLineTo(1.0f);
        r12.verticalLineTo(9.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _thumbUpOffAlt = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
