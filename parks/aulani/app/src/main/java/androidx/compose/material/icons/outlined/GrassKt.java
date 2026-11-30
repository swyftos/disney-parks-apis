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

/* JADX INFO: compiled from: Grass.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_grass", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Grass", "Landroidx/compose/material/icons/Icons$Outlined;", "getGrass", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class GrassKt {
    private static ImageVector _grass;

    static {
    }

    public static final ImageVector getGrass(Icons.Outlined r19) {
        ImageVector r0 = _grass;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Grass", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 20.0f);
        r12.horizontalLineTo(2.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(5.75f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveTo(7.02f, 15.19f, 4.81f, 12.99f, 2.0f, 12.26f);
        r12.curveTo(2.64f, 12.1f, 3.31f, 12.0f, 4.0f, 12.0f);
        r12.curveTo(8.42f, 12.0f, 12.0f, 15.58f, 12.0f, 20.0f);
        r12.close();
        r12.moveTo(22.0f, 12.26f);
        r12.curveTo(21.36f, 12.1f, 20.69f, 12.0f, 20.0f, 12.0f);
        r12.curveToRelative(-2.93f, 0.0f, -5.48f, 1.58f, -6.88f, 3.93f);
        r12.curveToRelative(0.29f, 0.66f, 0.53f, 1.35f, 0.67f, 2.07f);
        r12.curveToRelative(0.13f, 0.65f, 0.2f, 1.32f, 0.2f, 2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.horizontalLineToRelative(6.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(-5.75f);
        r12.curveTo(16.98f, 15.19f, 19.19f, 12.99f, 22.0f, 12.26f);
        r12.close();
        r12.moveTo(15.64f, 11.02f);
        r12.curveToRelative(0.78f, -2.09f, 2.23f, -3.84f, 4.09f, -5.0f);
        r12.curveTo(15.44f, 6.16f, 12.0f, 9.67f, 12.0f, 14.0f);
        r12.curveToRelative(0.0f, 0.01f, 0.0f, 0.02f, 0.0f, 0.02f);
        r12.curveTo(12.95f, 12.75f, 14.2f, 11.72f, 15.64f, 11.02f);
        r12.close();
        r12.moveTo(11.42f, 8.85f);
        r12.curveTo(10.58f, 6.66f, 8.88f, 4.89f, 6.7f, 4.0f);
        r12.curveTo(8.14f, 5.86f, 9.0f, 8.18f, 9.0f, 10.71f);
        r12.curveToRelative(0.0f, 0.21f, -0.03f, 0.41f, -0.04f, 0.61f);
        r12.curveToRelative(0.43f, 0.24f, 0.83f, 0.52f, 1.22f, 0.82f);
        r12.curveTo(10.39f, 10.96f, 10.83f, 9.85f, 11.42f, 8.85f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _grass = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
