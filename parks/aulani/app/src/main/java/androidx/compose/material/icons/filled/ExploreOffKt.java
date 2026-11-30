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

/* JADX INFO: compiled from: ExploreOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_exploreOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ExploreOff", "Landroidx/compose/material/icons/Icons$Filled;", "getExploreOff", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ExploreOffKt {
    private static ImageVector _exploreOff;

    static {
    }

    public static final ImageVector getExploreOff(Icons.Filled r19) {
        ImageVector r0 = _exploreOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.ExploreOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(14.19f, 14.19f);
        r12.lineToRelative(-1.41f, -1.41f);
        r12.lineToRelative(-1.56f, -1.56f);
        r12.lineTo(11.0f, 11.0f);
        r12.lineTo(9.81f, 9.81f);
        r12.lineTo(4.93f, 4.93f);
        r12.lineTo(2.27f, 2.27f);
        r12.lineTo(1.0f, 3.54f);
        r12.lineToRelative(2.78f, 2.78f);
        r12.curveToRelative(-0.11f, 0.16f, -0.21f, 0.32f, -0.31f, 0.48f);
        r12.curveToRelative(-0.04f, 0.07f, -0.09f, 0.14f, -0.13f, 0.21f);
        r12.curveToRelative(-0.09f, 0.15f, -0.17f, 0.31f, -0.25f, 0.47f);
        r12.curveToRelative(-0.05f, 0.1f, -0.1f, 0.21f, -0.16f, 0.32f);
        r12.curveToRelative(-0.06f, 0.14f, -0.13f, 0.28f, -0.19f, 0.43f);
        r12.curveToRelative(-0.1f, 0.24f, -0.19f, 0.48f, -0.27f, 0.73f);
        r12.lineToRelative(-0.09f, 0.3f);
        r12.curveToRelative(-0.05f, 0.2f, -0.1f, 0.39f, -0.14f, 0.59f);
        r12.curveToRelative(-0.02f, 0.11f, -0.04f, 0.22f, -0.07f, 0.33f);
        r12.curveToRelative(-0.04f, 0.2f, -0.07f, 0.4f, -0.09f, 0.61f);
        r12.curveToRelative(-0.01f, 0.1f, -0.03f, 0.2f, -0.03f, 0.3f);
        r12.curveToRelative(-0.03f, 0.29f, -0.05f, 0.6f, -0.05f, 0.91f);
        r12.curveToRelative(0.0f, 5.52f, 4.48f, 10.0f, 10.0f, 10.0f);
        r12.curveToRelative(0.31f, 0.0f, 0.62f, -0.02f, 0.92f, -0.05f);
        r12.lineToRelative(0.3f, -0.03f);
        r12.curveToRelative(0.2f, -0.02f, 0.41f, -0.06f, 0.61f, -0.09f);
        r12.curveToRelative(0.11f, -0.02f, 0.22f, -0.04f, 0.33f, -0.07f);
        r12.curveToRelative(0.2f, -0.04f, 0.39f, -0.09f, 0.58f, -0.15f);
        r12.curveToRelative(0.1f, -0.03f, 0.2f, -0.05f, 0.3f, -0.09f);
        r12.curveToRelative(0.25f, -0.08f, 0.49f, -0.17f, 0.73f, -0.27f);
        r12.curveToRelative(0.15f, -0.06f, 0.29f, -0.13f, 0.43f, -0.19f);
        r12.curveToRelative(0.11f, -0.05f, 0.22f, -0.1f, 0.33f, -0.16f);
        r12.curveToRelative(0.16f, -0.08f, 0.31f, -0.16f, 0.46f, -0.25f);
        r12.curveToRelative(0.07f, -0.04f, 0.14f, -0.09f, 0.21f, -0.13f);
        r12.curveToRelative(0.16f, -0.1f, 0.32f, -0.2f, 0.48f, -0.31f);
        r12.lineTo(20.46f, 23.0f);
        r12.lineToRelative(1.27f, -1.27f);
        r12.lineToRelative(-2.66f, -2.66f);
        r12.lineToRelative(-4.88f, -4.88f);
        r12.close();
        r12.moveTo(6.0f, 18.0f);
        r12.lineToRelative(3.0f, -6.46f);
        r12.lineTo(12.46f, 15.0f);
        r12.lineTo(6.0f, 18.0f);
        r12.close();
        r12.moveTo(22.0f, 12.0f);
        r12.curveToRelative(0.0f, 0.31f, -0.02f, 0.62f, -0.05f, 0.92f);
        r12.lineToRelative(-0.03f, 0.3f);
        r12.curveToRelative(-0.02f, 0.2f, -0.06f, 0.41f, -0.09f, 0.61f);
        r12.curveToRelative(-0.02f, 0.11f, -0.04f, 0.22f, -0.07f, 0.33f);
        r12.curveToRelative(-0.04f, 0.2f, -0.09f, 0.39f, -0.15f, 0.58f);
        r12.curveToRelative(-0.03f, 0.1f, -0.05f, 0.21f, -0.09f, 0.31f);
        r12.curveToRelative(-0.08f, 0.25f, -0.17f, 0.49f, -0.27f, 0.73f);
        r12.curveToRelative(-0.06f, 0.15f, -0.13f, 0.29f, -0.19f, 0.43f);
        r12.curveToRelative(-0.05f, 0.11f, -0.1f, 0.22f, -0.16f, 0.33f);
        r12.curveToRelative(-0.08f, 0.16f, -0.16f, 0.31f, -0.25f, 0.46f);
        r12.curveToRelative(-0.04f, 0.07f, -0.09f, 0.14f, -0.13f, 0.21f);
        r12.curveToRelative(-0.1f, 0.16f, -0.2f, 0.32f, -0.31f, 0.48f);
        r12.lineTo(15.0f, 12.46f);
        r12.lineTo(18.0f, 6.0f);
        r12.lineToRelative(-6.46f, 3.0f);
        r12.lineToRelative(-5.22f, -5.22f);
        r12.curveToRelative(0.16f, -0.11f, 0.32f, -0.21f, 0.48f, -0.31f);
        r12.curveToRelative(0.07f, -0.04f, 0.14f, -0.09f, 0.21f, -0.13f);
        r12.curveToRelative(0.15f, -0.09f, 0.31f, -0.17f, 0.46f, -0.25f);
        r12.curveToRelative(0.11f, -0.05f, 0.22f, -0.1f, 0.33f, -0.16f);
        r12.curveToRelative(0.14f, -0.06f, 0.28f, -0.13f, 0.43f, -0.19f);
        r12.curveToRelative(0.24f, -0.1f, 0.48f, -0.19f, 0.73f, -0.27f);
        r12.lineToRelative(0.31f, -0.09f);
        r12.curveToRelative(0.19f, -0.05f, 0.38f, -0.11f, 0.58f, -0.15f);
        r12.curveToRelative(0.11f, -0.02f, 0.22f, -0.04f, 0.33f, -0.07f);
        r12.curveToRelative(0.2f, -0.04f, 0.4f, -0.07f, 0.61f, -0.09f);
        r12.curveToRelative(0.1f, -0.01f, 0.2f, -0.03f, 0.3f, -0.03f);
        r12.curveToRelative(0.29f, -0.02f, 0.6f, -0.04f, 0.91f, -0.04f);
        r12.curveToRelative(5.52f, 0.0f, 10.0f, 4.48f, 10.0f, 10.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _exploreOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
