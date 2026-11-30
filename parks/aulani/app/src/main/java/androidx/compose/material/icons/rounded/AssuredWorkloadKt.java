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

/* JADX INFO: compiled from: AssuredWorkload.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_assuredWorkload", "Landroidx/compose/ui/graphics/vector/ImageVector;", "AssuredWorkload", "Landroidx/compose/material/icons/Icons$Rounded;", "getAssuredWorkload", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AssuredWorkloadKt {
    private static ImageVector _assuredWorkload;

    static {
    }

    public static final ImageVector getAssuredWorkload(Icons.Rounded r19) {
        ImageVector r0 = _assuredWorkload;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.AssuredWorkload", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(6.0f, 17.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineToRelative(-5.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(5.0f);
        r12.curveTo(5.0f, 16.55f, 5.45f, 17.0f, 6.0f, 17.0f);
        r12.lineTo(6.0f, 17.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(12.0f, 17.0f);
        r15.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r15.verticalLineToRelative(-5.0f);
        r15.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r15.horizontalLineToRelative(0.0f);
        r15.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r15.verticalLineToRelative(5.0f);
        r15.curveTo(11.0f, 16.55f, 11.45f, 17.0f, 12.0f, 17.0f);
        r15.lineTo(12.0f, 17.0f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(21.32f, 5.66f);
        r18.lineToRelative(-8.42f, -4.21f);
        r18.curveToRelative(-0.56f, -0.28f, -1.23f, -0.28f, -1.79f, 0.0f);
        r18.lineTo(2.68f, 5.66f);
        r18.curveTo(2.26f, 5.87f, 2.0f, 6.3f, 2.0f, 6.76f);
        r18.verticalLineToRelative(0.0f);
        r18.curveTo(2.0f, 7.45f, 2.55f, 8.0f, 3.24f, 8.0f);
        r18.horizontalLineToRelative(17.53f);
        r18.curveTo(21.45f, 8.0f, 22.0f, 7.45f, 22.0f, 6.76f);
        r18.verticalLineToRelative(0.0f);
        r18.curveTo(22.0f, 6.3f, 21.74f, 5.87f, 21.32f, 5.66f);
        r18.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r20 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(2.0f, 20.0f);
        r112.lineTo(2.0f, 20.0f);
        r112.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r112.horizontalLineToRelative(11.4f);
        r112.curveToRelative(-0.21f, -0.64f, -0.32f, -1.31f, -0.36f, -2.0f);
        r112.horizontalLineTo(3.0f);
        r112.curveTo(2.45f, 19.0f, 2.0f, 19.45f, 2.0f, 20.0f);
        r112.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r9, "", r20, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r21 = VectorKt.getDefaultFillType();
        Brush r22 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r113 = StrokeCap.Companion.getButt-KaPHkGw();
        int r114 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r115 = new PathBuilder();
        r115.moveTo(19.0f, 12.26f);
        r115.verticalLineTo(11.0f);
        r115.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r115.horizontalLineToRelative(0.0f);
        r115.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r115.verticalLineToRelative(2.26f);
        r115.lineTo(19.0f, 12.26f);
        r115.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r115.getNodes(), r21, "", r22, 1.0f, null, 1.0f, 1.0f, r113, r114, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r23 = VectorKt.getDefaultFillType();
        Brush r24 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r116 = StrokeCap.Companion.getButt-KaPHkGw();
        int r117 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r118 = new PathBuilder();
        r118.moveTo(19.55f, 14.22f);
        r118.lineToRelative(-3.0f, 1.5f);
        r118.curveTo(16.21f, 15.89f, 16.0f, 16.24f, 16.0f, 16.62f);
        r118.verticalLineToRelative(1.93f);
        r118.curveToRelative(0.0f, 2.52f, 1.71f, 4.88f, 4.0f, 5.45f);
        r118.curveToRelative(2.29f, -0.57f, 4.0f, -2.93f, 4.0f, -5.45f);
        r118.verticalLineToRelative(-1.93f);
        r118.curveToRelative(0.0f, -0.38f, -0.21f, -0.73f, -0.55f, -0.89f);
        r118.lineToRelative(-3.0f, -1.5f);
        r118.curveTo(20.17f, 14.08f, 19.83f, 14.08f, 19.55f, 14.22f);
        r118.close();
        r118.moveTo(18.58f, 20.3f);
        r118.lineToRelative(-0.8f, -0.8f);
        r118.curveToRelative(-0.29f, -0.29f, -0.29f, -0.77f, 0.0f, -1.06f);
        r118.lineToRelative(0.0f, 0.0f);
        r118.curveToRelative(0.29f, -0.29f, 0.77f, -0.29f, 1.06f, 0.0f);
        r118.lineToRelative(0.44f, 0.44f);
        r118.lineToRelative(1.88f, -1.85f);
        r118.curveToRelative(0.29f, -0.29f, 0.77f, -0.29f, 1.06f, 0.0f);
        r118.lineToRelative(0.0f, 0.0f);
        r118.curveToRelative(0.29f, 0.29f, 0.29f, 0.77f, 0.0f, 1.06f);
        r118.lineToRelative(-2.23f, 2.21f);
        r118.curveTo(19.6f, 20.69f, 18.97f, 20.69f, 18.58f, 20.3f);
        r118.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r118.getNodes(), r23, "", r24, 1.0f, null, 1.0f, 1.0f, r116, r117, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _assuredWorkload = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
