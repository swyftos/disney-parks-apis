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

/* JADX INFO: compiled from: Watch.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_watch", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Watch", "Landroidx/compose/material/icons/Icons$Rounded;", "getWatch", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class WatchKt {
    private static ImageVector _watch;

    static {
    }

    public static final ImageVector getWatch(Icons.Rounded r19) {
        ImageVector r0 = _watch;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Watch", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.0f, 12.0f);
        r12.curveToRelative(0.0f, -2.54f, -1.19f, -4.81f, -3.04f, -6.27f);
        r12.lineToRelative(-0.68f, -4.06f);
        r12.curveTo(16.12f, 0.71f, 15.28f, 0.0f, 14.31f, 0.0f);
        r12.horizontalLineTo(9.7f);
        r12.curveToRelative(-0.98f, 0.0f, -1.82f, 0.71f, -1.98f, 1.67f);
        r12.lineToRelative(-0.67f, 4.06f);
        r12.curveTo(5.19f, 7.19f, 4.0f, 9.45f, 4.0f, 12.0f);
        r12.reflectiveCurveToRelative(1.19f, 4.81f, 3.05f, 6.27f);
        r12.lineToRelative(0.67f, 4.06f);
        r12.curveToRelative(0.16f, 0.96f, 1.0f, 1.67f, 1.98f, 1.67f);
        r12.horizontalLineToRelative(4.61f);
        r12.curveToRelative(0.98f, 0.0f, 1.81f, -0.71f, 1.97f, -1.67f);
        r12.lineToRelative(0.68f, -4.06f);
        r12.curveTo(18.81f, 16.81f, 20.0f, 14.54f, 20.0f, 12.0f);
        r12.close();
        r12.moveTo(6.0f, 12.0f);
        r12.curveToRelative(0.0f, -3.31f, 2.69f, -6.0f, 6.0f, -6.0f);
        r12.reflectiveCurveToRelative(6.0f, 2.69f, 6.0f, 6.0f);
        r12.reflectiveCurveToRelative(-2.69f, 6.0f, -6.0f, 6.0f);
        r12.reflectiveCurveToRelative(-6.0f, -2.69f, -6.0f, -6.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _watch = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
