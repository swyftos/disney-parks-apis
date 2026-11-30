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

/* JADX INFO: compiled from: TimerOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_timerOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "TimerOff", "Landroidx/compose/material/icons/Icons$Outlined;", "getTimerOff", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TimerOffKt {
    private static ImageVector _timerOff;

    static {
    }

    public static final ImageVector getTimerOff(Icons.Outlined r19) {
        ImageVector r0 = _timerOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.TimerOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(9.0f, 1.0f);
        r2.horizontalLineToRelative(6.0f);
        r2.verticalLineToRelative(2.0f);
        r2.horizontalLineToRelative(-6.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r14 = new PathBuilder();
        r14.moveTo(12.0f, 6.0f);
        r14.curveToRelative(3.87f, 0.0f, 7.0f, 3.13f, 7.0f, 7.0f);
        r14.curveToRelative(0.0f, 0.94f, -0.19f, 1.83f, -0.52f, 2.65f);
        r14.lineToRelative(1.5f, 1.5f);
        r14.curveTo(20.63f, 15.91f, 21.0f, 14.5f, 21.0f, 13.0f);
        r14.curveToRelative(0.0f, -2.12f, -0.74f, -4.07f, -1.97f, -5.61f);
        r14.lineToRelative(1.42f, -1.42f);
        r14.curveToRelative(-0.43f, -0.51f, -0.9f, -0.99f, -1.41f, -1.41f);
        r14.lineToRelative(-1.42f, 1.42f);
        r14.curveTo(16.07f, 4.74f, 14.12f, 4.0f, 12.0f, 4.0f);
        r14.curveToRelative(-1.5f, 0.0f, -2.91f, 0.37f, -4.15f, 1.02f);
        r14.lineToRelative(1.5f, 1.5f);
        r14.curveTo(10.17f, 6.19f, 11.06f, 6.0f, 12.0f, 6.0f);
        r14.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r14.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r15 = StrokeCap.Companion.getButt-KaPHkGw();
        int r16 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r9 = new PathBuilder();
        r9.moveTo(11.0f, 8.17f);
        r9.lineToRelative(2.0f, 2.0f);
        r9.lineToRelative(0.0f, -2.17f);
        r9.lineToRelative(-2.0f, 0.0f);
        r9.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r9.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r15, r16, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r17 = VectorKt.getDefaultFillType();
        Brush r18 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(2.81f, 2.81f);
        r112.lineTo(1.39f, 4.22f);
        r112.lineToRelative(3.4f, 3.4f);
        r112.curveTo(3.67f, 9.12f, 3.0f, 10.98f, 3.0f, 13.0f);
        r112.curveToRelative(0.0f, 4.97f, 4.02f, 9.0f, 9.0f, 9.0f);
        r112.curveToRelative(2.02f, 0.0f, 3.88f, -0.67f, 5.38f, -1.79f);
        r112.lineToRelative(2.4f, 2.4f);
        r112.lineToRelative(1.41f, -1.41f);
        r112.lineTo(2.81f, 2.81f);
        r112.close();
        r112.moveTo(12.0f, 20.0f);
        r112.curveToRelative(-3.87f, 0.0f, -7.0f, -3.13f, -7.0f, -7.0f);
        r112.curveToRelative(0.0f, -1.47f, 0.45f, -2.83f, 1.22f, -3.95f);
        r112.lineToRelative(9.73f, 9.73f);
        r112.curveTo(14.83f, 19.55f, 13.47f, 20.0f, 12.0f, 20.0f);
        r112.close();
        ImageVector r20 = ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r17, "", r18, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _timerOff = r20;
        Intrinsics.checkNotNull(r20);
        return r20;
    }
}
