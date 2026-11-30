package androidx.compose.material.icons.sharp;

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

/* JADX INFO: compiled from: ThumbDownOffAlt.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_thumbDownOffAlt", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ThumbDownOffAlt", "Landroidx/compose/material/icons/Icons$Sharp;", "getThumbDownOffAlt", "(Landroidx/compose/material/icons/Icons$Sharp;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ThumbDownOffAltKt {
    private static ImageVector _thumbDownOffAlt;

    static {
    }

    public static final ImageVector getThumbDownOffAlt(Icons.Sharp r20) {
        ImageVector r0 = _thumbDownOffAlt;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Sharp.ThumbDownOffAlt", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(19.0f, 3.0f);
        r2.horizontalLineToRelative(4.0f);
        r2.verticalLineToRelative(12.0f);
        r2.horizontalLineToRelative(-4.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r7 = new PathBuilder();
        r7.moveTo(1.0f, 11.6f);
        r7.verticalLineTo(16.0f);
        r7.horizontalLineToRelative(8.31f);
        r7.lineToRelative(-1.12f, 5.38f);
        r7.lineTo(9.83f, 23.0f);
        r7.lineTo(17.0f, 15.82f);
        r7.verticalLineTo(3.0f);
        r7.horizontalLineTo(4.69f);
        r7.lineTo(1.0f, 11.6f);
        r7.close();
        r7.moveTo(15.0f, 5.0f);
        r7.verticalLineToRelative(9.99f);
        r7.lineToRelative(-4.34f, 4.35f);
        r7.lineToRelative(0.61f, -2.93f);
        r7.lineToRelative(0.5f, -2.41f);
        r7.horizontalLineTo(9.31f);
        r7.horizontalLineTo(3.0f);
        r7.verticalLineToRelative(-1.99f);
        r7.lineTo(6.01f, 5.0f);
        r7.horizontalLineTo(15.0f);
        r7.close();
        ImageVector r8 = ImageVector.Builder.addPath-oIyEayM$default(r1, r7.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _thumbDownOffAlt = r8;
        Intrinsics.checkNotNull(r8);
        return r8;
    }
}
