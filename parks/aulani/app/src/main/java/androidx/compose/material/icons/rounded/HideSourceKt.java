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

/* JADX INFO: compiled from: HideSource.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_hideSource", "Landroidx/compose/ui/graphics/vector/ImageVector;", "HideSource", "Landroidx/compose/material/icons/Icons$Rounded;", "getHideSource", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class HideSourceKt {
    private static ImageVector _hideSource;

    static {
    }

    public static final ImageVector getHideSource(Icons.Rounded r19) {
        ImageVector r0 = _hideSource;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.HideSource", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(2.1f, 3.51f);
        r12.lineTo(2.1f, 3.51f);
        r12.curveTo(1.71f, 3.9f, 1.71f, 4.54f, 2.1f, 4.93f);
        r12.lineToRelative(1.56f, 1.56f);
        r12.curveToRelative(-1.25f, 1.88f, -1.88f, 4.2f, -1.59f, 6.69f);
        r12.curveToRelative(0.52f, 4.54f, 4.21f, 8.23f, 8.75f, 8.75f);
        r12.curveToRelative(2.49f, 0.29f, 4.81f, -0.34f, 6.69f, -1.59f);
        r12.lineToRelative(1.56f, 1.56f);
        r12.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        r12.lineTo(3.51f, 3.51f);
        r12.curveTo(3.12f, 3.12f, 2.49f, 3.12f, 2.1f, 3.51f);
        r12.close();
        r12.moveTo(12.0f, 20.0f);
        r12.curveToRelative(-4.41f, 0.0f, -8.0f, -3.59f, -8.0f, -8.0f);
        r12.curveToRelative(0.0f, -1.48f, 0.41f, -2.86f, 1.12f, -4.06f);
        r12.lineToRelative(10.94f, 10.94f);
        r12.curveTo(14.86f, 19.59f, 13.48f, 20.0f, 12.0f, 20.0f);
        r12.close();
        r12.moveTo(7.94f, 5.12f);
        r12.lineTo(6.49f, 3.66f);
        r12.curveTo(8.07f, 2.61f, 9.96f, 2.0f, 12.0f, 2.0f);
        r12.curveToRelative(5.52f, 0.0f, 10.0f, 4.48f, 10.0f, 10.0f);
        r12.curveToRelative(0.0f, 2.04f, -0.61f, 3.93f, -1.66f, 5.51f);
        r12.lineToRelative(-1.46f, -1.46f);
        r12.curveTo(19.59f, 14.86f, 20.0f, 13.48f, 20.0f, 12.0f);
        r12.curveToRelative(0.0f, -4.41f, -3.59f, -8.0f, -8.0f, -8.0f);
        r12.curveTo(10.52f, 4.0f, 9.14f, 4.41f, 7.94f, 5.12f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _hideSource = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
