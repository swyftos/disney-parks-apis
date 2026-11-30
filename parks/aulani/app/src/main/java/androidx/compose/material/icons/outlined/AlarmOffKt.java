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

/* JADX INFO: compiled from: AlarmOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_alarmOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "AlarmOff", "Landroidx/compose/material/icons/Icons$Outlined;", "getAlarmOff", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AlarmOffKt {
    private static ImageVector _alarmOff;

    static {
    }

    public static final ImageVector getAlarmOff(Icons.Outlined r19) {
        ImageVector r0 = _alarmOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.AlarmOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(10.04f, 6.29f);
        r12.curveTo(10.66f, 6.11f, 11.32f, 6.0f, 12.0f, 6.0f);
        r12.curveToRelative(3.86f, 0.0f, 7.0f, 3.14f, 7.0f, 7.0f);
        r12.curveToRelative(0.0f, 0.68f, -0.11f, 1.34f, -0.29f, 1.96f);
        r12.lineToRelative(1.56f, 1.56f);
        r12.curveToRelative(0.47f, -1.08f, 0.73f, -2.27f, 0.73f, -3.52f);
        r12.curveToRelative(0.0f, -4.97f, -4.03f, -9.0f, -9.0f, -9.0f);
        r12.curveToRelative(-1.25f, 0.0f, -2.44f, 0.26f, -3.53f, 0.72f);
        r12.lineToRelative(1.57f, 1.57f);
        r12.close();
        r12.moveTo(17.337f, 1.81f);
        r12.lineToRelative(4.607f, 3.845f);
        r12.lineToRelative(-1.28f, 1.535f);
        r12.lineToRelative(-4.61f, -3.843f);
        r12.close();
        r12.moveTo(3.02f, 2.1f);
        r12.lineTo(1.61f, 3.51f);
        r12.lineToRelative(1.37f, 1.37f);
        r12.lineToRelative(-0.92f, 0.77f);
        r12.lineToRelative(1.28f, 1.54f);
        r12.lineToRelative(1.06f, -0.88f);
        r12.lineToRelative(0.8f, 0.8f);
        r12.curveTo(3.83f, 8.69f, 3.0f, 10.75f, 3.0f, 13.0f);
        r12.curveToRelative(0.0f, 4.97f, 4.03f, 9.0f, 9.0f, 9.0f);
        r12.curveToRelative(2.25f, 0.0f, 4.31f, -0.83f, 5.89f, -2.2f);
        r12.lineToRelative(2.1f, 2.1f);
        r12.lineToRelative(1.41f, -1.41f);
        r12.lineTo(3.02f, 2.1f);
        r12.close();
        r12.moveTo(12.0f, 20.0f);
        r12.curveToRelative(-3.86f, 0.0f, -7.0f, -3.14f, -7.0f, -7.0f);
        r12.curveToRelative(0.0f, -1.7f, 0.61f, -3.26f, 1.62f, -4.47f);
        r12.lineToRelative(9.85f, 9.85f);
        r12.curveTo(15.26f, 19.39f, 13.7f, 20.0f, 12.0f, 20.0f);
        r12.close();
        r12.moveTo(7.48f, 3.73f);
        r12.lineToRelative(0.46f, -0.38f);
        r12.lineToRelative(-1.28f, -1.54f);
        r12.lineToRelative(-0.6f, 0.5f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _alarmOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
