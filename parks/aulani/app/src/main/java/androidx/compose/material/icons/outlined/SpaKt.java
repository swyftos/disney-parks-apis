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

/* JADX INFO: compiled from: Spa.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_spa", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Spa", "Landroidx/compose/material/icons/Icons$Outlined;", "getSpa", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SpaKt {
    private static ImageVector _spa;

    static {
    }

    public static final ImageVector getSpa(Icons.Outlined r19) {
        ImageVector r0 = _spa;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Spa", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(15.49f, 9.63f);
        r12.curveToRelative(-0.18f, -2.79f, -1.31f, -5.51f, -3.43f, -7.63f);
        r12.curveToRelative(-2.14f, 2.14f, -3.32f, 4.86f, -3.55f, 7.63f);
        r12.curveToRelative(1.28f, 0.68f, 2.46f, 1.56f, 3.49f, 2.63f);
        r12.curveToRelative(1.03f, -1.06f, 2.21f, -1.94f, 3.49f, -2.63f);
        r12.close();
        r12.moveTo(12.05f, 5.19f);
        r12.curveToRelative(0.63f, 1.03f, 1.07f, 2.18f, 1.3f, 3.38f);
        r12.curveToRelative(-0.47f, 0.3f, -0.91f, 0.63f, -1.34f, 0.98f);
        r12.curveToRelative(-0.42f, -0.34f, -0.87f, -0.67f, -1.33f, -0.97f);
        r12.curveToRelative(0.25f, -1.2f, 0.71f, -2.35f, 1.37f, -3.39f);
        r12.close();
        r12.moveTo(12.0f, 15.45f);
        r12.curveToRelative(-0.82f, -1.25f, -1.86f, -2.34f, -3.06f, -3.2f);
        r12.curveToRelative(-0.13f, -0.09f, -0.27f, -0.16f, -0.4f, -0.26f);
        r12.curveToRelative(0.13f, 0.09f, 0.27f, 0.17f, 0.39f, 0.25f);
        r12.curveTo(6.98f, 10.83f, 4.59f, 10.0f, 2.0f, 10.0f);
        r12.curveToRelative(0.0f, 5.32f, 3.36f, 9.82f, 8.03f, 11.49f);
        r12.curveToRelative(0.63f, 0.23f, 1.29f, 0.4f, 1.97f, 0.51f);
        r12.curveToRelative(0.68f, -0.12f, 1.33f, -0.29f, 1.97f, -0.51f);
        r12.curveTo(18.64f, 19.82f, 22.0f, 15.32f, 22.0f, 10.0f);
        r12.curveToRelative(-4.18f, 0.0f, -7.85f, 2.17f, -10.0f, 5.45f);
        r12.close();
        r12.moveTo(13.32f, 19.6f);
        r12.curveToRelative(-0.44f, 0.15f, -0.88f, 0.27f, -1.33f, 0.37f);
        r12.curveToRelative(-0.44f, -0.09f, -0.87f, -0.21f, -1.28f, -0.36f);
        r12.curveToRelative(-3.29f, -1.18f, -5.7f, -3.99f, -6.45f, -7.35f);
        r12.curveToRelative(1.1f, 0.26f, 2.15f, 0.71f, 3.12f, 1.33f);
        r12.lineToRelative(-0.02f, 0.01f);
        r12.curveToRelative(0.13f, 0.09f, 0.26f, 0.18f, 0.39f, 0.25f);
        r12.lineToRelative(0.07f, 0.04f);
        r12.curveToRelative(0.99f, 0.72f, 1.84f, 1.61f, 2.51f, 2.65f);
        r12.lineTo(12.0f, 19.1f);
        r12.lineToRelative(1.67f, -2.55f);
        r12.curveToRelative(0.69f, -1.05f, 1.55f, -1.95f, 2.53f, -2.66f);
        r12.lineToRelative(0.07f, -0.05f);
        r12.curveToRelative(0.09f, -0.05f, 0.18f, -0.11f, 0.27f, -0.17f);
        r12.lineToRelative(-0.01f, -0.02f);
        r12.curveToRelative(0.98f, -0.65f, 2.07f, -1.13f, 3.21f, -1.4f);
        r12.curveToRelative(-0.75f, 3.37f, -3.15f, 6.18f, -6.42f, 7.35f);
        r12.close();
        r12.moveTo(8.99f, 12.28f);
        r12.curveToRelative(-0.02f, -0.01f, -0.04f, -0.03f, -0.05f, -0.04f);
        r12.curveToRelative(0.0f, 0.0f, 0.01f, 0.0f, 0.01f, 0.01f);
        r12.curveToRelative(0.01f, 0.01f, 0.02f, 0.02f, 0.04f, 0.03f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _spa = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
