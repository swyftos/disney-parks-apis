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

/* JADX INFO: compiled from: KeyOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_keyOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "KeyOff", "Landroidx/compose/material/icons/Icons$Outlined;", "getKeyOff", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class KeyOffKt {
    private static ImageVector _keyOff;

    static {
    }

    public static final ImageVector getKeyOff(Icons.Outlined r19) {
        ImageVector r0 = _keyOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.KeyOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(10.7f, 13.53f);
        r12.lineToRelative(-1.71f, -1.71f);
        r12.curveTo(9.0f, 11.88f, 9.0f, 11.94f, 9.0f, 12.0f);
        r12.curveToRelative(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        r12.reflectiveCurveToRelative(-2.0f, -0.9f, -2.0f, -2.0f);
        r12.reflectiveCurveToRelative(0.9f, -2.0f, 2.0f, -2.0f);
        r12.curveToRelative(0.06f, 0.0f, 0.12f, 0.0f, 0.18f, 0.01f);
        r12.lineTo(5.47f, 8.3f);
        r12.curveTo(4.02f, 8.9f, 3.0f, 10.33f, 3.0f, 12.0f);
        r12.curveToRelative(0.0f, 2.21f, 1.79f, 4.0f, 4.0f, 4.0f);
        r12.curveTo(8.67f, 16.0f, 10.1f, 14.98f, 10.7f, 13.53f);
        r12.close();
        r12.moveTo(12.19f, 15.02f);
        r12.curveTo(11.15f, 16.8f, 9.21f, 18.0f, 7.0f, 18.0f);
        r12.curveToRelative(-3.31f, 0.0f, -6.0f, -2.69f, -6.0f, -6.0f);
        r12.curveToRelative(0.0f, -2.21f, 1.2f, -4.15f, 2.98f, -5.19f);
        r12.lineTo(1.39f, 4.22f);
        r12.lineToRelative(1.41f, -1.41f);
        r12.lineToRelative(18.38f, 18.38f);
        r12.lineToRelative(-1.41f, 1.41f);
        r12.lineTo(12.19f, 15.02f);
        r12.close();
        r12.moveTo(16.26f, 13.43f);
        r12.lineToRelative(1.24f, -0.93f);
        r12.lineToRelative(1.81f, 1.36f);
        r12.lineTo(21.17f, 12.0f);
        r12.lineToRelative(-1.0f, -1.0f);
        r12.lineToRelative(-6.34f, 0.0f);
        r12.lineToRelative(-2.0f, -2.0f);
        r12.lineTo(21.0f, 9.0f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.lineToRelative(3.0f, 3.0f);
        r12.lineToRelative(-4.5f, 4.5f);
        r12.lineToRelative(-0.69f, -0.51f);
        r12.lineTo(16.26f, 13.43f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _keyOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
