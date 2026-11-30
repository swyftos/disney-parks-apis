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

/* JADX INFO: compiled from: Cake.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_cake", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Cake", "Landroidx/compose/material/icons/Icons$Rounded;", "getCake", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CakeKt {
    private static ImageVector _cake;

    static {
    }

    public static final ImageVector getCake(Icons.Rounded r19) {
        ImageVector r0 = _cake;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Cake", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.68f, 5.88f);
        r12.curveToRelative(0.7f, -0.24f, 1.22f, -0.9f, 1.3f, -1.64f);
        r12.curveToRelative(0.05f, -0.47f, -0.05f, -0.91f, -0.28f, -1.27f);
        r12.lineTo(12.42f, 0.75f);
        r12.curveToRelative(-0.19f, -0.33f, -0.67f, -0.33f, -0.87f, 0.0f);
        r12.lineToRelative(-1.28f, 2.22f);
        r12.curveToRelative(-0.17f, 0.3f, -0.27f, 0.65f, -0.27f, 1.03f);
        r12.curveToRelative(0.0f, 1.32f, 1.3f, 2.35f, 2.68f, 1.88f);
        r12.close();
        r12.moveTo(16.53f, 15.92f);
        r12.lineToRelative(-1.0f, -1.0f);
        r12.lineToRelative(-1.08f, 1.07f);
        r12.curveToRelative(-1.3f, 1.3f, -3.58f, 1.31f, -4.89f, 0.0f);
        r12.lineToRelative(-1.07f, -1.07f);
        r12.lineToRelative(-1.09f, 1.07f);
        r12.curveTo(6.75f, 16.64f, 5.88f, 17.0f, 4.96f, 17.0f);
        r12.curveToRelative(-0.73f, 0.0f, -1.4f, -0.23f, -1.96f, -0.61f);
        r12.lineTo(3.0f, 20.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(14.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineToRelative(-3.61f);
        r12.curveToRelative(-0.75f, 0.51f, -1.71f, 0.75f, -2.74f, 0.52f);
        r12.curveToRelative(-0.66f, -0.14f, -1.25f, -0.51f, -1.73f, -0.99f);
        r12.close();
        r12.moveTo(18.0f, 9.0f);
        r12.horizontalLineToRelative(-5.0f);
        r12.lineTo(13.0f, 8.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.reflectiveCurveToRelative(-1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(1.0f);
        r12.lineTo(6.0f, 9.0f);
        r12.curveToRelative(-1.66f, 0.0f, -3.0f, 1.34f, -3.0f, 3.0f);
        r12.verticalLineToRelative(1.46f);
        r12.curveToRelative(0.0f, 0.85f, 0.5f, 1.67f, 1.31f, 1.94f);
        r12.curveToRelative(0.73f, 0.24f, 1.52f, 0.06f, 2.03f, -0.46f);
        r12.lineToRelative(2.14f, -2.13f);
        r12.lineToRelative(2.13f, 2.13f);
        r12.curveToRelative(0.76f, 0.76f, 2.01f, 0.76f, 2.77f, 0.0f);
        r12.lineToRelative(2.14f, -2.13f);
        r12.lineToRelative(2.13f, 2.13f);
        r12.curveToRelative(0.43f, 0.43f, 1.03f, 0.63f, 1.65f, 0.55f);
        r12.curveToRelative(0.99f, -0.13f, 1.69f, -1.06f, 1.69f, -2.06f);
        r12.verticalLineToRelative(-1.42f);
        r12.curveTo(21.0f, 10.34f, 19.66f, 9.0f, 18.0f, 9.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _cake = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
