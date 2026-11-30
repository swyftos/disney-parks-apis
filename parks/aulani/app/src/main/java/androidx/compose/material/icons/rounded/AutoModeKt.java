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

/* JADX INFO: compiled from: AutoMode.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_autoMode", "Landroidx/compose/ui/graphics/vector/ImageVector;", "AutoMode", "Landroidx/compose/material/icons/Icons$Rounded;", "getAutoMode", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AutoModeKt {
    private static ImageVector _autoMode;

    static {
    }

    public static final ImageVector getAutoMode(Icons.Rounded r19) {
        ImageVector r0 = _autoMode;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.AutoMode", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(18.06f, 2.83f);
        r12.curveToRelative(-1.15f, -0.77f, -2.46f, -1.32f, -3.86f, -1.61f);
        r12.curveTo(13.58f, 1.1f, 13.0f, 1.57f, 13.0f, 2.21f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, 0.46f, 0.31f, 0.88f, 0.76f, 0.97f);
        r12.curveToRelative(1.17f, 0.23f, 2.26f, 0.7f, 3.21f, 1.34f);
        r12.curveToRelative(0.39f, 0.26f, 0.9f, 0.19f, 1.23f, -0.14f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveTo(18.66f, 3.93f, 18.59f, 3.18f, 18.06f, 2.83f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(11.0f, 2.21f);
        r15.lineTo(11.0f, 2.21f);
        r15.curveToRelative(0.0f, -0.64f, -0.58f, -1.11f, -1.2f, -0.99f);
        r15.curveToRelative(-1.4f, 0.29f, -2.71f, 0.84f, -3.86f, 1.61f);
        r15.curveToRelative(-0.52f, 0.35f, -0.59f, 1.1f, -0.15f, 1.54f);
        r15.lineToRelative(0.0f, 0.0f);
        r15.curveToRelative(0.33f, 0.33f, 0.84f, 0.4f, 1.23f, 0.14f);
        r15.curveToRelative(0.96f, -0.64f, 2.04f, -1.1f, 3.21f, -1.34f);
        r15.curveTo(10.69f, 3.09f, 11.0f, 2.67f, 11.0f, 2.21f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(4.38f, 5.79f);
        r18.lineTo(4.38f, 5.79f);
        r18.curveTo(3.93f, 5.34f, 3.18f, 5.42f, 2.84f, 5.94f);
        r18.curveTo(2.07f, 7.09f, 1.51f, 8.39f, 1.23f, 9.8f);
        r18.curveTo(1.1f, 10.42f, 1.58f, 11.0f, 2.21f, 11.0f);
        r18.horizontalLineToRelative(0.0f);
        r18.curveToRelative(0.46f, 0.0f, 0.88f, -0.31f, 0.97f, -0.76f);
        r18.curveToRelative(0.23f, -1.17f, 0.7f, -2.26f, 1.34f, -3.22f);
        r18.curveTo(4.77f, 6.64f, 4.7f, 6.12f, 4.38f, 5.79f);
        r18.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r20 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(21.79f, 11.0f);
        r112.lineTo(21.79f, 11.0f);
        r112.curveToRelative(0.63f, 0.0f, 1.11f, -0.58f, 0.98f, -1.2f);
        r112.curveToRelative(-0.29f, -1.4f, -0.84f, -2.7f, -1.61f, -3.86f);
        r112.curveToRelative(-0.35f, -0.52f, -1.1f, -0.6f, -1.54f, -0.15f);
        r112.lineToRelative(0.0f, 0.0f);
        r112.curveToRelative(-0.33f, 0.33f, -0.4f, 0.84f, -0.14f, 1.23f);
        r112.curveToRelative(0.64f, 0.96f, 1.1f, 2.05f, 1.34f, 3.22f);
        r112.curveTo(20.91f, 10.69f, 21.33f, 11.0f, 21.79f, 11.0f);
        r112.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r9, "", r20, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r21 = VectorKt.getDefaultFillType();
        Brush r22 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r113 = StrokeCap.Companion.getButt-KaPHkGw();
        int r114 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r115 = new PathBuilder();
        r115.moveTo(8.0f, 12.46f);
        r115.lineToRelative(2.44f, 1.11f);
        r115.lineTo(11.54f, 16.0f);
        r115.curveToRelative(0.18f, 0.39f, 0.73f, 0.39f, 0.91f, 0.0f);
        r115.lineToRelative(1.11f, -2.44f);
        r115.lineTo(16.0f, 12.46f);
        r115.curveToRelative(0.39f, -0.18f, 0.39f, -0.73f, 0.0f, -0.91f);
        r115.lineToRelative(-2.44f, -1.11f);
        r115.lineTo(12.46f, 8.0f);
        r115.curveToRelative(-0.18f, -0.39f, -0.73f, -0.39f, -0.91f, 0.0f);
        r115.lineToRelative(-1.11f, 2.44f);
        r115.lineTo(8.0f, 11.54f);
        r115.curveTo(7.61f, 11.72f, 7.61f, 12.28f, 8.0f, 12.46f);
        r115.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r115.getNodes(), r21, "", r22, 1.0f, null, 1.0f, 1.0f, r113, r114, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r23 = VectorKt.getDefaultFillType();
        Brush r24 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r116 = StrokeCap.Companion.getButt-KaPHkGw();
        int r117 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r118 = new PathBuilder();
        r118.moveTo(12.0f, 21.0f);
        r118.curveToRelative(-3.11f, 0.0f, -5.85f, -1.59f, -7.46f, -4.0f);
        r118.horizontalLineTo(6.0f);
        r118.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r118.verticalLineToRelative(0.0f);
        r118.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r118.horizontalLineTo(2.0f);
        r118.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r118.verticalLineToRelative(4.0f);
        r118.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r118.horizontalLineToRelative(0.0f);
        r118.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r118.verticalLineToRelative(-1.7f);
        r118.curveToRelative(1.99f, 2.84f, 5.27f, 4.7f, 9.0f, 4.7f);
        r118.curveToRelative(4.45f, 0.0f, 8.27f, -2.64f, 10.0f, -6.43f);
        r118.curveToRelative(0.26f, -0.57f, -0.08f, -1.25f, -0.69f, -1.39f);
        r118.lineToRelative(0.0f, 0.0f);
        r118.curveToRelative(-0.45f, -0.1f, -0.93f, 0.11f, -1.12f, 0.54f);
        r118.curveTo(18.77f, 18.83f, 15.64f, 21.0f, 12.0f, 21.0f);
        r118.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r118.getNodes(), r23, "", r24, 1.0f, null, 1.0f, 1.0f, r116, r117, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _autoMode = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
