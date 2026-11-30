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

/* JADX INFO: compiled from: PhonelinkOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_phonelinkOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "PhonelinkOff", "Landroidx/compose/material/icons/Icons$Outlined;", "getPhonelinkOff", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PhonelinkOffKt {
    private static ImageVector _phonelinkOff;

    static {
    }

    public static final ImageVector getPhonelinkOff(Icons.Outlined r19) {
        ImageVector r0 = _phonelinkOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.PhonelinkOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(22.0f, 6.0f);
        r12.lineTo(22.0f, 4.0f);
        r12.lineTo(7.39f, 4.0f);
        r12.lineToRelative(2.0f, 2.0f);
        r12.close();
        r12.moveTo(24.0f, 19.0f);
        r12.lineTo(24.0f, 9.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineToRelative(-6.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(3.61f);
        r12.lineToRelative(2.0f, 2.0f);
        r12.lineTo(18.0f, 10.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.verticalLineToRelative(7.0f);
        r12.horizontalLineToRelative(-1.61f);
        r12.lineToRelative(2.93f, 2.93f);
        r12.curveToRelative(0.39f, -0.13f, 0.68f, -0.49f, 0.68f, -0.93f);
        r12.close();
        r12.moveTo(2.06f, 1.51f);
        r12.lineTo(0.65f, 2.92f);
        r12.lineToRelative(1.82f, 1.82f);
        r12.curveTo(2.18f, 5.08f, 2.0f, 5.52f, 2.0f, 6.0f);
        r12.verticalLineToRelative(11.0f);
        r12.lineTo(0.0f, 17.0f);
        r12.verticalLineToRelative(3.0f);
        r12.horizontalLineToRelative(17.73f);
        r12.lineToRelative(2.35f, 2.35f);
        r12.lineToRelative(1.41f, -1.41f);
        r12.lineTo(2.06f, 1.51f);
        r12.close();
        r12.moveTo(4.0f, 17.0f);
        r12.lineTo(4.0f, 6.27f);
        r12.lineTo(14.73f, 17.0f);
        r12.lineTo(4.0f, 17.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _phonelinkOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
