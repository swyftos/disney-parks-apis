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

/* JADX INFO: compiled from: VisibilityOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_visibilityOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "VisibilityOff", "Landroidx/compose/material/icons/Icons$Outlined;", "getVisibilityOff", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class VisibilityOffKt {
    private static ImageVector _visibilityOff;

    static {
    }

    public static final ImageVector getVisibilityOff(Icons.Outlined r19) {
        ImageVector r0 = _visibilityOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.VisibilityOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 6.0f);
        r12.curveToRelative(3.79f, 0.0f, 7.17f, 2.13f, 8.82f, 5.5f);
        r12.curveToRelative(-0.59f, 1.22f, -1.42f, 2.27f, -2.41f, 3.12f);
        r12.lineToRelative(1.41f, 1.41f);
        r12.curveToRelative(1.39f, -1.23f, 2.49f, -2.77f, 3.18f, -4.53f);
        r12.curveTo(21.27f, 7.11f, 17.0f, 4.0f, 12.0f, 4.0f);
        r12.curveToRelative(-1.27f, 0.0f, -2.49f, 0.2f, -3.64f, 0.57f);
        r12.lineToRelative(1.65f, 1.65f);
        r12.curveTo(10.66f, 6.09f, 11.32f, 6.0f, 12.0f, 6.0f);
        r12.close();
        r12.moveTo(10.93f, 7.14f);
        r12.lineTo(13.0f, 9.21f);
        r12.curveToRelative(0.57f, 0.25f, 1.03f, 0.71f, 1.28f, 1.28f);
        r12.lineToRelative(2.07f, 2.07f);
        r12.curveToRelative(0.08f, -0.34f, 0.14f, -0.7f, 0.14f, -1.07f);
        r12.curveTo(16.5f, 9.01f, 14.48f, 7.0f, 12.0f, 7.0f);
        r12.curveToRelative(-0.37f, 0.0f, -0.72f, 0.05f, -1.07f, 0.14f);
        r12.close();
        r12.moveTo(2.01f, 3.87f);
        r12.lineToRelative(2.68f, 2.68f);
        r12.curveTo(3.06f, 7.83f, 1.77f, 9.53f, 1.0f, 11.5f);
        r12.curveTo(2.73f, 15.89f, 7.0f, 19.0f, 12.0f, 19.0f);
        r12.curveToRelative(1.52f, 0.0f, 2.98f, -0.29f, 4.32f, -0.82f);
        r12.lineToRelative(3.42f, 3.42f);
        r12.lineToRelative(1.41f, -1.41f);
        r12.lineTo(3.42f, 2.45f);
        r12.lineTo(2.01f, 3.87f);
        r12.close();
        r12.moveTo(9.51f, 11.37f);
        r12.lineToRelative(2.61f, 2.61f);
        r12.curveToRelative(-0.04f, 0.01f, -0.08f, 0.02f, -0.12f, 0.02f);
        r12.curveToRelative(-1.38f, 0.0f, -2.5f, -1.12f, -2.5f, -2.5f);
        r12.curveToRelative(0.0f, -0.05f, 0.01f, -0.08f, 0.01f, -0.13f);
        r12.close();
        r12.moveTo(6.11f, 7.97f);
        r12.lineToRelative(1.75f, 1.75f);
        r12.curveToRelative(-0.23f, 0.55f, -0.36f, 1.15f, -0.36f, 1.78f);
        r12.curveToRelative(0.0f, 2.48f, 2.02f, 4.5f, 4.5f, 4.5f);
        r12.curveToRelative(0.63f, 0.0f, 1.23f, -0.13f, 1.77f, -0.36f);
        r12.lineToRelative(0.98f, 0.98f);
        r12.curveToRelative(-0.88f, 0.24f, -1.8f, 0.38f, -2.75f, 0.38f);
        r12.curveToRelative(-3.79f, 0.0f, -7.17f, -2.13f, -8.82f, -5.5f);
        r12.curveToRelative(0.7f, -1.43f, 1.72f, -2.61f, 2.93f, -3.53f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _visibilityOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
