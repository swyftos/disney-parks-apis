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

/* JADX INFO: compiled from: SpatialTracking.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_spatialTracking", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SpatialTracking", "Landroidx/compose/material/icons/Icons$Rounded;", "getSpatialTracking", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SpatialTrackingKt {
    private static ImageVector _spatialTracking;

    static {
    }

    public static final ImageVector getSpatialTracking(Icons.Rounded r20) {
        ImageVector r0 = _spatialTracking;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.SpatialTracking", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(10.0f, 9.0f);
        r12.moveToRelative(-4.0f, 0.0f);
        r12.arcToRelative(4.0f, 4.0f, 0.0f, true, true, 8.0f, 0.0f);
        r12.arcToRelative(4.0f, 4.0f, 0.0f, true, true, -8.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(16.39f, 15.56f);
        r15.curveTo(14.71f, 14.7f, 12.53f, 14.0f, 10.0f, 14.0f);
        r15.curveToRelative(-2.53f, 0.0f, -4.71f, 0.7f, -6.39f, 1.56f);
        r15.curveTo(2.61f, 16.07f, 2.0f, 17.1f, 2.0f, 18.22f);
        r15.verticalLineTo(21.0f);
        r15.horizontalLineToRelative(16.0f);
        r15.verticalLineToRelative(-2.78f);
        r15.curveTo(18.0f, 17.1f, 17.39f, 16.07f, 16.39f, 15.56f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(19.39f, 1.76f);
        r18.lineTo(19.39f, 1.76f);
        r18.curveToRelative(-0.43f, -0.43f, -1.14f, -0.39f, -1.51f, 0.09f);
        r18.curveToRelative(-1.5f, 1.93f, -3.35f, 6.72f, 0.0f, 11.03f);
        r18.curveToRelative(0.37f, 0.48f, 1.08f, 0.52f, 1.5f, 0.09f);
        r18.lineToRelative(0.0f, 0.0f);
        r18.curveToRelative(0.35f, -0.35f, 0.39f, -0.91f, 0.09f, -1.3f);
        r18.curveToRelative(-1.17f, -1.5f, -2.64f, -5.23f, 0.0f, -8.61f);
        r18.curveTo(19.78f, 2.67f, 19.74f, 2.11f, 19.39f, 1.76f);
        r18.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r19 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(22.4f, 5.86f);
        r112.curveToRelative(0.23f, -0.4f, 0.19f, -0.9f, -0.14f, -1.22f);
        r112.lineToRelative(0.0f, 0.0f);
        r112.curveTo(21.79f, 4.16f, 21.0f, 4.27f, 20.67f, 4.85f);
        r112.curveToRelative(-1.15f, 2.0f, -0.57f, 4.03f, 0.01f, 5.04f);
        r112.curveToRelative(0.33f, 0.57f, 1.11f, 0.67f, 1.58f, 0.21f);
        r112.curveToRelative(0.33f, -0.33f, 0.36f, -0.84f, 0.13f, -1.25f);
        r112.curveTo(22.14f, 8.41f, 21.65f, 7.16f, 22.4f, 5.86f);
        r112.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r9, "", r19, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _spatialTracking = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
