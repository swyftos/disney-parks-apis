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

/* JADX INFO: compiled from: AutoAwesome.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_autoAwesome", "Landroidx/compose/ui/graphics/vector/ImageVector;", "AutoAwesome", "Landroidx/compose/material/icons/Icons$Rounded;", "getAutoAwesome", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AutoAwesomeKt {
    private static ImageVector _autoAwesome;

    static {
    }

    public static final ImageVector getAutoAwesome(Icons.Rounded r19) {
        ImageVector r0 = _autoAwesome;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.AutoAwesome", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(19.46f, 8.0f);
        r12.lineToRelative(0.79f, -1.75f);
        r12.lineTo(22.0f, 5.46f);
        r12.curveToRelative(0.39f, -0.18f, 0.39f, -0.73f, 0.0f, -0.91f);
        r12.lineToRelative(-1.75f, -0.79f);
        r12.lineTo(19.46f, 2.0f);
        r12.curveToRelative(-0.18f, -0.39f, -0.73f, -0.39f, -0.91f, 0.0f);
        r12.lineToRelative(-0.79f, 1.75f);
        r12.lineTo(16.0f, 4.54f);
        r12.curveToRelative(-0.39f, 0.18f, -0.39f, 0.73f, 0.0f, 0.91f);
        r12.lineToRelative(1.75f, 0.79f);
        r12.lineTo(18.54f, 8.0f);
        r12.curveTo(18.72f, 8.39f, 19.28f, 8.39f, 19.46f, 8.0f);
        r12.close();
        r12.moveTo(11.5f, 9.5f);
        r12.lineTo(9.91f, 6.0f);
        r12.curveTo(9.56f, 5.22f, 8.44f, 5.22f, 8.09f, 6.0f);
        r12.lineTo(6.5f, 9.5f);
        r12.lineTo(3.0f, 11.09f);
        r12.curveToRelative(-0.78f, 0.36f, -0.78f, 1.47f, 0.0f, 1.82f);
        r12.lineToRelative(3.5f, 1.59f);
        r12.lineTo(8.09f, 18.0f);
        r12.curveToRelative(0.36f, 0.78f, 1.47f, 0.78f, 1.82f, 0.0f);
        r12.lineToRelative(1.59f, -3.5f);
        r12.lineToRelative(3.5f, -1.59f);
        r12.curveToRelative(0.78f, -0.36f, 0.78f, -1.47f, 0.0f, -1.82f);
        r12.lineTo(11.5f, 9.5f);
        r12.close();
        r12.moveTo(18.54f, 16.0f);
        r12.lineToRelative(-0.79f, 1.75f);
        r12.lineTo(16.0f, 18.54f);
        r12.curveToRelative(-0.39f, 0.18f, -0.39f, 0.73f, 0.0f, 0.91f);
        r12.lineToRelative(1.75f, 0.79f);
        r12.lineTo(18.54f, 22.0f);
        r12.curveToRelative(0.18f, 0.39f, 0.73f, 0.39f, 0.91f, 0.0f);
        r12.lineToRelative(0.79f, -1.75f);
        r12.lineTo(22.0f, 19.46f);
        r12.curveToRelative(0.39f, -0.18f, 0.39f, -0.73f, 0.0f, -0.91f);
        r12.lineToRelative(-1.75f, -0.79f);
        r12.lineTo(19.46f, 16.0f);
        r12.curveTo(19.28f, 15.61f, 18.72f, 15.61f, 18.54f, 16.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _autoAwesome = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
