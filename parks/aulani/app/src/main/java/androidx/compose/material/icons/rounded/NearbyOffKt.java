package androidx.compose.material.icons.rounded;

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

/* JADX INFO: compiled from: NearbyOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_nearbyOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "NearbyOff", "Landroidx/compose/material/icons/Icons$Rounded;", "getNearbyOff", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class NearbyOffKt {
    private static ImageVector _nearbyOff;

    static {
    }

    public static final ImageVector getNearbyOff(Icons.Rounded r19) {
        ImageVector r0 = _nearbyOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.NearbyOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.41f, 13.42f);
        r12.lineTo(18.83f, 16.0f);
        r12.lineToRelative(-1.81f, -1.81f);
        r12.lineTo(19.2f, 12.0f);
        r12.lineTo(12.0f, 4.8f);
        r12.lineTo(9.81f, 6.99f);
        r12.lineTo(8.0f, 5.17f);
        r12.lineToRelative(2.58f, -2.58f);
        r12.curveToRelative(0.78f, -0.78f, 2.05f, -0.78f, 2.83f, 0.0f);
        r12.lineToRelative(8.0f, 8.0f);
        r12.curveTo(22.2f, 11.37f, 22.2f, 12.63f, 21.41f, 13.42f);
        r12.close();
        r12.moveTo(20.48f, 21.9f);
        r12.lineTo(20.48f, 21.9f);
        r12.curveToRelative(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        r12.lineTo(16.0f, 18.83f);
        r12.lineToRelative(-2.58f, 2.58f);
        r12.curveToRelative(-0.78f, 0.78f, -2.05f, 0.78f, -2.83f, 0.0f);
        r12.lineToRelative(-8.0f, -8.0f);
        r12.curveToRelative(-0.78f, -0.78f, -0.78f, -2.05f, 0.0f, -2.83f);
        r12.lineTo(5.17f, 8.0f);
        r12.lineTo(2.1f, 4.93f);
        r12.curveToRelative(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        r12.lineToRelative(16.98f, 16.97f);
        r12.curveTo(20.87f, 20.87f, 20.87f, 21.51f, 20.48f, 21.9f);
        r12.close();
        r12.moveTo(14.19f, 17.02f);
        r12.lineToRelative(-1.39f, -1.39f);
        r12.lineToRelative(-0.09f, 0.09f);
        r12.curveToRelative(-0.39f, 0.39f, -1.02f, 0.39f, -1.42f, 0.0f);
        r12.lineToRelative(-3.01f, -3.01f);
        r12.curveToRelative(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        r12.lineToRelative(0.09f, -0.09f);
        r12.lineToRelative(-1.4f, -1.39f);
        r12.lineTo(4.8f, 12.0f);
        r12.lineToRelative(7.2f, 7.2f);
        r12.lineTo(14.19f, 17.02f);
        r12.close();
        r12.moveTo(15.71f, 11.29f);
        r12.lineToRelative(-3.01f, -3.01f);
        r12.curveToRelative(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        r12.lineTo(11.2f, 8.38f);
        r12.lineToRelative(4.42f, 4.42f);
        r12.lineToRelative(0.09f, -0.09f);
        r12.curveTo(16.1f, 12.32f, 16.1f, 11.68f, 15.71f, 11.29f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _nearbyOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
