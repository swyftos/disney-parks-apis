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

/* JADX INFO: compiled from: ModeFanOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_modeFanOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ModeFanOff", "Landroidx/compose/material/icons/Icons$Outlined;", "getModeFanOff", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ModeFanOffKt {
    private static ImageVector _modeFanOff;

    static {
    }

    public static final ImageVector getModeFanOff(Icons.Outlined r19) {
        ImageVector r0 = _modeFanOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.ModeFanOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(18.0f, 8.0f);
        r12.curveToRelative(-1.06f, 0.0f, -1.64f, 0.29f, -3.91f, 1.19f);
        r12.curveToRelative(-0.19f, -0.14f, -0.4f, -0.27f, -0.62f, -0.37f);
        r12.curveToRelative(0.25f, -1.03f, 0.61f, -1.53f, 1.33f, -2.04f);
        r12.curveTo(15.61f, 6.21f, 16.0f, 5.44f, 16.0f, 4.5f);
        r12.curveTo(16.0f, 3.28f, 15.05f, 2.0f, 13.4f, 2.0f);
        r12.curveToRelative(-3.08f, 0.0f, -4.92f, 1.47f, -5.32f, 3.26f);
        r12.lineToRelative(2.33f, 2.33f);
        r12.curveTo(10.07f, 6.69f, 10.0f, 6.38f, 10.0f, 6.0f);
        r12.curveToRelative(0.0f, -1.18f, 1.4f, -2.0f, 3.4f, -2.0f);
        r12.curveTo(13.97f, 4.0f, 14.0f, 4.42f, 14.0f, 4.5f);
        r12.curveToRelative(0.0f, 0.27f, -0.05f, 0.43f, -0.35f, 0.65f);
        r12.curveToRelative(-1.27f, 0.9f, -1.83f, 1.91f, -2.16f, 3.39f);
        r12.lineToRelative(-0.02f, 0.1f);
        r12.lineToRelative(7.25f, 7.25f);
        r12.curveTo(18.96f, 15.95f, 19.22f, 16.0f, 19.5f, 16.0f);
        r12.curveToRelative(1.22f, 0.0f, 2.5f, -0.95f, 2.5f, -2.6f);
        r12.curveTo(22.0f, 9.91f, 20.11f, 8.0f, 18.0f, 8.0f);
        r12.close();
        r12.moveTo(19.5f, 14.0f);
        r12.curveToRelative(-0.27f, 0.0f, -0.43f, -0.05f, -0.65f, -0.35f);
        r12.curveToRelative(-0.9f, -1.27f, -1.91f, -1.83f, -3.39f, -2.16f);
        r12.curveToRelative(-0.03f, -0.22f, -0.08f, -0.42f, -0.15f, -0.62f);
        r12.curveTo(17.11f, 10.12f, 17.49f, 10.0f, 18.0f, 10.0f);
        r12.curveToRelative(1.18f, 0.0f, 2.0f, 1.4f, 2.0f, 3.4f);
        r12.curveTo(20.0f, 13.97f, 19.58f, 14.0f, 19.5f, 14.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(1.39f, 4.22f);
        r15.lineToRelative(3.89f, 3.89f);
        r15.curveTo(5.04f, 8.05f, 4.78f, 8.0f, 4.5f, 8.0f);
        r15.curveTo(3.28f, 8.0f, 2.0f, 8.95f, 2.0f, 10.6f);
        r15.curveTo(2.0f, 14.09f, 3.89f, 16.0f, 6.0f, 16.0f);
        r15.curveToRelative(1.06f, 0.0f, 1.64f, -0.29f, 3.91f, -1.19f);
        r15.curveToRelative(0.19f, 0.14f, 0.4f, 0.27f, 0.62f, 0.37f);
        r15.curveToRelative(-0.25f, 1.03f, -0.61f, 1.53f, -1.33f, 2.04f);
        r15.curveTo(8.39f, 17.79f, 8.0f, 18.56f, 8.0f, 19.5f);
        r15.curveToRelative(0.0f, 1.22f, 0.95f, 2.5f, 2.6f, 2.5f);
        r15.curveToRelative(3.08f, 0.0f, 4.92f, -1.47f, 5.32f, -3.26f);
        r15.lineToRelative(3.86f, 3.86f);
        r15.lineToRelative(1.41f, -1.41f);
        r15.lineTo(2.81f, 2.81f);
        r15.lineTo(1.39f, 4.22f);
        r15.close();
        r15.moveTo(12.52f, 15.46f);
        r15.curveToRelative(0.03f, 0.0f, 0.06f, -0.02f, 0.09f, -0.02f);
        r15.lineToRelative(0.97f, 0.97f);
        r15.curveTo(13.93f, 17.31f, 14.0f, 17.62f, 14.0f, 18.0f);
        r15.curveToRelative(0.0f, 1.18f, -1.4f, 2.0f, -3.4f, 2.0f);
        r15.curveToRelative(-0.57f, 0.0f, -0.6f, -0.42f, -0.6f, -0.5f);
        r15.curveToRelative(0.0f, -0.27f, 0.05f, -0.43f, 0.35f, -0.65f);
        r15.curveTo(11.63f, 17.96f, 12.18f, 16.94f, 12.52f, 15.46f);
        r15.close();
        r15.moveTo(8.54f, 12.52f);
        r15.curveToRelative(0.03f, 0.22f, 0.08f, 0.42f, 0.15f, 0.62f);
        r15.curveTo(6.89f, 13.88f, 6.51f, 14.0f, 6.0f, 14.0f);
        r15.curveToRelative(-1.18f, 0.0f, -2.0f, -1.4f, -2.0f, -3.4f);
        r15.curveTo(4.0f, 10.03f, 4.42f, 10.0f, 4.5f, 10.0f);
        r15.curveToRelative(0.27f, 0.0f, 0.43f, 0.05f, 0.65f, 0.35f);
        r15.curveTo(6.04f, 11.63f, 7.06f, 12.18f, 8.54f, 12.52f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _modeFanOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
