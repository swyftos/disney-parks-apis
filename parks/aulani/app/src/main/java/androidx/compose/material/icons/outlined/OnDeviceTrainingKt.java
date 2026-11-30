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

/* JADX INFO: compiled from: OnDeviceTraining.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_onDeviceTraining", "Landroidx/compose/ui/graphics/vector/ImageVector;", "OnDeviceTraining", "Landroidx/compose/material/icons/Icons$Outlined;", "getOnDeviceTraining", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class OnDeviceTrainingKt {
    private static ImageVector _onDeviceTraining;

    static {
    }

    public static final ImageVector getOnDeviceTraining(Icons.Outlined r19) {
        ImageVector r0 = _onDeviceTraining;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.OnDeviceTraining", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(11.0f, 16.0f);
        r2.horizontalLineToRelative(2.0f);
        r2.verticalLineToRelative(1.0f);
        r2.horizontalLineToRelative(-2.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r14 = new PathBuilder();
        r14.moveTo(12.0f, 11.0f);
        r14.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        r14.curveToRelative(0.0f, 0.74f, 0.4f, 1.38f, 1.0f, 1.72f);
        r14.verticalLineToRelative(0.78f);
        r14.horizontalLineToRelative(2.0f);
        r14.verticalLineToRelative(-0.78f);
        r14.curveToRelative(0.6f, -0.35f, 1.0f, -0.98f, 1.0f, -1.72f);
        r14.curveTo(14.0f, 11.9f, 13.1f, 11.0f, 12.0f, 11.0f);
        r14.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r14.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r15 = StrokeCap.Companion.getButt-KaPHkGw();
        int r16 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r17 = new PathBuilder();
        r17.moveTo(18.0f, 1.01f);
        r17.lineTo(6.0f, 1.0f);
        r17.curveTo(4.9f, 1.0f, 4.0f, 1.9f, 4.0f, 3.0f);
        r17.verticalLineToRelative(18.0f);
        r17.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r17.horizontalLineToRelative(12.0f);
        r17.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r17.verticalLineTo(3.0f);
        r17.curveTo(20.0f, 1.9f, 19.1f, 1.01f, 18.0f, 1.01f);
        r17.close();
        r17.moveTo(18.0f, 21.0f);
        r17.horizontalLineTo(6.0f);
        r17.verticalLineToRelative(-1.0f);
        r17.horizontalLineToRelative(12.0f);
        r17.verticalLineTo(21.0f);
        r17.close();
        r17.moveTo(18.0f, 18.0f);
        r17.horizontalLineTo(6.0f);
        r17.verticalLineTo(6.0f);
        r17.horizontalLineToRelative(12.0f);
        r17.verticalLineTo(18.0f);
        r17.close();
        r17.moveTo(18.0f, 4.0f);
        r17.horizontalLineTo(6.0f);
        r17.verticalLineTo(3.0f);
        r17.horizontalLineToRelative(12.0f);
        r17.verticalLineTo(4.0f);
        r17.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r17.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r15, r16, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r18 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(16.01f, 15.95f);
        r112.curveTo(16.63f, 15.12f, 17.0f, 14.11f, 17.0f, 13.0f);
        r112.reflectiveCurveToRelative(-0.37f, -2.12f, -0.99f, -2.95f);
        r112.lineToRelative(-1.07f, 1.07f);
        r112.curveToRelative(0.35f, 0.54f, 0.56f, 1.19f, 0.56f, 1.88f);
        r112.reflectiveCurveToRelative(-0.21f, 1.34f, -0.56f, 1.88f);
        r112.lineTo(16.01f, 15.95f);
        r112.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r9, "", r18, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r20 = VectorKt.getDefaultFillType();
        Brush r21 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r113 = StrokeCap.Companion.getButt-KaPHkGw();
        int r114 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r115 = new PathBuilder();
        r115.moveTo(9.06f, 14.88f);
        r115.curveTo(8.71f, 14.34f, 8.5f, 13.69f, 8.5f, 13.0f);
        r115.curveToRelative(0.0f, -1.93f, 1.57f, -3.5f, 3.5f, -3.5f);
        r115.verticalLineToRelative(1.25f);
        r115.lineToRelative(2.25f, -2.0f);
        r115.lineToRelative(-2.25f, -2.0f);
        r115.verticalLineTo(8.0f);
        r115.curveToRelative(-2.76f, 0.0f, -5.0f, 2.24f, -5.0f, 5.0f);
        r115.curveToRelative(0.0f, 1.11f, 0.37f, 2.12f, 0.99f, 2.95f);
        r115.lineTo(9.06f, 14.88f);
        r115.close();
        ImageVector r22 = ImageVector.Builder.addPath-oIyEayM$default(r1, r115.getNodes(), r20, "", r21, 1.0f, null, 1.0f, 1.0f, r113, r114, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _onDeviceTraining = r22;
        Intrinsics.checkNotNull(r22);
        return r22;
    }
}
