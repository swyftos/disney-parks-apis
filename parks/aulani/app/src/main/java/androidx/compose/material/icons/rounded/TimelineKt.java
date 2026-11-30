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

/* JADX INFO: compiled from: Timeline.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_timeline", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Timeline", "Landroidx/compose/material/icons/Icons$Rounded;", "getTimeline", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TimelineKt {
    private static ImageVector _timeline;

    static {
    }

    public static final ImageVector getTimeline(Icons.Rounded r19) {
        ImageVector r0 = _timeline;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Timeline", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(23.0f, 8.0f);
        r12.curveToRelative(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        r12.curveToRelative(-0.18f, 0.0f, -0.35f, -0.02f, -0.51f, -0.07f);
        r12.lineToRelative(-3.56f, 3.55f);
        r12.curveTo(16.98f, 13.64f, 17.0f, 13.82f, 17.0f, 14.0f);
        r12.curveToRelative(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        r12.reflectiveCurveToRelative(-2.0f, -0.9f, -2.0f, -2.0f);
        r12.curveToRelative(0.0f, -0.18f, 0.02f, -0.36f, 0.07f, -0.52f);
        r12.lineToRelative(-2.55f, -2.55f);
        r12.curveTo(10.36f, 10.98f, 10.18f, 11.0f, 10.0f, 11.0f);
        r12.curveToRelative(-0.18f, 0.0f, -0.36f, -0.02f, -0.52f, -0.07f);
        r12.lineToRelative(-4.55f, 4.56f);
        r12.curveTo(4.98f, 15.65f, 5.0f, 15.82f, 5.0f, 16.0f);
        r12.curveToRelative(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        r12.reflectiveCurveToRelative(-2.0f, -0.9f, -2.0f, -2.0f);
        r12.reflectiveCurveToRelative(0.9f, -2.0f, 2.0f, -2.0f);
        r12.curveToRelative(0.18f, 0.0f, 0.35f, 0.02f, 0.51f, 0.07f);
        r12.lineToRelative(4.56f, -4.55f);
        r12.curveTo(8.02f, 9.36f, 8.0f, 9.18f, 8.0f, 9.0f);
        r12.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(2.0f, 0.9f, 2.0f, 2.0f);
        r12.curveToRelative(0.0f, 0.18f, -0.02f, 0.36f, -0.07f, 0.52f);
        r12.lineToRelative(2.55f, 2.55f);
        r12.curveTo(14.64f, 12.02f, 14.82f, 12.0f, 15.0f, 12.0f);
        r12.curveToRelative(0.18f, 0.0f, 0.36f, 0.02f, 0.52f, 0.07f);
        r12.lineToRelative(3.55f, -3.56f);
        r12.curveTo(19.02f, 8.35f, 19.0f, 8.18f, 19.0f, 8.0f);
        r12.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        r12.reflectiveCurveTo(23.0f, 6.9f, 23.0f, 8.0f);
        r12.close();
        r12.moveTo(23.0f, 8.0f);
        r12.curveToRelative(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        r12.curveToRelative(-0.18f, 0.0f, -0.35f, -0.02f, -0.51f, -0.07f);
        r12.lineToRelative(-3.56f, 3.55f);
        r12.curveTo(16.98f, 13.64f, 17.0f, 13.82f, 17.0f, 14.0f);
        r12.curveToRelative(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        r12.reflectiveCurveToRelative(-2.0f, -0.9f, -2.0f, -2.0f);
        r12.curveToRelative(0.0f, -0.18f, 0.02f, -0.36f, 0.07f, -0.52f);
        r12.lineToRelative(-2.55f, -2.55f);
        r12.curveTo(10.36f, 10.98f, 10.18f, 11.0f, 10.0f, 11.0f);
        r12.curveToRelative(-0.18f, 0.0f, -0.36f, -0.02f, -0.52f, -0.07f);
        r12.lineToRelative(-4.55f, 4.56f);
        r12.curveTo(4.98f, 15.65f, 5.0f, 15.82f, 5.0f, 16.0f);
        r12.curveToRelative(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        r12.reflectiveCurveToRelative(-2.0f, -0.9f, -2.0f, -2.0f);
        r12.reflectiveCurveToRelative(0.9f, -2.0f, 2.0f, -2.0f);
        r12.curveToRelative(0.18f, 0.0f, 0.35f, 0.02f, 0.51f, 0.07f);
        r12.lineToRelative(4.56f, -4.55f);
        r12.curveTo(8.02f, 9.36f, 8.0f, 9.18f, 8.0f, 9.0f);
        r12.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(2.0f, 0.9f, 2.0f, 2.0f);
        r12.curveToRelative(0.0f, 0.18f, -0.02f, 0.36f, -0.07f, 0.52f);
        r12.lineToRelative(2.55f, 2.55f);
        r12.curveTo(14.64f, 12.02f, 14.82f, 12.0f, 15.0f, 12.0f);
        r12.curveToRelative(0.18f, 0.0f, 0.36f, 0.02f, 0.52f, 0.07f);
        r12.lineToRelative(3.55f, -3.56f);
        r12.curveTo(19.02f, 8.35f, 19.0f, 8.18f, 19.0f, 8.0f);
        r12.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        r12.reflectiveCurveTo(23.0f, 6.9f, 23.0f, 8.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _timeline = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
