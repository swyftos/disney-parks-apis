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

/* JADX INFO: compiled from: EventRepeat.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_eventRepeat", "Landroidx/compose/ui/graphics/vector/ImageVector;", "EventRepeat", "Landroidx/compose/material/icons/Icons$Rounded;", "getEventRepeat", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class EventRepeatKt {
    private static ImageVector _eventRepeat;

    static {
    }

    public static final ImageVector getEventRepeat(Icons.Rounded r19) {
        ImageVector r0 = _eventRepeat;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.EventRepeat", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.0f, 12.0f);
        r12.verticalLineTo(6.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.verticalLineTo(3.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.reflectiveCurveToRelative(-1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineTo(8.0f);
        r12.verticalLineTo(3.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.reflectiveCurveTo(6.0f, 2.45f, 6.0f, 3.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineTo(5.0f);
        r12.curveTo(3.9f, 4.0f, 3.0f, 4.9f, 3.0f, 6.0f);
        r12.verticalLineToRelative(14.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(7.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineTo(5.0f);
        r12.verticalLineTo(10.0f);
        r12.horizontalLineToRelative(14.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineTo(21.0f);
        r12.close();
        r12.moveTo(15.13f, 20.0f);
        r12.curveToRelative(-0.55f, 0.0f, -0.91f, 0.56f, -0.68f, 1.06f);
        r12.curveTo(15.23f, 22.79f, 16.97f, 24.0f, 19.0f, 24.0f);
        r12.curveToRelative(2.76f, 0.0f, 5.0f, -2.24f, 5.0f, -5.0f);
        r12.reflectiveCurveToRelative(-2.24f, -5.0f, -5.0f, -5.0f);
        r12.curveToRelative(-1.36f, 0.0f, -2.6f, 0.55f, -3.5f, 1.43f);
        r12.lineToRelative(0.0f, -0.68f);
        r12.curveToRelative(0.0f, -0.41f, -0.34f, -0.75f, -0.75f, -0.75f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveTo(14.34f, 14.0f, 14.0f, 14.34f, 14.0f, 14.75f);
        r12.verticalLineTo(17.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(2.25f);
        r12.curveToRelative(0.41f, 0.0f, 0.75f, -0.34f, 0.75f, -0.75f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, -0.41f, -0.34f, -0.75f, -0.75f, -0.75f);
        r12.lineToRelative(-0.7f, 0.0f);
        r12.curveToRelative(0.63f, -0.62f, 1.5f, -1.0f, 2.45f, -1.0f);
        r12.curveToRelative(1.93f, 0.0f, 3.5f, 1.57f, 3.5f, 3.5f);
        r12.reflectiveCurveToRelative(-1.57f, 3.5f, -3.5f, 3.5f);
        r12.curveToRelative(-1.42f, 0.0f, -2.64f, -0.85f, -3.19f, -2.06f);
        r12.curveTo(15.69f, 20.17f, 15.42f, 20.0f, 15.13f, 20.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _eventRepeat = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
