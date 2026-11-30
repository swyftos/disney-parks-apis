package androidx.compose.material.icons.filled;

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

/* JADX INFO: compiled from: WindPower.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_windPower", "Landroidx/compose/ui/graphics/vector/ImageVector;", "WindPower", "Landroidx/compose/material/icons/Icons$Filled;", "getWindPower", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class WindPowerKt {
    private static ImageVector _windPower;

    static {
    }

    public static final ImageVector getWindPower(Icons.Filled r19) {
        ImageVector r0 = _windPower;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.WindPower", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(4.0f, 3.0f);
        r2.horizontalLineToRelative(6.0f);
        r2.verticalLineToRelative(2.0f);
        r2.horizontalLineToRelative(-6.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r7 = new PathBuilder();
        r7.moveTo(1.0f, 7.0f);
        r7.horizontalLineToRelative(5.0f);
        r7.verticalLineToRelative(2.0f);
        r7.horizontalLineToRelative(-5.0f);
        r7.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r7.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r8 = VectorKt.getDefaultFillType();
        Brush r9 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r14 = StrokeCap.Companion.getButt-KaPHkGw();
        int r15 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r16 = new PathBuilder();
        r16.moveTo(3.0f, 19.0f);
        r16.horizontalLineToRelative(5.0f);
        r16.verticalLineToRelative(2.0f);
        r16.horizontalLineToRelative(-5.0f);
        r16.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r16.getNodes(), r8, "", r9, 1.0f, null, 1.0f, 1.0f, r14, r15, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r17 = VectorKt.getDefaultFillType();
        Brush r18 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(13.73f, 10.61f);
        r112.curveToRelative(0.75f, 0.23f, 1.3f, 0.78f, 1.57f, 1.46f);
        r112.lineToRelative(4.27f, -7.11f);
        r112.curveToRelative(0.65f, -1.08f, 0.3f, -2.48f, -0.78f, -3.13f);
        r112.curveToRelative(-0.87f, -0.52f, -1.99f, -0.41f, -2.73f, 0.29f);
        r112.lineToRelative(-3.43f, 3.21f);
        r112.curveTo(12.23f, 5.7f, 12.0f, 6.23f, 12.0f, 6.78f);
        r112.verticalLineToRelative(3.93f);
        r112.curveTo(12.36f, 10.56f, 12.98f, 10.38f, 13.73f, 10.61f);
        r112.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r17, "", r18, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r20 = VectorKt.getDefaultFillType();
        Brush r21 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r113 = StrokeCap.Companion.getButt-KaPHkGw();
        int r114 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r115 = new PathBuilder();
        r115.moveTo(10.61f, 12.27f);
        r115.curveToRelative(0.16f, -0.52f, 0.48f, -0.96f, 0.89f, -1.27f);
        r115.horizontalLineTo(3.28f);
        r115.curveTo(2.02f, 11.0f, 1.0f, 12.02f, 1.0f, 13.28f);
        r115.curveToRelative(0.0f, 1.02f, 0.67f, 1.91f, 1.65f, 2.19f);
        r115.lineToRelative(4.51f, 1.29f);
        r115.curveToRelative(0.53f, 0.15f, 1.1f, 0.08f, 1.58f, -0.21f);
        r115.lineToRelative(2.69f, -1.61f);
        r115.curveTo(10.66f, 14.32f, 10.3f, 13.27f, 10.61f, 12.27f);
        r115.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r115.getNodes(), r20, "", r21, 1.0f, null, 1.0f, 1.0f, r113, r114, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r22 = VectorKt.getDefaultFillType();
        Brush r23 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r116 = StrokeCap.Companion.getButt-KaPHkGw();
        int r117 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r118 = new PathBuilder();
        r118.moveTo(22.21f, 18.61f);
        r118.lineToRelative(-2.28f, -4.1f);
        r118.curveToRelative(-0.27f, -0.48f, -0.73f, -0.83f, -1.26f, -0.97f);
        r118.lineToRelative(-3.18f, -0.8f);
        r118.curveToRelative(0.03f, 0.32f, 0.0f, 0.66f, -0.1f, 0.99f);
        r118.curveToRelative(-0.32f, 1.06f, -1.28f, 1.77f, -2.39f, 1.77f);
        r118.curveToRelative(-0.61f, 0.0f, -0.99f, -0.22f, -1.0f, -0.22f);
        r118.verticalLineTo(21.0f);
        r118.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        r118.horizontalLineToRelative(6.0f);
        r118.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r118.verticalLineToRelative(-4.28f);
        r118.lineToRelative(4.61f, 4.61f);
        r118.curveToRelative(0.89f, 0.89f, 2.33f, 0.89f, 3.22f, 0.0f);
        r118.curveTo(22.55f, 20.61f, 22.71f, 19.5f, 22.21f, 18.61f);
        r118.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r118.getNodes(), r22, "", r23, 1.0f, null, 1.0f, 1.0f, r116, r117, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r24 = VectorKt.getDefaultFillType();
        Brush r25 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r119 = StrokeCap.Companion.getButt-KaPHkGw();
        int r120 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r121 = new PathBuilder();
        r121.moveTo(12.56f, 14.43f);
        r121.curveToRelative(0.79f, 0.24f, 1.63f, -0.2f, 1.87f, -1.0f);
        r121.curveToRelative(0.24f, -0.79f, -0.2f, -1.63f, -1.0f, -1.87f);
        r121.curveToRelative(-0.79f, -0.24f, -1.63f, 0.2f, -1.87f, 1.0f);
        r121.curveTo(11.32f, 13.35f, 11.77f, 14.19f, 12.56f, 14.43f);
        r121.close();
        ImageVector r26 = ImageVector.Builder.addPath-oIyEayM$default(r1, r121.getNodes(), r24, "", r25, 1.0f, null, 1.0f, 1.0f, r119, r120, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _windPower = r26;
        Intrinsics.checkNotNull(r26);
        return r26;
    }
}
