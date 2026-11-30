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

/* JADX INFO: compiled from: AutoGraph.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_autoGraph", "Landroidx/compose/ui/graphics/vector/ImageVector;", "AutoGraph", "Landroidx/compose/material/icons/Icons$Outlined;", "getAutoGraph", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AutoGraphKt {
    private static ImageVector _autoGraph;

    static {
    }

    public static final ImageVector getAutoGraph(Icons.Outlined r18) {
        ImageVector r0 = _autoGraph;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.AutoGraph", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(14.06f, 9.94f);
        r2.lineTo(12.0f, 9.0f);
        r2.lineToRelative(2.06f, -0.94f);
        r2.lineTo(15.0f, 6.0f);
        r2.lineToRelative(0.94f, 2.06f);
        r2.lineTo(18.0f, 9.0f);
        r2.lineToRelative(-2.06f, 0.94f);
        r2.lineTo(15.0f, 12.0f);
        r2.lineTo(14.06f, 9.94f);
        r2.close();
        r2.moveTo(4.0f, 14.0f);
        r2.lineToRelative(0.94f, -2.06f);
        r2.lineTo(7.0f, 11.0f);
        r2.lineToRelative(-2.06f, -0.94f);
        r2.lineTo(4.0f, 8.0f);
        r2.lineToRelative(-0.94f, 2.06f);
        r2.lineTo(1.0f, 11.0f);
        r2.lineToRelative(2.06f, 0.94f);
        r2.lineTo(4.0f, 14.0f);
        r2.close();
        r2.moveTo(8.5f, 9.0f);
        r2.lineToRelative(1.09f, -2.41f);
        r2.lineTo(12.0f, 5.5f);
        r2.lineTo(9.59f, 4.41f);
        r2.lineTo(8.5f, 2.0f);
        r2.lineTo(7.41f, 4.41f);
        r2.lineTo(5.0f, 5.5f);
        r2.lineToRelative(2.41f, 1.09f);
        r2.lineTo(8.5f, 9.0f);
        r2.close();
        r2.moveTo(4.5f, 20.5f);
        r2.lineToRelative(6.0f, -6.01f);
        r2.lineToRelative(4.0f, 4.0f);
        r2.lineTo(23.0f, 8.93f);
        r2.lineToRelative(-1.41f, -1.41f);
        r2.lineToRelative(-7.09f, 7.97f);
        r2.lineToRelative(-4.0f, -4.0f);
        r2.lineTo(3.0f, 19.0f);
        r2.lineTo(4.5f, 20.5f);
        r2.close();
        ImageVector r4 = ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _autoGraph = r4;
        Intrinsics.checkNotNull(r4);
        return r4;
    }
}
