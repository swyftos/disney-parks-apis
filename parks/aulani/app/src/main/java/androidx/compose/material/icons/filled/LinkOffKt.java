package androidx.compose.material.icons.filled;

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

/* JADX INFO: compiled from: LinkOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_linkOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "LinkOff", "Landroidx/compose/material/icons/Icons$Filled;", "getLinkOff", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LinkOffKt {
    private static ImageVector _linkOff;

    static {
    }

    public static final ImageVector getLinkOff(Icons.Filled r19) {
        ImageVector r0 = _linkOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.LinkOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(17.0f, 7.0f);
        r12.horizontalLineToRelative(-4.0f);
        r12.verticalLineToRelative(1.9f);
        r12.horizontalLineToRelative(4.0f);
        r12.curveToRelative(1.71f, 0.0f, 3.1f, 1.39f, 3.1f, 3.1f);
        r12.curveToRelative(0.0f, 1.43f, -0.98f, 2.63f, -2.31f, 2.98f);
        r12.lineToRelative(1.46f, 1.46f);
        r12.curveTo(20.88f, 15.61f, 22.0f, 13.95f, 22.0f, 12.0f);
        r12.curveToRelative(0.0f, -2.76f, -2.24f, -5.0f, -5.0f, -5.0f);
        r12.close();
        r12.moveTo(16.0f, 11.0f);
        r12.horizontalLineToRelative(-2.19f);
        r12.lineToRelative(2.0f, 2.0f);
        r12.lineTo(16.0f, 13.0f);
        r12.close();
        r12.moveTo(2.0f, 4.27f);
        r12.lineToRelative(3.11f, 3.11f);
        r12.curveTo(3.29f, 8.12f, 2.0f, 9.91f, 2.0f, 12.0f);
        r12.curveToRelative(0.0f, 2.76f, 2.24f, 5.0f, 5.0f, 5.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.verticalLineToRelative(-1.9f);
        r12.lineTo(7.0f, 15.1f);
        r12.curveToRelative(-1.71f, 0.0f, -3.1f, -1.39f, -3.1f, -3.1f);
        r12.curveToRelative(0.0f, -1.59f, 1.21f, -2.9f, 2.76f, -3.07f);
        r12.lineTo(8.73f, 11.0f);
        r12.lineTo(8.0f, 11.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.73f);
        r12.lineTo(13.0f, 15.27f);
        r12.lineTo(13.0f, 17.0f);
        r12.horizontalLineToRelative(1.73f);
        r12.lineToRelative(4.01f, 4.0f);
        r12.lineTo(20.0f, 19.74f);
        r12.lineTo(3.27f, 3.0f);
        r12.lineTo(2.0f, 4.27f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _linkOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
