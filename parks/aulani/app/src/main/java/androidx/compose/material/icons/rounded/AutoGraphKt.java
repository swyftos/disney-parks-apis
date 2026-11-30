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

/* JADX INFO: compiled from: AutoGraph.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_autoGraph", "Landroidx/compose/ui/graphics/vector/ImageVector;", "AutoGraph", "Landroidx/compose/material/icons/Icons$Rounded;", "getAutoGraph", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AutoGraphKt {
    private static ImageVector _autoGraph;

    static {
    }

    public static final ImageVector getAutoGraph(Icons.Rounded r19) {
        ImageVector r0 = _autoGraph;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.AutoGraph", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(14.06f, 9.94f);
        r12.lineTo(13.0f, 9.45f);
        r12.curveToRelative(-0.39f, -0.18f, -0.39f, -0.73f, 0.0f, -0.91f);
        r12.lineToRelative(1.06f, -0.49f);
        r12.lineTo(14.55f, 7.0f);
        r12.curveToRelative(0.18f, -0.39f, 0.73f, -0.39f, 0.91f, 0.0f);
        r12.lineToRelative(0.49f, 1.06f);
        r12.lineTo(17.0f, 8.55f);
        r12.curveToRelative(0.39f, 0.18f, 0.39f, 0.73f, 0.0f, 0.91f);
        r12.lineToRelative(-1.06f, 0.49f);
        r12.lineTo(15.45f, 11.0f);
        r12.curveToRelative(-0.18f, 0.39f, -0.73f, 0.39f, -0.91f, 0.0f);
        r12.lineTo(14.06f, 9.94f);
        r12.close();
        r12.moveTo(4.45f, 13.0f);
        r12.lineToRelative(0.49f, -1.06f);
        r12.lineTo(6.0f, 11.45f);
        r12.curveToRelative(0.39f, -0.18f, 0.39f, -0.73f, 0.0f, -0.91f);
        r12.lineToRelative(-1.06f, -0.49f);
        r12.lineTo(4.45f, 9.0f);
        r12.curveTo(4.28f, 8.61f, 3.72f, 8.61f, 3.55f, 9.0f);
        r12.lineToRelative(-0.49f, 1.06f);
        r12.lineTo(2.0f, 10.55f);
        r12.curveToRelative(-0.39f, 0.18f, -0.39f, 0.73f, 0.0f, 0.91f);
        r12.lineToRelative(1.06f, 0.49f);
        r12.lineTo(3.55f, 13.0f);
        r12.curveTo(3.72f, 13.39f, 4.28f, 13.39f, 4.45f, 13.0f);
        r12.close();
        r12.moveTo(8.96f, 7.99f);
        r12.lineToRelative(0.63f, -1.4f);
        r12.lineToRelative(1.4f, -0.63f);
        r12.curveToRelative(0.39f, -0.18f, 0.39f, -0.73f, 0.0f, -0.91f);
        r12.lineToRelative(-1.4f, -0.63f);
        r12.lineToRelative(-0.63f, -1.4f);
        r12.curveToRelative(-0.18f, -0.39f, -0.73f, -0.39f, -0.91f, 0.0f);
        r12.lineToRelative(-0.63f, 1.4f);
        r12.lineToRelative(-1.4f, 0.63f);
        r12.curveToRelative(-0.39f, 0.18f, -0.39f, 0.73f, 0.0f, 0.91f);
        r12.lineToRelative(1.4f, 0.63f);
        r12.lineToRelative(0.63f, 1.4f);
        r12.curveTo(8.22f, 8.38f, 8.78f, 8.38f, 8.96f, 7.99f);
        r12.close();
        r12.moveTo(22.34f, 8.27f);
        r12.curveToRelative(-0.4f, -0.4f, -1.07f, -0.39f, -1.45f, 0.04f);
        r12.lineToRelative(-6.39f, 7.18f);
        r12.lineToRelative(-3.29f, -3.29f);
        r12.curveToRelative(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        r12.lineToRelative(-6.04f, 6.05f);
        r12.curveToRelative(-0.41f, 0.41f, -0.41f, 1.09f, 0.0f, 1.5f);
        r12.curveToRelative(0.41f, 0.41f, 1.09f, 0.41f, 1.5f, 0.0f);
        r12.lineToRelative(5.25f, -5.26f);
        r12.lineToRelative(3.25f, 3.25f);
        r12.curveToRelative(0.41f, 0.41f, 1.07f, 0.39f, 1.45f, -0.04f);
        r12.lineToRelative(7.17f, -8.07f);
        r12.curveTo(22.73f, 9.24f, 22.71f, 8.64f, 22.34f, 8.27f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _autoGraph = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
