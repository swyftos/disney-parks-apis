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

/* JADX INFO: compiled from: Celebration.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_celebration", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Celebration", "Landroidx/compose/material/icons/Icons$Outlined;", "getCelebration", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CelebrationKt {
    private static ImageVector _celebration;

    static {
    }

    public static final ImageVector getCelebration(Icons.Outlined r19) {
        ImageVector r0 = _celebration;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Celebration", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(2.0f, 22.0f);
        r2.lineToRelative(14.0f, -5.0f);
        r2.lineTo(7.0f, 8.0f);
        r2.lineTo(2.0f, 22.0f);
        r2.close();
        r2.moveTo(12.35f, 16.18f);
        r2.lineTo(5.3f, 18.7f);
        r2.lineToRelative(2.52f, -7.05f);
        r2.lineTo(12.35f, 16.18f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r14 = new PathBuilder();
        r14.moveTo(14.53f, 12.53f);
        r14.lineToRelative(5.59f, -5.59f);
        r14.curveToRelative(0.49f, -0.49f, 1.28f, -0.49f, 1.77f, 0.0f);
        r14.lineToRelative(0.59f, 0.59f);
        r14.lineToRelative(1.06f, -1.06f);
        r14.lineToRelative(-0.59f, -0.59f);
        r14.curveToRelative(-1.07f, -1.07f, -2.82f, -1.07f, -3.89f, 0.0f);
        r14.lineToRelative(-5.59f, 5.59f);
        r14.lineTo(14.53f, 12.53f);
        r14.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r14.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r15 = StrokeCap.Companion.getButt-KaPHkGw();
        int r16 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r17 = new PathBuilder();
        r17.moveTo(10.06f, 6.88f);
        r17.lineTo(9.47f, 7.47f);
        r17.lineToRelative(1.06f, 1.06f);
        r17.lineToRelative(0.59f, -0.59f);
        r17.curveToRelative(1.07f, -1.07f, 1.07f, -2.82f, 0.0f, -3.89f);
        r17.lineToRelative(-0.59f, -0.59f);
        r17.lineTo(9.47f, 4.53f);
        r17.lineToRelative(0.59f, 0.59f);
        r17.curveTo(10.54f, 5.6f, 10.54f, 6.4f, 10.06f, 6.88f);
        r17.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r17.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r15, r16, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r18 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(17.06f, 11.88f);
        r112.lineToRelative(-1.59f, 1.59f);
        r112.lineToRelative(1.06f, 1.06f);
        r112.lineToRelative(1.59f, -1.59f);
        r112.curveToRelative(0.49f, -0.49f, 1.28f, -0.49f, 1.77f, 0.0f);
        r112.lineToRelative(1.61f, 1.61f);
        r112.lineToRelative(1.06f, -1.06f);
        r112.lineToRelative(-1.61f, -1.61f);
        r112.curveTo(19.87f, 10.81f, 18.13f, 10.81f, 17.06f, 11.88f);
        r112.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r9, "", r18, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r20 = VectorKt.getDefaultFillType();
        Brush r21 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r113 = StrokeCap.Companion.getButt-KaPHkGw();
        int r114 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r115 = new PathBuilder();
        r115.moveTo(15.06f, 5.88f);
        r115.lineToRelative(-3.59f, 3.59f);
        r115.lineToRelative(1.06f, 1.06f);
        r115.lineToRelative(3.59f, -3.59f);
        r115.curveToRelative(1.07f, -1.07f, 1.07f, -2.82f, 0.0f, -3.89f);
        r115.lineToRelative(-1.59f, -1.59f);
        r115.lineToRelative(-1.06f, 1.06f);
        r115.lineToRelative(1.59f, 1.59f);
        r115.curveTo(15.54f, 4.6f, 15.54f, 5.4f, 15.06f, 5.88f);
        r115.close();
        ImageVector r22 = ImageVector.Builder.addPath-oIyEayM$default(r1, r115.getNodes(), r20, "", r21, 1.0f, null, 1.0f, 1.0f, r113, r114, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _celebration = r22;
        Intrinsics.checkNotNull(r22);
        return r22;
    }
}
