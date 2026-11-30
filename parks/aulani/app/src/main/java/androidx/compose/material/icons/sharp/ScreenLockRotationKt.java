package androidx.compose.material.icons.sharp;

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

/* JADX INFO: compiled from: ScreenLockRotation.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_screenLockRotation", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ScreenLockRotation", "Landroidx/compose/material/icons/Icons$Sharp;", "getScreenLockRotation", "(Landroidx/compose/material/icons/Icons$Sharp;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ScreenLockRotationKt {
    private static ImageVector _screenLockRotation;

    static {
    }

    public static final ImageVector getScreenLockRotation(Icons.Sharp r19) {
        ImageVector r0 = _screenLockRotation;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Sharp.ScreenLockRotation", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(7.52f, 21.48f);
        r12.curveTo(4.25f, 19.94f, 1.91f, 16.76f, 1.55f, 13.0f);
        r12.lineTo(0.05f, 13.0f);
        r12.curveTo(0.56f, 19.16f, 5.71f, 24.0f, 12.0f, 24.0f);
        r12.lineToRelative(0.66f, -0.03f);
        r12.lineToRelative(-3.81f, -3.82f);
        r12.lineToRelative(-1.33f, 1.33f);
        r12.close();
        r12.moveTo(20.05f, 4.0f);
        r12.verticalLineToRelative(-0.36f);
        r12.curveToRelative(0.0f, -1.31f, -0.94f, -2.5f, -2.24f, -2.63f);
        r12.curveToRelative(-1.5f, -0.15f, -2.76f, 1.02f, -2.76f, 2.49f);
        r12.lineTo(15.05f, 4.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.verticalLineToRelative(6.0f);
        r12.horizontalLineToRelative(7.0f);
        r12.lineTo(21.05f, 4.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.close();
        r12.moveTo(19.25f, 4.0f);
        r12.horizontalLineToRelative(-3.4f);
        r12.verticalLineToRelative(-0.5f);
        r12.curveToRelative(0.0f, -0.94f, 0.76f, -1.7f, 1.7f, -1.7f);
        r12.reflectiveCurveToRelative(1.7f, 0.76f, 1.7f, 1.7f);
        r12.lineTo(19.25f, 4.0f);
        r12.close();
        r12.moveTo(19.73f, 11.2f);
        r12.lineToRelative(-1.41f, 1.41f);
        r12.lineToRelative(2.22f, 2.22f);
        r12.lineToRelative(-5.66f, 5.66f);
        r12.lineTo(3.56f, 9.17f);
        r12.lineToRelative(5.66f, -5.66f);
        r12.lineToRelative(2.1f, 2.1f);
        r12.lineToRelative(1.41f, -1.41f);
        r12.lineTo(9.22f, 0.69f);
        r12.lineTo(0.74f, 9.17f);
        r12.lineToRelative(14.14f, 14.14f);
        r12.lineToRelative(8.48f, -8.48f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _screenLockRotation = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
