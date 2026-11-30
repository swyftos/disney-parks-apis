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

/* JADX INFO: compiled from: LineAxis.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_lineAxis", "Landroidx/compose/ui/graphics/vector/ImageVector;", "LineAxis", "Landroidx/compose/material/icons/Icons$Outlined;", "getLineAxis", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LineAxisKt {
    private static ImageVector _lineAxis;

    static {
    }

    public static final ImageVector getLineAxis(Icons.Outlined r18) {
        ImageVector r0 = _lineAxis;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.LineAxis", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(22.0f, 7.43f);
        r2.lineToRelative(-1.41f, -1.41f);
        r2.lineToRelative(-4.03f, 4.53f);
        r2.lineToRelative(-7.06f, -6.55f);
        r2.lineToRelative(-7.5f, 7.51f);
        r2.lineToRelative(1.5f, 1.5f);
        r2.lineToRelative(6.14f, -6.15f);
        r2.lineToRelative(5.59f, 5.18f);
        r2.lineToRelative(-1.73f, 1.95f);
        r2.lineToRelative(-4.0f, -4.0f);
        r2.lineToRelative(-7.5f, 7.51f);
        r2.lineToRelative(1.5f, 1.5f);
        r2.lineToRelative(6.0f, -6.01f);
        r2.lineToRelative(4.0f, 4.0f);
        r2.lineToRelative(3.19f, -3.59f);
        r2.lineToRelative(3.9f, 3.61f);
        r2.lineToRelative(1.41f, -1.41f);
        r2.lineToRelative(-3.98f, -3.7f);
        r2.close();
        ImageVector r4 = ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _lineAxis = r4;
        Intrinsics.checkNotNull(r4);
        return r4;
    }
}
