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

/* JADX INFO: compiled from: DevicesFold.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_devicesFold", "Landroidx/compose/ui/graphics/vector/ImageVector;", "DevicesFold", "Landroidx/compose/material/icons/Icons$Outlined;", "getDevicesFold", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DevicesFoldKt {
    private static ImageVector _devicesFold;

    static {
    }

    public static final ImageVector getDevicesFold(Icons.Outlined r19) {
        ImageVector r0 = _devicesFold;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.DevicesFold", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.0f, 3.0f);
        r12.horizontalLineToRelative(-3.0f);
        r12.curveToRelative(0.0f, -1.44f, -1.47f, -2.4f, -2.79f, -1.84f);
        r12.lineToRelative(-3.0f, 1.29f);
        r12.curveTo(10.48f, 2.76f, 10.0f, 3.49f, 10.0f, 4.29f);
        r12.verticalLineTo(19.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(8.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineTo(5.0f);
        r12.curveTo(22.0f, 3.9f, 21.1f, 3.0f, 20.0f, 3.0f);
        r12.close();
        r12.moveTo(15.0f, 16.68f);
        r12.lineToRelative(-3.0f, 1.29f);
        r12.verticalLineTo(4.29f);
        r12.lineTo(15.0f, 3.0f);
        r12.verticalLineTo(16.68f);
        r12.close();
        r12.moveTo(20.0f, 19.0f);
        r12.horizontalLineToRelative(-5.33f);
        r12.lineToRelative(1.12f, -0.48f);
        r12.curveTo(16.52f, 18.2f, 17.0f, 17.48f, 17.0f, 16.68f);
        r12.verticalLineTo(5.0f);
        r12.horizontalLineToRelative(3.0f);
        r12.verticalLineTo(19.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(2.0f, 3.0f);
        r2.horizontalLineToRelative(2.0f);
        r2.verticalLineToRelative(2.0f);
        r2.horizontalLineToRelative(-2.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r15 = StrokeCap.Companion.getButt-KaPHkGw();
        int r16 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r9 = new PathBuilder();
        r9.moveTo(2.0f, 19.0f);
        r9.horizontalLineToRelative(2.0f);
        r9.verticalLineToRelative(2.0f);
        r9.horizontalLineToRelative(-2.0f);
        r9.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r9.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r15, r16, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r17 = VectorKt.getDefaultFillType();
        Brush r18 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r20 = new PathBuilder();
        r20.moveTo(2.0f, 15.0f);
        r20.horizontalLineToRelative(2.0f);
        r20.verticalLineToRelative(2.0f);
        r20.horizontalLineToRelative(-2.0f);
        r20.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r20.getNodes(), r17, "", r18, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r21 = VectorKt.getDefaultFillType();
        Brush r22 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r112 = StrokeCap.Companion.getButt-KaPHkGw();
        int r113 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r23 = new PathBuilder();
        r23.moveTo(2.0f, 11.0f);
        r23.horizontalLineToRelative(2.0f);
        r23.verticalLineToRelative(2.0f);
        r23.horizontalLineToRelative(-2.0f);
        r23.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r23.getNodes(), r21, "", r22, 1.0f, null, 1.0f, 1.0f, r112, r113, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r24 = VectorKt.getDefaultFillType();
        Brush r25 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r114 = StrokeCap.Companion.getButt-KaPHkGw();
        int r115 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r26 = new PathBuilder();
        r26.moveTo(2.0f, 7.0f);
        r26.horizontalLineToRelative(2.0f);
        r26.verticalLineToRelative(2.0f);
        r26.horizontalLineToRelative(-2.0f);
        r26.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r26.getNodes(), r24, "", r25, 1.0f, null, 1.0f, 1.0f, r114, r115, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r27 = VectorKt.getDefaultFillType();
        Brush r28 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r116 = StrokeCap.Companion.getButt-KaPHkGw();
        int r117 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r29 = new PathBuilder();
        r29.moveTo(6.0f, 3.0f);
        r29.horizontalLineToRelative(2.0f);
        r29.verticalLineToRelative(2.0f);
        r29.horizontalLineToRelative(-2.0f);
        r29.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r29.getNodes(), r27, "", r28, 1.0f, null, 1.0f, 1.0f, r116, r117, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r30 = VectorKt.getDefaultFillType();
        Brush r31 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r118 = StrokeCap.Companion.getButt-KaPHkGw();
        int r119 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r32 = new PathBuilder();
        r32.moveTo(6.0f, 19.0f);
        r32.horizontalLineToRelative(2.0f);
        r32.verticalLineToRelative(2.0f);
        r32.horizontalLineToRelative(-2.0f);
        r32.close();
        ImageVector r33 = ImageVector.Builder.addPath-oIyEayM$default(r1, r32.getNodes(), r30, "", r31, 1.0f, null, 1.0f, 1.0f, r118, r119, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _devicesFold = r33;
        Intrinsics.checkNotNull(r33);
        return r33;
    }
}
