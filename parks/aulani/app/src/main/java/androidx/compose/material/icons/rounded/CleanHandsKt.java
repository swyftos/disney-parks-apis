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

/* JADX INFO: compiled from: CleanHands.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_cleanHands", "Landroidx/compose/ui/graphics/vector/ImageVector;", "CleanHands", "Landroidx/compose/material/icons/Icons$Rounded;", "getCleanHands", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CleanHandsKt {
    private static ImageVector _cleanHands;

    static {
    }

    public static final ImageVector getCleanHands(Icons.Rounded r19) {
        ImageVector r0 = _cleanHands;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.CleanHands", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(14.99f, 7.0f);
        r12.lineToRelative(1.37f, -0.63f);
        r12.lineTo(16.99f, 5.0f);
        r12.lineToRelative(0.63f, 1.37f);
        r12.lineTo(18.99f, 7.0f);
        r12.lineToRelative(-1.37f, 0.63f);
        r12.lineTo(16.99f, 9.0f);
        r12.lineToRelative(-0.63f, -1.37f);
        r12.lineTo(14.99f, 7.0f);
        r12.close();
        r12.moveTo(20.0f, 14.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.curveToRelative(0.0f, -0.78f, -0.99f, -2.44f, -1.58f, -3.36f);
        r12.curveToRelative(-0.2f, -0.31f, -0.64f, -0.31f, -0.84f, 0.0f);
        r12.curveTo(18.99f, 9.56f, 18.0f, 11.22f, 18.0f, 12.0f);
        r12.curveTo(18.0f, 13.1f, 18.9f, 14.0f, 20.0f, 14.0f);
        r12.close();
        r12.moveTo(9.24f, 9.5f);
        r12.lineTo(15.0f, 11.65f);
        r12.verticalLineTo(11.0f);
        r12.curveToRelative(0.0f, -2.42f, -1.72f, -4.44f, -4.0f, -4.9f);
        r12.verticalLineTo(4.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.curveToRelative(0.35f, 0.0f, 0.68f, 0.06f, 1.0f, 0.18f);
        r12.curveToRelative(0.37f, 0.13f, 0.78f, 0.05f, 1.05f, -0.22f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.51f, -0.51f, 0.34f, -1.39f, -0.33f, -1.64f);
        r12.curveTo(14.19f, 2.11f, 13.61f, 2.0f, 13.0f, 2.0f);
        r12.horizontalLineTo(8.5f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineTo(9.0f);
        r12.verticalLineToRelative(2.11f);
        r12.curveTo(7.22f, 6.48f, 5.8f, 7.79f, 5.25f, 9.5f);
        r12.horizontalLineTo(9.24f);
        r12.close();
        r12.moveTo(3.0f, 11.0f);
        r12.lineTo(3.0f, 11.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        r12.verticalLineToRelative(7.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineToRelative(-7.0f);
        r12.curveTo(5.0f, 11.9f, 4.1f, 11.0f, 3.0f, 11.0f);
        r12.close();
        r12.moveTo(19.99f, 17.0f);
        r12.horizontalLineToRelative(-6.83f);
        r12.curveToRelative(-0.11f, 0.0f, -0.22f, -0.02f, -0.33f, -0.06f);
        r12.lineToRelative(-1.47f, -0.51f);
        r12.curveToRelative(-0.26f, -0.09f, -0.39f, -0.37f, -0.3f, -0.63f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.09f, -0.26f, 0.38f, -0.4f, 0.64f, -0.3f);
        r12.lineToRelative(1.12f, 0.43f);
        r12.curveToRelative(0.11f, 0.04f, 0.24f, 0.07f, 0.36f, 0.07f);
        r12.horizontalLineToRelative(2.63f);
        r12.curveToRelative(0.65f, 0.0f, 1.18f, -0.53f, 1.18f, -1.18f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, -0.49f, -0.31f, -0.93f, -0.77f, -1.11f);
        r12.lineTo(9.3f, 11.13f);
        r12.curveTo(9.08f, 11.04f, 8.84f, 11.0f, 8.6f, 11.0f);
        r12.horizontalLineTo(7.0f);
        r12.verticalLineToRelative(9.02f);
        r12.lineToRelative(6.37f, 1.81f);
        r12.curveToRelative(0.41f, 0.12f, 0.85f, 0.1f, 1.25f, -0.05f);
        r12.lineTo(22.0f, 19.0f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveTo(22.0f, 17.89f, 21.1f, 17.0f, 19.99f, 17.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _cleanHands = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
