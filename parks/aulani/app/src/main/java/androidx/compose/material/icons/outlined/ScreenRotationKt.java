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

/* JADX INFO: compiled from: ScreenRotation.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_screenRotation", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ScreenRotation", "Landroidx/compose/material/icons/Icons$Outlined;", "getScreenRotation", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ScreenRotationKt {
    private static ImageVector _screenRotation;

    static {
    }

    public static final ImageVector getScreenRotation(Icons.Outlined r19) {
        ImageVector r0 = _screenRotation;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.ScreenRotation", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(16.48f, 2.52f);
        r12.curveToRelative(3.27f, 1.55f, 5.61f, 4.72f, 5.97f, 8.48f);
        r12.horizontalLineToRelative(1.5f);
        r12.curveTo(23.44f, 4.84f, 18.29f, 0.0f, 12.0f, 0.0f);
        r12.lineToRelative(-0.66f, 0.03f);
        r12.lineToRelative(3.81f, 3.81f);
        r12.lineToRelative(1.33f, -1.32f);
        r12.close();
        r12.moveTo(10.23f, 1.75f);
        r12.curveToRelative(-0.59f, -0.59f, -1.54f, -0.59f, -2.12f, 0.0f);
        r12.lineTo(1.75f, 8.11f);
        r12.curveToRelative(-0.59f, 0.59f, -0.59f, 1.54f, 0.0f, 2.12f);
        r12.lineToRelative(12.02f, 12.02f);
        r12.curveToRelative(0.59f, 0.59f, 1.54f, 0.59f, 2.12f, 0.0f);
        r12.lineToRelative(6.36f, -6.36f);
        r12.curveToRelative(0.59f, -0.59f, 0.59f, -1.54f, 0.0f, -2.12f);
        r12.lineTo(10.23f, 1.75f);
        r12.close();
        r12.moveTo(14.83f, 21.19f);
        r12.lineTo(2.81f, 9.17f);
        r12.lineToRelative(6.36f, -6.36f);
        r12.lineToRelative(12.02f, 12.02f);
        r12.lineToRelative(-6.36f, 6.36f);
        r12.close();
        r12.moveTo(7.52f, 21.48f);
        r12.curveTo(4.25f, 19.94f, 1.91f, 16.76f, 1.55f, 13.0f);
        r12.lineTo(0.05f, 13.0f);
        r12.curveTo(0.56f, 19.16f, 5.71f, 24.0f, 12.0f, 24.0f);
        r12.lineToRelative(0.66f, -0.03f);
        r12.lineToRelative(-3.81f, -3.81f);
        r12.lineToRelative(-1.33f, 1.32f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _screenRotation = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
