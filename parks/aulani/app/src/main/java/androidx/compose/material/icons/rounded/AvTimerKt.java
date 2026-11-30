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

/* JADX INFO: compiled from: AvTimer.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_avTimer", "Landroidx/compose/ui/graphics/vector/ImageVector;", "AvTimer", "Landroidx/compose/material/icons/Icons$Rounded;", "getAvTimer", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AvTimerKt {
    private static ImageVector _avTimer;

    static {
    }

    public static final ImageVector getAvTimer(Icons.Rounded r20) {
        ImageVector r0 = _avTimer;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.AvTimer", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 17.0f);
        r12.moveToRelative(-1.0f, 0.0f);
        r12.arcToRelative(1.0f, 1.0f, 0.0f, true, true, 2.0f, 0.0f);
        r12.arcToRelative(1.0f, 1.0f, 0.0f, true, true, -2.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(7.0f, 12.0f);
        r15.moveToRelative(-1.0f, 0.0f);
        r15.arcToRelative(1.0f, 1.0f, 0.0f, true, true, 2.0f, 0.0f);
        r15.arcToRelative(1.0f, 1.0f, 0.0f, true, true, -2.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(17.0f, 12.0f);
        r18.moveToRelative(-1.0f, 0.0f);
        r18.arcToRelative(1.0f, 1.0f, 0.0f, true, true, 2.0f, 0.0f);
        r18.arcToRelative(1.0f, 1.0f, 0.0f, true, true, -2.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r19 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(12.0f, 3.0f);
        r112.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r112.verticalLineToRelative(2.0f);
        r112.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r112.reflectiveCurveToRelative(1.0f, -0.45f, 1.0f, -1.0f);
        r112.verticalLineToRelative(-0.92f);
        r112.curveToRelative(3.31f, 0.48f, 5.87f, 3.25f, 6.0f, 6.66f);
        r112.curveToRelative(0.14f, 3.85f, -3.03f, 7.2f, -6.88f, 7.26f);
        r112.curveTo(8.19f, 19.06f, 5.0f, 15.91f, 5.0f, 12.0f);
        r112.curveToRelative(0.0f, -1.68f, 0.59f, -3.22f, 1.58f, -4.42f);
        r112.lineToRelative(4.71f, 4.72f);
        r112.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r112.curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        r112.lineTo(7.26f, 5.46f);
        r112.curveToRelative(-0.38f, -0.38f, -1.0f, -0.39f, -1.4f, -0.02f);
        r112.curveTo(4.1f, 7.07f, 3.0f, 9.4f, 3.0f, 12.0f);
        r112.curveToRelative(0.0f, 5.04f, 4.14f, 9.12f, 9.21f, 9.0f);
        r112.curveToRelative(4.7f, -0.11f, 8.63f, -4.01f, 8.78f, -8.71f);
        r112.curveTo(21.16f, 7.19f, 17.07f, 3.0f, 12.0f, 3.0f);
        r112.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r9, "", r19, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _avTimer = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
