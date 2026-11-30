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

/* JADX INFO: compiled from: HdrOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_hdrOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "HdrOff", "Landroidx/compose/material/icons/Icons$Filled;", "getHdrOff", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class HdrOffKt {
    private static ImageVector _hdrOff;

    static {
    }

    public static final ImageVector getHdrOff(Icons.Filled r21) {
        ImageVector r0 = _hdrOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.HdrOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(17.5f, 15.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(1.1f);
        r12.lineToRelative(0.9f, 2.0f);
        r12.lineTo(21.0f, 15.0f);
        r12.lineToRelative(-0.9f, -2.1f);
        r12.curveToRelative(0.5f, -0.2f, 0.9f, -0.8f, 0.9f, -1.4f);
        r12.verticalLineToRelative(-1.0f);
        r12.curveToRelative(0.0f, -0.8f, -0.7f, -1.5f, -1.5f, -1.5f);
        r12.lineTo(16.0f, 9.0f);
        r12.verticalLineToRelative(4.9f);
        r12.lineToRelative(1.1f, 1.1f);
        r12.horizontalLineToRelative(0.4f);
        r12.close();
        r12.moveTo(17.5f, 10.5f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.close();
        r12.moveTo(13.0f, 10.5f);
        r12.verticalLineToRelative(0.4f);
        r12.lineToRelative(1.5f, 1.5f);
        r12.verticalLineToRelative(-1.9f);
        r12.curveToRelative(0.0f, -0.8f, -0.7f, -1.5f, -1.5f, -1.5f);
        r12.horizontalLineToRelative(-1.9f);
        r12.lineToRelative(1.5f, 1.5f);
        r12.horizontalLineToRelative(0.4f);
        r12.close();
        r12.moveTo(9.5f, 9.5f);
        r12.lineToRelative(-7.0f, -7.0f);
        r12.lineToRelative(-1.1f, 1.0f);
        r12.lineTo(6.9f, 9.0f);
        r12.horizontalLineToRelative(-0.4f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.lineTo(4.5f, 9.0f);
        r12.lineTo(3.0f, 9.0f);
        r12.verticalLineToRelative(6.0f);
        r12.horizontalLineToRelative(1.5f);
        r12.verticalLineToRelative(-2.5f);
        r12.horizontalLineToRelative(2.0f);
        r12.lineTo(6.5f, 15.0f);
        r12.lineTo(8.0f, 15.0f);
        r12.verticalLineToRelative(-4.9f);
        r12.lineToRelative(1.5f, 1.5f);
        r12.lineTo(9.5f, 15.0f);
        r12.horizontalLineToRelative(3.4f);
        r12.lineToRelative(7.6f, 7.6f);
        r12.lineToRelative(1.1f, -1.1f);
        r12.lineToRelative(-12.1f, -12.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _hdrOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
