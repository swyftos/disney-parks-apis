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

/* JADX INFO: compiled from: Emergency.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_emergency", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Emergency", "Landroidx/compose/material/icons/Icons$Outlined;", "getEmergency", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class EmergencyKt {
    private static ImageVector _emergency;

    static {
    }

    public static final ImageVector getEmergency(Icons.Outlined r19) {
        ImageVector r0 = _emergency;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Emergency", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.29f, 13.9f);
        r12.lineTo(18.0f, 12.0f);
        r12.lineToRelative(3.29f, -1.9f);
        r12.curveToRelative(0.48f, -0.28f, 0.64f, -0.89f, 0.37f, -1.37f);
        r12.lineToRelative(-2.0f, -3.46f);
        r12.curveToRelative(-0.28f, -0.48f, -0.89f, -0.64f, -1.37f, -0.37f);
        r12.lineTo(15.0f, 6.8f);
        r12.verticalLineTo(3.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineToRelative(-4.0f);
        r12.curveTo(9.45f, 2.0f, 9.0f, 2.45f, 9.0f, 3.0f);
        r12.verticalLineToRelative(3.8f);
        r12.lineTo(5.71f, 4.9f);
        r12.curveTo(5.23f, 4.63f, 4.62f, 4.79f, 4.34f, 5.27f);
        r12.lineToRelative(-2.0f, 3.46f);
        r12.curveTo(2.06f, 9.21f, 2.23f, 9.82f, 2.71f, 10.1f);
        r12.lineTo(6.0f, 12.0f);
        r12.lineToRelative(-3.29f, 1.9f);
        r12.curveToRelative(-0.48f, 0.28f, -0.64f, 0.89f, -0.37f, 1.37f);
        r12.lineToRelative(2.0f, 3.46f);
        r12.curveToRelative(0.28f, 0.48f, 0.89f, 0.64f, 1.37f, 0.37f);
        r12.lineTo(9.0f, 17.2f);
        r12.verticalLineTo(21.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineToRelative(-3.8f);
        r12.lineToRelative(3.29f, 1.9f);
        r12.curveToRelative(0.48f, 0.28f, 1.09f, 0.11f, 1.37f, -0.37f);
        r12.lineToRelative(2.0f, -3.46f);
        r12.curveTo(21.94f, 14.79f, 21.77f, 14.18f, 21.29f, 13.9f);
        r12.close();
        r12.moveTo(18.43f, 16.87f);
        r12.lineToRelative(-4.68f, -2.7f);
        r12.curveTo(13.42f, 13.97f, 13.0f, 14.21f, 13.0f, 14.6f);
        r12.verticalLineTo(20.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(-5.4f);
        r12.curveToRelative(0.0f, -0.38f, -0.42f, -0.63f, -0.75f, -0.43f);
        r12.lineToRelative(-4.68f, 2.7f);
        r12.lineToRelative(-1.0f, -1.73f);
        r12.lineToRelative(4.68f, -2.7f);
        r12.curveToRelative(0.33f, -0.19f, 0.33f, -0.67f, 0.0f, -0.87f);
        r12.lineToRelative(-4.68f, -2.7f);
        r12.lineToRelative(1.0f, -1.73f);
        r12.lineToRelative(4.68f, 2.7f);
        r12.curveTo(10.58f, 10.03f, 11.0f, 9.79f, 11.0f, 9.4f);
        r12.verticalLineTo(4.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(5.4f);
        r12.curveToRelative(0.0f, 0.38f, 0.42f, 0.63f, 0.75f, 0.43f);
        r12.lineToRelative(4.68f, -2.7f);
        r12.lineToRelative(1.0f, 1.73f);
        r12.lineToRelative(-4.68f, 2.7f);
        r12.curveToRelative(-0.33f, 0.19f, -0.33f, 0.67f, 0.0f, 0.87f);
        r12.lineToRelative(4.68f, 2.7f);
        r12.lineTo(18.43f, 16.87f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _emergency = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
