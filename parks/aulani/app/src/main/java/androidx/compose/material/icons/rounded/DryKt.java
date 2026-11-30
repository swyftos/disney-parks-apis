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

/* JADX INFO: compiled from: Dry.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_dry", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Dry", "Landroidx/compose/material/icons/Icons$Rounded;", "getDry", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DryKt {
    private static ImageVector _dry;

    static {
    }

    public static final ImageVector getDry(Icons.Rounded r19) {
        ImageVector r0 = _dry;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Dry", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(1.94f, 11.79f);
        r12.curveTo(1.34f, 12.36f, 1.0f, 13.14f, 1.0f, 13.97f);
        r12.verticalLineTo(20.0f);
        r12.curveToRelative(0.0f, 1.66f, 1.34f, 3.0f, 3.0f, 3.0f);
        r12.lineToRelative(13.68f, 0.0f);
        r12.curveToRelative(0.65f, 0.0f, 1.25f, -0.47f, 1.32f, -1.12f);
        r12.curveToRelative(0.08f, -0.75f, -0.51f, -1.38f, -1.24f, -1.38f);
        r12.horizontalLineTo(12.5f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f);
        r12.lineToRelative(7.18f, 0.0f);
        r12.curveToRelative(0.65f, 0.0f, 1.25f, -0.47f, 1.32f, -1.12f);
        r12.curveToRelative(0.08f, -0.75f, -0.51f, -1.38f, -1.24f, -1.38f);
        r12.horizontalLineTo(12.5f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f);
        r12.lineToRelative(8.18f, 0.0f);
        r12.curveToRelative(0.65f, 0.0f, 1.25f, -0.47f, 1.32f, -1.12f);
        r12.curveToRelative(0.08f, -0.75f, -0.51f, -1.38f, -1.24f, -1.38f);
        r12.horizontalLineTo(12.5f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f);
        r12.lineToRelative(6.18f, 0.0f);
        r12.curveToRelative(0.65f, 0.0f, 1.25f, -0.47f, 1.32f, -1.12f);
        r12.curveToRelative(0.08f, -0.75f, -0.51f, -1.38f, -1.24f, -1.38f);
        r12.horizontalLineTo(8.86f);
        r12.lineToRelative(1.49f, -2.61f);
        r12.curveToRelative(0.09f, -0.16f, 0.14f, -0.33f, 0.14f, -0.53f);
        r12.curveToRelative(0.0f, -0.26f, -0.09f, -0.5f, -0.26f, -0.7f);
        r12.lineTo(9.81f, 5.71f);
        r12.curveTo(9.43f, 5.32f, 8.8f, 5.3f, 8.4f, 5.68f);
        r12.lineTo(1.94f, 11.79f);
        r12.close();
        r12.moveTo(16.99f, 8.07f);
        r12.curveToRelative(0.0f, 0.52f, -0.42f, 0.93f, -0.93f, 0.93f);
        r12.curveToRelative(-0.52f, 0.0f, -0.93f, -0.42f, -0.93f, -0.93f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.03f, -0.67f, -0.22f, -1.33f, -0.71f, -1.86f);
        r12.lineToRelative(-0.07f, -0.06f);
        r12.curveToRelative(-0.9f, -0.89f, -1.38f, -2.03f, -1.34f, -3.22f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveTo(13.0f, 2.42f, 13.42f, 2.0f, 13.93f, 2.0f);
        r12.curveToRelative(0.51f, 0.0f, 0.93f, 0.42f, 0.93f, 0.93f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(-0.03f, 0.67f, 0.22f, 1.33f, 0.71f, 1.86f);
        r12.lineToRelative(0.07f, 0.07f);
        r12.curveTo(16.55f, 5.74f, 17.03f, 6.88f, 16.99f, 8.07f);
        r12.lineTo(16.99f, 8.07f);
        r12.close();
        r12.moveTo(21.0f, 8.07f);
        r12.curveTo(21.0f, 8.58f, 20.58f, 9.0f, 20.06f, 9.0f);
        r12.reflectiveCurveToRelative(-0.93f, -0.42f, -0.93f, -0.93f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.03f, -0.67f, -0.22f, -1.33f, -0.71f, -1.86f);
        r12.lineToRelative(-0.07f, -0.06f);
        r12.curveToRelative(-0.9f, -0.89f, -1.38f, -2.03f, -1.34f, -3.22f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.0f, -0.51f, 0.42f, -0.93f, 0.93f, -0.93f);
        r12.reflectiveCurveToRelative(0.93f, 0.42f, 0.93f, 0.93f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(-0.03f, 0.67f, 0.22f, 1.33f, 0.71f, 1.86f);
        r12.lineToRelative(0.07f, 0.07f);
        r12.curveTo(20.55f, 5.74f, 21.03f, 6.88f, 21.0f, 8.07f);
        r12.lineTo(21.0f, 8.07f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _dry = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
