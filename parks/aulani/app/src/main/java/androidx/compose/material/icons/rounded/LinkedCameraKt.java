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

/* JADX INFO: compiled from: LinkedCamera.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_linkedCamera", "Landroidx/compose/ui/graphics/vector/ImageVector;", "LinkedCamera", "Landroidx/compose/material/icons/Icons$Rounded;", "getLinkedCamera", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LinkedCameraKt {
    private static ImageVector _linkedCamera;

    static {
    }

    public static final ImageVector getLinkedCamera(Icons.Rounded r20) {
        ImageVector r0 = _linkedCamera;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.LinkedCamera", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 13.0f);
        r12.moveToRelative(-2.5f, 0.0f);
        r12.arcToRelative(2.5f, 2.5f, 0.0f, true, true, 5.0f, 0.0f);
        r12.arcToRelative(2.5f, 2.5f, 0.0f, true, true, -5.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(16.6f, 2.37f);
        r15.curveToRelative(2.1f, 0.27f, 3.77f, 1.93f, 4.03f, 4.03f);
        r15.curveTo(20.67f, 6.74f, 20.95f, 7.0f, 21.29f, 7.0f);
        r15.lineToRelative(0.0f, 0.0f);
        r15.curveToRelative(0.39f, 0.0f, 0.71f, -0.34f, 0.66f, -0.73f);
        r15.curveToRelative(-0.33f, -2.72f, -2.5f, -4.89f, -5.22f, -5.22f);
        r15.curveTo(16.34f, 1.0f, 16.0f, 1.32f, 16.0f, 1.71f);
        r15.lineToRelative(0.0f, 0.0f);
        r15.curveTo(16.0f, 2.05f, 16.26f, 2.33f, 16.6f, 2.37f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(19.23f, 6.19f);
        r18.curveTo(18.93f, 5.0f, 18.0f, 4.07f, 16.81f, 3.77f);
        r18.curveTo(16.4f, 3.67f, 16.0f, 3.99f, 16.0f, 4.42f);
        r18.lineToRelative(0.0f, 0.0f);
        r18.curveToRelative(0.0f, 0.29f, 0.19f, 0.57f, 0.48f, 0.64f);
        r18.curveToRelative(0.72f, 0.18f, 1.29f, 0.74f, 1.46f, 1.46f);
        r18.curveTo(18.01f, 6.81f, 18.28f, 7.0f, 18.58f, 7.0f);
        r18.lineToRelative(0.0f, 0.0f);
        r18.curveTo(19.01f, 7.0f, 19.33f, 6.6f, 19.23f, 6.19f);
        r18.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r19 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(17.0f, 8.0f);
        r112.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r112.verticalLineTo(4.0f);
        r112.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r112.horizontalLineTo(9.88f);
        r112.curveTo(9.32f, 3.0f, 8.78f, 3.24f, 8.4f, 3.65f);
        r112.lineTo(7.17f, 5.0f);
        r112.horizontalLineTo(4.0f);
        r112.curveTo(2.9f, 5.0f, 2.0f, 5.9f, 2.0f, 7.0f);
        r112.verticalLineToRelative(12.0f);
        r112.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r112.horizontalLineToRelative(16.0f);
        r112.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r112.verticalLineToRelative(-9.0f);
        r112.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r112.horizontalLineTo(17.0f);
        r112.close();
        r112.moveTo(12.0f, 17.5f);
        r112.curveToRelative(-2.48f, 0.0f, -4.5f, -2.02f, -4.5f, -4.5f);
        r112.reflectiveCurveTo(9.52f, 8.5f, 12.0f, 8.5f);
        r112.reflectiveCurveToRelative(4.5f, 2.02f, 4.5f, 4.5f);
        r112.reflectiveCurveTo(14.48f, 17.5f, 12.0f, 17.5f);
        r112.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r9, "", r19, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _linkedCamera = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
