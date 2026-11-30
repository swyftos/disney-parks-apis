package androidx.compose.material.icons.rounded;

import androidx.compose.material.icons.Icons;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.PathFillType;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathBuilder;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Flaky.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_flaky", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Flaky", "Landroidx/compose/material/icons/Icons$Rounded;", "getFlaky", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FlakyKt {
    private static ImageVector _flaky;

    static {
    }

    public static final ImageVector getFlaky(Icons.Rounded r19) {
        ImageVector r0 = _flaky;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Flaky", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = PathFillType.Companion.getEvenOdd-Rg-k1Os();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.16f, 15.72f);
        r12.curveToRelative(-0.29f, -0.29f, -0.29f, -0.77f, 0.0f, -1.06f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.29f, -0.29f, 0.77f, -0.29f, 1.06f, 0.0f);
        r12.lineToRelative(0.82f, 0.82f);
        r12.lineToRelative(1.96f, -1.96f);
        r12.curveToRelative(0.29f, -0.29f, 0.77f, -0.29f, 1.06f, 0.0f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.29f, 0.29f, 0.29f, 0.77f, 0.0f, 1.06f);
        r12.lineToRelative(-2.65f, 2.65f);
        r12.curveToRelative(-0.19f, 0.19f, -0.51f, 0.2f, -0.7f, 0.0f);
        r12.lineTo(12.16f, 15.72f);
        r12.close();
        r12.moveTo(12.0f, 2.0f);
        r12.curveTo(6.5f, 2.0f, 2.0f, 6.5f, 2.0f, 12.0f);
        r12.reflectiveCurveToRelative(4.5f, 10.0f, 10.0f, 10.0f);
        r12.reflectiveCurveToRelative(10.0f, -4.5f, 10.0f, -10.0f);
        r12.reflectiveCurveTo(17.5f, 2.0f, 12.0f, 2.0f);
        r12.close();
        r12.moveTo(7.87f, 6.81f);
        r12.lineToRelative(0.88f, 0.88f);
        r12.lineToRelative(0.88f, -0.88f);
        r12.curveToRelative(0.29f, -0.29f, 0.77f, -0.29f, 1.06f, 0.0f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.29f, 0.29f, 0.29f, 0.77f, 0.0f, 1.06f);
        r12.lineTo(9.81f, 8.75f);
        r12.lineToRelative(0.88f, 0.88f);
        r12.curveToRelative(0.29f, 0.29f, 0.29f, 0.77f, 0.0f, 1.06f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(-0.29f, 0.29f, -0.77f, 0.29f, -1.06f, 0.0f);
        r12.lineTo(8.75f, 9.81f);
        r12.lineToRelative(-0.88f, 0.88f);
        r12.curveToRelative(-0.29f, 0.29f, -0.77f, 0.29f, -1.06f, 0.0f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(-0.29f, -0.29f, -0.29f, -0.77f, 0.0f, -1.06f);
        r12.lineToRelative(0.88f, -0.88f);
        r12.lineTo(6.81f, 7.87f);
        r12.curveToRelative(-0.29f, -0.29f, -0.29f, -0.77f, 0.0f, -1.06f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveTo(7.1f, 6.51f, 7.57f, 6.51f, 7.87f, 6.81f);
        r12.close();
        r12.moveTo(12.0f, 20.0f);
        r12.curveToRelative(-2.2f, 0.0f, -4.2f, -0.9f, -5.7f, -2.3f);
        r12.lineTo(17.7f, 6.3f);
        r12.curveTo(19.1f, 7.8f, 20.0f, 9.8f, 20.0f, 12.0f);
        r12.curveTo(20.0f, 16.4f, 16.4f, 20.0f, 12.0f, 20.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _flaky = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
