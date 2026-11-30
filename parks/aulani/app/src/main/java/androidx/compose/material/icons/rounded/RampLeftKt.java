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

/* JADX INFO: compiled from: RampLeft.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_rampLeft", "Landroidx/compose/ui/graphics/vector/ImageVector;", "RampLeft", "Landroidx/compose/material/icons/Icons$Rounded;", "getRampLeft", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RampLeftKt {
    private static ImageVector _rampLeft;

    static {
    }

    public static final ImageVector getRampLeft(Icons.Rounded r19) {
        ImageVector r0 = _rampLeft;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.RampLeft", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 21.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.verticalLineTo(6.83f);
        r12.lineToRelative(-0.88f, 0.88f);
        r12.curveTo(9.73f, 8.1f, 9.1f, 8.1f, 8.71f, 7.71f);
        r12.curveToRelative(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        r12.lineToRelative(2.59f, -2.59f);
        r12.curveToRelative(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        r12.lineToRelative(2.59f, 2.59f);
        r12.curveToRelative(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        r12.curveToRelative(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        r12.lineTo(13.0f, 6.83f);
        r12.verticalLineToRelative(0.0f);
        r12.verticalLineTo(9.0f);
        r12.curveToRelative(0.0f, 3.62f, 2.89f, 6.22f, 4.97f, 7.62f);
        r12.curveToRelative(0.52f, 0.35f, 0.59f, 1.09f, 0.14f, 1.53f);
        r12.curveToRelative(-0.33f, 0.33f, -0.87f, 0.4f, -1.26f, 0.13f);
        r12.curveToRelative(-1.59f, -1.06f, -2.89f, -2.28f, -3.85f, -3.59f);
        r12.lineToRelative(0.0f, 5.3f);
        r12.curveTo(13.0f, 20.55f, 12.55f, 21.0f, 12.0f, 21.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _rampLeft = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
