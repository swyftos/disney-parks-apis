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

/* JADX INFO: compiled from: UpdateDisabled.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_updateDisabled", "Landroidx/compose/ui/graphics/vector/ImageVector;", "UpdateDisabled", "Landroidx/compose/material/icons/Icons$Rounded;", "getUpdateDisabled", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class UpdateDisabledKt {
    private static ImageVector _updateDisabled;

    static {
    }

    public static final ImageVector getUpdateDisabled(Icons.Rounded r19) {
        ImageVector r0 = _updateDisabled;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.UpdateDisabled", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.49f, 20.49f);
        r12.lineTo(3.51f, 3.51f);
        r12.curveToRelative(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        r12.lineToRelative(2.31f, 2.31f);
        r12.curveTo(3.57f, 8.56f, 3.05f, 10.09f, 3.0f, 11.74f);
        r12.curveTo(2.86f, 16.83f, 6.94f, 21.0f, 12.0f, 21.0f);
        r12.curveToRelative(1.76f, 0.0f, 3.39f, -0.52f, 4.78f, -1.39f);
        r12.lineToRelative(2.29f, 2.29f);
        r12.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveTo(20.88f, 21.51f, 20.88f, 20.88f, 20.49f, 20.49f);
        r12.close();
        r12.moveTo(10.72f, 18.89f);
        r12.curveToRelative(-2.78f, -0.49f, -5.04f, -2.71f, -5.58f, -5.47f);
        r12.curveToRelative(-0.34f, -1.72f, -0.03f, -3.36f, 0.72f, -4.73f);
        r12.lineToRelative(9.46f, 9.46f);
        r12.curveTo(13.98f, 18.87f, 12.4f, 19.18f, 10.72f, 18.89f);
        r12.close();
        r12.moveTo(13.0f, 8.0f);
        r12.verticalLineToRelative(2.17f);
        r12.lineToRelative(-2.0f, -2.0f);
        r12.verticalLineTo(8.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.reflectiveCurveTo(13.0f, 7.45f, 13.0f, 8.0f);
        r12.close();
        r12.moveTo(20.72f, 14.23f);
        r12.curveToRelative(-0.23f, 0.92f, -0.61f, 1.77f, -1.1f, 2.55f);
        r12.lineToRelative(-1.47f, -1.47f);
        r12.curveToRelative(0.27f, -0.5f, 0.49f, -1.03f, 0.63f, -1.59f);
        r12.curveTo(18.89f, 13.3f, 19.29f, 13.0f, 19.73f, 13.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveTo(20.38f, 13.0f, 20.88f, 13.61f, 20.72f, 14.23f);
        r12.close();
        r12.moveTo(7.24f, 4.41f);
        r12.curveToRelative(1.46f, -0.93f, 3.18f, -1.45f, 5.0f, -1.41f);
        r12.curveToRelative(2.65f, 0.07f, 5.0f, 1.28f, 6.6f, 3.16f);
        r12.lineToRelative(1.31f, -1.31f);
        r12.curveTo(20.46f, 4.54f, 21.0f, 4.76f, 21.0f, 5.21f);
        r12.verticalLineTo(9.5f);
        r12.curveToRelative(0.0f, 0.28f, -0.22f, 0.5f, -0.5f, 0.5f);
        r12.horizontalLineToRelative(-4.29f);
        r12.curveToRelative(-0.45f, 0.0f, -0.67f, -0.54f, -0.35f, -0.85f);
        r12.lineToRelative(1.55f, -1.55f);
        r12.curveTo(16.12f, 6.02f, 14.18f, 5.0f, 12.0f, 5.0f);
        r12.curveToRelative(-1.2f, 0.0f, -2.33f, 0.31f, -3.32f, 0.85f);
        r12.lineTo(7.24f, 4.41f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _updateDisabled = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
