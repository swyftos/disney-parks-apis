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

/* JADX INFO: compiled from: Celebration.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_celebration", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Celebration", "Landroidx/compose/material/icons/Icons$Rounded;", "getCelebration", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CelebrationKt {
    private static ImageVector _celebration;

    static {
    }

    public static final ImageVector getCelebration(Icons.Rounded r19) {
        ImageVector r0 = _celebration;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Celebration", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(3.99f, 21.29f);
        r12.lineToRelative(9.04f, -3.23f);
        r12.curveToRelative(1.38f, -0.49f, 1.78f, -2.26f, 0.74f, -3.3f);
        r12.lineToRelative(-4.53f, -4.53f);
        r12.curveToRelative(-1.04f, -1.04f, -2.8f, -0.64f, -3.3f, 0.74f);
        r12.lineToRelative(-3.23f, 9.04f);
        r12.curveTo(2.43f, 20.81f, 3.19f, 21.57f, 3.99f, 21.29f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(15.06f, 12.0f);
        r15.lineToRelative(5.06f, -5.06f);
        r15.curveToRelative(0.49f, -0.49f, 1.28f, -0.49f, 1.77f, 0.0f);
        r15.lineTo(21.95f, 7.0f);
        r15.curveToRelative(0.29f, 0.29f, 0.77f, 0.29f, 1.06f, 0.0f);
        r15.lineToRelative(0.0f, 0.0f);
        r15.curveToRelative(0.29f, -0.29f, 0.29f, -0.77f, 0.0f, -1.06f);
        r15.lineToRelative(-0.06f, -0.06f);
        r15.curveToRelative(-1.07f, -1.07f, -2.82f, -1.07f, -3.89f, 0.0f);
        r15.lineTo(14.0f, 10.94f);
        r15.curveToRelative(-0.29f, 0.29f, -0.29f, 0.77f, 0.0f, 1.06f);
        r15.lineToRelative(0.0f, 0.0f);
        r15.curveTo(14.29f, 12.29f, 14.77f, 12.29f, 15.06f, 12.0f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(10.06f, 6.88f);
        r18.lineTo(10.0f, 6.94f);
        r18.curveTo(9.71f, 7.23f, 9.71f, 7.71f, 10.0f, 8.0f);
        r18.lineToRelative(0.0f, 0.0f);
        r18.curveToRelative(0.29f, 0.29f, 0.77f, 0.29f, 1.06f, 0.0f);
        r18.lineToRelative(0.06f, -0.06f);
        r18.curveToRelative(1.07f, -1.07f, 1.07f, -2.82f, 0.0f, -3.89f);
        r18.lineTo(11.07f, 4.0f);
        r18.curveTo(10.77f, 3.7f, 10.29f, 3.7f, 10.0f, 4.0f);
        r18.lineToRelative(0.0f, 0.0f);
        r18.curveToRelative(-0.29f, 0.29f, -0.29f, 0.77f, 0.0f, 1.06f);
        r18.lineToRelative(0.06f, 0.06f);
        r18.curveTo(10.54f, 5.6f, 10.54f, 6.4f, 10.06f, 6.88f);
        r18.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r20 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(17.06f, 11.88f);
        r112.lineTo(16.0f, 12.94f);
        r112.curveToRelative(-0.29f, 0.29f, -0.29f, 0.77f, 0.0f, 1.06f);
        r112.lineToRelative(0.0f, 0.0f);
        r112.curveToRelative(0.29f, 0.29f, 0.77f, 0.29f, 1.06f, 0.0f);
        r112.lineToRelative(1.06f, -1.06f);
        r112.curveToRelative(0.49f, -0.49f, 1.28f, -0.49f, 1.77f, 0.0f);
        r112.lineToRelative(1.08f, 1.08f);
        r112.curveToRelative(0.29f, 0.29f, 0.77f, 0.29f, 1.06f, 0.0f);
        r112.lineToRelative(0.0f, 0.0f);
        r112.curveToRelative(0.29f, -0.29f, 0.29f, -0.77f, 0.0f, -1.06f);
        r112.lineToRelative(-1.08f, -1.08f);
        r112.curveTo(19.87f, 10.81f, 18.13f, 10.81f, 17.06f, 11.88f);
        r112.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r9, "", r20, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r21 = VectorKt.getDefaultFillType();
        Brush r22 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r113 = StrokeCap.Companion.getButt-KaPHkGw();
        int r114 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r115 = new PathBuilder();
        r115.moveTo(15.06f, 5.88f);
        r115.lineTo(12.0f, 8.94f);
        r115.curveToRelative(-0.29f, 0.29f, -0.29f, 0.77f, 0.0f, 1.06f);
        r115.lineToRelative(0.0f, 0.0f);
        r115.curveToRelative(0.29f, 0.29f, 0.77f, 0.29f, 1.06f, 0.0f);
        r115.lineToRelative(3.06f, -3.06f);
        r115.curveToRelative(1.07f, -1.07f, 1.07f, -2.82f, 0.0f, -3.89f);
        r115.lineToRelative(-1.06f, -1.06f);
        r115.curveToRelative(-0.29f, -0.29f, -0.77f, -0.29f, -1.06f, 0.0f);
        r115.lineToRelative(0.0f, 0.0f);
        r115.curveToRelative(-0.29f, 0.29f, -0.29f, 0.77f, 0.0f, 1.06f);
        r115.lineToRelative(1.06f, 1.06f);
        r115.curveTo(15.54f, 4.6f, 15.54f, 5.4f, 15.06f, 5.88f);
        r115.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r115.getNodes(), r21, "", r22, 1.0f, null, 1.0f, 1.0f, r113, r114, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _celebration = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
