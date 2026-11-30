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

/* JADX INFO: compiled from: DirectionsOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_directionsOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "DirectionsOff", "Landroidx/compose/material/icons/Icons$Outlined;", "getDirectionsOff", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DirectionsOffKt {
    private static ImageVector _directionsOff;

    static {
    }

    public static final ImageVector getDirectionsOff(Icons.Outlined r19) {
        ImageVector r0 = _directionsOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.DirectionsOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.71f, 11.29f);
        r12.lineToRelative(-9.0f, -9.0f);
        r12.curveToRelative(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        r12.lineTo(8.21f, 5.38f);
        r12.lineToRelative(1.41f, 1.41f);
        r12.lineTo(12.0f, 4.42f);
        r12.lineTo(19.58f, 12.0f);
        r12.lineToRelative(-2.38f, 2.38f);
        r12.lineToRelative(1.41f, 1.41f);
        r12.lineToRelative(3.09f, -3.09f);
        r12.curveTo(22.1f, 12.33f, 22.1f, 11.7f, 21.71f, 11.29f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(13.0f, 7.5f);
        r2.lineToRelative(0.0f, 2.67f);
        r2.lineToRelative(2.17f, 2.17f);
        r2.lineToRelative(1.33f, -1.34f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r15 = StrokeCap.Companion.getButt-KaPHkGw();
        int r16 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r17 = new PathBuilder();
        r17.moveTo(1.39f, 4.22f);
        r17.lineToRelative(3.99f, 3.99f);
        r17.lineToRelative(-3.09f, 3.09f);
        r17.curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        r17.lineToRelative(9.0f, 9.0f);
        r17.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r17.lineToRelative(3.09f, -3.09f);
        r17.lineToRelative(3.99f, 3.99f);
        r17.lineToRelative(1.41f, -1.41f);
        r17.lineTo(2.81f, 2.81f);
        r17.lineTo(1.39f, 4.22f);
        r17.close();
        r17.moveTo(8.03f, 10.85f);
        r17.curveTo(8.02f, 10.9f, 7.99f, 10.95f, 7.99f, 11.0f);
        r17.verticalLineToRelative(4.0f);
        r17.horizontalLineToRelative(2.0f);
        r17.verticalLineToRelative(-2.18f);
        r17.lineToRelative(4.38f, 4.38f);
        r17.lineTo(12.0f, 19.58f);
        r17.lineTo(4.42f, 12.0f);
        r17.lineToRelative(2.38f, -2.38f);
        r17.lineTo(8.03f, 10.85f);
        r17.close();
        ImageVector r9 = ImageVector.Builder.addPath-oIyEayM$default(r1, r17.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r15, r16, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _directionsOff = r9;
        Intrinsics.checkNotNull(r9);
        return r9;
    }
}
