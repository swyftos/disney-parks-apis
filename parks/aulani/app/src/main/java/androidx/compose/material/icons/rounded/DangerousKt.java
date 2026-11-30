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

/* JADX INFO: compiled from: Dangerous.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_dangerous", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Dangerous", "Landroidx/compose/material/icons/Icons$Rounded;", "getDangerous", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DangerousKt {
    private static ImageVector _dangerous;

    static {
    }

    public static final ImageVector getDangerous(Icons.Rounded r19) {
        ImageVector r0 = _dangerous;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Dangerous", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(14.9f, 3.0f);
        r12.horizontalLineTo(9.1f);
        r12.curveTo(8.57f, 3.0f, 8.06f, 3.21f, 7.68f, 3.59f);
        r12.lineToRelative(-4.1f, 4.1f);
        r12.curveTo(3.21f, 8.06f, 3.0f, 8.57f, 3.0f, 9.1f);
        r12.verticalLineToRelative(5.8f);
        r12.curveToRelative(0.0f, 0.53f, 0.21f, 1.04f, 0.59f, 1.41f);
        r12.lineToRelative(4.1f, 4.1f);
        r12.curveTo(8.06f, 20.79f, 8.57f, 21.0f, 9.1f, 21.0f);
        r12.horizontalLineToRelative(5.8f);
        r12.curveToRelative(0.53f, 0.0f, 1.04f, -0.21f, 1.41f, -0.59f);
        r12.lineToRelative(4.1f, -4.1f);
        r12.curveTo(20.79f, 15.94f, 21.0f, 15.43f, 21.0f, 14.9f);
        r12.verticalLineTo(9.1f);
        r12.curveToRelative(0.0f, -0.53f, -0.21f, -1.04f, -0.59f, -1.41f);
        r12.lineToRelative(-4.1f, -4.1f);
        r12.curveTo(15.94f, 3.21f, 15.43f, 3.0f, 14.9f, 3.0f);
        r12.close();
        r12.moveTo(15.54f, 15.54f);
        r12.lineTo(15.54f, 15.54f);
        r12.curveToRelative(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        r12.lineTo(12.0f, 13.41f);
        r12.lineToRelative(-2.12f, 2.12f);
        r12.curveToRelative(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        r12.lineTo(10.59f, 12.0f);
        r12.lineTo(8.46f, 9.88f);
        r12.curveToRelative(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        r12.lineTo(12.0f, 10.59f);
        r12.lineToRelative(2.12f, -2.12f);
        r12.curveToRelative(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        r12.lineTo(13.41f, 12.0f);
        r12.lineToRelative(2.12f, 2.12f);
        r12.curveTo(15.93f, 14.51f, 15.93f, 15.15f, 15.54f, 15.54f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _dangerous = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
